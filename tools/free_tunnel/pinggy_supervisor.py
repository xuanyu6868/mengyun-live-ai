# -*- coding: utf-8 -*-
"""Pinggy 免费纯 TCP 隧道自动守护：断线/60 分钟到期自动重连、更新服务端、重打包并在 ADB 在线时自动安装。"""
from __future__ import annotations

import importlib.util
import json
import os
import pathlib
import re
import subprocess
import sys
import time
import urllib.request

BASE = pathlib.Path(__file__).resolve().parents[2]
STATE_DIR = BASE / "dianlan_data" / "pinggy_tunnel"
STATE_DIR.mkdir(parents=True, exist_ok=True)
OLD_SD = BASE / "dianlan_data" / "free_tunnel"
APK_PATH = BASE / "android_client" / "packages" / "点蓝智能数字人-免费外网穿透.apk"
INFO_PATH = STATE_DIR / "当前外网连接信息.txt"
LOG_PATH = STATE_DIR / "supervisor.log"
NO_WINDOW = 0x08000000

spec = importlib.util.spec_from_file_location("ft", str(BASE / "tools" / "free_tunnel" / "free_tunnel.py"))
ft = importlib.util.module_from_spec(spec)
spec.loader.exec_module(ft)

if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8", errors="replace")


def log(msg: str) -> None:
    line = f"[{time.strftime('%m-%d %H:%M:%S')}] {msg}"
    print(line, flush=True)
    with open(LOG_PATH, "a", encoding="utf-8") as f:
        f.write(line + "\n")


def http_ok(url: str, timeout: int = 12) -> bool:
    try:
        op = urllib.request.build_opener(urllib.request.ProxyHandler({}))
        with op.open(url.rstrip("/") + "/health", timeout=timeout) as r:
            return r.status == 200 and b'"ok":true' in r.read(200)
    except Exception:
        return False


def pinggy_ssh_pids() -> list[int]:
    r = subprocess.run(
        ["powershell", "-NoProfile", "-Command", "Get-CimInstance Win32_Process | Where-Object { $_.Name -eq 'ssh.exe' -and $_.CommandLine -like '*tcp@a.pinggy.io*' } | Select-Object -ExpandProperty ProcessId"],
        capture_output=True, text=True, creationflags=NO_WINDOW,
    )
    return [int(x) for x in r.stdout.split() if x.strip().isdigit()]


def kill_pinggy_ssh() -> None:
    for pid in pinggy_ssh_pids():
        subprocess.run(["taskkill", "/PID", str(pid), "/F"], capture_output=True, creationflags=NO_WINDOW)


def start_tunnel() -> tuple[subprocess.Popen, str]:
    kill_pinggy_ssh()
    time.sleep(1.0)
    kh = OLD_SD / "known_hosts"
    key = OLD_SD / "lhr_key"
    log_path = STATE_DIR / "ssh_tunnel.log"
    f = open(log_path, "w", encoding="utf-8")
    args = [
        "ssh.exe", "-T", "-i", str(key), "-o", "IdentitiesOnly=yes",
        "-o", "StrictHostKeyChecking=no", "-o", f"UserKnownHostsFile={kh}",
        "-o", "ServerAliveInterval=20", "-o", "ServerAliveCountMax=3",
        "-o", "BatchMode=yes", "-o", "ExitOnForwardFailure=yes",
        "-p", "443", "-R0:127.0.0.1:8766", "tcp@a.pinggy.io",
    ]
    p = subprocess.Popen(args, stdin=subprocess.DEVNULL, stdout=f, stderr=subprocess.STDOUT, creationflags=NO_WINDOW)
    f.close()
    deadline = time.time() + 40
    while time.time() < deadline:
        txt = log_path.read_text(encoding="utf-8", errors="replace")
        m = re.search(r"tcp://[a-zA-Z0-9.-]+:\d+", txt)
        if m:
            return p, m.group(0).replace("tcp://", "http://")
        if p.poll() is not None:
            break
        time.sleep(1.0)
    raise RuntimeError("获取 Pinggy TCP 公网地址超时: " + log_path.read_text(encoding="utf-8", errors="replace")[-400:])


def ensure_adb() -> None:
    adb = pathlib.Path(os.environ.get("LOCALAPPDATA", "")) / "Android" / "Sdk" / "platform-tools" / "adb.exe"
    if not adb.is_file():
        return
    r = subprocess.run([str(adb), "devices"], capture_output=True, text=True, creationflags=NO_WINDOW)
    if "\tdevice" in r.stdout:
        return
    m = subprocess.run([str(adb), "mdns", "services"], capture_output=True, text=True, creationflags=NO_WINDOW).stdout
    mm = re.search(r"(\d+\.\d+\.\d+\.\d+:\d+)", m)
    if mm:
        subprocess.run([str(adb), "connect", mm.group(1)], capture_output=True, timeout=10, creationflags=NO_WINDOW)
        time.sleep(2)


