"""Theme all original pages and add the independent live console."""
from __future__ import annotations

import base64
import json
import re
from functools import lru_cache
from pathlib import Path
from zipfile import ZipFile

THEME = Path(__file__).resolve().parents[1] / "theme"
WWW = "assets/apps/__UNI__53D40B4/www/"
MARKER = "/* dianlan-inner-v1 */"
# Use a real root selector even when uni-app keeps a previous page's style loaded.
PAGES = {
    "home": "home-page",
    "login": "login-page",
    "live": "live-page",
    "live-detail": "live-detail-page",
    "profile": "profile-page",
    "voice-clone": "voice-clone",
    "script": "script-page",
    "zhiliu": "zhiliu-page",
    "zhiliu-result": "result-page",
    "coin-log": "coin-log-page",
    "debug-log": "log-page",
    "tutorial": "tutorial-page",
}
CSS_PATHS = {f"{WWW}pages/{key}/{key}.css": key for key in PAGES}
HTML_PATHS = {f"{WWW}static/{key}.html": key for key in ("audio-picker", "float-live")}
ROUTES = WWW + "app-config-service.js"
CONSOLE = "pages/console/console"
CONSOLE_CSS = WWW + CONSOLE + ".css"
TARGETS = CSS_PATHS | HTML_PATHS | {ROUTES: "routes"}


def add_console(raw: bytes) -> bytes:
    source = raw.decode("utf-8")
    pattern = r"const __uniRoutes = (\[.*?\])\.map"
    matches = list(re.finditer(pattern, source))
    if len(matches) != 1:
        raise ValueError("路由配置与原包不符")
    match = matches[0]
    routes = json.loads(match[1])
    if [r["path"] for r in routes].count("pages/home/home") != 1 or any(r["path"] == CONSOLE for r in routes):
        raise ValueError("首页缺失或控制台路由重复")
    routes.append({"path": CONSOLE, "meta": {"navigationBar": {
        "titleText": "直播控制台", "style": "custom", "type": "default"},
        "backgroundColor": "#090e16", "isNVue": False}})
    return (source[:match.start(1)] + json.dumps(routes, ensure_ascii=False, separators=(",", ":"))
            + source[match.end(1):]).encode("utf-8")


def console_css():
    css = (_sheet("studio-v2") + "\n" + _sheet("live-deck")).replace("theme:wave", _image("wave")).replace("theme:orb",_image("orb"))
    return (MARKER + "\n" + css).encode("utf-8")


def _sheet(name: str) -> str:
    return (THEME / (name + ".css")).read_text(encoding="utf-8")


@lru_cache(maxsize=2)
def _image(name: str) -> str:
    # Compiled style sheets may be injected into a WebView without a base URL.
    image = (THEME / (name + ".webp")).read_bytes()
    return "data:image/webp;base64," + base64.b64encode(image).decode("ascii")


def themed_asset(path: str, raw: bytes) -> bytes:
    if path == ROUTES:
        return add_console(raw)
    if path not in TARGETS:
        return raw
    original = raw.decode("utf-8")
    if MARKER in original:
        raise ValueError(f"已包含内页主题，请使用原始安装包：{path}")
    page = TARGETS[path]
    sheets = [MARKER]
    if path in CSS_PATHS:
        root = "." + PAGES[page]
        if root + "[" not in original:
            raise ValueError(f"内页结构不匹配：{path}")
        sheets.append(_sheet("common"))
        if page == "live-detail":
            sheets.append(_sheet("advanced"))
        if page in ("script", "zhiliu", "zhiliu-result"):
            sheets.append(_sheet("writer"))
        if ".float-panel[" in original:
            sheets.append(_sheet("float-live"))
        sheets.append(_sheet(page))
        sheets.append(_sheet("studio-v2"))
    else:
        root = "body"
        if original.count("</head>") != 1:
            raise ValueError(f"独立页面结构不匹配：{path}")
        sheets.append(_sheet(page))
    css = "\n".join(sheets).replace(".dl-root", root)
    for name in ("wave", "orb"):
        placeholder = f"theme:{name}"
        if placeholder in css:
            css = css.replace(placeholder, _image(name))
    if path in CSS_PATHS:
        return raw + b"\n" + css.encode("utf-8")
    return original.replace("</head>", f"<style>\n{css}\n</style>\n</head>").encode("utf-8")


