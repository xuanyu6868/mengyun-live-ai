"""Collect comments for one browser session, without a second HTTP server."""

import re
import threading
import time
from urllib.parse import urlsplit

from .settings import BASE

PROFILE = BASE / "danmu_profile"

EXTRACT_JS = r"""
() => {
  const results = [];
  const all = document.querySelectorAll('div');
  for (const el of all) {
    const t = (el.innerText || '').trim().replace(/\s+/g, ' ');
    if (!t || t.length < 3 || t.length > 150) continue;
    const isMsg = t.includes('：') || t.includes('进入了直播间');
    if (!isMsg) continue;
    if (t.includes('在线观众') || t.includes('需先登录') || t.includes('欢迎来到直播间')) continue;
    // 叶子行: 子元素里没有重复同样文本的
    let dup = false;
    for (const ch of el.children) {
      if (((ch.innerText || '').trim().replace(/\s+/g, ' ')) === t) { dup = true; break; }
    }
    if (dup) continue;
    results.push(t);
  }
  return results;
}
"""


def normalize_url(arg):
    value = str(arg or "").strip()
    if value.isdigit():
        return "https://live.douyin.com/" + value
    parsed = urlsplit(value if "://" in value else "https://" + value)
    if (
        parsed.scheme != "https"
        or parsed.netloc not in {"live.douyin.com", "v.douyin.com"}
        or not parsed.path.strip("/")
    ):
        raise ValueError("请填写直播间号或抖音 HTTPS 直播链接")
    return parsed.geturl()


def parse_message(t):
    t = t.strip()
    if "进入了直播间" in t:
        user = t.split("进入了直播间")[0].strip()
        return (user, "enter", "") if user else None
    if "：" in t:
        user, content = t.split("：", 1)
        user, content = user.strip(), content.strip()
        if user and content and not re.match(r"^\*{2,}$", user):
            return (user, "comment", content)
    return None


class Collector:
    def __init__(self):
        self.stopped = threading.Event()
        self.thread = None
        self.status = ""

    def stop(self):
        self.stopped.set()
        self.status = ""

    def start(self, room, live):
        url = normalize_url(room)
        if self.thread and self.thread.is_alive():
            raise ValueError("已有采集任务，请停止后稍候重试")
        self.stopped = threading.Event()
        self.status = "正在启动 Edge"
        self.thread = threading.Thread(target=self._run, args=(url, live, live.session_id), daemon=True)
        self.thread.start()

    def _run(self, url, live, session_id):
        try:
            from playwright.sync_api import sync_playwright

            with sync_playwright() as browser:
                ctx = browser.chromium.launch_persistent_context(
                    str(PROFILE), channel="msedge", headless=False, args=["--mute-audio"]
                )
                try:
                    page = ctx.pages[0] if ctx.pages else ctx.new_page()
                    page.goto(url, wait_until="domcontentloaded", timeout=30000)
                    if self.stopped.wait(5):
                        return
                    seen = dict.fromkeys(page.evaluate(EXTRACT_JS), time.monotonic())
                    self.status = "采集中"
                    while not self.stopped.wait(0.5) and not page.is_closed():
                        texts = page.evaluate(EXTRACT_JS)
                        now = time.monotonic()
                        seen = {t: ts for t, ts in seen.items() if now - ts < 15}
                        fresh = [parse_message(t) for t in dict.fromkeys(texts) if t not in seen]
                        seen.update(dict.fromkeys(texts, now))
                        for item in (x for x in fresh if x):
                            name, kind, text = item
                            if self.stopped.is_set():
                                return
                            live.queue_event(
                                "huifu" if kind == "comment" else "huanying",
                                dict(session_id=session_id, name=name, wen=text),
                            )
                    if not self.stopped.is_set():
                        self.status = "采集窗口已关闭"
                finally:
                    ctx.close()
        except Exception:
            if not self.stopped.is_set():
                self.status = "采集异常，请检查 Edge 和直播间链接"
        finally:
            if self.stopped.is_set():
                self.status = ""
