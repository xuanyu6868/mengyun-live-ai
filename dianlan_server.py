"""Dianlan-compatible local server for the single-customer Mengyun AI live setup.

The Android APK keeps its original UI, Douyin client and phone-side audio playback.
This module replaces only the remote HTTP/WebSocket service and reuses the desktop
project's model and speech synthesis configuration.
"""

from __future__ import annotations

import argparse
import asyncio
import hmac
import json
import os
import random
import re
import shutil
import socket
import threading
import time
import uuid
from collections import deque
from dataclasses import dataclass, replace
from datetime import datetime, timezone
from pathlib import Path
from typing import Any
from urllib.parse import parse_qs, quote, unquote, urlsplit

import uvicorn
from fastapi import Depends, FastAPI, File, HTTPException, Request, UploadFile, WebSocket, WebSocketDisconnect
from fastapi.middleware.cors import CORSMiddleware
from fastapi.staticfiles import StaticFiles
from starlette.concurrency import run_in_threadpool

from model_service import ai_chat

BASE = Path(__file__).resolve().parent
DEFAULT_CONFIG_PATH = BASE / "dianlan_config.json"
MAX_UPLOAD_BYTES = 200 * 1024 * 1024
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
    password: str = "mengyun123"
    token: str = "mengyun-dianlan-local-token"

    def resolved(self) -> "Settings":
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
    return Settings(**known).resolved()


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
        "compute_minutes": 999999,
        "balance_hour": 999999,
        "balance": 999999,
        "totalLiveHours": 0,
        "expire_date": "2099-12-31",
        "tg_money": "0",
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

    def synthesize(self, text: str, config: dict[str, Any]) -> Path:
        from mengyun_rebuild import synthesize

        return Path(synthesize(text, config))


class WSClient:
    def __init__(self, websocket: WebSocket):
        self.websocket = websocket
        self.loop = asyncio.get_running_loop()
        self.outbox: asyncio.Queue[dict[str, Any]] = asyncio.Queue(maxsize=200)
        self.authenticated = False

    def put_nowait(self, payload: dict[str, Any]) -> None:
        try:
            self.outbox.put_nowait(payload)
        except asyncio.QueueFull:
            try:
                self.outbox.get_nowait()
                self.outbox.put_nowait(payload)
            except (asyncio.QueueEmpty, asyncio.QueueFull):
                pass

    def put_threadsafe(self, payload: dict[str, Any]) -> None:
        self.loop.call_soon_threadsafe(self.put_nowait, payload)

    async def sender(self) -> None:
        while True:
            payload = await self.outbox.get()
            await self.websocket.send_text(json.dumps(payload, ensure_ascii=False))

    async def pinger(self) -> None:
        while True:
            await asyncio.sleep(15)
            self.put_nowait({"type": "ping", "content": [], "timestamp": int(time.time() * 1000)})