def check_inputs(archive: ZipFile) -> None:
    names = archive.namelist()
    invalid = [p for p in TARGETS if names.count(p) != 1]
    if invalid:
        raise ValueError("内页资源缺失或重复，请检查原包版本：" + ", ".join(invalid))


def verify_theme(original: ZipFile, output: ZipFile) -> None:
    check_inputs(output)
    if output.namelist().count(CONSOLE_CSS) != 1 or output.read(CONSOLE_CSS) != console_css():
        raise ValueError("控制台样式未正确写入")
    for path in TARGETS:
        if output.read(path) != themed_asset(path, original.read(path)):
            raise ValueError(f"未正确应用主题：{path}")
    for path in original.namelist():
        if path.startswith(WWW + "static/home/") or path == WWW + "app.css":
            if original.read(path) != output.read(path):
                raise ValueError(f"首页资源或全局配置发生变化：{path}")


# Only match whole render literals or component-local fragments. The route list is patched separately.
LABELS = {
    ('live-title', '直播间'): '我的直播间',
    ('hero-title', '直播间'): '直播搭建',
    ('room-btn-ghost-text', '开始直播'): '配置开播',
    ('create-btn-text', '创建直播任务'): '新建直播间',
    ('anchor-tip', '复制您的直播位ID以接收弹幕：'): '直播位 ID · 用于接收弹幕',
    ('form-label-text', '主播发音人'): '主播音色',
    ('form-label-text', '回复发言人'): '评论回复音色',
    ('form-label-text', '助播发音人'): '助播音色',
    ('form-label-text', '智能客服商品描述'): '商品资料 · 评论回复参考',
    ('config-header-text', '实时互动配置'): '智能互动',
    ('config-item-text', '基础配置项'): '基础设置',
    ('config-item-text', '高级配置项'): '高级设置',
    ('page-title', 'AI写话术'): 'AI 话术生成',
    ('voice-title', 'AI声音克隆'): '声音克隆',
    ('form-tip', '请输入与上传 mp3 录音内容完全一致的文案，否则克隆效果会受影响'): '录音原文需要与上传的音频逐字一致。',
    ('upload-tip', '上传 mp3 文件'): '上传已获授权的参考录音',
}
COPY = {
    'w.value.name:"请选择发音人"': 'w.value.name:"选择主播音色"',
    '_.value?Rt:"请选择回复发言人"': '_.value?Rt:"选择评论回复音色"',
    'x.value?Rt:"请选择助播发音人"': 'x.value?"不使用":"选择助播音色"',
    'class:"stat-icon"},[e.createVNode(k,{name:"receipt"})': 'class:"stat-icon"},[e.createVNode(k,{name:"clock"})',
    '`已生成完成，可直接复制使用（${i.value} 字）`': 'i.value?`已生成 ${i.value} 字，可直接复制`:"暂无文案，请先生成内容"',
    'r=e.ref("无人直播"),s=e.ref("login")': 'r=e.ref("点蓝 AI"),s=e.ref("login")',
    'placeholder:"名称",maxlength:"50"': 'placeholder:"给这个音色取个名字",maxlength:"50"',
    'placeholder:"给我一篇直播话术或者给我商品信息(商品名、链接价格、核心卖点等)，我会自己总结自己发挥，按照S级主播的方式进行商品讲解呢。\\nps：我还会偶尔说话卡顿一下，或者说错某个字再及时纠正或者说某个词的时候结巴。这样的我是不是更像真人呢。"':
        'placeholder:"粘贴讲解话术，或填写商品名称、价格和卖点。不同段落可换行输入。"',
    'placeholder:"请将产品名、优惠价格活动、卖点、售后、发货等商品相关信息告诉我，我会根据给的内容进行弹幕回复哦。"':
        'placeholder:"填写商品名称、优惠条件、配送和售后规则，供回复评论时参考。"',
}
for (selector, before), after in LABELS.items():
    prefix = 'class:"' + selector + '"},"'
    COPY[prefix + before + '"'] = prefix + after + '"'


def theme_text(script: str) -> str:
    for before, after in COPY.items():
        if script.count(before) != 1:
            raise ValueError(f"页面文案定位失败，请检查原包版本：{before[:38]}")
        script = script.replace(before, after)
    return script
