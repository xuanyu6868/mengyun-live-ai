"""Android integration with fake voice files, an in-process app and no external calls."""

import json
import tempfile
import threading
import time
import unittest
from pathlib import Path
from unittest.mock import Mock, patch

from fastapi.testclient import TestClient

from backend.dianlan_speech import ScriptCycle
from dianlan_server import REPLY_LIMIT, LocalLiveEngine, Settings, create_app
from tests.test_dianlan_server import FakeBridge


class InteractionTest(unittest.TestCase):
    def setUp(self):
        tmp = tempfile.TemporaryDirectory()
        self.addCleanup(tmp.cleanup)
        root = Path(tmp.name)
        settings = Settings(
            public_base_url="http://127.0.0.1:8766", token="local-test-only"
        ).resolved()
        self.headers = {"token": settings.token}
        self.bridge = FakeBridge(root)
        self.live = LocalLiveEngine(settings, self.bridge, root / "data")
        self.live.qa_path = root / "qa.json"
        self.live.qa_path.write_text(
            json.dumps(
                {
                    "价格": ["看标价。"],
                    "大杯价格": ["大杯十二块。"],
                    "小杯": ["小杯八块。"],
                }
            ),
            encoding="utf-8",
        )
        self.client = TestClient(create_app(settings, self.live)[0])
        self.addCleanup(self.client.close)
        self.tid = self.live.save_project(
            {"huashu": "这杯是柠檬茶。第二句。", "strategy": 0}
        )["task_id"]
        self.addCleanup(self.live.stop)

    def wait(self, condition):
        end = time.monotonic() + 3
        while not condition():
            if time.monotonic() >= end:
                self.fail(str(self.live.status()))
            time.sleep(0.005)

    def idle(self):
        self.wait(lambda: not self.live.workers and not self.live.main_synth_job)

    def post(self, name="甲", question="大杯价格", headers=None, **kw):
        data = dict(
            task_id=self.tid,
            nickname=name,
            comment_content=question,
            comment_type="comment",
        )
        data.update(kw)
        resp = self.client.post(
            "/api/sv.liveTask/submitTaskRecord",
            json=data,
            headers=self.headers if headers is None else headers,
        )
        return resp.json()["data"]["reply_status"]

    def login(self, ws):
        self.assertEqual(ws.receive_json()["event"], "live.connected")
        ws.send_json({"type": "auth.frontend", "token": self.headers["token"]})
        self.assertEqual(ws.receive_json()["event"], "live.authenticated")
        self.assertEqual(ws.receive_json()["type"], "follow_up_script_result")

    def test_http_and_websocket_deduplicate_batch_fifo(self):
        with self.client.websocket_connect("/ws") as ws:
            self.login(ws)
            self.assertEqual(self.post(sec_uid="user1"), "queued")
            ws.send_json(
                {
                    "type": "huifu",
                    "content": [
                        {"task_id": self.tid, "name": "甲", "wen": "大杯 价格"},
                        {"task_id": self.tid, "name": "乙", "wen": "小杯多少钱"},
                        {"task_id": self.tid, "name": "丙", "wen": "大杯价格"},
                    ],
                }
            )
            replies = [ws.receive_json() for _ in range(3)]
            self.assertEqual([r["type"] for r in replies], ["huifu_result"] * 3)
            self.assertEqual(
                [r["content"][0]["voice_text"] for r in replies],
                ["大杯十二块。", "小杯八块。", "大杯十二块。"],
            )
            self.assertEqual(self.post(name="乙", question="小杯多少钱"), "duplicate")
            self.idle()
            self.assertEqual(self.live.duplicates, 2)
            self.assertEqual(self.bridge.counter, 4)
            self.assertFalse(self.live.ready_replies)

    def test_only_authenticated_active_comments_can_start_audio(self):
        self.assertEqual(self.post(headers={}), "log_only")
        self.assertEqual(self.post(headers={"token": "wrong"}), "log_only")
        self.assertEqual(self.post(comment_type="like"), "log_only")
        self.assertEqual(self.post(task_id=9999), "inactive")
        self.assertEqual(self.post(question="  "), "empty")
        with self.client.websocket_connect("/ws") as ws:
            ws.receive_json()
            ws.send_json({"type": "live.stop", "content": [{"task_id": self.tid}]})
            self.assertEqual(ws.receive_json()["event"], "live.error")
            self.assertEqual(self.live.active_task_id, str(self.tid))
            self.assertEqual(len(self.live.clients), 0)
        self.live.save_project({"task_id": self.tid, "reply_enabled": False})
        self.assertEqual(self.post(), "disabled")
        self.assertEqual(self.bridge.counter, 0)

    def test_two_users_same_nickname_and_polling_only(self):
        for uid in ("id1", "id2"):
            self.assertEqual(
                self.post(
                    sec_uid=uid, headers={"Authorization": "Bearer local-test-only"}
                ),
                "queued",
            )
        self.idle()
        urls = set()
        for _ in range(2):
            item = self.client.post(
                "/api/Business2/index", headers=self.headers, json={"task_id": self.tid}
            ).json()["data"]
            self.assertEqual(item["voice_text"], "大杯十二块。")
            self.assertNotIn("local_path", item)
            self.assertEqual(self.client.get(item["mp3"]).status_code, 200)
            urls.add(item["mp3"])
        self.assertEqual(len(urls), 2)
        self.assertFalse(self.live.ready_replies)

    def test_reply_overtakes_slow_main(self):
        entered, release = threading.Event(), threading.Event()
        original = self.bridge.synthesize

        def voice(text, cfg):
            if not cfg.get("is_comment"):
                entered.set()
                release.wait(4)
            return original(text, cfg)

        self.bridge.synthesize = voice
        self.live.schedule_main()
        self.assertTrue(entered.wait(2))
        try:
            self.assertEqual(self.post(), "queued")
            self.wait(lambda: self.live.ready_replies)
            self.assertEqual(
                self.live.next_main_audio(self.tid)["voice_text"], "大杯十二块。"
            )
        finally:
            release.set()
            self.idle()
        self.assertEqual(self.live.main_queue[0]["voice_text"], "这杯是柠檬茶。")

    def test_pending_reply_holds_prefetched_audio_and_bounds_queue(self):
        self.live.schedule_main()
        self.idle()
        release = threading.Event()
        original = self.live.answer_question

        def block(*args):
            release.wait(5)
            return original(*args)

        with patch.object(self.live, "answer_question", block):
            try:
                for i in range(REPLY_LIMIT):
                    self.assertTrue(
                        self.live.trigger_event(
                            "huifu", {"wen": "价格", "name": str(i)}
                        )
                    )
                self.assertEqual(self.post(), "full")
                self.assertIsNone(self.live.next_main_audio(self.tid))
                self.assertEqual(len(self.live.main_queue), 1)
                self.assertEqual(self.live.status()["reply_queue_full"], 1)
            finally:
                release.set()
                self.idle()
        self.assertEqual(len(self.live.ready_replies), REPLY_LIMIT)

    def test_restart_drops_stale_work_and_resets_dedupe(self):
        entered, release, done = (threading.Event() for _ in range(3))
        original = self.bridge.synthesize

        def block(text, cfg):
            entered.set()
            release.wait(3)
            done.set()
            return original(text, cfg)

        with patch.object(self.bridge, "synthesize", block):
            self.assertEqual(self.post(), "queued")
            self.assertTrue(entered.wait(2))
            self.assertEqual(self.post("乙", "小杯"), "queued")
            self.live.stop(self.tid)
            self.live.save_project({"task_id": self.tid})
            release.set()
            self.assertTrue(done.wait(2))
            self.wait(
                lambda: (
                    not any(t.name == "dianlan-reply" for t in threading.enumerate())
                )
            )
        self.assertFalse(self.live.ready_replies)
        self.assertEqual(self.post(), "queued")
        self.idle()
        self.assertEqual(len(self.live.ready_replies), 1)

    def test_failure_does_not_block_next_question_or_retry(self):
        original = self.bridge.synthesize

        def fail_once(text, cfg):
            self.bridge.synthesize = original
            raise ValueError("test failure")

        self.bridge.synthesize = fail_once
        self.post()
        self.post("乙", "小杯")
        self.idle()
        self.assertEqual(
            self.live.next_main_audio(self.tid)["voice_text"], "小杯八块。"
        )
        self.assertEqual(self.post(), "queued")
        self.idle()
        self.assertEqual(
            self.live.next_main_audio(self.tid)["voice_text"], "大杯十二块。"
        )

    def test_answer_context_strategies_and_template(self):
        self.bridge.config = Mock(
            return_value=dict(
                self.bridge.config(), key="sample", product_notes="柠檬茶小杯八元"
            )
        )
        with patch(
            "backend.engine.ai_chat",
            return_value="**主播：感谢您的提问！**大杯十二块。",
        ) as chat:
            self.assertEqual(
                self.live.answer_question("大杯价格", {}, "", ""), "大杯十二块。"
            )
            self.live.answer_question("快递", {"strategy": 1}, "", "")
            chat.assert_not_called()
            result = self.live.answer_question(
                "大杯价格",
                {"strategy": 2, "reply_style": "简洁直接"},
                "这杯是柠檬茶。",
                "小杯八块。",
            )
            self.assertEqual(result, "大杯十二块。")
            prompt = chat.call_args.args[0]
            for phrase in (
                "这杯是柠檬茶。",
                "小杯八块。",
                "柠檬茶小杯八元",
                "直接给结论",
            ):
                self.assertIn(phrase, prompt)
            self.assertEqual(chat.call_args.kwargs["timeout"], 10)
            self.assertEqual(
                self.live.render_event(
                    {"huifu": {"text": "&昵称&，#答案#"}},
                    "huifu",
                    {"name": "小明", "wen": "价格"},
                    result,
                ),
                "小明，大杯十二块。",
            )
            self.assertEqual(
                self.live.render_event(
                    {"huifu": {"text": "像真人接话，不要固定模板"}},
                    "huifu",
                    {"name": "小明", "wen": "价格"},
                    result,
                ),
                "大杯十二块。",
            )


