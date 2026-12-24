"""No external voice calls. Check the text and request parameters only."""

import sys
import unittest
import urllib.parse
from pathlib import Path
from unittest.mock import AsyncMock, Mock, patch

import mengyun_rebuild as m
from live_speech import fallback_reply, prosody, script_parts, spoken_reply


class SpeechTest(unittest.TestCase):
    def test_chunking(self):
        script = "这个尺寸挺适合放在桌子上。你们来看，旁边这个大号的杯子，今天到手价是29.90元。"
        parts = list(script_parts(script))
        self.assertEqual("".join(parts), script)
        self.assertGreater(len(parts), 1)
        self.assertTrue(all(len(s) <= 32 for s in parts))
        self.assertIn("29.90", "|".join(script_parts("价" * 30 + "29.90元")))
        self.assertEqual(list(script_parts("第一句\n\n第二句")), ["第一句", "第二句"])

    def test_voice_controls(self):
        cfg = dict(m.default_config(), speed="+6%", pitch=2)
        self.assertEqual(prosody("你想看哪个？", cfg), (3, 7))
        self.assertEqual(prosody("你想看哪个？", dict(cfg, inflection=False)), (6, 2))
        edge = Mock()
        edge.Communicate.return_value.save = AsyncMock()
        with patch.dict(sys.modules, {"edge_tts": edge}):
            m.tts_save("来看看！", 0, cfg, Path("mock.mp3"))
        opts = edge.Communicate.call_args.kwargs
        self.assertEqual(opts["rate"], "+9%")
        self.assertEqual(opts["pitch"], "+5Hz")
        with (
            patch.object(m.urllib.request, "urlopen") as send,
            patch.object(Path, "write_bytes"),
        ):
            send.return_value.__enter__.return_value.read.return_value = b"RIFF"
            m.sovits_save("来看看！", cfg, Path("mock.wav"))
        params = urllib.parse.parse_qs(
            urllib.parse.urlsplit(send.call_args.args[0].full_url).query
        )
        self.assertAlmostEqual(float(params["speed_factor"][0]), 1.09)

    def test_price_units(self):
        self.assertEqual(m.clean_for_tts("￥29.9，省10%！"), "29.9元，省百分之10！")

    def test_replies(self):
        self.assertEqual(
            spoken_reply("**主播：感谢您的提问！**大杯十二块。"), "大杯十二块。"
        )
        self.assertEqual(spoken_reply("<think>内部</think>小杯呢？"), "小杯呢？")
        self.assertEqual(spoken_reply("没错。" + "啊" * 60), "没错。")
        self.assertFalse(spoken_reply("<think>不应该念出来"))
        one = fallback_reply("多少钱")
        self.assertNotEqual(one, fallback_reply("多少钱", one))


if __name__ == "__main__":
    unittest.main()
