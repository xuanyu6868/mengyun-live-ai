"""Authenticated browser editing of the local script, Q&A and model libraries."""

import json
import re
from urllib.parse import urlsplit

from fastapi import APIRouter, Depends, HTTPException, Request
from starlette.concurrency import run_in_threadpool

from live_speech import STYLES
from model_service import probe_model, validate_model
from preferences import write_atomic

from .protocol import fail, ok, request_data

FIELDS = (
    "api",
    "model",
    "wire",
    "anchor",
    "reply_style",
    "product_notes",
    "strategy",
    "speed",
    "pitch",
    "interval",
    "inflection",
    "sovits_url",
)
LOCAL = {"127.0.0.1", "::1", "localhost"}


def local_request(request):
    return request.client and request.client.host in LOCAL and request.url.hostname in LOCAL


def visible_config(cfg):
    return {**{k: cfg.get(k) for k in FIELDS}, "has_key": bool(cfg.get("key"))}


def validate_config(data, current):
    changes = {k: data[k] for k in FIELDS if k in data}
    if not all(
        isinstance(changes.get(k, ""), str)
        for k in FIELDS
        if k not in ("pitch", "interval", "strategy", "inflection")
    ):
        raise ValueError("请检查设置格式")
    if data.get("clear_key") is True:
        changes["key"] = ""
    elif data.get("key"):
        changes["key"] = str(data["key"]).strip()
    if (
        changes.get("api", current.get("api")) != current.get("api")
        and current.get("key")
        and "key" not in changes
    ):
        raise ValueError("更换接口地址时，请重新输入密钥或勾选清除密钥")
    cfg = {**current, **changes}
    if cfg.get("wire") not in ("chat", "responses"):
        raise ValueError("接口协议无效")
    error = validate_model({**cfg, "key": cfg.get("key") or "not-configured"})
    if error:
        raise ValueError(error)
    url = urlsplit(cfg.get("sovits_url") or "")
    if (
        url.scheme not in ("http", "https")
        or not url.hostname
        or url.username
        or url.query
        or url.fragment
        or url.port == 0
    ):
        raise ValueError("请检查语音服务地址")
    if (
        cfg.get("reply_style", "自然聊天") not in STYLES
        or cfg.get("strategy", 0) not in (0, 1, 2)
        or not isinstance(cfg.get("inflection", True), bool)
        or len(cfg.get("anchor", "")) > 40
        or len(cfg.get("product_notes", "")) > 2000
    ):
        raise ValueError("请检查主播和回复设置")
    rate = cfg.get("speed", "+0%")
    if (
        not re.fullmatch(r"[+-]\d{1,3}%", rate)
        or not -50 <= int(rate[:-1]) <= 100
        or not -40 <= int(cfg.get("pitch", 0)) <= 40
        or not 0 <= float(cfg.get("interval", 1)) <= 30
    ):
        raise ValueError("请检查语速、音高和间隔")
    return changes


def script_path(folder, name):
    if (
        not isinstance(name, str)
        or not 1 <= len(name) <= 90
        or re.search(r'[\\/:*?"<>|\x00-\x1f]', name)
        or name.strip(" .") != name
    ):
        raise ValueError("请输入有效的话术名称")
    if re.fullmatch(r"(CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])", name.split(".")[0], re.I):
        raise ValueError("请换一个话术名称")
    path = folder / (name + ".txt")
    if folder.is_symlink() or path.is_symlink():
        raise ValueError("不支持链接文件")
    return path


def load_qa(path):
    if not path.exists():
        return {}
    if path.is_symlink():
        raise ValueError("问答库不能为链接")
    data = json.loads(path.read_text(encoding="utf-8-sig"))
    if not isinstance(data, dict) or not all(
        isinstance(a, list) and all(isinstance(v, str) for v in a) for a in data.values()
    ):
        raise ValueError("问答库格式错误，请检查原文件")
    return data


