import { $, all, api, el, bind, put, val, state, toast, error, time, modal, close } from "./shared.js";
import { paint, initPlayer } from "./player.js";
import { library, products, questions, settings, outputs, voices } from "./library.js";
let serial = 0,
  timer;
function schedulePoll() {
  clearTimeout(timer);
  timer = setTimeout(poll, state.data?.current ? 1400 : 4200);
}
const metrics = {
  queued: "评论入队",
  merged: "合并重复",
  ready: "回复合成",
  played: "回复播完",
  failed: "播放失败",
  muted: "静音结束",
  expired: "过期",
  full: "队满",
  dropped: "丢弃",
  skipped: "跳过",
  synthesis_failed: "合成失败",
  chars: "合成字数",
  model: "模型调用",
};
function showHistory() {
  const root = $("#history");
  root.replaceChildren();
  if (!state.data.history.length) root.append(el("p", "还没有已结束的场次"));
  for (const item of state.data.history) {
    const card = el("article"),
      details = el("details"),
      stats = el("div", "", "stats");
    for (const [key, label] of Object.entries(metrics))
      stats.append(el("span", label + " " + (item.counts[key] || 0)));
    details.append(
      el("summary", item.room + " · " + time(item.duration)),
      el("p", "高频问题　" + (item.top.map(([q, n]) => q + " × " + n).join("　") || "无")),
      stats,
    );
    card.append(
      details,
      el(
        "small",
        new Date(item.start * 1000).toLocaleString() +
          " · " +
          item.device +
          (item.priced ? " · 估算 ¥" + item.estimate : " · 未设单价"),
      ),
    );
    root.append(card);
  }
}
async function refresh(full = false) {
  const version = ++serial;
  try {
    const data = await api("local/monitor" + (full ? "" : "?compact=true"));
    if (version !== serial) return;
    state.data = { ...state.data, ...data };
    paint(state.data);
    put("#online", "服务在线");
    $("#online").classList.remove("offline");
    if (full) showHistory();
  } catch (e) {
    put("#online", "连接中断");
    $("#online").classList.add("offline");
    throw e;
  } finally {
    if (version === serial && state.token && state.data) schedulePoll();
  }
}
async function poll() {
  if (
    state.token &&
    state.data &&
    (!document.hidden || state.session) &&
    (!$("#monitor").hidden || state.session)
  ) {
    try {
      await refresh();
    } catch {}
  } else schedulePoll();
}
initPlayer(refresh);
$("#login").onsubmit = async (e) => {
  e.preventDefault();
  const form = e.target,
    submit = $("#login button");
  submit.disabled = true;
  try {
    state.token = (await api("Login/in", Object.fromEntries(new FormData(form)))).token;
    await refresh(true);
    form.reset();
    $("#auth").hidden = true;
    $("#app").hidden = false;
    products();
    for (const fn of [library, voices, settings, outputs, questions]) fn().catch(error);
  } catch (e) {
    state.token = "";
    error(e);
  } finally {
    submit.disabled = false;
  }
};
$("#logout").onclick = () => location.reload();
bind("#sync", async () => {
  await refresh(true);
  await library();
  await voices();
  toast("已刷新直播状态和音色");
});
$("#pair").onclick = () => {
  modal(
    "手机连接",
    '<img src="/pair.png" alt="手机连接二维码"><p>在手机登录页选择「更换电脑」，扫码或输入下方地址。</p><input id="address" readonly><p id="device"></p>',
  );
  $("#address").value = state.data.address;
  put("#device", "实时连接 " + state.data.status.websocket_clients + " 个");
};
$("#pricing").onclick = () => {
  modal(
    "估算单价",
    '<label>每次模型调用（元）<input type="number" min="0" id="model"></label><label>每千字语音合成（元）<input type="number" min="0" id="voice"></label><p>填 0 忽略该项，历史场次不重新计费。</p><button class="primary" id="prices">保存单价</button>',
  );
  for (const k of ["voice", "model"]) $("#" + k).value = state.data.prices[k];
  bind("#prices", async () => {
    state.data.prices = await api("local/prices", { model: val("#model"), voice: val("#voice") });
    close();
    toast("已保存单价");
  });
};
for (const b of all("nav button"))
  b.onclick = () => {
    const id = b.dataset.page;
    for (const page of all("main>section")) page.hidden = page.id !== id;
    for (const tab of all("nav button")) tab.classList.toggle("selected", tab === b);
    put("#title", b.textContent);
    window.scrollTo(0, 0);
    if (id === "sessions") {
      showHistory();
      refresh(true).catch(error);
    }
    if (id === "monitor") refresh().catch(error);
    if (id === "voices") voices().catch(error);
  };
document.addEventListener("keydown", (e) => {
  if (e.ctrlKey && e.key.toLowerCase() === "d" && !$("#app").hidden) {
    e.preventDefault();
    $("button[data-page=monitor]").click();
    $("#question").focus();
  }
});
