# -*- coding: utf-8 -*-
"""梦云本地服务器 - 免费外网穿透（localhost.run 免注册方案）自动守护脚本。

不修改根目录 dianlan_config.json；通过命令行参数和环境变量给服务端下发公网地址与强密码。
"""
from __future__ import annotations

import asyncio
import json
import os
import pathlib
import re
import secrets
import shutil
import string
import subprocess
import sys
import time
import urllib.request

BASE = Path(__file__).resolve().parents[2] if False else pathlib.Path(__file__).resolve().parents[2]
STATE_DIR = BASE / "dianlan_data" / "free_tunnel"
STATE_DIR.mkdir(parents=True, exist_ok=True)
KEY_PATH = STATE_DIR / "lhr_key"
KNOWN_HOSTS = STATE_DIR / "known_hosts"
CREDS_PATH = STATE_DIR / "credentials.json"
STATE_PATH = STATE_DIR / "tunnel_state.json"
INFO_PATH = STATE_DIR / "当前外网连接信息.txt"
APK_OUTPUT = BASE / "android_client" / "packages" / "点蓝智能数字人-免费外网穿透.apk"
NO_WINDOW = 0x08000000
if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8", errors="replace")


def log(msg: str) -> None:
    line = f"[{time.strftime('%H:%M:%S')}] {msg}"
    print(line, flush=True)


def load_creds() -> dict:
    if CREDS_PATH.exists():
        data = json.loads(CREDS_PATH.read_text(encoding="utf-8"))
        if data.get("password") and data.get("token"):
            return data
    alphabet = string.ascii_letters + string.digits
    password = "My" + "".join(secrets.choice(alphabet) for _ in range(8))
    creds = {"password": password, "token": secrets.token_hex(20)}
    CREDS_PATH.write_text(json.dumps(creds, ensure_ascii=False, indent=2), encoding="utf-8")
    return creds


def ps_processes() -> list[dict]:
    r = subprocess.run(
        ["powershell", "-NoProfile", "-Command", "Get-CimInstance Win32_Process | Select-Object ProcessId,CommandLine | ConvertTo-Json -Compress"],
        capture_output=True, text=True, timeout=20, creationflags=NO_WINDOW,
    )
    if not r.stdout.strip():
        return []
    data = json.loads(r.stdout)
    return data if isinstance(data, list) else [data]


def kill_matching(must_contain: list[str]) -> None:
    me = os.getpid()
    for proc in ps_processes():
        cmdline = proc.get("CommandLine") or ""
        pid = int(proc.get("ProcessId") or 0)
        if pid and pid != me and all(s in cmdline for s in must_contain):
            subprocess.run(["taskkill", "/PID", str(pid), "/F"], capture_output=True, creationflags=NO_WINDOW)
            log(f"已停止旧进程 PID={pid}")


def http_open(url: str, method: str = "GET", payload: dict | None = None, timeout: int = 25, direct: bool = True):
    handlers = [urllib.request.ProxyHandler({})] if direct else []
    opener = urllib.request.build_opener(*handlers)
    data = None
    headers = {"User-Agent": "okhttp/4.12.0"}
    if payload is not None:
        data = json.dumps(payload).encode("utf-8")
        headers["Content-Type"] = "application/json"
    req = urllib.request.Request(url, data=data, headers=headers, method=method)
    return opener.open(req, timeout=timeout)


def wait_local_health(timeout: float = 20.0) -> bool:
    deadline = time.time() + timeout
    while time.time() < deadline:
        try:
            with http_open("http://127.0.0.1:8766/health", timeout=3) as r:
                if r.status == 200:
                    return True
        except Exception:
            pass
        time.sleep(0.5)
    return False


def start_server(public_url: str, password: str, token: str) -> subprocess.Popen:
    kill_matching(["dianlan_server.py"])
    time.sleep(1.0)
    py = BASE / ".venv" / "Scripts" / "python.exe"
    if not py.is_file():
        py = pathlib.Path(sys.executable)
    env = os.environ.copy()
    env["DIANLAN_PASSWORD"] = password
    env["DIANLAN_TOKEN"] = token
    env["DIANLAN_PUBLIC_BASE_URL"] = public_url
    out = open(STATE_DIR / "server.out.log", "ab")
    err = open(STATE_DIR / "server.err.log", "ab")
    p = subprocess.Popen(
        [str(py), "dianlan_server.py", "--public-base-url", public_url, "--continuous-narration"],
        cwd=str(BASE), env=env, stdout=out, stderr=err, creationflags=NO_WINDOW,
    )
    out.close()
    err.close()
    STATE_DIR.joinpath("server.pid").write_text(str(p.pid))
    if not wait_local_health():
        raise RuntimeError("本地服务启动后健康检查未通过")
    log(f"本地服务已用外网地址启动 PID={p.pid}")
    return p


