# -*- coding: utf-8 -*-
"""
梦云AI 修复复刻版主程序
=======================
原软件主程序(start.pyc)已失传、官网已死，本文件按原版 UI(Menyun.ui)重写主逻辑：
  话术库管理 / AI话术生成(OpenAI兼容接口,可接DeepSeek等) / edge-tts音色 / 弹幕消息处理
  / 本地问答库 / AI问答 / 直播三队列(话术->AI转换->TTS->播放)
用法: python mengyun_rebuild.py        正常启动
      python mengyun_rebuild.py --selftest   自检模式(自动跑一遍流程并截图)
"""
import sys, os, json, time, random, asyncio, threading, socket, urllib.request, urllib.parse, subprocess
from pathlib import Path

BASE = Path(__file__).parent
DATA = BASE / "data"
OUT_AUDIO = BASE / "out" / "audio_cache"
OUT_AUDIO.mkdir(parents=True, exist_ok=True)
CONFIG_PATH = BASE / "修复版配置.json"
QA_JSON = DATA / "问答库.json"

from PySide6.QtWidgets import (QApplication, QMainWindow, QMessageBox, QInputDialog, QRadioButton, QPushButton,
                               QTableWidgetItem, QAbstractItemView, QFileDialog)
from PySide6.QtCore import Qt, QTimer, QUrl
from PySide6.QtGui import QShortcut, QKeySequence
from PySide6.QtUiTools import QUiLoader
from PySide6.QtMultimedia import QMediaPlayer, QAudioOutput

VOICES = ["zh-CN-XiaoxiaoNeural", "zh-CN-XiaoyiNeural", "zh-CN-XiaohanNeural", "zh-CN-YunxiNeural"]
VOICE_NAMES = ["说话人：原音(晓晓女)", "说话人：gg(晓伊女)", "说话人：pp(晓涵女)", "说话人：tt(云希男)"]

# ---------------- 工具函数 ----------------

def load_config():
    if CONFIG_PATH.exists():
        try:
            return json.loads(CONFIG_PATH.read_text(encoding="utf-8"))
        except Exception:
            pass
    return {"api": "https://api.deepseek.com/v1", "key": "", "model": "deepseek-chat",
            "voice": 0, "speed": "+0%", "proxy": "", "sovits_url": "http://127.0.0.1:9880", "sovits_ref": r"D:\meng-yun-ai\voice_ref\参考音频.wav", "sovits_prompt": "您好我是这段录音的朗读者今天的天气不错光线柔和很适合安安静静的读几段文字"}

def save_config(cfg):
    CONFIG_PATH.write_text(json.dumps(cfg, ensure_ascii=False, indent=2), encoding="utf-8")

def detect_proxy():
    """先读系统代理, 再探测常见代理端口(ClashVerge 7897 / Clash 7890 / v2ray 10809)"""
    try:
        import winreg
        key = winreg.OpenKey(winreg.HKEY_CURRENT_USER,
            r"Software\Microsoft\Windows\CurrentVersion\Internet Settings")
        if winreg.QueryValueEx(key, "ProxyEnable")[0]:
            server = winreg.QueryValueEx(key, "ProxyServer")[0]
            if server.startswith("http=") or server.startswith("socks="):
                server = server.split(";")[0].split("=", 1)[-1]
            if server:
                return "http://" + server
    except Exception:
        pass
    for port in (7897, 7890, 10809):
        s = socket.socket()
        s.settimeout(0.4)
        try:
            s.connect(("127.0.0.1", port))
            s.close()
            return f"http://127.0.0.1:{port}"
        except OSError:
            pass
    return ""

