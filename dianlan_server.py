"""Dianlan-compatible local server for the single-customer Mengyun AI live setup.

The Android APK keeps its original UI, Douyin client and phone-side audio playback.
This module replaces only the remote HTTP/WebSocket service and reuses the desktop
project's model and speech synthesis configuration.
"""

from __future__ import annotations

import argparse
import asyncio
import hmac
import io
import json
import os
import random
import re
import secrets
import shutil
import socket
import threading
import time
import uuid
from collections import deque
from dataclasses import dataclass, field, replace
from datetime import datetime, timezone
from pathlib import Path
from typing import Any
from urllib.parse import parse_qs, quote, urlsplit

import qrcode
import uvicorn
from fastapi import (
    Depends,
    FastAPI,
    File,
    HTTPException,
    Request,
    UploadFile,
    WebSocket,
    WebSocketDisconnect,
)
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import FileResponse, Response
from fastapi.staticfiles import StaticFiles
from starlette.concurrency import run_in_threadpool

import live_ops
from dianlan_speech import (
    ScriptCycle,
    answer,
    cohost_line,
    comment_fields,
    ignored_viewer,
    normalized,
    script_lines,
    spoken_text,
)
from model_service import ai_chat, probe_model
from phone_services import VoiceServices, desktop_library, image_script, rate
from voice_library import AUDIO_SUFFIXES, set_default_changes

BASE = Path(__file__).resolve().parent
DEFAULT_CONFIG_PATH = BASE / "dianlan_config.json"
REPLY_LIMIT = 12
DUPLICATE_SECONDS = 15
REPLY_HEAD_START = 2.5
MAX_UPLOAD_BYTES = 32 * 1024 * 1024
EVENT_TYPES = {"huanying", "guanzhu", "dianzan", "huifu", "baoshi"}


def utc_now() -> str:
    return datetime.now(timezone.utc).isoformat()


def lan_ip() -> str:
    sock = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    try:
        sock.connect(("8.8.8.8", 80))
        return str(sock.getsockname()[0])
    except OSError:
        return "127.0.0.1"
    finally:
        sock.close()


@dataclass(frozen=True)
class Settings:
    host: str = "0.0.0.0"
    port: int = 8766
    public_base_url: str = ""
    account: str = "13800000000"
    password: str = field(default_factory=lambda: secrets.token_urlsafe(12))
    token: str = field(default_factory=lambda: secrets.token_urlsafe(32))

    ai_rewrite: bool = False
    continuous_narration: bool = False
    vision_model: str = ""

    def resolved(self) -> "Settings":
        if not isinstance(self.ai_rewrite, bool):
            raise ValueError("ai_rewrite 必须是布尔值")
        if not isinstance(self.continuous_narration, bool):
            raise ValueError("continuous_narration 必须是布尔值")
        base = self.public_base_url.strip().rstrip("/")
        if not base:
            base = f"http://{lan_ip()}:{self.port}"
        parsed = urlsplit(base)
        if parsed.scheme not in ("http", "https") or not parsed.netloc or parsed.path:
            raise ValueError("public_base_url 必须是 http(s)://主机:端口，不能带路径")
        if not 1 <= int(self.port) <= 65535:
            raise ValueError("端口必须在 1 到 65535 之间")
        if not re.fullmatch(r"1[3-9]\d{9}", self.account):
            raise ValueError("APK 登录账号必须是 11 位中国大陆手机号格式")
        if len(self.password) < 6:
            raise ValueError("APK 登录密码至少 6 位")
        if len(self.token) < 12:
            raise ValueError("本地 Token 至少 12 位")
        return replace(self, public_base_url=base)

    @property
    def websocket_url(self) -> str:
        scheme = "wss" if self.public_base_url.startswith("https:") else "ws"
        return f"{scheme}://{urlsplit(self.public_base_url).netloc}/ws"


def load_settings(path: Path = DEFAULT_CONFIG_PATH) -> Settings:
    raw: dict[str, Any] = {}
    if path.exists():
        raw = json.loads(path.read_text(encoding="utf-8-sig"))
        if not isinstance(raw, dict):
            raise ValueError("dianlan_config.json 必须是 JSON 对象")
    known = {field: raw[field] for field in Settings.__dataclass_fields__ if field in raw}
    env_map = {
        "host": "DIANLAN_HOST",
        "public_base_url": "DIANLAN_PUBLIC_BASE_URL",
        "account": "DIANLAN_ACCOUNT",
        "password": "DIANLAN_PASSWORD",
        "token": "DIANLAN_TOKEN",
    }
    for field, env_name in env_map.items():
        if os.environ.get(env_name):
            known[field] = os.environ[env_name]
    if os.environ.get("DIANLAN_PORT"):
        known["port"] = int(os.environ["DIANLAN_PORT"])
    settings = Settings(**known).resolved()
    missing = [key for key in ("password", "token") if key not in known]
    if missing:
        if path.exists():
            raise ValueError("请在本机配置或环境变量中设置 " + "、".join(missing))
        # Never copy credentials from the environment into a new file.
        with path.open("x", encoding="utf-8") as out:
            json.dump({key: getattr(settings, key) for key in missing}, out, indent=2)
        print(f"已在 {path} 生成本机登录配置，请妥善保管。")
    return settings


def user_info(settings: Settings) -> dict[str, Any]:
    return {
        "id": 1,
        "user_id": 1,
        "uid": 1,
        "account": settings.account,
        "mobile": settings.account,
        "phone": settings.account,
        "nickname": "梦云本地主播",
        "real_name": "梦云本地主播",
        "avatar": "",
        "local_mode": True,
    }


def ok(data: Any = None, msg: str = "操作成功") -> dict[str, Any]:
    return {"code": 1, "msg": msg, "data": data}


def fail(msg: str, code: int = 0) -> dict[str, Any]:
    return {"code": code, "msg": msg, "data": None}


async def request_data(request: Request) -> dict[str, Any]:
    content_type = request.headers.get("content-type", "").lower()
    try:
        if "application/json" in content_type:
            value = await request.json()
            return dict(value) if isinstance(value, dict) else {}
        if "form" in content_type or "multipart/" in content_type:
            form = await request.form()
            return {key: value for key, value in form.items() if isinstance(value, str)}
        body = (await request.body()).decode("utf-8-sig", "ignore").strip()
        if not body:
            return {}
        try:
            value = json.loads(body)
            return dict(value) if isinstance(value, dict) else {}
        except json.JSONDecodeError:
            return {key: values[-1] for key, values in parse_qs(body).items() if values}
    except (ValueError, UnicodeError) as exc:
        raise HTTPException(status_code=400, detail="请求数据格式不正确") from exc


class DesktopBridge:
    """Lazy access to desktop settings and synthesize(), without creating a Qt window."""

    def config(self) -> dict[str, Any]:
        from mengyun_rebuild import default_config
        from preferences import config_path, read_settings

        stored: dict[str, Any] = {}
        try:
            stored = read_settings(config_path())
        except (OSError, ValueError):
            pass
        return {**default_config(), **stored}

    def set_default(self, voice):
        from preferences import config_path, update_settings
        cfg = self.config()
        update_settings(config_path(), cfg, set_default_changes(cfg, voice))

    def synthesize(self, text: str, config: dict[str, Any]) -> Path:
        from mengyun_rebuild import synthesize

        return Path(synthesize(text, config))


