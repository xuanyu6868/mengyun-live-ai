// One editor for the APK and the interactive preview. Keep the wire format at the boundary.
function dlAdvanced(v,m){
 const {ui,low,high,gap,pitch,tone,cohost,blocked,rules,switches,options}=m;
 const h=(tag,cls,body,click,props={})=>v.createElementVNode(tag,{class:'ax-'+cls,...(cls==='overlay'?{key:2}:{}),...(click?{onClick:click,role:'button'}:{}),...props},body,cls==="overlay"?16:0);
 const box=(c,k,f,p)=>h('view',c,k,f,p),txt=(c,t)=>h('text',c,String(t));
 const btn=(c,t,f)=>box(c,[txt('label',t)],f);
 const glyph=(name)=>{
   const path={mic:'M9 5a3 3 0 1 1 6 0v7a3 3 0 0 1-6 0zM5 11a7 7 0 0 0 14 0M12 18v4M9 22h6',
    chat:'M6 4h12a3 3 0 0 1 3 3v8a3 3 0 0 1-3 3h-7l-6 3v-3q-2 0-2-3V7a3 3 0 0 1 3-3M7 10h10m-10 4h6',
    shield:'M12 3l8 3v6q-1 6-8 9-7-3-8-9V6zM8 12l3 3 5-6',
    close:'M6 6l12 12M6 18L18 6',down:'M6 9l6 6 6-6',up:'M6 15l6-6 6 6',tick:'M4 12l5 5 11-11',
    wave:'M3 10v4M7.5 6v12M12 3v18M16.5 7v10M21 10v4'}[name];
   return box('glyph',[],null,{style:{backgroundImage:'url("data:image/svg+xml,'+encodeURIComponent('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24"><path d="'+path+'" fill="none" stroke="#80e6ce" stroke-width="1.85" stroke-linecap="round" stroke-linejoin="round"/></svg>')+'")'}});
 };
 const input=(key,value,set,placeholder,maxlength=2000)=>h('textarea','area',null,null,{key,value,placeholder,maxlength,
  'placeholder-style':'color:#8190a8',onInput:e=>set(String(e.detail.value||''))});
 const title=(label,note)=>box('stack',[txt('name',label),...(note?[txt('note',note)]:[])]);
 const row=(label,note,control,fn)=>box('row',[title(label,note),control],fn);
 const toggle=enabled=>box('toggle'+(enabled?' yes':''),[box('dot',[])]);
 const step=(ref,label,unit,min,max,increment,note)=>{
   const add=n=>ref.value=+Math.min(max,Math.max(min,ref.value+n*increment)).toFixed(2);
   return row(label,note,box('adjust',[btn('key','−',()=>add(-1)),txt('num',ref.value+unit),btn('key','＋',()=>add(1))]));
 };
 const card=(...k)=>box('card',k);
 const choices=(list,current,choose)=>box('choices',list.map(([id,label])=>btn('chip'+(current===id?' sel':''),label,()=>choose(id))));
 const wire={'&昵称&':'【昵称】','@问题@':'【问题】','#答案#':'【答案】','@时间@':'【时间】','#在线人数#':'【在线人数】'};
 const display=t=>Object.entries(wire).reduce((s,[code,label])=>s.split(code).join(label),t.split('$$$').join('\n'));
 const encode=t=>Object.entries(wire).reduce((s,[code,label])=>s.split(label).join(code),t.split('\n').join('$$$'));
 const sample=t=>display(t).split('\n')[0].replace(/\{([^{}|]+)\|[^{}]+\}/g,'$1').replace(/【(.*?)】/g,(_,k)=>({昵称:'小林',问题:'周末能用吗',答案:'周末也可以使用。',时间:'下午三点',在线人数:'36'}[k]||k));
 const labels={huanying:'欢迎进场',guanzhu:'感谢关注',dianzan:'感谢点赞',huifu:'回答评论',baoshi:'定时报时'};
 const linked={huanying:0,huifu:1,baoshi:2};
 const seconds=r=>r.freq===-1?Number(r.customFreq):r.freq;
 const enabled=r=>r.freq!==0&&switches[linked[r.key]]?.checked!==false;
 const change=(r,n)=>{r.freq=n;r.customFreq='';if(linked[r.key]!=null)switches[linked[r.key]].checked=n>0};
 function interaction(r){
   const isReply=r.key==='huifu',clock=r.key==='baoshi',active=enabled(r),open=ui.open===r.key;
   const freq=seconds(r),line=r.text||r.default;
   const note=active?(r.freq===-1&&!freq?'请填写间隔':isReply?'有问题时优先回复':clock?'每 '+freq+' 秒播报一次':'至少间隔 '+freq+' 秒'):'已关闭';
   const parts=[row(labels[r.key],note,box('switchHit',[toggle(active)],v.withModifiers(()=>change(r,active?0:freq|| (isReply?1:clock?120:60)),['stop'])),()=>ui.open=open?'':r.key)];
   if(active||open)parts.push(box('sample',[txt('example',r.text?sample(line)||'使用默认话术':'使用系统默认话术'),glyph(open?'up':'down')],()=>ui.open=open?'':r.key));
   if(open){
     if(active&&!isReply){
       const values=clock?[60,90,120,180]:[1,30,60,120];
       parts.push(choices([...values.map(n=>[n,n+' 秒']),[-1,'自定']],values.includes(freq)&&r.freq!==-1?freq:-1,n=>{
        if(n===-1){r.freq=-1;r.customFreq=String(freq)}else change(r,n)
       }));
       if(r.freq===-1)parts.push(h('input','custom',null,null,{type:'number',value:r.customFreq,placeholder:'输入秒数',maxlength:5,onInput:e=>r.customFreq=e.detail.value}));
     }
     parts.push(box('smallHead',[txt('name','播报文案'),btn('reset','恢复默认',()=>r.text=r.default)]),
       txt('note',isReply?'每行一句，每句要保留「答案」。':'每行写一句，系统随机选一句播报。'),
       input(r.key,display(r.text),t=>r.text=encode(t),'留空使用默认话术',5000),
       box('choices',r.symbols.filter(s=>wire[s]).map(s=>btn('insert','＋ '+wire[s].slice(1,-1),()=>r.text+=s))),
       txt('note','上方为示例。点击标签添加到文案末尾。'));
   }
   return card(...parts)
 }
 const tab=ui.tab;
 const groups=['声音','互动','过滤'];
 let body=[];
 if(tab===0){
   const speeds=[[.85,'舒缓'],[1,'自然'],[1.15,'轻快']];
   const fixed=low.value===high.value&&speeds.some(([n])=>n===low.value);
   body=[card(box('smallHead',[title('讲解语速','按内容选择说话节奏'),txt('accent',low.value===high.value?low.value+'×':low.value+' – '+high.value+'×')]),
     choices([...speeds,[-1,'自定']],ui.custom||!fixed?-1:low.value,n=>{ui.custom=n<0;if(n>0)low.value=high.value=n}),
     ...(!fixed||ui.custom?[step(low,'最低语速','×',.5,2,.05),step(high,'最高语速','×',.5,2,.05),txt('note','每段在区间内取值。两项相同则固定语速。')]:[]),
     step(gap,'讲解间隔',' 秒',0,30,.5,'两段讲解之间的停顿')),
    card(row('自然语调','根据句尾调整语气',toggle(tone.value),()=>tone.value=!tone.value),
     step(pitch,'音高',' Hz',-40,40,2,'仅对内置音色生效')),
    card(box('row',[title('助播接话',cohost.value?'已填写 '+cohost.value.split('\n').length+' 句':'选好助播音色后生效'),glyph(ui.co?'up':'down')],()=>ui.co=!ui.co),
     ...(ui.co?[input('co',cohost.value,t=>cohost.value=t,'每行一句，留空使用默认衔接语')]:[]))];
 }else if(tab===1){
   body=[card(row('智能整理评论','购买问题优先，合并相似提问',toggle(options.smart),()=>options.smart=!options.smart),
    row('回复后自然过渡','接一句过渡语再继续讲解',toggle(options.bridge),()=>options.bridge=!options.bridge)),
    ...['huifu','huanying','guanzhu','dianzan','baoshi'].map(k=>interaction(rules.value.find(r=>r.key===k)))];
 }else{
   body=[card(title('不播出的词','主讲、助播、评论回复都会过滤。每行一个词，至少两个字。'),
     input('filter',blocked.value.split('|').join('\n'),t=>blocked.value=t.split('\n').join('|'),'例如：全网最低\n绝对有效'),
     txt('note','共 '+blocked.value.split('|').filter(t=>t.trim()).length+' 个词')),
     card(title('评论排队规则','超过时限的评论会跳过，避免回答过时的问题。'),
       step({get value(){return options.ttl},set value(x){options.ttl=x}},'回复有效期',' 秒',10,120,5),
       step({get value(){return options.limit},set value(x){options.limit=x}},'最多待播',' 条',1,12,1))];
 }
 function save(){
   if(low.value>high.value){ui.tab=0;ui.custom=true;return ui.error='最低语速不能超过最高语速'}
   const words=blocked.value.split('|').map(w=>w.trim()).filter(Boolean);
   if(words.some(w=>Array.from(w).length<2)){ui.tab=2;return ui.error='每个过滤词至少要有两个字'}
   for(const r of rules.value){
     if(r.freq===-1&&(!Number.isInteger(seconds(r))||seconds(r)<1||seconds(r)>86400)){ui.tab=1;ui.open=r.key;return ui.error='请输入 1 到 86400 之间的整数秒数'}
     if(r.key==='huifu'&&enabled(r)&&r.text.split('$$$').some(t=>t.trim()&&!t.includes('#答案#'))){ui.tab=1;ui.open=r.key;return ui.error='每条评论回复都需要「答案」标签'}
   }
   blocked.value=[...new Set(words)].join('|');m.confirm()
 }
 return box('overlay',[box('shade',[],m.cancel),box('sheet',[
   box('head',[box('lead',[box('mark',[glyph('wave')]),txt('title','高级设置')]),box('close',[glyph('close')],m.cancel)]),
   box('tabs',groups.map((t,i)=>box('tab'+(i===tab?' active':''),[glyph(['mic','chat','shield'][i]),txt('label',t)],()=>{ui.tab=i;ui.error=''}))),
   h('scroll-view','body',body,null,{'scroll-y':true,key:'tab'+tab}),
   ...(ui.error?[txt('error',ui.error)]:[]),
   box('foot',[btn('cancel','取消',m.cancel),box('save',[glyph('tick'),txt('label','应用设置')],save)])
 ])])
}
