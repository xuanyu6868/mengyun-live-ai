"""梦云 AI 直播工作台。运行 python mengyun_rebuild.py --selftest 可进行离线界面检查。"""

import asyncio
import json
import os
import queue
import random
import re
import socket
import subprocess
import sys
import threading
import time
import urllib.parse
import urllib.request
from collections import deque
from dataclasses import dataclass
from pathlib import Path

from PySide6.QtCore import QObject, Qt, QTimer, QUrl, Signal
from PySide6.QtGui import QKeySequence, QShortcut
from PySide6.QtMultimedia import QAudioOutput, QMediaDevices, QMediaPlayer
from PySide6.QtWidgets import (
    QApplication,
    QDialog,
    QFileDialog,
    QLineEdit,
    QMainWindow,
    QMessageBox,
)

from live_speech import (
    fallback_reply,
    prosody,
    reply_prompt,
    script_parts,
    spoken_reply,
)
from model_service import ai_chat, probe_model, validate_model
from preferences import config_path, read_settings, restore_settings, update_settings
from studio import EVENTS, VOICE_LABELS, Studio, combo, confirm_row, settings_dialog
from studio_widgets import BLUE, button, field, form, icon, note, put, row, theme
from voice_library import PREVIEW, desktop_refs, phone_refs, validate_audio

BASE = Path(__file__).parent
DATA = BASE / "data"
OUT_AUDIO = BASE / "out" / "audio_cache"
OUT_AUDIO.mkdir(parents=True, exist_ok=True)
CONFIG_PATH = config_path()
QA_JSON = DATA / "问答库.json"
DANMU_PORT = 8765

VOICES = [
    "zh-CN-XiaoxiaoNeural",
    "zh-CN-XiaoyiNeural",
    "zh-CN-XiaoxuanNeural",
    "zh-CN-YunxiNeural",
]
# ---------------- 工具函数 ----------------


def default_config():
    return {
        "api": "https://api.deepseek.com/v1",
        "key": "",
        "wire": "chat",
        "model": "deepseek-chat",
        "voice": 0,
        "speed": "+0%",
        "proxy": "",
        "sovits_url": "http://127.0.0.1:9880",
        "sovits_ref": r"D:\meng-yun-ai\voice_ref\参考音频.wav",
        "sovits_prompt": "您好我是这段录音的朗读者今天的天气不错光线柔和很适合安安静静的读几段文字",
    }


def detect_proxy():
    """先读系统代理, 再探测常见代理端口(ClashVerge 7897 / Clash 7890 / v2ray 10809)"""
    try:
        import winreg

        key = winreg.OpenKey(
            winreg.HKEY_CURRENT_USER,
            r"Software\Microsoft\Windows\CurrentVersion\Internet Settings",
        )
        if winreg.QueryValueEx(key, "ProxyEnable")[0]:
            server = winreg.QueryValueEx(key, "ProxyServer")[0]
            if server.startswith(("http=", "socks=")):
                server = server.split(";")[0].split("=", 1)[-1]
            if server:
                return "http://" + server
    except (ImportError, OSError):
        return detect_local_proxy()
    return detect_local_proxy()


def detect_local_proxy():
    for port in (7897, 7890, 10809):
        try:
            with socket.create_connection(("127.0.0.1", port), timeout=0.4):
                return f"http://127.0.0.1:{port}"
        except OSError:
            continue
    return ""


def tts_save(text, voice_idx, cfg, path):
    """edge-tts 合成(独立线程里跑)"""
    import edge_tts

    voice = VOICES[voice_idx % len(VOICES)]
    rate, pitch = prosody(text, cfg)
    kw = {"rate": f"{rate:+d}%", "pitch": f"{pitch:+d}Hz"}
    if cfg.get("proxy"):
        kw["proxy"] = cfg["proxy"]
    tts = edge_tts.Communicate(text, voice, **kw)
    asyncio.run(asyncio.wait_for(tts.save(str(path)), timeout=45))


SOVITS_LOCK = threading.Lock()


def sovits_save(text, cfg, path):
    """调用本地 GPT-SoVITS 服务, 用克隆音色合成"""
    params = {
        "text": text,
        "text_lang": "zh",
        "ref_audio_path": cfg["sovits_ref"],
        "prompt_text": cfg["sovits_prompt"],
        "prompt_lang": "zh",
        "media_type": "wav",
        "speed_factor": max(0.5, min(2.0, 1 + prosody(text, cfg)[0] / 100)),
        "top_k": 30,
        "top_p": 0.92,
        "temperature": 1.1,
        "text_split_method": "cut3",
    }
    url = cfg["sovits_url"] + "/tts?" + urllib.parse.urlencode(params)
    req = urllib.request.Request(url)
    if token := os.environ.get("SOVITS_API_KEY", "").strip():
        req.add_unredirected_header("Authorization", f"Bearer {token}")
    with urllib.request.urlopen(req, timeout=60) as r:
        data = r.read()
    if not data.startswith(b"RIFF"):
        raise RuntimeError("克隆合成失败: " + data[:200].decode("utf-8", "ignore"))
    Path(path).write_bytes(data)


class Jobs(QObject):
    """Return background results to the Qt GUI thread."""

    done = Signal(object, object, object)

    def __init__(self, parent):
        super().__init__(parent)
        self.done.connect(self.finish, Qt.QueuedConnection)

    def run(self, job, callback):
        def work():
            try:
                result, error = job(), None
            except Exception as exc:  # noqa: BLE001 - propagate worker failures to Qt
                result, error = None, exc
            try:
                self.done.emit(callback, result, error)
            except RuntimeError:
                pass  # application closed

        threading.Thread(target=work, daemon=True).start()

    def finish(self, callback, result, error):
        callback(result, error)


@dataclass
class Clip:
    text: str
    path: Path
    kind: str
    more: bool = False


