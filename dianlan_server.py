"""Start the local server. Keep the public entry points for scripts and integrations."""

import argparse
from dataclasses import replace
from pathlib import Path

import uvicorn

from backend.api import create_app
from backend.engine import REPLY_LIMIT, LocalLiveEngine, LocalServices
from backend.settings import DEFAULT_CONFIG_PATH, Settings, load_settings

DesktopBridge = LocalServices  # Compatibility for existing integration imports.
__all__ = [
    "create_app",
    "Settings",
    "load_settings",
    "DesktopBridge",
    "LocalServices",
    "LocalLiveEngine",
    "REPLY_LIMIT",
]


def main() -> None:
    parser = argparse.ArgumentParser(description="梦云点蓝 APK 本地兼容服务器")
    parser.add_argument("--config", type=Path, default=DEFAULT_CONFIG_PATH)
    parser.add_argument("--host")
    parser.add_argument("--port", type=int)
    parser.add_argument("--public-base-url")
    parser.add_argument("--continuous-narration", action="store_true", help="按长块连续合成主播参考话术")
    parser.add_argument("--open", action="store_true", help="启动后打开浏览器控制台")
    parser.add_argument("--check", action="store_true", help="只检查配置并打印 APK 连接地址")
    args = parser.parse_args()
    settings = load_settings(args.config)
    overrides = {
        key: value
        for key, value in {
            "host": args.host,
            "port": args.port,
            "public_base_url": args.public_base_url,
            "continuous_narration": True if args.continuous_narration else None,
        }.items()
        if value is not None
    }
    if overrides:
        settings = replace(settings, **overrides).resolved()
    print("梦云点蓝本地服务器")
    print("APK HTTP:", settings.public_base_url)
    print("APK WebSocket:", settings.websocket_url)
    print("电脑控制台:", f"http://127.0.0.1:{settings.port}/manage")
    print("登录账号:", settings.account)
    if args.check:
        return
    from preferences import config_path, restore_settings

    _, message = restore_settings(config_path(), Path(__file__).parent / "修复版配置.json")
    if message:
        print(message)
    app, _ = create_app(settings)
    if args.open:
        import socket
        import threading
        import webbrowser

        def open_console():
            for _ in range(40):
                try:
                    with socket.create_connection(("127.0.0.1", settings.port), timeout=0.2):
                        webbrowser.open(f"http://127.0.0.1:{settings.port}/manage")
                    return
                except OSError:
                    import time

                    time.sleep(0.25)

        threading.Thread(target=open_console, daemon=True).start()
    uvicorn.run(app, host=settings.host, port=settings.port, access_log=False, log_level="info")


if __name__ == "__main__":
    main()
