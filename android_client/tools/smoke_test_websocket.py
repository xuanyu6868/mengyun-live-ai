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
        await websocket.send(json.dumps({"type": "probe", "token": token}))
        result = json.loads(await asyncio.wait_for(websocket.recv(), timeout=5))
        assert result.get("event") == "probe.result" and result.get("ok") is True, result
        print("real_websocket=OK")


if __name__ == "__main__":
    asyncio.run(main())
