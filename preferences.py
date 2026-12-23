"""Per-user settings. A failed write never truncates the last saved file."""

import json
import os
from pathlib import Path
from tempfile import NamedTemporaryFile

from PySide6.QtCore import QLockFile, QStandardPaths


def config_path():
    root = os.environ.get("LOCALAPPDATA") if os.name == "nt" else None
    root = root or QStandardPaths.writableLocation(QStandardPaths.GenericConfigLocation)
    return Path(root) / "MengyunStudio" / "settings.json"


def read_settings(path):
    value = json.loads(path.read_text(encoding="utf-8-sig"))
    if not isinstance(value, dict) or not value:
        raise ValueError("配置文件格式不正确")
    for k in ("api", "key", "model", "wire", "proxy", "anchor"):
        if k in value and not isinstance(value[k], str):
            raise ValueError("配置字段格式不正确")
    return value


def write_atomic(path, raw):
    path.parent.mkdir(mode=0o700, parents=True, exist_ok=True)
    tmp = None
    try:
        with NamedTemporaryFile(dir=path.parent, delete=False) as f:
            tmp = Path(f.name)
            f.write(raw)
            f.flush()
            os.fsync(f.fileno())
        tmp.replace(path)
    finally:
        if tmp is not None:
            tmp.unlink(missing_ok=True)


def update_settings(path, current, changes, replace_unreadable=False):
    """Only replace the edited fields when another window saved in the meantime."""
    path.parent.mkdir(mode=0o700, parents=True, exist_ok=True)
    lock = QLockFile(str(path) + ".lock")
    if not lock.tryLock(500):
        raise OSError("配置文件正在使用，请稍后重试")
    try:
        latest = {}
        if path.exists() and not replace_unreadable:
            try:
                latest = read_settings(path)
            except ValueError:
                latest = read_settings(path.with_suffix(".bak"))
        cfg = {**current, **latest, **changes}
        return cfg, save_settings(path, cfg)
    finally:
        lock.unlock()


def save_settings(path, cfg):
    raw = json.dumps(cfg, ensure_ascii=False, indent=2).encode("utf-8")
    write_atomic(path, raw)
    try:
        write_atomic(path.with_suffix(".bak"), raw)
    except OSError:
        return "配置已保存，但备份更新失败，请检查目录权限。"
    return ""


def restore_settings(path, legacy):
    backup = path.with_suffix(".bak")
    for source in (path, backup, legacy):
        try:
            data = read_settings(source)
        except FileNotFoundError:
            continue
        except (ValueError, OSError):
            if source == path and backup.exists():
                continue
            return {}, f"无法读取配置，请检查 {source}。现有文件已保留。"
        if source == path:
            return data, ""
        try:
            warning = save_settings(path, data)
        except OSError:
            return data, "已载入原有设置，但无法写入用户目录，请检查权限。"
        return data, warning or (
            "已从备份恢复配置" if source == backup else "已从旧版迁移配置"
        )
    return {}, ""
