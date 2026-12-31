/* Run against the patched resources with uni-app and the network stubbed out. */
const fs = require("node:fs"), vm = require("node:vm"), assert = require("node:assert/strict");
const src = fs.readFileSync(process.argv[2], "utf8");
new vm.Script(src);
const start = src.indexOf("// Injected inside the uni-app closure");
const end = src.indexOf('function B(e,t={}){', start);
assert.ok(start>0 && end>start);
const noop=()=>{}, id=x=>x, vnode=(tag,props,child)=>({tag,props,child});
const hooks={}, requests=[], messages=[];
const vue={
  defineComponent:id,watch:(get,cb)=>cb(get()),
  ref:value=>({value}),computed:cb=>({get value(){return typeof cb==="function"?cb():cb.get()}}),
  unref:id,reactive:id,createElementVNode:vnode,createElementBlock:vnode,createBlock:vnode,createVNode:vnode,
  createCommentVNode:noop,createTextVNode:id,normalizeClass:items=>items.filter(x=>typeof x==="string").join(" "),
  openBlock:noop,onBeforeUnmount:noop,onUnmounted:noop,onMounted:fn=>hooks.mounted=fn,
  resolveDynamicComponent:id,toDisplayString:x=>x==null?"":String(x),
  renderList:(items,callback)=>Array.from(items||[]).map(callback),withDirectives:id,withModifiers:id,Fragment:"fragment"
};
const voices=[{id:1,name:"晓晓",built_in:true},{id:3,name:"晓涵",built_in:true,is_default:true}];
const store={setTaskId:id=>store.id=id,setBaoshiFreq:noop,startLive:()=>store.running=true};
const config={task_id:21,config_name:"门店",huashu_youhua:"今日话术",zhulitext:"套餐 29 元",
  live_voice_clone_id:1,zhuli_yinpin:3,zhuliyinpin:1,audio_interval:2,pitch:6,inflection:false,
  cohost_script:"继续看",weijinchi:"折扣",speed1:.8,speed2:1.4,huanying_enabled:false,reply_enabled:true};
