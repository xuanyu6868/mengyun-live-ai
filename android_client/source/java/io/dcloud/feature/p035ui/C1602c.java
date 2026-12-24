package io.dcloud.feature.p035ui;

import android.graphics.Rect;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.p023ui.component.WXBasicComponentType;
import com.taobao.weex.p023ui.component.WXWeb;
import com.taobao.weex.p023ui.component.richtext.node.RichTextNode;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.IContainerView;
import io.dcloud.common.DHInterface.IEventCallback;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.INativeBitmap;
import io.dcloud.common.DHInterface.INativeView;
import io.dcloud.common.DHInterface.ITitleNView;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaContainerFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.p028ui.AdaUniWebView;
import io.dcloud.common.adapter.p028ui.AdaWebViewParent;
import io.dcloud.common.adapter.p028ui.AdaWebview;
import io.dcloud.common.adapter.p028ui.ReceiveJSValue;
import io.dcloud.common.adapter.p028ui.webview.WebResUtil;
import io.dcloud.common.adapter.util.AnimOptions;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.adapter.util.ViewOptions;
import io.dcloud.common.adapter.util.ViewRect;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.core.p030ui.DCKeyboardManager;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.SubNViewsUtil;
import io.dcloud.common.util.TestUtil;
import io.dcloud.common.util.ThreadPool;
import io.dcloud.common.util.TitleNViewUtil;
import io.dcloud.nineoldandroids.view.ViewHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.ui.c */
/* loaded from: classes2.dex */
public class C1602c extends AbstractC1601b implements IEventCallback {

    /* renamed from: d0 */
    private static final HashMap f1167d0;

    /* renamed from: A */
    int f1168A;

    /* renamed from: B */
    Object f1169B;

    /* renamed from: C */
    boolean f1170C;

    /* renamed from: D */
    boolean f1171D;

    /* renamed from: E */
    int f1172E;

    /* renamed from: F */
    boolean f1173F;

    /* renamed from: G */
    boolean f1174G;

    /* renamed from: H */
    boolean f1175H;

    /* renamed from: I */
    boolean f1176I;

    /* renamed from: J */
    boolean f1177J;

    /* renamed from: K */
    boolean f1178K;

    /* renamed from: L */
    boolean f1179L;

    /* renamed from: M */
    protected ArrayList f1180M;

    /* renamed from: N */
    String f1181N;

    /* renamed from: O */
    String f1182O;

    /* renamed from: P */
    IWebview f1183P;

    /* renamed from: Q */
    String f1184Q;

    /* renamed from: R */
    IWebview f1185R;

    /* renamed from: S */
    String f1186S;

    /* renamed from: T */
    IWebview f1187T;

    /* renamed from: U */
    String f1188U;

    /* renamed from: V */
    private boolean f1189V;

    /* renamed from: W */
    C1602c f1190W;

    /* renamed from: X */
    private ArrayList f1191X;

    /* renamed from: Y */
    private boolean f1192Y;

    /* renamed from: Z */
    private String f1193Z;

    /* renamed from: a0 */
    private int f1194a0;

    /* renamed from: b0 */
    private boolean f1195b0;

    /* renamed from: c0 */
    Runnable f1196c0;

    /* renamed from: u */
    long f1197u;

    /* renamed from: v */
    JSONArray f1198v;

    /* renamed from: w */
    IWebview f1199w;

    /* renamed from: x */
    JSONObject f1200x;

    /* renamed from: y */
    IFrameView f1201y;

