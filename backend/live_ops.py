"""Small, local, per-room operations. All mutable state is guarded by the engine lock."""

import json
import logging
import re
import time
from collections import Counter, deque
from pathlib import Path

from .dianlan_speech import normalized


def options(data):
    if not isinstance(data, dict):
        raise ValueError("请检查互动设置")
    for key, low, high in (("ttl", 10, 120), ("limit", 1, 12)):
        if key in data and (type(data[key]) is not int or not low <= data[key] <= high):
            raise ValueError("有效期应为 10–120 秒，待播上限应为 1–12 条")
    for key in ("smart", "bridge"):
        if key in data and type(data[key]) is not bool:
            raise ValueError("智能整理和自然过渡只能设为开关")
    return data


def intent(question):
    # Only fold unqualified variants. Different products, dates and quantities stay separate.
    plain = re.sub(r"[?？!！。,.，]", "", normalized(question)).removeprefix("请问")
    for topic, variants in (
        ("价格", ("多少钱", "多少米", "什么价格", "价格多少", "怎么卖")),
        ("下单", ("怎么买", "在哪买", "怎么下单", "哪里买")),
        ("预约", ("怎么预约", "如何预约", "在哪预约")),
    ):
        if plain in variants:
            return 2, topic
    if re.search("价格|多少钱|怎么买|下单|预约|购买|库存|链接|怎么拍|优惠|团购", plain):
        return 2, ""
    return int(bool(re.search("吗|呢|怎么|几|哪|为什么|可以|能否|[?？]", question))), ""


def product(data):
    def field(value, length):
        if not isinstance(value, str) or len(value) > length:
            raise ValueError(f"每项请填写 {length} 字以内的文字")
        return value.strip()

    name = field(data.get("name", ""), 50)
    notes = field(data.get("notes", ""), 2000)
    stages = data.get("stages", [])
    qa = data.get("qa", {})
    if not name or not notes:
        raise ValueError("请填写商品名和已确认的商品资料")
    if not isinstance(stages, list) or len(stages) != 5:
        raise ValueError("请按开场、介绍、价格、答疑、收尾填写话术")
    stages = [field(line, 5000) for line in stages]
    if len("\n".join(filter(None, stages))) > 5000:
        raise ValueError("分段话术合计不能超过 5000 字")
    if not isinstance(qa, dict) or len(qa) > 50:
        raise ValueError("每件商品最多 50 组问答")
    pairs = {field(k, 100): field(v, 300) for k, v in qa.items()}
    if "" in pairs or "" in pairs.values():
        raise ValueError("问题和答案均不能为空")
    return dict(name=name, notes=notes, stages=stages, qa=pairs)


def write_json(path, value):
    tmp = path.with_suffix(".tmp")
    tmp.write_text(json.dumps(value, ensure_ascii=False), encoding="utf-8")
    tmp.replace(path)


def read_json(path):
    if not path.exists():
        return []
    data = json.loads(path.read_text(encoding="utf-8"))
    if not isinstance(data, list):
        raise ValueError(f"请检查 {path.name} 的格式")
    return data


class Operations:
    def __init__(self, root):
        self.catalog = root / "products.json"
        self.archive = root / "sessions.json"
        self.products = read_json(self.catalog)
        self.history = read_json(self.archive)
        self.price_file = root / "prices.json"
        self.prices = (
            json.loads(self.price_file.read_text(encoding="utf-8"))
            if self.price_file.exists()
            else {"model": 0, "voice": 0}
        )
        self.reset()

    def save(self, data):
        item = product(data)
        items = [item] + [x for x in self.products if x["name"] != item["name"]]
        if len(items) > 100:
            raise ValueError("最多可保存 100 件商品")
        write_json(self.catalog, items)
        self.products = items

    def reset(self, room="", device=""):
        self.room = room
        self.device = device
        self.started = time.time()
        self.voice = None
        self.stats = Counter()
        self.memory = {}
        self.topics = deque(maxlen=300)
        self.reports = deque(maxlen=256)

    def summary(self):
        counts = self.stats.copy()
        return dict(
            room=self.room,
            device=self.device,
            start=int(self.started),
            duration=max(0, int(time.time() - self.started)),
            counts=dict(counts),
            top=Counter(self.topics).most_common(5),
            estimate=round(
                (counts["model"] * self.prices["model"] + counts["chars"] * self.prices["voice"] / 1000), 4
            ),
            priced=any(self.prices.values()),
        )

    def finish(self):
        if self.room:
            self.history = [self.summary(), *self.history[:99]]
            try:
                write_json(self.archive, self.history)
            except OSError:
                logging.exception("本场复盘写入失败")


def prune_media(folder: Path, keep):
    for path in folder.iterdir():
        match = re.fullmatch(r"(\d+)-[a-f0-9]{32}(?:-v16|-32k)?\.(mp3|wav|ogg|aac|m4a)", path.name)
        if match and path.name not in keep and int(match[1]) < time.time() - 172800:
            try:
                path.unlink(missing_ok=True)
            except OSError:
                logging.warning("无法清理过期媒体 %s", path.name)


def append_log(path, data):
    if path.exists() and path.stat().st_size >= 5 * 1024 * 1024:
        path.replace(path.with_suffix(".jsonl.1"))
    with path.open("a", encoding="utf-8") as handle:
        handle.write(json.dumps(data, ensure_ascii=False) + "\n")
