"""Offline checks for the optional phone UI."""

import tempfile
import unittest
from pathlib import Path

from fastapi.testclient import TestClient

from dianlan_server import LocalLiveEngine, Settings, create_app
from tests.test_dianlan_server import FakeBridge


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


class BrowserFlowTest(unittest.TestCase):
    def test_live_room_with_websocket_and_http_fallback(self):
        """Use an actual HTTP server, synthetic media events, and a disposable room."""
        import os
        import shutil
        import socket
        import threading
        import time

        import uvicorn
        from playwright.sync_api import sync_playwright

        executable = os.environ.get("CHROMIUM_EXECUTABLE") or shutil.which("google-chrome") or shutil.which("msedge")
        if not executable and Path("/usr/lib/chromium/chromium").is_file():
            executable = shutil.which("chromium")
        if not executable:
            self.skipTest("未安装系统 Chromium 或 Edge")
        with tempfile.TemporaryDirectory() as d, socket.socket() as sock, sync_playwright() as pw:
            sock.bind(("127.0.0.1", 0))
            origin = f"http://127.0.0.1:{sock.getsockname()[1]}"
            root = Path(d)
            settings = Settings(token="browser-flow-test", password="测试账号密码", public_base_url=origin).resolved()
            engine = LocalLiveEngine(settings, bridge=FakeBridge(root), data_dir=root / "data")
            engine.qa_path = root / "answers.json"
            engine.qa_path.write_text('{"价格":["双人套餐三十九元。"],"预约":["周末需要预约。"]}', encoding="utf-8")
            app, _ = create_app(settings, engine)
            server = uvicorn.Server(uvicorn.Config(app, log_level="error"))
            thread = threading.Thread(target=server.run, kwargs={"sockets": [sock]}, daemon=True)
            thread.start()
            try:
                deadline = time.monotonic() + 5
                while not server.started and time.monotonic() < deadline:
                    time.sleep(.02)
                self.assertTrue(server.started)
                browser = pw.chromium.launch(executable_path=executable)
                page = browser.new_page(viewport={"width": 390, "height": 844})
                page.set_default_timeout(6000)
                errors = []
                page.on("pageerror", lambda exc: errors.append(str(exc)))
                page.add_init_script("""window.Audio=class {
                    constructor(src){this.src=src}
                    play(){return Promise.resolve()}
                    pause(){}
                }""")

                def wait_for(condition):
                    deadline = time.monotonic() + 8
                    while time.monotonic() < deadline:
                        if page.evaluate(f"Boolean({condition})"):
                            return
                        page.wait_for_timeout(50)
                    self.fail(f"未达到 {condition}，页面异常 {errors}")

                def click(key):
                    page.locator(f'[data-act="{key}"]:visible').first.click()

                def fill(key, value):
                    page.locator(f'[data-bind="{key}"]:visible').fill(value)

                page.goto(origin + "/studio")
                fill("_account", settings.account)
                fill("_pass", settings.password)
                click("signin")
                fill("title", "联调直播间")
                click("go:scripts")
                click("go:write")
                fill("product", "双人套餐")
                click("generate")
                click("useDraft")
                click("stash")
                click("confirm")
                click("start")
                click("startNow")
                wait_for("online && media && now.length>0")
                first = engine.session_id
                self.assertTrue(first)
                click("pause")
                wait_for("paused")
                click("pause")
                for i, (question, answer) in enumerate([("价格多少", "双人套餐三十九元"), ("需要预约吗", "周末需要预约")]):
                    if i:
                        page.evaluate("socket.close()")
                        wait_for("!online")
                        page.evaluate("media.onended()")
                    click("comment")
                    fill("_question", question)
                    click("send")
                    page.get_by_text(answer, exact=False).first.wait_for()
                    wait_for("waiting.some(x=>x.priority)||playState==='互动播报'")
                click("reconnect")
                wait_for("online")
                page.evaluate("socket.close()")
                wait_for("!online")
                click("end")
                click("stop")
                wait_for("!isActive")
                self.assertIsNone(engine.active_task_id)
                click("quick:0")
                click("startNow")
                wait_for("online && media")
                self.assertNotEqual(engine.session_id, first)
                click("end")
                click("stop")
                wait_for("!isActive")
                self.assertIsNone(engine.active_task_id)
                page.goto(origin + "/manage")
                page.locator('[name="account"]').fill(settings.account)
                page.locator('[name="password"]').fill(settings.password)
                page.locator('#login button').click()
                page.get_by_text("商品与话术", exact=True).click()
                page.locator('#name').fill("双人套餐")
                page.locator('#notes').fill("双人套餐三十九元")
                page.locator('#stages textarea').first.fill("欢迎大家。")
                page.locator('#qa').fill("价格=双人套餐三十九元。")
                page.locator('#save').click()
                page.get_by_text("已保存，可从手机直播搭建页读取").wait_for()
                self.assertEqual(engine.ops.products[0]["stages"][0], "欢迎大家。")
                page.get_by_text("场次复盘", exact=True).click()
                self.assertEqual(page.locator('#history article').count(), 2)
                page.set_viewport_size({"width": 1280, "height": 720})
                # FakeBridge emits mock bytes. Keep the real player, queue and session logic.
                page.evaluate('''() => {
                    const player = document.querySelector('#player');
                    Object.defineProperty(player, 'src', {writable: true, value: ''});
                    player.play = async () => {};
                }''')
                page.click('[data-page=scripts]')
                page.fill('#filename', '试播话术')
                page.fill('#script', '欢迎来到直播间。今天介绍双人套餐。')
                page.click('#useScript')
                page.wait_for_selector('#start')
                self.assertEqual(page.locator('#source').input_value(), 's试播话术')
                page.click('#start')
                page.wait_for_selector('#queueList .track')
                page.click('#pause')
                page.locator('#badge').filter(has_text='已暂停').wait_for()
                page.fill('#say', '插播测试')
                page.click('#speak')
                page.locator('#queueList').get_by_text('插播测试',exact=True).wait_for()
                page.click('#pause')
                page.click('#skip')
                page.locator('#now').filter(has_text='插播测试').wait_for()
                page.fill('#question','价格是多少')
                page.click('#comment button')
                page.locator('#messages').get_by_text('价格是多少').wait_for()
                page.click('#stop')
                page.wait_for_selector('#start')
                self.assertIsNone(engine.active_task_id)
                self.assertEqual(len(engine.ops.history), 3)
                self.assertEqual(errors, [])
                browser.close()
            finally:
                server.should_exit = True
                thread.join(timeout=5)
