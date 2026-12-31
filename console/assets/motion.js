const paths = {
  logo: "M3 10v5 M7 6v12 M12 3v18 M17 8v9 M21 10v4",
  radio: "M9 9a4 4 0 0 0 0 6m6-6a4 4 0 0 1 0 6M6 6a8 8 0 0 0 0 12M18 6a8 8 0 0 1 0 12M12 12h.1",
  chart: "M4 4v16h16M9 15v-3m5 3V6m5 9V9",
  doc: "M6 2h8l5 5v15H5V2zM13 2v6h6M9 12h6M9 16h5",
  box: "M3 7l9-5 9 5v10l-9 5-9-5zM3 7l9 5 9-5M12 12v10M8 4l9 5",
  book: "M12 6Q7 3 2 5v15q5-2 10 1 5-3 10-1V5q-5-2-10 1v15",
  wave: "M2 10v4m4-8v12m4-15v18m4-13v8m4-11v14m4-10v6",
  gear: "M10 3h4l1 2 2 1 2-.3 2 3.4-1.6 2v2l1.6 2-2 3.3-2-.4-2 1-1 2h-4l-1-2-2-1-2 .4-2-3.3 1.5-2v-2L3 9l2-3.3 2 .3 2-1zM15.4 12a3.4 3.4 0 1 1-6.8 0 3.4 3.4 0 1 1 6.8 0",
  qr: "M3 3h6v6H3zM15 3h6v6h-6zM3 15h6v6H3zM15 15h2v2h4m-6 4h1m5 0h.1",
  phone: "M7 2h10q2 0 2 2v16q0 2-2 2H7q-2 0-2-2V4q0-2 2-2M11 18h2",
  spark: "M9 4Q10 12 2 13Q10 14 10 22Q11 14 19 13Q11 12 9 4ZM19 1v6M16 4h6",
  reload: "M20 10a8 8 0 1 0-1 7M20 4v6h-6",
  play: "M6 4v16l13-8z",
  pause: "M8 5v14M16 5v14",
  skip: "M5 5l10 7-10 7zM19 5v14",
  stop: "M5 5h14v14H5z",
  tune: "M4 7h7M16 7h4M4 17h4M13 17h7M16 7a2.5 2.5 0 1 1-5 0 2.5 2.5 0 1 1 5 0M13 17a2.5 2.5 0 1 1-5 0 2.5 2.5 0 1 1 5 0",
  volume: "M3 9h4l5-5v16l-5-5H3zM16 8a6 6 0 0 1 0 8M19 5a10 10 0 0 1 0 14",
  muted: "M3 9h4l5-5v16l-5-5H3zM16 9l6 6m0-6-6 6",
  flow: "M4 3h6v6H4zM14 15h6v6h-6zM14 6h3v5M7 13v5h3",
  layers: "M2 7l10-5 10 5-10 5zM2 12l10 5 10-5M2 17l10 5 10-5",
  chev: "M9 5l7 7-7 7",
  list: "M8 6h13M8 12h13M8 18h13M3 6h.2M3 12h.2M3 18h.2",
  chat: "M6 4h12q3 0 3 3v9q0 3-3 3h-8l-6 3 1-4q-2 0-2-3V7q0-3 3-3ZM7 10h10M7 14h6",
  mic: "M9 5a3 3 0 1 1 6 0v7a3 3 0 1 1-6 0zM5 11a7 7 0 1 0 14 0M12 18v4M9 22h6",
  power: "M12 2v9M6 5a9 9 0 1 0 12 0",
  send: "M2 10l20-8-8 20-3-9-9-3ZM11 13 22 2",
  arrow: "M4 12h16M13 5l7 7-7 7",
};
export const icon = (k) =>
  '<svg viewBox="0 0 24 24" aria-hidden="true" stroke="currentColor" fill="' +
  (k === "play" ? "currentColor" : "none") +
  '" stroke-width="' +
  (k === "logo" ? 2.9 : 1.8) +
  '" stroke-linecap="round" stroke-linejoin="round"><path d="' +
  paths[k] +
  '"/></svg>';
document.querySelectorAll("[data-i]").forEach((el) => (el.innerHTML = icon(el.dataset.i)));
const button = document.querySelector("#motion"),
  control = document.querySelector("#stage");
let enabled = localStorage.motion
  ? localStorage.motion === "on"
  : !matchMedia("(prefers-reduced-motion: reduce)").matches;
function toggle() {
  document.body.classList.toggle("quiet", !enabled);
  button.setAttribute("aria-pressed", String(enabled));
  button.querySelector("span").textContent = enabled ? "动效开启" : "动效关闭";
}
toggle();
button.onclick = () => {
  enabled = !enabled;
  localStorage.motion = enabled ? "on" : "off";
  toggle();
};
document.querySelector("#equalizer").innerHTML = Array.from(
  { length: 7 },
  (_, i) => '<b style="animation-delay:-' + i * 0.23 + 's"></b>',
).join("");