class CopyTest(unittest.TestCase):
    def test_local_rotation_preserves_first_pass_and_prices(self):
        cycle = ScriptCycle({"huashu": "今天这款29.9元。今天这款29.9元。限购2份。"})
        chat = Mock()
        lines = []
        for _ in range(6):
            line = cycle.take({"key": "test"}, chat, False)
            cycle.commit(line)
            lines.append(line)
        self.assertEqual(lines[:2], ["今天这款29.9元。", "限购2份。"])
        self.assertEqual(len(set(lines)), 6)
        self.assertTrue(all("29.9元" in s for s in lines[::2]))
        self.assertTrue(all("限购2份" in s for s in lines[1::2]))
        chat.assert_not_called()

    def test_rewrite_and_fallback(self):
        cycle = ScriptCycle({"huashu": "这杯12元。"})
        chat = Mock(
            side_effect=["这一杯12元。", "这杯1元。", "只要12元，还包邮！", None]
        )
        lines = []
        for _ in range(5):
            line = cycle.take({"key": "test"}, chat, True)
            cycle.commit(line)
            lines.append(line)
        self.assertEqual(lines[1], "这一杯12元。")
        self.assertTrue(all("12元" in s and "包邮" not in s for s in lines))
        self.assertEqual(chat.call_count, 4)


if __name__ == "__main__":
    unittest.main()
