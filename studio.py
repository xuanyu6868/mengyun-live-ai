"""梦云 AI 直播工作台 — widgets and page composition."""

from PySide6.QtCore import QSize, Qt
from PySide6.QtWidgets import (
    QButtonGroup,
    QComboBox,
    QDialog,
    QDoubleSpinBox,
    QFrame,
    QLineEdit,
    QRadioButton,
    QScrollArea,
    QSizePolicy,
    QSpinBox,
    QStackedWidget,
    QToolButton,
    QWidget,
)

from live_speech import STYLES
from studio_widgets import (
    BLUE,
    INK,
    MUTED,
    Entries,
    Queue,
    Switch,
    WaveBanner,
    button,
    card,
    divider,
    editor,
    field,
    form,
    heading,
    icon,
    label,
    layout,
    note,
    put,
    row,
    symbol,
)
from voice_library import BUILTINS

VOICE_LABELS = [*BUILTINS, "我的声音"]
EVENTS = {
    "comment": "评论",
    "like": "点赞",
    "enter": "进入直播间",
    "follow": "关注",
    "gift": "礼物",
}


def combo(items, index=0):
    box = QComboBox()
    box.addItems(items)
    box.setCurrentIndex(index)
    box.setFixedHeight(38)
    return box


def seconds(value):
    w = QDoubleSpinBox()
    w.setDecimals(1)
    w.setRange(0, 3600)
    w.setSingleStep(0.5)
    w.setValue(value)
    w.setSuffix(" 秒")
    w.setFixedSize(118, 36)
    return w


def settings_dialog(parent, title):
    d = QDialog(parent)
    d.setWindowTitle(title)
    d.setMinimumWidth(440)
    l = layout(d, margin=24)
    l.addWidget(label(title, 19, INK, True))
    return d, l


def confirm_row(d, title="确定"):
    cancel = button("取消")
    cancel.clicked.connect(d.reject)
    ok = button(title, None, "primary")
    ok.clicked.connect(d.accept)
    ok.setDefault(True)
    return row(None, cancel, ok)


