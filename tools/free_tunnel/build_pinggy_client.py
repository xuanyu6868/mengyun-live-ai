# -*- coding: utf-8 -*-
"""在本地打包脚本产物基础上，为免费 Pinggy 隧道注入免警告页请求头并重签名。"""
from __future__ import annotations

import argparse
import importlib.util
import pathlib
import subprocess
import sys
import zipfile

BASE = pathlib.Path(__file__).resolve().parents[2]
TOOLS = BASE / "android_client" / "tools"
SPEC = importlib.util.spec_from_file_location("bclient", str(TOOLS / "build_local_client.py"))
bclient = importlib.util.module_from_spec(SPEC)
sys.path.insert(0, str(TOOLS))
SPEC.loader.exec_module(bclient)

INJECT_JS = """
;(function(){
  if (typeof uni === "undefined") return;
  var hdr = {"X-Pinggy-No-Screen": "1", "User-Agent": "MengyunDianlanClient/1.0"};
  function wrap(fn, extraUa) {
    return function(o) {
      o = o || {};
      o.header = Object.assign({}, hdr, o.header || {});
      return fn(o);
    };
  }
  if (uni.request) uni.request = wrap(uni.request.bind(uni));
  if (uni.uploadFile) uni.uploadFile = wrap(uni.uploadFile.bind(uni));
  if (uni.downloadFile) uni.downloadFile = wrap(uni.downloadFile.bind(uni));
  if (uni.connectSocket) uni.connectSocket = wrap(uni.connectSocket.bind(uni));
})();
"""


def patch_apk_headers(apk: pathlib.Path, store_pass: str) -> None:
    tmp = apk.with_suffix(".headerpatch.apk")
    aligned = apk.with_suffix(".headerpatch-aligned.apk")
    target = bclient.BUSINESS_JS
    patched = False
    with zipfile.ZipFile(apk, "r") as src, zipfile.ZipFile(tmp, "w", allowZip64=True) as dst:
        for info in src.infolist():
            if bclient.signature_entry(info.filename):
                continue
            data = src.read(info.filename)
            if info.filename == target:
                text = data.decode("utf-8")
                if "X-Pinggy-No-Screen" not in text:
                    text = INJECT_JS + text
                data = text.encode("utf-8")
                patched = True
            dst.writestr(bclient.copy_info(info), data)
    if not patched:
        raise RuntimeError("未找到 app-service.js 注入目标")

    zipalign = bclient.android_tool("zipalign", None)
    apksigner = bclient.android_tool("apksigner", None)
    bclient.run([str(zipalign), "-f", "-p", "4", str(tmp), str(aligned)])
    ks = (TOOLS / "mengyun-dianlan.keystore").resolve()
    bclient.run([
        str(apksigner), "sign", "--ks", str(ks), "--ks-key-alias", "mengyun",
        "--ks-pass", f"pass:{store_pass}", "--key-pass", f"pass:{store_pass}",
        "--out", str(apk), str(aligned),
    ])
    bclient.run([str(apksigner), "verify", str(apk)])
    tmp.unlink(missing_ok=True)
    aligned.unlink(missing_ok=True)


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--server", required=True)
    parser.add_argument("--output", type=pathlib.Path, default=BASE / "android_client" / "packages" / "点蓝智能数字人-免费外网穿透.apk")
    args = parser.parse_args()
    out = args.output.resolve()
    cmd = [sys.executable, str(TOOLS / "build_local_client.py"), "--server", args.server.rstrip("/"), "--output", str(out)]
    r = subprocess.run(cmd, cwd=str(BASE), capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=240)
    if r.returncode != 0:
        raise RuntimeError("基础打包失败: " + r.stderr[-1500:] + r.stdout[-1500:])
    patch_apk_headers(out, bclient.DEFAULT_PASSWORD)
    print(f"已生成带 Pinggy 免拦截头的 APK: {out}")


if __name__ == "__main__":
    main()