"""Offline integration tests. No live account, audio device or user data needed."""

import json
import os
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch

os.environ.setdefault("QT_QPA_PLATFORM", "offscreen")
from PySide6.QtTest import QTest
from PySide6.QtWidgets import QApplication

import mengyun_rebuild as m


class StudioTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.app = QApplication.instance() or QApplication([])
        m.theme(cls.app)

    def setUp(self):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        self.root = Path(temp.name)
        self.folder = self.root / "data" / "copywriting"
        self.folder.mkdir(parents=True)
        (self.folder / "说明.txt").write_text("你好。欢迎。", encoding="utf-8")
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
        self.w.tick_timer.stop()
        self.w.confirm = lambda msg: True
        self.u = self.w.ui
        self.w.show()
        self.addCleanup(self.w.close)

    def test_layout(self):
        for size in [(1240, 820), (1024, 680), (900, 600)]:
            self.w.resize(*size)
            for i, (nav, _) in enumerate(self.u.nav):
                nav.click()
                self.app.processEvents()
                self.assertEqual(self.u.stack.currentIndex(), i)
                scroll = self.u.stack.currentWidget()
                self.assertEqual(scroll.horizontalScrollBar().maximum(), 0)
                self.assertEqual(scroll.verticalScrollBar().maximum(), 0)
                self.assertFalse(self.w.grab().isNull())
        self.u.voice_link.click()
        self.assertEqual(self.u.stack.currentIndex(), 3)

    def test_script_edit_create_and_cancel(self):
        u = self.u
        u.split.click()
        self.assertEqual(u.script.toPlainText(), "你好。\n欢迎。")
        u.save_script.click()
        self.assertEqual(len(list(self.folder.glob("*.txt"))), 1)
        u.new_script.click()
        u.filename.setText("开场")
        u.script.insertPlainText("欢迎进来")
        u.save_script.click()
        self.assertEqual(
            (self.folder / "开场.txt").read_text(encoding="utf-8"), "欢迎进来"
        )
        u.script.insertPlainText("草稿")
        self.w.confirm = lambda msg: False
        u.files.setCurrentRow(1 - u.files.currentRow())
        self.assertIn("草稿", u.script.toPlainText())
        self.w.confirm = lambda msg: True
        u.search.setText("进来")
        self.assertEqual(sum(not u.files.isRowHidden(i) for i in range(2)), 1)

    def test_generation_and_chat(self):
        u = self.u
        u.product.setText("暖心套餐")
        u.sale.setText("29")
        u.create.click()
        QTest.qWait(120)
        self.assertIn("暖心套餐", u.result.toPlainText())
        u.use.click()
        self.assertEqual(u.stack.currentIndex(), 1)
        self.assertIn("29", u.script.toPlainText())
        u.anchor.setText("小梦")
        u.save_anchor.click()
        self.assertEqual(m.read_settings(m.CONFIG_PATH)["anchor"], "小梦")
        u.query.setText("好吃吗")
        u.send.click()
        for _ in range(100):
            if "小梦" in u.chat.toPlainText():
                break
            QTest.qWait(20)
        self.assertIn("小梦", u.chat.toPlainText())
        u.chat_clear.click()
        self.assertEqual(u.conversation.currentIndex(), 0)

    def test_questions(self):
        u = self.u
        u.new_q.click()
        u.question.setText("规格")
        u.answer.setPlainText("一份")
        u.save_q.click()
        self.assertEqual(self.w.qa_match("什么规格"), "一份")
        u.add_answer.click()
        u.answer.setPlainText("两份")
        u.save_q.click()
        self.assertEqual(u.answers.count(), 2)
        u.question.setText("份量")
        u.answer.setPlainText("三份")
        u.save_q.click()
        self.assertEqual(self.w.qa_data, {"份量": ["一份", "三份"]})
        self.w.confirm = lambda msg: False
        u.answer.insertPlainText("修改")
        u.answers.setCurrentRow(0)
        self.assertEqual(u.answers.currentRow(), 1)
        self.w.confirm = lambda msg: True
        u.delete_answer.click()
        self.assertEqual(self.w.qa_load(), {"份量": ["一份"]})
        u.delete_q.click()
        self.assertEqual(self.w.qa_load(), {})

    def test_voice_rules(self):
        u = self.u
        for idx in (4, 1, 3, 4):
            u.voices.button(idx).click()
            self.assertEqual(self.w.voice_idx(), idx)
        u.save_voice.click()
        self.assertEqual(
            json.loads(m.CONFIG_PATH.read_text(encoding="utf-8"))["voice"], 4
        )
        switch, delay = u.rules["comment"]
        switch.click()
        self.assertFalse(self.w.push_danmu("观众", "comment", "测试"))
        switch.click()
        delay.setValue(10)
        u.comment.setPlainText("你好")
        u.submit.click()
        self.assertFalse(self.w.push_danmu("观众", "comment", "测试"))
        self.assertEqual(len(self.w.msg_queue), 1)
        self.assertEqual(u.queues[1].entries.count(), 1)

    def test_config_roundtrip(self):
        self.u.voices.button(4).click()
        self.u.save_voice.click()
        self.u.rules["like"][0].click()
        self.u.save_rules.click()
        self.u.strategy.setCurrentIndex(1)
        second = m.MainWindow()
        self.addCleanup(second.close)
        self.assertEqual(second.voice_idx(), 4)
        self.assertFalse(second.ui.rules["like"][0].isChecked())
        self.assertEqual(second.ui.strategy.currentIndex(), 1)

    def test_phone_default_sync_respects_session_and_unsaved_choice(self):
        m.update_settings(m.CONFIG_PATH, self.w.cfg, {"voice": 2})
        self.w.running = True
        self.w.sync_default()
        self.assertEqual(self.w.voice_idx(), 0)
        self.w.running = False
        self.w.sync_default()
        self.assertEqual(self.w.voice_idx(), 2)
        self.u.voices.button(1).click()
        m.update_settings(m.CONFIG_PATH, self.w.cfg, {"voice": 3})
        self.w.sync_default()
        self.assertEqual(self.w.voice_idx(), 1)

    def test_live(self):
        w, u = self.w, self.u
        w.qa_data = {"价格": ["十元"]}
        calls = []

        def mock_voice(text, cfg):
            calls.append(text)
            return self.root / "audio.wav"

        with patch.object(m, "synthesize", mock_voice), patch.object(w, "play") as play:
            u.preview.click()
            QTest.qWait(120)
            play.assert_called_once()
            self.assertFalse(w.play_queue)
            w.push_danmu("观众", "comment", "价格多少")
            u.start.click()
            w.on_tick()
            QTest.qWait(120)
            self.assertEqual(calls[-1], "十元")
            u.pause.click()
            w.on_tick()
            self.assertEqual(len(w.play_queue), 1)
            u.resume.click()
            w.on_tick()
            self.assertEqual(play.call_count, 2)
            u.stop.click()
            QTest.qWait(120)
            self.assertFalse(w.running)
            self.assertFalse(w.play_queue)
            self.assertEqual(len(w.hs_queue), 1)


if __name__ == "__main__":
    unittest.main()