class LocalLiveEngine:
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
        self.synth_lock = threading.Lock()
        self.projects: dict[str, dict[str, Any]] = {}
        self.custom_voices: dict[str, dict[str, Any]] = {}
        self.active_task_id: str | None = None
        self.generation = 0
        self.script_cursor = 0
        self.main_queue: deque[dict[str, Any]] = deque()
        self.main_synth_job: str | None = None
        self.main_job_first = False
        self.first_pushed = False
        self.last_error = ""
        self.clients: set[WSClient] = set()
        self.last_event_at: dict[str, float] = {}
        self._load_state()

    def _load_state(self) -> None:
        try:
            raw = json.loads(self.state_path.read_text(encoding="utf-8-sig"))
            self.projects = {str(k): dict(v) for k, v in raw.get("projects", {}).items()}
            self.custom_voices = {str(k): dict(v) for k, v in raw.get("voices", {}).items()}
        except FileNotFoundError:
            pass
        except (OSError, ValueError, TypeError, AttributeError) as exc:
            print("读取点蓝本地状态失败，将使用空状态:", exc)

    def _save_state(self) -> None:
        raw = json.dumps(
            {"projects": self.projects, "voices": self.custom_voices},
            ensure_ascii=False,
            indent=2,
        )
        tmp = self.state_path.with_suffix(".tmp")
        tmp.write_text(raw, encoding="utf-8")
        tmp.replace(self.state_path)

    def public_file(self, category: str, name: str) -> str:
        return f"{self.settings.public_base_url}/{category}/{quote(name)}"

    def built_in_voices(self) -> list[dict[str, Any]]:
        names = ["晓晓·内置女声", "小艺·内置女声", "小涵·内置女声", "云希·内置男声"]
        return [
            {
                "id": index + 1,
                "request_id": index + 1,
                "name": name,
                "status": 2,
                "mp3url": "",
                "audio_url": "",
                "built_in": True,
                "huashu_youhua": "Edge TTS 内置音色，无需上传参考音频",
            }
            for index, name in enumerate(names)
        ]

    def list_voices(self) -> list[dict[str, Any]]:
        with self.lock:
            custom = sorted(self.custom_voices.values(), key=lambda item: int(item["id"]))
        return self.built_in_voices() + custom

    def _next_voice_id(self) -> int:
        used = [int(value) for value in self.custom_voices] or [99]
        return max(100, max(used) + 1)

    def resolve_upload(self, url: str) -> Path:
        value = str(url or "").strip()
        if not value:
            raise ValueError("缺少参考音频地址")
        parsed = urlsplit(value)
        marker = "/uploads/"
        if marker not in parsed.path:
            raise ValueError("参考音频必须先通过 /api/Update/upload 上传")
        name = Path(unquote(parsed.path.split(marker, 1)[1])).name
        path = self.upload_dir / name
        if not path.is_file() or path.parent.resolve() != self.upload_dir.resolve():
            raise ValueError("上传的参考音频不存在")
        return path

    def create_voice(self, payload: dict[str, Any]) -> dict[str, Any]:
        name = str(payload.get("name") or "我的克隆音色").strip()[:80]
        prompt = str(payload.get("huashu_youhua") or "").strip()[:2000]
        source_url = str(payload.get("mp3url") or "").strip()
        if not prompt:
            raise ValueError("请输入参考音频对应的原文")
        source = self.resolve_upload(source_url)
        with self.lock:
            voice_id = self._next_voice_id()
            suffix = source.suffix.lower() or ".wav"
            target = self.voice_ref_dir / f"voice-{voice_id}{suffix}"
            shutil.copy2(source, target)
            voice = {
                "id": voice_id,
                "request_id": voice_id,
                "name": name,
                "status": 2,
                "mp3url": source_url,
                "audio_url": source_url,
                "huashu_youhua": prompt,
                "reference_path": str(target),
                "built_in": False,
                "created_at": utc_now(),
            }
            self.custom_voices[str(voice_id)] = voice
            self._save_state()
            return dict(voice)

    def delete_voice(self, voice_id: Any) -> bool:
        key = str(voice_id or "")
        with self.lock:
            voice = self.custom_voices.pop(key, None)
            if voice is None:
                return False
            self._save_state()
        try:
            Path(voice.get("reference_path", "")).unlink(missing_ok=True)
        except OSError:
            pass
        return True

    def save_project(self, payload: dict[str, Any]) -> dict[str, Any]:
        supplied = payload.get("live_broadcast_config_id") or payload.get("task_id")
        with self.lock:
            task_id = str(supplied or (max([int(k) for k in self.projects if k.isdigit()] or [1000]) + 1))
            project = dict(self.projects.get(task_id, {}))
            project.update({key: value for key, value in payload.items() if value is not None})
            project["task_id"] = int(task_id) if task_id.isdigit() else task_id
            project["id"] = project["task_id"]
            project["config_name"] = str(project.get("config_name") or f"本地直播 {task_id}")
            project["live_duration"] = int(project.get("live_duration") or 0)
            project["updated_at"] = utc_now()
            self.projects[task_id] = project
            self._save_state()
            self._activate_locked(task_id)
            return dict(project)

    def _activate_locked(self, task_id: str) -> None:
        self.active_task_id = task_id
        self.generation += 1
        self.script_cursor = 0
        self.main_queue.clear()
        self.main_synth_job = None
        self.main_job_first = False
        self.first_pushed = False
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
                self.active_task_id = None
                self.generation += 1
                self.main_queue.clear()
                self.main_synth_job = None
            self._save_state()
            return True

    def stop(self, task_id: Any = None) -> None:
        with self.lock:
            if task_id is None or self.active_task_id == str(task_id):
                self.active_task_id = None
                self.generation += 1
                self.main_queue.clear()
                self.main_synth_job = None
                self.main_job_first = False
                self.first_pushed = False

    def status(self) -> dict[str, Any]:
        with self.lock:
            return {
                "active_task_id": self.active_task_id,
                "main_queue": len(self.main_queue),
                "synthesizing": self.main_synth_job is not None,
                "first_pushed": self.first_pushed,
                "last_error": self.last_error,
                "projects": len(self.projects),
                "voices": len(self.list_voices()),
                "websocket_clients": len(self.clients),
                "public_base_url": self.settings.public_base_url,
            }

    def _task_and_generation(self, task_id: str) -> tuple[dict[str, Any], int]:
        with self.lock:
            if self.active_task_id != task_id or task_id not in self.projects:
                raise RuntimeError("直播任务已停止或不存在")
            return dict(self.projects[task_id]), self.generation

    @staticmethod
    def split_script(text: str) -> list[str]:
        raw = str(text or "").replace("\r", "").strip()
        if not raw:
            return ["欢迎大家来到直播间，今天会为大家详细介绍直播间的商品。"]
        pieces = re.split(r"\n+|(?<=[。！？!?；;])\s*", raw)
        result = [piece.strip(" \t,，") for piece in pieces if piece.strip(" \t,，")]
        return result or [raw]

    def _next_script(self, project: dict[str, Any]) -> str:
        lines = self.split_script(str(project.get("huashu_youhua") or project.get("huashu") or ""))
        with self.lock:
            line = lines[self.script_cursor % len(lines)]
            self.script_cursor += 1
            return line

    def _voice_config(self, project: dict[str, Any]) -> dict[str, Any]:
        cfg = dict(self.bridge.config())
        voice_id = str(project.get("live_voice_clone_id") or project.get("shengyin_kelong_id") or "1")
        voice = next((item for item in self.list_voices() if str(item["id"]) == voice_id), None)
        if voice is None:
            raise RuntimeError("直播任务选择的发音人不存在")
        if voice.get("built_in"):
            cfg["voice"] = max(0, min(3, int(voice_id) - 1))
        else:
            reference = Path(str(voice.get("reference_path") or ""))
            if not reference.is_file():
                raise RuntimeError("克隆音色的参考音频不存在")
            cfg["voice"] = 4
            cfg["sovits_ref"] = str(reference)
            cfg["sovits_prompt"] = str(voice.get("huashu_youhua") or "")
        try:
            speed = float(project.get("speed1") or 1.0)
            percent = max(-50, min(100, round((speed - 1.0) * 100)))
            cfg["speed"] = f"{percent:+d}%"
        except (TypeError, ValueError):
            pass
        return cfg

    def _media_item(self, text: str, config: dict[str, Any]) -> dict[str, Any]:
        with self.synth_lock:
            source = Path(self.bridge.synthesize(text, config))
        if not source.is_file():
            raise RuntimeError("语音合成服务未返回音频文件")
        suffix = source.suffix.lower() if source.suffix.lower() in (".mp3", ".wav", ".m4a", ".aac", ".ogg") else ".mp3"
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

    @staticmethod
    def public_audio(item: dict[str, Any]) -> dict[str, Any]:
        return {key: value for key, value in item.items() if key != "local_path"}

    def schedule_main(self, task_id: Any = None, first: bool = False) -> None:
        with self.lock:
            key = self.active_task_id if task_id is None else str(task_id)
            if not key or key not in self.projects or self.active_task_id != key:
                return
            if len(self.main_queue) >= 2:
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

    def _main_worker(self, task_id: str, generation: int, job: str) -> None:
        item: dict[str, Any] | None = None
        try:
            project, _ = self._task_and_generation(task_id)
            text = self._next_script(project)
            item = self._media_item(text, self._voice_config(project))
            with self.lock:
                if generation != self.generation or self.active_task_id != task_id:
                    item = None
                    return
                push_first = self.main_job_first and not self.first_pushed and bool(self.clients)
                if push_first:
                    self.first_pushed = True
                else:
                    self.main_queue.append(item)
            if push_first:
                self.broadcast(
                    {
                        "type": "follow_up_script_result",
                        "event": "follow_up_script_result",
                        "code": 1,
                        "content": [self.public_audio(item)],
                    }
                )
        except Exception as exc:  # Keep the APK polling; expose a concise local error.
            with self.lock:
                self.last_error = str(exc)[:500]
            print("主话术合成失败:", exc)
        finally:
            if item is not None and generation != self.generation:
                try:
                    Path(item["local_path"]).unlink(missing_ok=True)
                except OSError:
                    pass
            with self.lock:
                if self.main_synth_job == job:
                    self.main_synth_job = None
                    self.main_job_first = False

    def next_main_audio(self, task_id: Any) -> dict[str, Any] | None:
        key = str(task_id or "")
        with self.lock:
            if self.active_task_id != key:
                return None
            item = self.main_queue.popleft() if self.main_queue else None
            if item is not None:
                self.first_pushed = True
        self.schedule_main(key)
        return self.public_audio(item) if item else None

    def kick_first(self) -> None:
        with self.lock:
            key = self.active_task_id
            item = self.main_queue.popleft() if self.main_queue else None
            if item is not None:
                self.first_pushed = True
        if item is not None:
            self.broadcast(
                {
                    "type": "follow_up_script_result",
                    "event": "follow_up_script_result",
                    "code": 1,
                    "content": [self.public_audio(item)],
                }
            )
            return
        self.schedule_main(key, first=True)

    def register(self, client: WSClient) -> None:
        with self.lock:
            self.clients.add(client)

    def unregister(self, client: WSClient) -> None:
        with self.lock:
            self.clients.discard(client)

    def broadcast(self, payload: dict[str, Any]) -> None:
        with self.lock:
            clients = list(self.clients)
        for client in clients:
            client.put_threadsafe(payload)

    def generate_script(self, text: str) -> str:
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
            return answer
        return (
            "欢迎大家来到直播间。\n"
            "接下来为大家介绍直播间的商品。"
            f"{value}\n"
            "有需要的朋友可以点开商品链接查看规格和详情，喜欢的话再下单。"
        )

    def answer_question(self, question: str, anchor: str = "主播") -> str:
        value = str(question or "").strip()
        qa_path = BASE / "data" / "问答库.json"
        try:
            qa = json.loads(qa_path.read_text(encoding="utf-8-sig"))
            for key, answers in qa.items():
                if key and key in value and answers:
                    return str(random.choice(answers)).replace("{cur_time}", time.strftime("%H:%M"))
        except (OSError, ValueError, TypeError, AttributeError):
            pass
        cfg = self.bridge.config()
        prompt = f"你是主播{anchor}，请用一句简短、自然、不过分承诺的口语回复观众问题：{value}"
        answer = ai_chat(prompt, cfg)
        return answer or "这个问题可以关注直播间商品详情，我也会继续为大家说明。"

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

    def render_event(self, project: dict[str, Any], kind: str, payload: dict[str, Any]) -> str:
        name = str(payload.get("name") or "朋友")
        question = str(payload.get("wen") or "")
        answer = self.answer_question(question, str(self.bridge.config().get("anchor") or "主播")) if kind == "huifu" else ""
        defaults = {
            "huanying": "欢迎&昵称&来到直播间。",
            "guanzhu": "感谢&昵称&的关注。",
            "dianzan": "感谢&昵称&的点赞。",
            "huifu": "&昵称&，#答案#",
            "baoshi": "现在是@时间@，感谢大家陪伴。",
        }
        template = self.template_text(project, kind) or defaults[kind]
        template = random.choice([part.strip() for part in template.split("$$$") if part.strip()] or [defaults[kind]])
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
        for key, value in replacements.items():
            template = template.replace(key, value)
        return template.strip() or defaults[kind].replace("&昵称&", name).replace("#答案#", answer)

    def trigger_event(self, kind: str, payload: dict[str, Any]) -> bool:
        if kind not in EVENT_TYPES:
            return False
        task_id = str(payload.get("task_id") or self.active_task_id or "")
        with self.lock:
            if not task_id or self.active_task_id != task_id or task_id not in self.projects:
                return False
            now = time.monotonic()
            minimum = 1.0 if kind == "huifu" else 2.0
            if now - self.last_event_at.get(kind, -1e9) < minimum:
                return False
            self.last_event_at[kind] = now
            generation = self.generation
        threading.Thread(
            target=self._event_worker,
            args=(kind, task_id, generation, dict(payload)),
            daemon=True,
            name=f"dianlan-{kind}-tts",
        ).start()
        return True

    def _event_worker(self, kind: str, task_id: str, generation: int, payload: dict[str, Any]) -> None:
        try:
            project, _ = self._task_and_generation(task_id)
            text = self.render_event(project, kind, payload)
            item = self._media_item(text, self._voice_config(project))
            with self.lock:
                if generation != self.generation or self.active_task_id != task_id:
                    return
            message_type = kind + "_result"
            self.broadcast(
                {
                    "type": message_type,
                    "event": message_type,
                    "code": 1,
                    "content": [self.public_audio(item)],
                }
            )
        except Exception as exc:
            print(f"{kind} 合成失败:", exc)
            self.broadcast(
                {
                    "type": kind + "_result",
                    "event": kind + "_result",
                    "code": 0,
                    "content": [{"status": 3, "fail_txt": str(exc)[:300], "name": payload.get("name", "")}],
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
        with self.comment_log.open("a", encoding="utf-8") as handle:
            handle.write(json.dumps(allowed, ensure_ascii=False) + "\n")

    def record_client_log(self, payload: dict[str, Any]) -> None:
        raw = {
            "received_at": utc_now(),
            "level": str(payload.get("level") or "log")[:20],
            "location": str(payload.get("location") or "")[:200],
            "args": str(payload.get("args") or "")[:12000],
        }
        with self.client_log.open("a", encoding="utf-8") as handle:
            handle.write(json.dumps(raw, ensure_ascii=False) + "\n")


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
    app.mount("/uploads", StaticFiles(directory=live.upload_dir), name="uploads")

    def authorized(request: Request) -> None:
        supplied = request.headers.get("token", "")
        authorization = request.headers.get("authorization", "")
        if authorization.lower().startswith("bearer "):
            supplied = authorization[7:].strip()
        if not hmac.compare_digest(supplied, settings.token):
            raise HTTPException(status_code=401, detail="本地服务器 Token 不正确")

    @app.get("/")
    async def root() -> dict[str, Any]:
        return {
            "name": "梦云点蓝本地服务器",
            "http": settings.public_base_url,
            "websocket": settings.websocket_url,
            "health": "/health",
        }

    @app.get("/health")
    async def health() -> dict[str, Any]:
        return {"ok": True, "time": utc_now(), "status": live.status()}

    @app.get("/api/local/status", dependencies=[Depends(authorized)])
    async def local_status() -> dict[str, Any]:
        return ok(live.status())

    @app.post("/api/Login/in")
    async def login(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        if str(payload.get("account") or "") != settings.account or not hmac.compare_digest(
            str(payload.get("password") or ""), settings.password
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
        return fail("单客户本地版不开放注册，请使用电脑配置中的固定账号")

    @app.get("/api/login/user", dependencies=[Depends(authorized)])
    @app.post("/api/login/user", dependencies=[Depends(authorized)])
    async def get_user() -> dict[str, Any]:
        return ok(user_info(settings))

    @app.post("/api/project/add", dependencies=[Depends(authorized)])
    async def project_add(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        return ok(live.save_project(payload), "创建成功")

    @app.post("/api/project/restart", dependencies=[Depends(authorized)])
    async def project_restart(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        return ok(live.save_project(payload), "重启成功")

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
            return ok(live.create_voice(await request_data(request)), "克隆音色已就绪")
        except (ValueError, OSError) as exc:
            return fail(str(exc))

    @app.post("/api/Business1/delete_data", dependencies=[Depends(authorized)])
    async def voice_delete(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        voice_id = payload.get("id") or payload.get("request_id")
        return ok({"deleted": True}) if live.delete_voice(voice_id) else fail("内置音色不可删除或自定义音色不存在")

    @app.post("/api/Business2/index", dependencies=[Depends(authorized)])
    async def next_script(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        return ok(live.next_main_audio(payload.get("task_id")))

    @app.post("/api/Business3/create_huashu", dependencies=[Depends(authorized)])
    async def create_script(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        try:
            text = await run_in_threadpool(live.generate_script, str(payload.get("text") or ""))
            return ok({"huashu": text, "text": text, "content": text, "dubao_text": text}, "生成成功")
        except (ValueError, OSError) as exc:
            return fail(str(exc))

    @app.post("/api/Business4/index", dependencies=[Depends(authorized)])
    @app.post("/api/Business5/index", dependencies=[Depends(authorized)])
    async def card_key() -> dict[str, Any]:
        return ok({"activated": True}, "单客户本地版无需卡密")

    @app.post("/api/Index/yhmx", dependencies=[Depends(authorized)])
    @app.get("/api/Index/yhmx", dependencies=[Depends(authorized)])
    async def usage_list() -> dict[str, Any]:
        return ok([])

    @app.post("/api/Update/upload", dependencies=[Depends(authorized)])
    async def upload(file: UploadFile = File(...)) -> dict[str, Any]:
        suffix = Path(file.filename or "").suffix.lower()
        allowed = {".mp3", ".wav", ".m4a", ".aac", ".ogg", ".flac", ".opus", ".amr", ".wma", ".png", ".jpg", ".jpeg", ".webp", ".gif"}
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
                        raise HTTPException(status_code=413, detail="上传文件超过 200MB 限制")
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
    async def image_script() -> dict[str, Any]:
        return fail("本地版当前模型按文字配置运行，图生话术请先使用支持图片的模型，或改用 AI 写话术")

    @app.post("/api/sv.liveTask/submitTaskRecord")
    async def submit_comment(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        await run_in_threadpool(live.record_comment, payload)
        return ok({"accepted": True}, "弹幕已接收")

    @app.post("/api/local/client-log")
    async def client_log(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        await run_in_threadpool(live.record_client_log, payload)
        return ok({"accepted": True}, "客户端日志已接收")

    @app.websocket("/ws")
    async def websocket_endpoint(websocket: WebSocket) -> None:
        await websocket.accept()
        client = WSClient(websocket)
        live.register(client)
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
                message_type = str(message.get("type") or "")
                if message_type == "auth.frontend":
                    if not hmac.compare_digest(str(message.get("token") or ""), settings.token):
                        client.put_nowait({"code": 0, "event": "live.error", "data": {"message": "本地 Token 不正确"}})
                        await websocket.close(code=1008, reason="invalid token")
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
                    live.kick_first()
                elif message_type == "pong":
                    continue
                elif message_type == "live.stop":
                    content = message.get("content") or [{}]
                    first = content[0] if isinstance(content, list) and content else {}
                    live.stop(first.get("task_id"))
                    client.put_nowait({"code": 1, "event": "live.stopped", "type": "live.stopped", "content": []})
                elif message_type in EVENT_TYPES:
                    content = message.get("content") or [{}]
                    first = content[0] if isinstance(content, list) and content else {}
                    live.trigger_event(message_type, first)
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
    parser.add_argument("--check", action="store_true", help="只检查配置并打印 APK 连接地址")
    args = parser.parse_args()
    settings = load_settings(args.config)
    overrides = {
        key: value
        for key, value in {
            "host": args.host,
            "port": args.port,
            "public_base_url": args.public_base_url,
        }.items()
        if value is not None
    }
    if overrides:
        settings = replace(settings, **overrides).resolved()
    print("梦云点蓝本地服务器")
    print("APK HTTP:", settings.public_base_url)
    print("APK WebSocket:", settings.websocket_url)
    print("登录账号:", settings.account)
    print("登录密码:", settings.password)
    if args.check:
        return
    app, _ = create_app(settings)
    uvicorn.run(app, host=settings.host, port=settings.port, access_log=False, log_level="info")


if __name__ == "__main__":
    main()
