"""Visual components shared by the seven studio views."""

from pathlib import Path

from PySide6.QtCore import QByteArray, QDir, QRectF, QSize, Qt
from PySide6.QtGui import (
    QColor,
    QFontDatabase,
    QIcon,
    QLinearGradient,
    QPainter,
    QPainterPath,
    QPen,
    QPixmap,
)
from PySide6.QtSvg import QSvgRenderer
from PySide6.QtWidgets import (
    QCheckBox,
    QFrame,
    QHBoxLayout,
    QLabel,
    QLineEdit,
    QListWidget,
    QPlainTextEdit,
    QPushButton,
    QStackedWidget,
    QStyle,
    QStyledItemDelegate,
    QVBoxLayout,
    QWidget,
)

BLUE = "#4856e8"
MUTED = "#65728a"
INK = "#19243b"
ICONS = {
    "live": "M8 8a6 6 0 0 0 0 8M16 8a6 6 0 0 1 0 8M5 5a10 10 0 0 0 0 14M19 5a10 10 0 0 1 0 14M14 12a2 2 0 1 1-4 0 2 2 0 1 1 4 0",
    "doc": "M6 2h8l5 5v15H5V2zM13 2v6h6M9 12h6M9 16h5",
    "spark": "M10 4Q10 12 2 13Q10 14 10 22Q11 14 19 13Q11 12 10 4ZM19 1v6M16 4h6",
    "wave": "M3 10v4M7.5 6v12M12 2v20M16.5 7v10M21 9v6",
    "chat": "M6 4h12q3 0 3 3v9q0 3-3 3h-8l-6 3 1-4q-2 0-2-3V7q0-3 3-3ZM7 10h10M7 14h6",
    "book": "M12 6Q7 3 2 5v15q5-2 10 1 5-3 10-1V5q-5-2-10 1v15",
    "bot": "M12 7V3H9M6 7h12q3 0 3 3v7q0 3-3 3H6q-3 0-3-3v-7q0-3 3-3ZM9 12v3M15 12v3M1 12v3M23 12v3",
    "gear": "M4 7h7M16 7h4M4 17h4M13 17h7M16 7a2.5 2.5 0 1 1-5 0 2.5 2.5 0 1 1 5 0M13 17a2.5 2.5 0 1 1-5 0 2.5 2.5 0 1 1 5 0",
    "trash": "M3 6h18M9 6V3h6v3M5 6l1 15h12l1-15M10 10v7M14 10v7",
    "plus": "M5 12h14M12 5v14",
    "play": "M6 4v16l13-8z",
    "pause": "M8 5v14M16 5v14",
    "stop": "M5 5h14v14H5z",
    "right": "M9 5l7 7-7 7",
    "down": "M6 9l6 6 6-6",
    "send": "M2 10l20-8-8 20-3-9-9-3ZM11 13 22 2",
    "save": "M4 3h13l4 4v14H3V3zM8 3v6h8V3M7 21v-8h10v8",
    "reload": "M20 10a8 8 0 1 0-1 7M20 4v6h-6",
    "search": "M17 10a7 7 0 1 1-14 0 7 7 0 0 1 14 0M15 15l6 6",
    "clock": "M22 12a10 10 0 1 1-20 0 10 10 0 1 1 20 0M12 6v6l4 2",
    "copy": "M8 8h13v13H8zM15 5V3H3v12h2",
    "list": "M8 6h13M8 12h13M8 18h13M3 6h.2M3 12h.2M3 18h.2",
    "cut": "M4 5l16 14M4 19 20 5M7 5a3 3 0 1 0-6 0 3 3 0 1 0 6 0M7 19a3 3 0 1 0-6 0 3 3 0 1 0 6 0",
    "box": "M3 7l9-5 9 5v10l-9 5-9-5zM3 7l9 5 9-5M12 12v10M8 4l9 5",
    "mic": "M9 5a3 3 0 1 1 6 0v7a3 3 0 0 1-6 0zM5 11a7 7 0 1 0 14 0M12 18v4M9 22h6",
    "check": "M4 12l5 5L20 6",
    "edit": "M4 16 17 3l4 4-13 13-5 1zM14 6l4 4",
}


def icon(key, color=MUTED, size=18):
    pix = QPixmap(size * 2, size * 2)
    pix.fill(Qt.transparent)
    fill = color if key in ("play", "stop") else "none"
    svg = f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="{ICONS[key]}" fill="{fill}" stroke="{color}" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"/></svg>'
    p = QPainter(pix)
    QSvgRenderer(QByteArray(svg.encode())).render(p)
    p.end()
    pix.setDevicePixelRatio(2)
    return QIcon(pix)


