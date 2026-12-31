
// Injected inside the uni-app closure, sharing its URL, token and request helper.
let dlPlayer = null, dlTicket = 0, dlActive = null, dlGap = 0, dlSession = 0;
function dlHeaders(url) {
  const headers = {"Content-Type":"application/json"};
  if (url === I+"/api/sv.liveTask/submitTaskRecord" && L()) headers.token = L();
  return headers;
}
async function dlPost(path, data) {
  const result = await B("/api/"+path,{raw:true,method:"POST",data,
    headers:{"Content-Type":"application/json"},timeout:310000});
  if (!result || result.code !== 1) throw Error(result && result.msg || "电脑未返回结果");
  return result.data;
}
function dlMessage(title,content) {
  uni.showModal({title,content:String(content),showCancel:false});
}
function dlConfirm(title,content) {
  return new Promise(resolve=>uni.showModal({title,content,
    success:res=>resolve(!!res.confirm),fail:()=>resolve(false)}));
}
function dlStop() {
  dlTicket++;
  const current=dlPlayer;
  dlPlayer=null;
  if(dlActive) dlActive.value=null;
  dlActive=null;
  if(current) {try {current.stop()} finally {current.destroy()}}
}
function dlOnExit(){s(dlStop)}
function dlOnShow(callback){r(callback);s(dlStop)}
async function dlListen(voice,active) {
  const id=voice.id;
  const stop=dlActive===active && String(active.value)===String(id);
  dlStop();
  if(stop) return;
  const ticket=dlTicket;
  dlActive=active;
  active.value=id;
  try {
    const preview=voice.mp3two && voice.verified ? voice : await dlPost("local/preview",{id});
    if(ticket!==dlTicket) return;
    if(!preview.mp3two) throw Error("电脑没有返回试听地址");
    Object.assign(voice,preview);
    const player=dlPlayer=uni.createInnerAudioContext();
    player.onEnded(()=>{if(ticket===dlTicket) dlStop()});
    player.onError(()=>{if(ticket===dlTicket){
      dlStop();dlMessage("试听播放失败","请检查手机能否访问电脑的媒体地址，或重新检测语音服务。");
    }});
    player.src=preview.mp3two;
    player.play();
  } catch(err) {
    if(ticket===dlTicket){dlStop();dlMessage("试听失败",err.message)}
  }
}
function dlButton(v,label,onClick) {
  return v.createElementVNode("view",{class:"dl-button",onClick},
    [v.createElementVNode("text",null,label,1)],8,["onClick"]);
}
function dlVoiceActions(v,voice,refresh,active) {
  return v.createElementVNode("view",{class:"dl-row"},[
    dlButton(v,active.value===voice.id?"停止":"试听",()=>dlListen(voice,active)),
    dlButton(v,voice.is_default?"电脑默认":"设为默认",async()=>{
      if(voice.is_default || !(await dlConfirm("更改电脑默认音色",voice.name+" 将用于电脑和新建直播间，已有直播间保留原设置。")))return;
      try {
        uni.showLoading({title:"正在更新",mask:true});
        await dlPost("local/default-voice",{id:voice.id});
        await refresh();
      } catch(err){dlMessage("修改失败",err.message)}
      finally{uni.hideLoading()}
    })
  ]);
}
function dlSocket() {
  return new Promise((resolve,reject)=>{
    let ws,done=false;
    function finish(ok) {
      if(done)return;
      done=true;
      clearTimeout(timer);
      try{if(ws)ws.close({})}catch(_){}
      if(ok)resolve("已连接电脑，实时通道认证成功");
      else reject(Error("实时通道未通过，请检查电脑地址、防火墙和登录状态"));
    }
    const timer=setTimeout(()=>finish(false),8000);
    try {
      ws=uni.connectSocket({url:A,complete:()=>{}});
      ws.onOpen(()=>ws.send({data:JSON.stringify({type:"probe",token:L()}),fail:()=>finish(false)}));
      ws.onMessage(res=>{try{
        const msg=JSON.parse(res.data);
        if(msg.event==="probe.result")finish(msg.ok===true);
      }catch(_){finish(false)}});
      ws.onError(()=>finish(false));ws.onClose(()=>finish(false));
    }catch(_){finish(false)}
  });
}
function dlDiagnostics() {
  uni.showActionSheet({itemList:["电脑服务与实时通道","AI 模型","内置音色合成","GPT-SoVITS 克隆合成"],
    success:async({tapIndex:index})=>{
      uni.showLoading({title:"正在检测",mask:true});
      let result;
      try {
        if(index===0){
          const status=await B("/api/local/status",{raw:true});
          if(status.code!==1) throw Error(status.msg);
          result={ok:true,message:(await dlSocket())+"\n"+I+"\n音色 "+status.data.voices+" 个"};
        } else result=await dlPost("local/check",{service:["","model","edge","clone"][index]});
      } catch(err){result={ok:false,message:err.message}}
      finally{uni.hideLoading()}
      dlMessage(result.ok?"检测通过":"检测失败",result.message);
    }
  });
}
function dlStatusCard(v){
  return v.createElementVNode("view",{class:"dl-panel"},[
    v.createElementVNode("text",{class:"dl-title"},"电脑服务"),
    v.createElementVNode("text",{class:"dl-note"},I),
    dlButton(v,"更换电脑",dlPair),
    dlButton(v,"音色库与克隆",()=>uni.navigateTo({url:"/pages/voice-clone/voice-clone"}))
  ]);
}
// Keep comments FIFO ahead of greetings, likes and time announcements.
function dlEnqueue(queue,item) {
  dlPrune(queue);
  item.serial=++dlSerial;
  item.expires=Date.now()+Math.min(item.remaining??Infinity,dlPolicy.ttl*1000);
  if(item.expires<=Date.now()){dlCount("dropped");return}
  if(item.kind==="huifu"&&queue.filter(x=>x.kind==="huifu").length>=dlPolicy.limit){
    dlCount("dropped");return
  }
  if(item.kind==="huifu") {
    const index=queue.findIndex(entry=>entry.kind!=="huifu"&&entry.kind!=="manual");
    if(index<0)queue.push(item);else queue.splice(index,0,item);
    return;
  }
  const existing=queue.findIndex(entry=>entry.kind===item.kind);
  if(existing<0)queue.push(item);else queue[existing]=item;
}
let dlUntil=0,dlPending=null;
const dlPendingAnnounces = new Set();
function dlResetGap() {
  dlSession++;
  dlPendingAnnounces.clear();
  dlReplyRequest=null;
  dlUntil=0;
  clearTimeout(dlPending);
  dlPending=null;
}
function dlAdvance(callback) {
  const session=dlSession;
  clearTimeout(dlPending);
  dlPending=setTimeout(()=>{
    dlPending=null;
    if(session===dlSession)callback();
  },Math.max(50,dlUntil-Date.now()));
}
async function dlImport(script,product,low,high,gap,pitch,tone,selected) {
  try {
    const lib=await dlPost("local/library",{});
    const entries=[{name:"读取电脑语速、音高、语调和间隔",apply:()=>{
      low.value=high.value=lib.speed;gap.value=lib.interval;pitch.value=lib.pitch;tone.value=lib.inflection;
    }}];
    for(const item of lib.products||[])entries.push({name:"商品与问答 · "+item.name,apply:()=>{
      selected.value=item;product.value=item.notes;
      const text=item.stages.filter(Boolean).join("\n");
      if(text)script.value=text;
    }});
    if(lib.product_notes) entries.push({name:"读取电脑商品资料",apply:()=>{selected.value=null;product.value=lib.product_notes}});
    lib.scripts.forEach(item=>entries.push({name:item.name+(item.truncated?"（前 5000 字）":""),apply:()=>script.value=item.text}));
    function menu(start){
      const page=entries.slice(start,start+5);
      const more=start+5<entries.length;
      const labels=page.map(item=>item.name);
      if(more)labels.push("下一页");
      uni.showActionSheet({itemList:labels,success:async({tapIndex})=>{
        if(tapIndex===page.length)return menu(start+5);
        if(await dlConfirm(page[tapIndex].name,"替换手机当前表单中的对应内容？电脑资料保持不变。"))page[tapIndex].apply();
      }});
    }
    menu(0);
  } catch(err){dlMessage("读取失败",err.message)}
}
// Transfer drafts in memory only. A new room still requires an explicit start.
let dlDraft=null, dlRunId=null;
function dlUseScript(text,notes=""){
  const script=String(text||"").trim();
  if(!script)return;
  if(script.length>5000)return dlMessage("话术过长","请精简到 5000 字以内，或分段复制到直播间。");
  const draft={script,notes:String(notes||"").trim()};
  dlDraft=draft;
  uni.navigateTo({url:"/pages/live-detail/live-detail?mode=draft",fail:()=>{
    if(dlDraft===draft)dlDraft=null;
    dlMessage("打开直播间失败","请返回首页后重试。");
  }});
}
function dlApplyDraft(options,script,notes){
  if(options?.mode!=="draft"||!dlDraft)return;
  script.value=dlDraft.script;
  notes.value=dlDraft.notes;
  dlDraft=null;
}
function dlEndRoom(task_id,session_id){
  return B("/api/project/stop",{raw:true,method:"POST",timeout:8000,
    headers:{"Content-Type":"application/json"},data:{task_id,session_id}}).then(result=>{
    if(result.code!==1)throw Error(result.msg||"未收到关播确认");
  });
}
function dlSimulate(live){
  const id=dlRunId;
  uni.showModal({title:"测试评论",editable:true,placeholderText:"输入问题，将按本场配置生成并播放回复",
    success:async({confirm,content})=>{
      const text=String(content||"").trim();
      if(!confirm||!text||id!==dlRunId||!live.taskId)return;
      if(live.userPaused)return uni.showToast({title:"请先继续播报",icon:"none"});
      try{
        const result=await dlPost("sv.liveTask/submitTaskRecord",{task_id:live.taskId,session_id:id,
          nickname:"测试观众",comment_type:"comment",comment_content:text});
        if(id!==dlRunId)return;
        if(result.reply_queued)live.danmuCount++;
        const tips={disabled:"本场未开启评论回复",duplicate:"重复评论已合并",full:"评论队列已满",ignored:"该昵称已被忽略"};
        uni.showToast({title:result.reply_queued?"评论已加入回复队列":tips[result.reply_status]||"本场未接收评论",icon:"none"});
      }catch(err){dlMessage("发送失败",err.message)}
    }});
}
function dlLater(callback,delay){
  const session=dlSession;
  setTimeout(()=>{if(session===dlSession)callback()},delay);
}

