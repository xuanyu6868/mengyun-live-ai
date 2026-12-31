"""One active live session. Owns worker lifetimes, queues and media delivery."""

from __future__ import annotations

import json
import random
import re
import shutil
import threading
import time
import uuid
from collections import deque
from datetime import datetime, timezone
from pathlib import Path
from typing import Any
from urllib.parse import quote

from model_service import ai_chat
from voice_library import set_default_changes

from . import live_ops
from .collector import Collector
from .dianlan_speech import (
    ScriptCycle,
    answer,
    cohost_line,
    comment_fields,
    ignored_viewer,
    normalized,
    script_lines,
    spoken_text,
)
from .phone_services import VoiceServices, rate
from .protocol import fail, ok
from .realtime import EVENT_TYPES, WSClient
from .settings import BASE, Settings, lan_ip

REPLY_LIMIT = 12
DUPLICATE_SECONDS = 15
REPLY_HEAD_START = 2.5


def utc_now() -> str:
    return datetime.now(timezone.utc).isoformat()


class LocalServices:
    """Keep browser and phone audio in one media store."""

    def __init__(self, media_dir=None):
        self.media_dir = media_dir

    def update_config(self, changes):
        from preferences import config_path, update_settings

        return update_settings(config_path(), self.config(), changes)[0]

    def config(self) -> dict[str, Any]:
        from audio_service import default_config
        from preferences import config_path, read_settings

        stored: dict[str, Any] = {}
        try:
            stored = read_settings(config_path())
        except (OSError, ValueError):
            pass
        return {**default_config(), **stored}

    def set_default(self, voice):
        self.update_config(set_default_changes(self.config(), voice))

    def synthesize(self, text: str, config: dict[str, Any]) -> Path:
        from audio_service import synthesize

        return synthesize(text, config, self.media_dir) if self.media_dir else synthesize(text, config)


