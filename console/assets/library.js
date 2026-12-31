import { icon } from "./motion.js";
import { $, all, api, el, bind, put, val, state, toast, error, modal, close, localAudio } from "./shared.js";

export function sources() {
  const box = $("#source"),
    before = box.value;
  box.replaceChildren(new Option("选择话术或商品", ""));
  for (const [items, title, prefix] of [
    [state.library.scripts, "话术库", "s"],
    [state.data.products, "商品", "p"],
  ]) {
    const group = el("optgroup");
    group.label = title;
    items.forEach((item) => group.append(new Option(item.name, prefix + item.name)));
    if (items.length) box.append(group);
  }
  box.value = before;
  if (!box.value) box.value = "";
}
export async function library() {
  state.library = await api("local/library", {});
  sources();
  files();
}
let original = "",
  originalName = "",
  selectedQ = "";
function fillScript(name, text) {
  originalName = name;
  original = text;
  $("#filename").value = name;
  $("#script").value = text;
  files();
}
const canLeave = () =>
  (val("#filename") === originalName && $("#script").value === original) || confirm("放弃当前未保存的修改？");
function files() {
  const list = $("#files");
  list.replaceChildren();
  for (const item of state.library.scripts) {
    if (!(item.name + item.text).includes(val("#search"))) continue;
    const b = el("button", item.name, item.name === originalName ? "selected" : "");
    b.onclick = async () => {
      if (!canLeave()) return;
      try {
        fillScript(
          item.name,
          item.truncated ? await api("console/script", { name: item.name, action: "read" }) : item.text,
        );
      } catch (e) {
        error(e);
      }
    };
    list.append(b);
  }
  if (!list.childElementCount) list.append(el("p", "暂无匹配话术"));
}
$("#search").oninput = files;
$("#newScript").onclick = () => {
  if (canLeave()) {
    fillScript("", "");
    $("#filename").focus();
  }
};
async function saveScript() {
  const name = val("#filename"),
    text = $("#script").value;
  await api("console/script", { name, text, previous: name === originalName ? original : undefined });
  await library();
  fillScript(name, text);
  toast("话术已保存");
}
bind("#saveScript", saveScript);
bind("#useScript", async () => {
  if (!originalName || val("#filename") !== originalName || $("#script").value !== original)
    await saveScript();
  const i = state.library.scripts.findIndex((x) => x.name === originalName);
  if (i < 0) throw Error("未找到话术，请刷新");
  if ($("#source").disabled) throw Error("结束当前场次后再切换讲解内容");
  $("#source").value = "s" + originalName;
  $("#source").dispatchEvent(new Event("change"));
  $("button[data-page=monitor]").click();
});
bind("#removeScript", async () => {
  if (!originalName || !confirm("删除话术「" + originalName + "」？")) return;
  await api("console/script", { action: "delete", name: originalName, previous: original });
  await library();
  fillScript("", "");
  toast("已删除");
});
$("#split").onclick = () => {
  $("#script").value = val("#script")
    .replace(/([。！？!?；;])\s*/g, "$1\n")
    .trim();
};
bind("#generate", async () => {
  const text = val("#script");
  if (!text) throw Error("请先输入商品资料或参考话术");
  const result = await api("Business3/create_huashu", { text });
  modal(
    result.used_model ? "AI 生成草稿" : "本地模板草稿",
    '<textarea id="draft" rows="10"></textarea><button class="primary" id="apply">使用草稿</button>',
  );
  $("#draft").value = result.text;
  $("#apply").onclick = () => {
    $("#script").value = val("#draft");
    close();
  };
});

