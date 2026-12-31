"""Guarded edits for the uni-app bundle shipped by the original Android client."""





from pathlib import Path








def apply(script):


    def once(before, after):


        nonlocal script


        if script.count(before) != 1:


            raise ValueError(f"联动补丁定位失败 ({script.count(before)}) {before[:70]}")


        script = script.replace(before, after)





    def section(first, last, replacement):


        start = script.index(first)


        end = script.index(last, start + len(first))


        if script.count(first) != 1 or end - start > 3000:


            raise ValueError(f"联动补丁区间错误 {first[:70]}")


        once(script[start:end], replacement)





    # Network errors, playback and authenticated comment fallback.


    once(


        "r?e(o):o&&0===o.code",


        'o&&o.code===0&&o.data==null?t(new Error(o.msg||"操作失败")):r?e(o):o&&0===o.code',


    )


    once(


        'this._fetch(this.submitUrl,{method:"POST",headers:{"Content-Type":"application/json"}',


        'this._fetch(this.submitUrl,{method:"POST",headers:dlHeaders(this.submitUrl)',


    )


    once('s=r.length>4?r.slice(0,4).join(""):i', "s=i")


    section(


        "function(e){const t=W.findIndex((t=>t.kind===e.kind))",


        "}({url:e,kind:s})",
        'function(e){dlEnqueue(W,e);dlQueueAnnounce(W,e,vt)',
    )


    once(


        's=i in xe?i:"huanying";if(o.mp3)',


        's=i in xe?i:"huanying";if(o.status===3)return uni.showToast({title:o.fail_txt||"互动合成失败",icon:"none"});if(o.mp3)',


    )


    once(


        "function vt(){if(q)return;",


        'function vt(){if(q)return;if(we){if(!W.length||W[0].kind!=="huifu"){pt=true;return}$e()}',


    )
    once("mt>3&&he&&!F&&!k.value&&!Q", 'mt>3&&e.kind!=="huifu"&&e.kind!=="manual"&&he&&!F&&!k.value&&!Q')
    once(


        "ge&&x.value?function(e){const t=()=>{we=!1,$e();",


        'ge&&x.value&&!W.some(x=>x.kind==="huifu")?function(e){const t=()=>{we=!1,$e();',


    )


    # A late prefetch, an announcement ending or a watchdog tick must not skip the gap.


    section(


        "const e=()=>{if(he){if(pt)return W.length>0?",


        "ge&&x.value&&!W.some(",


        "const e=()=>{if(!he)return;dlUntil=Date.now()+dlGap;if(W.length)return vt();pt=false;ut()};",


    )


    section(


        "function ut(){if(he&&!F)if(k.value)",


        "function ht(e){if(he&&q)",


        'function ut(){if(!he||F||we||q||k.value)return;dlAdvance(()=>{if(!he||F||we||q||k.value)return;if(pe){const e=pe,t=me,o=ve;pe=null;me="";ve="";Ie(e,t,o)}else Ve()})}',


    )


    once(


        'he?F||q?(n("log","at stores/live.ts:990"',


        'he?F||q||we||Date.now()<dlUntil?(n("log","at stores/live.ts:990"',


    )


    once("if(D=0,he=!0,pe=null", "if(++ae,dlAudio.reset(),dlResetGap(),D=0,he=!0,pe=null")


    once("zt(),he=!1,pe=null", "zt(),++ae,++dlClip,dlAudio.reset(),dlResetGap(),he=!1,pe=null")


    once(


        'try{Et(!1)}catch{}}else n("log","at stores/live.ts:189"',


        'try{Et(!1)}catch{}if(!F&&!q&&!we)vt()}else n("log","at stores/live.ts:189"',


    )





    once("45 秒超时自动转 HTTP 兜底", "3 秒超时自动转 HTTP 兜底")


    once("45 秒未收到第一条话术 WS 推送", "3 秒未收到第一条话术 WS 推送")


    once("ie||Ve())}),45e3)", "ie||Ve())}),3e3)")


    once("c.value.map((e=>e.url||e.local))", "c.value.map((e=>e.local))")


    # Script writing is synchronous HTTP. Do not consume the first live WS clip.


    once("i.start(),d=i.onMessage(h)", "d=null")


    section(


        "const t=await Q(e);t&&t.length>0?",


        "}catch(t){s.value=!1,uni.showToast",


        'const t=await dlPost("Business3/create_huashu",{text:e});a.value=t.text;l.value=true;s.value=false;uni.showToast({title:t.used_model?"生成完成":"模型未回复，已使用本地模板",icon:"none"})',


    )


    once('Rt="不使用"', 'Rt="跟随主播"')


    once("e.toDisplayString(Rt)),x.value?", 'e.toDisplayString("不使用")),x.value?')


    # Both pickers and the voice management screen use the server's real catalogue.


    section(


        'const o=await R("/api/Business1/sinitiate"',


        "}(i.value.trim(),r.value.trim(),s.value)",


        'return dlPost("Business1/sinitiate",{name:e,huashu_youhua:t,mp3url:n})',


    )


    once("克隆任务已提交，请稍后刷新查看结果", "合成验证通过，可点击试听")


    once("克隆中...", "正在合成验证…")


    once("请先上传 mp3 文件", "请先上传 3 至 10 秒的录音")


    once("}}p();let m=null,v=0;", "}}dlOnShow(p);let m=null,v=0;")


    once("g(),N&&(N.destroy(),N=null)", "dlStop(),g(),N&&(N.destroy(),N=null)")


    once(


        "e.toDisplayString(u(t.status))",


        'e.toDisplayString(t.built_in?"内置":t.status===3?"待验证":u(t.status))',


    )


    section(


        "t.mp3two?(e.openBlock()",


        'e.createElementVNode("view",{class:e.normalizeClass(["btn-delete"',


        'dlVoiceActions(e,t,p,E),t.built_in||t.desktop?e.createCommentVNode(""):',


    )
    once('__name:"live-detail",setup(t){At();','__name:"live-detail",setup(t){At();dlOnExit();')
    once("function M(){if($)", "function M(){dlStop();if($)")


    section(


        "function F(e){const t=D(e);if(String(B.value)", "function P(){M()", "function F(e){dlListen(e,B)}"


    )


    once(


        "O.value=await Bt(1,100)",


        "O.value=await Bt(1,100);if(!y.value&&!v.value){const chosen=O.value.find(x=>x.is_default);if(chosen){w.value=chosen;y.value=D(chosen)}}",


    )


    for name in ("b", "E"):


        old = "e.toDisplayString(t.name),1),String(" + name + ".value)===String(D(t))?"


        once(


            old,


            old.replace(


                "1),String",


                '1),dlButton(e,B.value===D(t)?"停止":"试听",e.withModifiers(()=>F(t),["stop"])),String',


            ),


        )


    once("w.value=e,y.value=D(e),A.value=!1", "M(),w.value=e,y.value=D(e),A.value=!1")


    once("k.value=e,b.value=D(e),_.value=!1", "M(),k.value=e,b.value=D(e),_.value=!1")


    once("N.value=e,E.value=D(e),x.value=!1", "M(),N.value=e,E.value=D(e),x.value=!1")

    for ref in ("fe","he"):
        once(ref+'.value=Math.round(10*(e>5?e/100:e))/10',ref+'.value=Math.round(100*(e>5?e/100:e))/100')
        once('Math.round(10*'+ref+'.value)/10','Math.round(100*'+ref+'.value)/100')
    # Project-specific settings must survive editing, clearing and restarting a room.


    once("fe.value=1.3,he.value=1.3", "fe.value=1,he.value=1")


    once("fe=e.ref(1.3),he=e.ref(1.3)", "fe=e.ref(1),he=e.ref(1)")


    once(


        'me=e.ref(0),ve=e.ref(""),ge=e.ref(',


        'me=e.ref(0),ve=e.ref(""),dlPitch=e.ref(0),dlTone=e.ref(true),dlCo=e.ref(""),ge=e.ref(',


    )


    once('e.zhulitext=""', "e.zhulitext=V.value.trim()")


    once(


        'V.value=o.zhulitext??o.customer_desc??""',


        'V.value=o.zhulitext??o.product_notes??o.customer_desc??""',


    )


    once(


        "e.audio_interval=me.value,ve.value.trim()&&(e.weijinchi=ve.value.trim())",
        "e.audio_interval=Number(me.value)||0,e.weijinchi=ve.value.trim(),e.pitch=dlPitch.value,e.inflection=dlTone.value,e.cohost_script=dlCo.value,e.live_options={...axOptions.value}",
    )


    once(


        've.value=o.weijinchi??o.banned_words??""',
        've.value=o.weijinchi??o.banned_words??"",me.value=Number(o.audio_interval)||0,dlPitch.value=Number(o.pitch)||0,dlTone.value=o.inflection!==false,dlCo.value=o.cohost_script||"",axOptions.value={...axOptions.value,...(o.live_options||{})}',
    )


    once("i.cohostVoiceEnabled=!!E.value", "dlGap=1000*Number(me.value||0),i.cohostVoiceEnabled=!!E.value")
    anchor = 'e.createElementVNode("view",{class:"config-header"},[e.createVNode(r,{name:"bolt"})'


    once(


        anchor,


        'dlButton(e,"从电脑读取话术、商品或声音参数",()=>dlImport(T,V,fe,he,me,dlPitch,dlTone)),' + anchor,


    )


    section('default:"&昵称&{家人|宝宝}，#答案#', ',hint:"用 #答案#', 'default:"#答案#"')


    once("for(const n of ge.value)if(n.text.trim()){", "for(const n of ge.value){")


    once(


        "e[n.key]=JSON.stringify({text:n.text,pin:String(t)})",


        'e[n.key]=JSON.stringify({text:n.text,pin:String(t)});if(n.key==="huifu")e.reply_enabled=t>0',


    )


    once('const se=[{label:"欢迎"', 'const se=e.reactive([{label:"欢迎"')


    once('value:"time",checked:!0}],ae=e.ref', 'value:"time",checked:!0}]),ae=e.ref')


    once(


        'const l={huanying:["huanying"',


        'se[0].checked=o.huanying_enabled!==false;se[1].checked=o.reply_enabled!==false;se[2].checked=o.baoshi_enabled!==false;const l={huanying:["huanying"',


    )


    once(


        'e.zhuliyinpin=E.value||"";',


        'e.zhuliyinpin=E.value||"";e.interaction_settings=true;e.aimode=K.value;e.huanying_enabled=se[0].checked;e.baoshi_enabled=se[2].checked;',


    )


    once("e.reply_enabled=t>0", "e.reply_enabled=se[1].checked&&t>0")


    once("i.setBaoshiFreq(a)", "i.setBaoshiFreq(se[2].checked?a:0)")


    section(


        'Z=[{label:"全自由"',


        "Q=e.computed((()=>K.value))",


        'Z=[{label:"按原文",value:"原文"},{label:"本地轮换",value:"轮换"},{label:"AI 改写",value:"全拟人"}],K=e.ref("轮换"),',


    )


    section(


        'function ie(){te.value="【你是谁】',


        "const re=e.ref(!1);",


        'function ie(){te.value="像在店里招呼客人，句子简短，保留原有价格和使用条件。不要虚构优惠。"}',


    )


    once('class:"qr-title"},"全拟人"', 'class:"qr-title"},"AI 改写"')


    once(


        "模式说明：全拟人模式文案更贴近真实，刚开始需要更长时间",


        "首轮按原文讲解，之后使用电脑模型调整表达。模型不可用时改用本地轮换。",


    )


    once('key:"huifu",label:"4. 回复语",text:"",freq:60', 'key:"huifu",label:"4. 回复语",text:"",freq:1')


    once(
        'if(!Number.isNaN(t)){const n="baoshi"===e.key?de:ue;',


        'if(!Number.isNaN(t)){if(e.key==="huifu"){e.freq=t>0?1:0;continue}const n="baoshi"===e.key?de:ue;',


    )


    once(
        "function ye(){ce.value=!1}",


        """function ye(){ce.value=!1}
    const axOptions=e.ref({smart:true,bridge:true,ttl:45,limit:6});
    const axUI=e.ref({}),dlProduct=e.ref(null);
    let dlRestore=()=>{};


    function dlOpen(advanced){
      axUI.value={tab:0,error:"",open:""};
      const refs=advanced?[fe,he,me,dlPitch,dlTone,dlCo,ve,ge,axOptions]:[ae,K,te,ge];
      const saved=JSON.parse(JSON.stringify(refs.map(ref=>ref.value)));


      const checked=se.map(item=>item.checked);


      dlRestore=()=>{


        refs.forEach((ref,index)=>ref.value=saved[index]);


        se.forEach((item,index)=>item.checked=checked[index]);


        if(advanced)ye();else le();


      };


      if(advanced)ce.value=true;else G.value=true;


    }""",


    )


    once("n[8]||(n[8]=e=>G.value=!0)", "n[8]||(n[8]=e=>dlOpen(false))")


    once("n[9]||(n[9]=e=>ce.value=!0)", "n[9]||(n[9]=e=>dlOpen(true))")


    for dialog in ("le", "ye"):


        for button in ("adv-btn adv-btn-cancel", "adv-close-btn", "adv-backdrop"):


            anchor = 'class:"' + button + '",onClick:'


            once(anchor + dialog + "}", anchor + "dlRestore}")
    once('ge.value.forEach((e=>{e.text=e.default}))', """ge.value.forEach(item=>{
      item.default=item.text=({huanying:"欢迎&昵称&，有什么想问的可以打在评论区。",
        guanzhu:"谢谢&昵称&的关注！",dianzan:"谢谢&昵称&的点赞。",
        huifu:"#答案#",baoshi:"现在是@时间@。"})[item.key]
    })""")
    # Replace the entire advanced dialog, leaving the original basic dialog intact.
    first = 'ce.value?(e.openBlock(),e.createElementBlock("view",{key:2,class:"adv-overlay"}'
    start = script.index(first)
    end = script.index(':e.createCommentVNode("",!0),e.createVNode(s)])}}}),', start)
    if script.count(first) != 1 or not 3000 < end-start < 9000:
        raise ValueError("无法定位原高级设置")
    once(script[start:end], """ce.value?dlAdvanced(e,{ui:axUI.value,low:fe,high:he,gap:me,pitch:dlPitch,
         tone:dlTone,cohost:dlCo,blocked:ve,rules:ge,switches:se,options:axOptions.value,
         cancel:dlRestore,confirm:ye})""")
    once('onClick:e=>t.checked=!t.checked', '''onClick:()=>{
      t.checked=!t.checked;
      const item=ge.value.find(r=>r.key===({welcome:"huanying",reply:"huifu",time:"baoshi"})[t.value]);
      if(item&&t.checked&&!item.freq)item.freq=t.value==="reply"?1:t.value==="time"?120:60
    }''')
    # No local account provisioning, credits or billing.


    section(


        'e.createElementVNode("view",{class:"mode-tabs"}',


        'e.createElementVNode("view",{class:"form-item"}',


        'e.createElementVNode("text",{class:"dl-title"},"使用电脑配置的账号登录"),',


    )


    section(


        'e.createElementVNode("view",{class:"balance-card gradient-card"}',


        'e.createElementVNode("view",{class:"stat-row glass-card",onClick:p}',


        "dlStatusCard(e),",


    )


    once('class:"stat-row glass-card",onClick:p', 'class:"stat-row glass-card",onClick:dlDiagnostics')


    once('class:"stat-label"},"消耗明细"', 'class:"stat-label"},"检测电脑、实时通道与语音服务"')


    section(


        's.value?(e.openBlock(),e.createElementBlock("view",{key:0,class:"recharge-overlay"',


        'e.createVNode(_,{active:"profile"})',


        "",


    )


    once(


        'function m(e){uni.showToast({title:"功能开发中",icon:"none"})}',


        'function m(){dlMessage("本地账号","账号和密码由电脑端配置。更改后请退出并重新登录。")}',


    )


    once("n[2]||(n[2]=e=>m())", 'n[2]||(n[2]=e=>uni.navigateTo({url:"/pages/tutorial/tutorial"}))')


    once(


        "n[3]||(n[3]=e=>m())",


        'n[3]||(n[3]=e=>dlMessage("点蓝 AI · 本地版","电脑生成话术与语音，手机采集弹幕并播放。"))',


    )


    section(


        'e.createElementVNode("view",{class:"room-card room-card-inactive"}',


        'E.value?(e.openBlock(),e.createElementBlock("view",{key:0,class:"bottom-bar"}',


        "]),",


    )


    section(


        'N.value?(e.openBlock(),e.createElementBlock("view",{key:2,class:"del-overlay"',


        '])}}}),[["__scopeId","data-v-148bc692"]]',


        'e.createCommentVNode("")',


    )


    section('e.includes("重复开播")?uni.showModal(', 'uni.showToast({title:e||"创建失败"', "")


    once("激活直播位后即可创建直播间", "点击下方按钮新建直播间")


    once(


        'e.toDisplayString(w.value),1),e.createElementVNode("text",{class:"summary-label"},"有效期"',


        'e.toDisplayString(s.value.length),1),e.createElementVNode("text",{class:"summary-label"},"直播间数量"',


    )


    once(


        "可根据提供的商品信息和注意事项，花费几分钟时间生成一篇2000字以上的直播话术，修正之后用于全自由、半自由讲解。本功能仅对充值会员开放每次收费1小时算力。",


        "根据商品信息和注意事项生成直播话术。使用电脑配置的模型时，服务商可能收取接口费用。",


    )


    once(


        "else if(0!==p.value.length){u.value=!0,d.value=0",


        'else if(0!==p.value.length){if(!await dlConfirm("发送截图给视觉模型","截图将由电脑转发给配置的模型服务商，可能产生费用。请先遮挡私人信息。"))return;u.value=!0,d.value=0',


    )


    section(


        '(e.openBlock(),e.createElementBlock("view",{key:2,class:"cost-row"}', "u.value?(e.openBlock()", ""


    )


    # Display the phone's existing playback state. The renderer does not schedule audio.


    once("const W=[];let q=!1", "const W=[],dlAudio=dlDeckAudio();let dlClip=0,q=!1")


    once('const a=String(i.segment_text||"")', 'dlAudio.record(s,i);const a=String(i.segment_text||"")')


    once('const l=String(r.segment_text||"")', 'dlAudio.record(a,r);const l=String(r.segment_text||"")')


    once("return{url:o.trim(),segmentText:i,mp3_2:s}", "return{url:o.trim(),kind:n.kind,segmentText:i,mp3_2:s,cohost_text:n.cohost_text}")


    once('const{url:e,segmentText:o}=t,i=t.mp3_2||"";', 'const{url:e,segmentText:o}=t,i=t.mp3_2||"";dlAudio.record(e,{segment_text:o,cohost_text:t.cohost_text});')


    once("o.src=e}catch(o)", "dlAudio.select(e),o.src=e}catch(o)")

    once("dlAudio.select(e),o.src=e}catch(o)", "dlAudio.select(e),o.src=dlAudioSrc(e)}catch(o)")
    once("(pe=e,me=o,ve=i,", "(dlPrefetchScript(e),pe=e,me=o,ve=i,")


    once("{url:e,kind:s}", '{url:e,kind:s,text:String(o.segment_text||o.voice_text||"")}')


    once("M=t;try{t.volume=.8}", "M=t;dlAudio.speaking(e);try{t.volume=.8}")


    once("function Ct(){if(M){", "function Ct(){dlAudio.clear();if(M){")


    once("show:t,waitingForScript:o", "deckSnapshot(){void c.value;return he?dlAudio.snapshot(W,pe,F&&!P,q,we):null},show:t,waitingForScript:o")


    # Keep the store alive across page changes, and remove both automatic overlay entry points.


    once('l.tryShowFloatIfReady()', 'void 0')


    once('tryShowFloatIfReady:async function(){', 'dlShowSystemFloat(){return $t()},tryShowFloatIfReady:async function(){')


    once('i.startLive(),n("log","at pages/live-detail/live-detail.vue:644"',


         'await i.startLive(),s.start(),dlGo("console",true),n("log","at pages/live-detail/live-detail.vue:644"')


    once('async function be(){if(!(we.value||i.waitingForScript||i.show))',


         'async function be(){if(dlActiveSession(i))return dlGo("console",true);if(!we.value)')


    once('disabled:we.value||e.unref(i).waitingForScript||e.unref(i).show',


         'disabled:we.value')


    once('e.unref(i).waitingForScript?"AI正在生成话术...":e.unref(i).show?"直播进行中":"AI开播"',


         'dlActiveSession(i)?"返回直播控制台":"开始直播"')


    once('show:t,waitingForScript:o', 'deckIsRunning(){return he},show:t,waitingForScript:o')


    once('__definePage("pages/home/home",Ot),',


         '__definePage("pages/home/home",Ot),__definePage("pages/console/console",dlConsolePage(e)),')


    def replace_page(start, end, replacement, limit=6000):


        if script.count(start) != 1 or script.count(end) != 1:


            raise ValueError("页面结构不匹配 " + start)


        i = script.index(start)


        j = script.index(end, i)


        if not 0 < j-i < limit:


            raise ValueError("无法定位页面范围")


        once(script[i:j], replacement)


    replace_page('__name:"FloatingLive",setup(t){', '}),[["__scopeId","data-v-1c09eb82"]]',


                 '__name:"FloatingLive",setup(){return ()=>e.createCommentVNode("")}', limit=16000)


    replace_page('__name:"home",setup(t){','}),[["__scopeId","data-v-8ffa8b14"]]',


                 '__name:"home",setup(){At();const live=Vt();return ()=>dlHome(e,live)}')


    replace_page('__name:"TabBar",props:', '}),[["__scopeId","data-v-3f0cd41b"]]',


                 '__name:"TabBar",props:{active:String},setup(t){return ()=>dlTabs(e,t.active)}')


    once('class:"menu-list glass-card"},[e.createElementVNode("view",{class:"list-row menu-row"',


         'class:"menu-list glass-card"},[dlLogLink(e),e.createElementVNode("view",{class:"list-row menu-row"')


    once('class:"live-title"},"我的直播间")', 'class:"live-title"},"我的直播间"),dlLiveLink(e,Vt())')


    once('AI 智能体 · 7×24 小时无人值守直播','点蓝 AI · 直播工作台')


    # Generated text and image results can seed a new room without copying to the clipboard.


    once('p.value=(null==e?void 0:e.id)??"",fe.value=1',


         'dlApplyDraft(e,T,V),p.value=(null==e?void 0:e.id)??"",fe.value=1')


    once('e.createElementVNode("view",{class:"result-content"},[e.createElementVNode("text",{class:"result-text"}',


         'dlButton(e,"用于新建直播间",()=>dlUseScript(a.value,r.value)),e.createElementVNode("view",{class:"result-content"},[e.createElementVNode("text",{class:"result-text"}')


    once('e.createElementVNode("view",{class:e.normalizeClass(["copy-btn",{disabled:!o.value||r.value}])',


         'dlButton(e,"用于新建直播间",()=>{if(!r.value)dlUseScript(o.value)}),e.createElementVNode("view",{class:e.normalizeClass(["copy-btn",{disabled:!o.value||r.value}])')


    # Editing another room must never change the current session's cohost.


    once('i.cohostVoiceEnabled=""!==a,ve.value=', 've.value=')


    once('null!=o&&i.setTaskId(o)', 'dlStop(),dlRunId=e.session_id||null,i.setTaskId(o)')


    once('s.start(),n("log","at pages/live-detail/live-detail.vue:642"', 'n("log","at pages/live-detail/live-detail.vue:642"')


    once('type:"auth.frontend",token:this.token,content:[]', 'type:"auth.frontend",token:this.token,session_id:dlRunId,content:[]')


    once('task_id:this.taskId,account:', 'task_id:this.taskId,session_id:dlRunId,account:')


    once('"/api/Business2/index",{task_id:e},{raw:!0});if(0!==t.code',


         '"/api/Business2/index",{task_id:e,session_id:dlRunId},{raw:!0});if(409===t.code)return {ended:true};if(0!==t.code')


    once('re&&(clearTimeout(re),re=null),t&&t.url){const{url:e,segmentText:o}=t,',


         '''re&&(clearTimeout(re),re=null),t?.ended)return Rt(true,true);


         if(t&&t.url){if(t.kind==="huifu"){


           Ce({type:"huifu_result",content:[{mp3:t.url,segment_text:t.segmentText}]});


           if(F&&!pe)Ve();


           return


         }const{url:e,segmentText:o}=t,''')


    # A new generation invalidates outstanding requests, delayed interrupts and retries.


    once('async function Ve(){if(ie)', 'async function Ve(){if(k.value||pe)return;if(ie)')


    once('function Ce(e){var r;if(n("log","at stores/live.ts:563"',


         '''function Ce(e){


           if(!he||e.session_id&&e.session_id!==dlRunId)return;


           if(e.event==="live.stopped")return Rt(true,true);


           if(k.value)return;


           var r;if(n("log","at stores/live.ts:563"''')


    once('M&&q&&(Ct(),q=!1);',


         'ae++;ie=false;clearTimeout(re);re=null;dlResetGap();if(q){Ct();q=false}if(we)$e();')


    once('setTimeout((()=>{he&&q&&ht(e)}),100)', 'dlLater(()=>{if(he&&q&&!k.value)ht(e)},100)')


    # The native manager is a singleton. A callback left over from an older


    # clip must not schedule a cohost or skip the new clip.


    once('o.onCanplay((()=>{try{o.play()}', 'const clip=++dlClip;o.onCanplay((()=>{if(!he||clip!==dlClip||k.value||Q||P)return;try{o.play()}')


    once('o.onEnded((()=>{if(n("log","at stores/live.ts:1157"', 'o.onEnded((()=>{if(!he||clip!==dlClip)return;dlClip++;if(n("log","at stores/live.ts:1157"')


    once('o.onError((e=>{n("error","at stores/live.ts:1236"', 'o.onError((e=>{if(!he||clip!==dlClip)return;dlClip++;n("error","at stores/live.ts:1236"')


    once('const e=Number(o.currentTime||0);e>0&&(z=e)', 'if(!he||clip!==dlClip)return;const e=Number(o.currentTime||0);e>0&&(z=e)')


    once('if(!F&&!q&&!we)vt()', 'if(!F&&!q&&!we)vt();else if(F&&!pe&&!ie)Ve()')


    once('he&&!be&&o.value&&', 'he&&!be&&')





    once('t.src=e.url', 't.src=dlAudioSrc(e.url)')

    once('function Ie(e,s="",a=""){return be=!0,', 'function Ie(e,s="",a=""){if(!he||k.value)return;if(typeof e==="string"&&/^https?:\\/\\//.test(e)&&!dlPrefetchCache.has(e)){dlDeferLocalIe(e,()=>{if(he&&!k.value)Ie(e,s,a)});return}dlPrefetchScript(e);return be=!0,')


    section('o.value&&(i.value=!0,n("log","at stores/live.ts:953"', 'he?F||q||we||Date.now()<dlUntil?',


            'l.value||(o.value=false,i.value=false,t.value=true,r.value=true,l.value=Date.now(),Vt(true),B&&_t()&&Nt(!1)),')


    once("if(c.value++,D++,D%60==0)", "if(he&&!k.value&&pe&&!ie)dlCheckReplies(N.value,Ce);if(c.value++,D++,D%60==0)")


    once("resumeAudio:function(){if(Q=!1,M&&q)", "resumeAudio:function(){Q=false;if(k.value)return;if(M&&q)")


    once("function Ee(e,t,o,i){var r;", "function Ee(e,t,o,i){if(!he||k.value)return;var r;")


    once("async _submitComment(e){var t,n,o,i,r;if(!this.submitUrl)",


         "async _submitComment(e){var t,n,o,i,r;if(Vt().userPaused||!this.submitUrl)")


    retry = 'setTimeout((()=>{he&&Ve()}),'


    if script.count(retry) != 3:


        raise ValueError("无法定位主讲重试")


    script = script.replace(retry, 'dlLater((()=>{he&&Ve()}),')


    once('setTimeout((()=>{he&&!be&&', 'dlLater((()=>{he&&!be&&')


    once('return void n("warn","at stores/live.ts:578"', 'uni.showToast({title:t?.message||"直播任务异常",icon:"none"});return void n("warn","at stores/live.ts:578"')


    # Never depend on a live socket to acknowledge a stop. Local cleanup is immediate.


    once('async function Rt(e=!1){var a;', 'async function Rt(e=!1,remote=false){')


    section('try{const e=ee(),t=(null==(a=H().user)?void 0:a.id)??0,o=Number(N.value);',


            'V.close(),t.value=!1,r.value=!1,l.value=0',


            'const id=N.value,run=dlRunId;dlRunId=null;')


    once('V.close(),t.value=!1,r.value=!1,l.value=0','ee().stop(),t.value=!1,r.value=!1,l.value=0')


    once('L&&(L(),L=null)}function Mt(e)', '''L&&(L(),L=null);


        if(id&&!remote)try{await dlEndRoom(id,run)}catch(err){


          dlMessage("手机已停播，电脑未确认",err.message+"。请在直播间列表打开原场次，核实后使用强制关播。")


        }}function Mt(e)''')


    section('try{s.send({type:"live.stop",user_id:o,content:[{task_id:t}]}),',


            '}catch(a){n("error","at pages/live-detail/',


            '''try{if(i.taskId)await i.stopLive(true);else{


              await dlEndRoom(t,null);uni.showToast({title:"电脑已确认关播",icon:"success"})


            }''')


    # A disabled time announcement needs no timer. A disconnect releases listeners and


    # must allow interrupted narration to resume instead of leaving it paused.


    section('async function Pt(e){try{const o=Ae();if(e){', 'function qt(e,t){a.value=',


            '''let dlClock=null,dlConnection=0;


            function Wt(){clearTimeout(dlClock);dlClock=null;clearInterval(T);T=null}


            let Ut=[];


            function zt(){dlConnection++;Wt();for(const off of Ut)try{off()}catch{}Ut=[]}


            async function Pt(enable){


              const bridge=Ae();zt();const turn=dlConnection;


              if(!enable){


                m.value="disconnected";


                await bridge.stop();


                return;


              }


              const announce=()=>{if(he&&!k.value&&turn===dlConnection)Ne()};


              Ut=[bridge.onOpen(()=>{


                if(turn!==dlConnection)return;


                Wt();


                const freq=Number(C.value)||0;


                if(freq<=0)return;


                const delay=freq%60===0?Math.max(1000,60000-Date.now()%60000):3000;


                dlClock=setTimeout(()=>{


                  if(!he||turn!==dlConnection)return;


                  announce();T=setInterval(announce,freq*1000)


                },delay)


              }),bridge.onClose(()=>{if(turn===dlConnection)Wt()})];


              m.value="connecting";


              try{await bridge.start()}catch(err){


                if(turn!==dlConnection)return;


                zt();m.value="disconnected";throw err


              }


            }''')
    # Resolve the selected computer once per process, including uploads and comment fallback.
    once('I="https://wurenzhibo.30k.cc",A="wss://wurenzhibo.30k.cc/ws"',
         'I=dlOrigin("https://wurenzhibo.30k.cc"),A=I.replace(/^http/,"ws")+"/ws"')
    once('encodeURIComponent("https://wurenzhibo.30k.cc")', 'encodeURIComponent(dlBase())')
    once('"https://max.30k.cc/api/sv.liveTask/submitTaskRecord"', 'dlBase()+"/api/sv.liveTask/submitTaskRecord"')
    once('"使用电脑配置的账号登录"),', '"使用电脑配置的账号登录"),dlButton(e,dlBase()+" · 更换电脑",dlPair),')
    section('v.value?(e.live_broadcast_config_id=m.value,', ',"1"===String(t.code)){const e=t.data',
            't=await dlLaunch(e,v.value?m.value:null)')
    once('axOptions.value={...axOptions.value,...(o.live_options||{})}', 'dlProduct.value=o.product||null,axOptions.value={...axOptions.value,...(o.live_options||{})}')
    once('e.live_options={...axOptions.value}', 'e.live_options={...axOptions.value},e.product=dlProduct.value?.notes===e.zhulitext?dlProduct.value:{}')
    once('()=>dlImport(T,V,fe,he,me,dlPitch,dlTone)),', '''()=>dlImport(T,V,fe,he,me,dlPitch,dlTone,dlProduct)),
      dlButton(e,"试播开头 · 最长 30 秒",()=>dlRehearse({text:T.value,live_voice_clone_id:y.value,
          speed1:fe.value,speed2:he.value,pitch:dlPitch.value,inflection:dlTone.value,weijinchi:ve.value})),''')
    once(',"huifu"===i&&h.value++)', ')')
    once('M===t&&(n("log","at stores/live.ts:1398"', 'M===t&&(e.kind==="huifu"&&(dlMuted?dlCount("muted"):(h.value++,dlCount("played"))),n("log","at stores/live.ts:1398"')
    once('M===t&&(n("error","at stores/live.ts:1405"', 'M===t&&(dlCount("failed"),n("error","at stores/live.ts:1405"')
    once('n("error","at stores/live.ts:1413"', 'dlCount("failed");n("error","at stores/live.ts:1413"')
    once('let dlClip=0,q=!1','let dlClip=0,dlWait=null,dlMuted=false,q=!1')
    once('if(++ae,dlAudio.reset()', 'if(dlMuted=false,dlStats={},dlRecent=[],++ae,dlAudio.reset()')
    once('function vt(){if(q)return;', 'function vt(){dlPrune(W);if(q)return;')
    once('dlLater(()=>{if(he&&q&&!k.value)ht(e)},100)', 'dlWait=e;dlLater(()=>{if(he&&q&&!k.value&&dlWait===e)ht(e)},100)')
    once('dlClip++;n("error","at stores/live.ts:1236"', 'dlClip++;dlCount("failed");n("error","at stores/live.ts:1236"')
    once('t.volume=.8','t.volume=dlMuted?0:.8')
    once('e.volume=1','e.volume=dlMuted?0:1')
    once('o.volume=.4','o.volume=dlMuted?0:.4')
    once('function Ct(){dlAudio.clear();if(M){try{M.stop(),M.destroy()}catch{}M=null,K=0',
         'function Ct(){dlAudio.clear();if(M){const old=M;M=null;try{old.stop(),old.destroy()}catch{}K=0')
    once('i&&r&&t.sendHuifu(i,r)', 'i&&r&&(dlRecent.unshift({name:i,text:r.slice(0,300)}),dlRecent.splice(20),t.sendHuifu(i,r))')
    once('kind:s,text:String(o.segment_text','kind:s,remaining:o.remaining_ms,text:String(o.segment_text')
    once('kind:n.kind,segmentText:i', 'kind:n.kind,remaining:n.remaining_ms,segmentText:i')
    once('mp3:t.url,segment_text:t.segmentText', 'mp3:t.url,remaining_ms:t.remaining,segment_text:t.segmentText')
    once('deckSnapshot(){void c.value;return he?dlAudio.snapshot(W,pe,F&&!P,q,we):null}', '''deckControl(action,item){
      if(!he)return;
      if(action==="mute"){
        dlMuted=!dlMuted;
        for(const [player,volume] of [[$,.4],[M,.8],[ye,1]])if(player)try{player.volume=dlMuted?0:volume}catch(_){}
        return
      }
      if(k.value)return;
      if(action==="insert"){
        if(W.filter(x=>x.kind==="manual").length>=3)return dlMessage("暂时无法插播","请先播完已添加的插播内容。");
        W.unshift({kind:"manual",url:item.mp3,text:item.segment_text,serial:++dlSerial});vt()
      }
      if(action==="remove"){
        const index=W.findIndex(x=>x.serial===item.serial);
        if(index>=0){W.splice(index,1);dlCount("skipped")}
        else if(item.kind==="main"&&pe&&dlAudio.match(pe,item.serial)){pe=null;me=ve="";dlCount("skipped");Ve()}
      }
      if(action==="skip"){
        if(q){dlWait=null;Ct();q=false}
        else if(we)$e();
        else if(F){dlClip++;gt();F=P=false;ge=""}
        else return;
        dlCount("skipped");vt()
      }
    },deckSnapshot(){void c.value;return he?{...dlAudio.snapshot(W.filter(x=>!x.expires||x.expires>Date.now()),pe,F&&!P,q,we),
        muted:dlMuted,stats:{...dlStats},recent:dlRecent.slice()}:null}''')
    once(


        "function B(e,t={}){",


        Path(__file__).with_suffix(".js").read_text(encoding="utf-8")


        + "\n" + Path(__file__).with_name("live_deck.js").read_text(encoding="utf-8")


        + "\n" + Path(__file__).with_name("studio_v2.js").read_text(encoding="utf-8")
        + "\n" + Path(__file__).with_name("advanced.js").read_text(encoding="utf-8")
        + "\nfunction B(e,t={}){",


    )



    once('k("直播中",12,"#ffffff",{bold:!0})', 'k("直播中",11,"#ffffff",{bold:!0,gravity:17})')
    once('Ct(ht,ht,0,wt)', 'Ct(ht,ht,20,wt)')
    once('Oe.android.invoke(t,"widthPixels")', 't.widthPixels')
    once('Oe.android.invoke(t,"heightPixels")', 't.heightPixels')
    return script


