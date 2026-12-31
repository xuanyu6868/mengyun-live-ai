"""HTTP response envelopes and legacy APK input formats."""

from __future__ import annotations

import json
from typing import Any
from urllib.parse import parse_qs

from fastapi import (
    HTTPException,
    Request,
)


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
