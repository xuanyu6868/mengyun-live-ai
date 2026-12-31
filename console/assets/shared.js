export const $ = (s) => document.querySelector(s),
  all = (s) => [...document.querySelectorAll(s)];
export const put = (s, v) => ($(s).textContent = v),
  val = (s) => $(s).value.trim();
export const state = {
  token: "",
  data: null,
  voices: [],
  library: { scripts: [] },
  config: {},
  qa: {},
  session: null,
};
export function el(tag, text = "", cls = "") {
  const e = document.createElement(tag);
  e.textContent = text;
  e.className = cls;
  return e;
}
let timeout;
export function toast(text, error = false) {
  const msg = $("#msg");
  ($("#dialog").open ? $("#dialog") : document.body).append(msg);
  msg.hidden = false;
  msg.textContent = text;
  msg.style.background = error ? "#9c344b" : "";
  clearTimeout(timeout);
  timeout = setTimeout(() => (msg.hidden = true), error ? 6000 : 3400);
}
export const error = (e) => toast(e.message || "操作失败", true);
export async function api(path, body) {
  const file = body instanceof FormData;
  const response = await fetch("/api/" + path, {
    method: body ? "POST" : "GET",
    cache: "no-store",
    headers: { token: state.token, ...(file ? {} : { "Content-Type": "application/json" }) },
    body: file ? body : JSON.stringify(body),
  });
  if (response.status === 401) throw Error("登录已失效，请重新登录");
  const result = await response.json();
  if (result.code !== 1) throw Error(result.msg || result.detail || "请求失败");
  return result.data;
}
export function bind(selector, fn) {
  const b = $(selector);
  b.onclick = async (e) => {
    if (b.disabled) return;
    b.disabled = true;
    try {
      await fn(e);
    } catch (e) {
      error(e);
    } finally {
      b.disabled = false;
    }
  };
}
export function modal(title, markup) {
  put("#dialogTitle", title);
  $("#body").innerHTML = markup;
  $("#dialog").showModal();
}
export function close() {
  $("#dialog").close();
}
$("#close").onclick = close;
export const time = (s) =>
  [Math.floor(s / 3600), Math.floor(s / 60) % 60, s % 60].map((x) => String(x).padStart(2, "0")).join(":");
export function localAudio(url) {
  const p = new URL(url, location.origin).pathname;
  if (!/^\/media\/[\w.-]+$/.test(p)) throw Error("音频地址无效");
  return p;
}