class MainWindow(QMainWindow):
    def __init__(self):
        super().__init__()
        stored, notice = restore_settings(CONFIG_PATH, BASE / "修复版配置.json")
        self.cfg = {**default_config(), **stored}
        self.config_unreadable = bool(not stored and notice)
        if "proxy" not in stored:
            self.cfg["proxy"] = detect_proxy()
        self.setWindowTitle("梦云 AI · 直播工作台")
        self.setWindowIcon(icon("wave", BLUE, 32))
        self.setMinimumSize(900, 600)
        screen = self.screen().availableGeometry()
        self.resize(min(1240, screen.width() - 24), min(820, screen.height() - 54))
        self.jobs = Jobs(self)
        self.ui = u = Studio(self.cfg)
        self.setCentralWidget(u)
        self.running = self.paused = False
        self.hs_queue = []
        self.msg_queue = []
        self.play_queue = []
        self.parts = deque()
        self.spoken = ""
        self.last_more = False
        self.previous_reply = ""
        self.reply_busy = False
        self.reply_started = 0
        self.reply_id = 0
        self.job_id = 0
        self.continuing = False
        self.last_event = {}
        self.preview_id = 0
        self.busy = False
        self.busy_since = 0
        self.started = None
        self.elapsed = 0
        self.next_play = self.next_job = 0
        self.last_script = None
        self.current_q = None
        self.current_a = -1
        self.qa_data = self.qa_load()
        self.player = QMediaPlayer(self)
        self.output = QAudioOutput(self)
        self.player.setAudioOutput(self.output)
        self.devices = QMediaDevices(self)
        self.populate_devices()
        self.devices.audioOutputsChanged.connect(self.populate_devices)
        u.output_device.currentIndexChanged.connect(self.apply_output)
        u.volume.valueChanged.connect(self.apply_output)
        u.reset_voice.clicked.connect(self.reset_voice)
        self.player.playbackStateChanged.connect(self.play_state)
        self.player.errorOccurred.connect(self.audio_error)

        for action in [u.settings, u.model_link, u.ai_config]:
            action.clicked.connect(self.model_dialog)
        self.anchor_path = BASE / "db" / "anchor_name.txt"
        if "anchor" not in self.cfg and self.anchor_path.exists():
            self.cfg["anchor"] = self.anchor_path.read_text(encoding="utf-8")
        u.anchor.setText(self.cfg.get("anchor", ""))
        u.save_anchor.clicked.connect(self.save_anchor)
        self.update_model()

        u.search.textChanged.connect(self.filter_files)
        u.reload.clicked.connect(self.reload_files)
        u.new_script.clicked.connect(lambda: self.draft())
        u.files.currentRowChanged.connect(self.open_script)
        u.script.textChanged.connect(self.script_changed)
        u.clear_script.clicked.connect(u.script.clear)
        u.split.clicked.connect(self.split_script)
        u.append.clicked.connect(
            lambda: u.script.appendPlainText(
                "喜欢这款的朋友可以点开商品链接，选好规格再下单。"
            )
        )
        u.rewrite.clicked.connect(self.rewrite)
        u.save_script.clicked.connect(self.save_script)
        QShortcut(
            QKeySequence("Ctrl+S"),
            u.script.parentWidget(),
            context=Qt.WidgetWithChildrenShortcut,
            activated=self.save_script,
        )
        u.create.clicked.connect(self.generate)
        u.ask.clicked.connect(self.revise)
        u.prompt.returnPressed.connect(self.revise)
        u.use.clicked.connect(self.use_result)
        u.copy.clicked.connect(self.copy_result)
        self.preview_reply = ""
        u.chat_clear.clicked.connect(self.clear_chat)
        u.send.clicked.connect(self.chat)
        u.query.returnPressed.connect(self.chat)

        u.voices.idToggled.connect(self.voice_changed)
        for i, b in enumerate(u.tests):
            b.clicked.connect(lambda _, idx=i: self.voice_test(idx))
        u.voices.button(
            self.cfg.get("voice", 0) if self.cfg.get("voice", 0) in range(5) else 0
        ).setChecked(True)
        u.preview.clicked.connect(lambda: self.voice_test(self.voice_idx()))
        u.clone_config.clicked.connect(self.clone_dialog)
        u.save_voice.clicked.connect(self.save_voice)
        u.voice_link.clicked.connect(lambda: u.go(3))

        u.simulate.clicked.connect(self.start_danmu)
        QShortcut(QKeySequence("Ctrl+D"), self, activated=self.start_danmu)
        u.save_rules.clicked.connect(self.save_rules)
        u.dm_start.clicked.connect(self.dm_start_manual)
        u.dm_stop.clicked.connect(lambda: self.dm_stop_collector(manual=True))
        u.submit.clicked.connect(self.simulate)
        u.strategy.currentIndexChanged.connect(self.save_strategy)
        u.qsearch.textChanged.connect(self.filter_questions)
        u.questions.currentRowChanged.connect(self.select_question)
        u.answers.currentRowChanged.connect(self.select_answer)
        u.new_q.clicked.connect(self.new_question)
        u.add_answer.clicked.connect(self.new_answer)
        u.delete_q.clicked.connect(self.delete_question)
        u.delete_answer.clicked.connect(self.delete_answer)
        u.save_q.clicked.connect(self.save_question)

        u.mode.currentIndexChanged.connect(
            lambda idx: self.persist("播报模式已保存", mode=idx)
        )
        u.interval.editingFinished.connect(self.save_interval)
        u.start.clicked.connect(self.zb_start)
        u.pause.clicked.connect(lambda: self.zb_set_paused(True))
        u.resume.clicked.connect(lambda: self.zb_set_paused(False))
        u.stop.clicked.connect(self.zb_stop)
        for i, q in enumerate(u.queues):
            q.clear.clicked.connect(lambda _, i=i: self.clear_queue(i))
        u.reset.clicked.connect(self.clear_all)
        self.voice_sync = QTimer(self)
        self.voice_sync.timeout.connect(self.sync_default)
        self.voice_sync.start(2500)
        self.tick_timer = QTimer(self)
        self.tick_timer.timeout.connect(self.on_tick)
        self.tick_timer.start(100)
        self._danmu_inbox = queue.Queue(maxsize=128)
        self._danmu_timer = QTimer(self)
        self._danmu_timer.timeout.connect(self._poll_danmu_inbox)
        self._danmu_server = None
        self.start_danmu_http()
        self.refresh_questions()
        self.load_files()
        self.update_controls()
        self.status(
            notice
            or f"已加载 {len(self.scripts)} 篇话术，{len(self.qa_data)} 个问答条目"
        )

    def status(self, msg):
        self.ui.feedback.setText(msg)
        self.ui.feedback.setToolTip(msg)

    def confirm(self, msg):
        return (
            QMessageBox.question(
                self, "梦云 AI", msg, QMessageBox.Yes | QMessageBox.No, QMessageBox.No
            )
            == QMessageBox.Yes
        )

    def save_interval(self):
        value = self.ui.interval.value()
        if value != self.cfg.get("interval", 1):
            self.persist("播放间隔已保存", interval=value)

    def persist(self, msg, **changes):
        if self.config_unreadable and not self.confirm(
            "原配置无法读取。确定用当前设置重新保存吗？"
        ):
            return False
        try:
            candidate, warning = update_settings(
                CONFIG_PATH, self.cfg, changes, self.config_unreadable
            )
        except (OSError, ValueError) as exc:
            QMessageBox.warning(
                self, "设置未保存", f"请检查目录权限或可用空间。\n{exc}"
            )
            return False
        self.cfg = candidate
        self.config_unreadable = False
        self.status(warning or msg)
        return True

    def model_dialog(self):
        d, l = settings_dialog(self, "模型设置")
        d.setMinimumWidth(464)
        l.setSpacing(9)
        address = field("https://api.deepseek.com/v1", self.cfg["api"])
        key = field("留空使用本地模板", self.cfg["key"])
        key.setEchoMode(QLineEdit.Password)
        model = field("deepseek-chat", self.cfg["model"])
        wire = combo(
            ["Chat Completions", "Responses"], int(self.cfg["wire"] == "responses")
        )
        for title, w in [
            ("接口协议", wire),
            ("API 地址", address),
            ("模型名称", model),
            ("API Key", key),
        ]:
            form(l, title, w)
        result = note("")
        result.setObjectName("connectionResult")
        result.setMinimumHeight(38)
        test = button("测试连接", "live")
        save = button("保存设置", "save", "primary")
        cancel = button("取消")
        legacy = button("导入旧配置", None, "link", h=30)
        put(
            l,
            result,
            row(note("密钥明文保存在本机，请勿分享配置文件。"), None, legacy),
            row(test, None, cancel, save),
        )
        save.setDefault(True)
        cancel.clicked.connect(d.reject)
        test.setAutoDefault(False)
        legacy.setAutoDefault(False)
        active = True

        def values():
            return {
                "api": address.text().strip(),
                "key": key.text().strip(),
                "model": model.text().strip(),
                "wire": ["chat", "responses"][wire.currentIndex()],
            }

        def message(text, state="info"):
            bg, color = {
                "info": ("#e9edff", "#4050ad"),
                "good": ("#e0f7ef", "#086b55"),
                "bad": ("#ffebef", "#af3145"),
            }[state]
            result.setStyleSheet(
                f"background:{bg};color:{color};padding:7px 10px;border-radius:7px;font-size:13px;"
            )
            result.setText(text)

        def reset():
            message("测试会向当前地址发送一条简短请求，可能产生少量费用。")

        def busy(flag):
            for w in (test, address, model, key, wire, legacy, save):
                w.setEnabled(not flag)
            test.setText("测试中…" if flag else "测试连接")

        def finish(reply, error):
            if not active:
                return
            busy(False)
            ok, detail = reply if not error else (False, "测试失败，请检查模型设置。")
            message(detail, "good" if ok else "bad")

        def check():
            cfg = values()
            issue = validate_model(cfg)
            if issue:
                return message(issue, "bad")
            busy(True)
            message("正在请求模型，请稍候…")
            self.jobs.run(lambda: probe_model(cfg), finish)

        def commit():
            cfg = values()
            if cfg["key"] and (issue := validate_model(cfg)):
                return message(issue, "bad")
            if self.persist("模型设置已保存，下次启动将自动加载", **cfg):
                self.update_model()
                d.accept()

        def import_config():
            name, _ = QFileDialog.getOpenFileName(
                d, "导入旧版模型设置", "", "配置文件 (*.json *.bak)"
            )
            if not name:
                return
            try:
                data = read_settings(Path(name))
                if not all(k in data for k in ("api", "model", "key")):
                    raise ValueError
            except (OSError, ValueError):
                return message("无法导入，请选择旧版的修复版配置.json。", "bad")
            address.setText(data["api"])
            model.setText(data["model"])
            key.setText(data["key"])
            wire.setCurrentIndex(int(data.get("wire") == "responses"))
            message("已填入旧版模型配置，请核对后点击「保存设置」。")

        for edit in (address, key, model):
            edit.textChanged.connect(reset)
        wire.currentIndexChanged.connect(reset)
        reset()
        test.clicked.connect(check)
        save.clicked.connect(commit)
        legacy.clicked.connect(import_config)
        d.exec()
        active = False
        d.deleteLater()

    def update_model(self):
        u = self.ui
        active = bool(self.cfg.get("key"))
        u.user.setText(u.anchor.text().strip() or "我的直播间")
        u.model.setText(self.cfg.get("model", "") if active else "本地模板")
        u.model_name.setText(u.model.text())
        u.ai_info.setText(
            "模型会收到评论、商品资料及最近口播。"
            if active
            else "未连接模型，使用本地回复。连接后会发送评论、商品资料及最近口播。"
        )
        u.source.setText(
            "根据商品信息生成约 30 秒的口播。"
            + ("" if active else " 未设置密钥，将使用本地模板。")
        )

    def save_anchor(self):
        if len(self.ui.product_notes.toPlainText().strip()) > 600:
            return self.status("商品资料超过 600 字，请精简后再保存")
        if self.persist("回复设置已保存", **self.reply_config()):
            self.update_model()

    # 话术库
    def load_files(self, select=None):
        u = self.ui
        folder = DATA / "copywriting"
        folder.mkdir(parents=True, exist_ok=True)
        self.scripts = {
            p.name: p.read_text(encoding="utf-8", errors="replace")
            for p in sorted(folder.glob("*.txt"))
        }
        u.files.blockSignals(True)
        u.files.fill(list(self.scripts.items()))
        u.files.blockSignals(False)
        u.file_count.setText(f"{len(self.scripts)} 篇")
        self.last_script = None
        self.set_script("", "")
        u.search.clear()
        if self.scripts:
            keys = list(self.scripts)
            u.files.setCurrentRow(keys.index(select) if select in keys else 0)
        if not self.running:
            self.prepare_scripts()
        self.refresh_queues()

    def prepare_scripts(self):
        self.parts.clear()
        self.hs_queue = [(v.strip(), k) for k, v in self.scripts.items() if v.strip()]

    def filter_files(self, text):
        for i, (name, content) in enumerate(self.scripts.items()):
            self.ui.files.setRowHidden(
                i, text.lower() not in (name + " " + content).lower()
            )

    def set_script(self, name, text):
        u = self.ui
        self.last_script = name or None
        u.filename.setText(name.removesuffix(".txt"))
        u.script.setPlainText(text)
        u.script.document().setModified(False)
        self.script_changed()

    def script_changed(self):
        self.ui.words.setText(f"{len(self.ui.script.toPlainText().strip())} 字")

    def discard_script(self):
        u = self.ui
        return (
            not u.script.document().isModified()
            and u.filename.text() == (self.last_script or "").removesuffix(".txt")
        ) or self.confirm("话术尚未保存，确定放弃修改吗？")

    def reload_files(self):
        if self.discard_script():
            self.load_files(self.last_script)
            self.status("已从本地重新加载话术")

    def open_script(self, index):
        u = self.ui
        if index < 0:
            return
        if not self.discard_script():
            u.files.blockSignals(True)
            u.files.setCurrentRow(
                list(self.scripts).index(self.last_script) if self.last_script else -1
            )
            u.files.blockSignals(False)
            return
        name = u.files.item(index).text()
        self.set_script(name, self.scripts[name])

    def draft(self, content="", name=""):
        if not self.discard_script():
            return
        u = self.ui
        u.go(1)
        u.files.setCurrentRow(-1)
        self.set_script("", content)
        u.filename.setText(name)
        u.script.document().setModified(bool(content))
        u.filename.setFocus()

    def save_script(self):
        u = self.ui
        name = u.filename.text().strip().removesuffix(".txt")
        if not name or name in (".", "..") or re.search(r'[\\/:*?"<>|]', name):
            return self.status("请填写有效的话术名称，不要包含路径或特殊符号")
        text = u.script.toPlainText()
        if not text.strip():
            return self.status("请先填写话术内容")
        p = DATA / "copywriting" / (name + ".txt")
        if (
            p.exists()
            and (
                p.name != self.last_script
                or p.read_text(encoding="utf-8", errors="replace")
                != self.scripts.get(p.name)
            )
            and not self.confirm("已有同名文件或文件已被修改，确定覆盖吗？")
        ):
            return
        try:
            p.write_text(text, encoding="utf-8")
        except OSError as e:
            return self.status("保存失败，" + str(e))
        self.load_files(p.name)
        self.status("已保存 " + p.name + ("，下次开播生效" if self.running else ""))

    def split_script(self):
        u = self.ui
        text = re.sub(
            r"([。！？!?；])(?=[^\n。！？!?；])", r"\1\n", u.script.toPlainText()
        )
        u.script.selectAll()
        u.script.insertPlainText(text)

    def request(self, buttons, prompt, apply):
        if not buttons[0].isEnabled():
            return
        cfg = self.cfg.copy()
        for btn in buttons:
            btn.setEnabled(False)
        self.status("正在生成，请稍候…")

        def receive(answer, error):
            for btn in buttons:
                btn.setEnabled(True)
            self.status(
                "生成完成"
                if answer
                else (
                    "模型调用失败，使用本地模板" if cfg.get("key") else "已使用本地模板"
                )
            )
            apply(answer)

        self.jobs.run(lambda: ai_chat(prompt, cfg), receive)

    def rewrite(self):
        u = self.ui
        text = u.script.toPlainText()
        if not text.strip():
            return self.status("请先填写话术内容")
        original = self.last_script

        def apply(ans):
            if not ans:
                return self.status("改写需要可用的 AI 模型，请检查模型设置")
            if original != self.last_script or u.script.toPlainText() != text:
                u.result.setPlainText(ans)
                return self.status("原文已更改，改写结果已放入 AI 写话术页面")
            u.script.selectAll()
            u.script.insertPlainText(ans)

        self.request(
            [u.rewrite], "改写这段直播口播，保持原意，只输出新话术。\n" + text, apply
        )

    def generate(self):
        u = self.ui
        name, price, sale, spec = [
            w.text().strip() for w in (u.product, u.price, u.sale, u.spec)
        ]
        if not name:
            return self.status("请先填写商品名称")
        features = u.features.toPlainText().strip()
        prompt = f"写约30秒的直播口播，只输出话术，不虚构优惠。商品：{name}，原价：{price}，直播价：{sale}，规格：{spec}，特点：{features}"
        parts = [f"欢迎来到直播间，今天给大家介绍的是{name}。"]
        if spec:
            parts.append(f"规格是{spec}。")
        if features:
            parts.append(features)
        if sale:
            parts.append(
                (f"原价{price}元，" if price else "") + f"直播间到手价{sale}元。"
            )
        parts.append("感兴趣的朋友可以点开商品链接看看详情。")
        self.request(
            [u.create, u.ask],
            prompt,
            lambda ans: u.result.setPlainText(ans or "\n".join(parts)),
        )

    def revise(self):
        u = self.ui
        q = u.prompt.text().strip()
        if not q or not u.ask.isEnabled():
            return
        draft = u.result.toPlainText()

        def apply(ans):
            if ans:
                u.result.setPlainText(ans)
                if q == u.prompt.text().strip():
                    u.prompt.clear()
            else:
                self.status("请在模型设置中配置可用的 AI 服务，原稿已保留")

        self.request(
            [u.ask, u.create],
            f"按要求修改口播或回答问题，直接输出结果。要求：{q}\n原稿：{draft}",
            apply,
        )

    def use_result(self):
        u = self.ui
        if not u.result.toPlainText().strip():
            return self.status("请先生成或填写话术")
        self.draft(u.result.toPlainText(), u.product.text().strip())

    def copy_result(self):
        if self.ui.result.toPlainText():
            QApplication.clipboard().setText(self.ui.result.toPlainText())
            self.status("已复制口播草稿")

    def reply_config(self):
        return {
            "anchor": self.ui.anchor.text().strip(),
            "reply_style": self.ui.reply_style.currentText(),
            "product_notes": self.ui.product_notes.toPlainText().strip()[:600],
        }

    def make_reply(self, question, cfg, previous):
        """Take a snapshot on the UI thread. Only the model call runs off-thread."""
        mode = self.ui.strategy.currentIndex()
        local = self.qa_match(question) if mode != 2 else None
        if local:
            return lambda: local
        fallback = fallback_reply(question, previous)
        if mode == 1 or not cfg.get("key"):
            return lambda: fallback
        prompt = reply_prompt(question, cfg, self.spoken, previous)

        def generate():
            answer = ai_chat(prompt, cfg, timeout=6)
            return spoken_reply(answer) or fallback

        return generate

    def clear_chat(self):
        self.ui.chat.clear()
        self.preview_reply = ""

    def chat(self):
        u = self.ui
        q = u.query.text().strip()
        if not q or not u.send.isEnabled():
            return
        u.query.clear()
        u.chat.appendPlainText("观众   " + q + "\n")
        cfg = dict(self.cfg, **self.reply_config())
        previous = self.preview_reply
        u.send.setEnabled(False)

        def receive(ans, error):
            u.send.setEnabled(True)
            if not u.chat.toPlainText():
                return
            self.preview_reply = ans or fallback_reply(q, previous)
            u.chat.appendPlainText(
                (cfg["anchor"] or "主播") + "   " + self.preview_reply + "\n"
            )

        self.jobs.run(self.make_reply(q, cfg, previous), receive)

    # 音色和模拟消息
    def voice_idx(self):
        return self.ui.voices.checkedId()

    def voice_changed(self, idx, checked):
        if not checked:
            return
        u = self.ui
        u.voice_link.setText(" " + VOICE_LABELS[idx] + "  ›")
        for i, w in enumerate(u.voice_rows):
            w.setObjectName("voiceRow")
            bg, border = ("#f0f3ff", "#bdc7ff") if i == idx else ("white", "#e8ecf5")
            w.setStyleSheet(
                f"QWidget#voiceRow {{background:{bg};border:1px solid {border};border-radius:10px;}}"
            )
        u.pitch.setEnabled(idx != 4)
        u.speed.setRange(*((-50, 100) if idx == 4 else (-90, 200)))
        u.voice_hint.setText(
            "克隆音色按句调整语速，音高由参考录音决定。请用无回声、语调自然的干声。"
            if idx == 4
            else "语速、音高设为 0 即为原声。自然语调按问句、感叹句微调语速和音高。"
        )

    def populate_devices(self):
        box = self.ui.output_device
        selected = (
            box.currentData() if box.count() else self.cfg.get("output_device", "")
        )
        box.blockSignals(True)
        box.clear()
        box.addItem("跟随系统默认设备", "")
        for device in QMediaDevices.audioOutputs():
            box.addItem(device.description(), bytes(device.id()).hex())
        index = box.findData(selected)
        if index < 0:
            box.addItem("设备离线 · 暂用系统默认", selected)
            index = box.count() - 1
        box.setCurrentIndex(index)
        box.blockSignals(False)
        self.apply_output()

    def apply_output(self):
        box = self.ui.output_device
        box.setToolTip(box.currentText())
        target = next(
            (
                d
                for d in QMediaDevices.audioOutputs()
                if bytes(d.id()).hex() == box.currentData()
            ),
            QMediaDevices.defaultAudioOutput(),
        )
        if target.id() != self.output.device().id():
            self.output.setDevice(target)
        self.output.setVolume(self.ui.volume.value() / 100)

    def reset_voice(self):
        u = self.ui
        u.speed.setValue(0)
        u.pitch.setValue(0)
        u.volume.setValue(85)
        u.inflection.setChecked(True)
        self.status("调节参数已重置，点击保存音色可保留设置")

    def sync_default(self):
        # Never interrupt a session or overwrite an unsaved voice selection.
        if self.running or self.voice_idx() != self.cfg.get("voice", 0) or QApplication.activeModalWidget():
            return
        try:
            disk = read_settings(CONFIG_PATH)
        except (OSError, ValueError):
            return
        keys = ("voice", "sovits_ref", "sovits_prompt", "voice_presets", "mobile_ref_id")
        if not any(k in disk and disk[k] != self.cfg.get(k) for k in keys):
            return
        self.cfg.update({k: disk[k] for k in keys if k in disk})
        idx = self.cfg.get("voice", 0)
        if idx in range(5):
            self.ui.voices.button(idx).setChecked(True)
            self.status("已同步手机端设置的默认音色")

    def clone_dialog(self):
        if self.running:
            return self.status("请先停止电脑直播，再修改克隆音色")
        d, l = settings_dialog(self, "克隆音色设置")
        url = field("http://127.0.0.1:9880", self.cfg.get("sovits_url", ""))
        ref = field("请选择参考音频", self.cfg.get("sovits_ref", ""))
        browse = button("浏览")

        def choose():
            name, _ = QFileDialog.getOpenFileName(
                d, "选择参考音频", "", "音频 (*.wav *.mp3 *.flac)"
            )
            if name:
                ref.setText(name)

        browse.clicked.connect(choose)
        prompt = field("输入与音频一致的文字", self.cfg.get("sovits_prompt", ""))
        try:
            voices = list(desktop_refs(self.cfg).values()) + phone_refs(BASE)
        except (OSError, ValueError, KeyError):
            self.status("共享音色库暂时不可读，请检查本地状态文件")
            voices = []
        library = combo(["当前设置或手动选择"] + [v["name"] for v in voices])

        def select_voice(i):
            if i > 0:
                voice = voices[i - 1]
                ref.setText(voice["reference_path"])
                prompt.setText(voice["huashu_youhua"])

        library.currentIndexChanged.connect(select_voice)
        form(l, "电脑与手机共享音色", library)
        form(l, "GPT-SoVITS 服务地址", url)
        form(l, "参考音频", row((ref, 1), browse))
        form(l, "音频原文", prompt)
        put(
            l,
            note("请使用本人或经授权的声音。参考音频建议为 5 至 10 秒。"),
            confirm_row(d, "保存设置"),
        )
        if d.exec() == QDialog.Accepted:
            source = ref.text().strip()
            transcript = prompt.text().strip()
            if not transcript or not source:
                return self.status("请提供参考录音并填写原文")
            phone = next((v for v in voices if not v.get("desktop") and
                          v["reference_path"] == source and v["huashu_youhua"] == transcript), None)
            changes = dict(sovits_url=url.text().strip().rstrip("/"),
                           sovits_ref=source, sovits_prompt=transcript,
                           mobile_ref_id=phone["id"] if phone else None,
                           voice_presets=desktop_refs(self.cfg))
            cfg = dict(self.voice_config(), **changes)
            cfg["voice"] = 4
            self.ui.clone_config.setEnabled(False)
            self.status("正在验证参考录音并生成试听，验证通过后保存")

            def check():
                validate_audio(Path(source), reference=True)
                return synthesize(PREVIEW, cfg)

            def finish(path, error):
                self.ui.clone_config.setEnabled(True)
                if error:
                    return self.status("未保存克隆音色：" + str(error))
                if self.running:
                    return self.status("电脑已开播，保留当前音色，停播后请重新保存")
                if self.persist("已验证并保存参考音色，可在手机端选择", voice=4, **changes):
                    self.ui.voices.button(4).setChecked(True)
                    self.play(path)

            self.jobs.run(check, finish)

    def voice_config(self):
        return dict(
            self.cfg,
            voice=self.voice_idx(),
            speed=f"{self.ui.speed.value():+d}%",
            pitch=self.ui.pitch.value(),
            volume=self.ui.volume.value(),
            inflection=self.ui.inflection.isChecked(),
            output_device=self.ui.output_device.currentData(),
            proxy=self.ui.proxy.text().strip(),
        )

    def save_voice(self):
        cfg = self.voice_config()
        self.persist(
            "已保存音色和语音参数",
            **{
                k: cfg[k]
                for k in (
                    "voice",
                    "speed",
                    "pitch",
                    "volume",
                    "inflection",
                    "proxy",
                    "output_device",
                )
            },
        )

    def voice_test(self, idx):
        if self.running:
            return self.status("请先停止直播，再试听音色")
        self.preview_id += 1
        token = self.preview_id
        self.player.stop()
        text = self.ui.sample.toPlainText().strip() or "大家好，欢迎来到直播间！"
        cfg = dict(self.voice_config(), voice=idx)
        self.status("正在合成试听音频 · " + VOICE_LABELS[idx])

        def ready(path, error):
            if token != self.preview_id or self.running:
                return
            if error:
                return self.status("试听失败，请检查语音服务或代理。" + str(error))
            label = "正在试听 · " + VOICE_LABELS[idx]
            self.status(label)
            self.play(path)

        self.jobs.run(lambda: synthesize(text, cfg), ready)

    def save_rules(self):
        rules = {k: [s.isChecked(), v.value()] for k, (s, v) in self.ui.rules.items()}
        self.persist("互动规则已保存", rules=rules)

    def start_danmu(self):
        d, l = settings_dialog(self, "模拟弹幕")
        name = field("观众昵称", "小云")
        content = field("输入一条弹幕")
        form(l, "观众昵称", name)
        form(l, "评论内容", content)
        l.addWidget(confirm_row(d, "发送弹幕"))
        content.setFocus()
        if d.exec() == QDialog.Accepted:
            self.push_danmu(name.text().strip(), "comment", content.text().strip())

    def simulate(self):
        u = self.ui
        k = list(EVENTS)[u.event.currentIndex()]
        if self.push_danmu(u.viewer.text().strip(), k, u.comment.toPlainText().strip()):
            u.comment.clear()

    # ---- 抖音真实弹幕采集 (内置子进程, 调用同目录 danmu_collector.py) ----
    def _dm_room_url(self):
        url = self.ui.dm_room.text().strip() if hasattr(self.ui, "dm_room") else ""
        return url or self.cfg.get("danmu_url", "")

    def dm_start_manual(self):
        url = self._dm_room_url()
        if not url:
            self.ui.dm_status.setText("请先粘贴直播间链接")
            self.status("请先粘贴抖音直播间链接")
            return
        self.persist("直播间链接已保存", danmu_url=url)
        self.dm_start_collector(url, manual=True)

    def dm_start_auto(self):
        url = self._dm_room_url()
        if url:
            self.dm_start_collector(url, manual=False)
        else:
            self.ui.dm_status.setText("未填直播间链接, 未启动真实弹幕")

    def dm_start_collector(self, url, manual=False):
        if self._danmu_server is None:
            self.start_danmu_http()
            if self._danmu_server is None:
                self.ui.dm_status.setText("端口占用")
                self.status("本地端口 8765 已被占用，未启动采集")
                return
        proc = getattr(self, "_dm_proc", None)
        if proc is not None and proc.poll() is None:
            self.ui.dm_status.setText("采集中 · " + url)
            return
        script = BASE / "danmu_collector.py"
        if not script.exists():
            self.ui.dm_status.setText("缺少 danmu_collector.py")
            return
        try:
            proc = subprocess.Popen(
                [sys.executable, "-u", str(script), url],
                cwd=str(BASE),
                creationflags=getattr(subprocess, "CREATE_NO_WINDOW", 0),
            )
            self._dm_proc = proc
            self.ui.dm_status.setText("采集中 · " + url)
            self.status("真实弹幕采集已启动 (会自动打开一个浏览器窗口)")
        except OSError as e:
            self.ui.dm_status.setText("启动失败: " + str(e))

    def dm_stop_collector(self, manual=False):
        proc = getattr(self, "_dm_proc", None)
        if proc is not None and proc.poll() is None:
            try:
                proc.terminate()
            except OSError:
                pass
            if hasattr(self.ui, "dm_status"):
                self.ui.dm_status.setText("已停止采集")
        self._dm_proc = None

    def start_danmu_http(self):
        """本地弹幕接收接口: POST http://127.0.0.1:8765/danmu {"user","type","content"}"""
        from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

        inbox = self._danmu_inbox

        class H(BaseHTTPRequestHandler):
            def do_POST(self):
                if self.path.split("?")[0] not in ("/danmu", "/push"):
                    self.send_response(404)
                    self.end_headers()
                    return
                try:
                    n = int(self.headers.get("Content-Length", 0))
                    if not 0 < n <= 16384:
                        self.send_error(413)
                        return
                    data = json.loads(self.rfile.read(n).decode("utf-8"))
                    inbox.put_nowait(
                        (
                            str(data.get("user", ""))[:40],
                            str(data.get("type", "comment")),
                            str(data.get("content", ""))[:200],
                        )
                    )
                    self.send_response(200)
                    self.send_header("Content-Type", "application/json")
                    self.end_headers()
                    self.wfile.write(b'{"ok":true}')
                except queue.Full:
                    self.send_error(429)
                except Exception as e:
                    self.send_response(400)
                    self.end_headers()
                    self.wfile.write(str(e).encode())

            def do_GET(self):
                if self.path.split("?")[0] == "/health":
                    self.send_response(200)
                    self.end_headers()
                    self.wfile.write(b"ok")
                else:
                    self.send_response(404)
                    self.end_headers()

            def log_message(self, *a):
                pass

        try:
            srv = ThreadingHTTPServer(("127.0.0.1", DANMU_PORT), H)
            self._danmu_server = srv
            threading.Thread(
                target=srv.serve_forever, args=(0.05,), daemon=True
            ).start()
            self._danmu_timer.start(100)
            self.status(f"真实弹幕接口已就绪 127.0.0.1:{srv.server_port}")
        except OSError as e:
            print(f"弹幕接口端口{DANMU_PORT}启动失败", e)

    def _poll_danmu_inbox(self):
        now = time.monotonic()
        seen = getattr(self, "_dm_recent", None)
        if seen is None:
            seen = self._dm_recent = {}
        last_push = getattr(self, "_dm_last_push", -1e9)
        for _ in range(32):
            try:
                user, dtype, content = self._danmu_inbox.get_nowait()
            except queue.Empty:
                break
            if dtype not in EVENTS:
                dtype = "comment"
            if dtype == "comment" and not content:
                continue
            key = (user, content, dtype)
            if now - seen.get(key, -1e9) < 15:
                continue  # 15秒内重复弹幕忽略
            # 欢迎、点赞等共用冷却时间，评论只遵循自己的接收间隔。
            if dtype != "comment" and now - last_push < 1.5:
                continue
            if self.push_danmu(user, dtype, content):
                seen[key] = now
                if dtype != "comment":
                    last_push = now
        if len(seen) > 500:
            self._dm_recent = {k: v for k, v in seen.items() if now - v < 15}
        self._dm_last_push = last_push

    def push_danmu(self, user, dtype, content):
        if not user or (not content and dtype == "comment"):
            self.status("请填写观众昵称和评论内容")
            return False
        switch, delay = self.ui.rules[dtype]
        now = time.monotonic()
        if (
            not switch.isChecked()
            or now - self.last_event.get(dtype, -1e9) < delay.value()
        ):
            self.status("该消息类型已关闭或仍在接收间隔内")
            return False
        # Stable order between comments. On overflow, evict a greeting first.
        split = next(
            (i for i, msg in enumerate(self.msg_queue) if msg[1] != "comment"),
            len(self.msg_queue),
        )
        if len(self.msg_queue) >= 8:
            if dtype != "comment":
                return False
            if split == len(self.msg_queue):
                self.msg_queue.pop(0)
                split -= 1
            else:
                self.msg_queue.pop(split)
        self.last_event[dtype] = now
        at = split if dtype == "comment" else len(self.msg_queue)
        self.msg_queue.insert(at, (user, dtype, content or EVENTS[dtype]))
        self.refresh_queues()
        self.status("已加入弹幕队列 · " + user)
        return True

    # 问答库
    def qa_load(self):
        if QA_JSON.exists():
            try:
                return json.loads(QA_JSON.read_text(encoding="utf-8"))
            except (OSError, ValueError) as exc:
                print("读取问答库失败", exc)
        # 兼容原版 本地问答库.txt 奇数行问题/偶数行回答
        data = {}
        legacy = DATA / "本地问答库.txt"
        if legacy.exists():
            lines = [
                l.strip()
                for l in legacy.read_text(
                    encoding="utf-8", errors="ignore"
                ).splitlines()
                if l.strip()
            ]
            for i in range(0, len(lines) - 1, 2):
                data.setdefault(lines[i], []).append(lines[i + 1])
        return data

    def qa_save(self):
        QA_JSON.write_text(
            json.dumps(self.qa_data, ensure_ascii=False, indent=2), encoding="utf-8"
        )

    def save_strategy(self, idx):
        self.persist("回复模式已保存", strategy=idx)

    def refresh_questions(self, pick=None, answer=0):
        u = self.ui
        self.current_q = None
        self.current_a = -1
        u.question.clear()
        u.answer.clear()
        u.questions.blockSignals(True)
        u.questions.fill([(q, f"{len(a)} 条回复") for q, a in self.qa_data.items()])
        u.questions.blockSignals(False)
        u.qsearch.clear()
        if self.qa_data:
            u.questions.setCurrentRow(
                list(self.qa_data).index(pick) if pick in self.qa_data else 0
            )
            u.answers.setCurrentRow(answer)
        else:
            self.new_question()

    def filter_questions(self, text):
        for i, (q, answers) in enumerate(self.qa_data.items()):
            self.ui.questions.setRowHidden(
                i, text.lower() not in (q + " ".join(answers)).lower()
            )

    def discard_qa(self, changing_question=True):
        u = self.ui
        answers = self.qa_data.get(self.current_q, [])
        original = answers[self.current_a] if 0 <= self.current_a < len(answers) else ""
        dirty = (
            changing_question and u.question.text() != (self.current_q or "")
        ) or u.answer.toPlainText() != original
        return not dirty or self.confirm("问答尚未保存，确定放弃修改吗？")

    def closeEvent(self, event):
        if not self.discard_script() or not self.discard_qa():
            event.ignore()
            return
        self.running = False
        self.tick_timer.stop()
        self._danmu_timer.stop()
        self.dm_stop_collector()
        if self._danmu_server is not None:
            self._danmu_server.shutdown()
            self._danmu_server.server_close()
            self._danmu_server = None
        self.preview_id += 1
        self.invalidate_audio()
        self.player.stop()
        event.accept()

    def select_question(self, index):
        u = self.ui
        if not self.discard_qa():
            u.questions.blockSignals(True)
            u.questions.setCurrentRow(
                list(self.qa_data).index(self.current_q) if self.current_q else -1
            )
            u.questions.blockSignals(False)
            return
        self.current_a = -1
        u.answer.clear()
        self.current_q = u.questions.item(index).text() if index >= 0 else None
        u.question.setText(self.current_q or "")
        u.delete_q.setEnabled(index >= 0)
        replies = self.qa_data.get(self.current_q, [])
        u.answers.fill([(a, "") for a in replies])
        u.answers.setCurrentRow(0 if replies else -1)
        self.select_answer(u.answers.currentRow())

    def select_answer(self, index):
        u = self.ui
        if not self.discard_qa(False):
            u.answers.blockSignals(True)
            u.answers.setCurrentRow(self.current_a)
            u.answers.blockSignals(False)
            return
        self.current_a = index
        u.delete_answer.setEnabled(index >= 0)
        u.answer.setPlainText(u.answers.item(index).text() if index >= 0 else "")

    def new_question(self):
        if self.ui.questions.currentRow() == -1:
            self.select_question(-1)
        else:
            self.ui.questions.setCurrentRow(-1)
        self.ui.question.setFocus()

    def new_answer(self):
        if self.ui.answers.currentRow() == -1:
            self.select_answer(-1)
        else:
            self.ui.answers.setCurrentRow(-1)
        self.ui.answer.setFocus()

    def save_question(self):
        u = self.ui
        q = u.question.text().strip()
        a = u.answer.toPlainText().strip()
        if not q:
            return self.status("问题不能为空")
        if q != self.current_q and q in self.qa_data:
            return self.status("问题已存在，请选择已有问题")
        answers = self.qa_data.get(self.current_q, []).copy()
        idx = u.answers.currentRow()
        if idx >= 0:
            if not a:
                return self.status("回复为空，如需删除请点击删除回复")
            answers[idx] = a
        elif a:
            idx = len(answers)
            answers.append(a)
        if self.current_q and self.current_q != q:
            del self.qa_data[self.current_q]
        self.qa_data[q] = answers
        self.qa_save()
        self.refresh_questions(q, idx)
        self.status("问答已保存")

    def delete_question(self):
        if self.current_q and self.confirm("确定删除当前问题和关联的全部回复吗？"):
            del self.qa_data[self.current_q]
            self.qa_save()
            self.refresh_questions()
            self.status("已删除问题")

    def delete_answer(self):
        i = self.ui.answers.currentRow()
        if i >= 0 and self.confirm("确定删除当前回复吗？"):
            self.qa_data[self.current_q].pop(i)
            self.qa_save()
            self.refresh_questions(self.current_q)
            self.status("已删除回复")

    def qa_match(self, content):
        for q in sorted(self.qa_data, key=len, reverse=True):
            answers = self.qa_data[q]
            if q and q in content and answers:
                choices = [a for a in answers if a != self.previous_reply] or answers
                return random.choice(choices).replace(
                    "{cur_time}", time.strftime("%H:%M")
                )
        return None

    # 直播控制台
    def update_controls(self):
        u = self.ui
        u.start.setVisible(not self.running)
        u.pause.setVisible(self.running and not self.paused)
        u.resume.setVisible(self.running and self.paused)
        u.stop.setVisible(self.running)
        state = "已暂停" if self.paused else "直播中" if self.running else "未开播"
        u.badge.setText("●  " + state)
        u.indicator.setText("●  " + state)
        self.update_time()
        self.refresh_queues()

    def update_time(self):
        total = self.elapsed + (
            time.monotonic() - self.started if self.started is not None else 0
        )
        m, s = divmod(int(total), 60)
        self.ui.clock.setText(f"{m // 60:02d}:{m % 60:02d}:{s:02d}")

    def refresh_queues(self):
        u = self.ui
        u.queues[0].update_items([(src, text) for text, src in self.hs_queue])
        u.queues[1].update_items(
            [(name + " · " + EVENTS[k], text) for name, k, text in self.msg_queue]
        )
        u.queues[2].update_items(
            [
                (
                    clip.text,
                    EVENTS.get(clip.kind, "话术"),
                )
                for clip in self.play_queue
            ]
        )
        if not self.running:
            u.now.setText(
                f"{len(self.hs_queue)} 篇话术待播   ·   {len(self.msg_queue)} 条待处理弹幕"
            )

    def zb_start(self):
        if self.running:
            return
        self.prepare_scripts()
        self.preview_id += 1
        self.player.stop()
        self.running = True
        self.spoken = self.previous_reply = ""
        self.last_more = False
        self.started = time.monotonic()
        self.elapsed = self.next_play = self.next_job = 0
        self.ui.now.setText("正在准备播报")
        self.update_controls()
        self.status("本地播报已启动")
        self.dm_start_auto()

    def zb_set_paused(self, paused):
        if not self.running or self.paused == paused:
            return
        self.paused = paused
        if paused:
            self.elapsed += time.monotonic() - self.started
            self.started = None
            self.player.pause()
        else:
            self.started = time.monotonic()
            if self.player.playbackState() == QMediaPlayer.PausedState:
                self.player.play()
        self.update_controls()
        self.status("播报已暂停" if paused else "继续播报")

    def invalidate_audio(self):
        self.job_id += 1
        self.reply_id += 1
        self.busy = self.reply_busy = False
        self.continuing = False
        self.play_queue.clear()

    def zb_stop(self):
        self.running = self.paused = False
        self.started = None
        self.elapsed = 0
        self.msg_queue.clear()
        self.invalidate_audio()
        self.player.stop()
        self.prepare_scripts()
        self.update_controls()
        self.status("直播已停止")
        self.dm_stop_collector()

    def clear_queue(self, i):
        if i == 2:
            self.invalidate_audio()
        else:
            [self.hs_queue, self.msg_queue][i].clear()
            if i == 0:
                self.parts.clear()
        self.refresh_queues()
        self.status("已清空队列，本地文件已保留")

    def clear_all(self):
        if self.confirm("清空全部待处理队列？本地话术文件将保留，下次开播时重新载入。"):
            self.invalidate_audio()
            self.hs_queue.clear()
            self.parts.clear()
            self.msg_queue.clear()
            self.refresh_queues()
            self.status("全部待处理队列已清空")

    def play(self, path):
        self.player.stop()
        self.player.setSource(QUrl.fromLocalFile(str(path.resolve())))
        self.player.play()

    def audio_error(self, error, message):
        self.status("播放失败，" + message)

    def play_state(self, state):
        if state == QMediaPlayer.StoppedState:
            if self.running:
                self.next_play = time.monotonic() + (
                    0 if self.continuing else self.ui.interval.value()
                )
                self.ui.now.setText("等待下一条播报")
            else:
                self.status("试听已结束")

    def on_tick(self):
        if not self.running or self.paused:
            return
        self.update_time()
        now = time.monotonic()
        # Separate deadlines keep a slow rewrite from blocking a live question.
        if self.busy and now - self.busy_since > 60:
            self.job_id += 1
            self.busy = False
            self.status("话术合成超时，已恢复")
        if self.reply_busy and now - self.reply_started > 30:
            self.reply_id += 1
            self.reply_busy = False
            self.status("评论合成超时，已跳过")

        ready_comments = sum(c.kind == "comment" for c in self.play_queue)
        if (
            not self.reply_busy
            and ready_comments < 2
            and self.msg_queue
            and self.msg_queue[0][1] == "comment"
        ):
            self.enqueue_comment(now)

        stopped = self.player.playbackState() == QMediaPlayer.StoppedState
        if stopped and self.play_queue:
            # Give a new reply a short head start without leaving the stream silent
            # indefinitely when a model or voice service is slow.
            waiting = self.reply_busy and now - self.reply_started < 2.5
            if ready_comments or (not waiting and now >= self.next_play):
                clip = self.play_queue.pop(0)
                self.continuing = clip.more
                if clip.kind == "script":
                    self.spoken = (
                        (self.spoken + clip.text)[-200:]
                        if self.spoken and self.last_more
                        else clip.text
                    )
                    self.last_more = clip.more
                label = "回复评论" if clip.kind == "comment" else "正在播放"
                self.ui.now.setText(label + "  ·  " + clip.text.replace("\n", " ")[:32])
                self.play(clip.path)
                self.refresh_queues()

        if self.reply_busy or self.busy or now < self.next_job:
            return
        if len(self.play_queue) >= 2 or (
            self.msg_queue and self.msg_queue[0][1] == "comment"
        ):
            return
        if not self.msg_queue and not self.hs_queue:
            if (
                not self.play_queue
                and self.player.playbackState() == QMediaPlayer.StoppedState
            ):
                self.ui.now.setText("等待弹幕或话术")
            return
        self.enqueue_audio()

    def enqueue_comment(self, now):
        user, _, question = self.msg_queue.pop(0)
        cfg = dict(self.voice_config(), is_comment=True)
        answer = self.make_reply(question, cfg, self.previous_reply)
        self.reply_busy = True
        self.reply_started = now
        self.reply_id += 1
        token = self.reply_id
        self.refresh_queues()
        self.status("优先回复 · " + user)

        def work():
            line = answer()
            if token != self.reply_id:
                return None
            path = synthesize(line, cfg)
            return Clip(
                line,
                path,
                "comment",
            )

        def ready(clip, error):
            if token != self.reply_id:
                return
            self.reply_busy = False
            if error:
                self.status("评论语音合成失败，请检查语音服务")
                return
            self.previous_reply = clip.text
            index = sum(c.kind == "comment" for c in self.play_queue)
            self.play_queue.insert(index, clip)
            self.refresh_queues()
            self.status(f"评论已就绪 · 合成用时 {time.monotonic() - now:.1f} 秒")

        self.jobs.run(work, ready)

    def enqueue_audio(self):
        cfg = self.voice_config()
        self.job_id += 1
        token = self.job_id
        prompt = None
        more = False
        if self.msg_queue:
            name, kind, _ = self.msg_queue.pop(0)
            text = {
                "gift": f"{name}，礼物收到啦，谢谢你！",
                "follow": f"谢谢{name}的关注！",
                "enter": f"{name}，欢迎呀！",
                "like": f"谢谢{name}的赞！",
            }[kind]
        else:
            kind = "script"
            mode = self.ui.mode.currentIndex()
            if not self.parts:
                idx = random.randrange(len(self.hs_queue)) if mode == 2 else 0
                script, src = self.hs_queue.pop(idx)
                self.hs_queue.append((script, src))
                self.parts.extend(script_parts(script, limit=80))
            text = self.parts.popleft()
            more = bool(self.parts)
            if mode == 1:
                prompt = (
                    "用口语改写这一小段直播话术，保留原意和数字，不加开场白，不扩写，只输出正文：\n"
                    + text
                )
        self.refresh_queues()
        self.busy = True
        self.busy_since = time.monotonic()

        def work():
            line = (ai_chat(prompt, cfg) if prompt else None) or text
            if token != self.job_id:
                return None
            if len(line) > 48:
                line = text
            path = synthesize(line, cfg)
            return Clip(
                line, path, kind, more
            )

        def ready(clip, error):
            if token != self.job_id:
                return
            self.busy = False
            if error:
                self.next_job = time.monotonic() + 5
                self.status("语音合成失败，5 秒后重试。" + str(error))
                self.ui.now.setText("请检查音色服务和网络")
                return
            self.play_queue.append(clip)
            self.refresh_queues()
            self.status("语音合成完成")

        self.jobs.run(work, ready)


