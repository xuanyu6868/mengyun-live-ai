"""Edge TTS and GPT-SoVITS, shared by browser and Android sessions."""

import asyncio
import os
import re
import socket
import subprocess
import threading
import time
import urllib.parse
import urllib.request
import uuid
from pathlib import Path

from live_speech import prosody
from voice_library import validate_audio

OUT_AUDIO = Path(__file__).resolve().parent / "out" / "audio_cache"

VOICES = [
    "zh-CN-XiaoxiaoNeural",
    "zh-CN-XiaoyiNeural",
    "zh-CN-XiaoxuanNeural",
    "zh-CN-YunxiNeural",
]
# ---------------- 工具函数 ----------------


def default_config():
    return {
        "api": "https://api.deepseek.com/v1",
        "key": "",
        "wire": "chat",
        "model": "deepseek-chat",
        "voice": 0,
        "speed": "+0%",
        "proxy": "",
        "sovits_url": "http://127.0.0.1:9880",
        "sovits_ref": "",
        "sovits_prompt": "",
    }


def tts_save(text, voice_idx, cfg, path):
    """edge-tts 合成(独立线程里跑)"""
    import edge_tts

    voice = VOICES[voice_idx % len(VOICES)]
    rate, pitch = prosody(text, cfg)
    kw = {"rate": f"{rate:+d}%", "pitch": f"{pitch:+d}Hz"}
    if cfg.get("proxy"):
        kw["proxy"] = cfg["proxy"]
    tts = edge_tts.Communicate(text, voice, **kw)
    asyncio.run(asyncio.wait_for(tts.save(str(path)), timeout=45))


SOVITS_LOCK = threading.Lock()


def sovits_save(text, cfg, path):
    """调用本地 GPT-SoVITS 服务, 用克隆音色合成"""
    params = {
        "text": text,
        "text_lang": "zh",
        "ref_audio_path": cfg["sovits_ref"],
        "prompt_text": cfg["sovits_prompt"],
        "prompt_lang": "zh",
        "media_type": "wav",
        "speed_factor": max(0.5, min(2.0, 1 + prosody(text, cfg)[0] / 100)),
        "top_k": 30,
        "top_p": 0.92,
        "temperature": 1.1,
        "text_split_method": "cut3",
    }
    url = cfg["sovits_url"] + "/tts?" + urllib.parse.urlencode(params)
    req = urllib.request.Request(url)
    if token := os.environ.get("SOVITS_API_KEY", "").strip():
        req.add_unredirected_header("Authorization", f"Bearer {token}")
    with urllib.request.urlopen(req, timeout=60) as r:
        data = r.read()
    if not data.startswith(b"RIFF"):
        raise RuntimeError("克隆合成失败: " + data[:200].decode("utf-8", "ignore"))
    Path(path).write_bytes(data)


def ensure_sovits_server(cfg):
    """Keep the original optional Windows auto-start for the local server."""
    url = urllib.parse.urlsplit(cfg["sovits_url"])
    folder = Path(r"D:\GPT-SoVITS")
    exe = folder / "venv" / "Scripts" / "python.exe"
    if url.hostname not in ("127.0.0.1", "localhost") or not exe.is_file():
        return
    port = url.port or 9880

    def ready():
        try:
            with socket.create_connection((url.hostname, port), timeout=1):
                return True
        except OSError:
            return False

    if ready():
        return
    cmd = [str(exe), "api_v2.py", "-a", url.hostname, "-p", str(port)]
    tuned_cfg = folder / "mengyun_train" / "tts_infer_mengyun.yaml"
    if tuned_cfg.is_file():
        cmd += ["-c", str(tuned_cfg)]
    subprocess.Popen(
        cmd,
        cwd=folder,
        creationflags=getattr(subprocess, "CREATE_NO_WINDOW", 0),
    )
    for _ in range(180):
        time.sleep(1)
        if ready():
            return
    raise RuntimeError("克隆语音服务启动超时")


def clean_for_tts(text):
    """去掉 emoji 等特殊符号, 避免克隆接口报 400"""
    text = re.sub(r"(\d+(?:\.\d+)?)\s*[%％]", r"百分之\1", text)
    text = re.sub(r"[¥￥]\s*(\d+(?:\.\d+)?)(?![\d.元块])", r"\1元", text)
    t = re.sub(r"[\U00010000-\U0010ffff]", "", text)
    t = re.sub(
        r"[^\u4e00-\u9fff\u3000-\u303f\uff00-\uffefa-zA-Z0-9\s，。！？、,.!?\-~]",
        " ",
        t,
    )
    t = re.sub(r"\s+", " ", t).strip()
    return t or "感谢大家收看"


def synthesize(text, cfg, output_dir=OUT_AUDIO):
    output_dir.mkdir(parents=True, exist_ok=True)
    text = clean_for_tts(text)
    clone = cfg["voice"] == 4
    path = output_dir / (str(int(time.time())) + "-" + uuid.uuid4().hex + (".wav" if clone else ".mp3"))
    if clone:
        try:
            with SOVITS_LOCK:
                ensure_sovits_server(cfg)
                sovits_save(text, cfg, path)
            validate_audio(path)
        except Exception as exc:
            path.unlink(missing_ok=True)
            raise ValueError("克隆合成失败，请检查 GPT-SoVITS、模型权重和参考录音，未切换音色") from exc
    else:
        try:
            tts_save(text, cfg["voice"], cfg, path)
        except Exception:
            path.unlink(missing_ok=True)
            raise
    return path
