"""Model requests use the same wire format for generation and connection checks."""

import json
import ssl
import time
import urllib.error
import urllib.parse
import urllib.request
from http.client import HTTPException


def validate_model(cfg):
    if not cfg["key"]:
        return "请先填写 API Key。"
    if not cfg["model"]:
        return "请填写模型名称。"
    try:
        url = urllib.parse.urlsplit(cfg["api"])
        if (
            url.scheme not in ("http", "https")
            or not url.hostname
            or url.username is not None
            or url.query
            or url.fragment
            or url.port == 0
            or any(c.isspace() for c in cfg["api"])
        ):
            raise ValueError
    except ValueError:
        return "请填写完整的 API 地址，例如 https://api.deepseek.com/v1。"
    if not cfg["key"].isascii() or not cfg["key"].isprintable():
        return "请检查 API Key 是否包含无效字符。"
    return ""


def model_request(prompt, cfg, timeout=None):
    responses = cfg.get("wire") == "responses"
    suffix = "/responses" if responses else "/chat/completions"
    base = cfg["api"].rstrip("/")
    endpoint = base if base.endswith(suffix) else base + suffix
    payload = {"model": cfg["model"]}
    if responses:
        payload["input"] = prompt
    else:
        payload.update(messages=[{"role": "user", "content": prompt}], temperature=0.7)
    req = urllib.request.Request(
        endpoint,
        data=json.dumps(payload).encode(),
        headers={"Content-Type": "application/json"},
    )
    req.add_unredirected_header("Authorization", "Bearer " + cfg["key"])
    with urllib.request.urlopen(
        req, timeout=timeout or (60 if responses else 30)
    ) as response:
        data = json.load(response)
    if data.get("error"):
        raise ValueError("API error")
    if responses:
        answer = "".join(
            c["text"]
            for item in data["output"]
            for c in item.get("content", [])
            if c.get("type") == "output_text"
        )
    else:
        answer = data["choices"][0]["message"]["content"]
    if not isinstance(answer, str) or not answer.strip():
        raise ValueError("Empty output")
    return answer.strip()


def ai_chat(prompt, cfg, timeout=None):
    if not cfg.get("key"):
        return None
    try:
        return model_request(prompt, cfg, timeout=timeout)
    except (
        OSError,
        ValueError,
        TypeError,
        KeyError,
        IndexError,
        AttributeError,
        HTTPException,
    ):
        return None


def probe_model(cfg):
    """Return a success flag and a message safe to display. Never echo the response."""
    issue = validate_model(cfg)
    if issue:
        return False, issue
    start = time.monotonic()
    try:
        model_request("仅回复 OK", cfg, timeout=15)
    except urllib.error.HTTPError as exc:
        reason = {
            400: "请检查接口协议和模型名称",
            401: "请检查 API Key 是否有效",
            402: "请检查账户余额",
            403: "请检查密钥和模型访问权限",
            404: "请检查 API 地址和模型名称",
            422: "请检查接口协议和模型参数",
            429: "请求过多或额度不足，请稍后重试",
        }.get(
            exc.code,
            "模型服务异常，请稍后重试" if exc.code >= 500 else "请检查接口设置",
        )
        exc.close()
        return False, f"连接失败（HTTP {exc.code}） · {reason}。"
    except (OSError, HTTPException) as exc:
        cause = getattr(exc, "reason", exc)
        if isinstance(cause, TimeoutError):
            return False, "连接超时，请检查网络或稍后重试。"
        if isinstance(cause, ssl.SSLError):
            return False, "安全连接失败，请检查服务证书和 API 地址。"
        return False, "无法连接，请检查网络、代理和 API 地址。"
    except (ValueError, TypeError, KeyError, IndexError, AttributeError):
        return False, "未收到有效的模型回复，请检查接口协议和模型名称。"
    return True, f"连接成功 · 模型已回复，耗时 {time.monotonic() - start:.2f} 秒"