// The arrow follows the actual node geometry, including the narrow mobile layout.
export function fly(from, to) {
  const anchor = (id) => document.querySelector("#" + id + " i") || document.getElementById(id);
  const a = anchor(from),
    b = anchor(to);
  if (!enabled || document.hidden || !a?.offsetWidth || !b?.offsetWidth) return;
  const point = (el) => {
    const r = el.getBoundingClientRect();
    return [r.left + r.width / 2 - 16, r.top + r.height / 2 - 16];
  };
  const [x, y] = point(a),
    [u, v] = point(b);
  const arrow = document.createElement("div");
  arrow.className = "fly";
  arrow.innerHTML = icon("arrow");
  document.body.append(arrow);
  const animation = arrow.animate(
    Array.from({ length: 25 }, (_, i) => {
      const f = i / 24,
        arc = Math.min(85, Math.hypot(u - x, v - y) / 6);
      return {
        left: x + f * (u - x) + "px",
        top: y + f * (v - y) - arc * Math.sin(f * Math.PI) + "px",
        transform:
          "rotate(" +
          Math.atan2(v - y - arc * Math.PI * Math.cos(f * Math.PI), u - x) +
          "rad) scale(" +
          (0.66 + 0.34 * Math.sin(Math.PI * f)) +
          ")",
        opacity: Math.min(1, i / 3, (24 - i) / 3),
      };
    }),
    { duration: to === "equalizer" ? 890 : 650, easing: "cubic-bezier(.22,.65,.38,1)" },
  );
  animation.onfinish = () => {
    arrow.remove();
    if (enabled)
      b.animate(
        [
          { transform: "scale(1)" },
          { transform: "scale(1.2)", boxShadow: "0 0 0 12px #807bff22" },
          { transform: "scale(1)" },
        ],
        { duration: 420 },
      );
  };
}
const canvases = [...document.querySelectorAll("canvas.aurora")];
const stars = Array.from({ length: 125 }, () => [Math.random(), Math.random(), Math.random() * 1.2]);
function paint(canvas, t) {
  const ctx = canvas.getContext("2d"),
    w = canvas.clientWidth,
    h = canvas.clientHeight,
    d = Math.min(devicePixelRatio, 2);
  if (!w || !h) return;
  if (canvas.width !== Math.round(w * d) || canvas.height !== Math.round(h * d)) {
    canvas.width = Math.round(w * d);
    canvas.height = Math.round(h * d);
  }
  ctx.setTransform(d, 0, 0, d, 0, 0);
  ctx.clearRect(0, 0, w, h);
  const login = canvas.parentElement.classList.contains("auth-art");
  const glow = ctx.createRadialGradient(w * 0.76, h * 0.48, 5, w * 0.76, h * 0.48, w * 0.48);
  glow.addColorStop(0, "#7851efab");
  glow.addColorStop(0.5, "#4045d770");
  glow.addColorStop(1, "#38289100");
  ctx.fillStyle = glow;
  ctx.fillRect(0, 0, w, h);
  for (const [x, y, r] of stars) {
    ctx.fillStyle = "rgba(201,217,255," + (0.4 + 0.35 * Math.sin(t * 2 + x * 16 + y * 40)) + ")";
    ctx.beginPath();
    ctx.arc(x * w, y * h, r, 0, 7);
    ctx.fill();
  }
  ctx.globalCompositeOperation = "lighter";
  const start = login ? -0.12 : 0.21;
  const amplitude = (login ? 0.26 : 0.31) * (control.classList.contains("singing") ? 1.18 : 1);
  for (let layer = 0; layer < 3; layer++) {
    const grad = ctx.createLinearGradient(w * start, 0, w, 0);
    grad.addColorStop(0, "#323a8e00");
    grad.addColorStop(0.34, ["#1774ff", "#05a8ea", "#4751ff"][layer]);
    grad.addColorStop(0.72, ["#5958fc", "#955cff", "#18acfa"][layer]);
    grad.addColorStop(1, ["#ac57ec", "#e577c3", "#594aff"][layer]);
    ctx.strokeStyle = grad;
    for (let i = 0; i < 46; i++) {
      const f = i / 45;
      ctx.beginPath();
      for (let j = 0; j <= 125; j++) {
        const p = j / 125,
          x = start + p * (1 - start);
        const amp = amplitude * (1 - Math.exp(-p * 4));
        const phase = t * 0.65 + layer * 1.79;
        const y =
          0.52 +
          amp *
            (0.53 * Math.sin(8 * p + phase + f * 1.6) +
              0.39 * Math.cos(14 * p + phase * 0.7 - f * 1.3) +
              0.46 * Math.sin(f * 3 + p * 5 + phase));
        ctx.lineTo(x * w, h * y);
      }
      ctx.lineWidth = i % 15 === 0 ? 1.25 : 0.8;
      ctx.globalAlpha = 0.07 + Math.pow(f, 4) * 0.29;
      ctx.stroke();
    }
  }
  ctx.globalAlpha = 1;
  ctx.globalCompositeOperation = "source-over";
}
let last = 0,
  phase = 1;
function frame(now) {
  if (document.hidden || (!enabled && last)) return;
  if (now - last < (control.classList.contains("singing") ? 33 : 75) && last) return;
  phase += Math.min(80, now - last) * (control.classList.contains("singing") ? 0.0018 : 0.0007);
  for (const c of canvases) if (c.offsetWidth) paint(c, phase);
  last = now;
}
const resize = new ResizeObserver(() => {
  last = 0;
  frame(performance.now());
});
canvases.forEach((c) => resize.observe(c));
setInterval(() => {
  if (enabled) requestAnimationFrame(frame);
}, 40);