export function products(name = "") {
  const menu = $("#list");
  menu.replaceChildren(new Option("新建商品", ""));
  for (const p of state.data.products) menu.add(new Option(p.name, p.name));
  menu.value = name;
  menu.onchange();
  sources();
}
for (const title of ["开场", "商品介绍", "价格和条件", "常见问题", "收尾"]) {
  const label = el("label", title),
    box = el("textarea");
  box.rows = 3;
  label.append(box);
  $("#stages").append(label);
}
const stages = all("#stages textarea");
$("#list").onchange = () => {
  const p = state.data.products.find((x) => x.name === val("#list")) || {};
  $("#name").value = p.name || "";
  $("#notes").value = p.notes || "";
  stages.forEach((t, i) => (t.value = p.stages?.[i] || ""));
  $("#qa").value = Object.entries(p.qa || {})
    .map(([q, a]) => q + "=" + a)
    .join("\n");
};
bind("#save", async () => {
  const qa = Object.create(null),
    name = val("#name");
  for (const line of val("#qa")
    .split("\n")
    .filter((t) => t.trim())) {
    const pos = line.indexOf("="),
      q = line.slice(0, pos).trim();
    if (pos < 1 || !q || q in qa) throw Error("请检查问答格式，问题不能重复");
    qa[q] = line.slice(pos + 1).trim();
  }
  if (
    state.data.products.some((p) => p.name === name) &&
    !confirm("确认更新商品「" + name + "」的资料与话术？")
  )
    return;
  state.data.products = await api("local/products", {
    name,
    notes: val("#notes"),
    stages: stages.map((t) => t.value),
    qa,
  });
  products(name);
  toast("已保存，可从手机直播搭建页读取");
});
function renderQ() {
  const list = $("#qlist");
  list.replaceChildren();
  for (const key of Object.keys(state.qa).filter((k) => k.includes(val("#qsearch")))) {
    const b = el("button", key, key === selectedQ ? "selected" : "");
    b.onclick = () => showQuestion(key);
    list.append(b);
  }
}
function showQuestion(key) {
  selectedQ = key;
  $("#q").value = key;
  $("#q").readOnly = !!key;
  $("#answers").value = key ? state.qa[key].join("\n") : "";
  renderQ();
}
export async function questions() {
  state.qa = await api("console/qa");
  showQuestion("");
}
$("#qsearch").oninput = renderQ;
$("#newQ").onclick = () => {
  showQuestion("");
  $("#q").focus();
};
for (const remove of [false, true])
  bind(remove ? "#removeQ" : "#saveQ", async () => {
    if (remove && (!selectedQ || !confirm("确认删除这组问答？"))) return;
    const question = val("#q");
    state.qa = await api("console/qa", {
      question,
      answers: val("#answers")
        .split("\n")
        .map((x) => x.trim())
        .filter(Boolean),
      action: remove ? "delete" : "save",
      previous: selectedQ ? state.qa[selectedQ] : undefined,
    });
    showQuestion(remove ? "" : question);
    toast("问答库已更新");
  });