def theme(app):
    app.setStyle("Fusion")
    QDir.addSearchPath("studio", str(Path(__file__).resolve().parent / "UI"))
    available = QFontDatabase.families()
    font = app.font()
    for family in ("Microsoft YaHei UI", "PingFang SC", "Noto Sans CJK SC"):
        if family in available:
            font.setFamily(family)
            break
    font.setPixelSize(14)
    app.setFont(font)
    app.setStyleSheet("""
    QWidget { color:#1b2741; font-size:14px; }
    QMainWindow,QDialog,QWidget#canvas {background:#f4f6fb;}
    QFrame#side {background:white; border-right:1px solid #e3e7f1;}
    QFrame#card {background:white;border:1px solid #e1e6f0;border-radius:15px;}
    QLabel {background:transparent;}
    QToolTip {background:#202d4a;color:white;padding:5px;border:none;}
    QPushButton,QToolButton {background:white;border:1px solid #dce2ef;border-radius:8px;
        padding:0 13px;height:36px;font-weight:500;color:#374561;}
    QPushButton:hover,QToolButton:hover {background:#f1f4ff;color:#4454df;border-color:#c0c8f5;}
    QPushButton:focus,QToolButton:focus {border-color:#838ef7}
    QPushButton#primary {background:#4856e8;color:white;border:none;font-weight:600;}
    QPushButton#primary:hover {background:#3644ca;}
    QPushButton#light {background:#fff;color:#3844d4;font-weight:600;border:none;padding:0 22px;}
    QPushButton#light:hover {background:#eaeefe;}
    QPushButton#ghost,QPushButton#link,QToolButton#nav {background:transparent;border:1px solid transparent;padding:0 5px;}
    QPushButton#link {color:#4856df;}
    QPushButton#link:hover,QPushButton#ghost:hover {background:#f1f4ff;}
    QPushButton#danger {color:#c4394e;border-color:#f5dce2;}
    QPushButton#danger:hover {background:#fff0f2;}
    QToolButton#nav {color:#4e5b74;padding:0 13px;font-size:15px;border-radius:9px;}
    QToolButton#nav:hover {background:#f5f7fc;}
    QToolButton#nav:checked {background:#edf0ff;color:#404ee1;font-weight:700;}
    QPushButton:disabled,QPushButton#primary:disabled {background:#eef1f6;color:#98a3b8;border:0;}
    QLineEdit,QPlainTextEdit,QSpinBox,QDoubleSpinBox,QComboBox {border:1px solid #dce2ed;
        background:#fcfdff;border-radius:8px;padding:6px 10px;selection-background-color:#5361e5;}
    QPlainTextEdit {padding:10px;}
    QLineEdit:focus,QPlainTextEdit:focus,QComboBox:focus {border-color:#7f8bf4;background:white;}
    QComboBox::drop-down {width:23px;border:none;}
    QDoubleSpinBox::up-button,QSpinBox::up-button,QDoubleSpinBox::down-button,QSpinBox::down-button {
        border:none;width:22px;background:transparent;}
    QComboBox::down-arrow,QDoubleSpinBox::down-arrow,QSpinBox::down-arrow {image:url(studio:down.svg);width:14px;height:14px;}
    QDoubleSpinBox::up-arrow,QSpinBox::up-arrow {image:url(studio:up.svg);width:14px;height:14px;}
    QDoubleSpinBox:disabled,QSpinBox:disabled,QLineEdit:disabled {background:#f2f5fb;color:#9da9bd;}
    QComboBox QAbstractItemView {background:white;selection-background-color:#e9edff;selection-color:#3545d5;}
    QListWidget,QScrollArea {border:0;background:transparent;outline:0;}
    QScrollBar:vertical {background:transparent;width:7px;margin:0;}
    QScrollBar::handle:vertical {background:#d8deea;border-radius:3px;min-height:26px;}
    QScrollBar::add-line:vertical,QScrollBar::sub-line:vertical {height:0;}
    QScrollBar::add-page:vertical,QScrollBar::sub-page:vertical {background:none;}
    QRadioButton {spacing:8px;}
    QRadioButton::indicator {width:16px;height:16px;border-radius:9px;border:1px solid #bec8dd;background:white;}
    QRadioButton::indicator:checked {background:#4b58e8;border:4px solid #dfe3ff;width:10px;height:10px;}
    """)


def layout(widget, horizontal=False, margin=0, gap=12):
    l = (QHBoxLayout if horizontal else QVBoxLayout)(widget)
    l.setContentsMargins(*((margin,) * 4 if isinstance(margin, int) else margin))
    l.setSpacing(gap)
    return l


def put(l, *items):
    for w in items:
        if w is None:
            l.addStretch()
        elif isinstance(w, int):
            l.addSpacing(w)
        elif isinstance(w, tuple):
            l.addWidget(*w)
        else:
            l.addWidget(w)
    return l


