"""Exercise connection testing only against a disposable local model endpoint."""

import io
import json
import os
import tempfile
import threading
import unittest
import urllib.error
from http.server import BaseHTTPRequestHandler, HTTPServer
from pathlib import Path
from unittest.mock import patch

os.environ.setdefault("QT_QPA_PLATFORM", "offscreen")
from PySide6.QtTest import QTest
from PySide6.QtWidgets import QApplication, QComboBox, QLabel, QLineEdit, QPushButton

import mengyun_rebuild as m
from model_service import probe_model
from preferences import restore_settings, save_settings


class LocalModel(BaseHTTPRequestHandler):
    def log_message(self, *args):
        pass

    def do_POST(self):
        req = json.loads(self.rfile.read(int(self.headers["Content-Length"])))
        if self.headers.get("Authorization") != "Bearer sample":
            self.send_error(401)
            return
        if req["model"] != "local-demo":
            self.send_error(404)
            return
        if self.path == "/v1/chat/completions" and req.get("messages"):
            result = {"choices": [{"message": {"content": "OK"}}]}
        elif self.path == "/v1/responses" and req.get("input"):
            result = {"output": [{"content": [{"type": "output_text", "text": "OK"}]}]}
        else:
            result = {}
        self.send_response(200)
        self.send_header("Content-Type", "application/json")
        self.end_headers()
        self.wfile.write(json.dumps(result).encode())


class ModelTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.app = QApplication.instance() or QApplication([])
        m.theme(cls.app)
        cls.server = HTTPServer(("127.0.0.1", 0), LocalModel)
        cls.addClassCleanup(cls.server.server_close)
        threading.Thread(target=cls.server.serve_forever, daemon=True).start()
        cls.addClassCleanup(cls.server.shutdown)
        cls.cfg = {
            "api": f"http://127.0.0.1:{cls.server.server_port}/v1",
            "key": "sample",
            "model": "local-demo",
            "wire": "responses",
        }

    def setUp(self):
        t = tempfile.TemporaryDirectory()
        self.addCleanup(t.cleanup)
        root = Path(t.name)
        paths = patch.multiple(
            m,
            BASE=root,
            DATA=root / "data",
            CONFIG_PATH=root / "user" / "settings.json",
            QA_JSON=root / "qa.json",
            detect_proxy=lambda: "",
            DANMU_PORT=0,
        )
        paths.start()
        self.addCleanup(paths.stop)
        bypass = patch.dict(os.environ, {"no_proxy": "127.0.0.1"})
        bypass.start()
        self.addCleanup(bypass.stop)

    def test_protocols(self):
        for protocol in ["chat", "responses"]:
            ok, msg = probe_model({**self.cfg, "wire": protocol})
            self.assertTrue(ok, msg)
        for override, hint in [
            ({"key": ""}, "API Key"),
            ({"key": "wrong"}, "401"),
            ({"model": "other"}, "404"),
            ({"api": self.cfg["api"] + "/bad"}, "有效"),
            ({"api": "broken"}, "地址"),
        ]:
            ok, msg = probe_model({**self.cfg, **override})
            self.assertFalse(ok)
            self.assertIn(hint, msg)

    def test_safe_errors(self):
        for error, expected in [
            (TimeoutError(), "超时"),
            (
                urllib.error.HTTPError(
                    "unused", 429, "sample", {}, io.BytesIO(b"sample")
                ),
                "429",
            ),
        ]:
            with patch("urllib.request.urlopen", side_effect=error):
                ok, msg = probe_model(self.cfg)
            self.assertFalse(ok)
            self.assertIn(expected, msg)
            self.assertNotIn("sample", msg)

    def test_migration_and_recovery(self):
        path = m.CONFIG_PATH
        old = m.BASE / "修复版配置.json"
        old.write_text(json.dumps(self.cfg), encoding="utf-8-sig")
        self.assertEqual(restore_settings(path, old)[0], self.cfg)
        newer = {**self.cfg, "model": "newer"}
        save_settings(path, newer)
        path.write_text("{", encoding="utf-8")
        restored, notice = restore_settings(path, old)
        self.assertEqual(restored, newer)
        self.assertIn("备份", notice)
        self.assertEqual(m.read_settings(path), newer)
        with (
            patch.object(Path, "replace", side_effect=OSError("disk")),
            self.assertRaises(OSError),
        ):
            save_settings(path, self.cfg)
        self.assertEqual(m.read_settings(path), newer)

    def test_dialog(self):
        w = m.MainWindow()
        self.addCleanup(w.close)
        w.show()
        errors = []

        def interact():
            d = self.app.activeModalWidget()
            try:
                controls = {b.text(): b for b in d.findChildren(QPushButton)}
                address, model, key = d.findChildren(QLineEdit)
                address.setText(self.cfg["api"])
                model.setText(self.cfg["model"])
                key.setText(self.cfg["key"])
                self.assertEqual(key.echoMode(), QLineEdit.Password)
                d.findChild(QComboBox).setCurrentIndex(1)
                controls["测试连接"].click()
                for _ in range(100):
                    QTest.qWait(20)
                    if controls["测试连接"].isEnabled():
                        break
                self.assertIn(
                    "连接成功", d.findChild(QLabel, "connectionResult").text()
                )
                self.assertFalse(m.CONFIG_PATH.exists())
                self.assertEqual(w.cfg["key"], "")
                with (
                    patch.object(
                        m, "update_settings", side_effect=PermissionError("read only")
                    ),
                    patch.object(m.QMessageBox, "warning"),
                ):
                    controls["保存设置"].click()
                self.assertTrue(d.isVisible())
                self.assertEqual(w.cfg["key"], "")
                controls["保存设置"].click()
            except (AssertionError, KeyError, AttributeError, ValueError) as e:
                errors.append(e)
            finally:
                if d.isVisible():
                    d.reject()

        m.QTimer.singleShot(50, interact)
        w.ui.settings.click()
        if errors:
            raise errors[0]
        w.ui.mode.setCurrentIndex(2)
        w.ui.interval.setValue(3.5)
        w.ui.interval.editingFinished.emit()
        w.close()
        other = m.MainWindow()
        self.addCleanup(other.close)
        for k, v in self.cfg.items():
            self.assertEqual(other.cfg[k], v)
        self.assertEqual(other.ui.mode.currentIndex(), 2)
        self.assertEqual(other.ui.interval.value(), 3.5)

    def test_other_window_does_not_reset_model(self):
        first = m.MainWindow()
        self.addCleanup(first.close)
        second = m.MainWindow()
        self.addCleanup(second.close)
        first.persist("model", **self.cfg)
        second.save_voice()
        self.assertEqual(m.read_settings(m.CONFIG_PATH)["model"], self.cfg["model"])

    def test_cancel_in_flight(self):
        w = m.MainWindow()
        self.addCleanup(w.close)
        w.cfg.update(self.cfg)
        pending = []

        def cancel():
            d = self.app.activeModalWidget()
            controls = {b.text(): b for b in d.findChildren(QPushButton)}
            controls["测试连接"].click()
            controls["取消"].click()

        m.QTimer.singleShot(50, cancel)
        with patch.object(
            w.jobs, "run", side_effect=lambda work, cb: pending.append(cb)
        ):
            w.model_dialog()
        QTest.qWait(50)
        pending[0]((True, "done"), None)
        self.assertFalse(m.CONFIG_PATH.exists())
