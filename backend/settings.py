"""Local server configuration, addresses and defaults."""

from __future__ import annotations

import json
import os
import re
import secrets
import socket
from dataclasses import dataclass, field, replace
from pathlib import Path
from typing import Any
from urllib.parse import urlsplit

BASE = Path(__file__).resolve().parents[1]
DEFAULT_CONFIG_PATH = BASE / "dianlan_config.json"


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
    for key, env_name in env_map.items():
        if os.environ.get(env_name):
            known[key] = os.environ[env_name]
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
