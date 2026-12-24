"""Text preparation shared by HTTP and WebSocket interactions on Android."""

from __future__ import annotations

import json
import random
import re
import time
import unicodedata
from collections import deque

from live_speech import fallback_reply, reply_prompt, script_parts, spoken_reply


def normalized(value: str) -> str:
    return "".join(unicodedata.normalize("NFKC", value).casefold().split())


def comment_fields(payload):
    name = str(
        payload.get("name") or payload.get("nickname") or payload.get("user") or ""
    ).strip()
    question = str(
        payload.get("wen")
        or payload.get("comment_content")
        or payload.get("text")
        or ""
    ).strip()
    return name[:80], question[:300]


def local_answer(path, question, previous):
    try:
        data = json.loads(path.read_text(encoding="utf-8-sig"))
    except (OSError, ValueError):
        return None
    if not isinstance(data, dict):
        return None
    for key in sorted(data, key=len, reverse=True):
        if not key or key not in question or not isinstance(data[key], list):
            continue
        choices = [
            line.strip().replace("{cur_time}", time.strftime("%H:%M"))
            for line in data[key]
            if isinstance(line, str) and line.strip()
        ]
        if choices:
            return random.choice(
                [line for line in choices if line != previous] or choices
            )
    return None


def answer(question, config, project, recent, previous, qa_path, chat):
    cfg = dict(config)
    for key in ("anchor", "reply_style", "product_notes", "strategy"):
        if project.get(key) not in (None, ""):
            cfg[key] = project[key]
    mode = str(cfg.get("strategy", 0))
    if mode != "2":
        local = local_answer(qa_path, question, previous)
        if local:
            return local
    if mode != "1" and cfg.get("key"):
        for field in ("anchor", "reply_style", "product_notes"):
            cfg[field] = str(cfg.get(field) or "")
        prompt = reply_prompt(question, cfg, recent, previous)
        result = spoken_reply(chat(prompt, cfg, timeout=6))
        if result:
            return result
    return fallback_reply(question, previous)


def script_lines(text):
    text = (
        str(text or "").strip()
        or "欢迎大家来到直播间，今天会为大家详细介绍直播间的商品。"
    )
    lines = []
    for sentence in re.split(r"\n+|(?<=[。！？!?；;])\s*", text):
        for part in script_parts(sentence.strip(" \t,，")):
            if part and (not lines or normalized(part) != normalized(lines[-1])):
                lines.append(part)
    return lines or [text]


def _key(text):
    return re.sub(r"[。,.，！？!?、；;]+", "", normalized(text))


def _facts(text):
    # “这杯” and “这一杯” refer to the same item. Keep explicit quantities.
    value = re.sub(r"([这那])一(?=[杯款件份套个])", r"\1", normalized(text))
    return re.findall(
        r"(?:[0-9]+(?:\.\d+)?|[零一二三四五六七八九十百千万两]+)"
        r"(?:元|块|角|折|%|克|斤|件|份|人|个|天|小时|分钟|月|日|杯|套|毫升|升|公斤|kg|ml)?"
        r"|不|无|没|仅|限|免费|保证|赠|送|包邮|最低|第一|全网|立减|优惠|原价|到手|起售|必须",
        value,
    )


class ScriptCycle:
    """Keep the original sequence and only vary subsequent rounds."""

    def __init__(self, project):
        self.lines = script_lines(project.get("huashu_youhua") or project.get("huashu"))
        self.cursor = 0
        self.recent = deque(maxlen=24)

    def take(self, cfg, chat, rewrite):
        turn, index = divmod(self.cursor, len(self.lines))
        original = self.lines[index]
        if not turn:
            return original
        recent = [_key(line) for line in self.recent]
        if rewrite and cfg.get("key"):
            prompt = (
                "只改写这一句直播口播，口语自然，保留原意、品名、数值、单位、条件和否定词。"
                "不加承诺、折扣、称呼或新信息，不照搬最近的句子。只输出一句中文。\n"
                + json.dumps(
                    {"原句": original, "最近口播": list(self.recent)[-5:]},
                    ensure_ascii=False,
                )
            )
            variant = spoken_reply(chat(prompt, cfg, timeout=5))
            if (
                variant
                and len(variant) <= 32
                and _key(variant) != _key(original)
                and _key(variant) not in recent
                and _facts(variant) == _facts(original)
            ):
                return variant
        # Keep factual wording intact offline. Prefer small edits to repeated lead-ins.
        options = []
        for old, new in (
            ("大家可以", "咱们可以"),
            ("这款", "这一款"),
            ("喜欢的话", "感兴趣的话"),
            ("看一下", "看看"),
            ("给大家", "给各位"),
            ("今天", "今儿"),
            ("朋友们", "各位"),
            ("这边", "这儿"),
            ("我们", "咱们"),
        ):
            if old in original:
                options.append(original.replace(old, new, 1))
        if turn % 2 == 0:
            options.append(original)
        if index == 0 or self.lines[index - 1].endswith(("。", "！", "？", "!", "?")):
            leads = ["咱们再看一下，", "说到这儿，", "再说一句，", "对了，"]
            offset = (index + turn - 1) % len(leads)
            options.extend(
                prefix + original for prefix in leads[offset:] + leads[:offset]
            )
        options.append(original)

        # If all variants have been used, choose the least recently spoken one.
        def last_used(line):
            key = _key(line)
            return len(recent) - 1 - recent[::-1].index(key) if key in recent else -1

        return min(options, key=last_used)

    def commit(self, line):
        self.cursor += 1
        self.recent.append(line)