def ensure_sovits_server(cfg):
    """Keep the original optional Windows auto-start for the local server."""
    url = urllib.parse.urlsplit(cfg["sovits_url"])
    folder = Path(r"D:\GPT-SoVITS")
    exe = folder / "venv" / "Scripts" / "python.exe"
    if url.hostname not in ("127.0.0.1", "localhost") or not exe.is_file():
        return
    port = url.port or 9880

    def ready():
        try:
            with socket.create_connection((url.hostname, port), timeout=1):
                return True
        except OSError:
            return False

    if ready():
        return
    cmd = [str(exe), "api_v2.py", "-a", url.hostname, "-p", str(port)]
    tuned_cfg = folder / "mengyun_train" / "tts_infer_mengyun.yaml"
    if tuned_cfg.is_file():
        cmd += ["-c", str(tuned_cfg)]
    subprocess.Popen(
        cmd,
        cwd=folder,
        creationflags=getattr(subprocess, "CREATE_NO_WINDOW", 0),
    )
    for _ in range(180):
        time.sleep(1)
        if ready():
            return
    raise RuntimeError("克隆语音服务启动超时")


def clean_for_tts(text):
    """去掉 emoji 等特殊符号, 避免克隆接口报 400"""
    text = re.sub(r"(\d+(?:\.\d+)?)\s*[%％]", r"百分之\1", text)
    text = re.sub(r"[¥￥]\s*(\d+(?:\.\d+)?)(?![\d.元块])", r"\1元", text)
    t = re.sub(r"[\U00010000-\U0010ffff]", "", text)
    t = re.sub(
        r"[^\u4e00-\u9fff\u3000-\u303f\uff00-\uffefa-zA-Z0-9\s，。！？、,.!?\-~]",
        " ",
        t,
    )
    t = re.sub(r"\s+", " ", t).strip()
    return t or "感谢大家收看"