const routes=[];
const ctx={
  I:"http://local",A:"ws://local/ws",L:()=>"local-secret",setTimeout,clearTimeout,clearInterval,setInterval,
  e:vue,$t:"Slider",H:()=>({user:{},fetchUserInfo:noop}),ee:()=>({start:noop}),Vt:()=>store,At:noop,
  l:x=>hooks.load=x,r:x=>hooks.show=x,s:noop,o:id,It:"Float",u:"Tab",f:"Icon",n:noop,
  uni:{navigateTo:({url})=>routes.push(url),redirectTo:({url})=>routes.push(url),navigateBack:()=>routes.pop(),showLoading:noop,hideLoading:noop,showToast:m=>messages.push(m.title),showModal:m=>messages.push(m.content),
       getStorageSync:noop,getSystemInfoSync:()=>({windowWidth:390}),downloadFile:o=>{if(o.success)o.success({statusCode:200,tempFilePath:"local://" + o.url});if(o.complete)o.complete()}},
  Bt:async()=>voices,Y:async()=>({code:1,data:config}),
  R:async(path,data)=>{requests.push({path,data});return {code:1,data:{task_id:21}}},
  B:async(path,opts)=>{requests.push({path,opts});return {code:422,msg:"验证失败"}}
};
vm.createContext(ctx);
vm.runInContext(src.slice(start,end),ctx);
function component(page) {
  const a=src.indexOf('__name:"'+page+'"'),b=src.indexOf('[["__scopeId"',a);
  return vm.runInContext('({'+src.slice(a,b-2)+')',ctx).setup({});
}
function nodes(tree){
  if(Array.isArray(tree))return tree.flatMap(nodes);
  if(!tree || typeof tree!=="object")return [];
  return [tree,...nodes(tree.child)];
}
// Exercise the actual patched live store with deterministic audio and timers.
async function realStore(){
  const a=src.indexOf('const Vt=C("live",'), b=src.indexOf(',It=c(e.defineComponent({__name:"FloatingLive"',a);
  assert.ok(a>0 && b>a);
  const jobs=new Map(), requests=[],tracks=[];
  let receive,open,close,stops=0,seq=0,plays=0,breaks=0;
  function timer(fn,delay){const id=++seq;jobs.set(id,{fn,delay});return id}
  function flush(delay){
    for(const [id,job] of [...jobs])if(job.delay===delay){jobs.delete(id);job.fn()}
  }
  const track=()=>{
    const handlers={};
    const result={handlers,play(){plays++},pause(){breaks++},stop:noop,destroy:noop,seek:noop};
    for(const key of ['Canplay','Play','Ended','Error','TimeUpdate'])result['on'+key]=cb=>handlers[key]=cb;
    tracks.push(result);return result;
  };
  const background=track();
  const socket={onMessage:cb=>{receive=cb;return ()=>{receive=null}},stop:()=>stops++};
  const bridge={stop:noop,start:()=>open(),onOpen:cb=>{open=cb;return ()=>open=null},onClose:cb=>{close=cb;return ()=>close=null}};
  const test=vm.createContext({...ctx,e:{...vue,watch:noop},C:(name,setup)=>setup(),Tt:'position',V:{clearBillingBan:noop},ee:()=>socket,Ae:()=>bridge,
    setTimeout:timer,setInterval:timer,clearInterval:id=>jobs.delete(id),clearTimeout:id=>jobs.delete(id),
    uni:{...ctx.uni,setKeepScreenOn:noop,getBackgroundAudioManager:()=>background,createInnerAudioContext:track},
    B:async(path,opts)=>{if(path.endsWith("/playback"))return {code:1};requests.push([path,opts.data]);return {code:1}},
    R:async()=>({code:1,data:{kind:'huifu',segment_text:'断线回复',mp3:'http://local/reply'}})});
  vm.runInContext(src.slice(start,end),test);
  const live=vm.runInContext(src.slice(a,b)+';Vt',test);
  vm.runInContext('dlRunId="first"',test);
  live.setTaskId(22);await live.startLive();
  assert.equal(live.deckIsRunning(),true);
  const push=(type,text)=>receive({type,content:[{mp3:'http://local/'+text,segment_text:text}]});
  push('follow_up_script_result','先讲解');
  assert.equal(live.deckSnapshot().current.text,'先讲解');
  assert.ok(live.startTime.value);
  live.setInterruptImmediately(true);
  push('huifu_result','优先插播');
  assert.ok(breaks);
  live.pausePlayback();flush(100);
  const before=plays;
  live.resumeAudio();
  assert.equal(plays,before);
  push('huifu_result','暂停期间');
  live.resumePlayback();assert.ok(plays);
  assert.equal(live.deckSnapshot().items.length,0);
  assert.equal(tracks.length,1);
  push('huifu_result','回复一');flush(100);
  assert.equal(live.deckSnapshot().current.text,'回复一');
  push('huifu_result','回复二');
  assert.equal(live.deckSnapshot().items[0].text,'回复二');
  tracks.at(-1).handlers.Ended();
  assert.equal(live.deckSnapshot().current.text,'回复二');
  tracks.at(-1).handlers.Ended();
  assert.equal(live.deckSnapshot().current.text,'先讲解');
  assert.equal(live.aiReplyCount.value,2);
  live.setInterruptImmediately(false);
  push('huifu_result','不想播');
  live.deckControl("remove",live.deckSnapshot().items[0]);
  assert.equal(live.deckSnapshot().items.length,0);
  live.deckControl("insert",{mp3:"http://local/manual",segment_text:"手动内容"});
  assert.equal(live.deckSnapshot().items[0].kind,"manual");
  live.deckControl("skip");
  assert.equal(live.deckSnapshot().current.text,"手动内容");
  tracks.at(-1).handlers.Error({});
  assert.equal(live.deckSnapshot().stats.failed,1);
  assert.equal(live.aiReplyCount.value,2);
  live.deckControl('mute');assert.equal(background.volume,0);
  live.deckControl('mute');assert.equal(background.volume,.4);
  live.setBaoshiFreq(0);await live.toggleDanmu(true);
  assert.ok(open&&close);
  live.setBaoshiFreq(60);await live.toggleDanmu(false);await live.toggleDanmu(true);
  await live.toggleDanmu(false);assert.ok(!open&&!close);
  await live.stopLive(true);
  assert.equal(stops,1);assert.equal(live.deckSnapshot(),null);
  assert.equal(requests[0][0],'/api/project/stop');
  assert.equal(requests[0][1].session_id,'first');
  assert.equal(requests[0][1].task_id,22);
  vm.runInContext('dlRunId="second"',test);
  live.setTaskId(22);await live.startLive();flush(3000);
  await new Promise(resolve=>setImmediate(resolve));
  assert.equal(live.deckSnapshot().current.kind,'huifu');
  assert.equal(live.aiReplyCount.value,0);
  receive({event:'live.stopped',session_id:'first'});assert.ok(live.deckIsRunning());
  await receive({event:'live.stopped',session_id:'second'});
  assert.equal(live.deckIsRunning(),false);
  assert.equal(requests.length,1);
}

