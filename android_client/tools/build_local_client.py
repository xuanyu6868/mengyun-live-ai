#!/usr/bin/env python3
"""Build the signed Android client with local deployment settings."""

from __future__ import annotations

import argparse
import getpass
import hashlib
import os
import shutil
import subprocess
import sys
import zipfile
from pathlib import Path
import urllib.request
from urllib.parse import urlsplit

if __package__:
    from . import client_link, dianlan_theme
else:
    import client_link
    import dianlan_theme

BASE = Path(__file__).resolve().parent
PROJECT_DIR = BASE.parent
PACKAGES_DIR = PROJECT_DIR / "packages"
BUILD_DIR = PROJECT_DIR / "build"
DEFAULT_INPUT = PACKAGES_DIR / "dianlan-base.apk"
BASE_APK_URL = "https://github.com/xuanyu6868/mengyun-live-ai/releases/download/apk-20261224/dianlan-base.apk"
BASE_APK_SHA256 = "ac101a6dd73290b774bf7146b813736168005a213cd6185cce28f48e60c90f41"
RELEASE_INPUT = PACKAGES_DIR / "dianlan-mengyun-local-20261224.apk"
RELEASE_SHA256 = "5db4c11ab4fcc01d6f5ec8b9eb7b05298cf61ac1ff3f6f039eef6490b9ff97e9"
DEFAULT_OUTPUT = PACKAGES_DIR / "点蓝智能数字人-高级设置-v2.apk"
BUSINESS_JS = "assets/apps/__UNI__53D40B4/www/app-service.js"
ORIGINAL_HTTP = "https://wurenzhibo.30k.cc"
ORIGINAL_WS = "wss://wurenzhibo.30k.cc/ws"
ORIGINAL_SUBMIT = "https://max.30k.cc/api/sv.liveTask/submitTaskRecord"
CREATE_BUTTON_ORIGINAL = 'const E=e.ref(!1),N=e.ref(!1),x=e.ref("")'
CREATE_BUTTON_FIXED = 'const E=e.ref(!0),N=e.ref(!1),x=e.ref("")'
LOG_FUNCTION_ORIGINAL = 'function n(e,t,...n){uni.__log__?uni.__log__(e,t,...n):console[e].apply(console,[...n,t])}'
LOG_FUNCTION_FIXED = 'function n(e,t,...n){try{if(e!=="log"&&"undefined"!=typeof I&&I&&/douyin-client|danmu.ts|socket.ts/.test(t))try{uni.request({url:I+"/api/local/client-log",method:"POST",header:{"Content-Type":"application/json"},data:{level:e,location:t,args:n}})}catch{}uni.__log__?uni.__log__(e,t,...n):console[e].apply(console,[...n,t])}catch{}}'
FLOAT_UI_REPLACEMENTS = (
    ('setBackgroundColor(p.parseColor("#1a0f2e")),b.', 'setBackgroundColor(p.parseColor("#101620")),b.'),
    ('setBackgroundColor(e.parseColor("#1a0f2e"))', 'setBackgroundColor(e.parseColor("#101620"))'),
    ('setBackgroundColor(p.parseColor("#1a0f2e")),ct.', 'setBackgroundColor(p.parseColor("#101620")),ct.'),
    ('setBackgroundColor(p.parseColor("#1a0f2e")),at.', 'setBackgroundColor(p.parseColor("#101620")),at.'),
    ('E.setColor(p.parseColor("#a855f7"))', 'E.setColor(p.parseColor("#214059"))'),
    ('x.setColor(p.parseColor("#ef4444"))', 'x.setColor(p.parseColor("#52f1d2"))'),
    ('V.setBackgroundColor(p.parseColor("#ef4444"))', 'V.setBackgroundColor(p.parseColor("#52f1d2"))'),
    ('setHintTextColor(p.parseColor("#4d4d4d"))', 'setHintTextColor(p.parseColor("#94a5be"))'),
    ('setBackgroundColor(p.parseColor("#150d24"))', 'setBackgroundColor(p.parseColor("#090f19"))'),
    ('setBackgroundColor(p.parseColor("#2a1a4a"))', 'setBackgroundColor(p.parseColor("#163938"))'),
    ('setBackgroundColor(p.parseColor("#3a1a1a"))', 'setBackgroundColor(p.parseColor("#301e2b"))'),
    ('de.setBackgroundColor(p.parseColor("#ef4444"))', 'de.setBackgroundColor(p.parseColor("#9d304e"))'),
    ('bt({width:400,height:340,x:20,y:100})', 'bt({width:620,height:470,x:40,y:100})'),
    ('k("AI直播中",14,"#ffffff"', 'k("AI直播中",18,"#55efcf"'),
    ('k("0",14,"#ffffff"', 'k("0",17,"#ffffff"'),
    ('i=k(e,11,"#888888"', 'i=k(e,14,"#b8c6db"'),
    ('k("直播间地址",11,"#888888")', 'k("直播间地址",14,"#b8c6db")'),
    ('S(F,g(72),g(36))', 'S(F,g(150),g(44))'),
    ('Xe.setTextSize(12)', 'Xe.setTextSize(15)'),
    ('k("粘贴",12,"#c084fc"', 'k("粘贴",15,"#55efcf"'),
    ('k("清空",12,"#f87171"', 'k("清空",15,"#ff8997"'),
    ('S(U,w,g(36))', 'S(U,w,g(44))'),
    ('S(z,w,g(36),0', 'S(z,w,g(44),0'),
    ('S(Xe,0,g(36),1', 'S(Xe,0,g(44),1'),
    ('S(M,y,g(48))', 'S(M,y,g(56))'),
    ('k("弹幕连接",11,"#888888")', 'k("弹幕连接",14,"#b8c6db")'),
    ('S(Ge,g(72),g(28))', 'S(Ge,g(150),g(36))'),
    ('k("未连接",12,"#666666")', 'k("未连接",15,"#a5b5ce")'),
    ('k("立即打断话术",11,"#888888")', 'k("立即打断话术",14,"#b8c6db")'),
    ('S(K,g(72),g(28))', 'S(K,g(150),g(36))'),
    ('k("立即插播",12,"#666666")', 'k("立即插播",15,"#a5b5ce")'),
    ('k("话术播放",11,"#888888")', 'k("话术播放",14,"#b8c6db")'),
    ('S(ne,g(72),g(28))', 'S(ne,g(150),g(36))'),
    ('k("播放中",12,"#86efac")', 'k("播放中",15,"#55efcf")'),
    ('S(W,y,g(40))', 'S(W,y,g(48))'),
    ('S(Z,y,g(40))', 'S(Z,y,g(48))'),
    ('S(te,y,g(40))', 'S(te,y,g(48))'),
    ('S(T,y,g(44))', 'S(T,y,g(52))'),
    ('S(t,0,g(48),1', 'S(t,0,g(68),1'),
    ('S(L,y,g(64))', 'S(L,y,g(84))'),
    ('k("关闭直播",13,"#ffffff"', 'k("关闭直播",16,"#ffffff"'),
    ('S(de,y,g(44),0', 'S(de,y,g(52),0'),
    ('const e=20,t=280,o=360,i=Math.max(e,vt/mt-t-e),r=Math.max(e,gt/mt-o-e)',
     'const e=20,t=$e.w,o=$e.h,i=Math.max(e,vt/mt-t-e),r=Math.max(e,gt/mt-o-e)'),
)