class Studio(QWidget):
    def __init__(self, cfg):
        super().__init__()
        self.setObjectName("canvas")
        shell = layout(self, True, gap=0)
        self.side = QFrame()
        self.side.setObjectName("side")
        self.side.setFixedWidth(196)
        nav = layout(self.side, margin=(15, 26, 15, 18), gap=6)
        logo = symbol("wave", "white", 24, BLUE, 38)
        put(nav, row(3, logo, label("梦云 AI", 21, INK, True), None, gap=10), 14)
        self.stack = QStackedWidget()
        self.nav = []
        pages = [
            ("工作台", "直播控制台", "live", self.live),
            ("内容制作", "话术库", "doc", self.library),
            ("", "AI 写话术", "spark", self.generate),
            ("", "音色工坊", "wave", self.voice),
            ("观众互动", "弹幕管理", "chat", self.messages),
            ("", "问答库", "book", self.knowledge),
            ("", "AI 问答", "bot", self.assistant),
        ]
        for i, (group, name, key, build) in enumerate(pages):
            if group:
                nav.addSpacing(8)
                nav.addWidget(row(3, label(group, 12, "#818da3"), None))
            b = QToolButton()
            b.setObjectName("nav")
            b.setText("  " + name)
            b.setIconSize(QSize(19, 19))
            b.setToolButtonStyle(Qt.ToolButtonTextBesideIcon)
            b.setCheckable(True)
            b.setCursor(Qt.PointingHandCursor)
            b.setFixedHeight(45)
            b.setSizePolicy(QSizePolicy.Expanding, QSizePolicy.Fixed)
            b.clicked.connect(lambda _, n=i: self.go(n))
            self.nav.append((b, key))
            nav.addWidget(b)
            page = QWidget()
            page.setObjectName("canvas")
            self.body = layout(page, margin=(26, 23, 26, 0), gap=18)
            self.title = label(name, 25, INK, True)
            build(cfg)
            scroll = QScrollArea()
            scroll.setWidgetResizable(True)
            scroll.setWidget(page)
            self.stack.addWidget(scroll)
        self.settings = button(" 模型设置", "gear", "ghost")
        self.user = label("我的直播间", 14, INK, True)
        self.user.setSizePolicy(QSizePolicy.Ignored, QSizePolicy.Preferred)
        self.model = label("", 12, MUTED)
        self.model.setSizePolicy(QSizePolicy.Ignored, QSizePolicy.Preferred)
        info = QWidget()
        put(layout(info, gap=1), self.user, self.model)
        put(
            nav,
            None,
            self.settings,
            6,
            divider(),
            9,
            row(0, symbol("mic", BLUE, 19, "#ecefff", 36), (info, 1), gap=8),
        )
        main = QWidget()
        inner = layout(main, gap=0)
        inner.addWidget(self.stack, 1)
        self.feedback = label("工作台就绪", 12, MUTED)
        self.feedback.setSizePolicy(QSizePolicy.Ignored, QSizePolicy.Preferred)
        self.indicator = label("●  未开播", 12, MUTED)
        bottom = row(17, (self.feedback, 1), self.indicator, 17)
        self.bottom = bottom
        bottom.setFixedHeight(42)
        put(inner, bottom)
        put(shell, self.side, (main, 1))
        self.go(0)

    def resizeEvent(self, event):
        super().resizeEvent(event)
        self.bottom.setFixedHeight(30 if self.height() <= 650 else 42)
        self.side.setFixedWidth(166 if self.width() < 1080 else 196)
        for i in range(self.stack.count()):
            body = self.stack.widget(i).widget().layout()
            edge = 15 if self.width() < 1080 else 26
            body.setContentsMargins(edge, edge - 3, edge, 0)
            body.setSpacing(12 if self.height() < 740 else 18)

    def go(self, n):
        self.stack.setCurrentIndex(n)
        for i, (b, key) in enumerate(self.nav):
            b.setChecked(n == i)
            b.setIcon(icon(key, BLUE if n == i else MUTED, 19))

    def header(self, *actions):
        top = row(self.title, None, *actions)
        top.setFixedHeight(40)
        self.body.addWidget(top)

    def columns(self, a, b, ratio=(4, 6)):
        self.body.addWidget(row((a, ratio[0]), (b, ratio[1]), gap=18), 1)

    def live(self, cfg):
        self.simulate = button(" 模拟弹幕", "chat", tip="模拟弹幕  Ctrl+D")
        self.reset = button(" 清空队列", "trash")
        self.header(self.reset, self.simulate)
        banner = WaveBanner()
        banner.setFixedHeight(158)
        line = layout(banner, True, (30, 18, 32, 18))
        stats = QWidget()
        sl = layout(stats, gap=3)
        self.badge = label("●  未开播", 13, "#e4e8ff", True)
        self.clock = label("00:00:00", 39, "white", True)
        self.now = label("等待开始直播", 13, "#d7dfff")
        self.now.setSizePolicy(QSizePolicy.Ignored, QSizePolicy.Preferred)
        put(sl, None, row(self.badge, None), self.clock, self.now, None)
        self.start = button(" 开始直播", "play", "light", h=46)
        self.pause = button(" 暂停", "pause", "light", h=44)
        self.resume = button(" 继续", "play", "light", h=44)
        self.stop = button(" 停止", "stop", "danger", h=44)
        put(line, (stats, 3), None, self.start, self.pause, self.resume, self.stop)
        strip, st = card((18, 12, 18, 12))
        self.mode = combo(["顺序播放", "AI 改写", "随机抽取"], cfg.get("mode", 0))
        self.voice_link = button(" 选择音色", "wave", "link")
        self.interval = seconds(cfg.get("interval", 1))
        put(
            st,
            row(
                symbol("list"),
                label("播报模式"),
                self.mode,
                None,
                label("直播音色"),
                self.voice_link,
                None,
                symbol("clock"),
                label("播放间隔"),
                self.interval,
            ),
        )
        self.queues = [
            Queue(
                "话术队列", "doc", BLUE, "#edf0ff", "暂无话术", "在话术库中添加口播内容"
            ),
            Queue(
                "弹幕队列",
                "chat",
                "#078c81",
                "#e4f8f4",
                "暂无弹幕",
                "按 Ctrl+D 模拟一条弹幕",
            ),
            Queue(
                "播放队列",
                "wave",
                "#9654d9",
                "#f3ebff",
                "暂无待播音频",
                "合成后的语音将在这里排队",
            ),
        ]
        self.add_script = button(" 管理话术", "doc", "link", h=32)
        self.add_script.clicked.connect(lambda: self.go(1))
        self.queues[0].layout().addWidget(self.add_script)
        put(self.body, banner, strip, (row(*[(q, 1) for q in self.queues], gap=15), 1))

    def library(self, cfg):
        self.new_script = button(" 新建话术", "plus", "primary")
        self.reload = button(" 重新加载", "reload")
        self.header(self.reload, self.new_script)
        a, l = card(17)
        self.file_count = label("", 13, MUTED)
        self.search = field("搜索文件名或内容")
        self.search.addAction(icon("search"), QLineEdit.LeadingPosition)
        self.files = Entries("话术文件")
        put(
            l,
            heading("list", "全部话术", self.file_count),
            self.search,
            (self.files, 1),
        )
        b, r = card()
        self.filename = field("输入话术名称")
        self.filename.setToolTip("更改文件名后保存为新话术")
        self.script = editor("在这里输入口播内容，或从左侧选择已有话术。", 160)
        self.words = label("", 13, MUTED)
        self.split = button(" 按句分行", "cut", "ghost")
        self.clear_script = button("清空", None, "ghost")
        self.append = button(" 加促单语", "plus", "ghost")
        self.rewrite = button(" AI 改写", "spark", "link")
        self.save_script = button(" 保存话术", "save", "primary", h=40)
        put(
            r,
            heading("edit", "编辑话术", self.words),
            self.filename,
            row(self.split, self.append, None, self.rewrite),
            (self.script, 1),
            row(self.clear_script, None, self.save_script),
        )
        self.columns(a, b, (36, 64))

    def generate(self, cfg):
        self.model_link = button(" 模型设置", "gear")
        self.header(self.model_link)
        a, l = card(gap=11)
        put(l, heading("box", "商品信息"), divider())
        self.product = field("如，双人汉堡套餐")
        self.price = field("原价")
        self.sale = field("直播价")
        self.spec = field("份量、尺寸或套餐组合")
        self.features = editor("描述口感、使用场景或优惠条件")
        form(l, "商品名称", self.product)
        form(l, "商品价格（元）", row(self.price, self.sale))
        form(l, "规格", self.spec)
        form(l, "商品卖点", self.features, 1)
        self.create = button(" 生成口播话术", "spark", "primary", h=42)
        l.addWidget(self.create)
        b, r = card()
        self.result = editor("生成的口播会显示在这里，可直接编辑。", 130)
        self.copy = button(" 复制", "copy", "ghost")
        self.use = button(" 存为话术草稿", "doc", "link")
        self.prompt = field("输入要求，例如「改成轻松的开场白」")
        self.ask = button(" 发送", "send", "primary")
        self.source = note("")
        put(
            r,
            heading("spark", "口播草稿", self.copy),
            self.source,
            (self.result, 1),
            row(None, self.use),
            divider(),
            row((self.prompt, 1), self.ask),
        )
        self.columns(a, b, (42, 58))

    def voice(self, cfg):
        self.save_voice = button(" 保存音色", "save", "primary")
        self.header(self.save_voice)
        a, l = card(gap=10)
        put(l, heading("mic", "选择音色"), divider())
        self.voices = QButtonGroup(self)
        self.tests = []
        self.voice_rows = []
        for i, name in enumerate(VOICE_LABELS):
            radio = QRadioButton(name)
            radio.setCursor(Qt.PointingHandCursor)
            self.voices.addButton(radio, i)
            btn = button(" 试听", "play", "link", h=34)
            self.tests.append(btn)
            tag = ["女声", "女声", "女声", "男声", "克隆"][i]
            item = row(14, radio, label(tag, 12, MUTED), None, btn, 6, gap=7)
            item.setFixedHeight(57)
            self.voice_rows.append(item)
            l.addWidget(item)
        self.clone_config = button(" 克隆音色设置", "gear")
        put(l, None, self.clone_config)
        b, r = card(18, 10)
        self.sample = editor("输入要试听的文字", 64)
        self.sample.setPlainText("你问的是这款吗？来，咱们一起看看。喜欢哪个颜色？")

        def parameter(title, low, high, value, suffix):
            box = QSpinBox()
            box.setAccessibleName(title)
            box.setRange(low, high)
            box.setSuffix(suffix)
            box.setFixedHeight(36)
            box.setMinimumWidth(92)
            box.setValue(value)
            return box

        try:
            speed = int(str(cfg.get("speed", "+0%")).strip().strip("%"))
        except ValueError:
            speed = 0
        self.speed = parameter("语速", -90, 200, speed, " %")
        self.pitch = parameter("音高", -40, 40, cfg.get("pitch", 0), " Hz")
        self.volume = parameter("播放音量", 0, 100, cfg.get("volume", 85), " %")
        self.inflection = Switch("自然语调")
        self.inflection.setChecked(cfg.get("inflection", True))
        self.voice_hint = note("")
        self.output_device = QComboBox()
        self.output_device.setAccessibleName("播放设备")
        self.output_device.setSizePolicy(QSizePolicy.Ignored, QSizePolicy.Fixed)
        self.output_device.setFixedHeight(38)
        self.proxy = field("可留空，例如 http://127.0.0.1:7890", cfg.get("proxy", ""))
        self.preview = button(" 试听当前音色", "play", "primary", h=36)
        self.reset_voice = button("恢复默认", None, "link", h=30)
        put(
            r,
            heading("wave", "试听文本", self.preview),
            (self.sample, 1),
            divider(),
            heading("gear", "声音调节", self.reset_voice),
            row(label("语速"), (self.speed, 1), 6, label("音高"), (self.pitch, 1)),
            row(
                label("音量"),
                (self.volume, 1),
                None,
                label("自然语调"),
                self.inflection,
            ),
            self.voice_hint,
            divider(),
            row(label("播放设备"), (self.output_device, 1)),
            row(label("语音代理"), (self.proxy, 1)),
            note("用虚拟声卡直播时，直播伴侣只收一路声音，关闭监听和混响。"),
        )
        self.columns(a, b, (41, 59))

    def messages(self, cfg):
        self.header(label("评论优先 · 当前短句播完后接话", 13, MUTED))
        a, l = card()
        put(
            l,
            heading("gear", "互动规则"),
            note("设置每类消息的接收间隔，0 秒表示不限制。"),
            divider(),
        )
        self.rules = {}
        for k, title in EVENTS.items():
            enabled, delay = cfg.get("rules", {}).get(k, [True, 0])
            switch = Switch(title)
            switch.setChecked(enabled)
            duration = seconds(delay)
            duration.setEnabled(enabled)
            switch.toggled.connect(duration.setEnabled)
            self.rules[k] = (switch, duration)
            put(l, row(switch, label(title), None, duration), divider())
        self.save_rules = button(" 保存规则", "save", "primary")
        put(l, None, row(None, self.save_rules))
        b, r = card()
        self.viewer = field("观众昵称", "小云")
        self.event = combo(list(EVENTS.values()))
        self.comment = editor("模拟评论")
        self.comment.setFixedHeight(48)
        self.dm_room = field("抖音直播间链接或分享链接", cfg.get("danmu_url", ""))
        self.dm_start = button(" 启动采集", "play", "primary", h=32)
        self.dm_stop = button(" 停止", "stop", h=32)
        self.dm_status = label("未启动")
        self.submit = button(" 发送", "send", "primary", h=32)
        self.to_live = button(" 查看队列", "right", "link")
        self.to_live.clicked.connect(lambda: self.go(0))
        put(r, heading("chat", "模拟互动"), row(self.viewer, self.event))
        self.dm_status.setSizePolicy(QSizePolicy.Ignored, QSizePolicy.Preferred)
        put(r, self.comment, row(None, self.to_live, self.submit), divider())
        put(r, heading("wave", "抖音弹幕采集"), self.dm_room)
        put(r, row(self.dm_start, self.dm_stop, self.dm_status))
        put(r, note("采集页默认静音，避免直播声音回传。"), None)
        for _w in (self.viewer, self.event, self.dm_room, self.comment):
            _w.setMinimumWidth(0)
        self.columns(a, b, (52, 48))

    def knowledge(self, cfg):
        self.strategy = combo(
            ["本地优先，AI 补充", "仅本地问答", "仅 AI 回答"], cfg.get("strategy", 0)
        )
        self.header(label("回复模式", 13, MUTED), self.strategy)
        a, l = card(18)
        self.new_q = button(" 新增", "plus", "link", h=32)
        self.qsearch = field("搜索问题或回复")
        self.questions = Entries("问题列表")
        put(
            l,
            heading("book", "问题列表", self.new_q),
            self.qsearch,
            (self.questions, 1),
        )
        b, r = card(gap=11)
        self.question = field("填写匹配关键词或常见问题")
        self.answers = Entries("回复列表")
        self.answer = editor("输入一条回复，同一问题可保存多条回复。", 73)
        self.add_answer = button(" 新增回复", "plus", "link", h=33)
        self.delete_answer = button("", "trash", "ghost", "删除当前回复", 33)
        self.delete_q = button(" 删除问题", "trash", "danger")
        self.save_q = button(" 保存修改", "save", "primary")
        put(
            r,
            heading("edit", "问题与回复"),
            self.question,
            row(
                label("回复列表", 14, INK, True),
                None,
                self.add_answer,
                self.delete_answer,
            ),
            (self.answers, 2),
            (self.answer, 1),
            row(self.delete_q, None, self.save_q),
        )
        self.columns(a, b, (38, 62))

    def assistant(self, cfg):
        self.ai_config = button(" 模型设置", "gear")
        self.header(self.ai_config)
        a, l = card()
        self.anchor = field("主播的称呼")
        self.save_anchor = button(" 保存回复设置", "save", "primary")
        self.reply_style = combo(list(STYLES))
        self.reply_style.setCurrentText(cfg.get("reply_style", "自然聊天"))
        self.product_notes = editor(
            "可选。填入商品规格、价格、发货规则等已确认的信息。", 64
        )
        self.product_notes.setPlainText(cfg.get("product_notes", ""))
        self.ai_info = note("")
        self.model_name = label("", 16, BLUE, True, True)
        l.setSpacing(8)
        put(l, heading("mic", "直播回复"), divider())
        form(l, "主播昵称", self.anchor)
        form(l, "AI 说话风格", self.reply_style)
        form(l, "商品资料 · 最多 600 字", self.product_notes, 1)
        put(l, self.save_anchor, divider(), self.model_name, self.ai_info)
        b, r = card()
        self.chat = editor("", 160)
        self.chat.setReadOnly(True)
        self.query = field("输入观众问题，按回车发送")
        self.send = button(" 发送", "send", "primary")
        self.conversation = QStackedWidget()
        intro = QWidget()
        hints = layout(intro, gap=13)
        put(
            hints,
            None,
            row(None, symbol("bot", BLUE, 32, "#eef0ff", 64), None),
            row(None, label("试试主播会怎么回答", 18, INK, True), None),
            row(None, note("选择一个问题，或在下方输入观众的弹幕。"), None),
            8,
        )
        for example in [
            "这款商品有哪些规格？",
            "现在下单什么时候发货？",
            "怎么参加今天的活动？",
        ]:
            pick = button(example)
            pick.setFixedWidth(254)
            pick.clicked.connect(lambda _, q=example: self.query.setText(q))
            hints.addWidget(row(None, pick, None))
        hints.addStretch()
        self.conversation.addWidget(intro)
        self.conversation.addWidget(self.chat)
        self.chat.textChanged.connect(
            lambda: self.conversation.setCurrentIndex(
                int(bool(self.chat.toPlainText()))
            )
        )
        self.chat_clear = button("清空记录", None, "ghost")
        put(
            r,
            heading("chat", "问答测试", self.chat_clear),
            (self.conversation, 1),
            row((self.query, 1), self.send),
        )
        self.columns(a, b, (36, 64))