def row(*items, gap=10):
    w = QWidget()
    put(layout(w, True, gap=gap), *items)
    return w


def card(margin=22, gap=14):
    f = QFrame()
    f.setObjectName("card")
    return f, layout(f, margin=margin, gap=gap)


def label(value, size=14, color=INK, bold=False, wrap=False):
    w = QLabel(value)
    w.setTextFormat(Qt.PlainText)
    w.setWordWrap(wrap)
    w.setStyleSheet(
        f"color:{color};font-size:{size}px;font-weight:{700 if bold else 400};"
    )
    return w


def note(value):
    return label(value, 13, MUTED, wrap=True)


def symbol(name, color=BLUE, size=18, bg=None, box=34):
    w = QLabel()
    w.setAlignment(Qt.AlignCenter)
    w.setPixmap(icon(name, color, size).pixmap(QSize(size, size), 2.0))
    w.setFixedSize(box if bg else size, box if bg else size)
    if bg:
        w.setStyleSheet(f"background:{bg};border-radius:{box // 3}px;")
    return w


def heading(name, title, *actions):
    return row(symbol(name), label(title, 16, INK, True), None, *actions)


def button(text, key=None, kind="", tip=None, h=38):
    w = QPushButton(text)
    w.setObjectName(kind)
    w.setCursor(Qt.PointingHandCursor)
    w.setFixedHeight(h)
    if key:
        color = {
            "primary": "white",
            "link": BLUE,
            "light": BLUE,
            "danger": "#c4394e",
        }.get(kind, MUTED)
        w.setIcon(icon(key, color, 16))
        if not text:
            w.setFixedWidth(h)
    if tip:
        w.setToolTip(tip)
        w.setAccessibleName(tip)
    return w


def field(placeholder="", value=""):
    w = QLineEdit(value)
    w.setFixedHeight(39)
    w.setPlaceholderText(placeholder)
    w.setClearButtonEnabled(True)
    return w


class TextArea(QPlainTextEdit):
    def sizeHint(self):
        return QSize(200, self.minimumHeight())


def editor(placeholder, minimum=85):
    w = TextArea()
    w.setPlaceholderText(placeholder)
    w.setMinimumHeight(minimum)
    w.setTabChangesFocus(True)
    return w


def form(l, title, widget, stretch=0):
    l.addWidget(label(title, 13, "#4a5871", True))
    widget.setAccessibleName(title)
    l.addWidget(widget, stretch)


def divider():
    w = QFrame()
    w.setFixedHeight(1)
    w.setStyleSheet("background:#ebeff6;")
    return w


class Switch(QCheckBox):
    def __init__(self, title):
        super().__init__()
        self.setFixedSize(40, 24)
        self.setAccessibleName(title)
        self.setCursor(Qt.PointingHandCursor)

    def hitButton(self, pos):
        return self.rect().contains(pos)

    def paintEvent(self, event):
        p = QPainter(self)
        p.setRenderHint(QPainter.Antialiasing)
        p.setPen(Qt.NoPen)
        p.setBrush(QColor(BLUE if self.isChecked() else "#c7cfdd"))
        p.drawRoundedRect(1, 1, 38, 22, 11, 11)
        p.setBrush(Qt.white)
        p.drawEllipse(20 if self.isChecked() else 4, 4, 16, 16)
        if self.hasFocus():
            p.setPen(QPen(QColor(INK), 1, Qt.DotLine))
            p.setBrush(Qt.NoBrush)
            p.drawRoundedRect(0, 0, 39, 23, 11, 11)
        p.end()


class WaveBanner(QWidget):
    """Scalable ribbon of phase-shifted curves."""

    def paintEvent(self, event):
        w, h = self.width(), self.height()
        p = QPainter(self)
        p.setRenderHint(QPainter.Antialiasing)
        clip = QPainterPath()
        clip.addRoundedRect(QRectF(self.rect()), 17, 17)
        p.setClipPath(clip)
        g = QLinearGradient(0, 0, w, h * 0.8)
        for x, c in [
            (0, "#202957"),
            (0.31, "#303e9f"),
            (0.59, "#5356e6"),
            (0.79, "#6555da"),
            (1, "#383591"),
        ]:
            g.setColorAt(x, QColor(c))
        p.fillRect(self.rect(), g)
        for i in range(54):
            t = i / 53
            line = QPainterPath()
            line.moveTo(w * 0.15, h * (0.95 - 0.38 * t))
            line.cubicTo(
                0.36 * w,
                h * (0.85 - 0.84 * t),
                0.35 * w,
                h * (0.08 + 1.25 * t),
                0.515 * w,
                h * (0.55 + 0.19 * t),
            )
            line.cubicTo(
                w * (0.65 - 0.05 * t),
                h * (0.93 - 0.98 * t),
                w * (0.64 + 0.1 * t),
                h * (-0.72 + 1.45 * t),
                w * 0.8,
                h * (0.62 - 0.29 * t),
            )
            line.cubicTo(
                0.89 * w,
                h * (1.1 - 0.96 * t),
                0.95 * w,
                h * (1.14 - 0.63 * t),
                1.04 * w,
                h * (0.48 + 0.5 * t),
            )
            grad = QLinearGradient(0.16 * w, 0, w, 0)
            grad.setColorAt(0, QColor(160, 200, 255, 0))
            grad.setColorAt(0.37, QColor(117, 234, 255, 140))
            grad.setColorAt(0.60, QColor(223, 217, 255, 180))
            grad.setColorAt(1, QColor(246, 165, 255, 30))
            p.setPen(QPen(grad, 0.85))
            p.drawPath(line)
        p.end()


