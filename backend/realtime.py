"""WebSocket authentication, heartbeats and outbound message delivery."""

from __future__ import annotations

import asyncio
import hmac
import json
import time
from typing import Any

from fastapi import (
    WebSocket,
    WebSocketDisconnect,
)

EVENT_TYPES = {"huanying", "guanzhu", "dianzan", "huifu", "baoshi"}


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


def register_socket(app, settings, live):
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
                    client.put_nowait(
                        {"code": 0, "event": "live.error", "data": {"message": "消息不是有效 JSON"}}
                    )
                    continue
                if not isinstance(message, dict):
                    continue
                message_type = str(message.get("type") or "")
                if message_type == "probe":
                    valid = hmac.compare_digest(
                        str(message.get("token") or "").encode(), settings.token.encode()
                    )
                    client.put_nowait({"event": "probe.result", "ok": valid})
                elif message_type == "auth.frontend":
                    if not hmac.compare_digest(
                        str(message.get("token") or "").encode(), settings.token.encode()
                    ):
                        client.put_nowait(
                            {"code": 0, "event": "live.error", "data": {"message": "本地 Token 不正确"}}
                        )
                        await websocket.close(code=1008, reason="invalid token")
                        break
                    initial = not client.authenticated
                    if initial:
                        client.session_id = message.get("session_id")
                    if client.session_id and client.session_id != live.session_id:
                        await websocket.send_json(
                            {
                                "event": "live.stopped",
                                "session_id": client.session_id,
                                "code": 1,
                                "content": [],
                            }
                        )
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
                    result = live.stop_session(
                        first.get("task_id"), client.session_id or first.get("session_id")
                    )
                    if result["code"] != 1:
                        client.put_nowait(
                            {"code": 0, "event": "live.error", "data": {"message": result["msg"]}}
                        )
                    elif not client.session_id:
                        client.put_nowait(
                            {"code": 1, "event": "live.stopped", "type": "live.stopped", "content": []}
                        )
                elif message_type in EVENT_TYPES:
                    content = message.get("content") or [{}]
                    for event in content if isinstance(content, list) else [content]:
                        if live.queue_event(message_type, event) == "full":
                            client.put_nowait(
                                {
                                    "code": 0,
                                    "event": "live.error",
                                    "data": {"message": "评论队列已满，请稍后再试"},
                                }
                            )
        except WebSocketDisconnect:
            pass
        finally:
            live.unregister(client)
            sender.cancel()
            pinger.cancel()
            await asyncio.gather(sender, pinger, return_exceptions=True)
