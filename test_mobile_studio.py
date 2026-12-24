"""Offline checks for the optional phone UI."""

import tempfile
import unittest
from pathlib import Path

from fastapi.testclient import TestClient

from dianlan_server import LocalLiveEngine, Settings, create_app
from test_dianlan_server import FakeBridge


class MobileStudioTest(unittest.TestCase):
    def test_studio_separate_from_root_and_api(self):
        with tempfile.TemporaryDirectory() as d:
            root = Path(d)
            settings = Settings(token="only-for-this-test", password="private-test-password").resolved()
            engine = LocalLiveEngine(settings, bridge=FakeBridge(root), data_dir=root / "data")
            app, _ = create_app(settings, engine)
            with TestClient(app) as client:
                self.assertEqual(client.get("/").json()["health"], "/health")
                response = client.get("/studio")
                self.assertEqual(response.status_code, 200)
                self.assertIn("text/html", response.headers["content-type"])
                self.assertEqual(response.headers["cache-control"], "no-store")
                self.assertIn("直播控制台", response.text)
                self.assertNotIn(settings.token, response.text)
                self.assertNotIn(settings.password, response.text)
                self.assertEqual(client.post("/api/project/lists").status_code, 401)
                self.assertIsNone(engine.active_task_id)
