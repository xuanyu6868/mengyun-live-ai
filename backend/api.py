"""Application composition and mobile HTTP endpoints."""

from __future__ import annotations

import hmac
import uuid
from pathlib import Path
from typing import Any

from fastapi import (
    Depends,
    FastAPI,
    File,
    HTTPException,
    Request,
    UploadFile,
)
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import FileResponse
from fastapi.staticfiles import StaticFiles
from starlette.concurrency import run_in_threadpool

from model_service import probe_model
from voice_library import AUDIO_SUFFIXES

from .dianlan_speech import (
    spoken_text,
)
from .engine import LocalLiveEngine, utc_now
from .management import register_management
from .phone_services import desktop_library, image_script
from .protocol import fail, ok, request_data
from .realtime import register_socket
from .settings import BASE, Settings
from .workspace import register_workspace

MAX_UPLOAD_BYTES = 32 * 1024 * 1024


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

    register_management(app, settings, live, authorized)
    register_workspace(app, live, authorized)
    register_socket(app, settings, live)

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
                text = spoken_text(project, str(data.get("text") or "")[: 300 if insert else 100])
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
        status = live.status()
        status.pop("last_error_detail", None)
        return {"ok": True, "time": utc_now(), "lan_base": status["lan_base"], "status": status}

    @app.post("/api/local/status", dependencies=[Depends(authorized)])
    @app.get("/api/local/status", dependencies=[Depends(authorized)])
    async def local_status() -> dict[str, Any]:
        with live.lock:
            return ok(
                dict(
                    live.status(),
                    session_id=live.session_id,
                    device=live.ops.device,
                    model_configured=bool(live.bridge.config().get("key")),
                )
            )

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
        return (
            ok({"deleted": True}) if live.delete_project(payload.get("task_id")) else fail("直播任务不存在")
        )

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
            return (
                ok({"deleted": True})
                if live.delete_voice(voice_id)
                else fail("内置或电脑音色不可在手机删除", 422)
            )
        except ValueError as exc:
            return fail(str(exc), 422)

    @app.post("/api/local/library", dependencies=[Depends(authorized)])
    def library():
        try:
            return ok(
                dict(
                    desktop_library(live.qa_path.parent / "copywriting", live.bridge.config()),
                    products=live.ops.products,
                )
            )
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
                v = (
                    voices[0]
                    if service == "edge"
                    else next(
                        (v for v in voices if not v.get("built_in") and v.get("is_default")),
                        next((v for v in voices if not v.get("built_in")), None),
                    )
                )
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
            return ok(
                live.next_main_audio(payload.get("task_id"), session_id, payload.get("reply_only") is True)
            )

    @app.post("/api/Business3/create_huashu", dependencies=[Depends(authorized)])
    async def create_script(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        try:
            text, used_model = await run_in_threadpool(live.generate_script, str(payload.get("text") or ""))
            return ok(
                {"huashu": text, "text": text, "content": text, "dubao_text": text, "used_model": used_model},
                "生成成功" if used_model else "未获得模型回复，已生成本地模板",
            )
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
            result = await run_in_threadpool(
                image_script,
                live.bridge.config(),
                await request_data(request),
                live.upload_dir,
                settings.vision_model,
            )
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
        return ok(
            {"accepted": True, "reply_queued": result == "queued", "reply_status": result}, "弹幕已接收"
        )

    @app.post("/api/local/client-log")
    async def client_log(request: Request) -> dict[str, Any]:
        payload = await request_data(request)
        await run_in_threadpool(live.record_client_log, payload)
        return ok({"accepted": True}, "客户端日志已接收")

    return app, live