const preview = new Audio();
export function renderVoices() {
  const root = $("#voicesList"),
    menu = $("#voiceChoice"),
    selected = menu.value;
  root.replaceChildren();
  menu.replaceChildren();
  for (const voice of state.voices) {
    const name = voice.name.split("·")[0];
    menu.add(new Option(name, voice.id, voice.is_default, voice.is_default));
    const box = el("div", "", "voice"),
      title = el("div", "", "row"),
      art = el("i");
    art.innerHTML = icon("wave");
    title.append(art, el("b", voice.name));
    if (voice.is_default) title.append(el("small", "默认"));
    box.append(title);
    const action = (title, fn) => {
      const b = el("button", title);
      b.onclick = async () => {
        b.disabled = true;
        try {
          await fn();
        } catch (e) {
          error(e);
        } finally {
          b.disabled = false;
        }
      };
      box.append(b);
    };
    action("试听", async () => {
      if (state.session || !$("#player").paused) throw Error("请在本机停止播音后试听");
      const item = await api("local/preview", { id: voice.id });
      if (state.session) return;
      preview.src = localAudio(item.mp3two);
      await preview.play();
    });
    if (!voice.is_default)
      action("设为默认", async () => {
        await api("local/default-voice", { id: voice.id });
        await voices();
        menu.value = String(voice.id);
        toast("已更新默认音色，当前直播不变");
      });
    if (!voice.built_in && !voice.desktop)
      action("删除", async () => {
        if (!confirm("删除音色「" + name + "」？")) return;
        await api("Business1/delete_data", { id: voice.id });
        await voices();
      });
    root.append(box);
  }
  if ([...menu.options].some((x) => x.value === selected)) menu.value = selected;
}
export async function voices() {
  state.voices = await api("Business1/live_voice_clone_list", {});
  renderVoices();
}
$("#player").addEventListener("play", () => preview.pause());
$("#clone").onclick = () => {
  modal(
    "添加参考音色",
    '<p>请上传有使用权的 3 至 10 秒清晰人声。通过 GPT-SoVITS 试听验证后保存。</p><label>名称<input id="vname"></label><label>录音<input type="file" accept="audio/*" id="vfile"></label><label>录音原文<textarea id="vtext"></textarea></label><button id="addVoice" class="primary">验证并保存</button>',
  );
  bind("#addVoice", async () => {
    const file = $("#vfile").files[0],
      name = val("#vname"),
      text = val("#vtext");
    if (!file || !name || !text) throw Error("请填写全部信息");
    const data = new FormData();
    data.append("file", file);
    const uploaded = await api("Update/upload", data);
    await api("Business1/sinitiate", { mp3url: uploaded.url, name, huashu_youhua: text });
    close();
    await voices();
    toast("已保存音色");
  });
};
export async function settings() {
  const cfg = (state.config = await api("console/settings"));
  const remote = !cfg.local;
  for (const b of all(
    "#preferences input,#preferences textarea,#preferences select,#saveConfig,#probe,#soundSave,#capture",
  ))
    b.disabled = remote;
  if (remote) {
    $("#preferences p").textContent = "敏感设置仅限服务所在电脑通过 127.0.0.1 打开。";
    return;
  }
  for (const [id, key] of Object.entries({
    api: "api",
    wire: "wire",
    modelName: "model",
    anchor: "anchor",
    productNotes: "product_notes",
    sovits: "sovits_url",
  }))
    $("#" + id).value = cfg[key] || "";
  $("#key").value = "";
  $("#clearKey").checked = false;
  $("#key").placeholder = cfg.has_key ? "已保存 · 留空保持不变" : "未配置";
  $("#style").value = cfg.reply_style || "自然聊天";
  $("#strategy").selectedIndex = cfg.strategy || 0;
  $("#speed").value = parseInt(cfg.speed) || 0;
  $("#interval").value = cfg.interval ?? 1;
  $("#pitch").value = cfg.pitch || 0;
  $("#inflection").checked = cfg.inflection !== false;
}
for (const test of [true, false])
  bind(test ? "#probe" : "#saveConfig", async () => {
    const result = await api("console/settings", {
      api: val("#api"),
      key: val("#key"),
      model: val("#modelName"),
      wire: val("#wire"),
      clear_key: $("#clearKey").checked,
      anchor: val("#anchor"),
      product_notes: val("#productNotes"),
      reply_style: val("#style"),
      strategy: $("#strategy").selectedIndex,
      sovits_url: val("#sovits").replace(/\/$/, ""),
      test,
    });
    if (test) return toast(result);
    await settings();
    await library();
    toast("设置已保存");
  });
bind("#soundSave", async () => {
  const speed = Number(val("#speed"));
  await api("console/settings", {
    speed: (speed >= 0 ? "+" : "") + speed + "%",
    pitch: Number(val("#pitch")),
    interval: Number(val("#interval")),
    inflection: $("#inflection").checked,
  });
  await library();
  toast("播放偏好已保存");
});
export async function outputs() {
  const select = $("#sink");
  if (!$("#player").setSinkId || !navigator.mediaDevices) {
    select.disabled = true;
    return;
  }
  const outs = (await navigator.mediaDevices.enumerateDevices()).filter(
    (x) => x.kind === "audiooutput" && x.deviceId && x.deviceId !== "default",
  );
  outs.forEach((x, i) => select.add(new Option(x.label || "输出设备 " + (i + 1), x.deviceId)));
  select.onchange = async () => {
    try {
      await $("#player").setSinkId(select.value);
      await preview.setSinkId(select.value);
    } catch (e) {
      error(e);
    }
  };
}
