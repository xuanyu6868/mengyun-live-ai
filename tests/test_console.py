"""Console routes use real files in an isolated directory and never call online services."""

import json
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch

from fastapi.testclient import TestClient

from backend.collector import normalize_url, parse_message
from dianlan_server import LocalLiveEngine, Settings, create_app


class ConsoleTest(unittest.TestCase):
    def setUp(self):
        tmp = tempfile.TemporaryDirectory()
        self.addCleanup(tmp.cleanup)
        self.root = Path(tmp.name)
        cfg = patch("preferences.config_path", return_value=self.root / "settings.json")
        cfg.start()
        self.addCleanup(cfg.stop)
        settings = Settings(public_base_url="http://127.0.0.1:8766").resolved()
        self.live = LocalLiveEngine(settings, data_dir=self.root / "state")
        self.live.qa_path = self.root / "data" / "问答库.json"
        self.app, _ = create_app(settings, self.live)
        self.headers = {"token": settings.token}
        self.client = TestClient(
            self.app, base_url="http://127.0.0.1", headers=self.headers, client=("127.0.0.1", 8080)
        )
        self.addCleanup(self.client.close)

    def post(self, path, **data):
        return self.client.post("/api/console/" + path, json=data).json()

    def test_local_settings_no_secret_in_response(self):
        api = "/api/console/settings"
        with TestClient(self.app) as remote:
            self.assertEqual(remote.get(api).status_code, 401)
            self.assertEqual(remote.get(api, headers=self.headers).json()["data"], {"local": False})
            self.assertEqual(remote.post(api, headers=self.headers, json={}).status_code, 403)
        result = self.post("settings", key="test-secret", pitch=5)
        self.assertEqual(result["code"], 1, result)
        self.assertNotIn("test-secret", str(result))
        self.assertNotIn("test-secret", self.client.get(api).text)
        self.assertTrue(result["data"]["has_key"])
        self.assertEqual(self.post("settings", api="https://example.org/v1")["code"], 422)
        self.assertEqual(self.post("settings", pitch=41)["code"], 422)
        self.assertEqual(self.live.bridge.config()["pitch"], 5)
        self.assertEqual(self.post("settings", clear_key=True)["data"]["has_key"], False)

    def test_script_guard_and_conflict(self):
        for name in ["../bad", "NUL", "/absolute", "a\\b"]:
            self.assertEqual(self.post("script", name=name, text="文本")["code"], 422)
        self.assertEqual(self.post("script", name="开场", text="欢迎")["code"], 1)
        self.assertEqual(self.post("script", name="开场", text="新", previous="旧")["code"], 409)
        self.assertEqual(self.post("script", name="开场", action="read")["data"], "欢迎")
        self.assertEqual(self.post("script", name="开场", action="delete", previous="欢迎")["code"], 1)

        self.assertEqual(self.post("script", name="开场", text="新文本", previous="欢迎")["code"], 409)

    def test_qa_match_and_stale_edit(self):
        self.assertEqual(self.post("qa", question="茶", answers=["茶叶"])["code"], 1)
        self.assertEqual(self.post("qa", question="冷泡茶", answers=["冷藏四小时。"])["code"], 1)
        self.assertEqual(self.post("qa", question="茶", answers=["旧修改"])["code"], 409)
        self.assertEqual(self.live.answer_question("冷泡茶需要多久", {}, "", ""), "冷藏四小时。")

    def test_browser_session_does_not_accumulate_phone_presets(self):
        phone = self.live.save_project({"config_name": "手机原有配置"})
        self.live.stop()
        for _ in range(2):
            self.live.save_project({"config_name": "本机播音", "browser_player": True})
            self.live.report("main", "开场")
            self.live._save_state()
            saved = json.loads(self.live.state_path.read_text(encoding="utf-8"))["projects"]
            self.assertEqual(list(saved), [str(phone["task_id"])])
            self.assertEqual(len(self.live.list_projects()), 1)
            compact = self.client.get("/api/local/monitor?compact=true").json()["data"]
            self.assertFalse({"history", "prices", "products"} & compact.keys())
            self.assertEqual(len(compact["activity"]), 1)
            self.assertNotIn("last_error_detail", compact["status"])
            self.live.stop()
            self.assertEqual(len(self.live.projects), 1)
            self.assertFalse(self.live.activity)
        self.assertEqual(len(self.live.ops.history), 3)

    def test_collector_is_bound_to_an_active_browser_session(self):
        self.assertEqual(self.post("collector", start=True, room="123")["code"], 409)
        self.assertEqual(normalize_url("123"), "https://live.douyin.com/123")
        with self.assertRaises(ValueError):
            normalize_url("https://example.org/123")
        self.assertEqual(parse_message("小茶：怎么泡"), ("小茶", "comment", "怎么泡"))
        self.assertEqual(parse_message("小茶进入了直播间"), ("小茶", "enter", ""))
