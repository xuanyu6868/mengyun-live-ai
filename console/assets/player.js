import { icon, fly } from "./motion.js";
import { $, api, el, bind, put, val, state, toast, error, time, modal, close, localAudio } from "./shared.js";
const audio = $("#player"),
  local = [],
  labels = { huifu: "评论回复", manual: "插播", main: "主讲", huanying: "欢迎" };
let current = null,
  paused = false,
  fetching = false,
  generating = 0,
  waitUntil = 0,
  stamp = 0,
  lastId = 0,
  latest = null;
let revision = 0;
function empty(root, key, title, hint) {
  const box = el("div", "", "empty"),
    art = el("i");
  art.innerHTML = icon(key);
  box.append(art, el("b", title), el("small", hint));
  root.append(box);
}
function receipt(item, event) {
  if (item?.kind !== "huifu" || !state.session) return;
  api("local/playback", { event, receipt: item.request_id, session_id: state.session.session_id }).catch(
    error,
  );
}
function drawQueue() {
  const root = $("#queueList");
  const ids = new Set([current, ...local].map((x) => x?.request_id).filter(Boolean));
  const waiting = (state.data?.queue || []).filter((x) => !ids.has(x.request_id));
  const items = [...(current ? [current] : []), ...local, ...waiting];
  put("#count", items.length);
  put("#queued", local.length + waiting.length + " 条");
  $("#clear").hidden = !local.length;
  const key = JSON.stringify(items.map((x) => [x.request_id, x.text, x === current, x.kind]));
  if (root.dataset.key === key) return;
  root.dataset.key = key;
  root.replaceChildren();
  if (!items.length) empty(root, "layers", "还没有待播音频", "开始播音或在下方合成一条口播");
  for (const item of items) {
    const row = el("div", "", "track"),
      text = el("span", item.text || item.segment_text);
    text.title = text.textContent;
    row.append(el("small", item === current ? "当前片段" : labels[item.kind] || "互动"), text);
    if (local.includes(item)) {
      const b = el("button", "移除", "flat");
      b.onclick = () => {
        local.splice(local.indexOf(item), 1);
        receipt(item, "dropped");
        drawQueue();
      };
      row.append(b);
    }
    root.append(row);
  }
}
function pulse() {
  const remote = state.data?.current && !state.session;
  const busy = Boolean(generating || state.data?.status.synthesizing || state.data?.status.reply_busy);
  const active = Boolean(state.session || current);
  $("#stage").classList.toggle("live", Boolean(state.data?.current || current) && !paused);
  $("#stage").classList.toggle("singing", Boolean(current && !audio.paused));
  $("#start").hidden = Boolean(active || remote);
  $("#pause").hidden = $("#skip").hidden = !active;
  $("#pause").innerHTML = icon(paused ? "play" : "pause") + (paused ? "继续" : "暂停");
  $("#stop").hidden = !active && !remote;
  $("#stop").innerHTML = icon("stop") + (remote ? "结束该场" : "") + (!remote ? "结束" : "");
  $("#source").disabled =
    $("#mode").disabled =
    $("#voiceChoice").disabled =
      Boolean(state.data?.current || state.session);
  $("#speak").disabled = Boolean(remote || generating);
  $("#say").disabled = Boolean(remote);
  $("#say").placeholder = remote ? "手机播音时请在手机端插播" : "输入临时口播，合成后优先播放";
  $(".sound").hidden = Boolean(remote);
  put(
    "#badge",
    paused ? "已暂停" : remote ? "监看中" : state.session ? "直播中" : current ? "试听中" : "未开播",
  );
  put("#room", state.data?.current?.room || state.session?.config_name || "电脑播音");
  put(
    "#now",
    current?.segment_text ||
      (remote
        ? "播音设备 · " + (state.data.current.device || "手机")
        : busy
          ? "正在合成语音…"
          : state.session
            ? "等待下一条播报"
            : $("#source").value
              ? "讲解内容已就绪"
              : "选择话术和音色，准备开播"),
  );
  $("#now").title = $("#now").textContent;
  put(
    "#textState",
    busy ? "处理中" : active || remote ? "已载入" : $("#source").value ? "已选择" : "等待输入",
  );
  put("#synthState", busy ? "生成中" : "空闲");
  put("#playing", paused ? "已暂停" : remote ? "远端播音" : !audio.paused ? "播放中" : "待机");
  put(
    "#flowNote",
    busy
      ? "正在生成语音"
      : remote
        ? "手机端播放"
        : current
          ? "本机播放"
          : state.session
            ? "等待音频"
            : "等待任务",
  );
  $("#synthNode").classList.toggle("active", busy);
  $("#playNode").classList.toggle("active", !audio.paused);
  drawQueue();
}
export function paint(data) {
  if (state.session && data.session_id !== state.session.session_id) reset();
  const changed = latest !== data.session_id;
  if (changed) {
    lastId = 0;
    latest = data.session_id;
  }
  stamp = Date.now() - (data.current?.duration || 0) * 1000;
  const counts = data.current?.counts || {};
  for (const [selector, key] of Object.entries({
    ready: "ready",
    played: "played",
    chars: "chars",
    calls: "model",
  }))
    put("#" + selector, counts[key] || 0);
  $("#capture").title = $("#capture").textContent = data.collector || "抖音采集 ›";
  put("#received", (counts.queued || 0) + " 条评论");
  put(
    "#connection",
    data.status.websocket_clients ? data.status.websocket_clients + " 个实时连接" : "扫码配对",
  );
  put("#update", "更新于 " + new Date().toLocaleTimeString("zh-CN", { hour12: false }));
  const log = data.activity || [],
    last = log.at(-1)?.id || 0;
  if (lastId !== last || changed || !$("#messages").childElementCount) {
    const fresh = log.filter((x) => x.id > lastId);
    if (!changed && fresh.some((x) => x.kind === "comment")) fly("scriptNode", "synthNode");
    if (!changed && fresh.some((x) => x.kind !== "comment")) fly("synthNode", "queueNode");
    lastId = last;
    const root = $("#messages");
    root.replaceChildren();
    for (const item of log.filter((x) => x.kind !== "main").reverse()) {
      const row = el("div", "", "bubble " + item.kind),
        who = item.kind === "reply" ? "主播回复" : item.name || "观众";
      const info = el("div");
      info.append(
        el("small", who + "  ·  " + new Date(item.at * 1000).toLocaleTimeString("zh-CN", { hour12: false })),
        el("div", item.text),
      );
      row.append(el("b", who.slice(0, 1)), info);
      root.append(row);
    }
    if (!root.childElementCount) empty(root, "chat", "等待观众互动", "开播后可以发送测试评论");
  }
  $("#problem").hidden = !data.status.last_error;
  put("#problem", data.status.last_error);
  tick();
  pulse();
}
function tick() {
  put("#clock", time(state.data?.current ? Math.max(0, Math.floor((Date.now() - stamp) / 1000)) : 0));
}
setInterval(tick, 1000);
function reset() {
  revision++;
  state.session = null;
  local.length = 0;
  current = null;
  paused = false;
  waitUntil = 0;
  audio.pause();
  audio.removeAttribute("src");
  audio.load();
  pulse();
}
function enqueue(item) {
  if (item.remaining_ms != null) item.expires = Date.now() + item.remaining_ms;
  if (item.kind === "main") local.push(item);
  else {
    const pos = local.findIndex((x) => x.kind === "main");
    local.splice(pos < 0 ? local.length : pos, 0, item);
  }
  pulse();
  next();
}
async function next() {
  if (current || paused || !local.length) return;
  while (local.length && local[0].expires < Date.now()) receipt(local.shift(), "dropped");
  if (!local.length || (local[0].kind === "main" && Date.now() < waitUntil)) {
    drawQueue();
    return;
  }
  current = local.shift();
  const item = current;
  audio.src = localAudio(item.mp3 || item.audio_url);
  fly("queueNode", "playNode");
  pulse();
  try {
    await audio.play();
    setTimeout(() => {
      if (current === item && !paused) fly("playNode", "equalizer");
    }, 550);
  } catch (e) {
    if (current !== item || paused) return;
    if (e.name === "NotAllowedError") {
      paused = true;
      toast("浏览器需要点击继续才能播放");
      pulse();
    } else finish("failed");
  }
}
function finish(event) {
  if (!current) return;
  const prev = current;
  current = null;
  audio.pause();
  receipt(prev, event);
  if (event === "failed") {
    waitUntil = Date.now() + 3000;
    toast("音频播放失败，请检查输出设备或文件", true);
  } else waitUntil = Date.now() + (prev.kind === "main" ? (state.library.interval ?? 1) * 1000 : 0);
  pulse();
  next();
}
audio.onended = () => finish("played");
audio.onerror = () => {
  if (current && audio.hasAttribute("src")) finish("failed");
};
audio.onplaying = pulse;
audio.volume = 0.85;
$("#volume").oninput = (e) => {
  audio.volume = e.target.value / 100;
  audio.muted = false;
  $("#mute").innerHTML = icon("volume");
};
$("#mute").onclick = () => {
  audio.muted = !audio.muted;
  $("#mute").innerHTML = icon(audio.muted ? "muted" : "volume");
};
$("#skip").onclick = () => finish("skipped");
$("#pause").onclick = async () => {
  paused = !paused;
  if (paused) audio.pause();
  else if (current) {
    try {
      await audio.play();
    } catch {
      finish("failed");
    }
  } else next();
  pulse();
};
$("#clear").onclick = () => {
  if (confirm("清空本机待播音频？")) {
    for (const item of local.splice(0)) receipt(item, "dropped");
    pulse();
  }
};
let retry = 0;
async function fetchAudio() {
  const session = state.session;
  if (!session || paused || fetching || local.length >= 5 || Date.now() < retry) return;
  fetching = true;
  try {
    const item = await api("Business2/index", {
      task_id: session.task_id,
      session_id: session.session_id,
      reply_only: local.some((x) => x.kind === "main"),
    });
    if (session === state.session && item) enqueue(item);
    if (!item && state.data.status.last_error) retry = Date.now() + 4000;
  } catch (e) {
    retry = Date.now() + 3000;
    error(e);
  } finally {
    fetching = false;
  }
}
setInterval(() => {
  fetchAudio();
  next();
}, 650);
export function initPlayer(refresh) {
  $("#source").onchange = pulse;
  bind("#start", async () => {
    const source = val("#source");
    if (!source) {
      $("#source").focus();
      return toast("请先在播音设置中选择话术或商品");
    }
    const name = source.slice(1),
      product = source.startsWith("p") ? state.data.products.find((x) => x.name === name) : null;
    const script = source.startsWith("s") ? state.library.scripts.find((x) => x.name === name) : null;
    if (!product && !script) throw Error("内容已变更，请重新选择");
    const text = product
      ? product.stages.filter(Boolean).join("\n")
      : await api("console/script", { name: script.name, action: "read" });
    if (!text.trim()) throw Error("请先为商品填写分段话术");
    const project = {
      config_name: product?.name || script.name,
      device: "电脑浏览器",
      browser_player: true,
      huashu_youhua: text,
      live_voice_clone_id: Number(val("#voiceChoice")),
      aimode: val("#mode"),
      live_options: { limit: 6, ttl: 45, smart: false },
      product: product || {},
      zhulitext: product?.notes || state.library.product_notes || "",
      reply_enabled: true,
    };
    state.session = await api("project/add", project);
    paused = false;
    retry = 0;
    fly("scriptNode", "synthNode");
    pulse();
    fetchAudio();
    await refresh();
  });
  bind("#stop", async () => {
    const s = state.session || state.data;
    if (s.session_id) {
      if (!state.session && !confirm("确定结束正在其他设备播音的场次？")) return;
      await api("project/stop", { task_id: s.task_id || s.status.active_task_id, session_id: s.session_id });
    }
    reset();
    await refresh();
  });
  $("#comment").onsubmit = async (e) => {
    e.preventDefault();
    const text = val("#question");
    if (!text) return;
    if (!state.data.session_id) return toast("请先开播，测试回复会实际播出");
    try {
      const result = await api("sv.liveTask/submitTaskRecord", {
        task_id: state.data.status.active_task_id,
        session_id: state.data.session_id,
        name: "测试观众",
        wen: text,
        comment_type: "comment",
      });
      if (!result.reply_queued)
        throw Error(
          { duplicate: "已合并相同评论", disabled: "本场没有启用回复", full: "回复队列已满" }[
            result.reply_status
          ] || "本次评论未入队",
        );
      $("#question").value = "";
      await refresh();
    } catch (e) {
      error(e);
    }
  };
  $("#insert").onsubmit = async (e) => {
    e.preventDefault();
    const text = val("#say"),
      session = state.session,
      token = revision;
    if (!text || generating || (!session && state.data.current)) return;
    if (!session && text.length > 100) return toast("开播前单次试听最多 100 字");
    generating++;
    fly("speak", "synthNode");
    pulse();
    try {
      const item = await api(session ? "local/insert" : "local/rehearse", {
        text,
        session_id: session?.session_id,
        live_voice_clone_id: Number(val("#voiceChoice")),
      });
      if (token !== revision || session !== state.session) return;
      $("#say").value = "";
      fly("synthNode", "queueNode");
      await new Promise((resolve) =>
        setTimeout(resolve, document.body.classList.contains("quiet") ? 0 : 560),
      );
      if (token === revision && session === state.session) enqueue({ ...item, kind: "manual" });
    } catch (e) {
      error(e);
    } finally {
      generating--;
      pulse();
    }
  };
  bind("#capture", async () => {
    if (!state.session) throw Error("请先在电脑开始播音，再连接抖音直播间");
    modal(
      "抖音弹幕采集",
      '<p>使用本机 Edge 读取评论与进场消息，结束本场时自动停止。</p><label>直播间号或抖音链接<input id="roomUrl" placeholder="输入房间号或分享链接"></label><div class="row"><button id="beginCapture" class="primary">启动采集</button><button id="endCapture">停止采集</button></div>',
    );
    for (const start of [true, false])
      bind(start ? "#beginCapture" : "#endCapture", async () => {
        const session = state.session;
        if (!session) throw Error("场次已结束");
        const result = await api("console/collector", {
          session_id: session.session_id,
          room: start ? val("#roomUrl") : "",
          start,
        });
        close();
        toast(result);
      });
  });
  window.addEventListener("beforeunload", (e) => {
    if (state.session) {
      e.preventDefault();
      e.returnValue = "";
    }
  });
}
