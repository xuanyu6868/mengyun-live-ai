#!/usr/bin/env python3
"""Smoke-test the real Uvicorn WebSocket endpoint without starting TTS."""

import asyncio
import json
import sys

import websockets


async def main():
    url = sys.argv[1] if len(sys.argv) > 1 else "ws://127.0.0.1:8766/ws"
    token = sys.argv[2] if len(sys.argv) > 2 else "mengyun-dianlan-local-token"
    async with websockets.connect(url, open_timeout=5, close_timeout=5) as websocket:
        connected = json.loads(await asyncio.wait_for(websocket.recv(), timeout=5))
        assert connected["event"] == "live.connected", connected
        await websocket.send(json.dumps({"type": "auth.frontend", "token": token, "content": []}))
        authenticated = json.loads(await asyncio.wait_for(websocket.recv(), timeout=5))
        assert authenticated["event"] == "live.authenticated", authenticated
        await websocket.send(json.dumps({"type": "live.stop", "user_id": 1, "content": [{}]}))
        stopped = json.loads(await asyncio.wait_for(websocket.recv(), timeout=5))
        assert stopped["event"] == "live.stopped", stopped
        print("real_websocket=OK")
        print("connected=", connected)
        print("authenticated=", authenticated)
        print("stopped=", stopped)


if __name__ == "__main__":
    asyncio.run(main())