// When a full main clip is buffered and WS is down, fetch replies only.
// The server pops each reply once and never consumes the next narration here.
let dlReplyRequest=null;
async function dlCheckReplies(task_id,dispatch){
  if(!dlRunId||dlReplyRequest||ee().status==="authenticated")return;
  const id=dlRunId, version=dlSession;
  const ticket=dlReplyRequest={};
  try{
    const result=await B("/api/Business2/index",{raw:true,method:"POST",timeout:5000,
      headers:{"Content-Type":"application/json"},data:{task_id,session_id:id,reply_only:true}});
    if(dlRunId!==id||version!==dlSession)return;
    if(result.code===409)dispatch({event:"live.stopped",session_id:id});
    else if(result.data?.kind==="huifu")dispatch({type:"huifu_result",content:[result.data]});
  }catch(_){
    // Keep the current audio playing during a temporary network failure.
  }finally{if(dlReplyRequest===ticket)dlReplyRequest=null}
}

// Local-first prefetch helpers (outer module scope only: no store-local refs here!).
const dlPrefetchCache = new Map(), dlPrefetchLoading = new Set(), dlPrefetchCbs = new Map(), dlIePending = new Set();
function dlLogTo(loc, msg) {
  try {
    uni.request({url: I + "/api/local/client-log", method: "POST",
      header: {"Content-Type": "application/json"},
      data: {level: "info", location: loc, args: [String(msg)]}});
  } catch (_) {}
}
function dlFlushPrefetch(url) {
  const cbs = dlPrefetchCbs.get(url) || [];
  dlPrefetchCbs.delete(url);
  cbs.forEach(fn => {
    try { fn(true); } catch (e) { dlLogTo("prefetch_dl_err", String(e)); }
  });
}
function dlPrefetchScript(url, cb) {
  url = String(url || "").trim();
  if (!/^https?:\/\//.test(url)) { if (cb) cb(false); return; }
  if (typeof cb === "function") {
    if (dlPrefetchCache.has(url)) { cb(true); return; }
    if (!dlPrefetchCbs.has(url)) dlPrefetchCbs.set(url, []);
    dlPrefetchCbs.get(url).push(cb);
  } else if (dlPrefetchCache.has(url) || dlPrefetchLoading.has(url)) {
    return;
  }
  if (dlPrefetchLoading.has(url)) return;
  dlPrefetchLoading.add(url);
  const t0 = Date.now();
  let tries = 0, lastReason = "";
  const attempt = () => {
    tries++;
    dlEnsureLan(() => {
      const viaLan = !!dlLanBase && dlLanFetchUrl(url) !== url;
      const download = (target, fromLan) => {
        try {
          uni.downloadFile({
            url: target,
            timeout: 18000,
            success: res => {
              if (res.statusCode === 200 && res.tempFilePath) {
                dlPrefetchCache.set(url, res.tempFilePath);
                if (dlPrefetchCache.size > 16) dlPrefetchCache.delete(dlPrefetchCache.keys().next().value);
                dlPrefetchLoading.delete(url);
                dlLogTo("prefetch_dl", JSON.stringify({ev: "ok", ms: Date.now() - t0, tries, lan: fromLan ? 1 : 0}));
                dlFlushPrefetch(url);
                return;
              }
              if (fromLan) return download(url, false);
              lastReason = "http_" + res.statusCode;
              retry();
            },
            fail: err => {
              if (fromLan) return download(url, false);
              lastReason = String((err && err.errMsg) || err || "fail").slice(0, 80);
              retry();
            }
          });
        } catch (e) {
          if (fromLan) return download(url, false);
          lastReason = String(e).slice(0, 60);
          retry();
        }
      };
      download(viaLan ? dlLanFetchUrl(url) : url, viaLan);
    });
  };
  const retry = () => {
    if (tries === 1 || tries % 3 === 0) dlLogTo("prefetch_dl", JSON.stringify({ev: "retry", ms: Date.now() - t0, tries, r: lastReason}));
    setTimeout(attempt, tries >= 8 ? 3000 : 1200);
  };
  attempt();
}
function dlAudioSrc(url) {
  url = String(url || "").trim();
  return dlPrefetchCache.get(url) || url;
}
function dlDeferLocalIe(url, retryFn) {
  if (dlIePending.has(url)) return;
  dlIePending.add(url);
  const session = dlSession;
  dlLogTo("prefetch_dl", JSON.stringify({ev: "defer_ie", cache: dlPrefetchCache.size}));
  dlPrefetchScript(url, () => {
    dlIePending.delete(url);
    if (session !== dlSession || !dlPrefetchCache.has(url)) return;
    try { retryFn(); } catch (e) { dlLogTo("prefetch_dl_err", String(e)); }
  });
}

// LAN direct media download: bypass slow public tunnel when the phone can reach the PC on Wi-Fi.
let dlLanBase = "", dlLanCheckedAt = 0, dlLanProbing = false, dlLanWaiters = [];
function dlLanFetchUrl(url) {
  if (!dlLanBase) return url;
  const m = /^https?:\/\/[^/]+(\/.*)?$/i.exec(String(url || ""));
  return m ? dlLanBase + (m[1] || "/") : url;
}
function dlEnsureLan(cb) {
  const now = Date.now();
  if (dlLanBase && now - dlLanCheckedAt < 60000) { cb(true); return; }
  dlLanWaiters.push(cb);
  if (dlLanProbing) return;
  dlLanProbing = true;
  setTimeout(() => finish(false), 1200);
  let done = false;
  const finish = (ok, base) => {
    if (done) return;
    done = true;
    dlLanBase = ok && base ? String(base).replace(/\/+$/, "") : "";
    dlLanCheckedAt = ok ? Date.now() : 0;
    dlLanProbing = false;
    const list = dlLanWaiters.splice(0);
    list.forEach(fn => { try { fn(ok); } catch (_) {} });
  };
  const probe = base => {
    if (!base) { finish(false); return; }
    try {
      uni.request({
        url: String(base).replace(/\/+$/, "") + "/health", method: "GET", timeout: 1500,
        success: res => {
          if (res && res.statusCode === 200 && res.data && res.data.ok !== false) finish(true, base);
          else finish(false);
        },
        fail: () => finish(false)
      });
    } catch (_) { finish(false); }
  };
  if (dlLanBase) { probe(dlLanBase); return; }
  try {
    uni.request({
      url: I + "/health", method: "GET", timeout: 4000,
      success: res => probe(res && res.data && res.data.lan_base),
      fail: () => finish(false)
    });
  } catch (_) { finish(false); }
}

// Download a reply/announcement locally BEFORE pausing main narration, then interrupt immediately.
function dlQueueAnnounce(queue, item, play) {
  if (dlPrefetchCache.has(item.url)) { play(); return; }
  if (dlPendingAnnounces.has(item)) return;
  dlPendingAnnounces.add(item);
  const session = dlSession, started = Date.now();
  dlPrefetchScript(item.url);
  const tick = () => {
    if (session !== dlSession) { dlPendingAnnounces.delete(item); return; }
    if (dlPrefetchCache.has(item.url)) {
      dlPendingAnnounces.delete(item);
      play();
      return;
    }
    if (queue.indexOf(item) < 0) { dlPendingAnnounces.delete(item); return; }
    if (Date.now() - started > 20000) {
      dlPendingAnnounces.delete(item);
      const index = queue.indexOf(item);
      if (index >= 0) queue.splice(index, 1);
      return;
    }
    setTimeout(tick, 200);
  };
  if (dlPrefetchCache.has(item.url)) {
    dlPendingAnnounces.delete(item);
    play();
  } else setTimeout(tick, 200);
}
function dlAddress(raw){
  let value=String(raw||"").trim().replace(/\/$/,"");
  if(!value.includes("://"))value="http://"+value;
  const hit=/^(https?):\/\/(localhost|\d{1,3}(?:\.\d{1,3}){3})(?::([0-9]{1,5}))?$/.exec(value);
  if(!hit||hit[2].split(".").some(n=>Number(n)>255)||hit[3]&&(+hit[3]<1||+hit[3]>65535))return "";
  return value+(hit[3]?"":":8766");
}
function dlOrigin(fallback){
  try{return dlAddress(uni.getStorageSync("dl_server"))||fallback}catch(_){return fallback}
}
function dlBase(){return I}
function dlPair(){
  if(dlRunId)return dlMessage("正在直播","结束直播后再更换电脑。");
  async function apply(raw){
    const origin=dlAddress(raw);
    if(!origin)return dlMessage("地址无效","请填写电脑的局域网 IP 和端口，例如 192.168.1.10:8766");
    if(origin===I)return dlMessage("当前电脑",I);
    if(!await dlConfirm("连接这台电脑？",origin+"\n请核对电脑工作台显示的地址。更换后需重新登录。"))return;
    try{
      D();H().logout();
      uni.setStorageSync("dl_server",origin);
      plus.runtime.restart();
    }catch(_){dlMessage("请重新打开应用","关闭应用后重新打开，登录前请检查电脑地址。")}
  }
  const manual=()=>uni.showModal({title:"输入电脑地址",editable:true,placeholderText:I,success:r=>{if(r.confirm)apply(r.content)}});
  uni.showActionSheet({itemList:["输入电脑 IP 和端口","扫描电脑工作台二维码"],success:r=>{
    if(!r.tapIndex)return manual();
    try{uni.scanCode({onlyFromCamera:true,success:m=>apply(m.result),fail:manual})}catch(_){manual()}
  }});
}
async function dlLaunch(data,id){
  dlStop();
  const status=await B("/api/local/status",{raw:true,timeout:8000});
  if(status.code!==1)throw Error(status.msg||"电脑服务未连接");
  const info=status.data;
  await dlSocket();
  if(info.active_task_id&&!info.session_id)throw Error("请先关闭电脑上正在运行的直播");
  const busy=info.session_id;
  if(info.public_base_url&&info.public_base_url!==I&&!await dlConfirm("请检查音频地址",
    "电脑生成的音频使用 "+info.public_base_url+"，与当前连接地址不同。请确认手机可以访问，或先试播。继续开播？"))return {code:0,msg:"已取消开播"};
  const details=[I,"实时通道已连接 · "+info.voices+" 个音色",info.model_configured?"已配置模型（可在「我的」检测）":"未配置模型，将使用本地话术及问答",
    data.huashu_youhua.length+" 字 · "+(data.reply_enabled?"评论回复开启":"评论回复关闭")];
  if(busy)details.push("正在直播："+(info.device||"其他设备")+"，继续将结束原场次。");
  if(!await dlConfirm(busy?"确认接管直播？":"开播检查",details.join("\n")))return {code:0,msg:"已取消开播"};
  data.device=uni.getSystemInfoSync().model||"安卓手机";
  data.takeover_session=busy||null;
  if(id)data.live_broadcast_config_id=id;
  const result=await R(id?"/api/project/restart":"/api/project/add",data,{raw:true});
  if(String(result.code)==="1")dlPolicy={...data.live_options};
  return result;
}
async function dlRehearse(data){
  if(dlRunId)return dlMessage("正在直播","请结束直播后再试播。");
  if(dlPlayer)return dlStop();
  if(!data.text.trim()||!data.live_voice_clone_id)return dlMessage("请先准备试播","填写话术并选择主播音色。");
  dlStop();
  const ticket=dlTicket;
  uni.showLoading({title:"正在合成试播片段",mask:true});
  try{
    const clip=await dlPost("local/rehearse",data);
    if(ticket!==dlTicket)return;
    const p=dlPlayer=uni.createInnerAudioContext();
    const end=()=>{if(ticket===dlTicket)dlStop()};
    p.onEnded(end);
    p.onError(()=>{if(ticket===dlTicket){end();dlMessage("试播失败","请核对电脑媒体地址和手机音量。")}});
    p.src=clip.mp3;p.play();setTimeout(end,30000);
    uni.showToast({title:"再次点击可停止试播",icon:"none"});
  }catch(e){if(ticket===dlTicket){dlStop();dlMessage("试播失败",e.message)}}
  finally{uni.hideLoading()}
}
let dlPolicy={limit:6,ttl:45},dlSerial=0,dlStats={},dlRecent=[];
function dlCount(event){
  dlStats[event]=(dlStats[event]||0)+1;
  if(dlRunId)B("/api/local/playback",{raw:true,method:"POST",timeout:5000,headers:{"Content-Type":"application/json"},
    data:{event,session_id:dlRunId,receipt:Date.now()+"-"+(++dlSerial)}}).catch(()=>{});
}
function dlPrune(queue){
  for(let i=queue.length-1;i>=0;i--)if(queue[i].expires<=Date.now()){queue.splice(i,1);dlCount("dropped")}
}
function dlSpeak(live,comment){
  const session_id=dlRunId;
  uni.showModal({title:comment?"回复 "+comment.name:"手动插播",editable:true,placeholderText:comment?.text||"输入要播出的内容，最多 300 字",
    success:async({confirm,content})=>{
      const text=String(content||"").trim();
      if(!confirm||!text||session_id!==dlRunId)return;
      if(text.length>300||live.userPaused)return dlMessage("暂不能插播","请检查字数并确保直播未暂停。");
      try{
        const clip=await dlPost("local/insert",{session_id,text});
        if(session_id===dlRunId&&!live.userPaused)live.deckControl("insert",clip);
      }catch(e){dlMessage("插播失败",e.message)}
    }});
}
async function dlVoiceMenu(){
  const session_id=dlRunId;
  try{
    const voices=await Bt(1,100);
    function page(offset){
      const part=voices.slice(offset,offset+5),labels=part.map(v=>v.name);
      if(voices.length>offset+5)labels.push("下一页");
      uni.showActionSheet({itemList:labels,success:async({tapIndex})=>{
        if(tapIndex===part.length)return page(offset+5);
        try{
          const result=await dlPost("local/voice",{id:part[tapIndex].id,session_id});
          dlMessage("本场主播已切换",result.name+" 将用于新合成的讲解，已排队的音频保持原音色。");
        }catch(e){dlMessage("切换失败",e.message)}
      }});
    }
    page(0);
  }catch(e){dlMessage("读取音色失败",e.message)}
}