class WSClient:
    def __init__(self, websocket: WebSocket):
        self.websocket = websocket
        self.loop = asyncio.get_running_loop()
        self.outbox: asyncio.Queue = asyncio.Queue(maxsize=200)
        self.authenticated = False
        self.session_id = None

    def put_nowait(self, payload: dict[str, Any], current=None) -> None:
        payload = (payload, current)
        try:
            self.outbox.put_nowait(payload)
        except asyncio.QueueFull:
            try:
                self.outbox.get_nowait()
                self.outbox.put_nowait(payload)
            except (asyncio.QueueEmpty, asyncio.QueueFull):
                pass

    def put_threadsafe(self, payload: dict[str, Any], current=None) -> None:
        if not self.loop.is_closed():
            self.loop.call_soon_threadsafe(self.put_nowait, payload, current)

    async def sender(self) -> None:
        while True:
            payload, current = await self.outbox.get()
            if current and not current():
                continue
            await self.websocket.send_text(json.dumps(payload, ensure_ascii=False))

    async def pinger(self) -> None:
        while True:
            await asyncio.sleep(15)
            self.put_nowait({"type": "ping", "content": [], "timestamp": int(time.time() * 1000)})


class LocalLiveEngine(VoiceServices):
    def __init__(self, settings: Settings, bridge: Any | None = None, data_dir: Path | None = None):
        self.settings = settings
        self.bridge = bridge or DesktopBridge()
        self.data_dir = data_dir or BASE / "dianlan_data"
        self.media_dir = self.data_dir / "media"
        self.upload_dir = self.data_dir / "uploads"
        self.voice_ref_dir = self.data_dir / "voice_refs"
        for folder in (self.data_dir, self.media_dir, self.upload_dir, self.voice_ref_dir):
            folder.mkdir(parents=True, exist_ok=True)
        self.state_path = self.data_dir / "state.json"
        self.comment_log = self.data_dir / "comments.jsonl"
        self.client_log = self.data_dir / "client_logs.jsonl"
        self.lock = threading.RLock()
        self.changed = threading.Condition(self.lock)
        self.background_lock = threading.Lock()
        self.qa_path = BASE / "data" / "问答库.json"
        self.events = {"reply": deque(), "other": deque()}
        self.workers: set[str] = set()
        self.ready_replies = deque()
        self.recent_questions = {}
        self.inflight_reply = None
        self.reply_started = 0.0
        self.previous_reply = ""
        self.spoken = ""
        self.rejected_full = 0
        self.duplicates = 0
        self.projects: dict[str, dict[str, Any]] = {}
        self.desktop_previews = {}
        self.custom_voices: dict[str, dict[str, Any]] = {}
        self.active_task_id: str | None = None
        self.generation = 0
        self.session_id = None
        self.cycle = None
        self.main_queue: deque[dict[str, Any]] = deque()
        self.main_synth_job: str | None = None
        self.main_job_first = False
        self.first_pushed = False
        self.deferred_first = False
        self.last_error = ""
        self.clients: set[WSClient] = set()
        self.last_event_at: dict[str, float] = {}
        self.next_voice_id = 100
        self._load_state()
        self.ops = live_ops.Operations(self.data_dir)
        self.log_lock = threading.Lock()
        live_ops.prune_media(self.media_dir, {v.get("preview_file") for v in self.custom_voices.values()})
        self.next_voice_id = max(self.next_voice_id, max(map(int, self.custom_voices), default=99) + 1)

    def _load_state(self) -> None:
        try:
            raw = json.loads(self.state_path.read_text(encoding="utf-8-sig"))
            self.next_voice_id = int(raw.get("next_voice_id", 100))
            self.projects = {str(k): dict(v) for k, v in raw.get("projects", {}).items()}
            self.custom_voices = {str(k): dict(v) for k, v in raw.get("voices", {}).items()}
        except FileNotFoundError:
            pass
        except (OSError, ValueError, TypeError, AttributeError) as exc:
            print("读取点蓝本地状态失败，将使用空状态:", exc)

    def _save_state(self) -> None:
        raw = json.dumps(
            {"projects": self.projects, "voices": self.custom_voices, "next_voice_id": self.next_voice_id},
            ensure_ascii=False,
            indent=2,
        )
        tmp = self.state_path.with_suffix(".tmp")
        tmp.write_text(raw, encoding="utf-8")
        tmp.replace(self.state_path)

    def public_file(self, category: str, name: str) -> str:
        return f"{self.settings.public_base_url}/{category}/{quote(name)}"

    def save_project(self, payload: dict[str, Any]) -> dict[str, Any]:
        supplied = payload.get("live_broadcast_config_id") or payload.get("task_id")
        with self.lock:
            task_id = str(supplied or (max([int(k) for k in self.projects if k.isdigit()] or [1000]) + 1))
            project = dict(self.projects.get(task_id, {}))
            project.update({key: value for key, value in payload.items() if value is not None})
            # A room can be restarted many times. Never persist the playback session.
            project.pop("session_id", None)
            live_ops.options(project.get("live_options", {}))
            if "product" in payload:
                project["product"] = live_ops.product(payload["product"]) if payload["product"] else {}
            if project.get("product") and project["product"]["notes"] != str(project.get("zhulitext", "")).strip():
                project.pop("product")
            if "zhulitext" in payload:
                project["product_notes"] = str(payload["zhulitext"] or "")[:2000]
            elif "product_notes" in payload:
                project["zhulitext"] = str(payload["product_notes"] or "")[:2000]
            if "live_voice_clone_id" in payload:
                project.pop("shengyin_kelong_id", None)
            if project.get("speed1"):
                rate(project["speed1"])
                rate(project.get("speed2") or project["speed1"])
            if not isinstance(project.get("inflection", True), bool):
                raise ValueError("自然语调必须为开或关")
            if len(str(project.get("cohost_script", ""))) > 2000:
                raise ValueError("助播话术请控制在 2000 字以内")
            if "pitch" in project and not -40 <= int(project["pitch"]) <= 40:
                raise ValueError("音高范围为 -40 至 40 Hz")
            if not 0 <= float(project.get("audio_interval") or 0) <= 30:
                raise ValueError("播放间隔范围为 0 至 30 秒")
            if len(str(project.get("weijinchi", ""))) > 2000:
                raise ValueError("违禁词设置过长")
            if any(len(w.strip()) == 1 for w in str(project.get("weijinchi") or "").split("|")):
                raise ValueError("违禁词请至少输入两个字")
            cfg = self.bridge.config()
            if not (project.get("live_voice_clone_id") or project.get("shengyin_kelong_id")):
                project["live_voice_clone_id"] = self.lookup_voice(None, cfg)["id"]
            for field in ("live_voice_clone_id", "shengyin_kelong_id", "zhuli_yinpin", "zhuliyinpin"):
                if project.get(field):
                    self.lookup_voice(project[field], cfg)
            project["task_id"] = int(task_id) if task_id.isdigit() else task_id
            project["id"] = project["task_id"]
            project["config_name"] = str(project.get("config_name") or f"本地直播 {task_id}")
            project["live_duration"] = int(project.get("live_duration") or 0)
            project["updated_at"] = utc_now()
            previous = self.projects.get(task_id)
            self.projects[task_id] = project
            try:
                self._save_state()
            except OSError:
                if previous is None:
                    del self.projects[task_id]
                else:
                    self.projects[task_id] = previous
                raise
            self._activate_locked(task_id)
            return dict(project, session_id=self.session_id)

    def _activate_locked(self, task_id: str | None) -> None:
        for client in tuple(self.clients):
            if client.session_id:
                self.clients.discard(client)
                client.put_threadsafe({"code": 1, "event": "live.stopped", "type": "live.stopped",
                                       "session_id": client.session_id, "content": []})
        self.ops.finish()
        self.ops.reset(self.projects[task_id]["config_name"] if task_id else "")
        self.active_task_id = task_id
        self.session_id = uuid.uuid4().hex if task_id else None
        self.generation += 1
        self.cycle = ScriptCycle(self.projects[task_id]) if task_id else None
        for pending in self.events.values():
            pending.clear()
        self.workers.clear()
        self.inflight_reply = None
        self.ready_replies.clear()
        self.recent_questions.clear()
        self.previous_reply = self.spoken = ""
        self.rejected_full = self.duplicates = 0
        self.changed.notify_all()
        self.main_queue.clear()
        self.main_synth_job = None
        self.main_job_first = False
        self.first_pushed = False
        self.deferred_first = False
        self.last_error = ""
        self.last_event_at.clear()

    def get_project(self, task_id: Any) -> dict[str, Any] | None:
        with self.lock:
            project = self.projects.get(str(task_id or ""))
            return dict(project) if project else None

    def list_projects(self) -> list[dict[str, Any]]:
        with self.lock:
            return [dict(item) for item in sorted(self.projects.values(), key=lambda p: str(p.get("task_id")))]

    def delete_project(self, task_id: Any) -> bool:
        key = str(task_id or "")
        with self.lock:
            if self.projects.pop(key, None) is None:
                return False
            if self.active_task_id == key:
                self._activate_locked(None)
            self._save_state()
            return True

    def stop(self, task_id: Any = None) -> None:
        with self.lock:
            if task_id is None or self.active_task_id == str(task_id):
                self._activate_locked(None)

    def stop_session(self, task_id, session_id=None):
        with self.lock:
            if not task_id:
                return fail("缺少直播任务编号", 422)
            if self.active_task_id is None:
                return ok({"stopped": True}, "直播已结束")
            if self.active_task_id != str(task_id) or (session_id and session_id != self.session_id):
                return fail("当前已是另一场直播，未结束新场次", 409)
            self._activate_locked(None)
            return ok({"stopped": True}, "直播已结束")

    def status(self) -> dict[str, Any]:
        with self.lock:
            self._expire()
            return {
                "active_task_id": self.active_task_id,
                "main_queue": len(self.main_queue),
                "reply_queue": len(self.events["reply"]),
                "reply_busy": "reply" in self.workers,
                "ready_replies": len(self.ready_replies),
                "duplicate_comments": self.duplicates,
                "reply_queue_full": self.rejected_full,
                "synthesizing": self.main_synth_job is not None,
                "first_pushed": self.first_pushed,
                "last_error": self.last_error,
                "last_error_detail": getattr(self, "last_error_detail", ""),
                "projects": len(self.projects),
                "voices": len(self.list_voices()),
                "websocket_clients": len(self.clients),
                "public_base_url": self.settings.public_base_url,
                "lan_base": self.lan_base_url(),
            }

    def _holding_main(self):
        # Called with self.lock held. Resume ordinary audio if the model stalls.
        return "reply" in self.workers and time.monotonic() - self.reply_started < REPLY_HEAD_START

    def _delivered(self, item):
        self.first_pushed = True
        self.deferred_first = False
        self.spoken = (self.spoken + item["segment_text"])[-200:]

    split_script = staticmethod(script_lines)

    def _media_item(self, text: str, config: dict[str, Any]) -> dict[str, Any]:
        last_exc = None
        source = None
        for attempt in range(3):
            try:
                source = Path(self.bridge.synthesize(text, config))
                break
            except Exception as exc:
                last_exc = exc
                if isinstance(exc, ValueError):
                    raise
                if attempt < 2:
                    time.sleep(1.5 * (attempt + 1))
        if source is None:
            raise last_exc
        if not source.is_file():
            raise RuntimeError("语音合成服务未返回音频文件")
        suffix = (
            source.suffix.lower() if source.suffix.lower() in (".mp3", ".wav", ".m4a", ".aac", ".ogg") else ".mp3"
        )
        target = self.media_dir / f"{int(time.time())}-{uuid.uuid4().hex}{suffix}"
        shutil.copy2(source, target)
        return {
            "status": 2,
            "mp3": self.public_file("media", target.name),
            "audio_url": self.public_file("media", target.name),
            "segment_text": text,
            "voice_text": text,
            "mp3_2": "",
            "request_id": uuid.uuid4().hex,
            "local_path": str(target),
        }

    def lan_base_url(self) -> str:
        return f"http://{lan_ip()}:{self.settings.port}"

    def public_audio(self, item: dict[str, Any]) -> dict[str, Any]:
        data = {key: value for key, value in item.items() if key not in ("local_path", "cohost_path", "_deadline")}
        if "_deadline" in item:
            data["remaining_ms"] = max(0, int((item["_deadline"] - time.monotonic()) * 1000))
        data["lan_base"] = self.lan_base_url()
        return data

    def _background_audio(self, text, cfg, generation):
        # Replies use their own single worker. GPT-SoVITS itself already serializes calls.
        with self.background_lock:
            with self.changed:
                while generation == self.generation and "reply" in self.workers:
                    if cfg["voice"] != 4 and not self._holding_main():
                        break
                    self.changed.wait(timeout=0.25)
                if generation != self.generation:
                    return None
            return self._media_item(text, cfg)

    def schedule_main(self, task_id: Any = None, first: bool = False) -> None:
        with self.lock:
            key = self.active_task_id if task_id is None else str(task_id)
            if not key or key not in self.projects or self.active_task_id != key:
                return
            queue_target = 3 if getattr(self.settings, "continuous_narration", False) else 2
            if len(self.main_queue) >= queue_target:
                return
            if self.main_synth_job is not None:
                self.main_job_first = self.main_job_first or first
                return
            job = uuid.uuid4().hex
            self.main_synth_job = job
            self.main_job_first = first
            generation = self.generation
        threading.Thread(
            target=self._main_worker,
            args=(key, generation, job),
            daemon=True,
            name="dianlan-main-tts",
        ).start()

    def session_project(self):
        project = dict(self.projects[self.active_task_id])
        if self.ops.voice:
            project["live_voice_clone_id"] = self.ops.voice
        return project

    def _chat(self, generation):
        def counted(*args, **kwargs):
            with self.lock:
                if generation != self.generation:
                    return ""
                self.ops.stats["model"] += 1
            return ai_chat(*args, **kwargs)
        return counted

    def _main_worker(self, task_id: str, generation: int, job: str) -> None:
        try:
            with self.lock:
                if generation != self.generation:
                    return
                project, cycle = self.session_project(), self.cycle
            cfg = self._voice_config(project)
            mode = project.get("aimode")
            rewrite = mode == "全拟人" or (not mode and self.settings.ai_rewrite)
            continuous = bool(getattr(self.settings, "continuous_narration", False))
            if continuous:
                # Merge natural lines into one long TTS pass for seamless narration prosody.
                pieces = []
                total_chars = 0
                for _ in range(min(len(cycle.lines), 24)):
                    candidate = cycle.take(dict(cfg, instructions=project.get("wenanbuchong", "")), self._chat(generation),
                                          rewrite, original_only=mode == "原文")
                    piece = spoken_text(project, candidate)
                    cycle.commit(candidate)
                    if not piece:
                        continue
                    if pieces and not pieces[-1].endswith(("。", "！", "？", "；", "!", "?", "，", ",", "、", "：", ":")):
                        pieces[-1] += "，"
                    pieces.append(piece)
                    total_chars += len(piece)
                    # Keep main TTS passes moderate so reply synthesis never waits too long on SOVITS_LOCK.
                    if total_chars >= 70:
                        break
                text = "".join(pieces)
            else:
                for _ in cycle.lines:
                    candidate = cycle.take(dict(cfg, instructions=project.get("wenanbuchong", "")), self._chat(generation),
                                           rewrite, original_only=mode == "原文")
                    text = spoken_text(project, candidate)
                    if text:
                        break
                    cycle.commit("")
            if not text:
                raise ValueError("话术被违禁词全部过滤，请修改话术")
            item = self._background_audio(text, cfg, generation)
            if continuous:
                item = self._compress_narration(item)
            if not item:
                return
            item["kind"] = "main"
            if project.get("zhuliyinpin"):
                line = cohost_line(project, text, cycle.cursor)
                if line:
                    second = self._background_audio(line, self._voice_config(project, "cohost"), generation)
                    if second:
                        item.update(mp3_2=second["mp3"], cohost_text=line, cohost_path=second["local_path"])
            with self.lock:
                if generation != self.generation:
                    for field in ("local_path", "cohost_path"):
                        if item.get(field):
                            Path(item[field]).unlink(missing_ok=True)
                    return
                if not continuous:
                    cycle.commit(text)
                self.last_error = ""
                self.last_error_detail = ""
                self.ops.stats["chars"] += len(text) + len(item.get("cohost_text", ""))
                if self.main_job_first and not self.first_pushed and self.clients:
                    if self._holding_main():
                        self.deferred_first = True
                        self.main_queue.append(item)
                    else:
                        self._send_main(item)
                else:
                    self.main_queue.append(item)
        except Exception as exc:
            import traceback
            detail = f"{type(exc).__name__}: {exc}"[:300]
            try:
                with open(BASE / "dianlan_server.log", "a", encoding="utf-8") as _lf:
                    _lf.write(f"[{time.strftime('%Y-%m-%d %H:%M:%S')}] TTS/job error (detail: {detail})\n" + traceback.format_exc() + "\n")
            except OSError:
                pass
            with self.lock:
                if generation == self.generation:
                    self.last_error_detail = detail
                    self.ops.stats["synthesis_failed"] += 1
                    self.last_error = str(exc)[:200] if isinstance(exc, ValueError) else "语音合成失败，请检查电脑端语音服务"
                    self.broadcast({"type": "huashu_youhua_result", "event": "huashu_youhua_result", "code": 0,
                                    "content": [{"status": 3, "fail_txt": self.last_error}]})
        finally:
            with self.lock:
                if self.main_synth_job == job:
                    self.main_synth_job = None
                    self.main_job_first = False
        if getattr(self.settings, "continuous_narration", False):
            self.schedule_main(task_id)

    def _compress_narration(self, item: dict[str, Any] | None, bitrate: str = "16k") -> dict[str, Any] | None:
        """Re-encode Edge MP3 narration to compact 16kbps mono MP3 so remote phones prefetch well ahead of playback."""
        if not item or not item.get("local_path"):
            return item
        src = Path(item["local_path"])
        if src.suffix.lower() not in (".mp3", ".wav") or not src.is_file():
            return item
        tag = "v16" if bitrate == "16k" else bitrate
        out = self.media_dir / (src.stem + f"-{tag}.mp3")
        try:
            import subprocess
            from imageio_ffmpeg import get_ffmpeg_exe
            subprocess.run(
                [get_ffmpeg_exe(), "-y", "-v", "error", "-nostdin", "-i", str(src),
                 "-ac", "1", "-ar", "22050", "-b:a", bitrate, "-codec:a", "libmp3lame", str(out)],
                check=True, capture_output=True, timeout=30,
                creationflags=getattr(subprocess, "CREATE_NO_WINDOW", 0),
            )
            if out.is_file() and out.stat().st_size > 500:
                url = self.public_file("media", out.name)
                item = dict(item, mp3=url, audio_url=url, local_path=str(out))
                try:
                    src.unlink(missing_ok=True)
                except OSError:
                    pass
        except Exception:
            pass
        return item

    def _send_main(self, item):
        self._delivered(item)
        self.broadcast(
            {
                "type": "follow_up_script_result",
                "event": "follow_up_script_result",
                "code": 1,
                "content": [self.public_audio(item)],
            }
        )

    def _expire(self):
        now = time.monotonic()
        for queue in (self.ready_replies, self.events["reply"]):
            for item in list(queue):
                data = item if isinstance(item, dict) else item[1]
                if data.get("_deadline", float("inf")) <= now:
                    queue.remove(item)
                    if isinstance(item, tuple):
                        self.recent_questions.pop(item[2], None)
                    self.ops.stats["expired"] += 1

    def next_main_audio(self, task_id: Any, session_id=None, reply_only=False) -> dict[str, Any] | None:
        key = str(task_id or "")
        with self.lock:
            if self.active_task_id != key or (session_id and session_id != self.session_id):
                return None
            self._expire()
            # With no connected WebSocket, let an authenticated poll receive the reply once.
            if self.ready_replies:
                return self.public_audio(self.ready_replies.popleft())
            if reply_only or self._holding_main():
                return None
            item = self.main_queue.popleft() if self.main_queue else None
            if item is not None:
                self._delivered(item)
            self.schedule_main(key)
            return self.public_audio(item) if item else None

    def kick_first(self) -> None:
        with self.lock:
            self._expire()
            if self.ready_replies:
                while self.ready_replies:
                    self._send_event("huifu", self.ready_replies.popleft())
            # Reconnecting must not consume a prefetched segment or restart the first clip.
            if self.first_pushed:
                return
            if self._holding_main():
                self.deferred_first = True
                return
            self.deferred_first = False
            if self.main_queue:
                self._send_main(self.main_queue.popleft())
            else:
                self.schedule_main(self.active_task_id, first=True)

    def register(self, client: WSClient) -> None:
        with self.lock:
            self.clients.add(client)

    def unregister(self, client: WSClient) -> None:
        with self.lock:
            self.clients.discard(client)

    def broadcast(self, payload: dict[str, Any]) -> None:
        with self.lock:
            clients = list(self.clients)
            generation = self.generation
        for client in clients:
            client.put_threadsafe(payload, lambda: generation == self.generation)

    def generate_script(self, text: str) -> tuple[str, bool]:
        value = str(text or "").strip()
        if not value:
            raise ValueError("请输入商品资料或参考话术")
        cfg = self.bridge.config()
        prompt = (
            "你是一名直播带货主播。根据以下商品资料，写一篇自然、口语化、可连续播报的中文直播话术。"
            "分段输出，不要标题，不要Markdown，不要编造未提供的优惠或承诺：\n" + value
        )
        answer = ai_chat(prompt, cfg)
        if answer:
            return answer, True
        return (
            "欢迎大家来到直播间。\n"
            "接下来为大家介绍直播间的商品。"
            f"{value}\n"
            "有需要的朋友可以点开商品链接查看规格和详情，喜欢的话再下单。"
        ), False

    def answer_question(self, question, project, spoken, previous, nickname=""):
        return answer(question, self.bridge.config(), project, spoken, previous, self.qa_path, self._chat(project.get("_generation", self.generation)), nickname=nickname)

    @staticmethod
    def template_text(project: dict[str, Any], kind: str) -> str:
        raw = project.get(kind)
        if isinstance(raw, dict):
            return str(raw.get("text") or "")
        value = str(raw or "").strip()
        if value.startswith("{"):
            try:
                return str(json.loads(value).get("text") or "")
            except ValueError:
                pass
        return value

    def render_event(self, project, kind, payload, reply="") -> str:
        name = str(payload.get("name") or "朋友")
        question = str(payload.get("wen") or "")
        answer = reply
        defaults = {
            "huanying": "欢迎&昵称&来到直播间。",
            "guanzhu": "感谢&昵称&的关注。",
            "dianzan": "感谢&昵称&的点赞。",
            "huifu": "#答案#",
            "baoshi": "现在是@时间@，感谢大家陪伴。",
        }
        template = self.template_text(project, kind) or defaults[kind]
        if kind == "huifu" and "#答案#" not in template:
            return str(answer or "").strip()
        template = random.choice(
            [part.strip() for part in template.split("$$$") if part.strip()] or [defaults[kind]]
        )
        template = re.sub(
            r"\{([^{}|]+(?:\|[^{}|]+)+)\}",
            lambda match: random.choice(match.group(1).split("|")),
            template,
        )
        replacements = {
            "&昵称&": name,
            "@问题@": question,
            "#答案#": answer,
            "@时间@": str(payload.get("date") or time.strftime("%H点%M分")),
            "#在线人数#": str(payload.get("zbj_num") or "很多"),
        }
        # Substitutions in an audience nickname cannot introduce new placeholders.
        return re.sub(
            r"&昵称&|@问题@|#答案#|@时间@|#在线人数#", lambda match: replacements[match.group()], template
        ).strip()

    def trigger_event(self, kind: str, payload: dict[str, Any]) -> bool:
        return self.queue_event(kind, payload) == "queued"

    def queue_event(self, kind, payload):
        if kind not in EVENT_TYPES or not isinstance(payload, dict):
            return "invalid"
        lane = "reply" if kind == "huifu" else "other"
        with self.lock:
            task_id = str(payload.get("task_id") or self.active_task_id or "")
            if payload.get("session_id") and payload["session_id"] != self.session_id:
                return "inactive"
            if not task_id or self.active_task_id != task_id:
                return "inactive"
            now = time.monotonic()
            pending = self.events[lane]
            project = self.projects[task_id]
            if project.get("interaction_settings"):
                if not project.get(kind + "_enabled", True):
                    return "disabled"
                raw = project.get(kind)
                try:
                    rule = json.loads(raw) if isinstance(raw, str) else raw
                    seconds = int(rule["pin"]) if isinstance(rule, dict) else 1
                except (ValueError, TypeError, KeyError):
                    seconds = 1
                if seconds <= 0:
                    return "disabled"
                if lane != "reply" and now - self.last_event_at.get(kind, -1e9) < seconds:
                    return "limited"
            key = None
            priority = 0
            opts = project.get("live_options", {})
            if lane == "reply":
                name, question = comment_fields(payload)
                if ignored_viewer(self.projects[task_id], name):
                    return "ignored"
                if not question:
                    return "empty"
                if str(self.projects[task_id].get("reply_enabled", True)).lower() in {"false", "0", "off"}:
                    return "disabled"
                viewer = str(payload.get("sec_uid") or payload.get("short_id") or "")[:128]
                self._expire()
                topic = ""
                if opts.get("smart"):
                    priority, topic = live_ops.intent(question)
                key = (normalized(name), viewer, normalized(question))
                self.ops.topics.append(topic or question[:60])
                self.recent_questions = {
                    k: v for k, v in self.recent_questions.items() if v is None or now - v < DUPLICATE_SECONDS
                }
                # HTTP may carry a user ID while WS only carries a nickname.
                if any(
                    (q == key[2] and (uid == viewer if uid and viewer else n == key[0]))
                    or (topic and live_ops.intent(q)[1] == topic)
                    for n, uid, q in self.recent_questions
                ):
                    self.ops.stats["merged"] += 1
                    self.duplicates += 1
                    return "duplicate"
                if len(pending) + len(self.ready_replies) + int(self.inflight_reply is not None) >= opts.get("limit", REPLY_LIMIT):
                    self.ops.stats["full"] += 1
                    self.rejected_full += 1
                    return "full"
                self.recent_questions[key] = None
                self.ops.stats["queued"] += 1
                identity = ("uid", viewer) if viewer else ("name", key[0])
                prev = ""
                if opts.get("smart") and identity[1]:
                    memory = self.ops.memory
                    if identity in memory and now - memory[identity][0] < 120:
                        prev = memory[identity][1]
                    memory.pop(identity, None)
                    if len(memory) >= 100:
                        memory.pop(next(iter(memory)))
                    memory[identity] = now, question
                payload = dict(name=name or "朋友", wen=question, prior=prev, priority=priority,
                               _deadline=now + opts.get("ttl", 90))
            else:
                if ignored_viewer(self.projects[task_id], payload.get("name")):
                    return "ignored"
                if (not project.get("interaction_settings") and now - self.last_event_at.get(kind, -1e9) < 2.0) or len(pending) >= 8:
                    return "limited"
                self.last_event_at[kind] = now
            index = next((i for i, entry in enumerate(pending)
                          if priority > entry[1].get("priority", 0)), len(pending)) if priority else len(pending)
            if kind != "huifu":
                payload = {k: v for k, v in payload.items() if k not in ("_deadline", "prior", "priority")}
            pending.insert(index, (kind, dict(payload), key))
            if lane not in self.workers:
                self.workers.add(lane)
                if lane == "reply":
                    self.reply_started = now
                threading.Thread(
                    target=self._drain_events,
                    args=(lane, task_id, self.generation),
                    daemon=True,
                    name=f"dianlan-{lane}",
                ).start()
            return "queued"

    def _drain_events(self, lane, task_id, generation):
        while True:
            with self.lock:
                if generation != self.generation:
                    return
                pending = self.events[lane]
                self._expire()
                if not pending:
                    self.workers.discard(lane)
                    self.changed.notify_all()
                    if lane == "reply" and self.deferred_first and self.clients:
                        self.kick_first()
                    return
                kind, payload, key = pending.popleft()
                if lane == "reply":
                    self.inflight_reply = key
                    self.reply_started = time.monotonic()
                project = dict(self.session_project(), _generation=generation, prior=payload.get("prior", ""))
                spoken, previous = self.spoken, self.previous_reply
                if project.get("live_options", {}).get("smart"):
                    previous = ""
                transition = (lane == "reply" and spoken and not pending and
                              project.get("live_options", {}).get("bridge") and self.ops.stats["ready"] % 3 == 0)
            try:
                reply = self.answer_question(payload["wen"], project, spoken, previous, payload.get("name", "")) if lane == "reply" else ""
                text = spoken_text(project, self.render_event(project, kind, payload, reply))
                if text and transition:
                    text += spoken_text(project, random.choice(("好，咱们接着聊。", "我们接着往下看。")))
                if not text:
                    raise ValueError("互动内容已被过滤")
                cfg = self._voice_config(project, "reply" if lane == "reply" else "main")
                with self.lock:
                    if generation != self.generation:
                        return
                if lane == "reply":
                    item = self._compress_narration(
                        self._media_item(text, dict(cfg, is_comment=True)), bitrate="32k"
                    )
                    item["kind"] = "huifu"
                else:
                    item = self._background_audio(text, cfg, generation)
                if not item:
                    return
                with self.lock:
                    if generation != self.generation:
                        Path(item["local_path"]).unlink(missing_ok=True)
                        return
                    if lane == "reply":
                        self.inflight_reply = None
                        self.recent_questions[key] = time.monotonic()
                        self.ops.stats["chars"] += len(text)
                        item["_deadline"] = payload["_deadline"]
                        if time.monotonic() >= item["_deadline"]:
                            self.ops.stats["expired"] += 1
                            continue
                        self.ops.stats["ready"] += 1
                        self.previous_reply = reply
                        if not self.clients:
                            self.ready_replies.append(item)
                            continue
                    if lane != "reply":
                        self.ops.stats["chars"] += len(text)
                    self._send_event(kind, item)
            except Exception as exc:
                with self.lock:
                    if generation != self.generation:
                        return
                    if lane == "reply":
                        self.inflight_reply = None
                        self.recent_questions.pop(key, None)
                    self.ops.stats["synthesis_failed"] += 1
                    self.last_error = str(exc)[:200] if isinstance(exc, ValueError) else f"{kind} 合成失败，请检查语音服务"
                    self.broadcast(
                        {
                            "type": kind + "_result",
                            "event": kind + "_result",
                            "code": 0,
                            "content": [
                                {"status": 3, "fail_txt": self.last_error, "name": payload.get("name", "")}
                            ],
                        }
                    )

    def _send_event(self, kind, item):
        self.broadcast(
            {
                "type": kind + "_result",
                "event": kind + "_result",
                "code": 1,
                "content": [self.public_audio(item)],
            }
        )

    def record_comment(self, payload: dict[str, Any]) -> None:
        allowed = {
            key: payload.get(key)
            for key in (
                "task_id",
                "account",
                "nickname",
                "comment_type",
                "comment_content",
                "sec_uid",
                "short_id",
                "comment_time",
            )
        }
        allowed["received_at"] = utc_now()
        with self.log_lock:
            live_ops.append_log(self.comment_log, allowed)

    def record_client_log(self, payload: dict[str, Any]) -> None:
        raw = {
            "received_at": utc_now(),
            "level": str(payload.get("level") or "log")[:20],
            "location": str(payload.get("location") or "")[:200],
            "args": str(payload.get("args") or "")[:12000],
        }
        with self.log_lock:
            live_ops.append_log(self.client_log, raw)