def ai_chat(prompt, cfg):
    """大模型接口调用; 支持 OpenAI兼容(chat/completions) 与 Kimi coding(Responses) 两种协议; 未配置key返回None"""
    if not cfg.get("key"):
        return None
    try:
        if cfg.get("wire") == "responses":
            # Kimi coding 等 Responses API 协议
            url = cfg["api"].rstrip("/") + "/responses"
            body = json.dumps({"model": cfg.get("model", "kimi-for-coding-highspeed"),
                               "input": prompt}).encode("utf-8")
            req = urllib.request.Request(url, data=body, headers={
                "Content-Type": "application/json", "Authorization": "Bearer " + cfg["key"]})
            with urllib.request.urlopen(req, timeout=60) as r:
                data = json.loads(r.read().decode("utf-8"))
            out = [c["text"] for o in data.get("output", [])
                   for c in o.get("content", []) if c.get("type") == "output_text"]
            return "".join(out).strip() or None
        # 默认: OpenAI 兼容 chat/completions
        url = cfg["api"].rstrip("/") + "/chat/completions"
        body = json.dumps({"model": cfg.get("model", "deepseek-chat"),
                           "messages": [{"role": "user", "content": prompt}],
                           "temperature": 0.7}).encode("utf-8")
        req = urllib.request.Request(url, data=body, headers={
            "Content-Type": "application/json", "Authorization": "Bearer " + cfg["key"]})
        with urllib.request.urlopen(req, timeout=30) as r:
            data = json.loads(r.read().decode("utf-8"))
        return data["choices"][0]["message"]["content"].strip()
    except Exception as e:
        print("[AI] 调用失败:", e)
        return None

def tts_save(text, voice_idx, speed, proxy, path):
    """edge-tts 合成(独立线程里跑)"""
    import edge_tts
    voice = VOICES[voice_idx % len(VOICES)]
    rate = speed if speed else "+0%"
    kw = {"rate": rate}
    if proxy:
        kw["proxy"] = proxy
    tts = edge_tts.Communicate(text, voice, **kw)
    asyncio.run(tts.save(str(path)))

SOVITS_LOCK = threading.Lock()


def sovits_save(text, cfg, path):
    """调用本地 GPT-SoVITS 服务, 用克隆音色合成"""
    params = {
        "text": text, "text_lang": "zh",
        "ref_audio_path": cfg["sovits_ref"], "prompt_text": cfg["sovits_prompt"],
        "prompt_lang": "zh", "media_type": "wav",
        "top_k": 15, "top_p": 1, "temperature": 1,
    }
    url = cfg["sovits_url"] + "/tts?" + urllib.parse.urlencode(params)
    req = urllib.request.Request(url, headers={"Authorization": "Bearer 123456"})
    with urllib.request.urlopen(req, timeout=180) as r:
        data = r.read()
    if not data.startswith(b"RIFF"):
        raise RuntimeError("克隆合成失败: " + data[:200].decode("utf-8", "ignore"))
    Path(path).write_bytes(data)

# ---------------- 主窗口 ----------------