def ensure_ssh_key() -> None:
    if not KEY_PATH.exists():
        subprocess.run(["ssh-keygen", "-t", "ed25519", "-N", "", "-f", str(KEY_PATH), "-q"], check=True, capture_output=True)


def start_ssh() -> subprocess.Popen:
    ensure_ssh_key()
    log_path = STATE_DIR / "ssh_tunnel.log"
    f = open(log_path, "w", encoding="utf-8")
    args = [
        "ssh.exe", "-T",
        "-i", str(KEY_PATH), "-o", "IdentitiesOnly=yes",
        "-o", "StrictHostKeyChecking=no", "-o", f"UserKnownHostsFile={KNOWN_HOSTS}",
        "-o", "ServerAliveInterval=20", "-o", "ServerAliveCountMax=3",
        "-o", "BatchMode=yes", "-o", "ExitOnForwardFailure=yes",
        "-R", "80:127.0.0.1:8766", "localhost.run",
    ]
    p = subprocess.Popen(args, stdin=subprocess.DEVNULL, stdout=f, stderr=subprocess.STDOUT, creationflags=NO_WINDOW)
    f.close()
    STATE_DIR.joinpath("ssh.pid").write_text(str(p.pid))
    return p


def read_ssh_url() -> str | None:
    txt = (STATE_DIR / "ssh_tunnel.log").read_text(encoding="utf-8", errors="replace")
    m = re.search(r"https://[a-zA-Z0-9-]+\.app\.lhr\.life", txt)
    return m.group(0) if m else None


def wait_ssh_url(p: subprocess.Popen, timeout: float = 45.0) -> str:
    deadline = time.time() + timeout
    while time.time() < deadline:
        url = read_ssh_url()
        if url:
            return url
        if p.poll() is not None:
            raise RuntimeError("SSH 隧道提前退出: " + (STATE_DIR / "ssh_tunnel.log").read_text(encoding="utf-8", errors="replace")[-600:])
        time.sleep(1.0)
    raise RuntimeError("等待公网域名分配超时: " + (STATE_DIR / "ssh_tunnel.log").read_text(encoding="utf-8", errors="replace")[-600:])


def build_apk(public_url: str) -> None:
    script = BASE / "android_client" / "tools" / "build_local_client.py"
    log("开始打包指向外网地址的新 APK...")
    r = subprocess.run(
        [sys.executable, str(script), "--server", public_url, "--output", str(APK_OUTPUT)],
        cwd=str(BASE), capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=240,
    )
    (STATE_DIR / "apk_build.log").write_text(r.stdout + "\n" + r.stderr, encoding="utf-8")
    if r.returncode != 0:
        raise RuntimeError(f"APK 打包失败，详见 {STATE_DIR / 'apk_build.log'}")
    log(f"APK 已生成: {APK_OUTPUT}")


def adb_devices() -> list[str]:
    adb = shutil.which("adb") or str(pathlib.Path(os.environ.get("LOCALAPPDATA", "")) / "Android" / "Sdk" / "platform-tools" / "adb.exe")
    if not pathlib.Path(adb).is_file():
        return []
    r = subprocess.run([adb, "devices"], capture_output=True, text=True, timeout=15, creationflags=NO_WINDOW)
    serials = []
    for line in r.stdout.splitlines()[1:]:
        parts = line.strip().split()
        if len(parts) == 2 and parts[1] == "device":
            serials.append(parts[0])
    return serials, adb  # type: ignore[return-value]


def auto_install_apk() -> str:
    serials, adb = adb_devices()
    if not serials:
        return "当前未检测到 ADB 连接的手机，已跳过自动安装。"
    results = []
    for serial in serials:
        r = subprocess.run([adb, "-s", serial, "install", "-r", str(APK_OUTPUT)], capture_output=True, text=True, timeout=180, creationflags=NO_WINDOW)
        ok = r.returncode == 0 and "Success" in (r.stdout + r.stderr)
        results.append(f"{serial}: {'安装成功' if ok else '安装失败（若提示签名冲突需先卸载旧版） ' + (r.stdout + r.stderr)[-200:]}")
    return "\n".join(results)


async def verify_ws(public_url: str, token: str) -> bool:
    import websockets
    ws_url = public_url.replace("https://", "wss://").replace("http://", "ws://") + "/ws"
    async with websockets.connect(ws_url, open_timeout=20, proxy=None) as ws:
        await ws.send(json.dumps({"type": "probe", "token": token}))
        deadline = time.time() + 20
        while time.time() < deadline:
            raw = await asyncio.wait_for(ws.recv(), timeout=max(1, deadline - time.time()))
            msg = json.loads(raw)
            if msg.get("event") == "probe.result":
                return bool(msg.get("ok"))
    return False


