/* Verify danmu reply pre-download (main keeps playing), instant local switch, instant resume, and LAN-first download. */
const fs = require("node:fs"), vm = require("node:vm"), assert = require("node:assert/strict");
const src = fs.readFileSync(process.argv[2], "utf8");
const start = src.indexOf("// Injected inside the uni-app closure");
const end = src.indexOf('function B(e,t={}){', start);
const noop = () => {}, id = x => x;
const jobs = new Map(), tracks = [], downloads = [];
let seq = 0, receive;
function timer(fn, delay) { const key = ++seq; jobs.set(key, { fn, delay }); return key; }
function flushAll(limit = 200) {
  let n = 0;
  while (jobs.size && n++ < limit) {
    const [key, job] = [...jobs].sort((a, b) => a[1].delay - b[1].delay)[0];
    jobs.delete(key);
    job.fn();
  }
}
function runTimersAt(delay) {
  for (const [key, job] of [...jobs]) if (job.delay === delay) { jobs.delete(key); job.fn(); }
}
const vue = {
  defineComponent: id, watch: noop, ref: value => ({ value }),
  computed: cb => ({ get value() { return cb(); } }), unref: id, reactive: id,
  createElementVNode: noop, createElementBlock: noop, createBlock: noop, createVNode: noop,
  createCommentVNode: noop, createTextVNode: id, normalizeClass: x => x, openBlock: noop,
  onBeforeUnmount: noop, onUnmounted: noop, onMounted: noop, resolveDynamicComponent: id,
  toDisplayString: String, renderList: (a, cb) => a.map(cb), withDirectives: id, withModifiers: id
};
const track = () => {
  const handlers = {};
  const t = {
    handlers, src: "", volume: 1, currentTime: 0, duration: 10, plays: 0, pauses: 0, seeks: [],
    play() { this.plays++; }, pause() { this.pauses++; }, stop: noop, destroy: noop,
    seek(p) { this.seeks.push(p); }
  };
  for (const k of ["Canplay", "Play", "Ended", "Error", "TimeUpdate"]) t["on" + k] = cb => handlers[k] = cb;
  tracks.push(t); return t;
};
const background = track();
const socket = { onMessage: cb => { receive = cb; return () => {}; }, stop: noop, status: "authenticated" };
const bridge = { stop: noop, start: noop, onOpen: () => () => {}, onClose: () => () => {} };
const store = { setTaskId: noop, setBaoshiFreq: noop, startLive: () => {}, taskId: 22, userPaused: false };
const ctx = {
  I: "http://public-tunnel:45289", A: "ws://public-tunnel:45289/ws", L: () => "tok",
  setTimeout: timer, clearTimeout: k => jobs.delete(k), clearInterval: k => jobs.delete(k), setInterval: timer,
  e: vue, $t: noop, H: () => ({ user: {} }), ee: () => socket, Vt: () => store, At: noop,
  l: noop, r: noop, s: noop, o: id, It: "Float", u: "Tab", f: "Icon", n: noop, Bt: async () => [],
  uni: {
    request(o) {
      if (o.url.startsWith("http://192.168.1.49:8766")) {
        if (o.success) o.success({ statusCode: 200, data: { ok: true } });
      } else if (o.url.includes("/health")) {
        if (o.success) o.success({ statusCode: 200, data: { ok: true, lan_base: "http://192.168.1.49:8766" } });
      }
    },
    downloadFile(o) { downloads.push(o); },
    setKeepScreenOn: noop, getBackgroundAudioManager: () => background, createInnerAudioContext: track,
    showToast: noop, showModal: noop, showLoading: noop, hideLoading: noop, getStorageSync: noop
  },
  C: (n, s) => s(), Tt: "position", V: { clearBillingBan: noop }, Ae: () => bridge,
  B: async () => ({ code: 1 }), R: async () => ({ code: 1, data: null })
};
vm.createContext(ctx);
const a = src.indexOf('const Vt=C("live",'), b = src.indexOf(',It=c(e.defineComponent({__name:"FloatingLive"', a);
vm.runInContext(src.slice(start, end), ctx);
const live = vm.runInContext(src.slice(a, b) + ";Vt", ctx);
live.setTaskId(22);

function completeDownload(urlPart, localPath) {
  const d = downloads.find(x => x.url.includes(urlPart));
  assert.ok(d, "download exists for " + urlPart);
  d.success({ statusCode: 200, tempFilePath: localPath });
  return d;
}

(async () => {
  await live.startLive();
  receive({ type: "follow_up_script_result", content: [{ mp3: "http://public-tunnel:45289/media/main1.mp3", segment_text: "主讲第一段", kind: "main" }] });
  flushAll();
  const mainDl = completeDownload("main1.mp3", "file:///local/main1.mp3");
  flushAll();
  assert.equal(new URL(mainDl.url).origin, "http://192.168.1.49:8766", "main download uses LAN");
  assert.equal(background.src, "file:///local/main1.mp3", "main plays cached local file");
  background.handlers.Canplay();
  background.handlers.Play();
  flushAll();

  const breaksBefore = background.pauses, playsBefore = background.plays;
  // 1. Danmu reply WS message arrives
  receive({ type: "huifu_result", content: [{ mp3: "http://public-tunnel:45289/media/reply1.mp3", segment_text: "回复第一条", kind: "huifu" }] });
  assert.equal(background.pauses, breaksBefore, "1) main keeps speaking while reply downloads");
  const replyDl = completeDownload("reply1.mp3", "file:///local/reply1.mp3");
  assert.equal(new URL(replyDl.url).origin, "http://192.168.1.49:8766", "reply download uses LAN origin");
  runTimersAt(200);
  runTimersAt(100);
  assert.equal(background.pauses, breaksBefore + 1, "2) main paused once reply ready");
  const activeReply = tracks.at(-1);
  assert.notEqual(activeReply, background);
  assert.equal(activeReply.src, "file:///local/reply1.mp3", "3) reply plays local cached audio");
  activeReply.handlers.Canplay();
  assert.ok(activeReply.plays >= 1, "4) reply audio plays");

  // 2. Second reply arrives while first reply is playing: prefetched, queued, no main interruption needed yet
  receive({ type: "huifu_result", content: [{ mp3: "http://public-tunnel:45289/media/reply2.mp3", segment_text: "回复第二条", kind: "huifu" }] });
  completeDownload("reply2.mp3", "file:///local/reply2.mp3");
  runTimersAt(200);
  activeReply.handlers.Ended();
  runTimersAt(100);
  const secondReply = tracks.at(-1);
  assert.equal(secondReply.src, "file:///local/reply2.mp3", "queued reply 2 plays immediately after reply 1");
  assert.ok(background.pauses === breaksBefore + 1, "main stays paused across back-to-back replies");

  // 3. Second reply ends -> main resumes immediately
  secondReply.handlers.Ended();
  assert.ok(background.plays > playsBefore, "5) main narration resumes right after last reply ends");
  assert.equal(live.deckIsRunning(), true);
  console.log("danmu switch E2E simulation OK:", JSON.stringify({ replySrc: activeReply.src, secondSrc: secondReply.src, mainSeeks: background.seeks, mainPlays: background.plays }));
  process.exit(0);
})().catch(e => { console.error(e); process.exit(1); });