class MainWindow(QMainWindow):
    def __init__(self):
        super().__init__()
        self.cfg = load_config()
        if not self.cfg.get("proxy"):
            self.cfg["proxy"] = detect_proxy()

        loader = QUiLoader()
        self.ui = loader.load(str(BASE / "UI" / "Menyun.ui"), self)

        self.ui.setWindowTitle("梦云AI 修复复刻版 v1.0")
        u = self.ui

        # 状态
        self.running = False
        self.paused = False
        self.hs_queue = []     # 话术队列 [(文本, 来源)]
        self.msg_queue = []    # 弹幕队列 [(用户, 类型, 内容)]
        self.play_queue = []   # 播放队列 [(文本, 音频路径)]
        self.player_busy = False
        self.finished_audio = []  # TTS线程完成回传 [(文本,路径)]
        self.lock = threading.Lock()

        # 播放器
        self.player = QMediaPlayer(self)
        self.audio_out = QAudioOutput(self)
        self.player.setAudioOutput(self.audio_out)
        self.player.playbackStateChanged.connect(self.on_play_state)

        # ---- 话术 tab ----
        u.hs_list.setColumnCount(2)
        u.hs_list.setHorizontalHeaderLabels(["文件名称", "简要内容"])
        u.hs_list.setEditTriggers(QAbstractItemView.NoEditTriggers)
        u.hs_list.itemClicked.connect(self.hs_show)
        u.hs_save.clicked.connect(self.hs_save_file)
        u.hs_cb.clicked.connect(self.hs_load)
        u.hs_clear.clicked.connect(lambda: u.hs_text.clear())
        u.hs_add_bd.clicked.connect(self.hs_add_bd)
        u.hs_chatgp.clicked.connect(self.hs_rewrite)

        # ---- AI话术 tab ----
        u.AI_hs_cn.clicked.connect(self.ai_gen_hs)
        u.AI_qa_cn.clicked.connect(self.ai_qa_answer)
        u.ai_api_url_cn.clicked.connect(self.save_api_setting)
        u.ape_yc_edit.setPlainText(self.cfg.get("api", ""))
        u.ape_2d_edit.setPlainText(self.cfg.get("key", ""))
        u.ape_yc_edit.setPlaceholderText("API地址, 如 https://api.deepseek.com/v1")
        u.ape_2d_edit.setPlaceholderText("API Key (OpenAI兼容)")
        u.Api_get_1.setChecked(True)
        # 把模型名放在 AI问答页的 api 输入框
        u.chatGML_api_edit.setText(self.cfg.get("model", "deepseek-chat"))
        u.chatGML_api_edit.setPlaceholderText("模型名, 如 deepseek-chat")
        u.chatGML_api_cn.setText("保存模型名")
        u.chatGML_api_cn.clicked.connect(self.save_model)
        u.chatGML_answer_cn.clicked.connect(self.ai_qa_answer2)
        u.anchor_name_cn.clicked.connect(self.save_anchor)

        # ---- 音色 tab ----
        for i, name in enumerate(VOICE_NAMES):
            getattr(u, f"ys_{i+1}").setText(name)
        eval(f"u.ys_{self.cfg.get('voice',0)+1}").setChecked(True)
        for i in range(1, 5):
            getattr(u, f"ys_spk_{i}").clicked.connect(lambda _, i=i: self.voice_test(i - 1))
        # --- 克隆音色(音色5): GPT-SoVITS, 绝对定位放在ys_4下方 ---
        u.ys_5 = QRadioButton(u.tab_2); u.ys_5.setGeometry(640, 625, 115, 19); u.ys_5.setText("音色5")
        u.ys_spk_5 = QPushButton(u.tab_2); u.ys_spk_5.setGeometry(740, 615, 161, 31); u.ys_spk_5.setText("克隆音色(我的声音)")
        u.ys_spk_5.clicked.connect(lambda: self.voice_test(4))
        u.audio_v_edit.setText(self.cfg.get("speed", "+0%"))
        u.audio_api_add.setPlaceholderText("代理地址(可空), 如 http://127.0.0.1:7890")
        u.audio_api_add.setText(self.cfg.get("proxy", ""))
        u.audio_api.clicked.connect(self.save_voice_setting)

        # ---- 弹幕 tab ----
        u.dm_msg_True.setChecked(True); u.dm_dz_True.setChecked(True)
        u.dm_jrzbj_True.setChecked(True); u.dm_gz_True.setChecked(True); u.dm_lw_True.setChecked(True)
        u.dy_start_cn.clicked.connect(self.start_danmu)
        QShortcut(QKeySequence("Ctrl+D"), u, activated=self.start_danmu)

        # ---- 问答 tab ----
        u.qa_q_list.setColumnCount(1); u.qa_q_list.setHorizontalHeaderLabels(["问题"])
        u.qa_a_list.setColumnCount(1); u.qa_a_list.setHorizontalHeaderLabels(["回答"])
        u.qa_q_list.setEditTriggers(QAbstractItemView.NoEditTriggers)
        u.qa_a_list.setEditTriggers(QAbstractItemView.NoEditTriggers)
        u.qa_q_list.itemClicked.connect(self.qa_show_answers)
        u.qa_q_add_cn.clicked.connect(self.qa_add_q)
        u.qa_q_del_cn.clicked.connect(self.qa_del_q)
        u.qa_a_add_cn.clicked.connect(self.qa_add_a)
        u.qa_a_del_cn.clicked.connect(self.qa_del_a)
        u.qa_q_save_cn.clicked.connect(self.qa_save_all)
        u.qa_a_save_cn.clicked.connect(self.qa_save_all)
        self.qa_data = self.qa_load()
        self.qa_refresh()

        # ---- 直播 tab ----
        u.zb_hs_list.setColumnCount(1); u.zb_hs_list.setHorizontalHeaderLabels(["转化后话术"])
        u.zb_msg_list.setColumnCount(1); u.zb_msg_list.setHorizontalHeaderLabels(["弹幕消息"])
        u.zb_play_list.setColumnCount(1); u.zb_play_list.setHorizontalHeaderLabels(["播放音频"])
        for t in (u.zb_hs_list, u.zb_msg_list, u.zb_play_list):
            t.setEditTriggers(QAbstractItemView.NoEditTriggers)
        u.start_play.clicked.connect(self.zb_start)
        u.pause_play.clicked.connect(lambda: self.zb_set_paused(True))
        u.resume_play.clicked.connect(lambda: self.zb_set_paused(False))
        u.stop_play.clicked.connect(self.zb_stop)
        u.zb_hs_wav_clear.clicked.connect(lambda: self.zb_clear(0))
        u.zb_msg_wav_clear.clicked.connect(lambda: self.zb_clear(1))
        u.zb_play_wav_clear.clicked.connect(lambda: self.zb_clear(2))
        u.clear_all.clicked.connect(self.zb_clear_all)
        u.play_v_time.setText("10")
        u.hs_convert_1.setChecked(True)
        u.Interface_v_edit.setText("50")
        u.line_user.setText("修复复刻版: 弹幕入口 Ctrl+D 模拟推送")

        # 主循环定时器
        self.tick_timer = QTimer(self)
        self.tick_timer.setInterval(500)
        self.tick_timer.timeout.connect(self.on_tick)
        self.tick_timer.start()

        # 初始加载
        self.hs_load()

    # ---------------- 话术 ----------------
    def hs_files(self):
        d = DATA / "copywriting"
        d.mkdir(parents=True, exist_ok=True)
        return sorted(d.glob("*.txt"))

    def hs_load(self):
        u = self.ui
        u.hs_list.setRowCount(0)
        for f in self.hs_files():
            brief = f.read_text(encoding="utf-8", errors="ignore")[:30].replace("\n", " ")
            r = u.hs_list.rowCount(); u.hs_list.insertRow(r)
            u.hs_list.setItem(r, 0, QTableWidgetItem(f.name))
            u.hs_list.setItem(r, 1, QTableWidgetItem(brief))
        self.status("话术库已加载 %d 条" % u.hs_list.rowCount())

    def hs_show(self, item):
        name = self.ui.hs_list.item(item.row(), 0).text()
        p = DATA / "copywriting" / name
        if p.exists():
            self.ui.hs_text.setPlainText(p.read_text(encoding="utf-8", errors="ignore"))

    def hs_save_file(self):
        name = "自定义话术_%d.txt" % int(time.time())
        p = DATA / "copywriting" / name
        p.write_text(self.ui.hs_text.toPlainText(), encoding="utf-8")
        self.hs_load(); self.status("已保存 " + name)

    def hs_add_bd(self):
        text = self.ui.hs_text.toPlainText()
        self.ui.hs_text.setPlainText(text + "\n喜欢的宝宝赶紧拍,今天下单还送福利,3号链接库存不多了!")

    def hs_rewrite(self):
        text = self.ui.hs_text.toPlainText()
        if not text.strip():
            self.status("话术内容为空"); return
        ans = ai_chat("请把下面的直播带货话术换个说法,意思不变,更有感染力,直接输出新话术:\n" + text, self.cfg)
        if ans:
            self.ui.hs_text.setPlainText(ans)
            self.status("AI 话术改写完成")
        else:
            self.status("AI 未配置,改写失败(请先在AI话术页填API)")

    # ---------------- AI ----------------
    def save_api_setting(self):
        self.cfg["api"] = self.ui.ape_yc_edit.toPlainText().strip()
        self.cfg["key"] = self.ui.ape_2d_edit.toPlainText().strip()
        save_config(self.cfg); self.status("API 设置已保存")

    def save_model(self):
        self.cfg["model"] = self.ui.chatGML_api_edit.text().strip() or "deepseek-chat"
        save_config(self.cfg); self.status("模型名已保存: " + self.cfg["model"])

    def save_anchor(self):
        (BASE / "db" / "anchor_name.txt").write_text(self.ui.anchor_name_edit.text(), encoding="utf-8")
        self.status("主播名已保存")

    def ai_gen_hs(self):
        u = self.ui
        prompt = (f"你是抖音带货主播,请为商品写一段30秒口播话术,要求口语化、有促单感,直接输出口播内容。\n"
                  f"商品名称:{u.AI_spmc_hs_edit.toPlainText()}\n原价:{u.AI_yj_hs_edit.toPlainText()}\n"
                  f"现价:{u.AI_xj_hs_edit.toPlainText()}\n规格:{u.AI_gg_hs_edit.toPlainText()}\n"
                  f"特点:{u.AI_td_hs_edit.toPlainText()}")
        ans = ai_chat(prompt, self.cfg)
        if not ans:
            ans = (f"宝宝们看过来!{u.AI_spmc_hs_edit.toPlainText()}今天做活动,"
                   f"原价{u.AI_yj_hs_edit.toPlainText()}现在只要{u.AI_xj_hs_edit.toPlainText()}!"
                   f"{u.AI_td_hs_edit.toPlainText()}喜欢的赶紧点3号链接,能拍就能送!")
        u.AI_answer_edit.setPlainText(ans)

    def ai_qa_answer(self):
        q = self.ui.AI_question_edit.toPlainText().strip()
        if not q: return
        ans = ai_chat("你是抖音带货主播,用一句话(30字内)口语化回答弹幕,直接输出回答:\n" + q, self.cfg)
        if not ans:
            ans = "感谢宝宝的问题,这个拍3号链接就对了,能拍我们就能送!"
        self.ui.AI_answer_edit.setPlainText(ans)

    def ai_qa_answer2(self):
        q = self.ui.ChatGML_question_edit_2.toPlainText().strip()
        if not q: return
        ans = ai_chat("你是抖音带货主播,用一句话(30字内)口语化回答弹幕,直接输出回答:\n" + q, self.cfg)
        if not ans:
            ans = "感谢宝宝的问题,详情点3号链接看,能拍就能送!"
        self.ui.ChatGML_answer_edit.setPlainText(ans)

    # ---------------- 音色 ----------------
    def voice_idx(self):
        # 克隆音色(音色5)优先: 代码setChecked不会互斥, 避免多选时错用edge音色
        w5 = getattr(self.ui, "ys_5", None)
        if w5 is not None and w5.isChecked():
            return 4
        for i in range(1, 5):
            w = getattr(self.ui, f"ys_{i}", None)
            if w is not None and w.isChecked():
                return i - 1
        return 0

    def voice_test(self, idx):
        text = self.ui.ys_text.toPlainText().strip() or "大家好,欢迎来到直播间,今天福利多多!"
        self.tts_async(text, idx, self.ui.audio_v_edit.text().strip() or "+0%")
        self.status(f"试听音色{idx+1}合成中...")

    def save_voice_setting(self):
        self.cfg["voice"] = self.voice_idx()
        self.cfg["speed"] = self.ui.audio_v_edit.text().strip() or "+0%"
        self.cfg["proxy"] = self.ui.audio_api_add.text().strip()
        save_config(self.cfg); self.status("音色设置已保存")

    # ---------------- 弹幕 ----------------
    def start_danmu(self):
        user, ok = QInputDialog.getText(self, "模拟弹幕", "观众昵称:")
        if not ok or not user: return
        content, ok = QInputDialog.getText(self, "模拟弹幕", "弹幕内容:")
        if not ok or not content: return
        self.push_danmu(user, "comment", content)

    def push_danmu(self, user, dtype, content):
        with self.lock:
            self.msg_queue.append((user, dtype, content))
        self.ui.zb_msg_list.insertRow(0)
        self.ui.zb_msg_list.setItem(0, 0, QTableWidgetItem(f"[{user}] {content}"))
        self.status(f"收到弹幕: {user}: {content}")

    # ---------------- 问答库 ----------------
    def qa_load(self):
        if QA_JSON.exists():
            try:
                return json.loads(QA_JSON.read_text(encoding="utf-8"))
            except Exception:
                pass
        # 兼容原版 本地问答库.txt 奇数行问题/偶数行回答
        data = {}
        legacy = DATA / "本地问答库.txt"
        if legacy.exists():
            lines = [l.strip() for l in legacy.read_text(encoding="utf-8", errors="ignore").splitlines() if l.strip()]
            for i in range(0, len(lines) - 1, 2):
                data.setdefault(lines[i], []).append(lines[i + 1])
        return data

    def qa_save(self):
        QA_JSON.write_text(json.dumps(self.qa_data, ensure_ascii=False, indent=2), encoding="utf-8")

    def qa_refresh(self):
        u = self.ui
        u.qa_q_list.setRowCount(0)
        for q in self.qa_data:
            r = u.qa_q_list.rowCount(); u.qa_q_list.insertRow(r)
            u.qa_q_list.setItem(r, 0, QTableWidgetItem(q))
        u.qa_a_list.setRowCount(0)

    def qa_show_answers(self, item):
        q = item.text()
        u = self.ui
        u.qa_a_list.setRowCount(0)
        for a in self.qa_data.get(q, []):
            r = u.qa_a_list.rowCount(); u.qa_a_list.insertRow(r)
            u.qa_a_list.setItem(r, 0, QTableWidgetItem(a))

    def qa_add_q(self):
        q = self.ui.qa_q_edit.toPlainText().strip()
        if q and q not in self.qa_data:
            self.qa_data[q] = []
            self.qa_refresh(); self.qa_save()

    def qa_del_q(self):
        r = self.ui.qa_q_list.currentRow()
        if r >= 0:
            q = self.ui.qa_q_list.item(r, 0).text()
            self.qa_data.pop(q, None)
            self.qa_refresh(); self.qa_save()

    def qa_add_a(self):
        r = self.ui.qa_q_list.currentRow()
        if r < 0: self.status("先选一个问题"); return
        q = self.ui.qa_q_list.item(r, 0).text()
        a = self.ui.qa_a_edit.toPlainText().strip()
        if a:
            self.qa_data[q].append(a); self.qa_show_answers(self.ui.qa_q_list.item(r, 0)); self.qa_save()

    def qa_del_a(self):
        qr = self.ui.qa_q_list.currentRow(); ar = self.ui.qa_a_list.currentRow()
        if qr >= 0 and ar >= 0:
            q = self.ui.qa_q_list.item(qr, 0).text()
            if ar < len(self.qa_data.get(q, [])):
                self.qa_data[q].pop(ar)
                self.qa_show_answers(self.ui.qa_q_list.item(qr, 0)); self.qa_save()

    def qa_save_all(self):
        self.qa_save(); self.status("问答库已保存")

    def qa_match(self, content):
        for q, answers in self.qa_data.items():
            if q and q in content and answers:
                return random.choice(answers)
        return None

    # ---------------- 直播 ----------------
    def zb_start(self):
        u = self.ui
        if self.running:
            self.status("直播已在运行"); return
        self.running, self.paused = True, False
        # 话术入队: 当前话术库所有文件内容
        self.hs_queue.clear()
        for f in self.hs_files():
            text = f.read_text(encoding="utf-8", errors="ignore").strip()
            if text:
                self.hs_queue.append((text, f.name))
        if not self.hs_queue:
            self.hs_queue.append(("欢迎来到直播间,今天全场福利,3号链接汉堡约很好吃,能拍就能送!", "默认话术"))
        self.status("直播已开始,话术%d条入队" % len(self.hs_queue))

    def zb_stop(self):
        self.running, self.paused = False, False
        self.status("直播已停止")

    def zb_set_paused(self, p):
        if self.running:
            self.paused = p
            self.status("已暂停" if p else "已恢复")

    def zb_clear(self, which):
        [self.hs_queue.clear, self.msg_queue.clear, self.play_queue.clear][which]()
        [self.ui.zb_hs_list.setRowCount, self.ui.zb_msg_list.setRowCount,
         self.ui.zb_play_list.setRowCount][which](0)

    def zb_clear_all(self):
        for q in (self.hs_queue, self.msg_queue, self.play_queue):
            q.clear()
        for t in (self.ui.zb_hs_list, self.ui.zb_msg_list, self.ui.zb_play_list):
            t.setRowCount(0)
        self.status("队列已清空")

    def on_tick(self):
        # 1) TTS完成的音频入播放队列
        with self.lock:
            done, self.finished_audio = self.finished_audio, []
        for text, path in done:
            self.play_queue.append((text, path))
            r = self.ui.zb_play_list.rowCount(); self.ui.zb_play_list.insertRow(r)
            self.ui.zb_play_list.setItem(r, 0, QTableWidgetItem(text[:40]))
        # 2) 播放
        if self.running and not self.paused and not self.player_busy and self.play_queue:
            text, path = self.play_queue.pop(0)
            self.ui.zb_play_list.removeRow(0)
            self.play(path)
        # 3) 生成: 弹幕优先, 其次话术
        if self.running and not self.paused:
            with self.lock:
                has_msg = bool(self.msg_queue)
            if has_msg and len(self.play_queue) < 2:
                self.process_msg()
            elif self.hs_queue and len(self.play_queue) < 2:
                self.process_hs()

    def process_msg(self):
        with self.lock:
            if not self.msg_queue: return
            user, dtype, content = self.msg_queue.pop(0)
        self.ui.zb_msg_list.removeRow(self.ui.zb_msg_list.rowCount() - 1)
        # 答谢逻辑
        reply = None
        if dtype == "gift":
            reply = f"感谢{user}送的礼物,老板大气!"
        elif dtype == "follow":
            reply = f"感谢{user}的关注,欢迎来到直播间!"
        elif dtype == "enter":
            reply = f"欢迎{user}进入直播间!"
        if reply is None:
            reply = self.qa_match(content)
        if reply is None:
            reply = ai_chat(f"你是抖音带货主播,观众{user}说:{content}。用一句话(30字内)口语化回应,直接输出:",
                            self.cfg)
        if not reply:
            reply = f"感谢{user}的留言,喜欢的宝宝点3号链接,能拍就能送!"
        self.ui.zb_hs_list.insertRow(0)
        self.ui.zb_hs_list.setItem(0, 0, QTableWidgetItem(f"[回复{user}] {reply}"))
        self.tts_async(reply, self.voice_idx(), self.ui.audio_v_edit.text().strip() or "+0%")

    def process_hs(self):
        text, src = self.hs_queue.pop(0)
        mode = 1 if self.ui.hs_convert_1.isChecked() else (2 if self.ui.hs_convert_2.isChecked() else 3)
        if mode == 2:
            new = ai_chat("换一种说法改写以下直播话术,意思不变,直接输出:\n" + text, self.cfg)
            if new: text = new
        elif mode == 3:
            text = random.choice(self.hs_queue)[0] if self.hs_queue else text
        self.ui.zb_hs_list.insertRow(0)
        self.ui.zb_hs_list.setItem(0, 0, QTableWidgetItem(f"[{src}] {text[:50]}"))
        self.tts_async(text[:200], self.voice_idx(), self.ui.audio_v_edit.text().strip() or "+0%")
        # 循环播放
        self.hs_queue.append((text, src))

    def ensure_sovits_server(self):
        """克隆语音服务未启动则自动拉起, 等待就绪"""
        if getattr(self, "_sovits_ready", False):
            return True
        host_port = self.cfg["sovits_url"].split("//")[-1]
        host, port = host_port.split(":")
        s = socket.socket(); s.settimeout(1)
        try:
            s.connect((host, int(port))); s.close()
            self._sovits_ready = True
            return True
        except OSError:
            s.close()
        if getattr(self, "_sovits_starting", False):
            return False
        self._sovits_starting = True
        self.status("克隆语音服务未启动, 正在自动拉起(首次加载约1分钟)...")
        exe = r"D:\GPT-SoVITS\venv\Scripts\python.exe"
        subprocess.Popen([exe, "api_v2.py", "-a", host, "-p", port],
                         cwd=r"D:\GPT-SoVITS",
                         creationflags=getattr(subprocess, "CREATE_NO_WINDOW", 0))
        for _ in range(180):
            time.sleep(1)
            s = socket.socket(); s.settimeout(1)
            try:
                s.connect((host, int(port))); s.close()
                self._sovits_ready = True
                self.status("克隆语音服务已就绪")
                return True
            except OSError:
                s.close()
        self.status("克隆语音服务启动超时")
        return False

    def tts_async(self, text, voice_idx, speed):
        is_clone = (voice_idx == 4)
        if is_clone:
            path = OUT_AUDIO / f"clone_{int(time.time()*1000)}_{random.randint(100,999)}.wav"
        else:
            proxy = self.ui.audio_api_add.text().strip() or self.cfg.get("proxy", "")
            path = OUT_AUDIO / f"tts_{int(time.time()*1000)}_{random.randint(100,999)}.mp3"
        def work():
            try:
                if is_clone:
                    if not self.ensure_sovits_server():
                        print("[TTS] 克隆服务未就绪, 跳过"); return
                    with SOVITS_LOCK:
                        sovits_save(text, self.cfg, path)
                else:
                    tts_save(text, voice_idx, speed, proxy, path)
                with self.lock:
                    self.finished_audio.append((text, path))
            except Exception as e:
                print("[TTS] 失败:", e)
        threading.Thread(target=work, daemon=True).start()

    def play(self, path):
        try:
            self.player.setSource(QUrl.fromLocalFile(str(path)))
            self.player.play()
            self.player_busy = True
        except Exception as e:
            print("[播放] 失败:", e)
            self.player_busy = False

    def on_play_state(self, state):
        if state == QMediaPlayer.StoppedState:
            self.player_busy = False

    def status(self, msg):
        self.ui.statusBar().showMessage(msg)
        print("[状态]", msg)


