"""Phone / PC integration with isolated data and no external API or TTS calls."""

import json
import tempfile
import time
import unittest
from pathlib import Path
from unittest.mock import patch
from urllib.parse import urlsplit

from fastapi.testclient import TestClient

from dianlan_server import DesktopBridge, LocalLiveEngine, Settings, create_app
from live_speech import prosody
from tests.test_dianlan_server import FakeBridge
from voice_library import phone_refs, set_default_changes, validate_audio


class PhoneLinkTest(unittest.TestCase):
    def setUp(self):
        tmp = tempfile.TemporaryDirectory()
        self.addCleanup(tmp.cleanup)
        self.root = Path(tmp.name)
        self.settings = Settings(
            public_base_url="http://127.0.0.1:8766", token="only-local-test", vision_model="vision-demo"
        ).resolved()
        self.headers = {"token": self.settings.token}
        self.bridge = FakeBridge(self.root)
        self.cfg = self.bridge.config()
        self.bridge.config = lambda: dict(self.cfg)
        self.bridge.set_default = lambda voice: self.cfg.update(set_default_changes(self.cfg, voice))
        self.live = LocalLiveEngine(self.settings, self.bridge, self.root / "dianlan_data")
        self.live.qa_path = self.root / "test-qa.json"
        self.client = TestClient(create_app(self.settings, self.live)[0])
        self.addCleanup(self.client.close)
        self.addCleanup(self.live.stop)

    def post(self, endpoint, **payload):
        response = self.client.post("/api/" + endpoint, json=payload, headers=self.headers)
        self.assertEqual(response.status_code, 200)
        return response.json()

    def upload(self, name, data):
        return self.client.post(
            "/api/Update/upload", headers=self.headers, files={"file": (name, data)}
        ).json()["data"]["url"]

    def wait_for(self, check):
        end = time.monotonic() + 3
        while not check():
            if time.monotonic() >= end:
                self.fail(str(self.live.status()))
            time.sleep(0.005)

    def test_product_rehearsal_and_recap(self):
        product = {"name": "周末双人套餐", "notes": "两人 29 元", "qa": {"周末能用吗": "周末也能用。"},
                   "stages": ["欢迎。", "两人套餐。", "仅限两人 29 元。", "", "再见。"]}
        self.assertEqual(self.client.get("/api/local/monitor").status_code, 401)
        self.assertTrue(self.client.get("/pair.png").content.startswith(b"\x89PNG"))
        self.assertEqual(self.post("local/products", **product)["data"], [product])
        self.assertEqual(self.post("local/library")["data"]["products"], [product])
        self.assertEqual(self.post("local/prices", model=0.01, voice=1)["code"], 1)
        rehearsal = self.post("local/rehearse", text="试播。")["data"]
        self.assertNotIn("local_path", rehearsal)
        self.assertIsNone(self.live.session_id)
        room = self.post("project/add", device="甲手机", product=product, zhulitext=product["notes"],
                         huashu_youhua="仅限两人 29 元。", live_options={"smart": True, "limit": 3})["data"]
        self.live.cycle.commit("仅限两人 29 元。")
        self.assertEqual(self.live.cycle.take({"key": "test"}, self.fail, True), "仅限两人 29 元。")
        session = room["session_id"]
        self.assertNotIn("session_id", self.client.get("/health").json()["status"])
        self.assertEqual(self.post("local/status")["data"]["device"], "甲手机")
        self.assertEqual(self.post("local/insert", session_id="other", text="错误")["code"], 409)
        self.assertEqual(self.post("local/voice", session_id=session, id=3)["code"], 1)
        self.assertEqual(self.live.session_project()["live_voice_clone_id"], 3)
        self.assertNotEqual(self.live.get_project(room["task_id"])["live_voice_clone_id"], 3)
        self.assertEqual(self.post("local/insert", session_id=session, text="插播。")["data"]["voice_text"], "插播。")
        self.live.queue_event("huifu", dict(name="明", wen="周末能用吗？"))
        self.wait_for(lambda: not self.live.workers)
        self.assertEqual(self.live.ready_replies[0]["voice_text"], "周末也能用。")
        for _ in range(2):
            self.assertEqual(self.post("local/playback", session_id=session, event="played", receipt="1")["code"], 1)
        second = self.post("project/add", takeover_session=session)["data"]
        self.assertEqual(self.post("project/add", takeover_session=session)["code"], 409)
        self.assertEqual(self.live.session_id, second["session_id"])
        self.assertIsNone(self.live.ops.voice)
        summary = self.client.get("/api/local/monitor", headers=self.headers).json()["data"]["history"][0]
        self.assertEqual(summary["counts"]["played"], 1)
        self.assertEqual(summary["counts"]["ready"], 1)
        self.assertGreater(summary["estimate"], 0)

    def test_priority_expiry_context_and_capacity(self):
        self.assertEqual(self.post("project/add", live_options={"ttl": 9})["code"], 422)
        self.live.save_project(dict(live_options={"smart": True, "limit": 4, "ttl": 40}))
        prompts = []
        self.cfg["key"] = "mock"
        with patch("backend.engine.ai_chat", side_effect=lambda prompt, *a, **kw: prompts.append(prompt) or "可以。"):
            with self.live.lock:
                for name, question, expected in [
                    ("甲", "今天好热", "queued"), ("乙", "周末能用吗", "queued"),
                    ("丙", "多少钱", "queued"), ("丁", "请问什么价格？", "duplicate"),
                    ("乙", "明天呢", "queued"), ("戊", "套餐多少钱", "full")
                ]:
                    self.assertEqual(self.live.queue_event("huifu", dict(name=name, wen=question)), expected)
            self.wait_for(lambda: not self.live.workers)
        self.assertEqual(len(prompts), 4)
        self.assertIn("多少钱", prompts[0])
        self.assertIn("周末能用吗", prompts[2])
        self.assertIn("明天呢", prompts[2])
        self.assertNotIn("今天好热", prompts[2])
        with self.live.lock:
            self.live.ready_replies[0]["_deadline"] = time.monotonic() - 1
            self.assertEqual(self.live.status()["ready_replies"], 3)
            self.assertEqual(self.live.ops.stats["expired"], 1)

    def test_only_expired_generated_media_are_removed(self):
        from backend import live_ops
        folder = self.live.media_dir
        expired = folder / ("100-" + "f" * 32 + ".mp3")
        preview = folder / ("100-" + "a" * 32 + ".mp3")
        owned = folder / "recording.wav"
        for path in (expired, preview, owned):
            path.touch()
        live_ops.prune_media(folder, {preview.name})
        self.assertFalse(expired.exists())
        self.assertTrue(preview.exists() and owned.exists())

    def test_create_preview_and_delete_shared_voice(self):
        # Opaque test bytes only. Exercise the full route with both speech and decoding mocked.
        mock_file = self.root / "mock.wav"
        mock_file.write_bytes(b"test-placeholder")
        source = self.upload("sample.wav", b"stub")
        args = dict(name="本店", huashu_youhua="测试原文", mp3url=source)
        with patch("backend.phone_services.validate_audio") as decoder:
            self.assertEqual(self.post("Business1/sinitiate", **args)["code"], 422)  # mp3 fallback
            self.assertFalse(self.live.custom_voices)
            with patch.object(self.bridge, "synthesize", return_value=mock_file) as synth:
                created = self.post("Business1/sinitiate", **args)["data"]
                self.assertEqual(synth.call_args.args[1]["voice"], 4)
                self.assertEqual(synth.call_args.args[1]["sovits_prompt"], "测试原文")
                self.assertGreaterEqual(decoder.call_count, 3)
                self.assertTrue(created["verified"])
                voice_id = created["id"]
                preview = self.post("local/preview", id=voice_id)["data"]
                self.assertTrue(self.post("local/check", service="clone")["data"]["ok"])
        self.assertEqual(self.client.get(urlsplit(preview["mp3two"]).path).content, mock_file.read_bytes())
        self.assertNotIn("reference_path", preview)
        self.assertNotIn("huashu_youhua", preview)
        self.assertEqual(phone_refs(self.root)[0]["id"], voice_id)
        self.post("local/default-voice", id=voice_id)
        self.assertEqual(self.cfg["voice"], 4)
        self.assertTrue(self.live.lookup_voice(voice_id, self.cfg)["is_default"])
        self.assertEqual(self.post("Business1/delete_data", id=voice_id)["code"], 422)
        self.post("local/default-voice", id=2)
        self.assertEqual(self.cfg["voice"], 1)
        self.assertEqual(self.post("Business1/delete_data", id=voice_id)["code"], 1)
        self.assertEqual(phone_refs(self.root), [])

    def test_pc_selection_and_legacy_reference(self):
        path = self.root / "reference.wav"
        path.write_bytes(b"malformed")
        self.cfg.update(voice=4, sovits_ref=str(path), sovits_prompt="原文")
        voices = self.post("Business1/live_voice_clone_list")["data"]
        self.assertEqual(len(voices), 5)
        ref = voices[-1]
        self.assertTrue(ref["is_default"])
        self.assertTrue(ref["desktop"])
        self.assertEqual(ref["status"], 3)
        self.assertNotIn(str(path), json.dumps(voices))
        self.assertEqual(self.post("local/preview", id=ref["id"])["code"], 422)
        self.assertEqual(self.post("local/default-voice", id=ref["id"])["code"], 422)
        self.assertEqual(self.post("Business1/delete_data", id=ref["id"])["code"], 422)
        self.assertEqual(self.post("local/preview", id=9999)["code"], 422)
        self.assertFalse(self.post("local/check", service="clone")["data"]["ok"])

    def test_real_bridge_uses_atomic_desktop_settings(self):
        from preferences import read_settings, save_settings

        path = self.root / "settings.json"
        save_settings(path, {"key": "test-only", "voice": 2, "pitch": 4})
        self.live.bridge = DesktopBridge()
        with patch("preferences.config_path", return_value=path):
            self.assertTrue(self.live.list_voices()[2]["is_default"])
            t = self.live.save_project({"huashu": "第一句"})
            self.post("local/default-voice", id=4)
            self.assertEqual(read_settings(path)["voice"], 3)
            self.assertEqual(read_settings(path)["key"], "test-only")
            self.assertEqual(self.live._voice_config(t)["voice"], 2)
            self.assertTrue(self.live.list_voices()[3]["is_default"])

    def test_malformed_speech_and_silent_reference(self):
        import audio_service as pc

        with (
            patch.object(pc, "ensure_sovits_server", side_effect=RuntimeError),
            patch.object(pc, "tts_save") as edge,
        ):
            with self.assertRaisesRegex(ValueError, "未切换"):
                pc.synthesize("测试", dict(self.cfg, voice=4))
            edge.assert_not_called()
        path = self.root / "stub.wav"
        path.write_bytes(b"invalid")
        with (
            patch("voice_library.shutil.which", return_value="ffmpeg"),
            patch("voice_library.subprocess.run") as run,
        ):
            for seconds, diagnostic in [(1, "3 至 10"), (11, "3 至 10"), (4, "可听")]:
                run.return_value.stdout = bytes(32000 * seconds)
                with self.assertRaisesRegex(ValueError, diagnostic):
                    validate_audio(path, reference=True)

    def test_roles_filters_product_speed_and_comment_type_two(self):
        self.cfg.update(key="not-a-real-key", product_notes="旧商品")
        task = self.post(
            "project/add",
            live_voice_clone_id=1,
            zhuli_yinpin=2,
            zhuliyinpin=4,
            huashu_youhua="今天优惠套餐。",
            cohost_script="优惠可以问我。",
            zhulitext="新套餐 29 元",
            speed1=1.1,
            speed2=1.2,
            audio_interval=3,
            pitch=7,
            inflection=True,
            weijinchi="优惠|特价",
            hushinicheng="忽略这个名字",
        )["data"]
        tid = task["task_id"]
        self.assertEqual(task["product_notes"], "新套餐 29 元")
        self.assertEqual(self.live._voice_config(task, "reply")["voice"], 1)
        for _ in range(50):
            rate, pitch = prosody("好吗？", self.live._voice_config(task))
            self.assertTrue(10 <= rate <= 20)
            self.assertEqual(pitch, 12)
        with patch.object(self.bridge, "synthesize", wraps=self.bridge.synthesize) as synth:
            self.live.schedule_main(tid)
            self.wait_for(lambda: self.live.main_synth_job is None)
            audio = self.live.public_audio(self.live.main_queue[0])
            self.assertEqual(audio["cohost_text"], "可以问我。")
            self.assertTrue(audio["mp3_2"].startswith("http"))
            self.assertNotIn("local_path", audio)
            self.assertNotIn("cohost_path", audio)
            self.assertNotIn("优惠", audio["voice_text"])
            args = dict(task_id=tid, comment_type=2, comment_content="多少钱")
            endpoint = "sv.liveTask/submitTaskRecord"
            self.assertEqual(
                self.post(endpoint, nickname="忽略这个名字", **args)["data"]["reply_status"], "ignored"
            )
            with patch("backend.engine.ai_chat", return_value="特价二十九元。") as chat:
                self.assertTrue(self.post(endpoint, nickname="测试的长昵称", **args)["data"]["reply_queued"])
                self.wait_for(lambda: not self.live.workers)
                self.assertIn("新套餐 29 元", chat.call_args.args[0])
                self.assertEqual(self.live.ready_replies[0]["voice_text"], "二十九元。")
                self.assertEqual(
                    self.live.queue_event("huifu", dict(name="测试的长昵称", wen="多少钱")), "duplicate"
                )
            self.assertEqual([c.args[1]["voice"] for c in synth.call_args_list], [0, 3, 1])
        saved = self.post("project/restart", task_id=tid, takeover_session=task["session_id"], weijinchi="", zhuli_yinpin="", audio_interval=0)[
            "data"
        ]
        self.assertEqual(saved["weijinchi"], "")
        self.assertEqual(self.live._voice_config(saved, "reply")["voice"], 0)
        self.assertEqual(saved["audio_interval"], 0)
        for field in [dict(pitch=60), dict(audio_interval=-1), dict(speed1=3), dict(zhuliyinpin=999)]:
            self.assertEqual(self.post("project/restart", task_id=tid, takeover_session=saved["session_id"], **field)["code"], 422)

    def test_diagnostics_without_starting_live_or_billing(self):
        self.live.save_project({"huashu": "测试"})
        with self.client.websocket_connect("/ws") as ws:
            self.assertEqual(ws.receive_json()["event"], "live.connected")
            for token in ["invalid", self.settings.token]:
                ws.send_json(dict(type="probe", token=token))
                self.assertEqual(
                    ws.receive_json(), dict(event="probe.result", ok=token == self.settings.token)
                )
            self.assertFalse(self.live.clients)
            self.assertEqual(self.bridge.counter, 0)
        with patch("backend.api.probe_model", return_value=(True, "ok")):
            self.assertTrue(self.post("local/check", service="model")["data"]["ok"])
        with patch("backend.phone_services.validate_audio"):
            self.assertTrue(self.post("local/check", service="edge")["data"]["ok"])
        for path in ("Business4/index", "Business5/index", "Index/yhmx", "Login/zc"):
            self.assertEqual(self.post(path)["code"], 410)
        for path in (
            "local/check",
            "local/library",
            "local/preview",
            "local/default-voice",
            "che1/recognize",
        ):
            self.assertEqual(self.client.post("/api/" + path).status_code, 401)

    def test_local_library_and_disabled_events(self):
        self.cfg.update(speed="+20%", pitch=-5, inflection=False, product_notes="本店", key="private-key")
        folder = self.root / "data" / "copywriting"
        folder.mkdir(parents=True)
        (folder / "店铺.txt").write_text("欢迎", encoding="utf-8")
        with patch.object(self.live, "qa_path", folder.parent / "问答库.json"):
            lib = self.post("local/library")["data"]
        self.assertEqual(lib["scripts"], [dict(name="店铺", text="欢迎", truncated=False)])
        self.assertNotIn("private-key", str(lib))
        self.assertEqual(lib["speed"], 1.2)
        self.live.save_project(dict(interaction_settings=True, huanying_enabled=False, huifu='{"pin":0}'))
        self.assertEqual(self.live.queue_event("huifu", {"wen": "hi"}), "disabled")
        self.assertEqual(self.live.queue_event("huanying", {"name": "甲"}), "disabled")

    def test_vision_schemas_and_reject_bad_upload(self):
        self.cfg.update(api="https://test.invalid/v1", model="other", key="private")
        source = next(Path("android_client/source/web/static").rglob("*.png"))
        url = self.upload("menu.png", source.read_bytes())
        bad = self.upload("bad.png", b"bad")
        for wire, kind in (("chat", "image_url"), ("responses", "input_image")):
            self.cfg["wire"] = wire
            with patch("backend.phone_services.model_request", return_value="测试话术") as model:
                for invalid in ["https://test.invalid/page.jpg", bad]:
                    self.assertEqual(
                        self.post("che1/recognize", merchant_image=invalid, package_images=[url])["code"], 422
                    )
                model.assert_not_called()
                value = self.post("che1/recognize", merchant_image=url, package_images=[url])
                self.assertEqual(value["data"]["text"], "测试话术")
                parts, cfg = model.call_args.args
                self.assertEqual(cfg["model"], "vision-demo")
                if wire == "responses":
                    parts = parts[0]["content"]
                self.assertEqual([c["type"] for c in parts[1:]], [kind, kind])
                self.assertNotIn("private", str(value))