def synthesize(text, cfg):
    text = clean_for_tts(text)
    clone = cfg["voice"] == 4
    path = OUT_AUDIO / (str(time.time_ns()) + (".wav" if clone else ".mp3"))
    if clone:
        try:
            with SOVITS_LOCK:
                ensure_sovits_server(cfg)
                sovits_save(text, cfg, path)
            validate_audio(path)
        except Exception as exc:
            path.unlink(missing_ok=True)
            raise ValueError("克隆合成失败，请检查 GPT-SoVITS、模型权重和参考录音，未切换音色") from exc
    else:
        tts_save(text, cfg["voice"], cfg, path)
    return path


def selftest(win, app):
    win.resize(1240, 820)
    out = BASE / "out" / "screens"
    out.mkdir(parents=True, exist_ok=True)
    for i in range(7):
        win.ui.go(i)
        app.processEvents()
        if not win.grab().save(str(out / f"page-{i + 1}.png")):
            raise OSError(str(out))
    print("已导出七个页面到", out)


if __name__ == "__main__":
    app = QApplication(sys.argv)
    # 单实例锁: 防止重复启动多个程序同时播音造成"重音叠加"
    from PySide6.QtCore import QLockFile

    _lock_dir = (
        Path(os.environ.get("LOCALAPPDATA") or str(Path.home())) / "MengyunStudio"
    )
    _lock_dir.mkdir(parents=True, exist_ok=True)
    _app_lock = QLockFile(str(_lock_dir / "app_single_instance.lock"))
    if not _app_lock.tryLock(100):
        QMessageBox.information(
            None,
            "梦云 AI",
            "直播程序已经在运行了（重复打开会造成声音重叠）。\n请直接切换到已打开的窗口，不要再启动新的。",
        )
        sys.exit(0)
    theme(app)
    win = MainWindow()
    win.show()
    if "--selftest" in sys.argv:
        selftest(win, app)
    else:
        sys.exit(app.exec())