def verify_all(public_url: str, account: str, password: str, token: str) -> list[str]:
    results = []
    with http_open(public_url + "/health", direct=True, timeout=25) as r:
        body = json.loads(r.read().decode("utf-8"))
        assert body.get("ok") is True
    results.append("1. 公网 HTTPS /health 直连测试通过（200）")
    with http_open(public_url + "/api/Login/in", method="POST", payload={"account": account, "password": password}, direct=True, timeout=25) as r:
        body = json.loads(r.read().decode("utf-8"))
        ws_url = body.get("data", {}).get("realtime", {}).get("websocket_url")
        assert body.get("data", {}).get("token") == token and ws_url == public_url.replace("https://", "wss://") + "/ws", f"登录返回异常: {body}"
    results.append(f"2. 公网登录接口测试通过，返回实时通道地址 {ws_url}")
    ok_ws = asyncio.run(verify_ws(public_url, token))
    assert ok_ws
    results.append("3. 公网 WebSocket（wss）连接与 Token 鉴权测试通过")
    return results


def save_state(public_url: str, server_pid: int, ssh_pid: int) -> None:
    STATE_PATH.write_text(json.dumps({"public_url": public_url, "server_pid": server_pid, "ssh_pid": ssh_pid}, indent=2), encoding="utf-8")


def write_info(public_url: str, account: str, password: str, verify_lines: list[str], adb_msg: str) -> None:
    lines = [
        "梦云 AI - 免费外网穿透当前连接信息",
        "=" * 40,
        f"外网地址 (APK 服务器地址): {public_url}",
        f"实时通道 (WebSocket): {public_url.replace('https://', 'wss://')}/ws",
        f"手机 APP 登录账号: {account}",
        f"手机 APP 登录密码: {password}",
        f"APK 安装包路径: {APK_OUTPUT}",
        "",
        "验证结果:",
        *verify_lines,
        adb_msg,
        "",
        "说明: 免费匿名隧道会定期换域名；本守护脚本检测到换域名会自动改配置并重打包 APK。",
        "手机若不在电脑旁用 ADB 连接，域名变了就需要重新安装这个 APK。",
    ]
    INFO_PATH.write_text("\n".join(lines), encoding="utf-8")


def main() -> None:
    creds = load_creds()
    cfg = json.loads((BASE / "dianlan_config.json").read_text(encoding="utf-8-sig"))
    account = cfg.get("account", "13800000000")

    # 清理旧的隧道进程
    kill_matching(["ssh.exe", "localhost.run", str(KEY_PATH)])

    ssh = start_ssh()
    public_url = wait_ssh_url(ssh)
    log(f"获得免费公网域名: {public_url}")

    # 若 8766 已有本地服务先确认或重启为公网配置
    server = start_server(public_url, creds["password"], creds["token"])
    verify_lines = verify_all(public_url, account, creds["password"], creds["token"])
    log("外网链路三项验证全部通过")

    build_apk(public_url)
    adb_msg = auto_install_apk()
    log(adb_msg)
    write_info(public_url, account, creds["password"], verify_lines, adb_msg)
    save_state(public_url, server.pid, ssh.pid)

    if "--once" in sys.argv:
        print(INFO_PATH.read_text(encoding="utf-8"), flush=True)
        return

    log("进入后台守护模式（按 Ctrl+C 退出）...")
    while True:
        time.sleep(5)
        ssh_url = read_ssh_url()
        if ssh.poll() is not None:
            log("检测到 SSH 隧道断开，正在重连...")
            try:
                ssh = start_ssh()
                new_url = wait_ssh_url(ssh)
            except Exception as e:
                log(f"重连失败，10 秒后重试: {e}")
                time.sleep(10)
                continue
        elif not ssh_url or not ssh_url.startswith("https://"):
            continue
        else:
            new_url = ssh_url

        # 检查本地服务是否还在
        server_alive = False
        try:
            with http_open("http://127.0.0.1:8766/health", timeout=3) as r:
                server_alive = r.status == 200
        except Exception:
            pass

        if new_url != public_url or not server_alive:
            log(f"地址变化或服务重启 ({public_url} -> {new_url})，更新服务与 APK...")
            public_url = new_url
            try:
                server = start_server(public_url, creds["password"], creds["token"])
                verify_lines = verify_all(public_url, account, creds["password"], creds["token"])
                build_apk(public_url)
                adb_msg = auto_install_apk()
                write_info(public_url, account, creds["password"], verify_lines, adb_msg)
                save_state(public_url, server.pid, ssh.pid)
                log("域名变更后的服务与 APK 已全部自动更新")
            except Exception as e:
                log(f"自动更新过程出错（下轮继续重试）: {e}")


if __name__ == "__main__":
    main()