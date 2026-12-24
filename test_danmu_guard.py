"""防叠音/防卡死保护测试 (离线, 不出声不联网)"""
import os, time, unittest
from pathlib import Path
import tempfile
from unittest.mock import patch

os.environ.setdefault("QT_QPA_PLATFORM", "offscreen")
from PySide6.QtWidgets import QApplication
from PySide6.QtCore import QLockFile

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
            m, BASE=self.root, DATA=self.root / "data",
            QA_JSON=self.root / "data" / "问答库.json",
            CONFIG_PATH=self.root / "config.json",
            detect_proxy=lambda: "",
        )
        paths.start()
        self.addCleanup(paths.stop)
        self.w = m.MainWindow()
        self.w.tick_timer.stop()
        self.w._danmu_timer.stop()
        self.u = self.w.ui
        # 确保所有消息规则开启且间隔为0
        for s, d in self.u.rules.values():
            s.setChecked(True)
            d.setValue(0)

    def test_http_dedupe_and_rate_limit(self):
        self.w._danmu_inbox.put(("甲", "comment", "多少钱"))
        self.w._danmu_inbox.put(("甲", "comment", "多少钱"))  # 重复
        self.w._danmu_inbox.put(("乙", "comment", "怎么拍"))  # 1.5秒内限流
        self.w._poll_danmu_inbox()
        self.assertEqual(len(self.w.msg_queue), 1)
        # 1.5秒后不同内容可进
        self.w._dm_last_push = time.monotonic() - 5
        self.w._danmu_inbox.put(("乙", "comment", "怎么拍"))
        self.w._poll_danmu_inbox()
        self.assertEqual(len(self.w.msg_queue), 2)

    def test_queue_cap(self):
        for i in range(20):
            self.w.push_danmu(f"u{i}", "comment", f"内容{i}")
        self.assertLessEqual(len(self.w.msg_queue), 12)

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
