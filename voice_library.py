"""Shared references, validation and stable identifiers for the two local clients."""

from __future__ import annotations

import hashlib
import json
import shutil
import subprocess
from pathlib import Path

BUILTINS = ("晓晓", "晓伊", "晓涵", "云希")
AUDIO_SUFFIXES = {".mp3", ".wav", ".m4a", ".aac", ".ogg", ".flac", ".opus", ".amr", ".wma"}
PREVIEW = "你好，这是我的直播试听。今天想了解哪款商品呢？"


def validate_audio(path: Path, *, reference=False):
    """Decode a bounded sample. Headers and filename extensions alone are insufficient."""
    if path.suffix.lower() not in AUDIO_SUFFIXES or not path.is_file():
        raise ValueError("音频不存在或格式不受支持")
    if not 0 < path.stat().st_size <= 32 * 1024 * 1024:
        raise ValueError("音频文件为空或超过 32 MB")
    binary = shutil.which("ffmpeg")
    if not binary:
        try:
            from imageio_ffmpeg import get_ffmpeg_exe

            binary = get_ffmpeg_exe()
        except (ImportError, RuntimeError) as exc:
            raise ValueError("电脑缺少 FFmpeg，请安装项目依赖") from exc
    try:
        pcm = subprocess.run(
            [
                binary,
                "-v",
                "error",
                "-nostdin",
                "-xerror",
                "-protocol_whitelist",
                "file",
                "-format_whitelist",
                "wav,mp3,flac,ogg,mov,mp4,m4a,3gp,3g2,mj2,amr,asf,aac",
                "-i",
                str(path.resolve()),
                "-map",
                "0:a:0",
                "-t",
                "11" if reference else "30",
                "-ac",
                "1",
                "-ar",
                "16000",
                "-f",
                "s16le",
                "pipe:1",
            ],
            capture_output=True,
            check=True,
            timeout=15,
            creationflags=getattr(subprocess, "CREATE_NO_WINDOW", 0),
        ).stdout
    except (OSError, subprocess.SubprocessError) as exc:
        raise ValueError("录音无法解码，请检查文件或改用 WAV") from exc
    seconds = len(pcm) / 32000
    if reference and not 3 <= seconds <= 10:
        raise ValueError("请使用 3 至 10 秒的参考录音")
    if seconds < 0.15 or max(map(abs, memoryview(pcm).cast("h")), default=0) < 64:
        raise ValueError("录音为空、过短或没有可听声音")
    return seconds


def desktop_refs(cfg):
    """Keep the first desktop reference when a later default comes from Android."""
    refs = dict(cfg.get("voice_presets") or {})
    path = str(cfg.get("sovits_ref") or "")
    prompt = str(cfg.get("sovits_prompt") or "").strip()
    if path and prompt and Path(path).is_file() and not cfg.get("mobile_ref_id"):
        digest = hashlib.sha256((path + "\n" + prompt).encode()).hexdigest()
        key = str(1_000_000_000 + int(digest[:12], 16) % 1_000_000_000)
        refs[key] = dict(
            id=int(key),
            name=Path(path).stem[:60] + " · 电脑",
            reference_path=path,
            huashu_youhua=prompt,
            built_in=False,
            desktop=True,
            status=2,
        )
    return {key: v for key, v in refs.items() if Path(v["reference_path"]).is_file()}


def selected_id(cfg, refs):
    selected = cfg.get("voice", 0)
    if selected in range(4):
        return selected + 1
    for v in refs:
        if v["reference_path"] == cfg.get("sovits_ref") and v["huashu_youhua"] == cfg.get("sovits_prompt"):
            return v["id"]
    return None


def phone_refs(root):
    """The server is the only writer of state.json. Desktop reads the atomic snapshot."""
    path = root / "dianlan_data" / "state.json"
    if not path.is_file():
        return []
    data = json.loads(path.read_text(encoding="utf-8-sig"))
    return [v for v in data["voices"].values() if v.get("verified") and Path(v["reference_path"]).is_file()]


def set_default_changes(cfg, voice):
    if voice.get("built_in"):
        return {"voice": int(voice["id"]) - 1}
    return dict(
        voice=4,
        voice_presets=desktop_refs(cfg),
        sovits_ref=voice["reference_path"],
        sovits_prompt=voice["huashu_youhua"],
        mobile_ref_id=None if voice.get("desktop") else voice["id"],
    )