class EntryDelegate(QStyledItemDelegate):
    def sizeHint(self, option, index):
        return QSize(130, 62)

    def paint(self, p, opt, index):
        p.save()
        p.setRenderHint(QPainter.Antialiasing)
        r = opt.rect.adjusted(0, 2, -2, -2)
        selected = bool(opt.state & QStyle.State_Selected)
        if selected or opt.state & QStyle.State_MouseOver:
            p.setPen(Qt.NoPen)
            p.setBrush(QColor("#edf0ff" if selected else "#f5f7fc"))
            p.drawRoundedRect(r, 9, 9)
        txt = index.data()
        sub = index.data(Qt.UserRole) or ""
        font = opt.font
        font.setPixelSize(12)
        p.setFont(font)
        p.setPen(QColor(BLUE if selected else "#8591aa"))
        p.drawText(
            r.adjusted(10, 0, 0, 0), Qt.AlignVCenter, str(index.row() + 1).zfill(2)
        )
        for title, second in [(txt, False), (sub, True)]:
            if not title:
                continue
            font.setPixelSize(12 if second else 14)
            font.setBold(not second)
            p.setFont(font)
            p.setPen(QColor(MUTED if second else BLUE if selected else INK))
            rect = r.adjusted(
                39, 23 if second else 0, -8, -21 if sub and not second else 0
            )
            line = p.fontMetrics().elidedText(
                title.replace("\n", " "), Qt.ElideRight, max(rect.width(), 0)
            )
            p.drawText(rect, Qt.AlignVCenter, line)
        p.restore()


class Entries(QListWidget):
    def sizeHint(self):
        return QSize(180, 90)

    def __init__(self, title):
        super().__init__()
        self.setAccessibleName(title)
        self.setMouseTracking(True)
        self.setItemDelegate(EntryDelegate(self))
        self.setHorizontalScrollBarPolicy(Qt.ScrollBarAlwaysOff)
        self.setVerticalScrollMode(QListWidget.ScrollPerPixel)
        self.setMinimumWidth(100)
        self.setCursor(Qt.PointingHandCursor)

    def fill(self, items):
        self.clear()
        for title, sub in items:
            self.addItem(title)
            item = self.item(self.count() - 1)
            item.setData(Qt.UserRole, sub)
            item.setToolTip((title + "\n" + sub).strip()[:800])


class Queue(QFrame):
    def __init__(self, title, key, color, bg, empty, tip):
        super().__init__()
        self.setObjectName("card")
        l = layout(self, margin=(15, 16, 15, 14), gap=11)
        self.count = label("0", 13, color, True)
        self.clear = button("", "trash", "ghost", "清空" + title, 30)
        put(
            l,
            row(
                symbol(key, color, 18, bg),
                label(title, 16, INK, True),
                self.count,
                None,
                self.clear,
                gap=8,
            ),
            divider(),
        )
        self.stack = QStackedWidget()
        self.entries = Entries(title)
        self.stack.addWidget(self.entries)
        blank = QWidget()
        b = layout(blank, gap=9)
        put(
            b,
            None,
            row(None, symbol(key, color, 28, bg, 56), None),
            row(None, label(empty, 14, "#52617d", True), None),
        )
        hint = note(tip)
        hint.setAlignment(Qt.AlignCenter)
        put(b, hint, None)
        self.stack.addWidget(blank)
        l.addWidget(self.stack, 1)
        self.cache = None
        self.update_items([])

    def update_items(self, items):
        if self.cache == items:
            return
        self.cache = items
        self.entries.fill(items)
        self.count.setText(str(len(items)))
        self.stack.setCurrentIndex(0 if items else 1)
        self.clear.setVisible(bool(items))