# ---------------- 自检 ----------------

def selftest(win, app):
    """自动跑一遍: 加载话术->开始直播->推模拟弹幕->等TTS->截图->停止"""
    out = Path(r"C:\Users\Administrator\Documents\Codex\2026-12-23\https-github-com-meng-yun-ai\work")
    win.hs_load()
    # 填一条AI话术(无key也能用模板)
    win.ui.AI_spmc_hs_edit.setPlainText("汉堡套餐")
    win.ui.AI_yj_hs_edit.setPlainText("59")
    win.ui.AI_xj_hs_edit.setPlainText("39.9")
    win.ui.AI_td_hs_edit.setPlainText("双层牛肉堡+可乐")
    win.ai_gen_hs()
    # 加问答
    win.qa_data["3号链接"] = ["3号链接里有一个汉堡约,很好吃的"]
    win.qa_save(); win.qa_refresh()
    win.ui.ys_5.setChecked(True)  # 自检用克隆音色
    win.zb_start()
    QTimer.singleShot(2500, lambda: win.push_danmu("小明同学", "comment", "3号链接有什么?"))
    QTimer.singleShot(5000, lambda: win.push_danmu("榜一姐", "gift", "小心心"))
    QTimer.singleShot(6000, lambda: win.ui.tabWidget.setCurrentIndex(6))
    QTimer.singleShot(8000, lambda: win.ui.grab().save(str(out / "rebuild_running.png")))
    QTimer.singleShot(12000, lambda: win.ui.grab().save(str(out / "rebuild_running2.png")))
    QTimer.singleShot(15000, lambda: (win.zb_stop(),
        print("自检结果 播放队列剩余:", len(win.play_queue),
              "TTS完成:", len(win.finished_audio)),
        win.grab().save(str(out / "rebuild_final.png")),
        app.quit()))


if __name__ == "__main__":
    app = QApplication(sys.argv)
    win = MainWindow()
    win.ui.resize(1215, 824)
    win.ui.show()
    if "--selftest" in sys.argv:
        selftest(win, app)
    sys.exit(app.exec())