def create_app(settings: Settings, engine: LocalLiveEngine | None = None) -> tuple[FastAPI, LocalLiveEngine]:
    settings = settings.resolved()
    live = engine or LocalLiveEngine(settings)
    app = FastAPI(title="梦云点蓝本地服务器", version="1.0.0", docs_url="/docs")
    app.add_middleware(
        CORSMiddleware,
        allow_origins=["*"],
        allow_credentials=False,
        allow_methods=["*"],
        allow_headers=["*"],
    )
    app.mount("/media", StaticFiles(directory=live.media_dir), name="media")
    # Upload URLs are opaque handles. Never serve raw recordings or private screenshots.

    def authenticated(request: Request) -> bool:
        supplied = request.headers.get("token", "")
        authorization = request.headers.get("authorization", "")
        if authorization.lower().startswith("bearer "):
            supplied = authorization[7:].strip()
        return hmac.compare_digest(supplied.encode(), settings.token.encode())

    def authorized(request: Request) -> None:
        if not authenticated(request):
            raise HTTPException(status_code=401, detail="本地服务器 Token 不正确")

    @app.get("/")
    async def root() -> dict[str, Any]:
        return {
            "name": "梦云点蓝本地服务器",
            "http": settings.public_base_url,
            "websocket": settings.websocket_url,
            "health": "/health",
        }

    @app.get("/studio", include_in_schema=False)
    async def mobile_studio() -> FileResponse:
        page = BASE / "android_client" / "studio" / "index.html"
        if not page.is_file():
            raise HTTPException(status_code=404, detail="未安装手机工作台页面")
        return FileResponse(
            page,
            media_type="text/html",
            headers={
                "Cache-Control": "no-store",
                "X-Content-Type-Options": "nosniff",
                "Referrer-Policy": "no-referrer",
                "Content-Security-Policy": "default-src 'self'; script-src 'self' 'unsafe-inline'; "
                "style-src 'self' 'unsafe-inline'; media-src 'self' blob:; "
                "object-src 'none'; base-uri 'none'; frame-ancestors 'self'",
            },
        )

    @app.get("/manage", include_in_schema=False)
    def manage():
        return FileResponse(BASE / "android_client/studio/manage.html", headers={
            "Cache-Control": "no-store", "X-Frame-Options": "DENY",
            "Content-Security-Policy": "default-src 'self'; script-src 'self' 'unsafe-inline'; "
                                       "style-src 'self' 'unsafe-inline'; base-uri 'none'; form-action 'self'",
        })

    @app.get("/pair.png", include_in_schema=False)
    def pair():
        buf = io.BytesIO()
        qrcode.make(settings.public_base_url).save(buf, format="PNG")
        return Response(buf.getvalue(), media_type="image/png", headers={"Cache-Control": "no-store"})

    @app.get("/api/local/monitor", dependencies=[Depends(authorized)])
    def monitor():
        with live.lock:
            live._expire()
            return ok(dict(status=live.status(), current=live.ops.summary() if live.session_id else None,
                           history=live.ops.history, prices=live.ops.prices, products=live.ops.products,
                           address=settings.public_base_url))

    @app.post("/api/local/products", dependencies=[Depends(authorized)])
    async def save_product(request: Request):
        try:
            data = await request_data(request)
            with live.lock:
                live.ops.save(data)
                return ok(live.ops.products)
        except ValueError as exc:
            return fail(str(exc), 422)
        except OSError:
            return fail("商品库写入失败", 500)

    @app.post("/api/local/prices", dependencies=[Depends(authorized)])
    async def set_prices(request: Request):
        data = await request_data(request)
        try:
            prices = {k: float(data[k]) for k in ("model", "voice")}
            if not all(0 <= v <= 100000 for v in prices.values()):
                raise ValueError()
            with live.lock:
                live_ops.write_json(live.ops.price_file, prices)
                live.ops.prices = prices
                return ok(prices)
        except (ValueError, TypeError, KeyError, OverflowError):
            return fail("请填写非负单价", 422)
        except OSError:
            return fail("单价保存失败", 500)

    @app.post("/api/local/playback", dependencies=[Depends(authorized)])
    async def playback(request: Request):
        data = await request_data(request)
        with live.lock:
            if not live.session_id or data.get("session_id") != live.session_id:
                return fail("场次已结束", 409)
            event = str(data.get("event"))
            receipt = str(data.get("receipt", ""))[:80]
            if not receipt or event not in ("played", "failed", "skipped", "dropped", "muted"):
                return fail("未知播放记录", 422)
            if receipt not in live.ops.reports:
                live.ops.reports.append(receipt)
                live.ops.stats[event] += 1
            return ok(True)

    @app.post("/api/local/voice", dependencies=[Depends(authorized)])
    async def session_voice(request: Request):
        data = await request_data(request)
        with live.lock:
            if not live.session_id or data.get("session_id") != live.session_id:
                return fail("场次已结束", 409)
            try:
                voice = live.lookup_voice(data.get("id"), live.bridge.config())
                live.ops.voice = voice["id"]
                return ok({"name": voice["name"]})
            except ValueError as exc:
                return fail(str(exc), 422)

    @app.post("/api/local/insert", dependencies=[Depends(authorized)])
    @app.post("/api/local/rehearse", dependencies=[Depends(authorized)])
    async def clip(request: Request):
        data = await request_data(request)
        insert = request.url.path.endswith("/insert")
        try:
            with live.lock:
                if insert and (not live.session_id or data.get("session_id") != live.session_id):
                    return fail("场次已结束", 409)
                project = live.session_project() if insert else data
                text = spoken_text(project, str(data.get("text") or "")[:300 if insert else 100])
                if not text:
                    return fail("请填写可播出的文字", 422)
                cfg = live._voice_config(project)
            item = await run_in_threadpool(live._media_item, text, cfg)
            if insert:
                with live.lock:
                    if live.session_id != data["session_id"]:
                        return fail("场次已结束", 409)
                    live.ops.stats["chars"] += len(text)
            return ok(live.public_audio(item))
        except (TypeError, ValueError, RuntimeError, OSError):
            return fail("合成失败，请检查音色和电脑语音服务", 422)

    @app.get("/health")
    async def health() -> dict[str, Any]:
        return {"ok": True, "time": utc_now(), "lan_base": live.lan_base_url(), "status": live.status()}

    @app.post("/api/local/status", dependencies=[Depends(authorized)])
    @app.get("/api/local/status", dependencies=[Depends(authorized)])
    async def local_status() -> dict[str, Any]:
        with live.lock:
            return ok(dict(live.status(), session_id=live.session_id, device=live.ops.device,
                           model_configured=bool(live.bridge.config().get("key"))))

    @app.post("/api/Login/in")
    async def login(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        if str(payload.get("account") or "") != settings.account or not hmac.compare_digest(
            str(payload.get("password") or "").encode(), settings.password.encode()
        ):
            return fail("账号或密码不正确")
        info = user_info(settings)
        return ok(
            {
                "token": settings.token,
                "access_token": settings.token,
                "userinfo": info,
                **info,
                "realtime": {"websocket_url": settings.websocket_url},
            },
            "登录成功",
        )

    @app.post("/api/Login/zc")
    async def register(request: Request) -> dict[str, Any]:
        return fail("本地版请使用电脑配置中的账号", 410)

    @app.get("/api/login/user", dependencies=[Depends(authorized)])
    @app.post("/api/login/user", dependencies=[Depends(authorized)])
    async def get_user() -> dict[str, Any]:
        return ok(user_info(settings))

    def project_result(payload, message):
        try:
            device = str(payload.pop("device", "未命名设备"))[:64]
            takeover = payload.pop("takeover_session", None)
            with live.lock:
                if takeover != live.session_id:
                    return fail("直播占用状态已改变，请重新检查后确认接管，或先结束原场次", 409)
                project = live.save_project(payload)
                live.ops.device = device
                return ok(project, message)
        except OSError:
            return fail("电脑无法保存直播配置，请检查磁盘和权限", 500)
        except (ValueError, TypeError, OverflowError) as exc:
            return fail(str(exc) if isinstance(exc, ValueError) else "请检查直播参数", 422)

    @app.post("/api/project/add", dependencies=[Depends(authorized)])
    async def project_add(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        return project_result(payload, "创建成功")

    @app.post("/api/project/restart", dependencies=[Depends(authorized)])
    async def project_restart(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        return project_result(payload, "重启成功")

    @app.post("/api/project/stop", dependencies=[Depends(authorized)])
    async def project_stop(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        return live.stop_session(payload.get("task_id"), payload.get("session_id"))

    @app.post("/api/project/lists", dependencies=[Depends(authorized)])
    async def project_lists() -> dict[str, Any]:
        return ok(live.list_projects())

    @app.post("/api/project/find_list", dependencies=[Depends(authorized)])
    async def project_find(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        project = live.get_project(payload.get("task_id"))
        return ok(project) if project else fail("直播任务不存在")

    @app.post("/api/project/delete", dependencies=[Depends(authorized)])
    async def project_delete(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        return ok({"deleted": True}) if live.delete_project(payload.get("task_id")) else fail("直播任务不存在")

    @app.post("/api/Business1/live_voice_clone_list", dependencies=[Depends(authorized)])
    async def voice_list() -> dict[str, Any]:
        return ok(live.list_voices())

    @app.post("/api/Business1/sinitiate", dependencies=[Depends(authorized)])
    async def voice_create(request: Request) -> dict[str, Any]:
        try:
            return ok(await run_in_threadpool(live.create_voice, await request_data(request)), "试听验证通过")
        except (ValueError, OSError) as exc:
            return fail(str(exc) if isinstance(exc, ValueError) else "电脑保存音色失败", 422)

    @app.post("/api/Business1/delete_data", dependencies=[Depends(authorized)])
    async def voice_delete(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        voice_id = payload.get("id") or payload.get("request_id")
        try:
            return ok({"deleted": True}) if live.delete_voice(voice_id) else fail("内置或电脑音色不可在手机删除", 422)
        except ValueError as exc:
            return fail(str(exc), 422)

    @app.post("/api/local/library", dependencies=[Depends(authorized)])
    def library():
        try:
            return ok(dict(desktop_library(BASE / "data" / "copywriting", live.bridge.config()), products=live.ops.products))
        except (OSError, ValueError, TypeError):
            return fail("电脑端资料读取失败，请检查话术文件和声音参数", 422)

    @app.post("/api/local/preview", dependencies=[Depends(authorized)])
    async def voice_preview(request: Request):
        payload = await request_data(request)
        try:
            return ok(await run_in_threadpool(live.preview_voice, payload.get("id")))
        except (ValueError, OSError) as exc:
            return fail(str(exc) if isinstance(exc, ValueError) else "试听文件写入失败", 422)

    @app.post("/api/local/default-voice", dependencies=[Depends(authorized)])
    async def default_voice(request: Request):
        payload = await request_data(request)
        try:
            if not payload.get("id"):
                return fail("请选择默认音色", 422)
            voice = live.lookup_voice(payload["id"], live.bridge.config())
            if not voice.get("built_in") and not voice.get("verified"):
                await run_in_threadpool(live.preview_voice, voice["id"])
            await run_in_threadpool(live.bridge.set_default, voice)
            return ok({"id": voice["id"]})
        except (ValueError, OSError) as exc:
            return fail(str(exc) if isinstance(exc, ValueError) else "电脑音色设置未保存", 422)

    @app.post("/api/local/check", dependencies=[Depends(authorized)])
    async def service_check(request: Request):
        service = (await request_data(request)).get("service")
        cfg = live.bridge.config()
        if service == "model":
            passed, message = await run_in_threadpool(probe_model, cfg)
        elif service in ("edge", "clone"):
            try:
                voices = live.voices_for(cfg)
                v = voices[0] if service == "edge" else next(
                    (v for v in voices if not v.get("built_in") and v.get("is_default")),
                    next((v for v in voices if not v.get("built_in")), None))
                if not v:
                    return ok({"ok": False, "message": "请先添加参考录音和原文"})
                preview = await run_in_threadpool(live.preview_voice, v["id"])
                return ok({"ok": True, "message": v["name"] + " · 合成和解码通过", "url": preview["mp3two"]})
            except (ValueError, OSError) as exc:
                passed, message = False, str(exc) if isinstance(exc, ValueError) else "语音文件不可用"
        else:
            return fail("请选择检测服务", 422)
        return ok({"ok": passed, "message": message})


    @app.post("/api/Business2/index", dependencies=[Depends(authorized)])
    async def next_script(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        with live.lock:
            session_id = payload.get("session_id")
            if session_id and session_id != live.session_id:
                return fail("本场直播已结束", 409)
            return ok(live.next_main_audio(payload.get("task_id"), session_id, payload.get("reply_only") is True))

    @app.post("/api/Business3/create_huashu", dependencies=[Depends(authorized)])
    async def create_script(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        try:
            text, used_model = await run_in_threadpool(live.generate_script, str(payload.get("text") or ""))
            return ok({"huashu": text, "text": text, "content": text, "dubao_text": text, "used_model": used_model},
                      "生成成功" if used_model else "未获得模型回复，已生成本地模板")
        except (ValueError, OSError) as exc:
            return fail(str(exc), 422)

    @app.post("/api/Business4/index", dependencies=[Depends(authorized)])
    @app.post("/api/Business5/index", dependencies=[Depends(authorized)])
    async def card_key() -> dict[str, Any]:
        return fail("本地版不提供卡密服务", 410)

    @app.post("/api/Index/yhmx", dependencies=[Depends(authorized)])
    @app.get("/api/Index/yhmx", dependencies=[Depends(authorized)])
    async def usage_list() -> dict[str, Any]:
        return fail("本地版不进行计费，暂无账单", 410)

    @app.post("/api/Update/upload", dependencies=[Depends(authorized)])
    async def upload(file: UploadFile = File(...)) -> dict[str, Any]:
        suffix = Path(file.filename or "").suffix.lower()
        allowed = AUDIO_SUFFIXES | {".png", ".jpg", ".jpeg", ".webp"}
        if suffix not in allowed:
            raise HTTPException(status_code=400, detail="不支持的上传文件类型")
        name = uuid.uuid4().hex + suffix
        target = live.upload_dir / name
        size = 0
        try:
            with target.open("wb") as handle:
                while chunk := await file.read(1024 * 1024):
                    size += len(chunk)
                    if size > MAX_UPLOAD_BYTES:
                        raise HTTPException(status_code=413, detail="上传文件超过 32MB 限制")
                    handle.write(chunk)
        except Exception:
            target.unlink(missing_ok=True)
            raise
        finally:
            await file.close()
        if size == 0:
            target.unlink(missing_ok=True)
            raise HTTPException(status_code=400, detail="上传文件为空")
        url = live.public_file("uploads", name)
        return ok({"url": url, "file_url": url, "path": url, "size": size}, "上传成功")

    @app.post("/api/che1/recognize", dependencies=[Depends(authorized)])
    async def recognize_images(request: Request) -> dict[str, Any]:
        try:
            result = await run_in_threadpool(image_script, live.bridge.config(), await request_data(request),
                                             live.upload_dir, settings.vision_model)
            return ok({"text": result, "huashu": result})
        except (ValueError, OSError) as exc:
            return fail(str(exc) if isinstance(exc, ValueError) else "图片读取失败", 422)

    @app.post("/api/sv.liveTask/submitTaskRecord")
    async def submit_comment(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        # Keep legacy anonymous telemetry log-only. It must never trigger model usage.
        kind = str(payload.get("comment_type", "")).strip().lower()
        result = "log_only"
        if (
            authenticated(request)
            and payload.get("task_id")
            and kind in {"", "1", "2", "comment", "chat", "huifu", "评论", "弹幕", "webcastchatmessage"}
        ):
            result = live.queue_event("huifu", payload)
        await run_in_threadpool(live.record_comment, payload)
        return ok({"accepted": True, "reply_queued": result == "queued", "reply_status": result}, "弹幕已接收")

    @app.post("/api/local/client-log")
    async def client_log(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        await run_in_threadpool(live.record_client_log, payload)
        return ok({"accepted": True}, "客户端日志已接收")

    @app.websocket("/ws")
    async def websocket_endpoint(websocket: WebSocket) -> None:
        await websocket.accept()
        client = WSClient(websocket)
        sender = asyncio.create_task(client.sender())
        pinger = asyncio.create_task(client.pinger())
        client.put_nowait({"event": "live.connected", "content": [], "timestamp": int(time.time() * 1000)})
        try:
            while True:
                raw = await websocket.receive_text()
                try:
                    message = json.loads(raw)
                except json.JSONDecodeError:
                    client.put_nowait({"code": 0, "event": "live.error", "data": {"message": "消息不是有效 JSON"}})
                    continue
                if not isinstance(message, dict):
                    continue
                message_type = str(message.get("type") or "")
                if message_type == "probe":
                    valid = hmac.compare_digest(str(message.get("token") or "").encode(), settings.token.encode())
                    client.put_nowait({"event": "probe.result", "ok": valid})
                elif message_type == "auth.frontend":
                    if not hmac.compare_digest(str(message.get("token") or "").encode(), settings.token.encode()):
                        client.put_nowait(
                            {"code": 0, "event": "live.error", "data": {"message": "本地 Token 不正确"}}
                        )
                        await websocket.close(code=1008, reason="invalid token")
                        break
                    initial = not client.authenticated
                    if initial:
                        client.session_id = message.get("session_id")
                    if client.session_id and client.session_id != live.session_id:
                        await websocket.send_json({"event": "live.stopped", "session_id": client.session_id,
                                                   "code": 1, "content": []})
                        break
                    client.authenticated = True
                    client.put_nowait(
                        {
                            "code": 1,
                            "event": "live.authenticated",
                            "type": "live.authenticated",
                            "data": "ok",
                            "content": [],
                        }
                    )
                    if initial:
                        live.register(client)
                        live.kick_first()
                elif message_type == "pong":
                    continue
                elif not client.authenticated:
                    client.put_nowait({"code": 0, "event": "live.error", "data": {"message": "请先登录"}})
                elif client.session_id and client.session_id != live.session_id:
                    break
                elif message_type == "live.stop":
                    content = message.get("content") or [{}]
                    first = content[0] if isinstance(content, list) else content
                    if not isinstance(first, dict):
                        continue
                    result = live.stop_session(first.get("task_id"), client.session_id or first.get("session_id"))
                    if result["code"] != 1:
                        client.put_nowait({"code": 0, "event": "live.error", "data": {"message": result["msg"]}})
                    elif not client.session_id:
                        client.put_nowait({"code": 1, "event": "live.stopped", "type": "live.stopped", "content": []})
                elif message_type in EVENT_TYPES:
                    content = message.get("content") or [{}]
                    for event in content if isinstance(content, list) else [content]:
                        if live.queue_event(message_type, event) == "full":
                            client.put_nowait(
                                {"code": 0, "event": "live.error", "data": {"message": "评论队列已满，请稍后再试"}}
                            )
        except WebSocketDisconnect:
            pass
        finally:
            live.unregister(client)
            sender.cancel()
            pinger.cancel()
            await asyncio.gather(sender, pinger, return_exceptions=True)

    return app, live


def main() -> None:
    parser = argparse.ArgumentParser(description="梦云点蓝 APK 本地兼容服务器")
    parser.add_argument("--config", type=Path, default=DEFAULT_CONFIG_PATH)
    parser.add_argument("--host")
    parser.add_argument("--port", type=int)
    parser.add_argument("--public-base-url")
    parser.add_argument("--continuous-narration", action="store_true", help="按长块连续合成主播参考话术")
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
    print("电脑管理:", settings.public_base_url + "/manage")
    print("登录账号:", settings.account)
    if args.check:
        return
    app, _ = create_app(settings)
    uvicorn.run(app, host=settings.host, port=settings.port, access_log=False, log_level="info")


if __name__ == "__main__":
    main()
