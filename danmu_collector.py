# -*- coding: utf-8 -*-
"""
抖音直播间真实弹幕采集器 (网页方案, 无需破解签名)
用法: python danmu_collector.py "https://live.douyin.com/xxxxxxxxxxx"
      python danmu_collector.py 519420090468
      也可填手机分享链接 (v.douyin.com/xxxx), 会自动跳转解析
工作方式:
  用本机 Edge 打开直播间网页 -> 每0.5秒读取页面上的弹幕列表 -> 推给直播程序 (127.0.0.1:8765/danmu)
  独立浏览器配置目录 ./danmu_profile, 扫码登录一次后长期免登 (昵称不脱敏)。
"""
import sys, os, time, json, re, urllib.request
from pathlib import Path

BASE = Path(__file__).parent
PROFILE = BASE / "danmu_profile"
ENDPOINT = os.environ.get("DANMU_ENDPOINT", "http://127.0.0.1:8765/danmu")

# 直连本机接口, 不走系统代理
opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))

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

def post_danmu(user, dtype, content):
    body = json.dumps({"user": user, "type": dtype, "content": content}).encode("utf-8")
    req = urllib.request.Request(ENDPOINT, data=body, headers={"Content-Type": "application/json"})
    with opener.open(req, timeout=5) as r:
        r.read()

def normalize_url(arg):
    if arg.startswith("http"):
        return arg
    if arg.isdigit():
        return f"https://live.douyin.com/{arg}"
    return "https://" + arg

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

def main():
    sys.stdout.reconfigure(encoding="utf-8", errors="replace")
    try:
        from playwright.sync_api import sync_playwright
    except ImportError:
        print("缺少依赖 playwright, 请先运行: pip install playwright\n(不需要执行 playwright install 下载浏览器, 默认使用Windows自带Edge)", flush=True)
        sys.exit(2)

    room = sys.argv[1] if len(sys.argv) > 1 else input("粘贴你的抖音直播间链接: ").strip()
    url = normalize_url(room)
    print(f"[采集器] 打开 {url}", flush=True)

    with sync_playwright() as p:
        try:
            ctx = p.chromium.launch_persistent_context(
                str(PROFILE),
                channel="msedge",
                headless=False,
                viewport={"width": 1280, "height": 900},
                args=["--mute-audio", "--no-proxy-server", "--disable-blink-features=AutomationControlled"],
            )
        except Exception as e:
            print("启动 Edge 浏览器失败, 请确认本机已安装 Microsoft Edge: " + str(e)[:200], flush=True)
            sys.exit(3)
        page = ctx.pages[0] if ctx.pages else ctx.new_page()
        page.goto(url, wait_until="domcontentloaded", timeout=60000)
        time.sleep(8)
        print(f"[采集器] 当前页面: {page.title()} | {page.url}", flush=True)

        seen = {}
        # 启动时的首屏消息不推送 (都是历史消息)
        try:
            for t in page.evaluate(EXTRACT_JS):
                seen[t] = time.monotonic()
        except Exception:
            pass
        print(f"[采集器] 已忽略首屏历史消息 {len(seen)} 条, 开始监听新弹幕...", flush=True)

        pushed = 0
        last_reload = 0.0
        while True:
            try:
                body = page.inner_text("body")[:2000]
                if "直播已结束" in body or page.is_closed():
                    now = time.time()
                    if now - last_reload > 20:
                        print("[danmu] live ended, auto reconnecting...", flush=True)
                        last_reload = now
                        try:
                            page.reload(wait_until="domcontentloaded", timeout=45000)
                            time.sleep(6)
                            seen = dict.fromkeys(page.evaluate(EXTRACT_JS), time.monotonic())
                        except Exception as e2:
                            print(f"[danmu] reload err: {type(e2).__name__}", flush=True)
                    time.sleep(3)
                    continue
                texts = page.evaluate(EXTRACT_JS)
                now = time.monotonic()
                seen = {t: ts for t, ts in seen.items() if now - ts < 15}
                fresh = [parse_message(t) for t in dict.fromkeys(texts) if t not in seen]
                seen.update(dict.fromkeys(texts, now))
                comments = [m for m in fresh if m and m[1] == "comment"]
                events = [m for m in fresh if m and m[1] != "comment"]
                for user, dtype, content in comments[-8:] + events[-1:]:
                    try:
                        post_danmu(user, dtype, content)
                        pushed += 1
                    except Exception as e:
                        print(f"  x push failed (program not running?): {type(e).__name__}", flush=True)
                        continue
                    if dtype == "comment":
                        safe = content.encode("gbk", "ignore").decode("gbk", "ignore")
                        print(f"  -> [{user}] {safe} (pushed={pushed})", flush=True)
            except Exception as e:
                print(f"[采集器] 读取异常: {e}", flush=True)
            time.sleep(0.5)


if __name__ == "__main__":
    main()

