# 梦云AI 修复复刻版 (MengYun Live AI - Rebuild)

原项目 [meng-yun-ai/meng-yun-ai](https://github.com/meng-yun-ai/meng-yun-ai) 的主程序已失传、官网已下线,
本仓库在原项目 MIT 授权的界面文件(UI/*.ui)基础上, 完整重写了主程序, 让这套"AI 无人直播带货"系统重新跑起来。

## 功能

- **话术库**: 加载/编辑/保存循环话术, AI 改写, 一键追加逼单话术
- **AI话术**: 填商品信息(名称/原价/现价/规格/特点)一键生成带货口播
- **AI 大脑**: 支持 OpenAI 兼容接口(DeepSeek/Kimi/通义等)与 Kimi coding(Responses 协议), 不配置时用内置模板兜底
- **语音**: edge-tts 4 个内置声音 + **GPT-SoVITS 声音克隆**(你的声音, 参考音频 5~10 秒即可零样本克隆)
- **弹幕**: 消息类型开关(点赞/进场/关注/礼物), Ctrl+D 模拟推送, 可对接真实弹幕源
- **问答库**: 本地问答匹配(命中即秒回), 未命中走 AI
- **直播**: 三队列流水线 —— 话术循环(AI改写/随机抽取) → 弹幕优先应答 → TTS → 播放

## 运行

```bat
pip install PySide6 edge-tts
启动修复版.bat
```

克隆音色(可选, 需 N 卡或 CPU 慢速):
1. 安装 [GPT-SoVITS](https://github.com/RVC-Boss/GPT-SoVITS) 并下载 v2 预训练模型
2. 录 1~3 分钟干净人声, 用 FunASR 识别文字, 取 5~10 秒作参考音频
3. 启动 `api_v2.py`(端口9880), 在程序"音色"页选音色5

## 接入抖音直播

程序声音 → 虚拟声卡(VB-CABLE) → 抖音直播伴侣(麦克风选 CABLE Output); 画面用直播伴侣添加循环视频素材。

## 免责

抖音等平台对无人/AI 直播有严格管控, 商用开播的合规与封号风险自负。仅用于学习与技术交流。

界面文件(UI/*.ui)来自原项目, 遵循 MIT License。