async function draftAndComments(){
  const old=ctx.B;
  ctx.B=async(path,opts)=>{
    requests.push({path,...opts});
    return {code:1,data:path.includes("huashu")?{text:"双人套餐，欢迎来店。",used_model:true}:{reply_queued:true}};
  };
  const writer=component("script"), view=()=>nodes(writer({},[]));
  view().find(t=>t.tag==="textarea").props["onUpdate:modelValue"]("双人套餐");
  await view().find(t=>t.props?.class==="generate-btn").props.onClick();
  assert.equal(requests.pop().path,"/api/Business3/create_huashu");
  view().find(t=>t.props?.class==="dl-button").props.onClick();
  const imageText="图文套餐。".repeat(65);
  for(const image of [false,true]){
    if(image){
      const result=component("zhiliu-result");
      hooks.load({text:encodeURIComponent(imageText)});
      nodes(result({},[])).find(t=>t.props?.class==="dl-button").props.onClick();
    }
    assert.equal(routes.pop(),"/pages/live-detail/live-detail?mode=draft");
    const form=component("live-detail"),fields=()=>nodes(form({},[]));
    await hooks.load({mode:"draft"});hooks.mounted();
    await new Promise(resolve=>setImmediate(resolve));
    fields().find(t=>t.props?.class==="form-input").props["onUpdate:modelValue"]("新场次");
    await fields().find(t=>t.props?.class==="create-btn").props.onClick();
    const room=requests.pop();
    assert.equal(room.path,"/api/project/add");
    assert.equal(room.data.huashu_youhua,image?imageText:"双人套餐，欢迎来店。");
    assert.equal(room.data.zhulitext,image?"":"双人套餐");
    assert.equal(room.data.live_voice_clone_id,3);
    assert.equal(routes.pop(),"/pages/console/console");
  }
  const modal=ctx.uni.showModal;
  let send;
  ctx.uni.showModal=opts=>send=opts.success;
  const state={taskId:21,danmuCount:0};
  ctx.dlSimulate(state);
  await send({confirm:true,content:"  多少钱？  "});
  const sent=requests.pop();
  assert.equal(sent.path,"/api/sv.liveTask/submitTaskRecord");
  assert.equal(sent.data.comment_content,"多少钱？");
  assert.equal(state.danmuCount,1);
  ctx.uni.showModal=modal;
  ctx.B=old;
  messages.length=0;
}