def apply_url(public_url: str, server: subprocess.Popen | None) -> tuple[subprocess.Popen, str]:
    creds = ft.load_creds()
    cfg = json.loads((BASE / "dianlan_config.json").read_text(encoding="utf-8-sig"))
    account = cfg.get("account", "13800000000")
    server = ft.start_server(public_url, creds["password"], creds["token"])
    script = BASE / "android_client" / "tools" / "build_local_client.py"
    r = subprocess.run([sys.executable, str(script), "--server", public_url, "--output", str(APK_PATH)], cwd=str(BASE), capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=240)
    if r.returncode != 0:
        raise RuntimeError("APK 重打包失败")
    ensure_adb()
    adb_msg = ft.auto_install_apk()
    write_info(public_url, account, creds["password"], adb_msg)
    log("已同步新地址到服务端与 APK: " + public_url)
    return server, adb_msg


def write_info(public_url: str, account: str, password: str, adb_msg: str) -> None:
    txt = (
        "梦云 AI - Pinggy 免费纯 TCP 外网连接信息\n"
        + "=" * 44 + "\n"
        + f"外网地址: {public_url}\n"
        + f"WebSocket: {public_url.replace('http://', 'ws://')}/ws\n"
        + f"登录账号: {account}\n"
        + f"登录密码: {password}\n"
        + f"APK 路径: {APK_PATH}\n"
        + f"ADB 安装结果: {adb_msg}\n\n"
        + "注意: Pinggy 免费匿名隧道单次约 60 分钟到期，守护进程会自动重连并生成新地址。\n"
        + "若手机连着 ADB，新 APK 会自动安装；若手机在外地未连 ADB，地址变更后需重新安装新 APK。\n"
        + "纯 TCP 模式为 HTTP/ws 明文传输（已使用强随机 Token 和登录密码），适合免费临时外网使用。\n"
    )
    INFO_PATH.write_text(txt, encoding="utf-8")


def main() -> None:
    log("启动 Pinggy TCP 守护进程")
    public_url = ""
    server = None
    # 优先接管当前已经跑通且手机正在使用的隧道，避免打断
    old_url_file = OLD_SD / "pinggy_tcp_url.txt"
    if old_url_file.is_file() and pinggy_ssh_pids() and not server_running_with_url(old_url_file.read_text().strip()):
        # 若服务端当前未绑定该 URL 才走 apply_url，否则直接接管
        pass
    if old_url_file.is_file() and pinggy_ssh_pids():
        cand = old_url_file.read_text().strip()
        if http_ok(cand):
            public_url = cand
            log(f"接管现有在线隧道: {public_url}")

    fail_count = 0
    last_check = 0.0
    while True:
        time.sleep(5)
        try:
            # 本地服务存活检查
            local_ok = False
            try:
                op = urllib.request.build_opener(urllib.request.ProxyHandler({}))
                with op.open("http://127.0.0.1:8766/health", timeout=3) as r:
                    local_ok = r.status == 200
            except Exception:
                pass

            now = time.time()
            if not public_url or not pinggy_ssh_pids():
                log("隧道未运行，正在重新建立...")
                try:
                    _, public_url = start_tunnel()
                    server, _ = apply_url(public_url, None)
                    fail_count = 0
                    continue
                except Exception as e:
                    log(f"重建隧道失败，15 秒后重试: {e}")
                    time.sleep(15)
                    continue

            if not local_ok:
                log("本地服务未响应，重启本地服务...")
                creds = ft.load_creds()
                server = ft.start_server(public_url, creds["password"], creds["token"])
                fail_count = 0
                continue

            if now - last_check >= 25:
                last_check = now
                if http_ok(public_url, timeout=15):
                    fail_count = 0
                else:
                    fail_count += 1
                    log(f"公网地址健康检查失败 ({fail_count}/3): {public_url}")
                    if fail_count >= 3:
                        log("公网隧道持续不可达，主动重建新隧道...")
                        _, public_url = start_tunnel()
                        server, _ = apply_url(public_url, None)
                        fail_count = 0
        except Exception as e:
            log(f"守护循环异常（下轮继续）: {e}")


def server_running_with_url(url: str) -> bool:
    try:
        op = urllib.request.build_opener(urllib.request.ProxyHandler({}))
        with op.open("http://127.0.0.1:8766/", timeout=3) as r:
            d = json.loads(r.read().decode("utf-8"))
            return d.get("http") == url
    except Exception:
        return False


if __name__ == "__main__":
    main()