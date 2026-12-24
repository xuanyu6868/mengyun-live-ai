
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
    dlButton(v,"音色库与克隆",()=>uni.navigateTo({url:"/pages/voice-clone/voice-clone"}))
  ]);
}
// Keep comments FIFO ahead of greetings, likes and time announcements.
function dlEnqueue(queue,item) {
  if(item.kind==="huifu") {
    const index=queue.findIndex(entry=>entry.kind!=="huifu");
    if(index<0)queue.push(item);else queue.splice(index,0,item);
    return;
  }
  const existing=queue.findIndex(entry=>entry.kind===item.kind);
  if(existing<0)queue.push(item);else queue[existing]=item;
}
let dlUntil=0,dlPending=null;
function dlResetGap() {
  dlSession++;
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
async function dlImport(script,product,low,high,gap,pitch,tone) {
  try {
    const lib=await dlPost("local/library",{});
    const entries=[{name:"读取电脑语速、音高、语调和间隔",apply:()=>{
      low.value=high.value=lib.speed;gap.value=lib.interval;pitch.value=lib.pitch;tone.value=lib.inflection;
    }}];
    if(lib.product_notes) entries.push({name:"读取电脑商品资料",apply:()=>product.value=lib.product_notes});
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
function dlSettings(v,gap,pitch,tone,cohost) {
  const text=label=>v.createElementVNode("text",{class:"dl-note"},label,1);
  const step=(ref,label,unit,min,max,amount)=>v.createElementVNode("view",{class:"dl-row"},[
    text(label+" "+ref.value+unit),
    dlButton(v,"－",()=>ref.value=Math.max(min,ref.value-amount)),
    dlButton(v,"＋",()=>ref.value=Math.min(max,ref.value+amount))
  ]);
  return v.createElementVNode("view",{class:"dl-panel"},[
    step(gap,"讲解间隔"," 秒",0,30,0.5),
    step(pitch,"内置音色音高"," Hz",-40,40,2),
    dlButton(v,"自然语调 · "+(tone.value?"开":"关"),()=>tone.value=!tone.value),
    dlButton(v,cohost.value?"编辑助播话术":"填写助播话术",()=>uni.showModal({
      title:"助播话术",editable:true,content:cohost.value,placeholderText:"留空使用默认衔接语",
      success:x=>{if(x.confirm)cohost.value=String(x.content||"").trim()}
    })),
    text(cohost.value||"选用助播音色后，每段讲解结束时播放衔接语。")
  ]);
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
