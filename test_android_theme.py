"""Exercise the actual Android Web resources without a keystore or an APK."""

import json
import re
import shutil
import subprocess
import tempfile
import unittest
from pathlib import Path
from zipfile import ZipFile

from android_client.tools import build_local_client as builder
from android_client.tools import dianlan_theme as theme

WEB = builder.PROJECT_DIR / "source" / "web"


class AndroidThemeTest(unittest.TestCase):
    def test_real_web_resources(self):
        config = (WEB / "app-config-service.js").read_text(encoding="utf-8")
        routes = json.loads(re.search(r"const __uniRoutes = (\[.*?\])\.map", config)[1])
        self.assertEqual(routes[0]["path"], "pages/home/home")
        self.assertEqual(
            set(theme.CSS_PATHS),
            {theme.WWW + r["path"] + ".css" for r in routes},
        )
        with tempfile.TemporaryDirectory() as d:
            source, output = Path(d) / "source.zip", Path(d) / "themed.zip"
            with ZipFile(source, "w") as z:
                for path in WEB.rglob("*"):
                    if path.is_file():
                        z.write(path, theme.WWW + path.relative_to(WEB).as_posix())
            counts = builder.build_unsigned_client(source, output, "http://127.0.0.1:8766")
            self.assertEqual(counts["float_ui_fix"], len(builder.FLOAT_UI_REPLACEMENTS))
            self.assertEqual(counts["theme"], 15)
            with ZipFile(source) as original, ZipFile(output) as patched:
                theme.verify_theme(original, patched)
                self.assertEqual(original.namelist() + [theme.CONSOLE_CSS], patched.namelist())
                config2 = patched.read(theme.ROUTES).decode()
                updated = json.loads(re.search(r"const __uniRoutes = (\[.*?\])\.map", config2)[1])
                self.assertEqual(routes, updated[:-1])
                self.assertEqual(updated[-1]["path"], theme.CONSOLE)
                self.assertRaises(ValueError, theme.add_console, config2.encode())
                self.assertNotIn("theme:", patched.read(theme.CONSOLE_CSS).decode())
                changed = {p for p in original.namelist() if original.read(p) != patched.read(p)}
                self.assertEqual(changed, set(theme.TARGETS) | {builder.BUSINESS_JS})
                for path in set(theme.TARGETS) - {theme.ROUTES}:
                    text = patched.read(path).decode()
                    self.assertEqual(text.count(theme.MARKER), 1)
                    self.assertNotIn("theme:", text)
                    self.assertNotIn(".dl-root", text)
                    if path in theme.HTML_PATHS:
                        self.assertEqual(text.split("<body>")[-1], original.read(path).decode().split("<body>")[-1])
                    else:
                        self.assertTrue(patched.read(path).startswith(original.read(path)))
                script = patched.read(builder.BUSINESS_JS).decode()
                if node := shutil.which("node"):
                    bundle = Path(d) / "app-service.js"
                    bundle.write_text(script, encoding="utf-8")
                    subprocess.run([node, str(builder.BASE / "test_client_link.cjs"), str(bundle)],
                                   check=True, timeout=15)
                for _, replacement in builder.FLOAT_UI_REPLACEMENTS:
                    self.assertIn(replacement, script)
                for replacement in theme.COPY.values():
                    self.assertIn(replacement, script)
                old = original.read(builder.BUSINESS_JS).decode()
                old_names = re.findall(r'__definePage\("([^"]+)"', old)
                new_names = re.findall(r'__definePage\("([^"]+)"', script)
                self.assertEqual(new_names, [old_names[0], theme.CONSOLE] + old_names[1:])
                self.assertIn('dlHome(e,live)', script)
                self.assertIn('__name:"FloatingLive",setup(){return ()=>e.createCommentVNode("")}', script)
                self.assertNotIn('dlDeckComponent(', script)
                self.assertNotIn('l.tryShowFloatIfReady()', script)
                self.assertNotIn('$t(),B&&_t()', script)
                self.assertIn('dlGo("console",true)', script)

    def test_refuse_unrecognized_theme_inputs(self):
        path = theme.WWW + 'pages/live/live.css'
        with self.assertRaisesRegex(ValueError, "结构不匹配"):
            theme.themed_asset(path, b".wrong{}")
        css = theme.themed_asset(path, b".live-page[data-v-test]{}")
        with self.assertRaisesRegex(ValueError, "已包含"):
            theme.themed_asset(path, css)
        with self.assertRaisesRegex(ValueError, "定位失败"):
            theme.theme_text("unknown")
        with tempfile.TemporaryDirectory() as d:
            with ZipFile(Path(d) / "incomplete.zip", "w") as incomplete:
                with self.assertRaisesRegex(ValueError, "资源缺失"):
                    theme.check_inputs(incomplete)