    /* renamed from: z */
    String f1202z;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1602c.this.f1201y.obtainWebView().checkWhite(C1602c.this.f1193Z)) {
                C1602c.this.m1474l();
            } else {
                C1602c.this.m1422a(AbsoluteConst.EVENTS_WEBVIEW_RENDERED, "{}", false);
            }
            C1602c.this.f1196c0 = null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$b */
    class b implements ReceiveJSValue.ReceiveJSValueCallback {

        /* renamed from: a */
        final /* synthetic */ IWebview f1204a;

        /* renamed from: b */
        final /* synthetic */ String f1205b;

        b(IWebview iWebview, String str) {
            this.f1204a = iWebview;
            this.f1205b = str;
        }

        @Override // io.dcloud.common.adapter.ui.ReceiveJSValue.ReceiveJSValueCallback
        public String callback(JSONArray jSONArray) throws JSONException {
            Object obj;
            String string = JSONUtil.getString(jSONArray, 0);
            try {
                obj = jSONArray.get(1);
            } catch (JSONException unused) {
                obj = null;
            }
            if ((obj instanceof String) || "string".equals(string)) {
                Deprecated_JSUtil.execCallback(this.f1204a, this.f1205b, String.valueOf(obj), JSUtil.f931OK, false, false);
            } else if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || "object".equals(string) || !Constants.Name.UNDEFINED.equals(string)) {
                Deprecated_JSUtil.execCallback(this.f1204a, this.f1205b, obj.toString(), JSUtil.f931OK, true, false);
            } else {
                Deprecated_JSUtil.execCallback(this.f1204a, this.f1205b, Constants.Name.UNDEFINED, JSUtil.f931OK, true, false);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IWebview f1207a;

        /* renamed from: b */
        final /* synthetic */ String f1208b;

        c(IWebview iWebview, String str) {
            this.f1207a = iWebview;
            this.f1208b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1207a.evalJSSync(this.f1208b, null);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$d */
    class d implements MessageHandler.UncheckedCallable {

        /* renamed from: a */
        final /* synthetic */ IWebview f1210a;

        /* renamed from: b */
        final /* synthetic */ String f1211b;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.feature.ui.c$d$a */
        class a implements ICallBack {

            /* renamed from: a */
            final /* synthetic */ MessageHandler.WaitableRunnable f1213a;

            a(MessageHandler.WaitableRunnable waitableRunnable) {
                this.f1213a = waitableRunnable;
            }

            @Override // io.dcloud.common.DHInterface.ICallBack
            public Object onCallBack(int i, Object obj) {
                MessageHandler.WaitableRunnable waitableRunnable = this.f1213a;
                if (waitableRunnable == null) {
                    return null;
                }
                waitableRunnable.callBack(obj);
                return null;
            }
        }

        d(IWebview iWebview, String str) {
            this.f1210a = iWebview;
            this.f1211b = str;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.UncheckedCallable
        public void run(MessageHandler.WaitableRunnable waitableRunnable) {
            try {
                this.f1210a.evalJSSync(this.f1211b, new a(waitableRunnable));
            } catch (Exception e) {
                e.printStackTrace();
                if (waitableRunnable != null) {
                    waitableRunnable.callBack("");
                }
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IWebview f1215a;

        /* renamed from: b */
        final /* synthetic */ String f1216b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1217c;

        /* renamed from: d */
        final /* synthetic */ String f1218d;

        e(IWebview iWebview, String str, IWebview iWebview2, String str2) {
            this.f1215a = iWebview;
            this.f1216b = str;
            this.f1217c = iWebview2;
            this.f1218d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean zCheckWhite = this.f1215a.checkWhite(this.f1216b);
                IWebview iWebview = this.f1217c;
                String str = this.f1218d;
                StringBuilder sb = new StringBuilder("{\"code\":100,\"rendered\":");
                sb.append(!zCheckWhite);
                sb.append(Operators.BLOCK_END_STR);
                Deprecated_JSUtil.execCallback(iWebview, str, sb.toString(), JSUtil.f931OK, true, false);
            } catch (Exception unused) {
                if (C1602c.this.m1415a() != null) {
                    Deprecated_JSUtil.execCallback(this.f1217c, this.f1218d, "{\"code\":-100,\"message\":\"" + C1602c.this.m1415a().getString(C1271R.string.dcloud_common_screenshot_fail) + "\"}", JSUtil.ERROR, true, false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$f */
    class f implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ IWebview f1220a;

        /* renamed from: b */
        final /* synthetic */ String f1221b;

        f(IWebview iWebview, String str) {
            this.f1220a = iWebview;
            this.f1221b = str;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            Deprecated_JSUtil.execCallback(this.f1220a, this.f1221b, null, JSUtil.f931OK, false, false);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$g */
    class g implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ IWebview f1223a;

        /* renamed from: b */
        final /* synthetic */ String f1224b;

        g(IWebview iWebview, String str) {
            this.f1223a = iWebview;
            this.f1224b = str;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            Deprecated_JSUtil.execCallback(this.f1223a, this.f1224b, "{\"code\":-100,\"message\":\"" + this.f1223a.getContext().getString(C1271R.string.dcloud_common_screenshot_fail) + "\"}", JSUtil.ERROR, true, false);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$h */
    class h implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ IWebview f1226a;

        /* renamed from: b */
        final /* synthetic */ String f1227b;

        h(IWebview iWebview, String str) {
            this.f1226a = iWebview;
            this.f1227b = str;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            Deprecated_JSUtil.execCallback(this.f1226a, this.f1227b, null, JSUtil.f931OK, false, false);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$i */
    class i implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ IWebview f1229a;

        /* renamed from: b */
        final /* synthetic */ String f1230b;

        i(IWebview iWebview, String str) {
            this.f1229a = iWebview;
            this.f1230b = str;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            IWebview iWebview = this.f1229a;
            String str = this.f1230b;
            StringBuilder sb = new StringBuilder("{\"code\":");
            sb.append(i);
            sb.append(",\"message\":\"");
            sb.append(obj != null ? obj.toString() : C1602c.this.m1415a().getString(C1271R.string.dcloud_common_screenshot_fail));
            sb.append("\"}");
            Deprecated_JSUtil.execCallback(iWebview, str, sb.toString(), JSUtil.ERROR, true, false);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.c$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f1232a;

        /* renamed from: b */
        final /* synthetic */ String f1233b;

        j(String str, String str2) {
            this.f1232a = str;
            this.f1233b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TestUtil.PointTime.commitTid(C1602c.this.m1415a(), this.f1232a, C1602c.this.f1160g, this.f1233b, 10);
        }
    }

    static {
        HashMap map = new HashMap();
        f1167d0 = map;
        map.put(AbsoluteConst.EVENTS_CLOSE, "onclose");
        map.put("loading", "onloading");
        map.put(AbsoluteConst.EVENTS_FAILED, "onerror");
        map.put(AbsoluteConst.EVENTS_LOADED, "onloaded");
    }

    C1602c(C1600a c1600a, String str, String str2, String str3, JSONObject jSONObject) {
        this(c1600a, null, str, str2, str3, jSONObject);
    }

    /* renamed from: g */
    private INativeBitmap m1445g(IWebview iWebview, String str) {
        return (INativeBitmap) iWebview.obtainApp().obtainMgrData(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "nativeobj", "getNativeBitmap", new String[]{iWebview.obtainApp().obtainAppId(), str}});
    }

    /* renamed from: i */
    private void m1446i() {
        if (this.f1201y.getFrameType() == 6) {
            ThreadPool.self().addThreadTask(new j(this.f1156c.f1133f.obtainAppId(), this.f1156c.f1133f.obtainConfigProperty("adid")));
        }
    }

    /* renamed from: j */
    private void m1447j() {
        View viewObtainMainView = this.f1201y.obtainMainView();
        if (viewObtainMainView instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) viewObtainMainView;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof ITitleNView) {
                    childAt.bringToFront();
                    return;
                }
            }
        }
    }

    /* renamed from: k */
    private boolean m1448k() {
        C1602c c1602c = this.f1154a;
        if (c1602c != null) {
            return c1602c.f1173F && c1602c.m1448k();
        }
        return true;
    }

    /* renamed from: s */
    private void m1449s() throws NumberFormatException {
        this.f1156c.m1397b(this);
        if (!this.f1176I) {
            mo1426d().onDispose();
            mo1426d().dispose();
        } else if (!this.f1177J) {
            if (this.f1179L) {
                C1602c c1602c = this.f1154a;
                if (c1602c != null) {
                    c1602c.m1468c(this);
                }
                mo1426d().onDispose();
                mo1426d().dispose();
            } else {
                ((AdaFrameItem) this.f1201y).getAnimOptions().mOption = (byte) 1;
            }
        }
        mo1427e();
    }

    /* renamed from: t */
    private void m1450t() {
        ((AdaFrameItem) this.f1201y).getAnimOptions().mOption = (byte) 3;
        this.f1173F = false;
        this.f1174G = true;
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: a */
    public void mo1417a(int i2, int i3, int i4, int i5, int i6, int i7) {
    }

    /* renamed from: b */
    public void m1462b(boolean z) {
        this.f1192Y = z;
    }

    /* renamed from: c */
    protected AbstractC1601b m1466c(String str) {
        ArrayList arrayList = this.f1180M;
        AbstractC1601b abstractC1601b = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.f1180M.size() - 1; size >= 0; size--) {
                abstractC1601b = (AbstractC1601b) this.f1180M.get(size);
                if (PdrUtil.isEquals(str, abstractC1601b.f1159f)) {
                    return abstractC1601b;
                }
            }
        }
        return abstractC1601b;
    }

    /* renamed from: d */
    protected void m1470d(IWebview iWebview, String str) {
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "maps", "appendToFrameView", new Object[]{this.f1201y, str}});
    }

    /* renamed from: e */
    protected void m1471e(IWebview iWebview, String str) {
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "nativeobj", "addNativeView", new Object[]{this.f1201y, str}});
    }

    /* renamed from: f */
    protected void m1472f(IWebview iWebview, String str) {
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "videoplayer", "appendToFrameView", new Object[]{this.f1201y, str}});
    }

    /* renamed from: h */
    protected void m1473h(IWebview iWebview, String str) {
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "nativeobj", "removeNativeView", new Object[]{this.f1201y, str}});
    }

    /* renamed from: l */
    public void m1474l() {
        HashMap map = this.f1166m;
        if (map == null || !map.containsKey(AbsoluteConst.EVENTS_WEBVIEW_RENDERED)) {
            return;
        }
        Runnable runnable = this.f1196c0;
        if (runnable != null) {
            MessageHandler.removeCallbacks(runnable);
        }
        a aVar = new a();
        this.f1196c0 = aVar;
        MessageHandler.postDelayed(aVar, this.f1194a0);
    }

    /* renamed from: m */
    public String m1475m() {
        IWebview iWebviewObtainWebView = this.f1201y.obtainWebView();
        if (iWebviewObtainWebView != null) {
            return iWebviewObtainWebView.obtainFrameId();
        }
        return null;
    }

    /* renamed from: n */
    protected String m1476n() {
        ViewOptions viewOptionsObtainFrameOptions = ((AdaFrameItem) this.f1201y).obtainFrameOptions();
        return StringUtil.format("{top:%d,left:%d,width:%d,height:%d}", Integer.valueOf((int) (viewOptionsObtainFrameOptions.top / viewOptionsObtainFrameOptions.mWebviewScale)), Integer.valueOf((int) (viewOptionsObtainFrameOptions.left / viewOptionsObtainFrameOptions.mWebviewScale)), Integer.valueOf((int) (viewOptionsObtainFrameOptions.width / viewOptionsObtainFrameOptions.mWebviewScale)), Integer.valueOf((int) (viewOptionsObtainFrameOptions.height / viewOptionsObtainFrameOptions.mWebviewScale)));
    }

    /* renamed from: o */
    public boolean m1477o() {
        return !this.f1201y.isWebviewCovered();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0147  */
    @Override // io.dcloud.common.DHInterface.IEventCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object onCallBack(String str, Object obj) throws JSONException, NumberFormatException {
        char c2;
        IWebview iWebview;
        c2 = 2;
        Logger.m895d("yl", "NWindow.onCallBack pEventType=" + str, obj);
        str.getClass();
        str.hashCode();
        switch (str) {
            case "listenResourceLoading":
                Deprecated_JSUtil.execCallback(this.f1187T, this.f1186S, (String) obj, JSUtil.f931OK, true, true);
                return null;
            case "onresize":
                m1479q();
                return null;
            case "dragBounce":
            case "slideBounce":
            case "titleNViewSearchInputFocusChanged":
            case "resize":
            case "titleNViewSearchInputConfirmed":
            case "titleNViewSearchInputChanged":
                m1422a(str, PdrUtil.isEmpty(obj) ? null : String.valueOf(obj), false);
                return null;
            case "touchstart":
                HashMap map = this.f1166m;
                if (map != null && map.containsKey(AbsoluteConst.EVENTS_WEBVIEW_ONTOUCH_START)) {
                    m1421a(str, PdrUtil.isEmpty(obj) ? null : String.valueOf(obj));
                }
                return null;
            case "hide_loading":
                this.f1156c.m1406d(this);
                return null;
            case "progressChanged":
                m1422a(str, StringUtil.format("{progress:%s,target:%s}", obj, "plus.webview._find__Window_By_UUID__('" + this.f1159f + "','" + this.f1158e + "')"), false);
                return null;
            case "show_animation_end":
                if (!PdrUtil.isEmpty(this.f1182O) && (iWebview = this.f1183P) != null) {
                    Deprecated_JSUtil.execCallback(iWebview, this.f1182O, "", JSUtil.f931OK, false, false);
                }
                m1421a(AbsoluteConst.EVENTS_WEBVIEW_SHOW, PdrUtil.isEmpty(obj) ? null : String.valueOf(obj));
                return null;
            case "popGesture":
                Object[] objArr = (Object[]) obj;
                String str2 = (String) objArr[0];
                Object obj2 = objArr[1];
                C1602c c1602cM1387a = this.f1156c.m1387a((IFrameView) objArr[2]);
                m1422a(str, StringUtil.format("{type:'%s', result:%s, private_args:{uuid:'%s',id:'%s',extras:'%s'}}", str2, obj2, c1602cM1387a.f1158e, c1602cM1387a.f1159f, c1602cM1387a.f1200x), false);
                return null;
            case "overrideUrlLoading":
                Deprecated_JSUtil.execCallback(this.f1185R, this.f1184Q, (String) obj, JSUtil.f931OK, true, true);
                return null;
            case "slide_webview_hide":
                m1450t();
                return null;
            case "titleUpdate":
                m1422a(str, StringUtil.format("{title:%s}", obj == null ? "''" : JSONObject.quote(obj.toString())), false);
                m1474l();
                return null;
            case "slide_webview_close":
                m1449s();
                return null;
            case "titleNViewSearchInputClicked":
                m1421a(str, PdrUtil.isEmpty(obj) ? null : String.valueOf(obj));
                return null;
            case "show_loading":
                if (this.f1176I) {
                    this.f1156c.m1409f(this);
                }
                return null;
            default:
                String str3 = (String) f1167d0.get(str);
                if (!PdrUtil.isEmpty(str3)) {
                    m1441a(str3, obj, this.f1156c.f1130c, this);
                }
                str.hashCode();
                switch (str.hashCode()) {
                    case -1183076191:
                        if (!str.equals(AbsoluteConst.EVENTS_WEBVIEW_RESUME)) {
                            c2 = 65535;
                            break;
                        } else {
                            c2 = 0;
                            break;
                        }
                    case -1097519099:
                        if (str.equals(AbsoluteConst.EVENTS_LOADED)) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case -787126039:
                        if (!str.equals(AbsoluteConst.EVENTS_WINDOW_CLOSE)) {
                        }
                        break;
                    case -732864766:
                        if (str.equals(AbsoluteConst.EVENTS_WEBVIEW_PAUSE)) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 3202370:
                        if (str.equals("hide")) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case 94756344:
                        if (str.equals(AbsoluteConst.EVENTS_CLOSE)) {
                            c2 = 5;
                            break;
                        }
                        break;
                    case 301767451:
                        if (str.equals(AbsoluteConst.EVENTS_PULL_TO_REFRESH)) {
                            c2 = 6;
                            break;
                        }
                        break;
                    case 336650556:
                        if (str.equals("loading")) {
                            c2 = 7;
                            break;
                        }
                        break;
                    case 1839654540:
                        if (str.equals(AbsoluteConst.EVENTS_RENDERING)) {
                            c2 = '\b';
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                    case '\b':
                        m1422a(str, "{}", false);
                        return null;
                    case 1:
                        this.f1168A = -1;
                        JSONArray jSONArray = this.f1198v;
                        if (jSONArray != null) {
                            m1454a(this.f1199w, jSONArray, this, this.f1201y.obtainApp().obtainAppId());
                        }
                        TestUtil.print(TestUtil.CREATE_WEBVIEW, this.f1202z + " 从加载完成分发loaded事件到开始分发事件 " + str);
                        StringBuilder sb = new StringBuilder("EVENTS_LOADED mUrl=");
                        sb.append(this.f1202z);
                        Logger.m894d(Logger.MAIN_TAG, sb.toString());
                        m1422a(str, "{}", false);
                        return null;
                    case 2:
                        m1421a(str, PdrUtil.isEmpty(obj) ? null : String.valueOf(obj));
                        m1429g();
                        return null;
                    case 5:
                        this.f1156c.m1397b(this);
                        m1422a(str, "{}", false);
                        return null;
                    default:
                        m1421a(str, PdrUtil.isEmpty(obj) ? null : String.valueOf(obj));
                        return null;
                }
        }
    }

    /* renamed from: p */
    public boolean m1478p() {
        return this.f1195b0;
    }

    /* renamed from: q */
    protected void m1479q() {
    }

    /* renamed from: r */
    public IWebview m1480r() {
        return this.f1201y.obtainWebView();
    }

    private C1602c(C1600a c1600a, IFrameView iFrameView, String str, String str2, String str3, JSONObject jSONObject) {
        super("NWindow");
        this.f1197u = System.currentTimeMillis();
        this.f1198v = null;
        this.f1199w = null;
        this.f1200x = null;
        this.f1168A = -1;
        this.f1169B = null;
        this.f1170C = false;
        this.f1171D = false;
        this.f1172E = 0;
        this.f1173F = false;
        this.f1174G = false;
        this.f1175H = true;
        this.f1176I = false;
        this.f1177J = false;
        this.f1178K = false;
        this.f1179L = false;
        this.f1180M = null;
        this.f1181N = null;
        this.f1182O = null;
        this.f1183P = null;
        this.f1184Q = null;
        this.f1185R = null;
        this.f1186S = null;
        this.f1187T = null;
        this.f1188U = null;
        this.f1189V = true;
        this.f1190W = null;
        this.f1191X = null;
        this.f1192Y = false;
        this.f1193Z = "auto";
        this.f1194a0 = 150;
        this.f1195b0 = false;
        this.f1196c0 = null;
        this.f1156c = c1600a;
        this.f1202z = str;
        this.f1158e = str3;
        this.f1161h = jSONObject;
        m1451a(iFrameView, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0140 A[Catch: JSONException -> 0x014c, TRY_LEAVE, TryCatch #2 {JSONException -> 0x014c, blocks: (B:69:0x013c, B:71:0x0140), top: B:144:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ed  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1444e(IWebview iWebview, JSONArray jSONArray, C1602c c1602c) throws JSONException, NumberFormatException {
        boolean z;
        boolean z2;
        char c2;
        JSONObject jSONObject;
        boolean z3;
        if (c1602c.f1177J) {
            return;
        }
        AdaFrameItem adaFrameItemObtainWebviewParent = (AdaFrameItem) c1602c.f1201y;
        ViewOptions viewOptionsObtainFrameOptions = adaFrameItemObtainWebviewParent.obtainFrameOptions();
        JSONObject jSONObject2 = JSONUtil.getJSONObject(jSONArray, 0);
        if (!viewOptionsObtainFrameOptions.isTabItem.booleanValue() || jSONObject2.isNull("background")) {
            z = false;
        } else {
            try {
                String string = JSONUtil.getString(jSONObject2, "background");
                jSONObject2.remove("background");
                jSONObject2.put(AbsoluteConst.JSON_KEY_TABBG, string);
                z = true;
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        boolean zM1458a = m1458a(jSONObject2, true);
        boolean zIsNull = jSONObject2.isNull("background");
        if (!zIsNull) {
            String lowerCase = JSONUtil.getString(jSONObject2, "background").toLowerCase(Locale.ENGLISH);
            z2 = !TextUtils.isEmpty(lowerCase) && lowerCase.equals("transparent");
        }
        if (!jSONObject2.isNull(AbsoluteConst.JSON_KEY_WEBBG_TRANSPARENT) && JSONUtil.getBoolean(jSONObject2, AbsoluteConst.JSON_KEY_WEBBG_TRANSPARENT)) {
            ((AdaWebview) c1602c.f1201y.obtainWebView()).setBgcolor(0);
        }
        if (c1602c.f1178K || (!zIsNull && !z2)) {
            if (zIsNull) {
                c2 = 0;
            } else {
                try {
                    String string2 = JSONUtil.getString(jSONObject2, "background");
                    if (jSONObject2.isNull(AbsoluteConst.JSON_KEY_ANIMATION_ALPHA_BG)) {
                        c2 = 0;
                    } else {
                        c2 = 0;
                        try {
                            viewOptionsObtainFrameOptions.mJsonViewOption.put(AbsoluteConst.JSON_KEY_ANIMATION_ALPHA_BG, JSONUtil.getString(jSONObject2, AbsoluteConst.JSON_KEY_ANIMATION_ALPHA_BG));
                        } catch (JSONException e3) {
                            e = e3;
                            e.printStackTrace();
                            if (adaFrameItemObtainWebviewParent.obtainFrameOptions().titleNView == null) {
                            }
                            adaFrameItemObtainWebviewParent = c1602c.f1201y.obtainWebviewParent();
                            if (jSONObject != null) {
                                adaFrameItemObtainWebviewParent.obtainFrameOptions().titleNView = jSONObject;
                            }
                            if (adaFrameItemObtainWebviewParent.obtainFrameOptions().getParentViewRect() == null) {
                            }
                            if (viewOptionsObtainFrameOptions.hasBackground()) {
                            }
                            adaFrameItemObtainWebviewParent.obtainFrameOptions().allowUpdate = true;
                            ViewOptions viewOptionsObtainFrameOptions2 = adaFrameItemObtainWebviewParent.obtainFrameOptions();
                            int i2 = viewOptionsObtainFrameOptions2.maskColor;
                            if (viewOptionsObtainFrameOptions2.titleNView == null) {
                            }
                            ViewOptions viewOptionsCreateViewOptionsData = ViewOptions.createViewOptionsData(viewOptionsObtainFrameOptions2, viewOptionsObtainFrameOptions2.getParentViewRect());
                            IWebview iWebviewObtainWebView = this.f1201y.obtainWebView();
                            iWebviewObtainWebView.setWebviewProperty(AbsoluteConst.JSON_KEY_SHAREABLE, jSONObject2.optString(AbsoluteConst.JSON_KEY_SHAREABLE));
                            if (!JSONUtil.isNull(jSONObject2, AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN)) {
                            }
                            if (jSONObject2.has(AbsoluteConst.EVENTS_PULL_TO_REFRESH)) {
                            }
                            if (!JSONUtil.isNull(jSONObject2, "bounce")) {
                            }
                            iWebview.setWebViewCacheMode(viewOptionsCreateViewOptionsData.mCacheMode);
                            JSONUtil.combinJSONObject(this.f1161h, jSONObject2);
                            m1428f();
                            if (JSONUtil.isNull(jSONObject2, "titleNView")) {
                            }
                            if (!JSONUtil.isNull(jSONObject2, AbsoluteConst.JSON_KEY_UNINVIEW)) {
                            }
                            if (c1602c.f1176I) {
                            }
                            if (zIsNull) {
                            }
                            this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 75, new Object[]{c1602c.f1201y});
                        }
                    }
                    viewOptionsObtainFrameOptions.mJsonViewOption.put("background", string2);
                    if (jSONObject2.has(AbsoluteConst.JSON_KEY_DEBUG_REFRESH)) {
                        viewOptionsObtainFrameOptions.mJsonViewOption.put(AbsoluteConst.JSON_KEY_DEBUG_REFRESH, JSONUtil.getJSONObject(jSONObject2, AbsoluteConst.JSON_KEY_DEBUG_REFRESH));
                    }
                    if (jSONObject2.has("isUniH5")) {
                        viewOptionsObtainFrameOptions.mJsonViewOption.put("isUniH5", JSONUtil.getBoolean(jSONObject2, "isUniH5"));
                    }
                    viewOptionsObtainFrameOptions.updateViewData(viewOptionsObtainFrameOptions.mJsonViewOption);
                } catch (JSONException e4) {
                    e = e4;
                    c2 = 0;
                }
            }
            jSONObject = adaFrameItemObtainWebviewParent.obtainFrameOptions().titleNView == null ? adaFrameItemObtainWebviewParent.obtainFrameOptions().titleNView : null;
            adaFrameItemObtainWebviewParent = c1602c.f1201y.obtainWebviewParent();
            if (jSONObject != null && adaFrameItemObtainWebviewParent.obtainFrameOptions().titleNView == null) {
                adaFrameItemObtainWebviewParent.obtainFrameOptions().titleNView = jSONObject;
            }
            if (adaFrameItemObtainWebviewParent.obtainFrameOptions().getParentViewRect() == null) {
                AbsMgr absMgr = this.f1156c.f1131d;
                IMgr.MgrType mgrType = IMgr.MgrType.WindowMgr;
                Object[] objArr = new Object[1];
                objArr[c2] = c1602c.f1201y;
                absMgr.processEvent(mgrType, 74, objArr);
            }
        }
        if (viewOptionsObtainFrameOptions.hasBackground()) {
            adaFrameItemObtainWebviewParent = c1602c.f1201y.obtainWebviewParent();
        }
        adaFrameItemObtainWebviewParent.obtainFrameOptions().allowUpdate = true;
        ViewOptions viewOptionsObtainFrameOptions22 = adaFrameItemObtainWebviewParent.obtainFrameOptions();
        int i22 = viewOptionsObtainFrameOptions22.maskColor;
        try {
        } catch (JSONException e5) {
            e5.printStackTrace();
        }
        JSONObject jSONObject3 = viewOptionsObtainFrameOptions22.titleNView == null ? new JSONObject(viewOptionsObtainFrameOptions22.titleNView.toString()) : null;
        ViewOptions viewOptionsCreateViewOptionsData2 = ViewOptions.createViewOptionsData(viewOptionsObtainFrameOptions22, viewOptionsObtainFrameOptions22.getParentViewRect());
        IWebview iWebviewObtainWebView2 = this.f1201y.obtainWebView();
        iWebviewObtainWebView2.setWebviewProperty(AbsoluteConst.JSON_KEY_SHAREABLE, jSONObject2.optString(AbsoluteConst.JSON_KEY_SHAREABLE));
        if (!JSONUtil.isNull(jSONObject2, AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN)) {
            iWebviewObtainWebView2.setWebviewProperty(AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN, jSONObject2.optString(AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN));
        }
        if (jSONObject2.has(AbsoluteConst.EVENTS_PULL_TO_REFRESH)) {
            c1602c.f1201y.obtainWebView().setWebViewEvent(AbsoluteConst.PULL_DOWN_REFRESH, JSONUtil.combinJSONObject(viewOptionsObtainFrameOptions22.mPullToRefresh, JSONUtil.getJSONObject(jSONObject2, AbsoluteConst.EVENTS_PULL_TO_REFRESH)));
        }
        if (!JSONUtil.isNull(jSONObject2, "bounce")) {
            iWebviewObtainWebView2.setWebviewProperty("bounce", jSONObject2.optString("bounce"));
        }
        iWebview.setWebViewCacheMode(viewOptionsCreateViewOptionsData2.mCacheMode);
        JSONUtil.combinJSONObject(this.f1161h, jSONObject2);
        m1428f();
        if (JSONUtil.isNull(jSONObject2, "titleNView")) {
            m1434a(iWebview, c1602c, jSONObject3, jSONObject2.optJSONObject("titleNView"));
        } else if (!JSONUtil.isNull(jSONObject2, "navigationbar")) {
            m1434a(iWebview, c1602c, jSONObject3, jSONObject2.optJSONObject("navigationbar"));
        }
        if (!JSONUtil.isNull(jSONObject2, AbsoluteConst.JSON_KEY_UNINVIEW)) {
            m1440a(c1602c, jSONObject2.optJSONObject(AbsoluteConst.JSON_KEY_UNINVIEW));
        }
        if (c1602c.f1176I) {
            z3 = z;
            boolean zUpdateViewData = adaFrameItemObtainWebviewParent.obtainFrameOptions().updateViewData(jSONObject2);
            adaFrameItemObtainWebviewParent.obtainFrameOptions_Birth().updateViewData(jSONObject2);
            ViewOptions viewOptionsObtainFrameOptions3 = adaFrameItemObtainWebviewParent.obtainFrameOptions();
            iWebviewObtainWebView2.setScrollIndicator(viewOptionsObtainFrameOptions3.getScrollIndicator());
            iWebviewObtainWebView2.setWebviewProperty(AbsoluteConst.JSON_KEY_SCALABLE, String.valueOf(viewOptionsObtainFrameOptions3.scalable));
            iWebviewObtainWebView2.setWebviewProperty("injection", viewOptionsCreateViewOptionsData2.mInjection);
            iWebviewObtainWebView2.setWebviewProperty("plusrequire", viewOptionsCreateViewOptionsData2.mPlusrequire);
            iWebviewObtainWebView2.setWebviewProperty("geolocation", viewOptionsCreateViewOptionsData2.mGeoInject);
            if (zUpdateViewData) {
                ViewOptions viewOptionsObtainFrameOptions4 = adaFrameItemObtainWebviewParent.obtainFrameOptions();
                int i3 = viewOptionsObtainFrameOptions4.left;
                AdaFrameItem.LayoutParamsUtil.setViewLayoutParams(c1602c.f1201y.obtainMainView(), viewOptionsObtainFrameOptions4.left, viewOptionsObtainFrameOptions4.top, viewOptionsObtainFrameOptions4.width, viewOptionsObtainFrameOptions4.height);
            }
        } else {
            int i4 = viewOptionsCreateViewOptionsData2.background;
            float f2 = viewOptionsCreateViewOptionsData2.opacity;
            boolean zUpdateViewData2 = viewOptionsCreateViewOptionsData2.updateViewData(jSONObject2);
            z3 = z;
            boolean z4 = (PdrUtil.checkAlphaTransparent(i4) != PdrUtil.checkAlphaTransparent(viewOptionsCreateViewOptionsData2.background)) | (f2 != viewOptionsCreateViewOptionsData2.opacity);
            if (jSONObject2.has(AbsoluteConst.JSON_KEY_RENDER)) {
                c1602c.f1201y.setNeedRender(PdrUtil.isEquals(jSONObject2.optString(AbsoluteConst.JSON_KEY_RENDER, "onscreen"), "always"));
            }
            c1602c.f1178K = viewOptionsCreateViewOptionsData2.hasBackground();
            if (!JSONUtil.isNull(jSONObject2, AbsoluteConst.JSON_KEY_SCROLLINDICATOR)) {
                iWebviewObtainWebView2.setScrollIndicator(viewOptionsCreateViewOptionsData2.getScrollIndicator());
            }
            if (!JSONUtil.isNull(jSONObject2, AbsoluteConst.JSON_KEY_SCALABLE)) {
                iWebviewObtainWebView2.setWebviewProperty(AbsoluteConst.JSON_KEY_SCALABLE, String.valueOf(viewOptionsCreateViewOptionsData2.scalable));
            }
            iWebviewObtainWebView2.setWebviewProperty("injection", viewOptionsCreateViewOptionsData2.mInjection);
            iWebviewObtainWebView2.setWebviewProperty("plusrequire", viewOptionsCreateViewOptionsData2.mPlusrequire);
            iWebviewObtainWebView2.setWebviewProperty("geolocation", viewOptionsCreateViewOptionsData2.mGeoInject);
            AnimOptions animOptions = adaFrameItemObtainWebviewParent.getAnimOptions();
            if (JSONUtil.isNull(jSONObject2, AbsoluteConst.JSON_KEY_TRANSITION)) {
                animOptions.duration = 0;
            } else {
                animOptions.parseTransition(viewOptionsCreateViewOptionsData2.transition);
                if (viewOptionsCreateViewOptionsData2.transition.isNull("duration")) {
                    animOptions.duration = 0;
                }
            }
            if (!JSONUtil.isNull(jSONObject2, "transform")) {
                animOptions.parseTransform(viewOptionsCreateViewOptionsData2.transform);
            }
            if (zUpdateViewData2 || zM1458a || z4) {
                this.f1201y.setFrameOptions_Animate(viewOptionsCreateViewOptionsData2);
                adaFrameItemObtainWebviewParent.setFrameOptions_Animate(viewOptionsCreateViewOptionsData2);
                ((AdaFrameItem) c1602c.f1201y).getAnimOptions().mOption = (byte) 2;
                IFrameView iFrameView = c1602c.f1201y;
                Boolean boolValueOf = Boolean.valueOf(zUpdateViewData2);
                if (zUpdateViewData2) {
                    zM1458a = false;
                }
                this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 7, new Object[]{iFrameView, boolValueOf, Boolean.valueOf(zM1458a), Boolean.valueOf(z4)});
            } else {
                viewOptionsObtainFrameOptions22.updateViewData(jSONObject2);
                if (i22 != viewOptionsCreateViewOptionsData2.maskColor) {
                    adaFrameItemObtainWebviewParent.obtainFrameOptions().maskColor = viewOptionsCreateViewOptionsData2.maskColor;
                    ((AdaFrameView) c1602c.f1201y).obtainFrameOptions().maskColor = viewOptionsCreateViewOptionsData2.maskColor;
                    ((AdaFrameView) c1602c.f1201y).obtainMainView().invalidate();
                }
            }
        }
        if (zIsNull || z3) {
            this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 75, new Object[]{c1602c.f1201y});
        }
    }

    /* renamed from: b */
    public boolean m1463b(AbstractC1601b abstractC1601b) {
        ArrayList arrayList = this.f1180M;
        if (arrayList == null) {
            return false;
        }
        return arrayList.contains(abstractC1601b);
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: d */
    public AdaFrameItem mo1426d() {
        return (AdaFrameItem) this.f1201y;
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: h */
    public String mo1430h() {
        if (PdrUtil.isEmpty(m1480r().obtainFrameId())) {
            String str = this.f1158e;
            String str2 = this.f1157d;
            JSONObject jSONObject = this.f1200x;
            return StringUtil.format("(function(){return {'uuid':'%s','id':%s,'identity':'%s','extras':%s}})()", str, Constants.Name.UNDEFINED, str2, jSONObject != null ? jSONObject.toString() : "{}");
        }
        String str3 = this.f1158e;
        String strObtainFrameId = m1480r().obtainFrameId();
        String str4 = this.f1157d;
        JSONObject jSONObject2 = this.f1200x;
        return StringUtil.format("(function(){return {'uuid':'%s','id':'%s','identity':'%s','extras':%s}})()", str3, strObtainFrameId, str4, jSONObject2 != null ? jSONObject2.toString() : "{}");
    }

    /* renamed from: d */
    private void m1443d(IWebview iWebview, JSONArray jSONArray, C1602c c1602c) throws JSONException, NumberFormatException {
        String string = JSONUtil.getString(jSONArray, 0);
        String string2 = JSONUtil.getString(jSONArray, 1);
        AnimOptions animOptions = ((AdaFrameItem) c1602c.f1201y).getAnimOptions();
        if (!PdrUtil.isEmpty(string2)) {
            animOptions.duration_close = PdrUtil.parseInt(string2, animOptions.duration_close);
        } else {
            animOptions.duration_close = animOptions.duration_show;
        }
        animOptions.setCloseAnimType(string);
        animOptions.mOption = (byte) 3;
        Logger.m894d(Logger.VIEW_VISIBLE_TAG, "NWindow.hide view=" + c1602c.mo1426d());
        if (c1602c.f1173F) {
            if (c1602c.m1448k()) {
                m1436a(iWebview, JSONUtil.getJSONObject(jSONArray, 2), c1602c, string);
                this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 23, c1602c.f1201y);
            } else {
                onCallBack("hide", null);
                c1602c.f1201y.setVisible(false, true);
            }
            c1602c.f1173F = false;
        } else {
            c1602c.f1201y.setVisible(false, true);
        }
        c1602c.f1174G = true;
    }

    /* renamed from: a */
    public void m1457a(boolean z) {
        this.f1195b0 = z;
    }

    /* renamed from: a */
    public void m1451a(IFrameView iFrameView, String str) {
        if (iFrameView != null) {
            this.f1201y = iFrameView;
            IWebview iWebviewObtainWebView = iFrameView.obtainWebView();
            if (iWebviewObtainWebView != null) {
                iWebviewObtainWebView.initWebviewUUID(this.f1158e);
                iWebviewObtainWebView.setFrameId(str);
            }
        }
    }

    /* renamed from: b */
    protected void m1461b(C1602c c1602c) {
        if (this.f1191X == null) {
            this.f1191X = new ArrayList();
        }
        this.f1191X.add(c1602c);
        c1602c.f1190W = this;
        if (c1602c.m1480r() != null) {
            c1602c.m1480r().setOpener(m1480r());
        }
    }

    /* renamed from: c */
    protected void m1468c(AbstractC1601b abstractC1601b) throws NumberFormatException {
        ArrayList arrayList = this.f1180M;
        if (arrayList == null || !arrayList.contains(abstractC1601b)) {
            return;
        }
        this.f1180M.remove(abstractC1601b);
        abstractC1601b.f1154a = null;
        byte bM1425c = abstractC1601b.m1425c();
        boolean z = abstractC1601b instanceof C1602c;
        if (bM1425c == AbstractC1601b.f1147n) {
            this.f1201y.obtainWebView().removeFrameItem(abstractC1601b.mo1426d());
            return;
        }
        if (bM1425c == AbstractC1601b.f1148o) {
            this.f1201y.obtainWebviewParent().removeFrameItem(abstractC1601b.mo1426d());
        } else if (bM1425c == AbstractC1601b.f1149p) {
            this.f1201y.removeFrameItem(abstractC1601b.mo1426d());
            if (z) {
                this.f1201y.obtainWebviewParent().obtainFrameOptions().delRelViewRect(abstractC1601b.mo1426d().obtainFrameOptions());
            }
            mo1426d().resize();
        }
    }

    /* renamed from: a */
    protected void m1452a(IWebview iWebview, String str) {
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "ad", "addNativeView", new Object[]{this.f1201y, str}});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d1  */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.dcloud.common.DHInterface.IWebview] */
    /* JADX WARN: Type inference failed for: r3v33, types: [io.dcloud.common.DHInterface.IFrameView] */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.dcloud.common.DHInterface.IFrameView] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m1455a(AbstractC1601b abstractC1601b) throws JSONException, NumberFormatException {
        boolean z;
        ViewOptions viewOptionsObtainFrameOptions;
        AdaContainerFrameItem adaContainerFrameItem;
        AdaContainerFrameItem adaContainerFrameItem2;
        String titleNViewId;
        Object titleNView;
        JSONObject jSONObject;
        int i2;
        if (this.f1180M == null) {
            this.f1180M = new ArrayList(2);
        }
        AdaFrameItem adaFrameItemMo1426d = abstractC1601b.mo1426d();
        byte bM1425c = abstractC1601b.m1425c();
        if (bM1425c == ViewRect.POSITION_DOCK) {
            adaFrameItemMo1426d.setPosition(abstractC1601b.m1423b());
        } else {
            adaFrameItemMo1426d.setPosition(bM1425c);
        }
        if (this.f1180M.contains(abstractC1601b)) {
            return;
        }
        AdaContainerFrameItem adaContainerFrameItemObtainWebView = null;
        if (abstractC1601b instanceof C1602c) {
            C1602c c1602c = (C1602c) abstractC1601b;
            m1437a(abstractC1601b, c1602c);
            if (this.f1156c.m1394a(c1602c) && this.f1173F) {
                c1602c.f1168A = 4;
                this.f1156c.m1409f(c1602c);
            }
            if (abstractC1601b.mo1426d().obtainMainView().getVisibility() != 0 && !c1602c.f1174G) {
                c1602c.f1173F = true;
                c1602c.f1201y.setVisible(true, true);
                IFrameView iFrameView = c1602c.f1201y;
                if (iFrameView instanceof AdaFrameView) {
                    ((AdaFrameView) iFrameView).dispatchFrameViewEvents(AbsoluteConst.EVENTS_CHILD_INITIALIZE_SHOW, null);
                }
                Logger.m894d(Logger.VIEW_VISIBLE_TAG, "NWindow.appendView childView set visible true");
            }
            this.f1156c.m1402c(c1602c.f1201y);
            Logger.m894d(Logger.VIEW_VISIBLE_TAG, "append " + c1602c.f1201y);
            c1602c.f1179L = true;
            c1602c.f1176I = true;
            if (c1602c.m1480r() != null && BaseInfo.isUniAppAppid(c1602c.m1480r().obtainApp())) {
                c1602c.m1480r().setIWebViewFocusable(true);
            }
        } else if (abstractC1601b instanceof C1603d) {
            C1603d c1603d = (C1603d) abstractC1601b;
            c1603d.m1483i();
            c1603d.m1482a(true);
        } else {
            z = false;
            JSONObject jSONObject2 = abstractC1601b.f1161h;
            viewOptionsObtainFrameOptions = ((AdaFrameItem) this.f1201y).obtainFrameOptions();
            AdaWebViewParent adaWebViewParentObtainWebviewParent = this.f1201y.obtainWebviewParent();
            ViewOptions viewOptionsObtainFrameOptions2 = adaWebViewParentObtainWebviewParent.obtainFrameOptions();
            ViewOptions viewOptionsObtainFrameOptions3 = adaFrameItemMo1426d.obtainFrameOptions();
            if (bM1425c != AbstractC1601b.f1149p) {
                ?? r3 = this.f1201y;
                viewOptionsObtainFrameOptions2.setParentViewRect(viewOptionsObtainFrameOptions.getParentViewRect());
                viewOptionsObtainFrameOptions2.updateViewData(viewOptionsObtainFrameOptions);
                adaContainerFrameItem = r3;
            } else {
                if (bM1425c == AbstractC1601b.f1148o) {
                    adaContainerFrameItemObtainWebView = this.f1201y;
                } else if (bM1425c == AbstractC1601b.f1147n) {
                    adaContainerFrameItemObtainWebView = this.f1201y.obtainWebView();
                }
                viewOptionsObtainFrameOptions3.setParentViewRect(((AdaFrameView) this.f1201y).obtainFrameOptions());
                adaContainerFrameItem = adaContainerFrameItemObtainWebView;
            }
            AdaContainerFrameItem adaContainerFrameItem3 = adaContainerFrameItem;
            if (!viewOptionsObtainFrameOptions.hasBackground()) {
                viewOptionsObtainFrameOptions3.updateViewData(jSONObject2, viewOptionsObtainFrameOptions2.width, viewOptionsObtainFrameOptions2.height, viewOptionsObtainFrameOptions2.mWebviewScale);
                if (viewOptionsObtainFrameOptions3.hasBackground()) {
                    viewOptionsObtainFrameOptions3.left = 0;
                    viewOptionsObtainFrameOptions3.top = 0;
                    viewOptionsObtainFrameOptions3.anim_top = 0;
                    viewOptionsObtainFrameOptions3.anim_left = 0;
                }
            } else {
                viewOptionsObtainFrameOptions3.updateViewData(jSONObject2, viewOptionsObtainFrameOptions.width, viewOptionsObtainFrameOptions.height, viewOptionsObtainFrameOptions.mWebviewScale);
            }
            if (bM1425c == AbstractC1601b.f1149p) {
                viewOptionsObtainFrameOptions3.setParentViewRect(adaContainerFrameItem3.obtainFrameOptions());
                ViewRect.layoutDockViewRect(viewOptionsObtainFrameOptions2, viewOptionsObtainFrameOptions3);
                adaWebViewParentObtainWebviewParent.mNeedOrientationUpdate = true;
                viewOptionsObtainFrameOptions2.putRelViewRect(viewOptionsObtainFrameOptions3);
                int i3 = viewOptionsObtainFrameOptions2.left;
                int i4 = viewOptionsObtainFrameOptions2.top;
                int i5 = viewOptionsObtainFrameOptions2.width;
                int i6 = viewOptionsObtainFrameOptions2.height;
                if (BaseInfo.isImmersive && viewOptionsObtainFrameOptions2.isStatusbar) {
                    if (!viewOptionsObtainFrameOptions.isHeightAbsolute()) {
                        i6 += DeviceInfo.sStatusBarHeight;
                    }
                    i4 += DeviceInfo.sStatusBarHeight;
                }
                Logger.m894d(Logger.VIEW_VISIBLE_TAG, "NWindow.appendView ---> _webview left=" + i3 + ";top=" + i4 + ";width=" + i5 + ";height=" + i6);
                AdaFrameItem.LayoutParamsUtil.setViewLayoutParams(adaWebViewParentObtainWebviewParent.obtainMainView(), i3, i4, i5, i6);
            }
            int i7 = viewOptionsObtainFrameOptions3.width;
            int i8 = viewOptionsObtainFrameOptions3.height;
            int i9 = viewOptionsObtainFrameOptions3.left;
            int i10 = viewOptionsObtainFrameOptions3.top;
            abstractC1601b.mo1417a(viewOptionsObtainFrameOptions2.left, viewOptionsObtainFrameOptions2.top, viewOptionsObtainFrameOptions2.width, viewOptionsObtainFrameOptions2.height, i7, i8);
            Logger.m894d(Logger.VIEW_VISIBLE_TAG, "NWindow.appendView childView=" + abstractC1601b.mo1426d());
            adaContainerFrameItem2 = adaContainerFrameItem3;
            adaFrameItemMo1426d.setParentFrameItem(adaContainerFrameItem2);
            if (!z) {
                int i11 = (bM1425c != AbstractC1601b.f1147n || viewOptionsObtainFrameOptions3.hasHeightAbsolutevalue() || (i2 = viewOptionsObtainFrameOptions2.height) <= 0) ? i8 : i2;
                m1433a(adaContainerFrameItem3, adaFrameItemMo1426d, adaFrameItemMo1426d.obtainMainView().getLayoutParams(), i9, i10, i7, i11);
                int iConvertToScreenInt = i10;
                if (bM1425c == AbstractC1601b.f1149p && abstractC1601b.m1423b() == AbstractC1601b.f1152s && (jSONObject = viewOptionsObtainFrameOptions.titleNView) != null && TitleNViewUtil.isTitleTypeForDef(jSONObject)) {
                    iConvertToScreenInt += PdrUtil.convertToScreenInt("44px", 0, 0, this.f1201y.obtainWebView().getScale());
                }
                if (!viewOptionsObtainFrameOptions3.isStatusbar && viewOptionsObtainFrameOptions.isStatusbar) {
                    iConvertToScreenInt += DeviceInfo.sStatusBarHeight;
                    if (viewOptionsObtainFrameOptions3.isBottomAbsolute()) {
                        i11 -= DeviceInfo.sStatusBarHeight;
                    }
                }
                if (viewOptionsObtainFrameOptions3.isStatusbar && !viewOptionsObtainFrameOptions3.isBottomAbsolute()) {
                    i11 += DeviceInfo.sStatusBarHeight;
                }
                if (i11 < -1) {
                    i11 = -1;
                }
                AdaFrameItem.LayoutParamsUtil.setViewLayoutParams(adaFrameItemMo1426d.obtainMainView(), i9, iConvertToScreenInt, i7, i11);
            } else {
                adaContainerFrameItem3.addFrameItem(abstractC1601b.mo1426d(), AdaFrameItem.LayoutParamsUtil.createLayoutParams(i9, i10, i7, i8));
            }
            this.f1180M.add(abstractC1601b);
            abstractC1601b.f1154a = this;
            ((AdaFrameView) this.f1201y).sortNativeViewBringToFront();
            if (adaContainerFrameItem2.obtainFrameOptions().isStatusbar) {
                abstractC1601b.mo1426d().resize();
            }
            titleNViewId = TitleNViewUtil.getTitleNViewId(this.f1201y);
            if (PdrUtil.isEmpty(titleNViewId) && (titleNView = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, this.f1201y.obtainWebView(), this.f1201y, titleNViewId)) != null && (titleNView instanceof ITitleNView)) {
                ((ITitleNView) titleNView).reMeasure();
                return;
            }
            return;
        }
        z = true;
        JSONObject jSONObject22 = abstractC1601b.f1161h;
        viewOptionsObtainFrameOptions = ((AdaFrameItem) this.f1201y).obtainFrameOptions();
        AdaWebViewParent adaWebViewParentObtainWebviewParent2 = this.f1201y.obtainWebviewParent();
        ViewOptions viewOptionsObtainFrameOptions22 = adaWebViewParentObtainWebviewParent2.obtainFrameOptions();
        ViewOptions viewOptionsObtainFrameOptions32 = adaFrameItemMo1426d.obtainFrameOptions();
        if (bM1425c != AbstractC1601b.f1149p) {
        }
        AdaContainerFrameItem adaContainerFrameItem32 = adaContainerFrameItem;
        if (!viewOptionsObtainFrameOptions.hasBackground()) {
        }
        if (bM1425c == AbstractC1601b.f1149p) {
        }
        int i72 = viewOptionsObtainFrameOptions32.width;
        int i82 = viewOptionsObtainFrameOptions32.height;
        int i92 = viewOptionsObtainFrameOptions32.left;
        int i102 = viewOptionsObtainFrameOptions32.top;
        abstractC1601b.mo1417a(viewOptionsObtainFrameOptions22.left, viewOptionsObtainFrameOptions22.top, viewOptionsObtainFrameOptions22.width, viewOptionsObtainFrameOptions22.height, i72, i82);
        Logger.m894d(Logger.VIEW_VISIBLE_TAG, "NWindow.appendView childView=" + abstractC1601b.mo1426d());
        adaContainerFrameItem2 = adaContainerFrameItem32;
        adaFrameItemMo1426d.setParentFrameItem(adaContainerFrameItem2);
        if (!z) {
        }
        this.f1180M.add(abstractC1601b);
        abstractC1601b.f1154a = this;
        ((AdaFrameView) this.f1201y).sortNativeViewBringToFront();
        if (adaContainerFrameItem2.obtainFrameOptions().isStatusbar) {
        }
        titleNViewId = TitleNViewUtil.getTitleNViewId(this.f1201y);
        if (PdrUtil.isEmpty(titleNViewId)) {
        }
    }

    /* renamed from: b */
    protected void m1459b(IWebview iWebview, String str) {
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "barcode", "appendToFrameView", new Object[]{this.f1201y, str}});
    }

    /* renamed from: b */
    void m1460b(IWebview iWebview, JSONArray jSONArray, C1602c c1602c) throws JSONException, NumberFormatException {
        if (c1602c.f1176I) {
            if (!c1602c.f1177J) {
                this.f1156c.m1397b(c1602c);
                if (c1602c.f1179L) {
                    C1602c c1602c2 = c1602c.f1154a;
                    if (c1602c2 != null) {
                        c1602c2.m1468c(c1602c);
                    }
                    c1602c.mo1426d().onDispose();
                    c1602c.mo1426d().dispose();
                } else {
                    String string = JSONUtil.getString(jSONArray, 0);
                    String string2 = JSONUtil.getString(jSONArray, 1);
                    AnimOptions animOptions = ((AdaFrameItem) c1602c.f1201y).getAnimOptions();
                    if (PdrUtil.isEmpty(string)) {
                        string = "auto";
                    }
                    if (!PdrUtil.isEmpty(string2)) {
                        animOptions.duration_close = PdrUtil.parseInt(string2, animOptions.duration_close);
                    } else if (string.equals(AnimOptions.ANIM_POP_OUT)) {
                        animOptions.duration_close = 360;
                    } else {
                        animOptions.duration_close = animOptions.duration_show;
                    }
                    animOptions.setCloseAnimType(string);
                    animOptions.mOption = (byte) 1;
                    m1436a(iWebview, JSONUtil.getJSONObject(jSONArray, 2), c1602c, string);
                    this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 2, c1602c.f1201y);
                }
            }
        } else {
            this.f1156c.m1397b(c1602c);
            c1602c.mo1426d().onDispose();
            c1602c.mo1426d().dispose();
        }
        c1602c.mo1427e();
    }

    /* renamed from: c */
    protected void m1467c(IWebview iWebview, String str) {
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "livepusher", "appendToFrameView", new Object[]{this.f1201y, str}});
    }

    /* renamed from: c */
    private void m1442c(IWebview iWebview, JSONArray jSONArray, C1602c c1602c) throws JSONException {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        Rect rect;
        String string = JSONUtil.getString(jSONArray, 0);
        String string2 = JSONUtil.getString(jSONArray, 1);
        View viewObtainMainView = this.f1156c.m1388a(string2, string2, (String) null).mo1426d().obtainMainView();
        String string3 = JSONUtil.getString(jSONArray, 2);
        JSONObject jSONObject = JSONUtil.getJSONObject(jSONArray, 3);
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("check", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("checkKeyboard", false);
            boolean zOptBoolean3 = jSONObject.optBoolean("wholeContent");
            String strOptString = jSONObject.optString("bit", "RGB565");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clip");
            if (jSONObjectOptJSONObject != null) {
                int width = viewObtainMainView.getWidth();
                int height = viewObtainMainView.getHeight();
                float scale = iWebview.getScale();
                Rect rect2 = new Rect(PdrUtil.convertToScreenInt(jSONObjectOptJSONObject.optString("left"), width, 0, scale), PdrUtil.convertToScreenInt(jSONObjectOptJSONObject.optString("top"), height, 0, scale), PdrUtil.convertToScreenInt(jSONObjectOptJSONObject.optString("width"), width, width, scale), PdrUtil.convertToScreenInt(jSONObjectOptJSONObject.optString("height"), height, height, scale));
                str = strOptString;
                z3 = zOptBoolean3;
                rect = rect2;
                z = zOptBoolean;
                z2 = zOptBoolean2;
            } else {
                str = strOptString;
                z2 = zOptBoolean2;
                z3 = zOptBoolean3;
                rect = null;
                z = zOptBoolean;
            }
        } else {
            str = "RGB565";
            z = false;
            z2 = false;
            z3 = false;
            rect = null;
        }
        iWebview.obtainFrameView().draw(viewObtainMainView, m1445g(iWebview, string), z, z2, z3, rect, str, TextUtils.isEmpty(string3) ? null : new h(iWebview, string3), TextUtils.isEmpty(string3) ? null : new i(iWebview, string3));
    }

    /* renamed from: b */
    boolean m1465b(String str, String str2, boolean z) {
        ArrayList arrayList = this.f1180M;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                AbstractC1601b abstractC1601b = (AbstractC1601b) this.f1180M.get(size);
                if (abstractC1601b instanceof C1602c) {
                    C1602c c1602c = (C1602c) abstractC1601b;
                    if (c1602c.f1173F && c1602c.m1465b(str, str2, z)) {
                        return true;
                    }
                }
            }
        }
        return m1420a(str) && m1422a(str, str2, z);
    }

    /* renamed from: c */
    boolean m1469c(String str, String str2, boolean z) throws JSONException, NumberFormatException {
        ArrayList arrayList = this.f1180M;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                AbstractC1601b abstractC1601b = (AbstractC1601b) this.f1180M.get(size);
                if (abstractC1601b instanceof C1602c) {
                    C1602c c1602c = (C1602c) abstractC1601b;
                    if (c1602c.f1173F && c1602c.m1469c(str, str2, z)) {
                        return true;
                    }
                }
            }
        }
        if (m1420a(str)) {
            return m1422a(str, str2, z);
        }
        IFrameView iFrameView = this.f1201y;
        if (iFrameView instanceof AdaFrameView) {
            String str3 = ((AdaFrameView) iFrameView).obtainFrameOptions().historyBack;
            if ((str3.equals("backButton") || str3.equals("all")) && this.f1201y.obtainWebView() != null && this.f1201y.obtainWebView().canGoBack()) {
                this.f1201y.obtainWebView().goBackOrForward(-1);
                return true;
            }
        }
        if ("hide".equals(mo1426d().obtainFrameOptions().backButtonAutoControl)) {
            m1443d(this.f1201y.obtainWebView(), JSONUtil.createJSONArray("['auto',null]"), this);
            return true;
        }
        if ("quit".equals(mo1426d().obtainFrameOptions().backButtonAutoControl)) {
            this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 20, this.f1201y.obtainApp());
            return false;
        }
        if (!AbsoluteConst.EVENTS_CLOSE.equals(mo1426d().obtainFrameOptions().backButtonAutoControl)) {
            return false;
        }
        m1460b(this.f1201y.obtainWebView(), JSONUtil.createJSONArray("['auto',null]"), this);
        return true;
    }

    /* renamed from: b */
    boolean m1464b(String str) {
        ArrayList arrayList = this.f1180M;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                AbstractC1601b abstractC1601b = (AbstractC1601b) this.f1180M.get(size);
                if ((abstractC1601b instanceof C1602c) && ((C1602c) abstractC1601b).m1420a(str)) {
                    return true;
                }
            }
        }
        return m1420a(str);
    }

    /* renamed from: a */
    private void m1437a(AbstractC1601b abstractC1601b, C1602c c1602c) {
        if (!BaseInfo.isBase(abstractC1601b.m1415a()) || this.f1202z.startsWith(DeviceInfo.HTTP_PROTOCOL) || this.f1202z.startsWith(DeviceInfo.HTTPS_PROTOCOL) || c1602c.f1202z.startsWith(DeviceInfo.HTTP_PROTOCOL) || c1602c.f1202z.startsWith(DeviceInfo.HTTPS_PROTOCOL) || TextUtils.isEmpty(this.f1202z) || TextUtils.isEmpty(c1602c.f1202z)) {
            return;
        }
        Log.i(AbsoluteConst.HBUILDER_TAG, StringUtil.format(AbsoluteConst.FILIATIONLOG, C1604e.m1493c(WebResUtil.getHBuilderPrintUrl(c1602c.m1480r().obtainApp().convert2RelPath(m1480r().obtainUrl()))), C1604e.m1493c(WebResUtil.getHBuilderPrintUrl(c1602c.m1480r().obtainUrl()))));
    }

    /* renamed from: a */
    private static void m1433a(IContainerView iContainerView, AdaFrameItem adaFrameItem, ViewGroup.LayoutParams layoutParams, int i2, int i3, int i4, int i5) throws JSONException {
        ViewOptions viewOptionsObtainFrameOptions = adaFrameItem.obtainFrameOptions();
        viewOptionsObtainFrameOptions.left = i2;
        viewOptionsObtainFrameOptions.top = i3;
        viewOptionsObtainFrameOptions.width = i4;
        viewOptionsObtainFrameOptions.height = i5;
        viewOptionsObtainFrameOptions.commitUpdate2JSONObject();
        AdaFrameView adaFrameView = (AdaFrameView) adaFrameItem;
        adaFrameView.isChildOfFrameView = true;
        View viewObtainMainView = adaFrameItem.obtainMainView();
        if (adaFrameView.obtainWebView().isUniWebView()) {
            viewObtainMainView.layout(0, 0, i4, i5);
        } else {
            viewObtainMainView.setTop(0);
            viewObtainMainView.setLeft(0);
        }
        ViewHelper.setX(viewObtainMainView, 0.0f);
        ViewHelper.setY(viewObtainMainView, 0.0f);
        iContainerView.addFrameItem(adaFrameItem, AdaFrameItem.LayoutParamsUtil.createLayoutParams(i2, i3, i4, i5));
        Logger.m894d(Logger.VIEW_VISIBLE_TAG, "appendNWindow Y=" + ViewHelper.getY(viewObtainMainView));
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: e */
    protected void mo1427e() {
        ArrayList arrayList;
        m1446i();
        C1602c c1602c = this.f1190W;
        if (c1602c != null && (arrayList = c1602c.f1191X) != null) {
            arrayList.remove(this);
        }
        this.f1190W = null;
        this.f1154a = null;
        ArrayList arrayList2 = this.f1180M;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                ((AbstractC1601b) obj).mo1427e();
            }
            this.f1180M.clear();
            this.f1180M = null;
        }
        this.f1183P = null;
        this.f1182O = null;
        this.f1184Q = null;
        this.f1185R = null;
        this.f1194a0 = 150;
        this.f1162i = null;
        HashMap map = this.f1155b;
        if (map != null) {
            map.clear();
        }
    }

    /* renamed from: a */
    public static synchronized void m1441a(String str, Object obj, List list, C1602c c1602c) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JSUtil.broadcastWebviewEvent(((C1602c) it.next()).m1480r(), c1602c.f1158e, str, JSONUtil.toJSONableString(String.valueOf(obj)));
        }
        if (list.contains(c1602c)) {
            return;
        }
        JSUtil.broadcastWebviewEvent(c1602c.m1480r(), c1602c.f1158e, str, JSONUtil.toJSONableString(String.valueOf(obj)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: a */
    public String mo1416a(IWebview iWebview, String str, JSONArray jSONArray) throws JSONException {
        String str2;
        Object objProcessEvent;
        JSONObject json;
        C1602c c1602c;
        IWebview iWebviewObtainWebView;
        Object objProcessEvent2;
        IWebview iWebviewObtainWebView2;
        HashMap<String, String> map;
        IWebview iWebviewObtainWebView3;
        IWebview iWebview2;
        IWebview iWebviewObtainWebView4;
        try {
            IApp iAppObtainApp = iWebview.obtainFrameView().obtainApp();
            String strObtainAppId = iAppObtainApp.obtainAppId();
            str2 = null;
            String nonString = "";
            try {
                switch (str.hashCode()) {
                    case -2087705423:
                        if (str.equals("getTitleNView")) {
                            objProcessEvent = this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{this.f1201y.obtainWebView(), "nativeobj", "getNativeView", new Object[]{this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y)}});
                            if (objProcessEvent != null && (objProcessEvent instanceof INativeView) && (json = ((INativeView) objProcessEvent).toJSON()) != null) {
                                return Deprecated_JSUtil.wrapJsVar(json.toString(), false);
                            }
                        }
                        return null;
                    case -2081275691:
                        if (str.equals("canForward")) {
                            Deprecated_JSUtil.execCallback(iWebview, JSONUtil.getString(jSONArray, 0), String.valueOf(this.f1201y.obtainWebView().canGoForward()), JSUtil.f931OK, true, false);
                            return null;
                        }
                        return null;
                    case -2051330937:
                        if (str.equals(AbsoluteConst.EVENTS_LISTEN_RESOURCE_LOADING)) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                            this.f1186S = jSONArray.optString(1);
                            this.f1187T = iWebview;
                            this.f1201y.obtainWebView().setListenResourceLoading(jSONObjectOptJSONObject);
                            return null;
                        }
                        return null;
                    case -2018969440:
                        if (str.equals("setFavoriteOptions")) {
                            this.f1201y.obtainWebView().setWebviewProperty("setFavoriteOptions", jSONArray.getString(0));
                            return null;
                        }
                        return null;
                    case -1815848150:
                        if (str.equals("captureSnapshot")) {
                            m1453a(iWebview, jSONArray, this);
                            return null;
                        }
                        return null;
                    case -1679210541:
                        if (str.equals("setTitleNViewSearchInputFocus")) {
                            Object titleNView = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                            if (titleNView instanceof ITitleNView) {
                                TitleNViewUtil.setTitleNViewSearchInputFocus((ITitleNView) titleNView, jSONArray.optString(0));
                                return null;
                            }
                        }
                        return null;
                    case -1525164844:
                        if (str.equals("appendPreloadJsFile")) {
                            this.f1201y.obtainWebView().appendPreloadJsFile(this.f1201y.obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), JSONUtil.getString(jSONArray, 0)));
                            return null;
                        }
                        return null;
                    case -1476587689:
                        if (str.equals("showSoftKeybord")) {
                            IFrameView iFrameView = this.f1201y;
                            if (iFrameView != null && iFrameView.obtainWebView().isUniService()) {
                                DeviceInfo.showIME(this.f1201y.obtainMainView());
                                return null;
                            }
                            DeviceInfo.showIME(this.f1201y.obtainMainView(), true);
                            return null;
                        }
                        return null;
                    case -1428651141:
                        if (str.equals("setRenderedEventOptions")) {
                            JSONObject jSONObject = JSONUtil.getJSONObject(jSONArray, 0);
                            this.f1193Z = jSONObject.optString("type", this.f1193Z);
                            this.f1194a0 = jSONObject.optInt("interval", this.f1194a0);
                            return null;
                        }
                        return null;
                    case -1411068134:
                        if (str.equals("append")) {
                            String string = JSONUtil.getString(jSONArray, 1);
                            AbstractC1601b abstractC1601bM1385a = this.f1156c.m1385a(string);
                            if (abstractC1601bM1385a == null) {
                                abstractC1601bM1385a = this.f1156c.m1388a(string, string, (String) null);
                            }
                            if (!m1463b(abstractC1601bM1385a) && abstractC1601bM1385a != null) {
                                m1455a(abstractC1601bM1385a);
                                return null;
                            }
                        }
                        return null;
                    case -1389361719:
                        if (str.equals("getNavigationbar")) {
                            objProcessEvent = this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{this.f1201y.obtainWebView(), "nativeobj", "getNativeView", new Object[]{this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y)}});
                            if (objProcessEvent != null) {
                                return Deprecated_JSUtil.wrapJsVar(json.toString(), false);
                            }
                        }
                        return null;
                    case -1295077293:
                        if (str.equals("setSoftinputTemporary")) {
                            DCKeyboardManager.getInstance().setHTMLInputRect(this.f1201y.obtainWebView(), jSONArray.getString(0));
                            return null;
                        }
                        return null;
                    case -1291451675:
                        if (str.equals("evalJS")) {
                            String string2 = JSONUtil.getString(jSONArray, 0);
                            IWebview iWebviewObtainWebView5 = this.f1201y.obtainWebView();
                            String string3 = JSONUtil.getString(jSONArray, 1);
                            if (!PdrUtil.isEmpty(string3)) {
                                string2 = ReceiveJSValue.registerCallback(string2, new b(iWebview, string3));
                            }
                            iWebviewObtainWebView5.evalJS(string2);
                            return null;
                        }
                        return null;
                    case -1278805514:
                        if (str.equals("setAssistantType")) {
                            m1480r().setAssistantType(jSONArray.getString(0));
                            return null;
                        }
                        return null;
                    case -1263963897:
                        if (str.equals("hideTitleNViewButtonRedDot")) {
                            Object titleNView2 = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                            if (titleNView2 instanceof ITitleNView) {
                                TitleNViewUtil.titleNViewButtonRedDot((ITitleNView) titleNView2, jSONArray.optJSONObject(0), false);
                                return null;
                            }
                        }
                        return null;
                    case -1263826761:
                        if (str.equals("resetBounce")) {
                            this.f1201y.obtainWebView().endWebViewEvent(AbsoluteConst.BOUNCE_REGISTER);
                            return null;
                        }
                        return null;
                    case -1249348039:
                        if (str.equals("getUrl")) {
                            return Deprecated_JSUtil.wrapJsVar(this.f1201y.obtainWebView().obtainFullUrl(), true);
                        }
                        return null;
                    case -1205263208:
                        if (str.equals("removeFromParent") && (c1602c = this.f1154a) != null && c1602c.m1463b((AbstractC1601b) this)) {
                            c1602c.m1468c(this);
                            return null;
                        }
                        return null;
                    case -1199488876:
                        if (str.equals("setTitleNViewButtonBadge")) {
                            Object titleNView3 = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                            if (titleNView3 instanceof ITitleNView) {
                                TitleNViewUtil.titleNViewButtonBadge((ITitleNView) titleNView3, jSONArray.optJSONObject(0), true);
                                return null;
                            }
                        }
                        return null;
                    case -1199260532:
                        if (str.equals("setPreloadJsFile")) {
                            String string4 = JSONUtil.getString(jSONArray, 0);
                            boolean zOptBoolean = jSONArray.optBoolean(1, false);
                            if (!PdrUtil.isEmpty(string4)) {
                                this.f1201y.obtainWebView().setPreloadJsFile(this.f1201y.obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), string4), zOptBoolean);
                                return null;
                            }
                        }
                        return null;
                    case -1183202654:
                        if (str.equals("setTitleNViewButtonStyle")) {
                            Object titleNView4 = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                            if (titleNView4 instanceof ITitleNView) {
                                TitleNViewUtil.setTitleNViewButtonStyle((ITitleNView) titleNView4, jSONArray.optString(0), jSONArray.optJSONObject(1), this.f1201y);
                                return null;
                            }
                        }
                        return null;
                    case -1093745411:
                        if (str.equals("interceptTouchEvent")) {
                            this.f1201y.interceptTouchEvent(Boolean.valueOf(JSONUtil.getString(jSONArray, 0)).booleanValue());
                            return null;
                        }
                        return null;
                    case -1068341284:
                        if (str.equals("checkRenderedContent")) {
                            m1435a(iWebview, jSONArray);
                            return null;
                        }
                        return null;
                    case -1010579351:
                        if (str.equals("opened")) {
                            return m1432a(this.f1191X);
                        }
                        return null;
                    case -1010579337:
                        if (str.equals("opener")) {
                            C1602c c1602c2 = this.f1190W;
                            if (c1602c2 == null) {
                                return Deprecated_JSUtil.wrapJsVar(StringUtil.format("{'uuid':%s,'id':%s}", Constants.Name.UNDEFINED, Constants.Name.UNDEFINED), false);
                            }
                            return c1602c2.mo1430h();
                        }
                        return null;
                    case -995424086:
                        if (str.equals("parent")) {
                            C1602c c1602c3 = this.f1154a;
                            if (c1602c3 == null) {
                                return Deprecated_JSUtil.wrapJsVar(StringUtil.format("{'uuid':%s,'id':%s}", Constants.Name.UNDEFINED, Constants.Name.UNDEFINED), false);
                            }
                            return c1602c3.mo1430h();
                        }
                        return null;
                    case -934641255:
                        if (str.equals(WXWeb.RELOAD)) {
                            m1456a(this, PdrUtil.parseBoolean(JSONUtil.getString(jSONArray, 0), true, false));
                            return null;
                        }
                        return null;
                    case -934610812:
                        if (str.equals(AbsoluteConst.XML_REMOVE)) {
                            String string5 = JSONUtil.getString(jSONArray, 0);
                            AbstractC1601b abstractC1601bM1385a2 = this.f1156c.m1385a(string5);
                            if (abstractC1601bM1385a2 == null) {
                                abstractC1601bM1385a2 = this.f1156c.m1388a(string5, string5, (String) null);
                            }
                            if (m1463b(abstractC1601bM1385a2)) {
                                m1468c(abstractC1601bM1385a2);
                                return null;
                            }
                        }
                        return null;
                    case -934426579:
                        if (str.equals(AbsoluteConst.EVENTS_RESUME) && (iWebviewObtainWebView = this.f1201y.obtainWebView()) != null) {
                            iWebviewObtainWebView.resume();
                            return null;
                        }
                        return null;
                    case -898815851:
                        if (str.equals("isHardwareAccelerated")) {
                            return JSUtil.wrapJsVar(((AdaFrameItem) this.f1201y).obtainFrameOptions().mUseHardwave);
                        }
                        return null;
                    case -854558288:
                        if (str.equals("setVisible")) {
                            boolean z = jSONArray.getBoolean(0);
                            this.f1173F = z;
                            this.f1201y.setVisible(z, true);
                            return null;
                        }
                        return null;
                    case -677145915:
                        if (str.equals("forward")) {
                            IWebview iWebviewObtainWebView6 = this.f1201y.obtainWebView();
                            iWebviewObtainWebView6.stopLoading();
                            iWebviewObtainWebView6.goBackOrForward(1);
                            return null;
                        }
                        return null;
                    case -625809843:
                        if (str.equals("addEventListener")) {
                            String string6 = jSONArray.getString(0);
                            m1419a(jSONArray.getString(1), string6, (String) this.f1155b.get(iWebview.getWebviewANID()));
                            if (!this.f1201y.obtainWebView().unReceiveTitle() && AbsoluteConst.EVENTS_TITLE_UPDATE.equals(string6)) {
                                onCallBack(AbsoluteConst.EVENTS_TITLE_UPDATE, this.f1201y.obtainWebView().getTitle());
                                return null;
                            }
                        }
                        return null;
                    case -566318518:
                        if (str.equals("getSubNViews")) {
                            IFrameView iFrameView2 = this.f1201y;
                            if (iFrameView2 instanceof AdaFrameView) {
                                AdaFrameView adaFrameView = (AdaFrameView) iFrameView2;
                                ArrayList<INativeView> arrayList = adaFrameView.mChildNativeViewList;
                                if (arrayList != null) {
                                    JSONArray jSONArray2 = new JSONArray();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        INativeView iNativeView = arrayList.get(i2);
                                        i2++;
                                        jSONArray2.put(iNativeView.toJSON());
                                    }
                                    return Deprecated_JSUtil.wrapJsVar(jSONArray2.toString(), false);
                                }
                                if (adaFrameView.obtainFrameOptions().mSubNViews != null) {
                                    return Deprecated_JSUtil.wrapJsVar(adaFrameView.obtainFrameOptions().mSubNViews.toString(), false);
                                }
                            }
                        }
                        return null;
                    case -541487286:
                        if (str.equals("removeEventListener")) {
                            m1424b(jSONArray.getString(1), jSONArray.getString(0));
                            return null;
                        }
                        return null;
                    case -481402894:
                        if (str.equals("hideSoftKeybord")) {
                            DeviceInfo.hideIME(this.f1201y.obtainMainView());
                            return null;
                        }
                        return null;
                    case -453356751:
                        if (str.equals("clearSnapshot")) {
                            this.f1201y.clearSnapshot(jSONArray.getString(0));
                            return null;
                        }
                        return null;
                    case -410173765:
                        if (str.equals("setContentVisible")) {
                            boolean z2 = jSONArray.getBoolean(0);
                            this.f1175H = z2;
                            ((AdaFrameItem) this.f1201y.obtainWebView()).setVisibility(z2 ? AdaFrameItem.VISIBLE : AdaFrameItem.GONE);
                            this.f1201y.obtainWebviewParent().setBgcolor(-1);
                            return null;
                        }
                        return null;
                    case -400905144:
                        if (str.equals("webview_restore")) {
                            this.f1201y.restore();
                            return null;
                        }
                        return null;
                    case -386427104:
                        if (str.equals("evalJSSync")) {
                            boolean z3 = Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
                            String string7 = JSONUtil.getString(jSONArray, 0);
                            IWebview iWebviewObtainWebView7 = this.f1201y.obtainWebView();
                            if (z3) {
                                MessageHandler.post(new c(iWebviewObtainWebView7, string7));
                                return null;
                            }
                            Object objPostAndWait = MessageHandler.postAndWait(new d(iWebviewObtainWebView7, string7));
                            if (objPostAndWait != null) {
                                return JSUtil.wrapJsVar(String.valueOf(objPostAndWait));
                            }
                        }
                        return null;
                    case -252003491:
                        if (str.equals("setCssFile")) {
                            String string8 = JSONUtil.getString(jSONArray, 0);
                            if (!PdrUtil.isEmpty(string8)) {
                                this.f1201y.obtainWebView().setCssFile(iAppObtainApp.convert2LocalFullPath(iWebview.obtainFullUrl(), string8), null);
                                return null;
                            }
                        }
                        return null;
                    case -251589874:
                        if (str.equals("setCssText")) {
                            String string9 = JSONUtil.getString(jSONArray, 0);
                            if (!PdrUtil.isEmpty(string9)) {
                                this.f1201y.obtainWebView().setCssFile(null, string9);
                                return null;
                            }
                        }
                        return null;
                    case -155575552:
                        if (str.equals("removeNativeView")) {
                            m1473h(iWebview, JSONUtil.getString(jSONArray, 1));
                            return null;
                        }
                        return null;
                    case -113035288:
                        if (str.equals("isVisible")) {
                            return Deprecated_JSUtil.wrapJsVar(String.valueOf(this.f1173F), false);
                        }
                        return null;
                    case -41183179:
                        if (str.equals("getShareOptions")) {
                            String webviewProperty = this.f1201y.obtainWebView().getWebviewProperty("getShareOptions");
                            if (!TextUtils.isEmpty(webviewProperty)) {
                                return Deprecated_JSUtil.wrapJsVar(webviewProperty, false);
                            }
                        }
                        return null;
                    case -25924366:
                        if (str.equals("beginPullToRefresh")) {
                            this.f1201y.obtainWebView().setWebViewEvent(AbsoluteConst.PULL_REFRESH_BEGIN, null);
                            return null;
                        }
                        return null;
                    case 3015911:
                        if (str.equals("back")) {
                            IWebview iWebviewObtainWebView8 = this.f1201y.obtainWebView();
                            iWebviewObtainWebView8.stopLoading();
                            iWebviewObtainWebView8.goBackOrForward(-1);
                            return null;
                        }
                        return null;
                    case 3091764:
                        if (str.equals("drag")) {
                            JSONObject jSONObject2 = JSONUtil.getJSONObject(jSONArray, 0);
                            JSONObject jSONObject3 = JSONUtil.getJSONObject(jSONArray, 1);
                            String string10 = JSONUtil.getString(jSONArray, 2);
                            String string11 = JSONUtil.getString(jSONArray, 3);
                            if (jSONObject2 != null && !TextUtils.isEmpty(JSONUtil.getString(jSONObject2, "direction")) && !TextUtils.isEmpty(JSONUtil.getString(jSONObject2, "moveMode"))) {
                                ViewOptions viewOptionsObtainFrameOptions = mo1426d().obtainFrameOptions();
                                String string12 = JSONUtil.getString(jSONObject3, WXBasicComponentType.VIEW);
                                C1602c c1602cM1388a = !TextUtils.isEmpty(string12) ? this.f1156c.m1388a("", string12, string12) : null;
                                View view = (c1602cM1388a == null && (objProcessEvent2 = this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "nativeobj", "getNativeView", new Object[]{this.f1201y, string12}})) != null && (objProcessEvent2 instanceof View)) ? (View) objProcessEvent2 : null;
                                C1602c c1602cM1388a2 = this.f1156c.m1388a(string10, string10, string10);
                                viewOptionsObtainFrameOptions.setDragData(jSONObject2, jSONObject3, c1602cM1388a == null ? null : c1602cM1388a.f1201y, c1602cM1388a2 == null ? null : c1602cM1388a2.f1201y, string11 != null ? string11 : null, view);
                                return null;
                            }
                        }
                        return null;
                    case 3091780:
                        if (str.equals("draw")) {
                            m1442c(iWebview, jSONArray, this);
                            return null;
                        }
                        return null;
                    case 3202370:
                        if (str.equals("hide")) {
                            m1443d(iWebview, jSONArray, this);
                            return null;
                        }
                        return null;
                    case 3327206:
                        if (str.equals("load") && (iWebviewObtainWebView2 = this.f1201y.obtainWebView()) != null) {
                            String strObtainUrl = iWebviewObtainWebView2.obtainUrl();
                            String string13 = JSONUtil.getString(jSONArray, 0);
                            JSONObject jSONObject4 = JSONUtil.getJSONObject(jSONArray, 2);
                            String strConvert2WebviewFullPath = iWebviewObtainWebView2.obtainFrameView().obtainApp().convert2WebviewFullPath(iWebviewObtainWebView2.obtainFullUrl(), string13);
                            Logger.m893d("NWindow.load " + strConvert2WebviewFullPath);
                            if (jSONObject4 == null || jSONObject4.length() <= 0) {
                                map = null;
                            } else {
                                map = new HashMap<>(jSONObject4.length());
                                Iterator<String> itKeys = jSONObject4.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, jSONObject4.optString(next));
                                }
                            }
                            if ((iWebviewObtainWebView2 instanceof AdaWebview) && ((AdaWebview) iWebviewObtainWebView2).checkOverrideUrl(strConvert2WebviewFullPath)) {
                                ((AdaWebview) iWebviewObtainWebView2).mFrameView.dispatchFrameViewEvents(AbsoluteConst.EVENTS_OVERRIDE_URL_LOADING, "{url:'" + strConvert2WebviewFullPath + "'}");
                                return null;
                            }
                            iWebviewObtainWebView2.setLoadURLHeads(string13, map);
                            this.f1201y.obtainWebView().setOriginalUrl(string13);
                            this.f1201y.obtainWebView().reload(strConvert2WebviewFullPath);
                            m1439a(this, strObtainUrl);
                            return null;
                        }
                        return null;
                    case 3529469:
                        if (str.equals(AbsoluteConst.EVENTS_WEBVIEW_SHOW)) {
                            m1454a(iWebview, jSONArray, this, strObtainAppId);
                            return null;
                        }
                        return null;
                    case 3540994:
                        if (str.equals(Constants.Value.STOP)) {
                            this.f1201y.obtainWebView().stopLoading();
                            return null;
                        }
                        return null;
                    case 18100665:
                        if (str.equals(AbsoluteConst.EVENTS_OVERRIDE_URL_LOADING)) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(0);
                            this.f1184Q = jSONArray.optString(1);
                            this.f1185R = iWebview;
                            this.f1201y.obtainWebView().setOverrideUrlLoadingData(jSONObjectOptJSONObject2);
                            return null;
                        }
                        return null;
                    case 94746189:
                        if (str.equals("clear")) {
                            this.f1201y.obtainWebView().clearHistory();
                            return null;
                        }
                        return null;
                    case 94756344:
                        if (str.equals(AbsoluteConst.EVENTS_CLOSE)) {
                            m1460b(iWebview, jSONArray, this);
                            return null;
                        }
                        return null;
                    case 98192778:
                        if (str.equals("setBounce")) {
                            this.f1201y.obtainWebView().setWebViewEvent(AbsoluteConst.BOUNCE_REGISTER, JSONUtil.getJSONObject(jSONArray, 0));
                            return null;
                        }
                        return null;
                    case 106440182:
                        if (str.equals("pause") && (iWebviewObtainWebView3 = this.f1201y.obtainWebView()) != null) {
                            iWebviewObtainWebView3.pause();
                            return null;
                        }
                        return null;
                    case 282257047:
                        if (str.equals("showBehind")) {
                            String string14 = JSONUtil.getString(jSONArray, 1);
                            if (this.f1156c.m1385a(string14) == null) {
                                m1438a(this.f1156c.m1388a(string14, string14, (String) null), this, strObtainAppId);
                                return null;
                            }
                        }
                        return null;
                    case 387104256:
                        if (!str.equals("endPullToRefresh")) {
                            return null;
                        }
                        this.f1201y.obtainWebView().endWebViewEvent(AbsoluteConst.PULL_DOWN_REFRESH);
                        return null;
                    case 471261047:
                        iWebview2 = iWebview;
                        if (!str.equals("setOption")) {
                            return null;
                        }
                        m1444e(iWebview2, jSONArray, this);
                        return null;
                    case 509226590:
                        if (!str.equals("getTitleNViewSearchInputText")) {
                            return null;
                        }
                        Object titleNView5 = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                        if (titleNView5 instanceof ITitleNView) {
                            return JSUtil.wrapJsVar(TitleNViewUtil.getTitleNViewSearchInputText((ITitleNView) titleNView5));
                        }
                        return null;
                    case 549228759:
                        if (!str.equals("canBack")) {
                            return null;
                        }
                        Deprecated_JSUtil.execCallback(iWebview, JSONUtil.getString(jSONArray, 0), String.valueOf(this.f1201y.obtainWebView().canGoBack()), JSUtil.f931OK, true, false);
                        return null;
                    case 648802871:
                        if (!str.equals("updateSubNViews")) {
                            return null;
                        }
                        IFrameView iFrameView3 = this.f1201y;
                        if (!(iFrameView3 instanceof AdaFrameView)) {
                            return null;
                        }
                        SubNViewsUtil.updateSubNViews((AdaFrameView) iFrameView3, jSONArray.getJSONArray(0));
                        return null;
                    case 685878123:
                        if (!str.equals("getOption")) {
                            return null;
                        }
                        ViewOptions viewOptionsObtainFrameOptions2 = ((AdaFrameItem) this.f1201y).obtainFrameOptions();
                        if (viewOptionsObtainFrameOptions2.hasBackground()) {
                            viewOptionsObtainFrameOptions2 = this.f1201y.obtainWebviewParent().obtainFrameOptions();
                        }
                        JSONObject jSONObject5 = new JSONObject(viewOptionsObtainFrameOptions2.mJsonViewOption.toString());
                        if (jSONObject5.has(AbsoluteConst.JSON_KEY_TABBG)) {
                            String string15 = jSONObject5.getString(AbsoluteConst.JSON_KEY_TABBG);
                            jSONObject5.remove(AbsoluteConst.JSON_KEY_TABBG);
                            jSONObject5.put("background", string15);
                        }
                        return Deprecated_JSUtil.wrapJsVar(jSONObject5.toString(), false);
                    case 770098485:
                        if (!str.equals("overrideResourceRequest")) {
                            return null;
                        }
                        this.f1201y.obtainWebView().setOverrideResourceRequest(jSONArray.optJSONArray(0));
                        return null;
                    case 869569345:
                        if (!str.equals("setShareOptions")) {
                            return null;
                        }
                        this.f1201y.obtainWebView().setWebviewProperty("setShareOptions", jSONArray.getString(0));
                        return null;
                    case 1081068728:
                        if (!str.equals("setBlockNetworkImage")) {
                            return null;
                        }
                        m1480r().setWebviewProperty(AbsoluteConst.JSON_KEY_BLOCK_NETWORK_IMAGE, JSONUtil.getString(jSONArray, 0));
                        return null;
                    case 1192599283:
                        if (!str.equals("setVolumeButtonEnabled")) {
                            return null;
                        }
                        String string16 = JSONUtil.getString(jSONArray, 0);
                        if (PdrUtil.isEmpty(string16)) {
                            return null;
                        }
                        DeviceInfo.isVolumeButtonEnabled = Boolean.valueOf(string16).booleanValue();
                        return null;
                    case 1295982686:
                        if (!str.equals("setFixBottom")) {
                            return null;
                        }
                        IWebview iWebviewObtainWebView9 = this.f1201y.obtainWebView();
                        iWebviewObtainWebView9.setFixBottom((int) (jSONArray.getInt(0) * iWebviewObtainWebView9.getScale()));
                        return null;
                    case 1341702384:
                        if (str.equals("findViewById")) {
                            return m1466c(JSONUtil.getString(jSONArray, 0)).mo1430h();
                        }
                        return null;
                    case 1348313218:
                        if (!str.equals("showTitleNViewButtonRedDot")) {
                            return null;
                        }
                        Object titleNView6 = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                        if (!(titleNView6 instanceof ITitleNView)) {
                            return null;
                        }
                        TitleNViewUtil.titleNViewButtonRedDot((ITitleNView) titleNView6, jSONArray.optJSONObject(0), true);
                        return null;
                    case 1355964204:
                        if (!str.equals("getFavoriteOptions")) {
                            return null;
                        }
                        String webviewProperty2 = this.f1201y.obtainWebView().getWebviewProperty("getFavoriteOptions");
                        if (TextUtils.isEmpty(webviewProperty2)) {
                            return null;
                        }
                        return Deprecated_JSUtil.wrapJsVar(webviewProperty2, false);
                    case 1404493423:
                        if (!str.equals("setStyle")) {
                            return null;
                        }
                        iWebview2 = iWebview;
                        m1444e(iWebview2, jSONArray, this);
                        return null;
                    case 1518415382:
                        if (!str.equals("appendNativeView")) {
                            return null;
                        }
                        String string17 = JSONUtil.getString(jSONArray, 1);
                        String string18 = JSONUtil.getString(jSONArray, 0);
                        switch (string18.hashCode()) {
                            case -1677935844:
                                if (string18.equals("VideoPlayer")) {
                                    m1472f(iWebview, string17);
                                    m1447j();
                                    return null;
                                }
                                break;
                            case -1515621005:
                                if (string18.equals("LivePusher")) {
                                    m1467c(iWebview, string17);
                                    m1447j();
                                    return null;
                                }
                                break;
                            case -333584256:
                                if (string18.equals("barcode")) {
                                    m1459b(iWebview, string17);
                                    m1447j();
                                    return null;
                                }
                                break;
                            case 2115:
                                if (string18.equals("Ad")) {
                                    m1452a(iWebview, string17);
                                    m1447j();
                                    return null;
                                }
                                break;
                            case 2390711:
                                if (string18.equals(IFeature.F_MAPS)) {
                                    m1470d(iWebview, string17);
                                    m1447j();
                                    return null;
                                }
                                break;
                        }
                        m1471e(iWebview, string17);
                        return null;
                    case 1566068146:
                        if (!str.equals("removeTitleNViewButtonBadge")) {
                            return null;
                        }
                        Object titleNView7 = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                        if (!(titleNView7 instanceof ITitleNView)) {
                            return null;
                        }
                        TitleNViewUtil.titleNViewButtonBadge((ITitleNView) titleNView7, jSONArray.optJSONObject(0), false);
                        return null;
                    case 1647492569:
                        if (!str.equals("setPullToRefresh")) {
                            return null;
                        }
                        Logger.m894d(Logger.VIEW_VISIBLE_TAG, "refreshLoadingViewsSize setPullToRefresh args=" + jSONArray);
                        JSONObject jSONObject6 = JSONUtil.getJSONObject(jSONArray, 0);
                        String string19 = JSONUtil.getString(jSONArray, 1);
                        if (!PdrUtil.isEmpty(string19)) {
                            this.f1188U = string19;
                        }
                        this.f1201y.obtainWebView().setWebViewEvent(AbsoluteConst.PULL_DOWN_REFRESH, jSONObject6);
                        return null;
                    case 1659526655:
                        if (str.equals(RichTextNode.CHILDREN)) {
                            return m1432a(this.f1180M);
                        }
                        return null;
                    case 1747355346:
                        if (!str.equals("setTitleNViewSearchInputText")) {
                            return null;
                        }
                        Object titleNView8 = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, m1480r(), this.f1201y, TitleNViewUtil.getTitleNViewId(this.f1201y));
                        if (!(titleNView8 instanceof ITitleNView)) {
                            return null;
                        }
                        TitleNViewUtil.setTitleNViewSearchInputText((ITitleNView) titleNView8, jSONArray.optString(0));
                        return null;
                    case 1845118384:
                        if (!str.equals("loadData")) {
                            return null;
                        }
                        String string20 = JSONUtil.getString(jSONArray, 0);
                        JSONObject jSONObject7 = JSONUtil.getJSONObject(jSONArray, 1);
                        String nonString2 = "text/html";
                        String nonString3 = "utf-8";
                        if (jSONObject7 != null) {
                            nonString3 = PdrUtil.getNonString(jSONObject7.optString("encoding"), "utf-8");
                            nonString2 = PdrUtil.getNonString(jSONObject7.optString("mimeType"), "text/html");
                            nonString = PdrUtil.getNonString(jSONObject7.optString("baseURL"), "");
                        }
                        this.f1201y.obtainWebView().loadContentData(nonString, string20, nonString2, nonString3);
                        return null;
                    case 1872589777:
                        if (!str.equals("needTouchEvent")) {
                            return null;
                        }
                        this.f1201y.obtainWebView().setWebviewProperty("needTouchEvent", AbsoluteConst.TRUE);
                        return AbsoluteConst.FALSE;
                    case 1939606683:
                        if (!str.equals("webview_animate")) {
                            return null;
                        }
                        this.f1201y.animate(iWebview, JSONUtil.getString(jSONArray, 0), JSONUtil.getString(jSONArray, 1));
                        return null;
                    case 1966196898:
                        if (str.equals("getTitle")) {
                            return Deprecated_JSUtil.wrapJsVar(this.f1201y.obtainWebView().obtainPageTitle(), true);
                        }
                        return null;
                    case 1992686733:
                        if (!str.equals("getMetrics")) {
                            return null;
                        }
                        Deprecated_JSUtil.execCallback(iWebview, JSONUtil.getString(jSONArray, 0), m1476n(), JSUtil.f931OK, true, false);
                        return null;
                    case 2067845868:
                        if (!str.equals("isPause") || (iWebviewObtainWebView4 = this.f1201y.obtainWebView()) == null) {
                            return null;
                        }
                        return JSUtil.wrapJsVar(iWebviewObtainWebView4.isPause());
                    default:
                        return null;
                }
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                return str2;
            }
        } catch (Exception e3) {
            e = e3;
            str2 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1435a(IWebview iWebview, JSONArray jSONArray) throws JSONException {
        IWebview iWebview2;
        JSONObject jSONObject;
        String strOptString;
        ViewGroup viewGroupObtainWindowView;
        String string = JSONUtil.getString(jSONArray, 0);
        String string2 = JSONUtil.getString(jSONArray, 1);
        C1602c c1602cM1388a = this.f1156c.m1388a(string, string, (String) null);
        if (c1602cM1388a != null) {
            try {
            } catch (Exception e2) {
                e = e2;
                iWebview2 = iWebview;
                e.printStackTrace();
                Deprecated_JSUtil.execCallback(iWebview2, string2, "{\"code\":-100,\"message\":\"\"+sWeb.getContext().getString(R.string.dcloud_ui_webview_not_finished)+\"\"}", JSUtil.ERROR, true, false);
                IWebview iWebviewM1480r = c1602cM1388a.m1480r();
                jSONObject = JSONUtil.getJSONObject(jSONArray, 2);
                strOptString = "auto";
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("type", "auto");
                }
                String str = strOptString;
                viewGroupObtainWindowView = iWebviewM1480r.obtainWindowView();
                if (viewGroupObtainWindowView != null) {
                }
            }
            if (c1602cM1388a.f1201y.obtainMainView().getParent() != null && c1602cM1388a.f1201y.obtainMainView().getVisibility() == 0) {
                iWebview2 = iWebview;
                IWebview iWebviewM1480r2 = c1602cM1388a.m1480r();
                jSONObject = JSONUtil.getJSONObject(jSONArray, 2);
                strOptString = "auto";
                if (jSONObject != null && jSONObject.has("type")) {
                    strOptString = jSONObject.optString("type", "auto");
                }
                String str2 = strOptString;
                viewGroupObtainWindowView = iWebviewM1480r2.obtainWindowView();
                if (viewGroupObtainWindowView != null) {
                    viewGroupObtainWindowView.post(new e(iWebviewM1480r2, str2, iWebview2, string2));
                    return;
                }
                return;
            }
        }
        iWebview2 = iWebview;
        try {
            Deprecated_JSUtil.execCallback(iWebview2, string2, "{\"code\":-100,\"message\":\"" + iWebview.getContext().getString(C1271R.string.dcloud_ui_webview_not_finished) + "\"}", JSUtil.ERROR, true, false);
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            Deprecated_JSUtil.execCallback(iWebview2, string2, "{\"code\":-100,\"message\":\"\"+sWeb.getContext().getString(R.string.dcloud_ui_webview_not_finished)+\"\"}", JSUtil.ERROR, true, false);
            IWebview iWebviewM1480r22 = c1602cM1388a.m1480r();
            jSONObject = JSONUtil.getJSONObject(jSONArray, 2);
            strOptString = "auto";
            if (jSONObject != null) {
            }
            String str22 = strOptString;
            viewGroupObtainWindowView = iWebviewM1480r22.obtainWindowView();
            if (viewGroupObtainWindowView != null) {
            }
        }
    }

    /* renamed from: a */
    private void m1438a(AbstractC1601b abstractC1601b, C1602c c1602c, String str) {
        C1602c c1602c2 = (C1602c) abstractC1601b;
        if (c1602c2.f1173F) {
            c1602c.f1197u = c1602c2.f1197u - 1;
            c1602c.f1173F = true;
            c1602c.f1176I = true;
            c1602c.f1174G = false;
            this.f1156c.m1392a(str, c1602c, this.f1156c.m1400c(this));
            this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 45, new Object[]{c1602c.f1201y, c1602c2.f1201y});
        }
    }

    /* renamed from: a */
    private void m1439a(C1602c c1602c, String str) {
        IApp iAppObtainApp;
        if (c1602c == null || PdrUtil.isEmpty(str) || (iAppObtainApp = c1602c.m1480r().obtainApp()) == null) {
            return;
        }
        C1602c c1602c2 = c1602c.f1190W;
        if (c1602c2 != null) {
            str = c1602c2.m1480r().obtainUrl();
        }
        String strObtainUrl = c1602c.m1480r().obtainUrl();
        if (!BaseInfo.isBase(c1602c.m1415a()) || TextUtils.isEmpty(str) || TextUtils.isEmpty(strObtainUrl) || str.startsWith(DeviceInfo.HTTP_PROTOCOL) || strObtainUrl.startsWith(DeviceInfo.HTTP_PROTOCOL)) {
            return;
        }
        Log.i(AbsoluteConst.HBUILDER_TAG, StringUtil.format(AbsoluteConst.OPENLOG, WebResUtil.getHBuilderPrintUrl(iAppObtainApp.convert2RelPath(WebResUtil.getOriginalUrl(str))), WebResUtil.getHBuilderPrintUrl(iAppObtainApp.convert2RelPath(WebResUtil.getOriginalUrl(strObtainUrl)))));
    }

    /* renamed from: a */
    void m1454a(IWebview iWebview, JSONArray jSONArray, C1602c c1602c, String str) throws JSONException {
        String str2;
        if (this.f1156c.m1394a(c1602c)) {
            Logger.m894d(Logger.StreamApp_TAG, "showWebview url=" + c1602c.f1202z);
            c1602c.f1168A = 1;
            this.f1156c.m1409f(c1602c);
            c1602c.f1169B = new Object[]{iWebview, jSONArray, c1602c, str};
            return;
        }
        c1602c.f1197u = System.currentTimeMillis();
        c1602c.f1173F = true;
        String string = JSONUtil.getString(jSONArray, 0);
        String string2 = JSONUtil.getString(jSONArray, 1);
        String string3 = JSONUtil.getString(jSONArray, 3);
        this.f1182O = string3;
        if (!PdrUtil.isEmpty(string3)) {
            this.f1183P = iWebview;
        }
        AnimOptions animOptions = ((AdaFrameItem) c1602c.f1201y).getAnimOptions();
        if (PdrUtil.isEquals("auto", string)) {
            str2 = animOptions.mAnimType;
        } else {
            str2 = PdrUtil.isEmpty(string) ? "none" : string;
        }
        animOptions.mAnimType = str2;
        boolean z = !PdrUtil.isEquals("none", str2);
        if (PdrUtil.isEmpty(string2)) {
            if (animOptions.mAnimType.equals(AnimOptions.ANIM_POP_IN)) {
                animOptions.duration_show = 300;
            }
        } else {
            animOptions.duration_show = PdrUtil.parseInt(string2, animOptions.duration_show);
        }
        if (!c1602c.f1174G && c1602c.f1176I) {
            z = false;
        }
        this.f1156c.m1392a(str, c1602c, this.f1156c.m1400c(this));
        m1436a(iWebview, JSONUtil.getJSONObject(jSONArray, 4), c1602c, string);
        if (c1602c.f1174G) {
            animOptions.mOption = (byte) 4;
            this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 24, c1602c.f1201y);
        } else {
            animOptions.mOption = (byte) 0;
            c1602c.f1176I = true;
            this.f1156c.f1131d.processEvent(IMgr.MgrType.WindowMgr, 1, new Object[]{c1602c.f1201y, Boolean.valueOf(z)});
        }
        c1602c.f1174G = false;
        Logger.m894d(Logger.VIEW_VISIBLE_TAG, "show " + c1602c.f1201y + ";webview_name=" + m1480r().obtainFrameId());
    }

    /* renamed from: a */
    private void m1436a(IWebview iWebview, JSONObject jSONObject, C1602c c1602c, String str) {
        Object obj;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString(AbsoluteConst.ACCELERATION);
            String str2 = TextUtils.isEmpty(strOptString) ? "auto" : strOptString;
            String strOptString2 = jSONObject.optString("action", "none");
            c1602c.f1201y.setAccelerationType(str2);
            if (jSONObject.has(AbsoluteConst.CAPTURE)) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AbsoluteConst.CAPTURE);
                if (jSONObjectOptJSONObject2 == null) {
                    return;
                }
                String strOptString3 = jSONObjectOptJSONObject2.optString("__id__");
                if (jSONObjectOptJSONObject2.has("type") && jSONObjectOptJSONObject2.optString("type").equals(AbsoluteConst.NATIVE_NVIEW)) {
                    obj = "getNativeView";
                    Object objProcessEvent = this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "nativeobj", obj, new Object[]{this.f1201y, strOptString3}});
                    if (objProcessEvent != null && (objProcessEvent instanceof INativeView)) {
                        c1602c.f1201y.setSnapshotView((INativeView) objProcessEvent, strOptString2);
                        c1602c.f1201y.setSnapshot(null);
                    }
                } else {
                    obj = "getNativeView";
                    INativeBitmap iNativeBitmapM1445g = m1445g(c1602c.f1201y.obtainWebView(), strOptString3);
                    c1602c.f1201y.setSnapshot(iNativeBitmapM1445g != null ? iNativeBitmapM1445g.getBitmap() : null);
                    c1602c.f1201y.setSnapshotView(null, "none");
                }
            } else {
                obj = "getNativeView";
            }
            IFrameView iFrameViewFindPageB = c1602c.f1201y.findPageB();
            if (iFrameViewFindPageB != null) {
                iFrameViewFindPageB.setAccelerationType(str2);
                if (!jSONObject.has("otherCapture") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("otherCapture")) == null) {
                    return;
                }
                String strOptString4 = jSONObjectOptJSONObject.optString("__id__");
                if (jSONObjectOptJSONObject.has("type") && jSONObjectOptJSONObject.optString("type").equals(AbsoluteConst.NATIVE_NVIEW)) {
                    Object objProcessEvent2 = this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "nativeobj", obj, new Object[]{iFrameViewFindPageB, strOptString4}});
                    if (objProcessEvent2 == null || !(objProcessEvent2 instanceof INativeView)) {
                        return;
                    }
                    iFrameViewFindPageB.setSnapshotView((INativeView) objProcessEvent2, strOptString2);
                    iFrameViewFindPageB.setSnapshot(null);
                    return;
                }
                INativeBitmap iNativeBitmapM1445g2 = m1445g(iFrameViewFindPageB.obtainWebView(), strOptString4);
                iFrameViewFindPageB.setSnapshot(iNativeBitmapM1445g2 != null ? iNativeBitmapM1445g2.getBitmap() : null);
                iFrameViewFindPageB.setSnapshotView(null, "none");
                return;
            }
            return;
        }
        c1602c.f1201y.setSnapshot(null);
        c1602c.f1201y.setAccelerationType("auto");
        IFrameView iFrameViewFindPageB2 = c1602c.f1201y.findPageB();
        if (iFrameViewFindPageB2 != null) {
            iFrameViewFindPageB2.setSnapshot(null);
            iFrameViewFindPageB2.setAccelerationType("auto");
        }
    }

    /* renamed from: a */
    void m1453a(IWebview iWebview, JSONArray jSONArray, C1602c c1602c) throws JSONException {
        String string = JSONUtil.getString(jSONArray, 0);
        String string2 = JSONUtil.getString(jSONArray, 1);
        c1602c.f1201y.captureSnapshot(string, TextUtils.isEmpty(string2) ? null : new f(iWebview, string2), TextUtils.isEmpty(string2) ? null : new g(iWebview, string2));
    }

    /* renamed from: a */
    void m1456a(C1602c c1602c, boolean z) {
        c1602c.f1201y.obtainWebView().reload(z);
    }

    /* renamed from: a */
    boolean m1458a(JSONObject jSONObject, boolean z) throws NumberFormatException {
        boolean z2 = false;
        if (!jSONObject.isNull(AbsoluteConst.JSON_KEY_ZINDEX)) {
            try {
                int i2 = Integer.parseInt(JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_ZINDEX));
                if (i2 != this.f1172E) {
                    z2 = true;
                    this.f1172E = i2;
                    ((AdaFrameView) this.f1201y).mZIndex = i2;
                    if (z) {
                        this.f1156c.m1411g(this);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return z2;
    }

    /* renamed from: a */
    private static String m1432a(ArrayList arrayList) {
        StringBuffer stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1601b abstractC1601b = (AbstractC1601b) arrayList.get(i2);
                if (abstractC1601b instanceof C1602c) {
                    stringBuffer.append(((C1602c) abstractC1601b).mo1430h());
                } else {
                    stringBuffer.append("'" + abstractC1601b.f1158e + "'");
                }
                if (i2 != size - 1) {
                    stringBuffer.append(",");
                }
            }
        }
        stringBuffer.append(Operators.ARRAY_END_STR);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0145 -> B:34:0x0146). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1434a(IWebview iWebview, C1602c c1602c, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        String string;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String str;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String strChangeColorAlpha;
        String str2;
        Object obj;
        if (jSONObject == null) {
            AdaFrameItem adaFrameItem = (AdaFrameItem) c1602c.f1201y;
            ViewOptions viewOptionsObtainFrameOptions = adaFrameItem.obtainFrameOptions();
            String titleNViewId = TitleNViewUtil.getTitleNViewId(c1602c.f1201y);
            AbsMgr absMgr = this.f1156c.f1131d;
            IMgr.MgrType mgrType = IMgr.MgrType.WindowMgr;
            absMgr.processEvent(mgrType, 72, new Object[]{adaFrameItem, jSONObject2, titleNViewId});
            viewOptionsObtainFrameOptions.setTitleNView(jSONObject2, c1602c.m1480r());
            this.f1156c.f1131d.processEvent(mgrType, 73, new Object[]{adaFrameItem, iWebview.obtainFrameView()});
            if (c1602c.f1201y.obtainWebView().isUniWebView()) {
                ((AdaUniWebView) c1602c.f1201y.obtainWebView()).titleNViewRefresh();
                return;
            }
            return;
        }
        if (jSONObject2 == null) {
            return;
        }
        boolean zPaddingIsChanged = TitleNViewUtil.paddingIsChanged(jSONObject, jSONObject2);
        boolean zBackgroundIsChanged = TitleNViewUtil.backgroundIsChanged(jSONObject, jSONObject2);
        boolean zBackgroundImageIsChanged = TitleNViewUtil.backgroundImageIsChanged(jSONObject, jSONObject2);
        boolean zTitleAlignIsChanged = TitleNViewUtil.titleAlignIsChanged(jSONObject, jSONObject2);
        boolean zRedDotChange = TitleNViewUtil.redDotChange(jSONObject, jSONObject2);
        TitleNViewUtil.titleNViewStyleNoTitle(jSONObject);
        boolean zTitleIsChanged = TitleNViewUtil.titleIsChanged(jSONObject, jSONObject2);
        boolean zTitleColorIsChanged = TitleNViewUtil.titleColorIsChanged(jSONObject, jSONObject2);
        boolean zTitleSizeIsChanged = TitleNViewUtil.titleSizeIsChanged(jSONObject, jSONObject2);
        boolean zTitleOverflowIsChanged = TitleNViewUtil.titleOverflowIsChanged(jSONObject, jSONObject2);
        boolean zSplitLineIsChanged = TitleNViewUtil.splitLineIsChanged(jSONObject, jSONObject2);
        boolean zBackButtonIsChanged = TitleNViewUtil.backButtonIsChanged(jSONObject, jSONObject2);
        boolean zProgressIsChanged = TitleNViewUtil.progressIsChanged(jSONObject, jSONObject2);
        boolean zHas = jSONObject2.has("homeButton");
        boolean zIsButtonsIsChanged = TitleNViewUtil.isButtonsIsChanged(jSONObject, jSONObject2);
        boolean zIsSearchInputChange = TitleNViewUtil.isSearchInputChange(jSONObject, jSONObject2);
        boolean zSubTitleIconChanged = TitleNViewUtil.subTitleIconChanged(jSONObject, jSONObject2);
        boolean zIsShadowChanged = TitleNViewUtil.isShadowChanged(jSONObject, jSONObject2);
        String titleNViewId2 = TitleNViewUtil.getTitleNViewId(c1602c.f1201y);
        JSONObject jSONObjectCreateJSONObject = JSONUtil.createJSONObject(jSONObject.toString());
        JSONObject jSONObjectCreateJSONObject2 = JSONUtil.createJSONObject(jSONObject2.toString());
        JSONUtil.combinJSONObject(jSONObjectCreateJSONObject, jSONObjectCreateJSONObject2);
        int i2 = ((AdaFrameItem) c1602c.f1201y).obtainFrameOptions().coverage;
        if (jSONObjectCreateJSONObject == null || !jSONObjectCreateJSONObject.has("coverage")) {
            z = zBackgroundIsChanged;
            z2 = zBackgroundImageIsChanged;
            z3 = zTitleAlignIsChanged;
        } else {
            z = zBackgroundIsChanged;
            z2 = zBackgroundImageIsChanged;
            z3 = zTitleAlignIsChanged;
            ((AdaFrameItem) c1602c.f1201y).obtainFrameOptions().coverage = PdrUtil.convertToScreenInt(jSONObjectCreateJSONObject.optString("coverage"), PlatformUtil.SCREEN_WIDTH(c1602c.m1415a()), i2, c1602c.m1480r().getScale());
        }
        if (jSONObjectCreateJSONObject != null) {
            if (jSONObject2.has("titleText")) {
                Object obj2 = jSONObjectCreateJSONObject.get("titleText");
                string = (obj2 == null || !(obj2 instanceof String)) ? null : obj2.toString();
            } else if (jSONObject2.has("titletext") && (obj = jSONObjectCreateJSONObject.get("titletext")) != null && (obj instanceof String)) {
                string = obj.toString();
            }
            if (jSONObject2.has("titleColor")) {
                strOptString = jSONObjectCreateJSONObject.optString("titleColor");
            } else {
                strOptString = jSONObject2.has("titlecolor") ? jSONObjectCreateJSONObject.optString("titlecolor") : null;
            }
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObjectCreateJSONObject.optString("titleColor");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObjectCreateJSONObject.optString("titlecolor");
                }
            }
            if ("transparent".equals(jSONObject2.optString("type")) && !TextUtils.isEmpty(strOptString)) {
                strOptString = TitleNViewUtil.changeColorAlpha(strOptString, 0.0f);
            }
            if (jSONObject2.has("titleSize")) {
                strOptString2 = jSONObjectCreateJSONObject.optString("titleSize");
            } else {
                strOptString2 = jSONObject2.has("titlesize") ? jSONObjectCreateJSONObject.optString("titlesize") : null;
            }
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = jSONObjectCreateJSONObject.optString("titleSize");
                if (TextUtils.isEmpty(strOptString2)) {
                    strOptString2 = jSONObjectCreateJSONObject.optString("titlesize");
                }
            }
            String str3 = strOptString2;
            String strOptString4 = jSONObjectCreateJSONObject.optString("titleOverflow");
            if (jSONObject2.has("backgroundColor")) {
                strOptString3 = jSONObjectCreateJSONObject.optString("backgroundColor");
            } else {
                strOptString3 = jSONObject2.has("backgroundcolor") ? jSONObjectCreateJSONObject.optString("backgroundcolor") : null;
            }
            if (TextUtils.isEmpty(strOptString3)) {
                strOptString3 = jSONObjectCreateJSONObject.optString("backgroundColor");
                if (TextUtils.isEmpty(strOptString3)) {
                    strOptString3 = jSONObjectCreateJSONObject.optString("backgroundcolor");
                }
            }
            String str4 = strOptString3;
            String strOptString5 = jSONObject2.has(Constants.Name.BACKGROUND_IMAGE) ? jSONObjectCreateJSONObject.optString(Constants.Name.BACKGROUND_IMAGE) : null;
            if (!z || TextUtils.isEmpty(str4)) {
                str = "type";
                jSONObject3 = jSONObjectCreateJSONObject;
            } else {
                if ("transparent".equals(jSONObjectCreateJSONObject.optString("type"))) {
                    strChangeColorAlpha = TitleNViewUtil.changeColorAlpha(str4, 0.0f);
                } else {
                    strChangeColorAlpha = "float".equals(jSONObjectCreateJSONObject.optString("type")) ? str4 : TitleNViewUtil.changeColorAlpha(str4, 1.0f);
                }
                if (((AdaFrameItem) c1602c.f1201y).obtainFrameOptions().isStatusbar || !c1602c.f1201y.obtainApp().obtainStatusBarMgr().isImmersive) {
                    str = "type";
                    str2 = "";
                } else {
                    str = "type";
                    str2 = ",'statusbar':{'background':'" + strChangeColorAlpha + "','backgroundnoalpha':'" + str4 + "'}";
                }
                AbsMgr absMgr2 = this.f1156c.f1131d;
                IMgr.MgrType mgrType2 = IMgr.MgrType.FeatureMgr;
                IWebview iWebviewM1480r = c1602c.m1480r();
                StringBuilder sb = new StringBuilder("['");
                sb.append(titleNViewId2);
                sb.append("','");
                sb.append(titleNViewId2);
                jSONObject3 = jSONObjectCreateJSONObject;
                sb.append("',{'backgroundColor':'");
                sb.append(strChangeColorAlpha);
                sb.append("'");
                sb.append(str2);
                sb.append("}]");
                absMgr2.processEvent(mgrType2, 1, new Object[]{iWebviewM1480r, "nativeobj", "setStyle", JSONUtil.createJSONArray(sb.toString())});
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectCreateJSONObject2.optJSONArray("tags");
            if (jSONArrayOptJSONArray != null) {
                this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{c1602c.m1480r(), "nativeobj", "view_draw", JSONUtil.createJSONArray("['" + titleNViewId2 + "','" + titleNViewId2 + "'," + jSONArrayOptJSONArray.toString() + Operators.ARRAY_END_STR)});
            }
            Object titleNView = TitleNViewUtil.getTitleNView(this.f1156c.f1131d, c1602c.m1480r(), c1602c.f1201y, titleNViewId2);
            if (titleNView instanceof ITitleNView) {
                ITitleNView iTitleNView = (ITitleNView) titleNView;
                if (zTitleIsChanged) {
                    iTitleNView.setTitleText(string);
                }
                if (zTitleColorIsChanged) {
                    iTitleNView.setTitleColor(strOptString);
                }
                if (zTitleSizeIsChanged) {
                    iTitleNView.setTitleSize(str3);
                }
                if (zTitleOverflowIsChanged) {
                    iTitleNView.setTitleOverflow(strOptString4);
                }
                if (zPaddingIsChanged) {
                    jSONObject4 = jSONObject3;
                    TitleNViewUtil.setTitleNViewPadding(iTitleNView, c1602c.m1480r(), jSONObject4);
                } else {
                    jSONObject4 = jSONObject3;
                }
                if (zSplitLineIsChanged) {
                    TitleNViewUtil.setSplitLine(iTitleNView, c1602c.m1480r(), jSONObject.optJSONObject("splitLine"), jSONObject2.optJSONObject("splitLine"), false, jSONObject4.optString(str));
                }
                if (zBackButtonIsChanged) {
                    TitleNViewUtil.setBackButton(iTitleNView, jSONObject4, c1602c.f1201y.getFrameType());
                }
                if (zProgressIsChanged) {
                    TitleNViewUtil.setProgress(iTitleNView, jSONObject4);
                }
                if (zIsSearchInputChange) {
                    TitleNViewUtil.setSearchInput(iTitleNView, jSONObject4, c1602c.f1201y.obtainWebView());
                }
                if (zIsButtonsIsChanged) {
                    iTitleNView.clearButtons();
                    TitleNViewUtil.setButtons(iTitleNView, jSONObject4, c1602c.f1201y.obtainWebView());
                    TitleNViewUtil.setBackButton(iTitleNView, jSONObject4, c1602c.f1201y.getFrameType());
                }
                if (zHas || zIsButtonsIsChanged) {
                    TitleNViewUtil.setHomeButton(iTitleNView, jSONObject4, c1602c.f1201y.getFrameType());
                }
                if (zRedDotChange) {
                    TitleNViewUtil.setRedDotColor(iTitleNView, jSONObject4);
                }
                if (z3) {
                    TitleNViewUtil.setTitleAlign(iTitleNView, jSONObject4);
                }
                if (z2 && strOptString5 != null) {
                    this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{c1602c.m1480r(), "nativeobj", "setStyle", JSONUtil.createJSONArray("['" + titleNViewId2 + "','" + titleNViewId2 + "',{'backgroundImage':'" + strOptString5 + "'}]")});
                }
                if (jSONObject4.has("backgroundRepeat")) {
                    iTitleNView.setBackgroundRepeat(jSONObject4.optString("backgroundRepeat"));
                }
                if (zSubTitleIconChanged) {
                    TitleNViewUtil.setSubTitleIcon(iTitleNView, jSONObject4);
                }
                if (zIsShadowChanged) {
                    TitleNViewUtil.setShadow(iTitleNView, jSONObject4);
                }
            }
            if (c1602c.f1201y.obtainWebView().isUniWebView()) {
                ((AdaUniWebView) c1602c.f1201y.obtainWebView()).titleNViewRefresh();
            }
        }
    }

    /* renamed from: a */
    private void m1440a(C1602c c1602c, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f1156c.f1131d.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{c1602c.m1480r().obtainApp(), "weex,io.dcloud.feature.weex.WeexFeature", "weexViewUpdate", new Object[]{c1602c.m1480r(), c1602c.f1201y.obtainMainView(), jSONObject, BaseInfo.getUniNViewId(c1602c.f1201y)}});
    }
}
