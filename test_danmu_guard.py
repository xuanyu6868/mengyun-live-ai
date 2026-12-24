"""防叠音/防卡死保护测试 (离线, 不出声不联网)"""

import json
import os
import tempfile
import time
import unittest
import urllib.request
from pathlib import Path
from unittest.mock import patch

os.environ.setdefault("QT_QPA_PLATFORM", "offscreen")
from PySide6.QtCore import QLockFile
from PySide6.QtWidgets import QApplication

import mengyun_rebuild as m


class DanmuGuardTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.app = QApplication.instance() or QApplication([])
        m.theme(cls.app)

    def setUp(self):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        self.root = Path(temp.name)
        (self.root / "data" / "copywriting").mkdir(parents=True)
        paths = patch.multiple(
            m,
            BASE=self.root,
            DATA=self.root / "data",
            QA_JSON=self.root / "data" / "问答库.json",
            CONFIG_PATH=self.root / "config.json",
            detect_proxy=lambda: "",
            DANMU_PORT=0,
        )
        paths.start()
        self.addCleanup(paths.stop)
        self.w = m.MainWindow()
        self.addCleanup(self.w.close)
        self.w.tick_timer.stop()
        self.w._danmu_timer.stop()
        self.u = self.w.ui
        # 确保所有消息规则开启且间隔为0
        for s, d in self.u.rules.values():
            s.setChecked(True)
            d.setValue(0)

    def test_http_dedupe_and_rate_limit(self):
        for event in [
            ("小明", "enter", ""),
            ("小王", "like", ""),
            ("甲", "comment", "多少钱"),
            ("甲", "comment", "多少钱"),
            ("乙", "comment", "怎么拍"),
        ]:
            self.w._danmu_inbox.put(event)
        self.w._poll_danmu_inbox()
        self.assertEqual([m[0] for m in self.w.msg_queue], ["甲", "乙", "小明"])
        self.w._dm_last_push = time.monotonic() - 5
        self.w._danmu_inbox.put(("小王", "like", ""))
        self.w._poll_danmu_inbox()
        self.assertEqual(len(self.w.msg_queue), 4)

    def test_comment_displaces_greeting(self):
        for i in range(8):
            self.w.push_danmu(str(i), "enter", "")
        self.w.push_danmu("小鱼", "comment", "尺码")
        self.assertEqual(self.w.msg_queue[0][0], "小鱼")
        self.assertEqual(len(self.w.msg_queue), 8)

    def test_priority_even_when_busy_and_full(self):
        w = self.w
        w.zb_start()
        w.qa_data = {"价格": ["十元"]}
        w.play_queue = [m.Clip("旧话术", self.root / "script.wav", "script")] * 2
        w.busy, w.busy_since = True, time.monotonic()
        w.next_play = time.monotonic() + 600
        tasks = []
        with (
            patch.object(w.jobs, "run", lambda job, cb: tasks.append((job, cb))),
            patch.object(w, "play") as play,
            patch.object(m, "synthesize", return_value=self.root / "reply.wav"),
        ):
            w.push_danmu("甲", "comment", "价格")
            w.on_tick()
            play.assert_not_called()
            job, cb = tasks.pop()
            cb(job(), None)
            self.assertEqual(w.play_queue[0].text, "十元")
            with patch.object(
                w.player, "playbackState", return_value=m.QMediaPlayer.PlayingState
            ):
                w.on_tick()
                play.assert_not_called()
            w.on_tick()
            play.assert_called_once_with(self.root / "reply.wav")
            self.assertEqual(len(w.play_queue), 2)
            w.zb_stop()

    def test_pause_fifo_and_stale_reply(self):
        w = self.w
        w.zb_start()
        w.qa_data = {"价格": ["十元"], "尺寸": ["三厘米"]}
        tasks = []
        with (
            patch.object(w.jobs, "run", lambda job, cb: tasks.append((job, cb))),
            patch.object(w, "play") as play,
            patch.object(m, "synthesize", return_value=self.root / "reply.wav"),
        ):
            for q in ("价格", "尺寸", "颜色"):
                w.push_danmu("小鱼", "comment", q)
            with patch.object(
                w.player, "playbackState", return_value=m.QMediaPlayer.PlayingState
            ):
                for _ in range(2):
                    w.on_tick()
                    job, cb = tasks.pop()
                    cb(job(), None)
            self.assertEqual([c.text for c in w.play_queue], ["十元", "三厘米"])
            w.zb_set_paused(True)
            w.on_tick()
            play.assert_not_called()
            w.zb_set_paused(False)
            w.on_tick()
            play.assert_called_once()
            w.on_tick()
            job, cb = tasks.pop()
            result = job()
            w.zb_stop()
            w.zb_start()
            cb(result, None)
            self.assertFalse(w.play_queue)
            w.zb_stop()

    def test_reply_modes_and_context(self):
        w = self.w
        w.qa_data = {"价格": ["看实付"], "大杯价格": ["大杯十二块"]}
        cfg = dict(w.cfg, key="example", product_notes="大杯每杯十二元")
        w.spoken = "今天讲的是柠檬茶。"
        with patch.object(m, "ai_chat", return_value="主播：大杯十二块！") as ask:
            self.assertEqual(w.make_reply("大杯价格", cfg, "")(), "大杯十二块")
            w.ui.strategy.setCurrentIndex(1)
            w.make_reply("什么时候发货", cfg, "")()
            ask.assert_not_called()
            w.ui.strategy.setCurrentIndex(2)
            self.assertEqual(w.make_reply("大杯价格", cfg, "")(), "大杯十二块！")
            prompt = ask.call_args.args[0]
            self.assertIn("大杯每杯十二元", prompt)
            self.assertIn("柠檬茶", prompt)
            self.assertEqual(ask.call_args.kwargs["timeout"], 6)

    def test_output_controls(self):
        u = self.u
        u.voices.button(4).click()
        self.assertTrue(u.speed.isEnabled())
        self.assertFalse(u.pitch.isEnabled())
        u.speed.setValue(12)
        u.pitch.setValue(-3)
        u.volume.setValue(73)
        u.inflection.setChecked(False)
        u.save_voice.click()
        u.reply_style.setCurrentIndex(2)
        u.product_notes.setPlainText("大杯十二块")
        u.save_anchor.click()
        saved = m.read_settings(m.CONFIG_PATH)
        self.assertEqual(saved["speed"], "+12%")
        self.assertEqual(saved["pitch"], -3)
        self.assertAlmostEqual(self.w.output.volume(), 0.73, places=2)
        self.assertEqual(saved["volume"], 73)
        self.assertFalse(saved["inflection"])
        self.assertEqual(saved["reply_style"], "简洁直接")
        self.assertEqual(saved["product_notes"], "大杯十二块")
        u.reset_voice.click()
        self.assertEqual(self.w.voice_config()["speed"], "+0%")

    def test_local_receiver_and_shutdown(self):
        w = self.w
        srv = w._danmu_server
        url = f"http://127.0.0.1:{srv.server_port}/danmu"
        opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))
        for event in [{"user": "A", "type": "enter"}, {"user": "B", "content": "价格"}]:
            with opener.open(url, data=json.dumps(event).encode(), timeout=2) as result:
                self.assertEqual(result.status, 200)
        w._poll_danmu_inbox()
        self.assertEqual(w.msg_queue[0], ("B", "comment", "价格"))
        w.close()
        self.assertEqual(srv.fileno(), -1)

    def test_queue_cap(self):
        for i in range(20):
            self.w.push_danmu(f"u{i}", "comment", f"内容{i}")
        self.assertEqual(len(self.w.msg_queue), 8)
        self.assertEqual(self.w.msg_queue[0][0], "u12")

    def test_busy_watchdog(self):
        self.w.running = True
        self.w.busy = True
        self.w.busy_since = time.monotonic() - 70  # 卡了70秒
        self.w.msg_queue.clear()
        self.w.hs_queue.clear()
        self.w.on_tick()
        self.assertFalse(self.w.busy)

    def test_single_instance_lock(self):
        lock1 = QLockFile(str(self.root / "inst.lock"))
        self.assertTrue(lock1.tryLock(100))
        lock2 = QLockFile(str(self.root / "inst.lock"))
        self.assertFalse(lock2.tryLock(100))
        lock1.unlock()


if __name__ == "__main__":
    unittest.main()