def run(command: list[str], password: str | None = None) -> subprocess.CompletedProcess[str]:
    env = dict(os.environ)
    if password is not None:
        env["DIANLAN_SIGNING_PASSWORD"] = password
    return subprocess.run(command, env=env, check=True, text=True, encoding="utf-8", errors="replace", capture_output=True)


def android_tool(name: str, explicit: str | None) -> Path:
    if explicit:
        path = Path(explicit)
        if not path.is_file():
            raise FileNotFoundError(path)
        return path
    roots = []
    for variable in ("ANDROID_HOME", "ANDROID_SDK_ROOT"):
        if os.environ.get(variable):
            roots.append(Path(os.environ[variable]))
    if os.environ.get("LOCALAPPDATA"):
        roots.append(Path(os.environ["LOCALAPPDATA"]) / "Android" / "Sdk")
    executable = name + (".bat" if name == "apksigner" and os.name == "nt" else ".exe" if os.name == "nt" else "")
    candidates = []
    for root in roots:
        build_tools = root / "build-tools"
        if build_tools.is_dir():
            candidates.extend(build_tools.glob(f"*/{executable}"))
    if not candidates:
        found = shutil.which(name)
        if found:
            return Path(found)
        raise FileNotFoundError(f"找不到 {name}，请通过参数显式指定")
    return sorted(candidates, key=lambda path: path.parent.name)[-1]


