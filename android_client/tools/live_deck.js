// The same visual tree is used by the uni-app component and the offline UI demo.
const dlDeckIcons={
 back:"M15 5l-7 7 7 7", right:"M9 5l7 7-7 7", close:"M6 6l12 12M6 18L18 6",
 sliders:"M4 7h8m5 0h3M4 17h3m5 0h8M17 7a2.5 2.5 0 1 1-5 0 2.5 2.5 0 1 1 5 0M12 17a2.5 2.5 0 1 1-5 0 2.5 2.5 0 1 1 5 0",
 clock:"M21 12a9 9 0 1 1-18 0 9 9 0 1 1 18 0M12 7v5l3 2",
 people:"M15 20v-2a4 4 0 0 0-4-4H7a4 4 0 0 0-4 4v2M13 7a4 4 0 1 1-8 0 4 4 0 1 1 8 0M17 4q5 3 0 7m0 3q4 1 4 6",
 chat:"M6 4h12a3 3 0 0 1 3 3v8a3 3 0 0 1-3 3h-7l-6 3v-3q-2 0-2-3V7a3 3 0 0 1 3-3M7 10h10m-10 4h6",
 reply:"M10 5L3 11l7 6v-4c5 0 8 1 11 6 0-8-4-11-11-11z",
 mic:"M9 5a3 3 0 0 1 6 0v7a3 3 0 0 1-6 0zM5 11a7 7 0 1 0 14 0M12 18v4M9 22h6",
 queue:"M3 6h12M3 11h12M3 16h7M15 14v7l6-3.5z", tick:"M5 12l4 4 10-10",
 pause:"M8 5v14M16 5v14",play:"M6 4v16l13-8z",stop:"M6 6h12v12H6z",
 dial:"M3 10v4M7.5 5v14M12 2v20M16.5 7v10M21 10v4"
};
function dlDeckTime(seconds){
 return [Math.floor(seconds/3600),Math.floor(seconds/60)%60,seconds%60].map(v=>String(v).padStart(2,'0')).join(':')
}
function dlDeckRender(v,s,act){
 const h=(tag,c,k,click,style)=>v.createElementVNode(tag,{class:"dk-"+c,...(click?{onClick:click,role:"button"}:{}),...(style?{style}:{})},k);
 const box=(c,k,click)=>h("view",c,k,click),txt=(c,t)=>h("text",c,String(t));
 function ic(key,color="#a4afc4",size=18){
   const solid=["play","stop"].includes(key);
   const path=dlDeckIcons[key];
   const svg='<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path stroke="'+color+'" fill="'+(solid?color:"none")+'" stroke-linejoin="round" stroke-linecap="round" stroke-width="'+(key==="pause"?4:1.85)+'" d="'+path+'"/></svg>';
   return h("view","icon",[],null,{backgroundImage:'url("data:image/svg+xml,'+encodeURIComponent(svg)+'")',width:size+"px",height:size+"px"});
 }
 const mint="#57f5d0",violet="#bea7ff",muted="#a4afc4";
 const labels={manual:"手动插播",main:"主播讲解",huifu:"评论回复",huanying:"欢迎",guanzhu:"关注",dianzan:"点赞",baoshi:"报时",cohost:"助播"};
 const name=item=>labels[item.kind]||"互动";
 const copy=item=>item.text||"此段音频未提供文案";
 const open=(key,data)=>()=>act(key,data);
 const equal=()=>box("eq", [1,2,3,4,5].map(n=>box("bar b"+n,[])));
 const reply=s.items.find(a=>a.kind==="huifu");
 const itemRow=(item,i)=>box("item",[
    txt("idx",String(i+1).padStart(2,"0")),
    txt("kind "+(item.kind==="huifu"?"violet":item.kind==="main"?"green":"neutral"), name(item).replace('评论回复','回复').replace('主播讲解','讲解')),
    txt("line",copy(item)),ic("right","#718096",15)
 ],open("read",item));
 const info=(key,title,value)=>box("stat",[box("cap",[ic(key,muted,15),txt("hint",title)]),txt("number",value)]);
 const data=s.current;
 const text=data?copy(data):s.paused?"恢复后继续播报":"正在等待下一段音频…";
 const part=s.items.slice(0,3);
 const phase=s.paused?"已暂停":data?(data.kind==="huifu"?"正在回复":data.kind==="main"?"正在讲解":data.kind==="cohost"?"助播中":"正在互动"):"准备播报";
 const state=s.connected?"弹幕已连接":s.connecting?"弹幕连接中":"弹幕未连接";
 const view=[
  box("nav",[
    box("touch",[ic("back","#edf3fc",23)], open("back")),
    txt("title","直播控制台"),
    box("touch",[ic("sliders","#edf3fc",22)],open("sheet","settings"))
  ]),
  box("body",[
   box("space",[
     box("room",[box("dot "+(s.paused?"dim":""),[]),txt("status",s.waiting?"准备中":s.paused?"暂停中":"直播中"),txt("timer",dlDeckTime(s.seconds))]),
     box("signal "+(s.connected?"ok":""),[box("signalBars",[1,2,3,4].map(i=>box("signalBar b"+i,[]))),txt("connection",state)],open("sheet","settings"))
   ]),
   box("air "+(s.paused||!data?"still":""),[
     box("airTop",[box("row",[equal(),txt("onair",s.muted?"已静音":phase)]),box("row",[ic("mic","#adc4d2",15),txt("voice",data?name(data):"语音播报")])]),
     txt("words",text),box("wave",[])
   ],data?open("read",data):null),
   box("next",[
     box("space",[box("row",[ic("reply",violet,19),txt("nextTitle","下一条回复")]),
      reply?box("row",[ic("tick",violet,15),txt("ready","已就绪")]):txt("ready","等待中")]),
     txt("answer"+(reply?"":" empty"),reply?copy(reply):s.paused?"恢复播报后，新的回复会显示在这里。":"收到已合成的评论回复后，将在这里显示。")
   ],reply?open("read",reply):null),
   box("stats",[info("people","当前在线",s.online),info("chat","累计弹幕",s.comments),info("reply","回复播完",s.replies)],open("sheet","tools")),
   box("space queueHead",[
     box("row",[ic("queue","#e0e7f5",20),txt("sub","待播队列"),txt("count",s.items.length)]),
     box("row all",[txt("allText","查看全部"),ic("right",muted,14)],open("sheet","queue"))
   ]),...part.map(itemRow),...(part.length?[]:[txt("blank","暂无待播音频")])
  ]),
  box("actions",[box("btn primary",[ic(s.paused?"play":"pause","#092621",19),txt("btnText",s.paused?"继续播报":"暂停播报")],open(s.paused||!s.items.length?"pause":"sheet","pause")),
  box("btn end",[ic("stop","#ff8999",18),txt("btnText","结束直播")],open("sheet","stop"))])
 ];
 if(s.sheet){
   const heading={tools:"现场操作",settings:"直播设置",queue:"待播队列",read:s.read?name(s.read):"播报详情",pause:"暂停播报？",stop:"结束本场直播？"}[s.sheet];
   const panel=[box("space",[txt("sheetTitle",heading),box("touch",[ic("close","#d5ddec",21)],open("sheet",""))])];
   if(s.sheet==="queue")panel.push(txt("help","仅显示手机已收到的音频。新的评论回复会优先排队。"),...s.items.map(itemRow),...(s.items.length?[]:[txt("blank","暂无待播音频")]));
   if(s.sheet==="tools"){
     const action=(title,key,obj)=>box("btn cancel",[txt("btnText",title)],open(key,obj));
     panel.push(txt("help","评论回复播完 "+s.replies+" 条 · 播放失败 "+(s.stats?.failed||0)+" 条 · 排队丢弃 "+(s.stats?.dropped||0)+" 条"),
       box("pair",[action(s.muted?"恢复声音":"静音","mute"),action("跳过当前","skip")]),
       box("pair",[action("手动插播","speak"),action("切换主播","voice")]),
       txt("detail","最近弹幕"),txt("help","点选评论可手动输入回复。最多显示最近 20 条。"),
       ...(s.recent||[]).map(item=>box("space option",[txt("line",item.name+" · "+item.text),txt("optionValue","回复")],open("speak",item))),
       ...(!s.recent?.length?[txt("blank","还没有收到弹幕")]:[]));
   }
   if(s.sheet==="settings"){
     panel.push(box("btn primary alone",[txt("btnText","现场操作 · 弹幕与插播")],open("sheet","tools")));
     panel.push(box("space option",[txt("sub","AI 回复立即插播"),box("switch "+(s.interrupt?"enabled":""),[box("knob",[])])],open("interrupt")),
       txt("help",s.interrupt?"新回复可以打断当前讲解。":"当前讲解播完后，再播放评论回复。"),
       box("space option",[txt("sub","弹幕连接"),txt("optionValue",state)]),
       v.createElementVNode("input",{class:"dk-address",placeholder:"抖音直播间链接或房间号",value:s.address||"",disabled:s.connected||s.connecting,onInput:event=>act("address",String(event.detail.value||""))},null),
       box("btn cancel alone",[txt("btnText",s.connected||s.connecting?"断开弹幕":"连接弹幕")],open("connect")),
       txt("help","修改直播间地址前，请先断开弹幕连接。"),
       box("btn primary alone",[txt("btnText","显示系统悬浮窗")],open("float")),
       txt("help","把「AI直播中」悬浮窗显示到抖音等其他应用上层。"),
       box("btn cancel alone",[txt("btnText","发送测试评论")],open("simulate")),
       txt("help","无需连接抖音。按本场设置生成并播放，可能调用电脑配置的模型。"),
       box("btn primary alone",[txt("btnText","完成")],open("sheet","")));
   }
   if(s.sheet==="pause")panel.push(txt("detail","暂停会清空当前待播队列。继续播报时，已清空的回复不会补播。"),
     box("pair",[box("btn cancel",[txt("btnText","取消")],open("sheet","")),box("btn primary",[txt("btnText","确认暂停")],open("pause"))]));
   if(s.sheet==="stop")panel.push(txt("detail","播报和弹幕互动将停止，待播队列会清空。"),
     box("pair",[box("btn cancel",[txt("btnText","取消")],open("sheet","")),box("btn danger",[txt("btnText","确认结束")],open("stop"))]));
   if(s.sheet==="read")panel.push(txt("detail",copy(s.read)),
     ...(s.read.serial&&s.items.some(x=>x.serial===s.read.serial)?[box("btn danger alone",[txt("btnText","移出待播队列")],open("remove",s.read))]:[]),box("btn cancel alone",[txt("btnText",s.back?"返回队列":"关闭")],open("sheet",s.back?"queue":"")));
   view.push(box("shade",[],open("sheet","")),box("sheet",panel))
 }
 return box("deck",view)
}
// Native integration. Keep strings only, never media URLs in the view tree.
function dlDeckAudio(){
 const known=new Map();
 let main=null,announce=null,serial=0;
 return {
   reset(){known.clear();main=announce=null},
   record(url,item){
     known.set(url,{serial:"main"+(++serial),kind:"main",text:String(item.segment_text||item.voice_text||""),cohost:String(item.cohost_text||"")});
     if(known.size>12)known.delete(known.keys().next().value);
   },
   match(url,id){return known.get(url)?.serial===id},
   select(url){main=known.get(url)||{kind:"main",text:""}},
   speaking(item){announce={kind:item.kind,text:item.text||""}},
   clear(){announce=null},
   snapshot(queue,prefetched,active,reply,assistant){
     const items=queue.map(item=>({serial:item.serial,kind:item.kind,text:item.text||""}));
     if(prefetched)items.push(known.get(prefetched)||{kind:"main",text:""});
     const current=reply?announce:assistant?{kind:"cohost",text:main?main.cohost:""}:active?main:null;
     return {current,items}
   }
 }
}
