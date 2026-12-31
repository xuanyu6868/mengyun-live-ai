"""Offline protocol tests for the Dianlan-compatible local server."""

import json
import tempfile
import time
import unittest
from pathlib import Path
from urllib.parse import urlsplit

from fastapi.testclient import TestClient

from dianlan_server import LocalLiveEngine, Settings, create_app


class FakeBridge:
    def __init__(self, root: Path):
        self.root = root
        self.counter = 0

    def config(self):
        return {
            "api": "",
            "key": "",
            "model": "",
            "wire": "chat",
            "voice": 0,
            "speed": "+0%",
            "proxy": "",
            "anchor": "测试主播",
            "sovits_url": "http://127.0.0.1:9880",
            "sovits_ref": "",
            "sovits_prompt": "",
        }

    def synthesize(self, text, config):
        self.counter += 1
        path = self.root / f"fake-{self.counter}.mp3"
        path.write_bytes(b"ID3\x04\x00\x00\x00\x00\x00\x00" + text.encode("utf-8"))
        return path


class DianlanServerTest(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.root = Path(self.temp.name)
        self.settings = Settings(
            public_base_url="http://127.0.0.1:8766",
            account="13800000000",
            token="test-local-token",
        ).resolved()
        self.bridge = FakeBridge(self.root)
        self.engine = LocalLiveEngine(self.settings, bridge=self.bridge, data_dir=self.root / "data")
        self.app, _ = create_app(self.settings, self.engine)
        self.client = TestClient(self.app)
        self.headers = {"token": "test-local-token"}

    def tearDown(self):
        self.client.close()
        self.temp.cleanup()

    def create_project(self, script="第一句话。第二句话。"):
        response = self.client.post(
            "/api/project/add",
            headers=self.headers,
            json={
                "config_name": "协议测试直播",
                "huashu_youhua": script,
                "live_voice_clone_id": 1,
                "speed1": 1,
                "huanying": json.dumps({"text": "欢迎&昵称&进入直播间", "pin": "0"}, ensure_ascii=False),
            },
        )
        self.assertEqual(response.status_code, 200)
        body = response.json()
        self.assertEqual(body["code"], 1)
        return body["data"]["task_id"]

    def wait_for_audio(self, task_id, timeout=3):
        deadline = time.monotonic() + timeout
        while time.monotonic() < deadline:
            response = self.client.post(
                "/api/Business2/index",
                headers=self.headers,
                json={"task_id": task_id},
            )
            self.assertEqual(response.status_code, 200)
            data = response.json()["data"]
            if data:
                return data
            time.sleep(0.02)
        self.fail("本地服务器没有及时生成音频")

    def test_initial_local_settings_persist(self):
        from unittest.mock import patch

        from dianlan_server import load_settings
        with patch.dict("os.environ", {}, clear=True):
            path = self.root / "settings.json"
            initial = load_settings(path)
            again = load_settings(path)
            self.assertEqual((initial.token, initial.password), (again.token, again.password))
            self.assertNotEqual(initial.token, load_settings(self.root / "second.json").token)

    def test_login_user_and_fixed_local_account(self):
        response = self.client.post(
            "/api/Login/in",
            data={"account": "13800000000", "password": self.settings.password},
        )
        body = response.json()
        self.assertEqual(body["code"], 1)
        self.assertEqual(body["data"]["token"], "test-local-token")
        self.assertEqual(body["data"]["realtime"]["websocket_url"], "ws://127.0.0.1:8766/ws")
        user = self.client.get("/api/login/user", headers=self.headers).json()
        self.assertTrue(user["data"]["local_mode"])
        self.assertNotIn("compute_minutes", user["data"])
        self.assertEqual(self.client.get("/api/login/user").status_code, 401)
        bad = self.client.post(
            "/api/Login/in",
            data={"account": "13800000000", "password": "incorrect"},
        ).json()
        self.assertEqual(bad["code"], 0)

    def test_project_crud_and_http_audio_pipeline(self):
        task_id = self.create_project()
        listed = self.client.post("/api/project/lists", headers=self.headers).json()["data"]
        self.assertEqual(len(listed), 1)
        detail = self.client.post(
            "/api/project/find_list", headers=self.headers, json={"task_id": task_id}
        ).json()["data"]
        self.assertEqual(detail["config_name"], "协议测试直播")
        audio = self.wait_for_audio(task_id)
        self.assertEqual(audio["segment_text"], "第一句话。")
        self.assertTrue(audio["mp3"].startswith("http://127.0.0.1:8766/media/"))
        media = self.client.get(urlsplit(audio["mp3"]).path)
        self.assertEqual(media.status_code, 200)
        self.assertTrue(media.content.startswith(b"ID3"))
        deleted = self.client.post(
            "/api/project/delete", headers=self.headers, json={"task_id": task_id}
        ).json()
        self.assertEqual(deleted["code"], 1)

    def test_truncated_recording_must_not_create_voice(self):
        uploaded = self.client.post(
            "/api/Update/upload",
            headers=self.headers,
            files={"file": ("reference.wav", b"RIFF\x24\x00\x00\x00WAVEfmt ", "audio/wav")},
        ).json()
        self.assertEqual(uploaded["code"], 1)
        created = self.client.post(
            "/api/Business1/sinitiate",
            headers=self.headers,
            json={
                "name": "客户克隆音色",
                "huashu_youhua": "这是参考音频对应的原文",
                "mp3url": uploaded["data"]["url"],
            },
        ).json()
        self.assertEqual(created["code"], 422)
        self.assertFalse(self.engine.custom_voices)
        self.assertEqual(self.bridge.counter, 0)
        self.assertEqual(self.client.get(urlsplit(uploaded["data"]["url"]).path).status_code, 404)

    def test_offline_script_fallback_and_comment_receipt(self):
        generated = self.client.post(
            "/api/Business3/create_huashu",
            headers=self.headers,
            json={"text": "双人汉堡套餐，直播价39元"},
        ).json()
        self.assertEqual(generated["code"], 1)
        self.assertIn("双人汉堡套餐", generated["data"]["huashu"])
        comment = self.client.post(
            "/api/sv.liveTask/submitTaskRecord",
            json={
                "task_id": 1,
                "nickname": "观众甲",
                "comment_content": "怎么拍",
                "sec_uid": "test-sec-uid",
            },
        ).json()
        self.assertEqual(comment["code"], 1)
        log = self.engine.comment_log.read_text(encoding="utf-8")
        self.assertIn("观众甲", log)
        self.assertNotIn("Cookie", log)
        diagnostic = self.client.post(
            "/api/local/client-log",
            json={"level": "warn", "location": "at utils/douyin-client.ts:1", "args": ["connection test"]},
        ).json()
        self.assertEqual(diagnostic["code"], 1)
        self.assertIn("connection test", self.engine.client_log.read_text(encoding="utf-8"))

    def test_session_stop_and_reconnect_do_not_consume_next_clip(self):
        def post(path, **data):
            return self.client.post("/api/" + path, headers=self.headers, json=data).json()

        project = post("project/add", huashu_youhua="开场。第二段。")["data"]
        tid, run = project["task_id"], project["session_id"]
        self.assertNotIn("session_id", self.engine.get_project(tid))
        self.assertEqual(self.client.post("/api/project/stop", json={"task_id": tid}).status_code, 401)
        self.assertEqual(post("project/stop")["code"], 422)
        self.assertEqual(post("project/stop", task_id=9999)["code"], 409)
        self.assertEqual(self.wait_for_audio(tid)["kind"], "main")
        with self.client.websocket_connect("/ws") as ws:
            self.assertEqual(ws.receive_json()["event"], "live.connected")
            ws.send_json({"type": "auth.frontend", "token": self.settings.token, "session_id": run})
            self.assertEqual(ws.receive_json()["event"], "live.authenticated")
            ws.send_json({"type": "live.stop", "content": []})
            self.assertEqual(ws.receive_json()["event"], "live.error")
            self.assertIsNone(post("Business2/index", task_id=tid, session_id=run, reply_only=True)["data"])
            self.assertEqual(self.wait_for_audio(tid)["segment_text"], "第二段。")
            self.assertEqual(post("project/restart", task_id=tid)["code"], 409)
            new_run = post("project/restart", task_id=tid, takeover_session=run)["data"]["session_id"]
            self.assertNotEqual(run, new_run)
            self.assertEqual(ws.receive_json()["event"], "live.stopped")
        for path in ("project/stop", "Business2/index"):
            self.assertEqual(post(path, task_id=tid, session_id=run)["code"], 409)
        result = post("sv.liveTask/submitTaskRecord", task_id=tid, session_id=run, comment_content="过期问题")
        self.assertEqual(result["data"]["reply_status"], "inactive")
        self.assertEqual(self.engine.session_id, new_run)
        for _ in range(2):
            self.assertTrue(post("project/stop", task_id=tid, session_id=new_run)["data"]["stopped"])
        self.assertIsNone(self.engine.active_task_id)

    def test_websocket_auth_first_script_event_and_stop(self):
        task_id = self.create_project()
        with self.client.websocket_connect("/ws") as websocket:
            connected = websocket.receive_json()
            self.assertEqual(connected["event"], "live.connected")
            websocket.send_json({"type": "auth.frontend", "token": "test-local-token", "content": []})
            authenticated = websocket.receive_json()
            self.assertEqual(authenticated["event"], "live.authenticated")
            first = websocket.receive_json()
            self.assertEqual(first["type"], "follow_up_script_result")
            self.assertEqual(first["content"][0]["segment_text"], "第一句话。")
            websocket.send_json(
                {
                    "type": "huanying",
                    "user_id": 1,
                    "content": [{"task_id": task_id, "name": "新观众"}],
                }
            )
            welcome = websocket.receive_json()
            self.assertEqual(welcome["type"], "huanying_result")
            self.assertIn("新观众", welcome["content"][0]["voice_text"])
            websocket.send_json(
                {
                    "type": "live.stop",
                    "user_id": 1,
                    "content": [{"task_id": task_id}],
                }
            )
            stopped = websocket.receive_json()
            self.assertEqual(stopped["event"], "live.stopped")
        self.assertIsNone(self.engine.active_task_id)


if __name__ == "__main__":
    unittest.main()