def signature_entry(name: str) -> bool:
    upper = name.upper()
    return upper == "META-INF/MANIFEST.MF" or (
        upper.startswith("META-INF/") and upper.endswith((".SF", ".RSA", ".DSA", ".EC"))
    )


def copy_info(info: zipfile.ZipInfo) -> zipfile.ZipInfo:
    result = zipfile.ZipInfo(info.filename, info.date_time)
    result.compress_type = info.compress_type
    result.comment = info.comment
    result.extra = info.extra
    result.internal_attr = info.internal_attr
    result.external_attr = info.external_attr
    result.create_system = info.create_system
    return result


def build_unsigned_client(source: Path, unsigned: Path, server: str) -> dict[str, int]:
    parsed = urlsplit(server.rstrip("/"))
    if parsed.scheme not in ("http", "https") or not parsed.netloc or parsed.path:
        raise ValueError("服务器地址必须是 http(s)://IP或域名:端口，不能带路径")
    base = server.rstrip("/")
    ws_scheme = "wss" if parsed.scheme == "https" else "ws"
    websocket = f"{ws_scheme}://{parsed.netloc}/ws"
    submit = base + "/api/sv.liveTask/submitTaskRecord"
    counts = {"http": 0, "websocket": 0, "submit": 0, "create_button_fix": 0, "diagnostic_log": 0, "float_ui_fix": 0}
    with zipfile.ZipFile(source, "r") as src, zipfile.ZipFile(unsigned, "w", allowZip64=True) as dst:
        dianlan_theme.check_inputs(src)
        if dianlan_theme.CONSOLE_CSS in src.namelist():
            raise ValueError("请使用未改动的基础包")
        for info in src.infolist():
            if signature_entry(info.filename):
                continue
            data = src.read(info.filename)
            if info.filename == BUSINESS_JS:
                text = data.decode("utf-8")
                counts = {
                    "http": text.count(ORIGINAL_HTTP),
                    "websocket": text.count(ORIGINAL_WS),
                    "submit": text.count(ORIGINAL_SUBMIT),
                    "create_button_fix": text.count(CREATE_BUTTON_ORIGINAL),
                    "diagnostic_log": text.count(LOG_FUNCTION_ORIGINAL),
                    "float_ui_fix": sum(text.count(original) for original, _ in FLOAT_UI_REPLACEMENTS),
                }
                if (
                    counts["http"] < 2
                    or counts["websocket"] != 1
                    or counts["submit"] != 1
                    or counts["create_button_fix"] != 1
                    or counts["diagnostic_log"] != 1
                    or counts["float_ui_fix"] != len(FLOAT_UI_REPLACEMENTS)
                ):
                    raise RuntimeError(f"业务 JS 地址数量与预期不符: {counts}；请使用原始点蓝 APK")
                for original, replacement in FLOAT_UI_REPLACEMENTS:
                    occurrences = text.count(original)
                    if occurrences != 1:
                        raise RuntimeError(f"悬浮窗补丁定位失败（{occurrences} 处）: {original}")
                    text = text.replace(original, replacement)
                text = client_link.apply(dianlan_theme.theme_text(text))
                text = text.replace(LOG_FUNCTION_ORIGINAL, LOG_FUNCTION_FIXED)
                text = text.replace(CREATE_BUTTON_ORIGINAL, CREATE_BUTTON_FIXED)
                text = text.replace(ORIGINAL_WS, websocket)
                text = text.replace(ORIGINAL_SUBMIT, submit)
                text = text.replace(ORIGINAL_HTTP, base)
                data = text.encode("utf-8")
                if any(value in text for value in (ORIGINAL_HTTP, ORIGINAL_WS, ORIGINAL_SUBMIT)):
                    raise RuntimeError("原服务器地址未完全替换")
            elif info.filename in dianlan_theme.TARGETS:
                data = dianlan_theme.themed_asset(info.filename, data)
            dst.writestr(copy_info(info), data)
        dst.writestr(dianlan_theme.CONSOLE_CSS, dianlan_theme.console_css(), compress_type=zipfile.ZIP_DEFLATED)
    if counts["http"] == 0:
        raise FileNotFoundError(f"APK 中缺少 {BUSINESS_JS}")
    counts["theme"] = len(dianlan_theme.CSS_PATHS) + len(dianlan_theme.HTML_PATHS) + 1
    return counts