def register_workspace(app, live, authorized):
    router = APIRouter(prefix="/api/console", dependencies=[Depends(authorized)])

    @router.get("/settings")
    def settings(request: Request):
        if not local_request(request):
            return ok({"local": False})
        return ok(dict(visible_config(live.bridge.config()), local=True))

    @router.post("/settings")
    async def save_settings(request: Request):
        if not local_request(request):
            raise HTTPException(403, "请在服务器电脑打开本机控制台")
        data = await request_data(request)
        try:
            cfg = live.bridge.config()
            changes = validate_config(data, cfg)
            if data.get("test"):
                passed, message = await run_in_threadpool(probe_model, {**cfg, **changes})
                return ok(message) if passed else fail(message, 422)
            # Revalidate under the same lock as other settings writers.
            with live.lock:
                changes = validate_config(data, live.bridge.config())
                return ok(visible_config(live.bridge.update_config(changes)))
        except (ValueError, TypeError, OverflowError) as exc:
            return fail(str(exc) if isinstance(exc, ValueError) else "请检查配置", 422)
        except OSError:
            return fail("配置未保存，请检查设置文件及权限", 500)

    @router.post("/script")
    async def script(request: Request):
        data = await request_data(request)
        try:
            path = script_path(live.qa_path.parent / "copywriting", data.get("name"))
            with live.lock:
                if data.get("action") == "read":
                    return ok(path.read_text(encoding="utf-8-sig"))
                if (path.read_text(encoding="utf-8-sig") if path.exists() else None) != data.get("previous"):
                    return fail("同名话术已存在或已更新，请重新加载或另存", 409)
                if data.get("action") == "delete":
                    path.unlink()
                else:
                    text = data.get("text")
                    if not isinstance(text, str) or not text.strip() or len(text) > 50000:
                        return fail("请填写 1 至 50000 字的话术", 422)
                    write_atomic(path, text.encode())
                return ok(True)
        except (ValueError, OSError):
            return fail("请检查话术名称、编码及文件权限", 422)

    @router.get("/qa")
    def questions():
        try:
            return ok(load_qa(live.qa_path))
        except (OSError, ValueError):
            return fail("问答库读取失败，已保留原文件", 422)

    @router.post("/qa")
    async def update_qa(request: Request):
        data = await request_data(request)
        key = data.get("question")
        if not isinstance(key, str) or not key.strip() or len(key) > 200:
            return fail("请输入 1 至 200 字的问题", 422)
        try:
            with live.lock:
                items = load_qa(live.qa_path)
                if items.get(key) != data.get("previous"):
                    return fail("问题已存在或内容已改变，请刷新后再试", 409)
                if data.get("action") == "delete":
                    items.pop(key, None)
                else:
                    lines = data.get("answers")
                    if (
                        not isinstance(lines, list)
                        or not 1 <= len(lines) <= 50
                        or not all(isinstance(a, str) and a.strip() and len(a) <= 500 for a in lines)
                    ):
                        return fail("请填写 1 至 50 条回答，每条不超过 500 字", 422)
                    items[key] = lines
                write_atomic(live.qa_path, json.dumps(items, ensure_ascii=False, indent=2).encode())
                return ok(items)
        except (OSError, ValueError):
            return fail("问答库写入失败，已保留原文件", 422)

    @router.post("/collector")
    async def capture(request: Request):
        if not local_request(request):
            raise HTTPException(403, "请使用本机控制台")
        data = await request_data(request)
        with live.lock:
            if (
                not live.session_id
                or data.get("session_id") != live.session_id
                or not live.session_project().get("browser_player")
            ):
                return fail("仅在本机播音场次内可用", 409)
            if not data.get("start"):
                live.collector.stop()
                return ok("已停止采集")
            try:
                live.collector.start(data.get("room"), live)
                return ok("正在启动采集")
            except ValueError as exc:
                return fail(str(exc), 422)

    app.include_router(router)
