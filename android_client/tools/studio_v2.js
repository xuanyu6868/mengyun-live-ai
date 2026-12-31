// Shared phone navigation. A live session belongs to the Pinia store, not to a page.
function dlGo(page,replace=false){
 const url="/pages/"+page+"/"+page;
 uni[replace?"redirectTo":"navigateTo"]({url,fail:()=>uni.showToast({title:"页面打开失败，请检查安装版本",icon:"none"})})
}
function dlActiveSession(live){return !!(live.show||live.waitingForScript||live.startTime||live.deckIsRunning?.())}
function dlUI(v){
 const box=(name,children,tap)=>v.createElementVNode("view",{class:"ds-"+name,...(tap?{role:"button",onClick:tap}:{})},children);
 const txt=(name,text)=>v.createElementVNode("text",{class:"ds-"+name},String(text));
 function icon(name,tone="#b7c5dc",size=22){
   const paths={
    home:"M3 10l9-7 9 7v10H15v-6H9v6H3z",
    live:"M3 5h18v13H3zM9 21h6M10 9l5 2.5-5 2.5z",
    profile:"M16 7a4 4 0 1 1-8 0 4 4 0 1 1 8 0M4 21v-1a8 6 0 0 1 16 0v1",
    script:"M12 4H5q-2 0-2 2v13q0 2 2 2h13q2 0 2-2v-6M9 15l1-4 9-9 3 3-9 9z",
    zhiliu:"M5 4h14q2 0 2 2v12q0 2-2 2H5q-2 0-2-2V6q0-2 2-2M3 16l5-5 4 4 3-3 6 6M16 8a1.2 1.2 0 1 1-2.4 0 1.2 1.2 0 1 1 2.4 0",
    tutorial:"M12 6Q8 3 3 5v14q5-2 9 1 4-3 9-1V5q-5-2-9 1v14",
    log:"M3 7V4h18v16H3V7M7 9l3 3-3 3m6 0h4",
    plus:"M12 4v16M4 12h16",
    arrow:"M4 12h16m-6-6 6 6-6 6",
    headset:"M3 14v-2a9 9 0 0 1 18 0v2M3 13h4v7H5q-2 0-2-2zM21 13h-4v7h2q2 0 2-2z"
   };
   const svg='<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path stroke="'+tone+'" fill="none" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round" d="'+(paths[name]||dlDeckIcons[name])+'"/></svg>';
   return v.createElementVNode("view",{class:"ds-icon",style:{backgroundImage:'url("data:image/svg+xml,'+encodeURIComponent(svg)+'")',width:size+"px",height:size+"px"}},[])
 }
 return {box,txt,icon}
}
function dlTabs(v,active){
 const {box,txt,icon}=dlUI(v);
 return box("tabs",[["home","首页","home"],["live","直播间","live"],["console","控制台","dial"],["profile","我的","profile"]].map(([key,label,glyph])=>
  box("tab "+(active===key?"chosen":""),[icon(glyph,active===key?"#61f6d2":"#8694ab",23),txt("tabname",label)],()=>{if(active!==key)dlGo(key,key!=="console")})))
}
function dlHome(v,live){
 const {box,txt,icon}=dlUI(v),on=dlActiveSession(live),go=k=>()=>dlGo(k,["profile","live"].includes(k));
 const mint="#68f5d3";
 const tile=(k,text,note,glyph,tone,bg)=>box("tile "+bg,[
   box("spread",[box("stamp",[icon(glyph,tone,23)]),icon("right","#8996ae",16)]),txt("tileTitle",text),txt("caption",note)
 ],go(k));
 return box("home",[
  box("brand",[box("mark",[icon("dial","#03272a",24)]),txt("name","点蓝 AI"),box("grow",[]),box("guide",[icon("tutorial","#b9c9dc",17),txt("guideLabel","教程")],go("tutorial"))]),
  box("hero",[
   box("mode",[box("led "+(on?"on":""),[]),txt("modeLabel",on?(live.userPaused?"已暂停":live.startTime?"直播中":"正在准备"):"待开播")]),
   txt("headline",on?"直播控制台":"准备一场直播"),
   txt("description",on?"查看当前口播、评论回复和待播队列":"选择音色和话术，设置观众互动"),
   box("ribbon",[]),
   box("cta",[icon(on?"dial":"plus","#09272a",20),txt("ctaLabel",on?"进入控制台":"新建直播间")],go(on?"console":"live-detail"))
  ]),
  box("recent",[box("roomsIcon",[icon("live",mint,21)]),txt("menuTitle","我的直播间"),box("grow",[]),txt("caption","管理与复用"),icon("right","#91a5b7",16)],go("live")),
  txt("section","创作工具"),
  box("grid",[
   tile("script","AI 写话术","根据商品资料创作","script","#c4abff","purple"),
   tile("zhiliu","图生话术","识别店铺和套餐截图","zhiliu","#84caff","blue")
  ]),
  box("voice",[box("stamp",[icon("mic",mint,23)]),box("voiceBody",[txt("tileTitle","音色与克隆"),txt("caption","上传录音，试听主播声音")]),box("grow",[]),box("orb",[]),icon("right","#8996ae",16)],go("voice-clone")),
  dlTabs(v,"home")
 ])
}
function dlLogLink(v){
 const {box,txt,icon}=dlUI(v);
 return box("loglink",[box("stamp",[icon("log","#84caff",20)]),txt("menuTitle","诊断日志"),box("grow",[]),icon("right")],()=>dlGo("debug-log"))
}
function dlLiveLink(v,live){
 const {box,txt,icon}=dlUI(v);
 return box("liveLink",[icon("dial","#61f6d2",17),txt("tiny",dlActiveSession(live)?"直播中":"控制台")],()=>dlGo("console"))
}
function dlConsolePage(v){
 return v.defineComponent({__name:"console",setup(){
   At();
   const live=Vt(), ui=v.ref({sheet:"",address:live.liveId||""});
   const tryFloat=()=>{try{if(dlActiveSession(live)&&!live.systemFloatActive)live.dlShowSystemFloat?.()}catch{}};
   // Only open system float explicitly via float button; avoid covering the in-app console.
   let busy=false,stopping=false;
   function act(key,value){
     const state=ui.value;
     if(key==="back")return uni.navigateBack({fail:()=>dlGo("home",true)});
     if(key==="setup"||key==="rooms")return dlGo(key==="setup"?"live-detail":"live",true);
     if(key==="pause"){state.sheet="";live.togglePlayback()}
     if(key==="interrupt")live.setInterruptImmediately(!live.interruptImmediately);
     if(key==="sheet"){state.sheet=value;if(value==="settings")state.address=live.liveId||""}
     if(key==="read"){state.back=state.sheet==="queue";state.read=value;state.sheet="read"}
     if(key==="address")state.address=value;
     if(key==="float"){try{live.dlShowSystemFloat?.();uni.showToast({title:"已请求显示系统悬浮窗",icon:"none",duration:1500})}catch{}return}
     if(key==="voice")return dlVoiceMenu();
     if(key==="speak")return dlSpeak(live,value);
     if(["mute","skip","remove"].includes(key)){
       live.deckControl(key,value);
       state.sheet=key==="remove"?"queue":"";
       return
     }
     if(key==="simulate")return dlSimulate(live);
     if(key==="connect"){
       if(busy)return;
       const on=["connected","connecting"].includes(live.danmuStatus);
       if(!on&&!state.address.trim())return uni.showToast({title:"请先填写直播间地址",icon:"none"});
       if(!on)live.setLiveId(state.address.trim());
       busy=true;
       Promise.resolve(live.toggleDanmu(!on)).catch(()=>dlMessage("弹幕连接失败","请检查地址和网络")).finally(()=>{busy=false});
     }
     if(key==="stop"&&!stopping&&dlActiveSession(live)){
       stopping=true;
       Promise.resolve(live.stopLive(true)).then(()=>{state.sheet=""}).catch(()=>dlMessage("结束失败","请核对直播状态")).finally(()=>{stopping=false})
     }
   }
   return ()=>{
     if(!dlActiveSession(live)||live.billingStopped)return dlDeckIdle(v,act);
     const snap=live.deckSnapshot()||{items:[],current:null};
     return dlDeckRender(v,{...ui.value,...snap,waiting:!live.startTime,
       seconds:live.startTime?Math.max(0,Math.floor((Date.now()-live.startTime)/1000)):0,
       paused:live.userPaused,interrupt:live.interruptImmediately,connected:live.danmuStatus==="connected",
       connecting:live.danmuStatus==="connecting",online:live.onlineCount,comments:live.danmuCount,replies:live.aiReplyCount},act)
   }
 }})
}
function dlDeckIdle(v,act){
 const {box,txt,icon}=dlUI(v);
 return box("idle",[box("idleHead",[box("exit",[icon("right","#eaf2ff",22)],()=>act("back")),txt("idleTitle","直播控制台")]),
   box("idleContent",[box("idleArt",[]),txt("headline","当前没有直播"),txt("caption","开播后，这里会显示正在讲解的内容和下一条回复。"),
   box("cta",[icon("plus","#09272a",20),txt("ctaLabel","新建直播间")],()=>act("setup")),
   box("secondary",[txt("menuTitle","选择已有直播间")],()=>act("rooms"))])])
}
