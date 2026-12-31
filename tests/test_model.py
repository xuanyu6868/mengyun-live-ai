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

from model_service import probe_model
from preferences import read_settings, restore_settings, save_settings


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
        self.root = Path(t.name)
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
        path = self.root / "user" / "settings.json"
        old = self.root / "修复版配置.json"
        old.write_text(json.dumps(self.cfg), encoding="utf-8-sig")
        self.assertEqual(restore_settings(path, old)[0], self.cfg)
        newer = {**self.cfg, "model": "newer"}
        save_settings(path, newer)
        path.write_text("{", encoding="utf-8")
        restored, notice = restore_settings(path, old)
        self.assertEqual(restored, newer)
        self.assertIn("备份", notice)
        self.assertEqual(read_settings(path), newer)
        with (
            patch.object(Path, "replace", side_effect=OSError("disk")),
            self.assertRaises(OSError),
        ):
            save_settings(path, self.cfg)
        self.assertEqual(read_settings(path), newer)