def ensure_keystore(path: Path, alias: str, password: str) -> None:
    if path.exists():
        return
    path.parent.mkdir(parents=True, exist_ok=True)
    keytool = shutil.which("keytool")
    if not keytool:
        raise FileNotFoundError("找不到 JDK keytool")
    run(
        [
            keytool,
            "-genkeypair",
            "-noprompt",
            "-keystore",
            str(path),
            "-alias",
            alias,
            "-keyalg",
            "RSA",
            "-keysize",
            "2048",
            "-validity",
            "10000",
            "-storepass:env",
            "DIANLAN_SIGNING_PASSWORD",
            "-keypass:env",
            "DIANLAN_SIGNING_PASSWORD",
            "-dname",
            "CN=Mengyun Local, OU=AI Live, O=Mengyun, C=CN",
        ], password=password
    )


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def restore_release(source: Path, destination: Path) -> Path:
    """Use only the verified 20261224 native shell. Never stack two sets of Web patches."""
    if sha256(source) != RELEASE_SHA256:
        return source
    if destination.resolve() == source.resolve():
        raise ValueError("还原目录不能覆盖输入包")
    web = PROJECT_DIR / "source" / "web"
    with zipfile.ZipFile(source) as src, zipfile.ZipFile(destination, "w", allowZip64=True) as dst:
        for info in src.infolist():
            name = info.filename
            if name == dianlan_theme.CONSOLE_CSS or signature_entry(name):
                continue
            if name == BUSINESS_JS or name in dianlan_theme.TARGETS:
                data = (web / name.removeprefix(dianlan_theme.WWW)).read_bytes()
            else:
                data = src.read(info)
            dst.writestr(copy_info(info), data)
    return destination