async function main(){
  await realStore();
  ctx.dlSocket=async()=>true;
  const network=ctx.B;
  ctx.B=async(path,opts)=>path==="/api/local/status"?{code:1,data:{voices:4}}:network(path,opts);
  const modal=ctx.uni.showModal;
  ctx.uni.showModal=m=>m.title==="开播检查"?m.success({confirm:true}):modal(m);
  await draftAndComments();
  assert.equal(ctx.dlAddress("192.168.1.9"),"http://192.168.1.9:8766");
  assert.equal(ctx.dlAddress("http://10.0.0.2:8000/"),"http://10.0.0.2:8000");
  for(const address of ["http://user@10.1.1.1","12.3.4.600","127.0.0.1:70000","http://10.0.0.1/path"])assert.equal(ctx.dlAddress(address),"");
  const limited=[];
  for(let i=0;i<8;i++)ctx.dlEnqueue(limited,{kind:"huifu",remaining:2000});
  assert.equal(limited.length,6);
  limited[0].expires=0;ctx.dlPrune(limited);assert.equal(limited.length,5);
  const savedModal=ctx.uni.showModal,savedB=ctx.B;
  ctx.B=async()=>({code:1,data:{active_task_id:21,session_id:"busy",device:"甲手机"}});
  ctx.uni.showModal=m=>m.success({confirm:false});
  const prompt={huashu_youhua:"测试",live_options:{limit:6,ttl:45}};
  assert.equal((await ctx.dlLaunch(prompt,21)).code,0);
  assert.equal(prompt.takeover_session,undefined);
  ctx.uni.showModal=m=>m.success({confirm:true});
  await ctx.dlLaunch(prompt,21);
  assert.equal(requests.pop().data.takeover_session,"busy");
  ctx.B=savedB;ctx.uni.showModal=savedModal;
  const queue=[];
  for(const [kind,id] of [["huanying",0],["huifu",1],["baoshi",2],["huifu",3],["huifu",4],["huanying",5]]) {
    ctx.dlEnqueue(queue,{kind,id});
  }
  assert.deepEqual(queue.map(it=>it.id),[1,3,4,5,2]);
  assert.equal(ctx.dlHeaders("https://third.party/post").token,undefined);
  assert.equal(ctx.dlHeaders(ctx.I+"/api/sv.liveTask/submitTaskRecord").token,"local-secret");
  let late=false;
  ctx.dlAdvance(()=>late=true);ctx.dlResetGap();
  await new Promise(resolve=>setTimeout(resolve,65));
  assert.equal(late,false);
  const selected={value:null};
  await ctx.dlListen(voices[1],selected);
  assert.equal(selected.value,null);
  assert.equal(messages.pop(),"验证失败");
  assert.equal(requests.pop().path,"/api/local/preview");
  const render=component("live-detail"), tree=()=>nodes(render({},[]));
  await hooks.load({mode:"edit",task_id:21});
  hooks.mounted();
  tree().filter(t=>t.props?.class==="config-item")[1].props.onClick();
  const ax=c=>tree().filter(t=>t.props?.class?.split(" ").includes("ax-"+c));
  const values=()=>ax("num").map(t=>t.child);
  assert.ok(values().includes("2 秒")&&values().includes("6 Hz"));
  assert.equal(ax("toggle")[0].props.class,"ax-toggle");
  ax("key").at(-3).props.onClick();
  assert.ok(values().includes("2.5 秒"));
  ax("tab")[1].props.onClick();
  assert.equal(ax("sample").length,4);
  ax("sample")[0].props.onClick();
  ax("area")[0].props.onInput({detail:{value:"缺少答案"}});
  ax("save")[0].props.onClick();
  assert.ok(ax("error")[0].child.includes("答案"));
  ax("insert")[2].props.onClick();
  ax("tab")[2].props.onClick();
  ax("area")[0].props.onInput({detail:{value:"单"}});
  ax("save")[0].props.onClick();
  assert.ok(ax("error")[0].child.includes("两个字"));
  ax("cancel")[0].props.onClick();
  tree().filter(t=>t.props?.class==="config-item")[1].props.onClick();
  assert.ok(values().includes("2 秒"));
  ax("save")[0].props.onClick();
  await tree().find(t=>t.props?.class==="create-btn").props.onClick();
  assert.deepEqual(messages,[]);
  const {path,data}=requests.pop();
  assert.equal(path,"/api/project/restart");
  for(const k of ["zhulitext","huashu_youhua","audio_interval","pitch","inflection","cohost_script",
      "weijinchi","speed1","speed2","huanying_enabled","reply_enabled"])assert.equal(data[k],config[k],k);
  for(const k of ["live_voice_clone_id","zhuli_yinpin","zhuliyinpin"])assert.equal(+data[k],config[k]);
  assert.ok(store.running && store.cohostVoiceEnabled);
  // Exercise the injected component and the same state reducer used by the live store.
  const audio=ctx.dlDeckAudio();
  audio.record("main",{segment_text:"真实口播",cohost_text:"助播文案"});
  audio.select("main");
  audio.record("prefetch",{segment_text:"预取的讲解"});
  const waiting=[{text:"第一条回复",kind:"huifu"},{text:"第二条回复",kind:"huifu"}];
  Object.assign(store,{startTime:Date.now()-65000,onlineCount:128,danmuCount:132,aiReplyCount:2,
    danmuStatus:"connected",togglePlayback(){this.userPaused=!this.userPaused},
    setInterruptImmediately(enabled){this.interruptImmediately=enabled},
    stopLive(user){assert.ok(user);this.startTime=0},
    deckSnapshot:()=>audio.snapshot(waiting,"prefetch",true,false,false)});
  assert.equal(routes.at(-1),"/pages/console/console");
  assert.ok(!nodes(tree()).some(n=>n.props?.class==="dk-deck"));
  const deck=ctx.dlConsolePage(vue).setup();
  const home=component("home");
  assert.ok(nodes(home()).some(n=>n.child==="进入控制台"));
  store.setLiveId=value=>store.liveId=value;
  store.toggleDanmu=on=>store.danmuStatus=on?"connected":"disconnected";
  const lookup=cls=>nodes(deck()).find(n=>n.props?.class?.split(" ").includes(cls));
  assert.equal(lookup("dk-words").child,"真实口播");
  assert.equal(lookup("dk-answer").child,"第一条回复");
  assert.equal(lookup("dk-count").child,"3");
  audio.speaking(waiting.shift());
  assert.equal(audio.snapshot(waiting,null,false,true,false).current.text,"第一条回复");
  assert.equal(lookup("dk-answer").child,"第二条回复");
  assert.equal(audio.snapshot([],null,false,false,true).current.text,"助播文案");
  lookup("dk-next").props.onClick();
  assert.equal(lookup("dk-detail").child,"第二条回复");
  lookup("dk-shade").props.onClick();
  lookup("dk-btn").props.onClick();assert.ok(!store.userPaused);
  lookup("dk-pair").child[1].props.onClick();assert.ok(store.userPaused);
  lookup("dk-btn").props.onClick();assert.ok(!store.userPaused);
  lookup("dk-signal").props.onClick();lookup("option").props.onClick();
  assert.ok(store.interruptImmediately);lookup("dk-shade").props.onClick();
  lookup("dk-touch").props.onClick();assert.ok(store.startTime);assert.equal(routes.length,0);
  lookup("dk-signal").props.onClick();
  lookup("cancel").props.onClick();await new Promise(resolve=>setImmediate(resolve));
  assert.equal(store.danmuStatus,"disconnected");
  lookup("dk-address").props.onInput({detail:{value:"234567"}});
  lookup("cancel").props.onClick();await new Promise(resolve=>setImmediate(resolve));
  assert.equal(store.liveId,"234567");assert.equal(store.danmuStatus,"connected");
  lookup("dk-shade").props.onClick();
  lookup("end").props.onClick();lookup("cancel").props.onClick();assert.ok(store.startTime);
  lookup("end").props.onClick();lookup("danger").props.onClick();assert.equal(store.startTime,0);
  audio.reset();assert.equal(audio.snapshot([],null,true,false,false).current,null);
  assert.ok(!lookup("dk-deck"));assert.ok(lookup("ds-idle"));
  assert.ok(nodes(home()).some(n=>n.child==="新建直播间"));
  const tabs=nodes(home()).filter(n=>n.props?.class?.startsWith("ds-tab "));
  assert.equal(tabs.length,4);tabs[2].props.onClick();
  assert.equal(routes.at(-1),"/pages/console/console");
  const voicePage=component("voice-clone");
  await hooks.show();
  const visible=nodes(voicePage({},[])).map(t=>t.child);
  assert.ok(visible.includes("电脑默认") && visible.includes("试听"));
  assert.ok(!visible.includes("删除"));
  const profile=nodes(component("profile")({},[])).map(t=>t.child);
  assert.ok(profile.includes("检测电脑、实时通道与语音服务"));
  assert.ok(!profile.includes("消耗明细"));
  console.log("client_link OK");
}
main().catch(err=>{console.error(err);process.exitCode=1});
