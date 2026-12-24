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
       getStorageSync:noop,getSystemInfoSync:()=>({windowWidth:390})},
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
async function main(){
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
  assert.ok(tree().some(t=>t.child==="讲解间隔 2 秒"));
  assert.ok(tree().some(t=>t.child==="内置音色音高 6 Hz"));
  assert.ok(tree().some(t=>t.child==="自然语调 · 关"));
  tree().find(t=>t.props?.class==="dl-button" && t.child[0].child==="＋").props.onClick();
  assert.ok(tree().some(t=>t.child==="讲解间隔 2.5 秒"));
  tree().find(t=>t.props?.class==="adv-btn adv-btn-cancel").props.onClick();
  tree().filter(t=>t.props?.class==="config-item")[1].props.onClick();
  assert.ok(tree().some(t=>t.child==="讲解间隔 2 秒"));
  tree().find(t=>t.props?.class==="adv-btn adv-btn-confirm").props.onClick();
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