class LocalLiveEngine(VoiceServices):
    def __init__(self, settings: Settings, bridge: Any | None = None, data_dir: Path | None = None):
        self.settings = settings
        self.data_dir = data_dir or BASE / "dianlan_data"
        self.media_dir = self.data_dir / "media"
        self.bridge = bridge or LocalServices(self.media_dir)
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
        self.projects: dict[str, dict[str, Any]] = {}
        self.desktop_previews = {}
        self.custom_voices: dict[str, dict[str, Any]] = {}
        self.browser_task: str | None = None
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
        self.last_error_detail = ""
        self.clients: set[WSClient] = set()
        self.activity = deque(maxlen=40)
        self.serial = 0
        self.collector = Collector()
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

    def saved_projects(self):
        # Browser sessions use the script or product library directly. Keep only
        # phone presets on disk, even if a voice is saved during playback.
        return {k: v for k, v in self.projects.items() if k != self.browser_task}

    def _save_state(self) -> None:
        raw = json.dumps(
            {
                "projects": self.saved_projects(),
                "voices": self.custom_voices,
                "next_voice_id": self.next_voice_id,
            },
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
            ephemeral = payload.get("browser_player") is True
            if supplied and (ephemeral or str(supplied) == self.browser_task):
                raise ValueError("浏览器播音请创建新场次")
            if ephemeral:
                supplied = f"browser-{uuid.uuid4().hex}"
            task_id = str(supplied or (max([int(k) for k in self.projects if k.isdigit()] or [1000]) + 1))
            project = dict(self.projects.get(task_id, {}))
            project.update({key: value for key, value in payload.items() if value is not None})
            # A room can be restarted many times. Never persist the playback session.
            project.pop("session_id", None)
            live_ops.options(project.get("live_options", {}))
            if "product" in payload:
                project["product"] = live_ops.product(payload["product"]) if payload["product"] else {}
            if (
                project.get("product")
                and project["product"]["notes"] != str(project.get("zhulitext", "")).strip()
            ):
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
            if ephemeral:
                self._activate_locked(task_id)
                self.browser_task = task_id
                return dict(project, session_id=self.session_id)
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
                client.put_threadsafe(
                    {
                        "code": 1,
                        "event": "live.stopped",
                        "type": "live.stopped",
                        "session_id": client.session_id,
                        "content": [],
                    }
                )
        self.collector.stop()
        self.ops.finish()
        if self.browser_task is not None:
            self.projects.pop(self.browser_task, None)
            self.browser_task = None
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
        self.changed.notify_all()
        self.main_queue.clear()
        self.main_synth_job = None
        self.main_job_first = False
        self.first_pushed = False
        self.deferred_first = False
        self.last_error = ""
        self.last_error_detail = ""
        self.last_event_at.clear()
        self.activity.clear()

    def get_project(self, task_id: Any) -> dict[str, Any] | None:
        with self.lock:
            project = self.projects.get(str(task_id or ""))
            return dict(project) if project else None

    def list_projects(self) -> list[dict[str, Any]]:
        with self.lock:
            return [
                dict(item)
                for item in sorted(self.saved_projects().values(), key=lambda p: str(p.get("task_id")))
            ]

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

    @property
    def duplicates(self):
        return self.ops.stats["merged"]

    @property
    def rejected_full(self):
        return self.ops.stats["full"]

    def status(self, *, compact=False) -> dict[str, Any]:
        with self.lock:
            self._expire()
            status = {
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
                "projects": len(self.projects),
                "websocket_clients": len(self.clients),
            }
            if not compact:
                status.update(
                    last_error_detail=self.last_error_detail,
                    voices=len(self.list_voices()),
                    public_base_url=self.settings.public_base_url,
                    lan_base=self.lan_base_url(),
                )
            return status

    def report(self, kind, text, name=""):
        """Only called under the session lock. No file paths or tokens reach the dashboard."""
        self.serial += 1
        self.activity.append(
            dict(id=self.serial, kind=kind, text=text[:300], name=name[:80], at=int(time.time()))
        )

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
            source.suffix.lower()
            if source.suffix.lower() in (".mp3", ".wav", ".m4a", ".aac", ".ogg")
            else ".mp3"
        )
        target = self.media_dir / f"{int(time.time())}-{uuid.uuid4().hex}{suffix}"
        if source.parent == self.media_dir:
            target = source
        else:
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
        data = {
            key: value for key, value in item.items() if key not in ("local_path", "cohost_path", "_deadline")
        }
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
                    candidate = cycle.take(
                        dict(cfg, instructions=project.get("wenanbuchong", "")),
                        self._chat(generation),
                        rewrite,
                        original_only=mode == "原文",
                    )
                    piece = spoken_text(project, candidate)
                    cycle.commit(candidate)
                    if not piece:
                        continue
                    if pieces and not pieces[-1].endswith(
                        ("。", "！", "？", "；", "!", "?", "，", ",", "、", "：", ":")
                    ):
                        pieces[-1] += "，"
                    pieces.append(piece)
                    total_chars += len(piece)
                    # Keep main TTS passes moderate so reply synthesis never waits too long on SOVITS_LOCK.
                    if total_chars >= 70:
                        break
                text = "".join(pieces)
            else:
                for _ in cycle.lines:
                    candidate = cycle.take(
                        dict(cfg, instructions=project.get("wenanbuchong", "")),
                        self._chat(generation),
                        rewrite,
                        original_only=mode == "原文",
                    )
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
                self.report("main", text)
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
                    _lf.write(
                        f"[{time.strftime('%Y-%m-%d %H:%M:%S')}] TTS/job error (detail: {detail})\n"
                        + traceback.format_exc()
                        + "\n"
                    )
            except OSError:
                pass
            with self.lock:
                if generation == self.generation:
                    self.last_error_detail = detail
                    self.ops.stats["synthesis_failed"] += 1
                    self.last_error = (
                        str(exc)[:200]
                        if isinstance(exc, ValueError)
                        else "语音合成失败，请检查电脑端语音服务"
                    )
                    self.broadcast(
                        {
                            "type": "huashu_youhua_result",
                            "event": "huashu_youhua_result",
                            "code": 0,
                            "content": [{"status": 3, "fail_txt": self.last_error}],
                        }
                    )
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
                [
                    get_ffmpeg_exe(),
                    "-y",
                    "-v",
                    "error",
                    "-nostdin",
                    "-i",
                    str(src),
                    "-ac",
                    "1",
                    "-ar",
                    "22050",
                    "-b:a",
                    bitrate,
                    "-codec:a",
                    "libmp3lame",
                    str(out),
                ],
                check=True,
                capture_output=True,
                timeout=30,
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
        return answer(
            question,
            self.bridge.config(),
            project,
            spoken,
            previous,
            self.qa_path,
            self._chat(project.get("_generation", self.generation)),
            nickname=nickname,
        )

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
                    return "duplicate"
                if len(pending) + len(self.ready_replies) + int(self.inflight_reply is not None) >= opts.get(
                    "limit", REPLY_LIMIT
                ):
                    self.ops.stats["full"] += 1
                    return "full"
                self.recent_questions[key] = None
                self.ops.stats["queued"] += 1
                self.report("comment", question, name)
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
                payload = dict(
                    name=name or "朋友",
                    wen=question,
                    prior=prev,
                    priority=priority,
                    _deadline=now + opts.get("ttl", 90),
                )
            else:
                if ignored_viewer(self.projects[task_id], payload.get("name")):
                    return "ignored"
                if (
                    not project.get("interaction_settings") and now - self.last_event_at.get(kind, -1e9) < 2.0
                ) or len(pending) >= 8:
                    return "limited"
                self.last_event_at[kind] = now
            index = (
                next(
                    (i for i, entry in enumerate(pending) if priority > entry[1].get("priority", 0)),
                    len(pending),
                )
                if priority
                else len(pending)
            )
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
                transition = (
                    lane == "reply"
                    and spoken
                    and not pending
                    and project.get("live_options", {}).get("bridge")
                    and self.ops.stats["ready"] % 3 == 0
                )
            try:
                reply = (
                    self.answer_question(payload["wen"], project, spoken, previous, payload.get("name", ""))
                    if lane == "reply"
                    else ""
                )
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
                        self.report("reply", text, payload.get("name", ""))
                        if not self.clients:
                            self.ready_replies.append(item)
                            continue
                    if lane != "reply":
                        self.ops.stats["chars"] += len(text)
                    if lane == "other" and not self.clients and project.get("browser_player"):
                        item["kind"] = kind
                        if len(self.main_queue) < 4:
                            self.main_queue.appendleft(item)
                    else:
                        self._send_event(kind, item)
            except Exception as exc:
                with self.lock:
                    if generation != self.generation:
                        return
                    if lane == "reply":
                        self.inflight_reply = None
                        self.recent_questions.pop(key, None)
                    self.ops.stats["synthesis_failed"] += 1
                    self.last_error = (
                        str(exc)[:200] if isinstance(exc, ValueError) else f"{kind} 合成失败，请检查语音服务"
                    )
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