def download_base_apk(target: Path) -> None:
    """Fetch the verified base APK from the repository Release when not present locally."""
    target.parent.mkdir(parents=True, exist_ok=True)
    temp = target.with_name(target.name + ".download")
    try:
        curl = shutil.which("curl.exe") or shutil.which("curl")
        if curl:
            subprocess.run(
                [curl, "-L", "--fail", "--silent", "--show-error", "--retry", "2", "--connect-timeout", "20", "--max-time", "600", "-o", str(temp), BASE_APK_URL],
                check=True,
            )
        else:
            with urllib.request.urlopen(BASE_APK_URL, timeout=120) as resp, temp.open("wb") as out:
                shutil.copyfileobj(resp, out)
        if sha256(temp) != BASE_APK_SHA256:
            raise RuntimeError("下载的基础 APK 哈希校验不一致")
        temp.replace(target)
    finally:
        temp.unlink(missing_ok=True)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--input", type=Path, default=DEFAULT_INPUT)
    parser.add_argument("--server", default="http://192.168.1.49:8766")
    parser.add_argument("--output", type=Path, default=DEFAULT_OUTPUT)
    parser.add_argument("--keystore", type=Path, default=BASE / "mengyun-dianlan.keystore")
    parser.add_argument("--key-alias", default="mengyun")
    parser.add_argument("--store-pass", default=os.environ.get("DIANLAN_SIGNING_PASSWORD"))
    parser.add_argument("--apksigner")
    parser.add_argument("--zipalign")
    args = parser.parse_args()

    source = args.input.resolve()
    if source == DEFAULT_INPUT.resolve() and not source.exists():
        download_base_apk(source)
    if source == DEFAULT_INPUT.resolve() and not source.exists() and RELEASE_INPUT.is_file():
        source = RELEASE_INPUT.resolve()
    output = args.output.resolve()
    unsigned = BUILD_DIR / "dianlan-unsigned.apk"
    aligned = BUILD_DIR / "dianlan-aligned.apk"
    if not source.is_file():
        raise FileNotFoundError(source)
    if not args.store_pass:
        if not sys.stdin.isatty():
            raise ValueError("请先通过 DIANLAN_SIGNING_PASSWORD 设置本机签名密码")
        args.store_pass = getpass.getpass("输入本机签名库密码（不会显示）：")
    if len(args.store_pass) < 6:
        raise ValueError("签名密码至少 6 位")
    output.parent.mkdir(parents=True, exist_ok=True)
    BUILD_DIR.mkdir(parents=True, exist_ok=True)
    if output in (source, unsigned, aligned):
        raise ValueError("输出文件请使用新文件名")
    restored = restore_release(source, BUILD_DIR / "dianlan-restored.apk")
    if restored != source and not args.keystore.is_file():
        raise ValueError("覆盖升级需要原 keystore，请在原打包电脑上构建")
    source = restored
    counts = build_unsigned_client(source, unsigned, args.server)
    ensure_keystore(args.keystore.resolve(), args.key_alias, args.store_pass)
    apksigner = android_tool("apksigner", args.apksigner)
    zipalign = android_tool("zipalign", args.zipalign)

    run([str(zipalign), "-f", "-p", "4", str(unsigned), str(aligned)])
    if output.exists():
        output.unlink()
    sign = run(
        [
            str(apksigner),
            "sign",
            "--ks",
            str(args.keystore.resolve()),
            "--ks-key-alias",
            args.key_alias,
            "--ks-pass",
            "env:DIANLAN_SIGNING_PASSWORD",
            "--key-pass",
            "env:DIANLAN_SIGNING_PASSWORD",
            "--out",
            str(output),
            str(aligned),
        ], password=args.store_pass
    )
    verify = run([str(apksigner), "verify", "--verbose", "--print-certs", str(output)])
    run([str(zipalign), "-c", "-p", "4", str(output)])
    verify_text = verify.stdout + verify.stderr
    if "Verified using v2 scheme (APK Signature Scheme v2): true" not in verify_text:
        raise RuntimeError("APK v2 签名验证失败")
    (BUILD_DIR / "apk_signature_verify.txt").write_text(verify_text, encoding="utf-8")
    with zipfile.ZipFile(source) as base_zip, zipfile.ZipFile(output) as final_zip:
        dianlan_theme.verify_theme(base_zip, final_zip)
        final_js = final_zip.read(BUSINESS_JS).decode("utf-8")
        if args.server.rstrip("/") not in final_js:
            raise RuntimeError("最终 APK 中未找到新服务器地址")
        if CREATE_BUTTON_FIXED not in final_js:
            raise RuntimeError("最终 APK 中未找到创建直播任务按钮修复代码")
        if LOG_FUNCTION_FIXED not in final_js:
            raise RuntimeError("最终 APK 中未找到客户端诊断日志转发代码")
        for marker in ('__definePage("pages/console/console"', "dlHome(", "dlVoiceActions(", "dlDiagnostics(", "dlEnqueue(W,e)", "dlAdvanced(", "dlLaunch(", "dlRehearse(", "local/default-voice", "local/library"):
            if marker not in final_js:
                raise RuntimeError("最终 APK 缺少手机联动逻辑 " + marker)
        for label in dianlan_theme.COPY.values():
            if label not in final_js:
                raise RuntimeError("最终 APK 缺少新版页面文案")
        for _, replacement in FLOAT_UI_REPLACEMENTS:
            if replacement not in final_js:
                raise RuntimeError(f"最终 APK 中缺少悬浮窗放大补丁: {replacement}")
    digest = sha256(output)
    summary = (
        f"输出 APK: {output}\n"
        f"服务器: {args.server.rstrip('/')}\n"
        f"WebSocket: {'wss' if args.server.startswith('https:') else 'ws'}://{urlsplit(args.server).netloc}/ws\n"
        f"替换计数: {counts}\n"
        f"SHA-256: {digest}\n"
        f"签名文件: {args.keystore.resolve()}\n"
        "包名保持 uni.app.dianlan。覆盖安装需要与旧版相同的签名。\n"
    )
    (BUILD_DIR / "build_result.txt").write_text(summary, encoding="utf-8")
    print(summary, end="")
    if sign.stdout.strip():
        print(sign.stdout.strip())


if __name__ == "__main__":
    try:
        main()
    except (OSError, ValueError, RuntimeError, subprocess.CalledProcessError) as exc:
        print(f"打包失败: {exc}", file=sys.stderr)
        if isinstance(exc, subprocess.CalledProcessError):
            print(exc.stdout, file=sys.stderr)
            print(exc.stderr, file=sys.stderr)
        raise SystemExit(1)
