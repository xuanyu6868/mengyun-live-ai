package io.dcloud.common.core.p030ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.alibaba.fastjson.JSON;
import com.dcloud.android.widget.StatusBarView;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.ICore;
import io.dcloud.common.DHInterface.IDCloudWebviewClientListener;
import io.dcloud.common.DHInterface.IEventCallback;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.ITitleNView;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.DHInterface.IWebviewStateListener;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.p028ui.AdaUniWebView;
import io.dcloud.common.adapter.p028ui.AdaWebViewParent;
import io.dcloud.common.adapter.p028ui.AdaWebview;
import io.dcloud.common.adapter.p028ui.webview.WebViewFactory;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.AnimOptions;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.EventActionInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.ViewOptions;
import io.dcloud.common.adapter.util.ViewRect;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.SubNViewsUtil;
import io.dcloud.common.util.TestUtil;
import io.dcloud.common.util.TitleNViewUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.feature.p034gg.dcloud.ADSim;
import io.dcloud.nineoldandroids.view.ViewHelper;
import io.dcloud.p038p.AbstractC1802d4;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import io.src.dcloud.adapter.DCloudBaseActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.l */
/* loaded from: classes.dex */
public class C1398l extends AbsMgr implements IMgr.WindowEvent {

    /* renamed from: a */
    HashMap f789a;

    /* renamed from: b */
    List f790b;

    /* renamed from: c */
    String f791c;

    /* renamed from: d */
    Runnable f792d;

    /* renamed from: e */
    Runnable f793e;

    /* renamed from: f */
    boolean f794f;

    /* renamed from: g */
    WindowManager.LayoutParams f795g;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$a */
    class a implements IEventCallback {

        /* renamed from: a */
        final /* synthetic */ C1388b f796a;

        /* renamed from: b */
        final /* synthetic */ IApp f797b;

        /* renamed from: c */
        final /* synthetic */ C1387a f798c;

        a(C1388b c1388b, IApp iApp, C1387a c1387a) {
            this.f796a = c1388b;
            this.f797b = iApp;
            this.f798c = c1387a;
        }

        @Override // io.dcloud.common.DHInterface.IEventCallback
        public Object onCallBack(String str, Object obj) {
            if (!PdrUtil.isEquals(str, AbsoluteConst.EVENTS_CLOSE)) {
                return null;
            }
            this.f796a.removeFrameViewListener(this);
            C1398l.this.m1163a(this.f797b, this.f798c);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$b */
    class b implements IWebviewStateListener {

        /* renamed from: a */
        boolean f800a = false;

        /* renamed from: b */
        final /* synthetic */ IApp f801b;

        /* renamed from: c */
        final /* synthetic */ C1388b f802c;

        /* renamed from: d */
        final /* synthetic */ boolean f803d;

        /* renamed from: e */
        final /* synthetic */ boolean f804e;

        /* renamed from: f */
        final /* synthetic */ String f805f;

        /* renamed from: g */
        final /* synthetic */ AdaWebview f806g;

        /* renamed from: h */
        final /* synthetic */ C1387a f807h;

        /* renamed from: i */
        final /* synthetic */ int f808i;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.core.ui.l$b$a */
        class a implements MessageHandler.IMessages {
            a() {
            }

            @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
            public void execute(Object obj) {
                if (((C1387a) b.this.f801b.obtainWebAppRootView()).m922a(5) == null) {
                    b.this.f801b.checkOrLoadlaunchWebview();
                }
            }
        }

        b(IApp iApp, C1388b c1388b, boolean z, boolean z2, String str, AdaWebview adaWebview, C1387a c1387a, int i) {
            this.f801b = iApp;
            this.f802c = c1388b;
            this.f803d = z;
            this.f804e = z2;
            this.f805f = str;
            this.f806g = adaWebview;
            this.f807h = c1387a;
            this.f808i = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
        @Override // io.dcloud.common.DHInterface.ICallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object onCallBack(int i, Object obj) {
            int i2;
            int i3 = AbsoluteConst.EVENTS_TITLE_UPDATE.equals(C1398l.this.f791c) ? 4 : AbsoluteConst.EVENTS_RENDERING.equals(C1398l.this.f791c) ? 6 : 1;
            if (i == 3 && !this.f800a) {
                Integer num = (Integer) obj;
                if (num.intValue() >= 50) {
                    this.f800a = true;
                    Intent intent = new Intent();
                    intent.setAction(this.f801b.getActivity().getPackageName() + ".streamdownload.downloadfinish." + this.f801b.obtainAppId());
                    intent.putExtra("appid", this.f801b.obtainAppId());
                    intent.putExtra("progress", num.intValue());
                    intent.putExtra("flag", AbsoluteConst.STREAMAPP_KEY_DIRECT_PAGE_PROGRESSED);
                    this.f801b.getActivity().sendBroadcast(intent);
                }
            }
            if (i == 1) {
                if (this.f802c.getFrameType() == 5) {
                    this.f801b.checkOrLoadlaunchWebview();
                } else if (this.f802c.getFrameType() == 4) {
                    MessageHandler.sendMessage(new a(), 3000L, null);
                }
            }
            if (i == i3 && this.f803d) {
                if (this.f804e || (PdrUtil.isNetPath(this.f805f) && (i == 4 || i == 6))) {
                    boolean z = this.f804e;
                    if (z) {
                        i2 = TestUtil.PointTime.AC_TYPE_1_1;
                        C1398l c1398l = C1398l.this;
                        c1398l.f794f = false;
                        c1398l.m1183a(this.f806g, this.f801b, z, this.f807h, 1, this.f802c, this.f808i, i2);
                    } else {
                        if (i == 4) {
                            i2 = TestUtil.PointTime.AC_TYPE_1_2;
                        } else if (i == 6) {
                            i2 = TestUtil.PointTime.AC_TYPE_1_3;
                        }
                        C1398l c1398l2 = C1398l.this;
                        c1398l2.f794f = false;
                        c1398l2.m1183a(this.f806g, this.f801b, z, this.f807h, 1, this.f802c, this.f808i, i2);
                    }
                } else {
                    this.f801b.setConfigProperty("timeout", "-1");
                    C1387a c1387a = this.f807h;
                    c1387a.m928a(c1387a, this.f802c, this.f808i, true, TestUtil.PointTime.AC_TYPE_1_1);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdaFrameItem f811a;

        c(AdaFrameItem adaFrameItem) {
            this.f811a = adaFrameItem;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((AdaFrameView) this.f811a).changeWebParentViewRect();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$d */
    class d implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1388b f813a;

        /* renamed from: b */
        final /* synthetic */ Object[] f814b;

        d(C1388b c1388b, Object[] objArr) {
            this.f813a = c1388b;
            this.f814b = objArr;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            if (this.f813a.f645u) {
                return null;
            }
            this.f813a.m976c(((Boolean) this.f814b[1]).booleanValue());
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$e */
    class e implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1388b f816a;

        e(C1388b c1388b) {
            this.f816a = c1388b;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            this.f816a.setVisible(true, false);
            this.f816a.m990p();
            this.f816a.lastShowTime = System.currentTimeMillis();
            this.f816a.f635k.m953k();
            C1388b c1388b = this.f816a;
            if (!c1388b.isChildOfFrameView) {
                TestUtil.record("computeStackArray");
                C1388b c1388b2 = this.f816a;
                c1388b2.f635k.m936b(c1388b2);
                C1388b c1388b3 = this.f816a;
                c1388b3.onPushToStack(c1388b3.isAutoPop());
                TestUtil.print("computeStackArray", "计算满屏幕时间");
                if (this.f816a.f635k.m940d().contains(this.f816a)) {
                    this.f816a.f635k.m954l();
                } else {
                    C1388b c1388b4 = this.f816a;
                    c1388b4.f635k.m942e(c1388b4);
                }
            } else if (c1388b.getParentFrameItem() != null) {
                C1388b c1388b5 = this.f816a;
                c1388b5.f635k.m949h(c1388b5);
            }
            C1388b c1388b6 = this.f816a;
            if (!c1388b6.isChildOfFrameView) {
                int i2 = c1388b6.obtainApp().getInt(0);
                int i3 = this.f816a.obtainApp().getInt(1);
                if ((i2 == this.f816a.obtainFrameOptions().width && this.f816a.obtainFrameOptions().height + 1 >= i3) || (this.f816a.obtainFrameOptions().width == -1 && this.f816a.obtainFrameOptions().height == -1)) {
                    AbstractC1395i.m1076a(this.f816a, 0);
                }
                if (PdrUtil.isEquals(this.f816a.getAnimOptions().mAnimType, "none")) {
                    this.f816a.makeViewOptions_animate();
                    this.f816a.m987m();
                } else {
                    this.f816a.m993s();
                    this.f816a.startAnimator(0);
                }
            } else if (PdrUtil.isEquals(c1388b6.getAnimOptions().mAnimType, AnimOptions.ANIM_FADE_IN)) {
                this.f816a.m993s();
                this.f816a.startAnimator(0);
            } else {
                this.f816a.makeViewOptions_animate();
                this.f816a.m987m();
            }
            C1388b c1388b7 = this.f816a;
            c1388b7.f635k.m951i(c1388b7);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$f */
    class f implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1388b f818a;

        f(C1388b c1388b) {
            this.f818a = c1388b;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            C1388b c1388b = this.f818a;
            int iM938c = c1388b.f635k.m938c(c1388b);
            this.f818a.m990p();
            boolean z = false;
            boolean z2 = this.f818a.obtainMainView().getVisibility() == AdaFrameItem.VISIBLE;
            C1388b c1388b2 = this.f818a;
            if (c1388b2.inStack && z2 && !c1388b2.isChildOfFrameView) {
                c1388b2.f635k.m936b(c1388b2);
                if (this.f818a.m979e()) {
                    C1398l.this.processEvent(IMgr.MgrType.WindowMgr, 28, this.f818a.f626b);
                    this.f818a.f626b = null;
                }
                int i2 = this.f818a.obtainApp().getInt(0);
                int i3 = this.f818a.obtainApp().getInt(1);
                if ((i2 == this.f818a.obtainFrameOptions().width && this.f818a.obtainFrameOptions().height + 1 >= i3) || (this.f818a.obtainFrameOptions().width == -1 && this.f818a.obtainFrameOptions().height == -1)) {
                    z = true;
                }
                if ((!PdrUtil.isEquals(this.f818a.getAnimOptions().mAnimType_close, "none") || (BaseInfo.isDefaultAim && z)) && iM938c >= 0) {
                    this.f818a.m993s();
                    if (z && !PdrUtil.isEquals(this.f818a.getAnimOptions().mAnimType_close, "none")) {
                        AbstractC1395i.m1076a(this.f818a, 1);
                    }
                    this.f818a.startAnimator(1);
                } else {
                    this.f818a.makeViewOptions_animate();
                    this.f818a.m986l();
                    this.f818a.m985k();
                }
            } else {
                c1388b2.makeViewOptions_animate();
                this.f818a.m986l();
                this.f818a.m985k();
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$g */
    class g implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1388b f820a;

        /* renamed from: b */
        final /* synthetic */ int f821b;

        g(C1388b c1388b, int i) {
            this.f820a = c1388b;
            this.f821b = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
        @Override // io.dcloud.common.DHInterface.ICallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object onCallBack(int i, Object obj) {
            C1388b c1388b = this.f820a;
            int iM938c = c1388b.f635k.m938c(c1388b);
            this.f820a.m990p();
            C1388b c1388b2 = this.f820a;
            boolean zM941d = c1388b2.f635k.m941d(c1388b2);
            Object objValueOf = AbsoluteConst.TRUE;
            if (!zM941d) {
                C1388b c1388b3 = this.f820a;
                if (c1388b3.f635k.f574q) {
                    IApp iAppObtainApp = c1388b3.obtainApp();
                    this.f820a.m992r();
                    if (this.f821b == 2) {
                        C1388b c1388b4 = this.f820a;
                        if (c1388b4.inStack) {
                            c1388b4.getAnimOptions().mAnimType_close = AnimOptions.ANIM_ZOOM_FADE_IN;
                            this.f820a.m993s();
                            this.f820a.startAnimator(1);
                        } else {
                            c1388b4.m983i();
                        }
                        if (this.f820a.getFrameType() == 3) {
                            C1398l.this.processEvent(IMgr.MgrType.WindowMgr, 42, this.f820a);
                        }
                    } else {
                        this.f820a.m983i();
                    }
                    C1398l c1398l = C1398l.this;
                    IMgr.MgrType mgrType = IMgr.MgrType.AppMgr;
                    boolean z = Boolean.parseBoolean(String.valueOf(c1398l.processEvent(mgrType, 13, iAppObtainApp)));
                    if (z) {
                        C1398l.this.processEvent(mgrType, 10, iAppObtainApp);
                        objValueOf = Boolean.valueOf(z);
                    }
                } else {
                    C1388b c1388b5 = this.f820a;
                    boolean z2 = c1388b5.isChildOfFrameView;
                    boolean z3 = c1388b5.obtainMainView().getVisibility() == 0;
                    boolean z4 = (this.f820a.obtainApp().getInt(0) == this.f820a.obtainFrameOptions().width && this.f820a.obtainFrameOptions().height + 1 >= this.f820a.obtainApp().getInt(1)) || (this.f820a.obtainFrameOptions().width == -1 && this.f820a.obtainFrameOptions().height == -1);
                    if (iM938c >= 0 && z4 && !PdrUtil.isEquals(this.f820a.getAnimOptions().mAnimType_close, "none")) {
                        AbstractC1395i.m1076a(this.f820a, 1);
                    }
                    this.f820a.m992r();
                    if (this.f821b != 2 || iM938c < 0) {
                        this.f820a.m983i();
                    } else {
                        C1388b c1388b6 = this.f820a;
                        if (c1388b6.inStack && z3 && !PdrUtil.isEquals(c1388b6.getAnimOptions().mAnimType_close, "none")) {
                            this.f820a.m993s();
                            this.f820a.startAnimator(1);
                        } else {
                            this.f820a.m983i();
                        }
                        if (this.f820a.getFrameType() == 3) {
                            C1398l.this.processEvent(IMgr.MgrType.WindowMgr, 42, this.f820a);
                        }
                    }
                }
            }
            C1388b c1388b7 = this.f820a;
            c1388b7.f633i = false;
            c1388b7.f632h = false;
            c1388b7.inStack = false;
            return objValueOf;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$h */
    class h implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1388b f823a;

        h(C1388b c1388b) {
            this.f823a = c1388b;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            C1388b c1388b = this.f823a;
            c1388b.f635k.m942e(c1388b);
            this.f823a.setVisible(true, false);
            this.f823a.f635k.m950i();
            return Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$i */
    class i implements IWebviewStateListener {

        /* renamed from: a */
        boolean f825a = false;

        /* renamed from: b */
        final /* synthetic */ String f826b;

        /* renamed from: c */
        final /* synthetic */ boolean f827c;

        /* renamed from: d */
        final /* synthetic */ IApp f828d;

        /* renamed from: e */
        final /* synthetic */ C1387a f829e;

        /* renamed from: f */
        final /* synthetic */ String f830f;

        /* renamed from: g */
        final /* synthetic */ IWebview f831g;

        /* renamed from: h */
        final /* synthetic */ int f832h;

        /* renamed from: i */
        final /* synthetic */ C1388b f833i;

        /* renamed from: j */
        final /* synthetic */ int f834j;

        /* renamed from: k */
        final /* synthetic */ long f835k;

        i(String str, boolean z, IApp iApp, C1387a c1387a, String str2, IWebview iWebview, int i, C1388b c1388b, int i2, long j) {
            this.f826b = str;
            this.f827c = z;
            this.f828d = iApp;
            this.f829e = c1387a;
            this.f830f = str2;
            this.f831g = iWebview;
            this.f832h = i;
            this.f833i = c1388b;
            this.f834j = i2;
            this.f835k = j;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            IActivityHandler iActivityHandler;
            int i2 = AbsoluteConst.EVENTS_TITLE_UPDATE.equals(C1398l.this.f791c) ? 4 : AbsoluteConst.EVENTS_RENDERING.equals(C1398l.this.f791c) ? 6 : 1;
            Logger.m894d(Logger.MAIN_TAG, "autoCloseSplash4LaunchWebview  IWebviewStateListener pType= " + i + ";pArgs=" + obj);
            if (i != i2) {
                if (i != 3 || (iActivityHandler = DCloudAdapterUtil.getIActivityHandler(this.f828d.getActivity())) == null) {
                    return null;
                }
                iActivityHandler.updateParam("progress", obj);
                return null;
            }
            if (this.f826b.equals("id:*") && this.f827c) {
                C1398l.this.m1163a(this.f828d, this.f829e);
            } else if (this.f826b.equals("default") && this.f827c) {
                if (PdrUtil.isNetPath(this.f830f) && (i == 4 || i == 6)) {
                    int i3 = i == 4 ? TestUtil.PointTime.AC_TYPE_1_2 : i == 6 ? TestUtil.PointTime.AC_TYPE_1_3 : TestUtil.PointTime.AC_TYPE_1_1;
                    C1398l c1398l = C1398l.this;
                    c1398l.f794f = false;
                    c1398l.m1183a(this.f831g, this.f828d, false, this.f829e, this.f832h, this.f833i, this.f834j, i3);
                } else {
                    this.f828d.setConfigProperty("timeout", "-1");
                    C1387a c1387a = this.f829e;
                    c1387a.m928a(c1387a, this.f833i, this.f834j, true, TestUtil.PointTime.AC_TYPE_1_1);
                }
            }
            BaseInfo.setLoadingLaunchePage(false, "f_need_auto_close_splash");
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f835k;
            this.f828d.setConfigProperty(IApp.ConfigProperty.CONFIG_LOADED_TIME, String.valueOf(jCurrentTimeMillis));
            this.f831g.evalJS(AbsoluteConst.PROTOCOL_JAVASCRIPT + StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format(AbsoluteConst.JS_RUNTIME_LOADEDTIME, String.valueOf(jCurrentTimeMillis))));
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C1387a f837a;

        /* renamed from: b */
        final /* synthetic */ C1388b f838b;

        /* renamed from: c */
        final /* synthetic */ int f839c;

        j(C1387a c1387a, C1388b c1388b, int i) {
            this.f837a = c1387a;
            this.f838b = c1388b;
            this.f839c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1387a c1387a = this.f837a;
            if (c1387a != null) {
                c1387a.m928a(c1387a, this.f838b, this.f839c, true, 1000);
            }
            C1398l.this.f792d = null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C1388b f841a;

        /* renamed from: b */
        final /* synthetic */ C1387a f842b;

        /* renamed from: c */
        final /* synthetic */ IApp f843c;

        k(C1388b c1388b, C1387a c1387a, IApp iApp) {
            this.f841a = c1388b;
            this.f842b = c1387a;
            this.f843c = iApp;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f841a.obtainWebView().isLoaded()) {
                    C1398l.this.m1163a(this.f843c, this.f842b);
                } else if (this.f841a.obtainWebView().obtainUrl().endsWith("__uniappservice.html") || this.f841a.obtainWebView().checkWhite("auto")) {
                    C1398l.this.m1163a(this.f843c, this.f842b);
                } else {
                    C1387a c1387a = this.f842b;
                    c1387a.m928a(c1387a, this.f841a, 0, true, 1);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C1387a f845a;

        /* renamed from: b */
        final /* synthetic */ boolean f846b;

        /* renamed from: c */
        final /* synthetic */ C1388b f847c;

        /* renamed from: d */
        final /* synthetic */ IWebview f848d;

        /* renamed from: e */
        final /* synthetic */ IApp f849e;

        /* renamed from: f */
        final /* synthetic */ int f850f;

        /* renamed from: g */
        final /* synthetic */ int f851g;

        /* renamed from: h */
        final /* synthetic */ int f852h;

        l(C1387a c1387a, boolean z, C1388b c1388b, IWebview iWebview, IApp iApp, int i, int i2, int i3) {
            this.f845a = c1387a;
            this.f846b = z;
            this.f847c = c1388b;
            this.f848d = iWebview;
            this.f849e = iApp;
            this.f850f = i;
            this.f851g = i2;
            this.f852h = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C1387a c1387a = this.f845a;
                if (c1387a != null && !c1387a.f574q && !C1398l.this.f794f) {
                    if ((this.f846b || this.f847c.obtainFrameOptions().titleNView == null) && this.f848d.checkWhite("auto")) {
                        C1398l.this.m1183a(this.f848d, this.f849e, this.f846b, this.f845a, this.f852h, this.f847c, this.f850f, this.f851g);
                        return;
                    }
                    System.currentTimeMillis();
                    String str = BaseInfo.sGlobalUserAgent;
                    this.f849e.setConfigProperty("timeout", "-1");
                    C1387a c1387a2 = this.f845a;
                    c1387a2.m928a(c1387a2, this.f847c, this.f850f, true, this.f851g);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.l$m */
    public interface m {
        void onAnimationEnd();
    }

    public C1398l(ICore iCore) {
        super(iCore, "windowmgr", IMgr.MgrType.WindowMgr);
        this.f789a = new HashMap(0);
        this.f790b = Collections.synchronizedList(new ArrayList());
        this.f791c = null;
        this.f792d = null;
        this.f794f = false;
        this.f795g = null;
    }

    /* renamed from: a */
    private boolean m1171a(int i2, int i3, int i4, int i5, int i6, int i7) {
        return i2 == 0 && i3 == 0 && i4 == i6 && i5 == i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1177b(int i2, Object obj) {
        JSONObject jSONObjectCreateJSONObject;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            IApp iApp = (IApp) objArr[0];
            boolean zBooleanValue = objArr.length >= 3 ? ((Boolean) objArr[2]).booleanValue() : false;
            String strObtainAppId = iApp.obtainAppId();
            C1387a c1387a = (C1387a) this.f789a.get(strObtainAppId);
            C1388b c1388b = c1387a.f561d;
            boolean z = c1388b == null;
            if (c1388b == null) {
                String stringExtra = iApp.obtainWebAppIntent().getStringExtra(IntentConst.FROM_STREAM_OPEN_STYLE);
                try {
                    if (TextUtils.isEmpty(stringExtra)) {
                        jSONObjectCreateJSONObject = JSONUtil.createJSONObject("{}");
                    } else {
                        jSONObjectCreateJSONObject = new JSONObject(stringExtra);
                        try {
                            iApp.obtainWebAppIntent().removeExtra(IntentConst.FROM_STREAM_OPEN_STYLE);
                        } catch (JSONException e2) {
                            e = e2;
                            e.printStackTrace();
                            c1388b = (C1388b) processEvent(IMgr.MgrType.WindowMgr, 3, new Object[]{3, iApp, new Object[]{objArr[1], jSONObjectCreateJSONObject}, c1387a});
                            c1387a.f561d = c1388b;
                            IWebview iWebviewObtainWebView = c1388b.obtainWebView();
                            if (zBooleanValue) {
                            }
                            Logger.m894d(Logger.MAIN_TAG, "load " + strObtainAppId + " launchPage =" + objArr[1]);
                            iWebviewObtainWebView.loadUrl(String.valueOf(objArr[1]));
                            if (z) {
                            }
                        }
                    }
                } catch (JSONException e3) {
                    e = e3;
                    jSONObjectCreateJSONObject = null;
                }
                c1388b = (C1388b) processEvent(IMgr.MgrType.WindowMgr, 3, new Object[]{3, iApp, new Object[]{objArr[1], jSONObjectCreateJSONObject}, c1387a});
                c1387a.f561d = c1388b;
            }
            IWebview iWebviewObtainWebView2 = c1388b.obtainWebView();
            if (zBooleanValue) {
                iWebviewObtainWebView2.obtainWindowView().setLayerType(1, null);
            } else {
                iWebviewObtainWebView2.obtainWindowView().setLayerType(0, null);
            }
            Logger.m894d(Logger.MAIN_TAG, "load " + strObtainAppId + " launchPage =" + objArr[1]);
            iWebviewObtainWebView2.loadUrl(String.valueOf(objArr[1]));
            if (z) {
                return;
            }
            c1387a.m942e(c1388b);
        }
    }

    /* renamed from: c */
    protected synchronized void m1189c() {
        if (this.f790b != null) {
            try {
                ArrayList arrayList = new ArrayList();
                for (m mVar : this.f790b) {
                    mVar.onAnimationEnd();
                    arrayList.add(mVar);
                }
                if (arrayList.size() > 0) {
                    this.f790b.removeAll(arrayList);
                }
                arrayList.clear();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public void m1191d(C1388b c1388b) {
        IApp iAppObtainApp = c1388b.obtainApp();
        iAppObtainApp.setMaskLayer(true);
        iAppObtainApp.obtainWebAppRootView().obtainMainView().invalidate();
    }

    @Override // io.dcloud.common.DHInterface.AbsMgr
    public void dispose() {
        try {
            List list = this.f790b;
            if (list != null) {
                list.clear();
            }
            Iterator it = this.f789a.keySet().iterator();
            while (it.hasNext()) {
                ((C1387a) this.f789a.get((String) it.next())).dispose();
            }
            this.f789a.clear();
            if (BaseInfo.ISDEBUG) {
                AbstractC1392f.m1000a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0248 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:5:0x0028, B:303:0x0716, B:305:0x071a, B:307:0x0725, B:309:0x072b, B:311:0x0733, B:313:0x0739, B:314:0x0742, B:316:0x0749, B:318:0x074f, B:319:0x075a, B:321:0x075e, B:323:0x076d, B:325:0x0773, B:326:0x077c, B:328:0x0782, B:330:0x0788, B:331:0x0793, B:333:0x0797, B:335:0x07a9, B:337:0x07b3, B:336:0x07ae, B:338:0x0803, B:340:0x0811, B:342:0x0816, B:344:0x0824, B:346:0x0829, B:348:0x0841, B:349:0x084f, B:350:0x0883, B:352:0x0897, B:147:0x036a, B:149:0x036e, B:154:0x0390, B:150:0x037a, B:152:0x037e, B:166:0x03c3, B:168:0x03d8, B:169:0x03dd, B:170:0x03e5, B:172:0x03ef, B:174:0x03f8, B:176:0x0405, B:179:0x040f, B:181:0x0413, B:182:0x0417, B:184:0x0421, B:185:0x0454, B:186:0x045c, B:188:0x0461, B:189:0x046f, B:191:0x0474, B:193:0x0480, B:196:0x048a, B:198:0x048e, B:199:0x0492, B:201:0x049e, B:203:0x04a4, B:205:0x04a8, B:208:0x04b3, B:210:0x04bd, B:212:0x04c3, B:213:0x04cb, B:214:0x050c, B:217:0x0514, B:219:0x051a, B:221:0x0527, B:223:0x0533, B:225:0x0539, B:227:0x053f, B:229:0x0543, B:231:0x054d, B:233:0x0555, B:235:0x055d, B:236:0x0566, B:237:0x0571, B:238:0x0579, B:239:0x057c, B:241:0x0581, B:242:0x0589, B:243:0x059e, B:245:0x05a2, B:250:0x05ac, B:251:0x05d4, B:253:0x05d8, B:258:0x05e2, B:260:0x060c, B:262:0x061b, B:264:0x0625, B:265:0x0649, B:275:0x0687, B:277:0x0691, B:293:0x06ef, B:297:0x06f9, B:301:0x0706, B:302:0x070f, B:278:0x069b, B:280:0x069f, B:281:0x06ab, B:283:0x06af, B:287:0x06c1, B:290:0x06dd, B:133:0x02df, B:135:0x02e4, B:137:0x02fa, B:139:0x0302, B:141:0x0308, B:143:0x0343, B:144:0x034a, B:146:0x034e, B:22:0x005f, B:23:0x006c, B:24:0x0076, B:25:0x0080, B:26:0x008a, B:28:0x0098, B:30:0x00a2, B:32:0x00ab, B:34:0x00b0, B:36:0x00bc, B:38:0x00d7, B:39:0x00dd, B:40:0x00e5, B:48:0x0123, B:51:0x014a, B:53:0x014e, B:55:0x0159, B:56:0x0163, B:57:0x016c, B:59:0x0174, B:66:0x0191, B:69:0x0199, B:70:0x01a8, B:72:0x01b0, B:73:0x01be, B:75:0x01c2, B:77:0x01d2, B:79:0x01db, B:81:0x01e1, B:83:0x01fb, B:85:0x0219, B:87:0x0221, B:89:0x0227, B:91:0x022c, B:93:0x0230, B:95:0x0236, B:101:0x0244, B:103:0x0248, B:105:0x0250, B:108:0x0256, B:112:0x0262, B:113:0x0266, B:115:0x026a, B:120:0x0278, B:123:0x027e, B:96:0x0239, B:98:0x023d, B:124:0x0295, B:126:0x02a0, B:131:0x02b1, B:132:0x02b7, B:129:0x02a7, B:266:0x0650, B:268:0x0654, B:273:0x065d), top: B:453:0x0026, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0650 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:5:0x0028, B:303:0x0716, B:305:0x071a, B:307:0x0725, B:309:0x072b, B:311:0x0733, B:313:0x0739, B:314:0x0742, B:316:0x0749, B:318:0x074f, B:319:0x075a, B:321:0x075e, B:323:0x076d, B:325:0x0773, B:326:0x077c, B:328:0x0782, B:330:0x0788, B:331:0x0793, B:333:0x0797, B:335:0x07a9, B:337:0x07b3, B:336:0x07ae, B:338:0x0803, B:340:0x0811, B:342:0x0816, B:344:0x0824, B:346:0x0829, B:348:0x0841, B:349:0x084f, B:350:0x0883, B:352:0x0897, B:147:0x036a, B:149:0x036e, B:154:0x0390, B:150:0x037a, B:152:0x037e, B:166:0x03c3, B:168:0x03d8, B:169:0x03dd, B:170:0x03e5, B:172:0x03ef, B:174:0x03f8, B:176:0x0405, B:179:0x040f, B:181:0x0413, B:182:0x0417, B:184:0x0421, B:185:0x0454, B:186:0x045c, B:188:0x0461, B:189:0x046f, B:191:0x0474, B:193:0x0480, B:196:0x048a, B:198:0x048e, B:199:0x0492, B:201:0x049e, B:203:0x04a4, B:205:0x04a8, B:208:0x04b3, B:210:0x04bd, B:212:0x04c3, B:213:0x04cb, B:214:0x050c, B:217:0x0514, B:219:0x051a, B:221:0x0527, B:223:0x0533, B:225:0x0539, B:227:0x053f, B:229:0x0543, B:231:0x054d, B:233:0x0555, B:235:0x055d, B:236:0x0566, B:237:0x0571, B:238:0x0579, B:239:0x057c, B:241:0x0581, B:242:0x0589, B:243:0x059e, B:245:0x05a2, B:250:0x05ac, B:251:0x05d4, B:253:0x05d8, B:258:0x05e2, B:260:0x060c, B:262:0x061b, B:264:0x0625, B:265:0x0649, B:275:0x0687, B:277:0x0691, B:293:0x06ef, B:297:0x06f9, B:301:0x0706, B:302:0x070f, B:278:0x069b, B:280:0x069f, B:281:0x06ab, B:283:0x06af, B:287:0x06c1, B:290:0x06dd, B:133:0x02df, B:135:0x02e4, B:137:0x02fa, B:139:0x0302, B:141:0x0308, B:143:0x0343, B:144:0x034a, B:146:0x034e, B:22:0x005f, B:23:0x006c, B:24:0x0076, B:25:0x0080, B:26:0x008a, B:28:0x0098, B:30:0x00a2, B:32:0x00ab, B:34:0x00b0, B:36:0x00bc, B:38:0x00d7, B:39:0x00dd, B:40:0x00e5, B:48:0x0123, B:51:0x014a, B:53:0x014e, B:55:0x0159, B:56:0x0163, B:57:0x016c, B:59:0x0174, B:66:0x0191, B:69:0x0199, B:70:0x01a8, B:72:0x01b0, B:73:0x01be, B:75:0x01c2, B:77:0x01d2, B:79:0x01db, B:81:0x01e1, B:83:0x01fb, B:85:0x0219, B:87:0x0221, B:89:0x0227, B:91:0x022c, B:93:0x0230, B:95:0x0236, B:101:0x0244, B:103:0x0248, B:105:0x0250, B:108:0x0256, B:112:0x0262, B:113:0x0266, B:115:0x026a, B:120:0x0278, B:123:0x027e, B:96:0x0239, B:98:0x023d, B:124:0x0295, B:126:0x02a0, B:131:0x02b1, B:132:0x02b7, B:129:0x02a7, B:266:0x0650, B:268:0x0654, B:273:0x065d), top: B:453:0x0026, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0230 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:5:0x0028, B:303:0x0716, B:305:0x071a, B:307:0x0725, B:309:0x072b, B:311:0x0733, B:313:0x0739, B:314:0x0742, B:316:0x0749, B:318:0x074f, B:319:0x075a, B:321:0x075e, B:323:0x076d, B:325:0x0773, B:326:0x077c, B:328:0x0782, B:330:0x0788, B:331:0x0793, B:333:0x0797, B:335:0x07a9, B:337:0x07b3, B:336:0x07ae, B:338:0x0803, B:340:0x0811, B:342:0x0816, B:344:0x0824, B:346:0x0829, B:348:0x0841, B:349:0x084f, B:350:0x0883, B:352:0x0897, B:147:0x036a, B:149:0x036e, B:154:0x0390, B:150:0x037a, B:152:0x037e, B:166:0x03c3, B:168:0x03d8, B:169:0x03dd, B:170:0x03e5, B:172:0x03ef, B:174:0x03f8, B:176:0x0405, B:179:0x040f, B:181:0x0413, B:182:0x0417, B:184:0x0421, B:185:0x0454, B:186:0x045c, B:188:0x0461, B:189:0x046f, B:191:0x0474, B:193:0x0480, B:196:0x048a, B:198:0x048e, B:199:0x0492, B:201:0x049e, B:203:0x04a4, B:205:0x04a8, B:208:0x04b3, B:210:0x04bd, B:212:0x04c3, B:213:0x04cb, B:214:0x050c, B:217:0x0514, B:219:0x051a, B:221:0x0527, B:223:0x0533, B:225:0x0539, B:227:0x053f, B:229:0x0543, B:231:0x054d, B:233:0x0555, B:235:0x055d, B:236:0x0566, B:237:0x0571, B:238:0x0579, B:239:0x057c, B:241:0x0581, B:242:0x0589, B:243:0x059e, B:245:0x05a2, B:250:0x05ac, B:251:0x05d4, B:253:0x05d8, B:258:0x05e2, B:260:0x060c, B:262:0x061b, B:264:0x0625, B:265:0x0649, B:275:0x0687, B:277:0x0691, B:293:0x06ef, B:297:0x06f9, B:301:0x0706, B:302:0x070f, B:278:0x069b, B:280:0x069f, B:281:0x06ab, B:283:0x06af, B:287:0x06c1, B:290:0x06dd, B:133:0x02df, B:135:0x02e4, B:137:0x02fa, B:139:0x0302, B:141:0x0308, B:143:0x0343, B:144:0x034a, B:146:0x034e, B:22:0x005f, B:23:0x006c, B:24:0x0076, B:25:0x0080, B:26:0x008a, B:28:0x0098, B:30:0x00a2, B:32:0x00ab, B:34:0x00b0, B:36:0x00bc, B:38:0x00d7, B:39:0x00dd, B:40:0x00e5, B:48:0x0123, B:51:0x014a, B:53:0x014e, B:55:0x0159, B:56:0x0163, B:57:0x016c, B:59:0x0174, B:66:0x0191, B:69:0x0199, B:70:0x01a8, B:72:0x01b0, B:73:0x01be, B:75:0x01c2, B:77:0x01d2, B:79:0x01db, B:81:0x01e1, B:83:0x01fb, B:85:0x0219, B:87:0x0221, B:89:0x0227, B:91:0x022c, B:93:0x0230, B:95:0x0236, B:101:0x0244, B:103:0x0248, B:105:0x0250, B:108:0x0256, B:112:0x0262, B:113:0x0266, B:115:0x026a, B:120:0x0278, B:123:0x027e, B:96:0x0239, B:98:0x023d, B:124:0x0295, B:126:0x02a0, B:131:0x02b1, B:132:0x02b7, B:129:0x02a7, B:266:0x0650, B:268:0x0654, B:273:0x065d), top: B:453:0x0026, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0242  */
    @Override // io.dcloud.common.DHInterface.IMgr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object processEvent(IMgr.MgrType mgrType, int i2, Object obj) {
        String str;
        Object obj2;
        IDCloudWebviewClientListener iDCloudWebviewClientListener;
        C1387a c1387a;
        C1388b c1388bM948h;
        C1387a c1387a2;
        String strObtainAppId;
        Activity activity;
        C1387a c1387a3;
        JSONObject jSONObject;
        C1388b c1388bM948h2;
        Object objProcessEvent;
        String str2 = "auto_pop ";
        try {
            try {
                if (!checkMgrId(mgrType)) {
                    return this.mCore.dispatchEvent(mgrType, i2, obj);
                }
                try {
                    if (i2 == -1) {
                        obj2 = null;
                        TestUtil.debug(m1174b().obtainMainViewGroup());
                    } else if (i2 != 52) {
                        str = Logger.VIEW_VISIBLE_TAG;
                        switch (i2) {
                            case 1:
                                Object[] objArr = (Object[]) obj;
                                Object obj3 = objArr[0];
                                if (obj3 instanceof C1388b) {
                                    C1388b c1388b = (C1388b) obj3;
                                    if (objArr.length < 3 ? true : ((Boolean) objArr[2]).booleanValue()) {
                                        c1388b.lastShowTime = System.currentTimeMillis();
                                    }
                                    c1388b.m968a(C1388b.f624z);
                                    Logger.m894d(Logger.ANIMATION_TAG, "showWindow" + c1388b);
                                    c1388b.f635k.m923a(c1388b.obtainWebView().obtainWindowView(), new d(c1388b, objArr));
                                }
                                obj2 = null;
                                break;
                            case 2:
                                C1388b c1388b2 = obj instanceof C1388b ? (C1388b) obj : null;
                                if (c1388b2 == null) {
                                    return null;
                                }
                                c1388b2.m968a(C1388b.f621B);
                                Logger.m894d(Logger.ANIMATION_TAG, "closeWindow" + c1388b2);
                                return c1388b2.f635k.m923a(c1388b2.obtainWebView().obtainWindowView(), new g(c1388b2, i2));
                            case 3:
                                Object[] objArr2 = (Object[]) obj;
                                int i3 = Integer.parseInt(String.valueOf(objArr2[0]));
                                IApp iApp = (IApp) objArr2[1];
                                Object[] objArr3 = (Object[]) objArr2[2];
                                if (objArr2.length <= 4 || PdrUtil.isEmpty(objArr2[4])) {
                                    iDCloudWebviewClientListener = null;
                                    if (objArr2.length < 4) {
                                        Object obj4 = objArr2[3];
                                        if (obj4 instanceof C1387a) {
                                            c1387a = (C1387a) obj4;
                                            c1388bM948h = null;
                                            if (objArr2.length < 5) {
                                                Object obj5 = objArr2[4];
                                                IEventCallback iEventCallback = obj5 instanceof IEventCallback ? (IEventCallback) obj5 : null;
                                                if (c1387a == null) {
                                                    c1387a = (C1387a) iApp.obtainWebAppRootView();
                                                }
                                                if (c1388bM948h == null) {
                                                    c1388bM948h = c1387a == null ? null : c1387a.m948h();
                                                }
                                                if (objArr2.length == 6) {
                                                    Object obj6 = objArr2[5];
                                                }
                                                if (i3 != 1) {
                                                    try {
                                                        return m1178a(i3, iApp, c1387a, c1388bM948h, iEventCallback, objArr3, iDCloudWebviewClientListener);
                                                    } catch (Exception e2) {
                                                        e2.printStackTrace();
                                                        Logger.m897e("winmgr", "Exception msg=" + e2);
                                                    }
                                                }
                                                obj2 = null;
                                                break;
                                            }
                                        } else {
                                            if (obj4 instanceof C1388b) {
                                                c1388bM948h = (C1388b) obj4;
                                                c1387a = null;
                                                if (objArr2.length < 5) {
                                                }
                                            }
                                            c1387a = null;
                                            c1388bM948h = null;
                                            if (objArr2.length < 5) {
                                            }
                                        }
                                    } else {
                                        c1387a = null;
                                        c1388bM948h = null;
                                        if (objArr2.length < 5) {
                                        }
                                    }
                                } else {
                                    Object obj7 = objArr2[4];
                                    if (obj7 instanceof IDCloudWebviewClientListener) {
                                        iDCloudWebviewClientListener = (IDCloudWebviewClientListener) obj7;
                                    }
                                    if (objArr2.length < 4) {
                                    }
                                }
                                break;
                            case 4:
                                Object[] objArr4 = (Object[]) obj;
                                return Boolean.valueOf(m1186a((IApp) objArr4[0], String.valueOf(objArr4[1])));
                            case 5:
                            case 10:
                                m1161a(i2, obj);
                                obj2 = null;
                                break;
                            case 6:
                                return obj instanceof String ? ((C1387a) this.f789a.get((String) obj)).m939c() : m1174b().m939c();
                            case 7:
                                Object[] objArr5 = (Object[]) obj;
                                C1388b c1388b3 = (C1388b) objArr5[0];
                                boolean zBooleanValue = ((Boolean) objArr5[1]).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) objArr5[2]).booleanValue();
                                boolean zBooleanValue3 = ((Boolean) objArr5[3]).booleanValue();
                                StringBuilder sb = new StringBuilder("setStyle ");
                                sb.append(c1388b3);
                                sb.append(zBooleanValue ? "发生位置区域变化" : zBooleanValue2 ? "zindex发生了变化" : zBooleanValue3 ? "设置透明度变化" : "");
                                Logger.m894d(Logger.ANIMATION_TAG, sb.toString());
                                c1388b3.f628d = zBooleanValue3;
                                c1388b3.m990p();
                                c1388b3.f631g = !c1388b3.f635k.m940d().contains(c1388b3);
                                if (!c1388b3.inStack || !zBooleanValue) {
                                    boolean z = zBooleanValue2 || zBooleanValue3 || zBooleanValue;
                                    c1388b3.f646v = z;
                                    if (!c1388b3.isChildOfFrameView && z) {
                                        c1388b3.f635k.m936b(c1388b3);
                                        processEvent(IMgr.MgrType.WindowMgr, 28, c1388b3.f626b);
                                        c1388b3.f626b = null;
                                    }
                                    c1388b3.makeViewOptions_animate();
                                    c1388b3.m989o();
                                    if (zBooleanValue) {
                                        c1388b3.obtainMainView().dispatchConfigurationChanged(AndroidResources.mResources.getConfiguration());
                                    }
                                } else if (c1388b3.isChildOfFrameView) {
                                    c1388b3.makeViewOptions_animate();
                                    c1388b3.m989o();
                                    if (zBooleanValue) {
                                        c1388b3.obtainMainView().dispatchConfigurationChanged(AndroidResources.mResources.getConfiguration());
                                        c1388b3.f635k.resize();
                                    }
                                } else {
                                    c1388b3.f635k.m936b(c1388b3);
                                    if (c1388b3.m979e()) {
                                        processEvent(IMgr.MgrType.WindowMgr, 28, c1388b3.f626b);
                                        c1388b3.f626b = null;
                                    }
                                    c1388b3.m993s();
                                    c1388b3.startAnimator(0);
                                }
                                obj2 = null;
                                break;
                            case 8:
                                C1388b c1388b4 = (C1388b) obj;
                                if (c1388b4 != null && !c1388b4.f635k.m940d().contains(c1388b4)) {
                                    Logger.m894d(Logger.VIEW_VISIBLE_TAG, "setParent " + c1388b4);
                                    c1388b4.m982h();
                                    c1388b4.f635k.m942e(c1388b4);
                                    if (c1388b4.f631g) {
                                        c1388b4.resize();
                                        c1388b4.f631g = false;
                                    }
                                }
                                c1388b4.inStack = true;
                                c1388b4.f633i = false;
                                obj2 = null;
                                break;
                            case 9:
                                C1387a c1387a4 = (C1387a) this.f789a.get(String.valueOf(obj));
                                if (c1387a4 != null && !c1387a4.m940d().isEmpty()) {
                                    return c1387a4.m940d().firstElement();
                                }
                                obj2 = null;
                                break;
                            case 11:
                                C1387a c1387a5 = ((C1388b) obj).f635k;
                                c1387a5.m927a(c1387a5, 3);
                                obj2 = null;
                                break;
                            case 12:
                                m1174b().reload(false);
                                obj2 = null;
                                break;
                            case 13:
                                m1174b().reload(true);
                                obj2 = null;
                                break;
                            case 14:
                                m1174b().reload(String.valueOf(obj));
                                obj2 = null;
                                break;
                            default:
                                switch (i2) {
                                    case 16:
                                        Object[] objArr6 = (Object[]) obj;
                                        m1179a((ViewGroup) objArr6[0], (IApp) objArr6[1], (IWebview) objArr6[2], (ViewGroup.LayoutParams) objArr6[3]);
                                        obj2 = null;
                                        break;
                                    case 17:
                                        Object[] objArr7 = (Object[]) obj;
                                        IApp iApp2 = (IApp) objArr7[0];
                                        String str3 = (String) objArr7[1];
                                        IWebviewStateListener iWebviewStateListener = (IWebviewStateListener) objArr7[2];
                                        IDCloudWebviewClientListener iDCloudWebviewClientListener2 = (objArr7.length <= 3 || PdrUtil.isEmpty(objArr7[3])) ? null : (IDCloudWebviewClientListener) objArr7[3];
                                        m1186a(iApp2, iApp2.obtainAppId());
                                        IFrameView iFrameView = (IFrameView) processEvent(IMgr.MgrType.WindowMgr, 3, new Object[]{2, iApp2, new Object[]{str3}, (C1387a) this.f789a.get(iApp2.obtainAppId()), iDCloudWebviewClientListener2});
                                        IWebview iWebviewObtainWebView = iFrameView.obtainWebView();
                                        if (iWebviewStateListener != null) {
                                            iWebviewObtainWebView.addStateListener(iWebviewStateListener);
                                            iWebviewStateListener.onCallBack(-1, iWebviewObtainWebView);
                                        }
                                        iWebviewObtainWebView.loadUrl(str3);
                                        return iFrameView;
                                    case 18:
                                        return m1158a();
                                    default:
                                        try {
                                            switch (i2) {
                                                case 20:
                                                    boolean z2 = !SDK.isEnableBackground;
                                                    if (obj instanceof IApp) {
                                                        c1387a2 = (C1387a) ((IApp) obj).obtainWebAppRootView();
                                                    } else if (obj instanceof String) {
                                                        c1387a2 = (C1387a) this.f789a.get((String) obj);
                                                    } else if (obj instanceof Map) {
                                                        Map map = (Map) obj;
                                                        String str4 = (String) map.get("appid");
                                                        if (TextUtils.isEmpty(str4)) {
                                                            return null;
                                                        }
                                                        c1387a2 = (C1387a) this.f789a.get(str4);
                                                        boolean zBooleanValue4 = ((Boolean) map.get("isStopApp")).booleanValue();
                                                        if (map.containsKey("quitModel") && zBooleanValue4) {
                                                            c1387a2.f567j.setQuitModel(((Integer) map.get("quitModel")).intValue());
                                                        }
                                                        z2 = zBooleanValue4;
                                                    } else {
                                                        c1387a2 = null;
                                                    }
                                                    if (SDK.isUniMPSDK() && !z2) {
                                                        if (c1387a2 == null) {
                                                            return null;
                                                        }
                                                        c1387a2.getActivity().moveTaskToBack(true);
                                                        return null;
                                                    }
                                                    if (c1387a2 != null) {
                                                        c1387a2.f567j.setStatus((byte) 2);
                                                        c1387a2.f565h = false;
                                                    }
                                                    processEvent(IMgr.MgrType.AppMgr, 10, obj);
                                                    obj2 = null;
                                                    break;
                                                case 21:
                                                    break;
                                                case 22:
                                                    if (obj != null) {
                                                        C1388b c1388b5 = (C1388b) obj;
                                                        if (c1388b5.f635k.m940d().contains(c1388b5) && !c1388b5.obtainWebView().isUniService()) {
                                                            Logger.m894d(Logger.VIEW_VISIBLE_TAG, "setUnParent " + c1388b5);
                                                            c1388b5.onPopFromStack(c1388b5.m981g());
                                                            c1388b5.f635k.removeFrameItem(c1388b5);
                                                            c1388b5.f635k.m940d().remove(c1388b5);
                                                        }
                                                        c1388b5.inStack = false;
                                                        c1388b5.f632h = false;
                                                    }
                                                    obj2 = null;
                                                    break;
                                                case 23:
                                                    C1388b c1388b6 = obj instanceof C1388b ? (C1388b) obj : null;
                                                    if (c1388b6 == null) {
                                                        return null;
                                                    }
                                                    Logger.m894d(Logger.ANIMATION_TAG, "hideWindow" + c1388b6);
                                                    c1388b6.m968a(C1388b.f620A);
                                                    c1388b6.f635k.m923a(c1388b6.obtainWebView().obtainWindowView(), new f(c1388b6));
                                                    obj2 = null;
                                                    break;
                                                case 24:
                                                    C1388b c1388b7 = obj instanceof C1388b ? (C1388b) obj : null;
                                                    if (c1388b7 == null) {
                                                        return null;
                                                    }
                                                    Logger.m894d(Logger.ANIMATION_TAG, "hideShowWindow" + c1388b7);
                                                    c1388b7.m968a(C1388b.f624z);
                                                    c1388b7.f635k.m923a(c1388b7.obtainWebView().obtainWindowView(), new e(c1388b7));
                                                    obj2 = null;
                                                    break;
                                                case 25:
                                                    C1387a c1387a6 = (C1387a) ((IApp) obj).obtainWebAppRootView();
                                                    c1387a6.dispose();
                                                    this.f789a.remove(c1387a6.f566i);
                                                    obj2 = null;
                                                    break;
                                                case 26:
                                                    C1387a c1387a7 = (C1387a) obj;
                                                    if (c1387a7 != null) {
                                                        c1387a7.m953k();
                                                        c1387a7.m954l();
                                                    }
                                                    obj2 = null;
                                                    break;
                                                case 27:
                                                    ArrayList arrayList = (ArrayList) obj;
                                                    if (arrayList != null) {
                                                        C1387a c1387a8 = null;
                                                        IApp iAppObtainApp = null;
                                                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                                                            C1388b c1388b8 = (C1388b) arrayList.get(size);
                                                            if (c1388b8 != null) {
                                                                if (c1387a8 == null) {
                                                                    c1387a8 = c1388b8.f635k;
                                                                }
                                                                if (iAppObtainApp == null) {
                                                                    iAppObtainApp = c1388b8.obtainApp();
                                                                }
                                                                if (c1388b8.f635k.m940d().contains(c1388b8) && ((c1388b8.checkITypeofAble() || !c1388b8.f625a) && !c1388b8.obtainWebView().isUniService())) {
                                                                    if (BaseInfo.isUniAppAppid(c1388b8.obtainApp()) && c1388b8.obtainWebView() != null) {
                                                                        c1388b8.obtainWebView().setIWebViewFocusable(false);
                                                                    }
                                                                    c1388b8.onPopFromStack(c1388b8.m981g());
                                                                    Logger.m894d(Logger.AUTO_POP_PUSH_TAG, "auto_pop " + c1388b8);
                                                                    Logger.m894d(Logger.ANIMATION_TAG, "auto_pop " + c1388b8);
                                                                    c1388b8.f635k.removeFrameItem(c1388b8);
                                                                    c1388b8.f635k.m940d().remove(c1388b8);
                                                                    c1388b8.f633i = false;
                                                                    c1388b8.f632h = true;
                                                                    c1388b8.inStack = false;
                                                                }
                                                            }
                                                        }
                                                        if (c1387a8 != null && iAppObtainApp != null && BaseInfo.isUniAppAppid(iAppObtainApp)) {
                                                            int size2 = c1387a8.m940d().size();
                                                            int i4 = 1;
                                                            for (int i5 = size2 - 1; i5 >= 0; i5--) {
                                                                C1388b c1388b9 = (C1388b) c1387a8.m940d().get(i5);
                                                                if (c1388b9 != null && c1388b9.obtainWebView() != null && c1388b9.obtainMainView() != null) {
                                                                    if (i5 != size2 - i4) {
                                                                        c1388b9.obtainWebView().setIWebViewFocusable(false);
                                                                    } else if (c1388b9.obtainMainView().getVisibility() != 0 || c1388b9.m975c() == C1388b.f620A || c1388b9.m975c() == C1388b.f621B) {
                                                                        c1388b9.obtainWebView().setIWebViewFocusable(false);
                                                                        i4++;
                                                                    } else {
                                                                        c1388b9.obtainWebView().setIWebViewFocusable(true);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    obj2 = null;
                                                    break;
                                                case 28:
                                                    if (obj != null) {
                                                        ArrayList arrayList2 = (ArrayList) obj;
                                                        if (arrayList2.size() > 0) {
                                                            C1387a c1387a9 = null;
                                                            IApp iAppObtainApp2 = null;
                                                            boolean z3 = false;
                                                            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                                                                C1388b c1388b10 = (C1388b) arrayList2.get(size3);
                                                                if (c1388b10 != null) {
                                                                    if (c1387a9 == null) {
                                                                        c1387a9 = c1388b10.f635k;
                                                                    }
                                                                    if (iAppObtainApp2 == null) {
                                                                        iAppObtainApp2 = c1388b10.obtainApp();
                                                                    }
                                                                    if (!c1387a9.m940d().contains(c1388b10)) {
                                                                        c1388b10.onPushToStack(true);
                                                                        Logger.m894d(Logger.AUTO_POP_PUSH_TAG, "auto_push " + c1388b10);
                                                                        Logger.m894d(Logger.ANIMATION_TAG, "auto_push " + c1388b10);
                                                                        z3 |= c1388b10.f631g;
                                                                        c1388b10.f631g = false;
                                                                        c1388b10.f635k.m942e(c1388b10);
                                                                    }
                                                                    c1388b10.f633i = true;
                                                                    c1388b10.f632h = false;
                                                                    c1388b10.inStack = true;
                                                                }
                                                            }
                                                            if (z3) {
                                                                ((C1388b) arrayList2.get(0)).f635k.resize();
                                                            }
                                                        }
                                                    }
                                                    obj2 = null;
                                                    break;
                                                case 29:
                                                    m1191d((C1388b) obj);
                                                    obj2 = null;
                                                    break;
                                                case 30:
                                                    m1188b((C1388b) obj);
                                                    obj2 = null;
                                                    break;
                                                case 31:
                                                    IFrameView iFrameView2 = (IFrameView) obj;
                                                    View viewObtainMainView = iFrameView2.obtainMainView();
                                                    IActivityHandler iActivityHandler = DCloudAdapterUtil.getIActivityHandler(iFrameView2.obtainApp().getActivity());
                                                    if (iActivityHandler != null) {
                                                        iActivityHandler.setWebViewIntoPreloadView(viewObtainMainView);
                                                    }
                                                    obj2 = null;
                                                    break;
                                                case 32:
                                                    if (obj instanceof IApp) {
                                                        IApp iApp3 = (IApp) obj;
                                                        activity = iApp3.getActivity();
                                                        strObtainAppId = iApp3.obtainAppId();
                                                    } else if (obj instanceof Object[]) {
                                                        Object[] objArr8 = (Object[]) obj;
                                                        activity = (Activity) objArr8[0];
                                                        strObtainAppId = (String) objArr8[1];
                                                    } else {
                                                        strObtainAppId = null;
                                                        activity = null;
                                                    }
                                                    Boolean bool = Boolean.FALSE;
                                                    for (String str5 : this.f789a.keySet()) {
                                                        if (!PdrUtil.isEquals(str5, strObtainAppId) && activity == ((C1387a) this.f789a.get(str5)).getActivity()) {
                                                            return Boolean.TRUE;
                                                        }
                                                    }
                                                    return bool;
                                                default:
                                                    switch (i2) {
                                                        case 41:
                                                            obj2 = null;
                                                            m1177b(i2, obj);
                                                            break;
                                                        case 42:
                                                            C1388b c1388b11 = (C1388b) obj;
                                                            C1387a c1387a10 = c1388b11.f635k;
                                                            if (c1388b11 == c1387a10.f561d) {
                                                                obj2 = null;
                                                                c1387a10.f561d = null;
                                                                break;
                                                            } else {
                                                                obj2 = null;
                                                                break;
                                                            }
                                                        case 43:
                                                            return ((C1387a) ((IApp) obj).obtainWebAppRootView()).f561d;
                                                        case 44:
                                                            return ((C1387a) this.f789a.get(((IApp) obj).obtainAppId())).m948h();
                                                        case 45:
                                                            Object[] objArr9 = (Object[]) obj;
                                                            C1388b c1388b12 = (C1388b) objArr9[0];
                                                            C1388b c1388b13 = (C1388b) objArr9[1];
                                                            if (BaseInfo.isUniAppAppid(c1388b12.obtainApp())) {
                                                                c1388b12.obtainWebView().setIWebViewFocusable(true);
                                                                c1388b13.obtainWebView().setIWebViewFocusable(true);
                                                            }
                                                            c1388b12.lastShowTime = c1388b13.lastShowTime - 1;
                                                            Stack stackM940d = c1388b12.f635k.m940d();
                                                            ArrayList arrayListM939c = c1388b12.f635k.m939c();
                                                            stackM940d.remove(c1388b12);
                                                            arrayListM939c.remove(c1388b12);
                                                            arrayListM939c.add(arrayListM939c.indexOf(c1388b13), c1388b12);
                                                            c1388b12.f635k.m923a(c1388b12.obtainWebView().obtainWindowView(), new h(c1388b12));
                                                            obj2 = null;
                                                            break;
                                                        case 46:
                                                            C1387a c1387a11 = (C1387a) this.f789a.get(String.valueOf(obj));
                                                            if (c1387a11 != null) {
                                                                return c1387a11.m943e();
                                                            }
                                                            obj2 = null;
                                                            break;
                                                        case 47:
                                                            C1387a c1387a12 = (C1387a) this.f789a.get(String.valueOf(obj));
                                                            if (c1387a12 != null) {
                                                                return c1387a12.m944f();
                                                            }
                                                            obj2 = null;
                                                            break;
                                                        case 48:
                                                            if (obj instanceof IApp) {
                                                                C1387a c1387a13 = (C1387a) ((IApp) obj).obtainWebAppRootView();
                                                                C1388b c1388bM943e = m1173a((IApp) obj) ? c1387a13.m943e() : c1387a13.m922a(5);
                                                                JSONObject jSONObjectObtainThridInfo = ((IApp) obj).obtainThridInfo(IApp.ConfigProperty.ThridInfo.DirectPageJsonData);
                                                                JSONArray jSONArray = new JSONArray();
                                                                jSONArray.put("NWindow");
                                                                jSONArray.put("setStyle");
                                                                JSONArray jSONArray2 = new JSONArray();
                                                                jSONArray2.put(c1388bM943e.hashCode());
                                                                JSONArray jSONArray3 = new JSONArray();
                                                                jSONArray3.put(jSONObjectObtainThridInfo);
                                                                jSONArray2.put(jSONArray3);
                                                                jSONArray.put(jSONArray2);
                                                                processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{c1388bM943e.obtainWebView(), "UI", "execMethod", jSONArray});
                                                            }
                                                            obj2 = null;
                                                            break;
                                                        case 49:
                                                            if (obj instanceof IApp) {
                                                                C1387a c1387a14 = (C1387a) ((IApp) obj).obtainWebAppRootView();
                                                                C1388b c1388bM943e2 = c1387a14.m943e();
                                                                if (c1388bM943e2 != null && c1388bM943e2.obtainWebView() != null) {
                                                                    ((AdaWebview) c1388bM943e2.obtainWebView()).checkInjectSitemap();
                                                                }
                                                                C1388b c1388bM944f = c1387a14.m944f();
                                                                if (c1388bM944f != null && c1388bM944f.obtainWebView() != null) {
                                                                    ((AdaWebview) c1388bM944f.obtainWebView()).checkInjectSitemap();
                                                                }
                                                            }
                                                            obj2 = null;
                                                            break;
                                                        case 50:
                                                            if ((obj instanceof IApp) && (c1387a3 = (C1387a) ((IApp) obj).obtainWebAppRootView()) != null) {
                                                                C1388b c1388bM943e3 = c1387a3.m943e();
                                                                if (c1388bM943e3 != null && m1173a((IApp) obj) && c1388bM943e3.obtainWebView() != null) {
                                                                    ((AdaWebview) c1388bM943e3.obtainWebView()).checkPreLoadJsContent();
                                                                }
                                                                C1388b c1388bM922a = c1387a3.m922a(5);
                                                                if (c1388bM922a != null && c1388bM922a.obtainWebView() != null) {
                                                                    ((AdaWebview) c1388bM922a.obtainWebView()).checkPreLoadJsContent();
                                                                }
                                                            }
                                                            obj2 = null;
                                                            break;
                                                        default:
                                                            obj2 = null;
                                                            switch (i2) {
                                                                case IMgr.WindowEvent.WINDOW_ANIMATION_END /* 70 */:
                                                                    m1189c();
                                                                    break;
                                                                case IMgr.WindowEvent.ADD_ANIMATION_CALLBACK /* 71 */:
                                                                    m1185a((m) obj);
                                                                    break;
                                                                case IMgr.WindowEvent.WINDOW_CRATE_TITLENVIEW /* 72 */:
                                                                    Object[] objArr10 = (Object[]) obj;
                                                                    C1388b c1388b14 = (C1388b) objArr10[0];
                                                                    m1168a(c1388b14, c1388b14.obtainApp().obtainStatusBarMgr().isImmersive, (JSONObject) objArr10[1], (String) objArr10[2]);
                                                                    break;
                                                                case IMgr.WindowEvent.WINDOW_APPEND_TITLENVIEW /* 73 */:
                                                                    Object[] objArr11 = (Object[]) obj;
                                                                    m1166a((C1388b) objArr11[0], (C1388b) objArr11[1]);
                                                                    break;
                                                                case IMgr.WindowEvent.WINDOW_BACKGROUND_SET_WEBPARENT /* 74 */:
                                                                    m1167a((C1388b) ((Object[]) obj)[0], true);
                                                                    break;
                                                                case IMgr.WindowEvent.WINDOW_UPDATE_BACKGROUND /* 75 */:
                                                                    C1388b c1388b15 = (C1388b) ((Object[]) obj)[0];
                                                                    ViewOptions viewOptionsObtainFrameOptions = c1388b15.obtainWebviewParent().obtainFrameOptions();
                                                                    if (!viewOptionsObtainFrameOptions.hasBackground() || c1388b15.obtainFrameOptions().isTabHasBg()) {
                                                                        viewOptionsObtainFrameOptions = c1388b15.obtainFrameOptions();
                                                                    }
                                                                    c1388b15.m973b(viewOptionsObtainFrameOptions, c1388b15, c1388b15.obtainWebviewParent(), (AdaFrameItem) c1388b15.obtainWebView());
                                                                    break;
                                                                case IMgr.WindowEvent.CHECK_RESTART_TOP_WEBVIEW /* 76 */:
                                                                    IApp iApp4 = (IApp) obj;
                                                                    C1388b c1388bM948h3 = ((C1387a) this.f789a.get(iApp4.obtainAppId())).m948h();
                                                                    if (c1388bM948h3 != null && (c1388bM948h3 instanceof C1389c)) {
                                                                        c1388bM948h3 = ((C1389c) c1388bM948h3).m999u();
                                                                    }
                                                                    if (c1388bM948h3 != null && c1388bM948h3.obtainFrameOptions().mDebugRefresh != null) {
                                                                        iApp4.setConfigProperty(AbsoluteConst.JSON_KEY_DEBUG_REFRESH, c1388bM948h3.obtainFrameOptions().mDebugRefresh.toString());
                                                                        iApp4.setConfigProperty(IApp.ConfigProperty.UNI_RESTART_TO_DIRECT, String.valueOf(true));
                                                                        break;
                                                                    } else {
                                                                        iApp4.setConfigProperty(IApp.ConfigProperty.UNI_RESTART_TO_DIRECT, String.valueOf(false));
                                                                        break;
                                                                    }
                                                                    break;
                                                                case IMgr.WindowEvent.TITLE_BAR_MENU_ITEM_CLICK /* 77 */:
                                                                    if (obj != null) {
                                                                        Object[] objArr12 = (Object[]) obj;
                                                                        IWebview iWebview = (IWebview) objArr12[0];
                                                                        Bundle bundle = (Bundle) objArr12[1];
                                                                        if (iWebview.getActivity() instanceof IActivityHandler) {
                                                                            ((IActivityHandler) iWebview.getActivity()).callBack("TITLE_BAR_MENU_CLICK", bundle);
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                                case IMgr.WindowEvent.OBTAIN_MP_TOP_PAGE_URL /* 78 */:
                                                                    if (obj != null) {
                                                                        C1388b c1388bM948h4 = ((C1387a) this.f789a.get((String) obj)).m948h();
                                                                        if (c1388bM948h4 != null && (c1388bM948h4 instanceof C1389c)) {
                                                                            c1388bM948h4 = ((C1389c) c1388bM948h4).m999u();
                                                                        }
                                                                        if (c1388bM948h4 != null && c1388bM948h4.obtainFrameOptions().mUniPageUrl != null && (jSONObject = c1388bM948h4.obtainFrameOptions().mUniPageUrl) != null) {
                                                                            String string = jSONObject.getString(AbsoluteConst.XML_PATH);
                                                                            if (jSONObject.has("query")) {
                                                                                String string2 = jSONObject.getString("query");
                                                                                if (!TextUtils.isEmpty(string2)) {
                                                                                    return ((Object) string) + Operators.CONDITION_IF_STRING + string2;
                                                                                }
                                                                            }
                                                                            return string;
                                                                        }
                                                                    }
                                                                    break;
                                                                case 79:
                                                                    if (obj != null) {
                                                                        Bundle bundle2 = (Bundle) obj;
                                                                        String string3 = bundle2.getString("appid");
                                                                        C1387a c1387a15 = (C1387a) this.f789a.get(string3);
                                                                        if (c1387a15 != null && (c1388bM948h2 = c1387a15.m948h()) != null && (objProcessEvent = processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{c1388bM948h2.obtainApp(), AbsoluteConst.F_UI, "findWebview", new String[]{string3, "__uniapp__service"}})) != null && (objProcessEvent instanceof AdaUniWebView)) {
                                                                            HashMap map2 = new HashMap();
                                                                            if (bundle2.getString("dataType").equals("JSON")) {
                                                                                map2.put("data", JSON.parse(bundle2.getString("data")));
                                                                            } else {
                                                                                map2.put("data", bundle2.getString("data"));
                                                                            }
                                                                            map2.put("event", bundle2.getString("event"));
                                                                            ((AdaUniWebView) objProcessEvent).fireEvent(new EventActionInfo("uniMPNativeEvent", map2));
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                                case 80:
                                                                    Object[] objArr13 = (Object[]) obj;
                                                                    IWebview iWebview2 = (IWebview) objArr13[0];
                                                                    Bundle bundle3 = (Bundle) objArr13[1];
                                                                    if (iWebview2.getActivity() instanceof IActivityHandler) {
                                                                        ((IActivityHandler) iWebview2.getActivity()).callBack(SDK.UNIMP_CAPSULE_BUTTON_CLICK, bundle3);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case IMgr.WindowEvent.OBTAIN_APP_TOP_PAGE_DIRECT /* 81 */:
                                                                    C1388b c1388bM948h5 = ((C1387a) this.f789a.get(((IApp) obj).obtainAppId())).m948h();
                                                                    if (c1388bM948h5 != null && (c1388bM948h5 instanceof C1389c)) {
                                                                        c1388bM948h5 = ((C1389c) c1388bM948h5).m999u();
                                                                    }
                                                                    String string4 = (c1388bM948h5 == null || c1388bM948h5.obtainFrameOptions().mDebugRefresh == null) ? null : c1388bM948h5.obtainFrameOptions().mDebugRefresh.toString();
                                                                    if (string4 != null || c1388bM948h5 == null || c1388bM948h5.obtainFrameOptions().mUniPageUrl == null) {
                                                                        return string4;
                                                                    }
                                                                    JSONObject jSONObject2 = c1388bM948h5.obtainFrameOptions().mUniPageUrl;
                                                                    JSONObject jSONObject3 = new JSONObject();
                                                                    jSONObject3.put("arguments", jSONObject2.toString());
                                                                    return jSONObject3.toString();
                                                            }
                                                    }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            Logger.m904w("WindowMgr.processEvent", th);
                                            return str;
                                        }
                                }
                        }
                    } else {
                        obj2 = null;
                        Object[] objArr14 = (Object[]) obj;
                        Object obj8 = objArr14[0];
                        m1181a((IApp) obj8, m1175b((IApp) obj8).f636l, (JSONObject) objArr14[1]);
                    }
                    return obj2;
                } catch (Throwable th2) {
                    th = th2;
                    str = str2;
                    Logger.m904w("WindowMgr.processEvent", th);
                    return str;
                }
            } catch (Throwable th3) {
                th = th3;
                str = null;
            }
        } catch (Throwable th4) {
            th = th4;
            str2 = null;
        }
    }

    /* renamed from: a */
    public synchronized void m1185a(m mVar) {
        if (this.f790b.contains(mVar)) {
            return;
        }
        this.f790b.add(mVar);
    }

    /* renamed from: a */
    void m1179a(ViewGroup viewGroup, IApp iApp, IWebview iWebview, ViewGroup.LayoutParams layoutParams) {
        m1186a(iApp, iApp.obtainAppId());
        C1387a c1387a = (C1387a) this.f789a.get(iApp.obtainAppId());
        C1388b c1388b = (C1388b) iWebview.obtainFrameView();
        c1388b.f635k = c1387a;
        View viewObtainMainView = c1388b.obtainMainView();
        if (viewObtainMainView.getParent() != null) {
            ((ViewGroup) viewObtainMainView.getParent()).removeView(viewObtainMainView);
        }
        viewGroup.addView(viewObtainMainView, layoutParams);
    }

    /* renamed from: c */
    public void m1190c(C1388b c1388b) {
        c1388b.m968a(C1388b.f620A);
        c1388b.m990p();
        c1388b.f635k.m936b(c1388b);
        if (c1388b.m979e()) {
            processEvent(IMgr.MgrType.WindowMgr, 28, c1388b.f626b);
            c1388b.f626b = null;
        }
        c1388b.makeViewOptions_animate();
        c1388b.m986l();
        c1388b.m985k();
    }

    /* renamed from: a */
    synchronized boolean m1186a(IApp iApp, String str) {
        Logger.m897e("streamsdk", "come into createAppRootView pAppid===" + str);
        C1387a c1387a = (C1387a) this.f789a.get(str);
        if (c1387a != null && c1387a.f565h) {
            return false;
        }
        if (c1387a != null && !c1387a.f565h) {
            this.f789a.remove(str);
        }
        Logger.m897e("streamsdk", "come into createAppRootView and new le rootview  pAppid===" + str);
        Logger.m894d(Logger.MAIN_TAG, "create " + str + " AppRootView");
        C1387a c1387a2 = new C1387a(iApp.getActivity(), iApp, null);
        c1387a2.onAppStart(iApp);
        c1387a2.obtainFrameOptions().setParentViewRect(iApp.getAppViewRect());
        c1387a2.obtainFrameOptions().updateViewData(JSONUtil.createJSONObject("{}"), iApp.getInt(0), iApp.getInt(1));
        this.f789a.put(str, c1387a2);
        iApp.obtainAppId();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01af  */
    /* JADX WARN: Type inference failed for: r14v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r25v0, types: [io.dcloud.common.core.ui.l] */
    /* JADX WARN: Type inference failed for: r5v11, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v22, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r9v8, types: [android.graphics.Paint] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1161a(int i2, Object obj) throws JSONException, NumberFormatException {
        ?? IsEmpty;
        String str;
        C1387a c1387a;
        String str2;
        char c2;
        ?? r20;
        String str3;
        C1389c c1389cM1176b;
        C1388b c1388b;
        String strObtainConfigProperty;
        String str4;
        JSONObject jSONObject;
        String str5;
        ?? jSONObject2;
        String strOptString;
        ?? r14;
        ?? r5;
        C1387a c1387a2;
        boolean z;
        Object[] objArr;
        int i3;
        IWebview iWebviewObtainWebView;
        boolean z2;
        String str6;
        String strConvert2AbsFullPath;
        String strConvert2AbsFullPath2;
        C1387a c1387a3;
        JSONObject jSONObjectCreateJSONObject;
        Logger.m897e("StreamSDK", "come into activeAppRootView");
        if (obj instanceof Object[]) {
            Object[] objArr2 = (Object[]) obj;
            JSONObject jSONObject3 = null;
            IApp iApp = (IApp) objArr2[0];
            if (!BaseInfo.isWap2AppAppid(null) || AbstractC1802d4.m1869c()) {
                boolean zBooleanValue = objArr2.length >= 3 ? ((Boolean) objArr2[2]).booleanValue() : false;
                String str7 = objArr2.length >= 4 ? (String) objArr2[3] : "default";
                String strValueOf = String.valueOf(objArr2[1]);
                String strObtainAppId = iApp.obtainAppId();
                C1387a c1387a4 = (C1387a) this.f789a.get(strObtainAppId);
                if (10 == i2) {
                    Logger.m901i("winmgr", "RESTART_APP_ROOT_VIEW");
                    c1387a4.m924a();
                    c1387a4.m952j();
                    c1387a4.onAppStart(iApp);
                    m1165a(c1387a4);
                }
                String stringExtra = iApp.obtainWebAppIntent().getStringExtra(IntentConst.FROM_STREAM_OPEN_STYLE);
                try {
                    IsEmpty = TextUtils.isEmpty(stringExtra);
                    try {
                        try {
                            if (IsEmpty == 0) {
                                IsEmpty = 0;
                                jSONObject3 = new JSONObject(stringExtra);
                                iApp.obtainWebAppIntent().removeExtra(IntentConst.FROM_STREAM_OPEN_STYLE);
                            } else {
                                IsEmpty = 0;
                                IsEmpty = 0;
                                jSONObject3 = iApp.obtainThridInfo(IApp.ConfigProperty.ThridInfo.LaunchWebviewJsonData);
                                if (jSONObject3 == null) {
                                    if (m1173a(iApp)) {
                                        jSONObjectCreateJSONObject = iApp.obtainThridInfo(IApp.ConfigProperty.ThridInfo.DirectPageJsonData);
                                    } else {
                                        jSONObjectCreateJSONObject = JSONUtil.createJSONObject("{}");
                                    }
                                    jSONObject3 = jSONObjectCreateJSONObject;
                                }
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            e.printStackTrace();
                            if (PdrUtil.isEmpty(BaseInfo.sDefWebViewUserAgent)) {
                            }
                            if (BaseInfo.isUniAppAppid(iApp)) {
                                str = AbsoluteConst.XML_PATH;
                                c1387a = c1387a4;
                                str2 = null;
                                c2 = 3;
                                r20 = 1;
                                str3 = strObtainAppId;
                            }
                            m1162a(iApp, (ViewGroup) c1387a.obtainMainView());
                            c1389cM1176b = m1176b(iApp, c1387a);
                            c1388b = c1387a.f563f;
                            boolean zBooleanValue2 = Boolean.valueOf(iApp.obtainConfigProperty(IApp.ConfigProperty.UNI_RESTART_TO_DIRECT)).booleanValue();
                            strObtainConfigProperty = iApp.obtainConfigProperty(AbsoluteConst.JSON_KEY_DEBUG_REFRESH);
                            if (BaseInfo.SyncDebug) {
                                str4 = strObtainConfigProperty;
                            }
                            if (TextUtils.isEmpty(str4)) {
                            }
                            if (c1388b != null) {
                            }
                            String str8 = str3;
                            IWebview iWebview = iWebviewObtainWebView;
                            C1388b c1388b2 = c1388b;
                            if (c1389cM1176b != null) {
                            }
                            if (!m1173a(iApp)) {
                            }
                            m1187b(iApp, iWebview);
                            if (c1387a3.f562e == null) {
                            }
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        jSONObject3 = null;
                        e.printStackTrace();
                        if (PdrUtil.isEmpty(BaseInfo.sDefWebViewUserAgent)) {
                        }
                        if (BaseInfo.isUniAppAppid(iApp)) {
                        }
                        m1162a(iApp, (ViewGroup) c1387a.obtainMainView());
                        c1389cM1176b = m1176b(iApp, c1387a);
                        c1388b = c1387a.f563f;
                        boolean zBooleanValue22 = Boolean.valueOf(iApp.obtainConfigProperty(IApp.ConfigProperty.UNI_RESTART_TO_DIRECT)).booleanValue();
                        strObtainConfigProperty = iApp.obtainConfigProperty(AbsoluteConst.JSON_KEY_DEBUG_REFRESH);
                        if (BaseInfo.SyncDebug) {
                        }
                        if (TextUtils.isEmpty(str4)) {
                        }
                        if (c1388b != null) {
                        }
                        String str82 = str3;
                        IWebview iWebview2 = iWebviewObtainWebView;
                        C1388b c1388b22 = c1388b;
                        if (c1389cM1176b != null) {
                        }
                        if (!m1173a(iApp)) {
                        }
                        m1187b(iApp, iWebview2);
                        if (c1387a3.f562e == null) {
                        }
                    }
                } catch (JSONException e4) {
                    e = e4;
                    IsEmpty = 0;
                }
                if (PdrUtil.isEmpty(BaseInfo.sDefWebViewUserAgent)) {
                    BaseInfo.sDefWebViewUserAgent = WebViewFactory.getDefWebViewUA(iApp.getActivity());
                }
                if (BaseInfo.isUniAppAppid(iApp) && BaseInfo.isWeexUniJs(iApp) && !Boolean.valueOf(iApp.obtainConfigProperty(AbsoluteConst.UNIAPP_WEEX_JS_SERVICE)).booleanValue()) {
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put(AbsoluteConst.XML_PATH, "_www/app-service.js");
                    } catch (JSONException e5) {
                        e5.printStackTrace();
                    }
                    c1387a = c1387a4;
                    str2 = null;
                    str3 = strObtainAppId;
                    str = AbsoluteConst.XML_PATH;
                    c2 = 3;
                    r20 = 1;
                    m1182a(iApp, c1387a, "__uniapp__service", "__uniapp__service", jSONObject4);
                } else {
                    str = AbsoluteConst.XML_PATH;
                    c1387a = c1387a4;
                    str2 = null;
                    c2 = 3;
                    r20 = 1;
                    str3 = strObtainAppId;
                }
                m1162a(iApp, (ViewGroup) c1387a.obtainMainView());
                c1389cM1176b = m1176b(iApp, c1387a);
                c1388b = c1387a.f563f;
                boolean zBooleanValue222 = Boolean.valueOf(iApp.obtainConfigProperty(IApp.ConfigProperty.UNI_RESTART_TO_DIRECT)).booleanValue();
                strObtainConfigProperty = iApp.obtainConfigProperty(AbsoluteConst.JSON_KEY_DEBUG_REFRESH);
                if (!BaseInfo.SyncDebug || PdrUtil.isEmpty(DCloudBaseActivity.loadDexDirectInfo)) {
                    str4 = strObtainConfigProperty;
                } else {
                    String str9 = DCloudBaseActivity.loadDexDirectInfo;
                    DCloudBaseActivity.loadDexDirectInfo = str2;
                    iApp.setConfigProperty(AbsoluteConst.JSON_KEY_DEBUG_REFRESH, str9);
                    iApp.setConfigProperty(IApp.ConfigProperty.UNI_RESTART_TO_DIRECT, String.valueOf((boolean) r20));
                    str4 = str9;
                    zBooleanValue222 = true;
                }
                if (TextUtils.isEmpty(str4)) {
                    String str10 = str2;
                    strOptString = str10;
                    r14 = strOptString;
                    r5 = str10;
                } else {
                    try {
                        jSONObject = new JSONObject(str4);
                        try {
                            try {
                                jSONObject2 = jSONObject.getJSONObject("arguments");
                            } catch (JSONException unused) {
                                str5 = str2;
                                strOptString = str2;
                                r5 = str5;
                                r14 = jSONObject;
                                if (c1388b != null) {
                                    c1387a2 = c1387a;
                                    if (zBooleanValue222) {
                                    }
                                    objArr = objArr2;
                                    IMgr.MgrType mgrType = IMgr.MgrType.WindowMgr;
                                    Object[] objArr3 = new Object[2];
                                    objArr3[IsEmpty] = objArr[r20];
                                    objArr3[r20] = jSONObject3;
                                    Object[] objArr4 = new Object[4];
                                    objArr4[IsEmpty] = 2;
                                    objArr4[r20] = iApp;
                                    objArr4[2] = objArr3;
                                    objArr4[c2] = c1387a2;
                                    c1388b = (C1388b) processEvent(mgrType, 3, objArr4);
                                    if (c1388b.obtainWebView().isUniWebView()) {
                                    }
                                    iWebviewObtainWebView = c1388b.obtainWebView();
                                    if (!zBooleanValue) {
                                    }
                                    if (jSONObject3.has("id")) {
                                    }
                                    iWebviewObtainWebView.setWebViewCacheMode(str7);
                                    c1388b.obtainFrameOptions().name = str3;
                                    c1388b.obtainFrameOptions().mUseHardwave = zBooleanValue;
                                    if (BaseInfo.isWap2AppAppid(str3)) {
                                    }
                                    z2 = true;
                                }
                                String str822 = str3;
                                IWebview iWebview22 = iWebviewObtainWebView;
                                C1388b c1388b222 = c1388b;
                                if (c1389cM1176b != null) {
                                }
                                c1387a3 = !m1173a(iApp) ? c1387a2 : c1387a2;
                                m1187b(iApp, iWebview22);
                                if (c1387a3.f562e == null) {
                                }
                            }
                        } catch (JSONException unused2) {
                            jSONObject2 = new JSONObject(jSONObject.getString("arguments"));
                        }
                    } catch (JSONException unused3) {
                    }
                    try {
                        strOptString = jSONObject2.optString(str);
                        r5 = jSONObject2;
                        r14 = jSONObject;
                    } catch (JSONException unused4) {
                        str5 = jSONObject2;
                        strOptString = str2;
                        r5 = str5;
                        r14 = jSONObject;
                        if (c1388b != null) {
                        }
                        String str8222 = str3;
                        IWebview iWebview222 = iWebviewObtainWebView;
                        C1388b c1388b2222 = c1388b;
                        if (c1389cM1176b != null) {
                        }
                        if (!m1173a(iApp)) {
                        }
                        m1187b(iApp, iWebview222);
                        if (c1387a3.f562e == null) {
                        }
                    }
                }
                if (c1388b != null && m1173a(iApp)) {
                    iWebviewObtainWebView = c1388b.obtainWebView();
                    c1387a2 = c1387a;
                    z = zBooleanValue222;
                    objArr = objArr2;
                    z2 = false;
                } else {
                    c1387a2 = c1387a;
                    if (zBooleanValue222) {
                        z = zBooleanValue222;
                    } else {
                        jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("id", "1");
                            z = zBooleanValue222;
                            try {
                                jSONObject3.put(AbsoluteConst.JSON_KEY_RENDER, "always");
                            } catch (JSONException e6) {
                                e = e6;
                                objArr = objArr2;
                                e.printStackTrace();
                                IMgr.MgrType mgrType2 = IMgr.MgrType.WindowMgr;
                                Object[] objArr32 = new Object[2];
                                objArr32[IsEmpty] = objArr[r20];
                                objArr32[r20] = jSONObject3;
                                Object[] objArr42 = new Object[4];
                                objArr42[IsEmpty] = 2;
                                objArr42[r20] = iApp;
                                objArr42[2] = objArr32;
                                objArr42[c2] = c1387a2;
                                c1388b = (C1388b) processEvent(mgrType2, 3, objArr42);
                                if (c1388b.obtainWebView().isUniWebView()) {
                                }
                                iWebviewObtainWebView = c1388b.obtainWebView();
                                if (!zBooleanValue) {
                                }
                                if (jSONObject3.has("id")) {
                                }
                                iWebviewObtainWebView.setWebViewCacheMode(str7);
                                c1388b.obtainFrameOptions().name = str3;
                                c1388b.obtainFrameOptions().mUseHardwave = zBooleanValue;
                                if (BaseInfo.isWap2AppAppid(str3)) {
                                }
                                z2 = true;
                                String str82222 = str3;
                                IWebview iWebview2222 = iWebviewObtainWebView;
                                C1388b c1388b22222 = c1388b;
                                if (c1389cM1176b != null) {
                                }
                                if (!m1173a(iApp)) {
                                }
                                m1187b(iApp, iWebview2222);
                                if (c1387a3.f562e == null) {
                                }
                            }
                        } catch (JSONException e7) {
                            e = e7;
                            z = zBooleanValue222;
                        }
                        if (!TextUtils.isEmpty(strOptString)) {
                            String str11 = BaseInfo.sCacheFsAppsPath + str3 + DeviceInfo.sSeparatorChar + BaseInfo.REAL_PRIVATE_WWW_DIR + strOptString + ".js";
                            if (new File(str11).exists()) {
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put(str, str11);
                                if (r14 == 0 || r5 == 0) {
                                    objArr = objArr2;
                                } else {
                                    objArr = objArr2;
                                    try {
                                        String strOptString2 = r5.optString("query");
                                        if (!TextUtils.isEmpty(strOptString2)) {
                                            jSONObject5.put(str, str11 + Operators.CONDITION_IF_STRING + strOptString2);
                                        }
                                    } catch (JSONException e8) {
                                        e = e8;
                                        e.printStackTrace();
                                        IMgr.MgrType mgrType22 = IMgr.MgrType.WindowMgr;
                                        Object[] objArr322 = new Object[2];
                                        objArr322[IsEmpty] = objArr[r20];
                                        objArr322[r20] = jSONObject3;
                                        Object[] objArr422 = new Object[4];
                                        objArr422[IsEmpty] = 2;
                                        objArr422[r20] = iApp;
                                        objArr422[2] = objArr322;
                                        objArr422[c2] = c1387a2;
                                        c1388b = (C1388b) processEvent(mgrType22, 3, objArr422);
                                        if (c1388b.obtainWebView().isUniWebView()) {
                                        }
                                        iWebviewObtainWebView = c1388b.obtainWebView();
                                        if (!zBooleanValue) {
                                        }
                                        if (jSONObject3.has("id")) {
                                        }
                                        iWebviewObtainWebView.setWebViewCacheMode(str7);
                                        c1388b.obtainFrameOptions().name = str3;
                                        c1388b.obtainFrameOptions().mUseHardwave = zBooleanValue;
                                        if (BaseInfo.isWap2AppAppid(str3)) {
                                        }
                                        z2 = true;
                                        String str822222 = str3;
                                        IWebview iWebview22222 = iWebviewObtainWebView;
                                        C1388b c1388b222222 = c1388b;
                                        if (c1389cM1176b != null) {
                                        }
                                        if (!m1173a(iApp)) {
                                        }
                                        m1187b(iApp, iWebview22222);
                                        if (c1387a3.f562e == null) {
                                        }
                                    }
                                }
                                jSONObject3.put(AbsoluteConst.JSON_KEY_UNINVIEW, jSONObject5);
                            }
                            IMgr.MgrType mgrType222 = IMgr.MgrType.WindowMgr;
                            Object[] objArr3222 = new Object[2];
                            objArr3222[IsEmpty] = objArr[r20];
                            objArr3222[r20] = jSONObject3;
                            Object[] objArr4222 = new Object[4];
                            objArr4222[IsEmpty] = 2;
                            objArr4222[r20] = iApp;
                            objArr4222[2] = objArr3222;
                            objArr4222[c2] = c1387a2;
                            c1388b = (C1388b) processEvent(mgrType222, 3, objArr4222);
                            if (c1388b.obtainWebView().isUniWebView()) {
                                IMgr.MgrType mgrType3 = IMgr.MgrType.FeatureMgr;
                                Object[] objArr5 = new Object[4];
                                objArr5[IsEmpty] = c1388b.obtainWebView();
                                objArr5[r20] = "UI";
                                objArr5[2] = "";
                                objArr5[3] = str2;
                                i3 = 1;
                                processEvent(mgrType3, 1, objArr5);
                            } else {
                                i3 = 1;
                            }
                            iWebviewObtainWebView = c1388b.obtainWebView();
                            if (!zBooleanValue) {
                                iWebviewObtainWebView.obtainWindowView().setLayerType(i3, str2);
                            } else {
                                iWebviewObtainWebView.obtainWindowView().setLayerType(0, str2);
                            }
                            if (jSONObject3.has("id")) {
                                iWebviewObtainWebView.setFrameId(jSONObject3.optString("id"));
                            } else {
                                iWebviewObtainWebView.setFrameId(str3);
                            }
                            iWebviewObtainWebView.setWebViewCacheMode(str7);
                            c1388b.obtainFrameOptions().name = str3;
                            c1388b.obtainFrameOptions().mUseHardwave = zBooleanValue;
                            if (BaseInfo.isWap2AppAppid(str3)) {
                                if (iWebviewObtainWebView.getWebviewProperty("plusrequire").equals("none")) {
                                    str6 = null;
                                } else {
                                    str6 = null;
                                    iWebviewObtainWebView.appendPreloadJsFile(iApp.convert2AbsFullPath(null, "_www/__wap2app.js"));
                                    iWebviewObtainWebView.appendPreloadJsFile(iApp.convert2AbsFullPath(null, "_www/__wap2appconfig.js"));
                                }
                                iWebviewObtainWebView.setPreloadJsFile(iApp.convert2AbsFullPath(str6, "_www/server_index_append.js"), true);
                                String strConvert2AbsFullPath3 = iApp.convert2AbsFullPath(str6, "_www/server_index_append.css");
                                if (new File(strConvert2AbsFullPath3).exists()) {
                                    iWebviewObtainWebView.setCssFile(strConvert2AbsFullPath3, str6);
                                } else if (iApp.obtainRunningAppMode() == 1 && !TextUtils.isEmpty(strConvert2AbsFullPath3)) {
                                    iWebviewObtainWebView.setCssFile(strConvert2AbsFullPath3, str6);
                                } else {
                                    String strConvert2AbsFullPath4 = iApp.convert2AbsFullPath(str6, "_www/__wap2app.css");
                                    if (new File(strConvert2AbsFullPath4).exists()) {
                                        iWebviewObtainWebView.setCssFile(strConvert2AbsFullPath4, str6);
                                    }
                                }
                                if (jSONObject3.has("appendCss")) {
                                    strConvert2AbsFullPath = iApp.convert2AbsFullPath(str6, jSONObject3.optString("appendCss"));
                                } else {
                                    strConvert2AbsFullPath = jSONObject3.has("preloadcss") ? iApp.convert2AbsFullPath(str6, jSONObject3.optString("preloadcss")) : str6;
                                }
                                if (!TextUtils.isEmpty(strConvert2AbsFullPath)) {
                                    iWebviewObtainWebView.setCssFile(str6, strConvert2AbsFullPath);
                                }
                                if (jSONObject3.has("appendJs")) {
                                    strConvert2AbsFullPath2 = iApp.convert2AbsFullPath(str6, jSONObject3.optString("appendJs"));
                                } else {
                                    strConvert2AbsFullPath2 = jSONObject3.has("preloadjs") ? iApp.convert2AbsFullPath(str6, jSONObject3.optString("preloadjs")) : str6;
                                }
                                if (!TextUtils.isEmpty(strConvert2AbsFullPath2)) {
                                    iWebviewObtainWebView.appendPreloadJsFile(strConvert2AbsFullPath2);
                                }
                            }
                            z2 = true;
                        }
                    }
                    objArr = objArr2;
                    IMgr.MgrType mgrType2222 = IMgr.MgrType.WindowMgr;
                    Object[] objArr32222 = new Object[2];
                    objArr32222[IsEmpty] = objArr[r20];
                    objArr32222[r20] = jSONObject3;
                    Object[] objArr42222 = new Object[4];
                    objArr42222[IsEmpty] = 2;
                    objArr42222[r20] = iApp;
                    objArr42222[2] = objArr32222;
                    objArr42222[c2] = c1387a2;
                    c1388b = (C1388b) processEvent(mgrType2222, 3, objArr42222);
                    if (c1388b.obtainWebView().isUniWebView()) {
                    }
                    iWebviewObtainWebView = c1388b.obtainWebView();
                    if (!zBooleanValue) {
                    }
                    if (jSONObject3.has("id")) {
                    }
                    iWebviewObtainWebView.setWebViewCacheMode(str7);
                    c1388b.obtainFrameOptions().name = str3;
                    c1388b.obtainFrameOptions().mUseHardwave = zBooleanValue;
                    if (BaseInfo.isWap2AppAppid(str3)) {
                    }
                    z2 = true;
                }
                String str8222222 = str3;
                IWebview iWebview222222 = iWebviewObtainWebView;
                C1388b c1388b2222222 = c1388b;
                if (c1389cM1176b != null) {
                    if (!z || r14 == 0 || r14.optBoolean("isTab")) {
                        c1389cM1176b.m997c(c1388b2222222);
                    } else if (!TextUtils.isEmpty(strOptString) && c1389cM1176b.checkPagePathIsTab(strOptString)) {
                        c1389cM1176b.m997c(c1388b2222222);
                    }
                }
                if (!m1173a(iApp) ? iApp.manifestBeParsed() : z2) {
                    c1387a3 = c1387a2;
                    m1160a(i2, c1387a3, str8222222, c1388b2222222, iApp, strValueOf, iWebview222222);
                    iApp = iApp;
                    Logger.m894d(Logger.MAIN_TAG, "load " + str8222222 + " launchPage =" + objArr[1]);
                    if ("about:blank".equals(objArr[1])) {
                        iWebview222222.loadContentData("", "<html><head><meta charset=\"utf-8\"></head><body></body><html>", "text/html", "utf-8");
                    } else {
                        iWebview222222.loadUrl(String.valueOf(objArr[1]));
                    }
                    if (Boolean.parseBoolean(iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_SPLASHSCREEN))) {
                        c1388b2222222.f638n = (byte) 1;
                    } else {
                        c1388b2222222.f638n = (byte) 0;
                    }
                }
                m1187b(iApp, iWebview222222);
                if (c1387a3.f562e == null) {
                    m1180a(iApp, iWebview222222);
                }
            }
        }
    }

    /* renamed from: b */
    void m1187b(IApp iApp, IWebview iWebview) {
        if (iApp.obtainThridInfo(IApp.ConfigProperty.ThridInfo.SecondWebviewJsonData) != null || (BaseInfo.isWap2AppAppid(iApp.obtainAppId()) && !TextUtils.isEmpty(iApp.getOriginalDirectPage()))) {
            processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{iWebview, "UI", "n_createSecondWebview", null});
        }
    }

    /* renamed from: b */
    private C1388b m1175b(IApp iApp) {
        C1387a c1387a = (C1387a) iApp.obtainWebAppRootView();
        if (c1387a != null) {
            return c1387a.m948h();
        }
        return null;
    }

    /* renamed from: b */
    private C1387a m1174b() {
        return (C1387a) this.f789a.get(String.valueOf(processEvent(IMgr.MgrType.AppMgr, 11, null)));
    }

    /* renamed from: b */
    public void m1188b(C1388b c1388b) {
        IApp iAppObtainApp = c1388b.obtainApp();
        iAppObtainApp.setMaskLayer(false);
        iAppObtainApp.obtainWebAppRootView().obtainMainView().invalidate();
    }

    /* renamed from: b */
    private C1389c m1176b(IApp iApp, C1387a c1387a) {
        JSONObject jSONObjectObtainThridInfo = iApp.obtainThridInfo(IApp.ConfigProperty.ThridInfo.Tabbar);
        if (jSONObjectObtainThridInfo == null) {
            return null;
        }
        C1389c c1389c = new C1389c(iApp.getActivity(), this, iApp, c1387a, 8, jSONObjectObtainThridInfo);
        int i2 = iApp.getInt(0);
        int i3 = iApp.getInt(1);
        ViewOptions viewOptionsObtainFrameOptions = c1389c.obtainFrameOptions();
        ViewOptions viewOptionsObtainFrameOptions2 = c1387a.obtainFrameOptions();
        if (viewOptionsObtainFrameOptions2.height > i3) {
            viewOptionsObtainFrameOptions2.updateViewData(viewOptionsObtainFrameOptions2.mJsonViewOption, i2, i3);
        }
        viewOptionsObtainFrameOptions.setParentViewRect(viewOptionsObtainFrameOptions2);
        viewOptionsObtainFrameOptions.popGesture = iApp.getPopGesture();
        View viewObtainMainView = c1389c.obtainMainView();
        viewOptionsObtainFrameOptions.width = -1;
        viewOptionsObtainFrameOptions.height = -1;
        AdaFrameItem.LayoutParamsUtil.setViewLayoutParams(viewObtainMainView, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, -1, -1);
        c1387a.addFrameItem(c1389c, new ViewGroup.LayoutParams(-1, -1));
        c1389c.f635k.m942e(c1389c);
        processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{c1389c.obtainWebView(), "UI", "", null});
        return c1389c;
    }

    /* renamed from: a */
    public void m1182a(IApp iApp, C1387a c1387a, String str, String str2, JSONObject jSONObject) {
        String strOptString = (jSONObject == null || !jSONObject.has(AbsoluteConst.XML_PATH)) ? null : jSONObject.optString(AbsoluteConst.XML_PATH);
        if (PdrUtil.isEmpty(strOptString)) {
            return;
        }
        iApp.setConfigProperty(AbsoluteConst.UNIAPP_WEEX_JS_SERVICE, String.valueOf(true));
        int i2 = iApp.getInt(0);
        int i3 = iApp.getInt(1);
        C1388b c1388b = new C1388b(iApp.getActivity(), this, iApp, c1387a, 7, null);
        C1390d c1390d = new C1390d(iApp.getActivity(), c1388b, strOptString, str, jSONObject, true);
        c1390d.initWebviewUUID(str);
        ViewOptions viewOptionsObtainFrameOptions = c1388b.obtainFrameOptions();
        ViewOptions viewOptionsObtainFrameOptions2 = c1387a.obtainFrameOptions();
        if (viewOptionsObtainFrameOptions2.height > i3) {
            viewOptionsObtainFrameOptions2.updateViewData(viewOptionsObtainFrameOptions2.mJsonViewOption, i2, i3);
        }
        viewOptionsObtainFrameOptions.setParentViewRect(viewOptionsObtainFrameOptions2);
        viewOptionsObtainFrameOptions.popGesture = iApp.getPopGesture();
        View viewObtainMainView = c1388b.obtainMainView();
        int i4 = viewOptionsObtainFrameOptions.width;
        if (i4 == i2) {
            i4 = -1;
        }
        int i5 = viewOptionsObtainFrameOptions.height;
        if (i5 == i3) {
            i5 = -1;
        }
        AdaFrameItem.LayoutParamsUtil.setViewLayoutParams(viewObtainMainView, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, i4, i5);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        c1388b.addFrameItem(c1388b.obtainWebviewParent(), layoutParams);
        c1388b.setVisible(false, false);
        c1387a.addFrameItem(c1388b, layoutParams);
        c1390d.setFrameId(str2);
        c1388b.f635k.m942e(c1388b);
        processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{c1390d, "UI", "", null});
    }

    /* renamed from: a */
    private void m1162a(IApp iApp, ViewGroup viewGroup) throws JSONException {
        if (!BaseInfo.isUniNViewBackgroud() || BaseInfo.isWeexUniJs(iApp)) {
            return;
        }
        Object objProcessEvent = processEvent(IMgr.MgrType.AppMgr, 24, null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("template", String.valueOf(objProcessEvent));
            jSONObject.put(AbsoluteConst.XML_PATH, iApp.obtainAppDataPath() + "nvue_service.js");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iApp, "weex,io.dcloud.feature.weex.WeexFeature", "createServiceUniNView", new Object[]{iApp, jSONObject, viewGroup, "__uniapp__nvue"}});
    }

    /* renamed from: a */
    private boolean m1173a(IApp iApp) {
        return (TextUtils.isEmpty(iApp.getOriginalDirectPage()) || iApp.obtainWebAppIntent().hasExtra(IntentConst.DIRECT_PAGE)) ? false : true;
    }

    /* renamed from: a */
    private void m1160a(int i2, C1387a c1387a, String str, C1388b c1388b, IApp iApp, String str2, IWebview iWebview) throws NumberFormatException {
        boolean z;
        IWebviewStateListener iWebviewStateListenerObtainLaunchPageStateListener = iApp.obtainLaunchPageStateListener();
        if (iWebviewStateListenerObtainLaunchPageStateListener != null) {
            boolean z2 = PdrUtil.parseBoolean(String.valueOf(iWebviewStateListenerObtainLaunchPageStateListener.onCallBack(-1, iWebview)), true, false);
            iWebview.addStateListener(iApp.obtainLaunchPageStateListener());
            z = z2;
        } else {
            z = true;
        }
        int i3 = Integer.parseInt(iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_DELAY));
        boolean z3 = Boolean.parseBoolean(iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_AUTOCLOSE));
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = BaseInfo.isWap2AppAppid(str) && Boolean.parseBoolean(iApp.obtainConfigProperty("w2a_autoclose"));
        Intent intentObtainWebAppIntent = iApp.obtainWebAppIntent();
        String strObtainConfigProperty = iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_TARGET);
        if (TextUtils.isEmpty(strObtainConfigProperty)) {
            strObtainConfigProperty = "default";
        }
        boolean z5 = z3 || z4;
        int intExtra = intentObtainWebAppIntent.getIntExtra(IntentConst.FROM_STREAM_OPEN_TIMEOUT, 6000);
        boolean booleanExtra = intentObtainWebAppIntent.getBooleanExtra(IntentConst.FROM_STREAM_OPEN_AUTOCLOSE, z5);
        int i4 = (strObtainConfigProperty.startsWith("id:") && booleanExtra) ? ADSim.INTISPLSH : intExtra;
        int i5 = z4 ? Integer.parseInt(iApp.obtainConfigProperty("w2a_delay")) : i3;
        if (BaseInfo.isWap2AppAppid(str) && PdrUtil.isNetPath(str2)) {
            this.f791c = AbsoluteConst.EVENTS_RENDERING;
        } else {
            this.f791c = AbsoluteConst.EVENTS_LOADED;
        }
        String strObtainConfigProperty2 = iApp.obtainConfigProperty("event");
        if (!TextUtils.isEmpty(strObtainConfigProperty2)) {
            this.f791c = strObtainConfigProperty2;
        }
        Logger.m894d(Logger.MAIN_TAG, "_need_auto_close_splash = " + z3 + ";_delay=" + i3 + ";appid=" + str + ";f_event=" + this.f791c);
        iWebview.addStateListener(new i(strObtainConfigProperty, booleanExtra, iApp, c1387a, str2, iWebview, i2, c1388b, i5, jCurrentTimeMillis));
        if (booleanExtra) {
            m1159a(i4, c1387a, c1388b, i5);
        }
        if (!z || c1388b.isChildOfFrameView) {
            return;
        }
        c1387a.m942e(c1388b);
    }

    /* renamed from: a */
    private void m1159a(int i2, C1387a c1387a, C1388b c1388b, int i3) {
        if (this.f792d != null) {
            c1387a.obtainMainView().removeCallbacks(this.f792d);
        }
        this.f792d = new j(c1387a, c1388b, i3);
        c1387a.obtainMainView().postDelayed(this.f792d, i2);
    }

    /* renamed from: a */
    private void m1165a(C1387a c1387a) {
        if (this.f792d == null || c1387a == null) {
            return;
        }
        c1387a.obtainMainView().removeCallbacks(this.f792d);
        this.f792d = null;
    }

    /* renamed from: a */
    void m1181a(IApp iApp, IWebview iWebview, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(0, (Object) null);
            jSONArray.put(1, (Object) null);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0, (Object) null);
            jSONArray.put(2, jSONArray2);
            jSONArray.put(3, jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{iWebview, "UI", "n_createHDWebview", jSONArray});
    }

    /* renamed from: a */
    void m1180a(IApp iApp, IWebview iWebview) {
        if (BaseInfo.isWap2AppAppid(iApp.obtainAppId()) && iApp.obtainWebAppIntent().hasExtra(IntentConst.DIRECT_PAGE)) {
            processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{iWebview, "UI", "n_createDirectWebview", null});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1163a(IApp iApp, C1387a c1387a) {
        C1388b c1388bM948h;
        if (c1387a == null || c1387a.f574q || (c1388bM948h = c1387a.m948h()) == null) {
            return;
        }
        k kVar = new k(c1388bM948h, c1387a, iApp);
        Runnable runnable = this.f793e;
        if (runnable != null) {
            this.f794f = true;
            MessageHandler.removeCallbacks(runnable);
        }
        MessageHandler.postDelayed(kVar, 100L);
    }

    /* renamed from: a */
    public void m1183a(IWebview iWebview, IApp iApp, boolean z, C1387a c1387a, int i2, C1388b c1388b, int i3, int i4) {
        l lVar = new l(c1387a, z, c1388b, iWebview, iApp, i3, i4, i2);
        this.f793e = lVar;
        MessageHandler.postDelayed(lVar, 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03fe A[LOOP:0: B:180:0x03f8->B:182:0x03fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0215  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    C1388b m1178a(int i2, IApp iApp, C1387a c1387a, C1388b c1388b, IEventCallback iEventCallback, Object[] objArr, IDCloudWebviewClientListener iDCloudWebviewClientListener) throws IllegalAccessException, JSONException, InstantiationException, ClassNotFoundException, NumberFormatException {
        C1388b c1388b2;
        C1387a c1387a2;
        String str;
        C1388b c1388b3;
        C1398l c1398l;
        boolean z;
        ViewOptions viewOptionsObtainFrameOptions;
        ViewRect viewRectObtainFrameOptions;
        String strObtainAppId;
        C1388b c1388b4;
        int i3;
        String strOptString;
        JSONObject jSONObject;
        String str2;
        AdaWebview c1391e;
        String str3;
        C1388b c1388b5;
        Object obj;
        boolean z2;
        String str4;
        int i4;
        int i5;
        String string;
        JSONObject jSONObjectOptJSONObject;
        String strObtainConfigProperty;
        C1387a c1387a3;
        Iterator<String> itKeys;
        C1398l c1398l2;
        IApp iApp2 = iApp;
        TestUtil.record("createFrameView", "createFrameView");
        String strValueOf = String.valueOf(objArr[0]);
        Logger.m894d(Logger.LAYOUT_TAG, "WindowMgr createWindow");
        int i6 = iApp2.getInt(0);
        int i7 = iApp2.getInt(1);
        if (i2 == 2) {
            c1388b2 = c1387a.f563f;
        } else if (i2 == 4) {
            c1388b2 = c1387a.f564g;
        } else {
            c1388b2 = i2 == 5 ? c1387a.f562e : null;
        }
        if (c1388b2 == null) {
            c1387a2 = c1387a;
            C1388b c1388b6 = new C1388b(iApp2.getActivity(), this, iApp2, c1387a2, i2, null);
            C1398l c1398l3 = this;
            iApp2 = iApp2;
            if (i2 == 2) {
                c1387a2.f563f = c1388b6;
                str = strValueOf;
            } else if (i2 == 4) {
                c1387a2.f564g = c1388b6;
                C1388b c1388b7 = c1387a2.f562e;
                str = strValueOf;
                if (c1388b7 != null) {
                    c1388b7.lastShowTime = c1388b6.lastShowTime + 1;
                }
            } else {
                str = strValueOf;
                if (i2 == 5) {
                    c1387a2.f562e = c1388b6;
                    c1388b3 = c1388b6;
                    z = true;
                    c1398l = c1398l3;
                    viewOptionsObtainFrameOptions = c1388b3.obtainFrameOptions();
                    viewOptionsObtainFrameOptions.mWebviewScale = c1398l.getContext().getResources().getDisplayMetrics().density;
                    viewRectObtainFrameOptions = c1387a2.obtainFrameOptions();
                    if (viewRectObtainFrameOptions.height > i7) {
                        viewRectObtainFrameOptions.updateViewData(viewRectObtainFrameOptions.mJsonViewOption, i6, i7);
                    }
                    viewOptionsObtainFrameOptions.setParentViewRect(viewRectObtainFrameOptions);
                    viewOptionsObtainFrameOptions.popGesture = iApp2.getPopGesture();
                    strObtainAppId = "";
                    if (objArr.length <= 1) {
                        jSONObject = (JSONObject) objArr[1];
                        viewOptionsObtainFrameOptions.updateViewData(jSONObject);
                        if (jSONObject != null) {
                            if (jSONObject.has(AbsoluteConst.JSON_KEY_RENDER)) {
                                c1388b3.setNeedRender(PdrUtil.isEquals(jSONObject.optString(AbsoluteConst.JSON_KEY_RENDER, "onscreen"), "always"));
                            }
                            if (jSONObject.has("name")) {
                                strOptString = jSONObject.optString("name");
                            } else if (jSONObject.has("id")) {
                                strOptString = jSONObject.optString("id");
                            }
                            c1388b4 = c1388b3;
                            i3 = 2;
                            if (objArr.length > 2) {
                            }
                        } else {
                            strOptString = "";
                            c1388b4 = c1388b3;
                            i3 = 2;
                            if (objArr.length > 2) {
                                strObtainAppId = (String) objArr[2];
                            }
                        }
                    } else {
                        c1388b4 = c1388b3;
                        i3 = 2;
                        viewOptionsObtainFrameOptions.width = i6;
                        viewOptionsObtainFrameOptions.height = i7;
                        strOptString = "";
                        jSONObject = null;
                    }
                    if (i2 == i3 && TextUtils.isEmpty(strObtainAppId)) {
                        strObtainAppId = iApp2.obtainAppId();
                    }
                    String str5 = strObtainAppId;
                    if (c1388b4.obtainWebView() == null) {
                        c1391e = (AdaWebview) c1388b4.obtainWebView();
                        str3 = str;
                        c1388b5 = c1388b4;
                        str2 = str5;
                    } else {
                        JSONObject jSONObject2 = viewOptionsObtainFrameOptions.mUniNViewJson;
                        if (jSONObject2 == null || !jSONObject2.has(AbsoluteConst.XML_PATH)) {
                            C1388b c1388b8 = c1388b4;
                            str2 = str5;
                            if (iDCloudWebviewClientListener != null) {
                                c1391e = new C1391e(iApp2.getActivity(), c1398l, c1388b8, iDCloudWebviewClientListener);
                            } else {
                                c1391e = new C1391e(iApp2.getActivity(), c1398l, c1388b8);
                            }
                            str3 = str;
                            c1388b5 = c1388b8;
                        } else {
                            String strOptString2 = viewOptionsObtainFrameOptions.mUniNViewJson.optString(AbsoluteConst.XML_PATH);
                            if (!TextUtils.isEmpty(strOptString2) && !strOptString2.endsWith(".js") && !strOptString2.contains(".js?")) {
                                strOptString2 = strOptString2 + ".js";
                            }
                            AdaWebview c1390d = new C1390d(iApp2.getActivity(), c1388b4, strOptString2, str5, viewOptionsObtainFrameOptions.mUniNViewJson, false);
                            c1388b5 = c1388b4;
                            str2 = str5;
                            str3 = str;
                            c1391e = c1390d;
                        }
                    }
                    c1391e.setOriginalUrl(str3);
                    if (!TextUtils.isEmpty(str2)) {
                        c1391e.initWebviewUUID(str2);
                    }
                    if (BaseInfo.isUniAppAppid(iApp2)) {
                        c1391e.setIWebViewFocusable(false);
                    }
                    obj = viewOptionsObtainFrameOptions.mPullToRefresh;
                    if (obj != null) {
                        c1391e.setWebViewEvent(AbsoluteConst.PULL_DOWN_REFRESH, obj);
                    }
                    Logger.m896e("createWindow before _url=" + str3);
                    if (iApp2.manifestBeParsed() && ((i2 != 2 || !c1398l.m1173a(iApp2)) && i2 != 5)) {
                        Logger.m896e("createWindow not manifestBeParsed");
                        return c1388b5;
                    }
                    Logger.m896e("createWindow after _url=" + str3);
                    if (c1388b5.getFrameType() != 2) {
                        viewOptionsObtainFrameOptions.isStatusbar = Boolean.valueOf(iApp2.obtainConfigProperty(AbsoluteConst.JSONKEY_STATUSBAR_LAUNCH_ISSTATUS)).booleanValue();
                        viewOptionsObtainFrameOptions.mStatusbarColor = iApp2.obtainConfigProperty(AbsoluteConst.JSONKEY_STATUSBAR_LAUNCH_STATUSBAR_COLOR);
                    } else if (c1388b5.getFrameType() == 4) {
                        viewOptionsObtainFrameOptions.isStatusbar = Boolean.valueOf(iApp2.obtainConfigProperty(AbsoluteConst.JSONKEY_STATUSBAR_SECOND_ISATATUS)).booleanValue();
                        viewOptionsObtainFrameOptions.mStatusbarColor = iApp2.obtainConfigProperty(AbsoluteConst.JSONKEY_STATUSBAR_SECOND_STATUSBAR_COLOR);
                    }
                    c1398l.m1169a(c1388b5, objArr);
                    if (viewOptionsObtainFrameOptions.mUseHardwave) {
                        c1391e.obtainWindowView().setLayerType(1, null);
                    } else {
                        c1391e.obtainWindowView().setLayerType(0, null);
                    }
                    c1391e.setWebViewCacheMode(viewOptionsObtainFrameOptions.mCacheMode);
                    c1391e.init();
                    c1388b5.addFrameViewListener(iEventCallback);
                    c1388b5.setFrameOptions_Birth(ViewOptions.createViewOptionsData(viewOptionsObtainFrameOptions, c1387a.obtainFrameOptions()));
                    AdaWebViewParent adaWebViewParentObtainWebviewParent = c1388b5.obtainWebviewParent();
                    c1391e.setWebviewProperty(AbsoluteConst.JSON_KEY_BLOCK_NETWORK_IMAGE, JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_BLOCK_NETWORK_IMAGE));
                    c1391e.setWebviewProperty(AbsoluteConst.JSON_KEY_SHAREABLE, JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_SHAREABLE));
                    if (jSONObject != null) {
                        c1388b5.obtainMainView().setVisibility(jSONObject.optBoolean("visible", true) ? 0 : 8);
                    }
                    c1391e.setWebviewProperty("injection", JSONUtil.getString(jSONObject, "injection"));
                    c1391e.setWebviewProperty(AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN, JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN));
                    z2 = z;
                    str4 = strOptString;
                    if (c1388b5.getFrameType() != 2) {
                        viewOptionsObtainFrameOptions.setTitleNView(c1388b5.obtainApp().obtainThridInfo(IApp.ConfigProperty.ThridInfo.TitleNViewJsonData), c1391e);
                        JSONObject jSONObjectObtainThridInfo = c1388b5.obtainApp().obtainThridInfo(IApp.ConfigProperty.ThridInfo.LaunchWebviewJsonData);
                        if (jSONObjectObtainThridInfo != null) {
                            viewOptionsObtainFrameOptions.setBackButtonAutoControl(jSONObjectObtainThridInfo);
                            jSONObjectOptJSONObject = jSONObjectObtainThridInfo.has(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS) ? jSONObjectObtainThridInfo.optJSONObject(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS) : null;
                            string = JSONUtil.getString(jSONObjectObtainThridInfo, "bounce");
                            if (!"vertical".equalsIgnoreCase(string) && !Constants.Value.HORIZONTAL.equalsIgnoreCase(string) && !"all".equalsIgnoreCase(string)) {
                                viewOptionsObtainFrameOptions.mBounce = false;
                            } else {
                                viewOptionsObtainFrameOptions.mBounce = true;
                            }
                            viewOptionsObtainFrameOptions.historyBack = jSONObjectObtainThridInfo.optString(AbsoluteConst.JSON_KEY_HISTORYBACK, viewOptionsObtainFrameOptions.historyBack);
                            i5 = i6;
                            i4 = i7;
                        } else {
                            i5 = i6;
                            i4 = i7;
                            string = "none";
                            jSONObjectOptJSONObject = null;
                        }
                    } else {
                        i4 = i7;
                        i5 = i6;
                        if (c1388b5.getFrameType() == 4) {
                            JSONObject jSONObjectObtainThridInfo2 = c1388b5.obtainApp().obtainThridInfo(IApp.ConfigProperty.ThridInfo.SecondWebviewJsonData);
                            if (jSONObjectObtainThridInfo2 != null) {
                                if (jSONObjectObtainThridInfo2.has("titleNView")) {
                                    viewOptionsObtainFrameOptions.setTitleNView(JSONUtil.getJSONObject(jSONObjectObtainThridInfo2, "titleNView"), c1391e);
                                } else if (jSONObjectObtainThridInfo2.has("navigationbar")) {
                                    viewOptionsObtainFrameOptions.setTitleNView(JSONUtil.getJSONObject(jSONObjectObtainThridInfo2, "navigationbar"), c1391e);
                                }
                                viewOptionsObtainFrameOptions.setBackButtonAutoControl(jSONObjectObtainThridInfo2);
                                jSONObjectOptJSONObject = jSONObjectObtainThridInfo2.has(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS) ? jSONObjectObtainThridInfo2.optJSONObject(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS) : null;
                                string = JSONUtil.getString(jSONObjectObtainThridInfo2, "bounce");
                                if (!"vertical".equalsIgnoreCase(string) && !Constants.Value.HORIZONTAL.equalsIgnoreCase(string) && !"all".equalsIgnoreCase(string)) {
                                    viewOptionsObtainFrameOptions.mBounce = false;
                                } else {
                                    viewOptionsObtainFrameOptions.mBounce = true;
                                }
                                viewOptionsObtainFrameOptions.historyBack = jSONObjectObtainThridInfo2.optString(AbsoluteConst.JSON_KEY_HISTORYBACK, viewOptionsObtainFrameOptions.historyBack);
                            } else {
                                string = "none";
                                jSONObjectOptJSONObject = null;
                            }
                        } else {
                            if (jSONObject.has("titleNView")) {
                                viewOptionsObtainFrameOptions.setTitleNView(JSONUtil.getJSONObject(jSONObject, "titleNView"), c1391e);
                            } else if (jSONObject.has("navigationbar")) {
                                viewOptionsObtainFrameOptions.setTitleNView(JSONUtil.getJSONObject(jSONObject, "navigationbar"), c1391e);
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.has(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS) ? jSONObject.optJSONObject(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS) : null;
                            viewOptionsObtainFrameOptions.setBackButtonAutoControl(jSONObject);
                            string = JSONUtil.getString(jSONObject, "bounce");
                            if (!"vertical".equalsIgnoreCase(string) && !Constants.Value.HORIZONTAL.equalsIgnoreCase(string) && !"all".equalsIgnoreCase(string)) {
                                viewOptionsObtainFrameOptions.mBounce = false;
                            } else {
                                viewOptionsObtainFrameOptions.mBounce = true;
                            }
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject2;
                        }
                    }
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                        itKeys = jSONObjectOptJSONObject.keys();
                        HashMap<String, String> map = new HashMap<>(jSONObjectOptJSONObject.length());
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObjectOptJSONObject.optString(next));
                        }
                        c1391e.setLoadURLHeads(str3, map);
                    }
                    c1391e.setWebviewProperty("bounce", string);
                    c1388b5.m970a(viewOptionsObtainFrameOptions, c1388b5, adaWebViewParentObtainWebviewParent, c1391e);
                    if (!viewOptionsObtainFrameOptions.hasBackground()) {
                        c1398l.m1167a(c1388b5, false);
                    } else {
                        View viewObtainMainView = c1388b5.obtainMainView();
                        int i8 = viewOptionsObtainFrameOptions.width;
                        if (i8 == i5) {
                            i8 = -1;
                        }
                        int i9 = viewOptionsObtainFrameOptions.height;
                        if (i9 == i4) {
                            i9 = -1;
                        }
                        AdaFrameItem.LayoutParamsUtil.setViewLayoutParams(viewObtainMainView, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, i8, i9);
                        c1388b5.addFrameItem(c1388b5.obtainWebviewParent(), new ViewGroup.LayoutParams(-1, -1));
                    }
                    c1398l.m1164a(c1388b5, iApp);
                    c1398l.m1166a(c1388b5, c1388b);
                    SubNViewsUtil.initFrameSubNViews(c1388b5);
                    Logger.m894d("winmgr", "createWindow end !");
                    TestUtil.print("createFrameView", "createFrameView耗时：");
                    strObtainConfigProperty = iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_TARGET);
                    if (c1398l.m1172a(i2, str4, strObtainConfigProperty, z2)) {
                        String strObtainAppId2 = iApp.obtainAppId();
                        if (BaseInfo.isWap2AppAppid(strObtainAppId2) && PdrUtil.isNetPath(str3)) {
                            c1398l.f791c = AbsoluteConst.EVENTS_RENDERING;
                        } else {
                            c1398l.f791c = AbsoluteConst.EVENTS_LOADED;
                        }
                        String strObtainConfigProperty2 = iApp.obtainConfigProperty("event");
                        if (!TextUtils.isEmpty(strObtainConfigProperty2)) {
                            c1398l.f791c = strObtainConfigProperty2;
                        }
                        String strObtainConfigProperty3 = iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_AUTOCLOSE);
                        boolean z3 = BaseInfo.isWap2AppAppid(strObtainAppId2) && Boolean.parseBoolean(iApp.obtainConfigProperty("w2a_autoclose"));
                        boolean z4 = Boolean.parseBoolean(strObtainConfigProperty3) || z3;
                        int i10 = z3 ? Integer.parseInt(iApp.obtainConfigProperty("w2a_delay")) : Integer.parseInt(iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_DELAY));
                        boolean zStartsWith = strObtainConfigProperty.startsWith("id:");
                        if (!zStartsWith || strObtainConfigProperty.equals("id:*")) {
                            c1387a3 = c1387a;
                        } else {
                            c1387a3 = c1387a;
                            c1388b5.addFrameViewListener(c1398l.new a(c1388b5, iApp, c1387a3));
                        }
                        AdaWebview adaWebview = c1391e;
                        adaWebview.addStateListener(c1398l.new b(iApp, c1388b5, z4, zStartsWith, str3, adaWebview, c1387a3, i10));
                    }
                    return c1388b5;
                }
            }
            c1388b3 = c1388b6;
            c1398l2 = c1398l3;
        } else {
            C1398l c1398l4 = this;
            c1387a2 = c1387a;
            str = strValueOf;
            if (i2 == 2 && c1398l4.m1173a(iApp2)) {
                return c1388b2;
            }
            c1388b3 = c1388b2;
            c1398l2 = c1398l4;
        }
        z = false;
        c1398l = c1398l2;
        viewOptionsObtainFrameOptions = c1388b3.obtainFrameOptions();
        viewOptionsObtainFrameOptions.mWebviewScale = c1398l.getContext().getResources().getDisplayMetrics().density;
        viewRectObtainFrameOptions = c1387a2.obtainFrameOptions();
        if (viewRectObtainFrameOptions.height > i7) {
        }
        viewOptionsObtainFrameOptions.setParentViewRect(viewRectObtainFrameOptions);
        viewOptionsObtainFrameOptions.popGesture = iApp2.getPopGesture();
        strObtainAppId = "";
        if (objArr.length <= 1) {
        }
        if (i2 == i3) {
            strObtainAppId = iApp2.obtainAppId();
        }
        String str52 = strObtainAppId;
        if (c1388b4.obtainWebView() == null) {
        }
        c1391e.setOriginalUrl(str3);
        if (!TextUtils.isEmpty(str2)) {
        }
        if (BaseInfo.isUniAppAppid(iApp2)) {
        }
        obj = viewOptionsObtainFrameOptions.mPullToRefresh;
        if (obj != null) {
        }
        Logger.m896e("createWindow before _url=" + str3);
        if (iApp2.manifestBeParsed()) {
        }
        Logger.m896e("createWindow after _url=" + str3);
        if (c1388b5.getFrameType() != 2) {
        }
        c1398l.m1169a(c1388b5, objArr);
        if (viewOptionsObtainFrameOptions.mUseHardwave) {
        }
        c1391e.setWebViewCacheMode(viewOptionsObtainFrameOptions.mCacheMode);
        c1391e.init();
        c1388b5.addFrameViewListener(iEventCallback);
        c1388b5.setFrameOptions_Birth(ViewOptions.createViewOptionsData(viewOptionsObtainFrameOptions, c1387a.obtainFrameOptions()));
        AdaWebViewParent adaWebViewParentObtainWebviewParent2 = c1388b5.obtainWebviewParent();
        c1391e.setWebviewProperty(AbsoluteConst.JSON_KEY_BLOCK_NETWORK_IMAGE, JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_BLOCK_NETWORK_IMAGE));
        c1391e.setWebviewProperty(AbsoluteConst.JSON_KEY_SHAREABLE, JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_SHAREABLE));
        if (jSONObject != null) {
        }
        c1391e.setWebviewProperty("injection", JSONUtil.getString(jSONObject, "injection"));
        c1391e.setWebviewProperty(AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN, JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_VIDEO_FULL_SCREEN));
        z2 = z;
        str4 = strOptString;
        if (c1388b5.getFrameType() != 2) {
        }
        if (jSONObjectOptJSONObject != null) {
            itKeys = jSONObjectOptJSONObject.keys();
            HashMap<String, String> map2 = new HashMap<>(jSONObjectOptJSONObject.length());
            while (itKeys.hasNext()) {
            }
            c1391e.setLoadURLHeads(str3, map2);
        }
        c1391e.setWebviewProperty("bounce", string);
        c1388b5.m970a(viewOptionsObtainFrameOptions, c1388b5, adaWebViewParentObtainWebviewParent2, c1391e);
        if (!viewOptionsObtainFrameOptions.hasBackground()) {
        }
        c1398l.m1164a(c1388b5, iApp);
        c1398l.m1166a(c1388b5, c1388b);
        SubNViewsUtil.initFrameSubNViews(c1388b5);
        Logger.m894d("winmgr", "createWindow end !");
        TestUtil.print("createFrameView", "createFrameView耗时：");
        strObtainConfigProperty = iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_TARGET);
        if (c1398l.m1172a(i2, str4, strObtainConfigProperty, z2)) {
        }
        return c1388b5;
    }

    /* renamed from: a */
    private void m1167a(C1388b c1388b, boolean z) throws JSONException {
        int i2 = c1388b.obtainApp().getInt(0);
        int i3 = c1388b.obtainApp().getInt(1);
        AdaWebViewParent adaWebViewParentObtainWebviewParent = c1388b.obtainWebviewParent();
        ViewOptions viewOptionsObtainFrameOptions = c1388b.obtainFrameOptions();
        ViewOptions viewOptionsObtainFrameOptions2 = adaWebViewParentObtainWebviewParent.obtainFrameOptions();
        C1387a c1387a = (C1387a) c1388b.obtainWebAppRootView();
        ViewOptions viewOptionsObtainFrameOptions3 = c1387a.obtainFrameOptions();
        viewOptionsObtainFrameOptions2.setParentViewRect(viewOptionsObtainFrameOptions3);
        viewOptionsObtainFrameOptions2.updateViewData(viewOptionsObtainFrameOptions);
        viewOptionsObtainFrameOptions.left = 0;
        viewOptionsObtainFrameOptions.top = 0;
        viewOptionsObtainFrameOptions.anim_top = 0;
        viewOptionsObtainFrameOptions.anim_left = 0;
        ViewHelper.setY(c1388b.obtainMainView(), 0.0f);
        ViewHelper.setX(c1388b.obtainMainView(), 0.0f);
        viewOptionsObtainFrameOptions.width = i2;
        viewOptionsObtainFrameOptions.height = i3;
        int i4 = viewOptionsObtainFrameOptions2.left;
        int i5 = viewOptionsObtainFrameOptions2.top;
        int i6 = viewOptionsObtainFrameOptions2.width;
        int i7 = viewOptionsObtainFrameOptions2.height;
        adaWebViewParentObtainWebviewParent.setFrameOptions_Birth(ViewOptions.createViewOptionsData(viewOptionsObtainFrameOptions2, viewOptionsObtainFrameOptions3, viewOptionsObtainFrameOptions2));
        viewOptionsObtainFrameOptions2.allowUpdate = false;
        viewOptionsObtainFrameOptions2.maskColor = viewOptionsObtainFrameOptions.maskColor;
        adaWebViewParentObtainWebviewParent.mNeedOrientationUpdate = true;
        viewOptionsObtainFrameOptions.checkValueIsPercentage("left", -1, -1, false, true);
        viewOptionsObtainFrameOptions.checkValueIsPercentage("top", -1, -1, false, true);
        viewOptionsObtainFrameOptions.checkValueIsPercentage("width", -1, -1, false, true);
        viewOptionsObtainFrameOptions.checkValueIsPercentage("height", -1, -1, false, true);
        if (m1171a(i4, i5, i6, i7, c1387a.obtainFrameOptions().width, c1387a.obtainFrameOptions().height)) {
            Logger.m894d("winmgr", "createWindow use LayoutParams.MATCH_PARENT !");
            c1388b.addFrameItem(c1388b.obtainWebviewParent(), new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        c1388b.addFrameItem(c1388b.obtainWebviewParent(), AdaFrameItem.LayoutParamsUtil.createLayoutParams(i4, i5, i6, i7));
        if (z) {
            c1388b.m969a(i2, i3);
            return;
        }
        int i8 = i4 + i6;
        if (i8 > i2 || i5 + i7 > i3) {
            StringBuilder sb = new StringBuilder("updateLayoutParams allW=");
            sb.append(i8);
            sb.append(";pdrW=");
            sb.append(i2);
            sb.append(";pdrH=");
            sb.append(i3);
            sb.append(";allH=");
            int i9 = i5 + i7;
            sb.append(i9);
            Logger.m894d("winmgr", sb.toString());
            c1388b.m969a(Math.max(i8, i2), Math.max(i9, i3));
        }
    }

    /* renamed from: a */
    private boolean m1172a(int i2, String str, String str2, boolean z) {
        return (TextUtils.isEmpty(str2) || !str2.startsWith("id:") || PdrUtil.isEmpty(str)) ? i2 == 4 ? !TextUtils.isEmpty(str2) && str2.equals("second") : i2 == 5 && z : str2.substring(3).equals(str);
    }

    /* renamed from: a */
    private void m1164a(AdaFrameItem adaFrameItem, IApp iApp) throws NumberFormatException {
        int statusHeight;
        int iStringToColor;
        ViewOptions viewOptionsObtainFrameOptions = adaFrameItem.obtainFrameOptions();
        if (viewOptionsObtainFrameOptions.isStatusbar) {
            if ((PdrUtil.isEmpty(viewOptionsObtainFrameOptions.mStatusbarColor) || iApp.obtainStatusBarMgr().isImmersive) && -1 != (statusHeight = DeviceInfo.getStatusHeight(adaFrameItem.getContext()))) {
                int iHashCode = adaFrameItem.hashCode();
                int statusBarDefaultColor = iApp.obtainStatusBarMgr().getStatusBarDefaultColor();
                if (!PdrUtil.isEmpty(viewOptionsObtainFrameOptions.mStatusbarColor)) {
                    try {
                        iStringToColor = Color.parseColor(viewOptionsObtainFrameOptions.mStatusbarColor);
                    } catch (Exception unused) {
                        iStringToColor = PdrUtil.stringToColor(viewOptionsObtainFrameOptions.mStatusbarColor);
                    }
                    if (PdrUtil.checkStatusbarColor(iStringToColor)) {
                        statusBarDefaultColor = iStringToColor;
                    }
                }
                ViewGroup viewGroup = (ViewGroup) adaFrameItem.obtainMainView();
                if (viewGroup.findViewById(iHashCode) == null && viewOptionsObtainFrameOptions.height != 0) {
                    StatusBarView statusBarView = new StatusBarView(adaFrameItem.getContext());
                    statusBarView.setStatusBarHeight(statusHeight);
                    statusBarView.setBackgroundColor(statusBarDefaultColor);
                    statusBarView.setId(iHashCode);
                    ViewGroup viewGroup2 = (ViewGroup) ((AdaFrameView) adaFrameItem).obtainWebviewParent().obtainMainView();
                    if (viewOptionsObtainFrameOptions.isStatusbarDodifyHeight) {
                        viewGroup.getLayoutParams().height = viewOptionsObtainFrameOptions.height + DeviceInfo.sStatusBarHeight;
                        viewGroup.addView(statusBarView);
                    } else {
                        viewGroup.addView(statusBarView);
                    }
                    JSONObject jSONObject = viewOptionsObtainFrameOptions.titleNView;
                    if (jSONObject == null || !TitleNViewUtil.isTitleTypeForDef(jSONObject)) {
                        viewGroup2.post(new c(adaFrameItem));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private C1388b m1158a() {
        C1387a c1387aM1174b = m1174b();
        if (c1387aM1174b != null) {
            return c1387aM1174b.m948h();
        }
        return null;
    }

    /* renamed from: a */
    public void m1184a(C1388b c1388b) {
        c1388b.m968a(C1388b.f621B);
        c1388b.m990p();
        c1388b.f635k.m936b(c1388b);
        if (c1388b.m979e()) {
            processEvent(IMgr.MgrType.WindowMgr, 28, c1388b.f626b);
            c1388b.f626b = null;
        }
        c1388b.m992r();
        c1388b.m983i();
        c1388b.f633i = false;
        c1388b.f632h = false;
        c1388b.inStack = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e A[PHI: r1
  0x006e: PHI (r1v17 java.lang.String) = 
  (r1v16 java.lang.String)
  (r1v16 java.lang.String)
  (r1v16 java.lang.String)
  (r1v18 java.lang.String)
  (r1v18 java.lang.String)
 binds: [B:19:0x008a, B:21:0x0090, B:26:0x00a1, B:8:0x0054, B:13:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1169a(C1388b c1388b, Object[] objArr) throws IllegalAccessException, JSONException, InstantiationException, ClassNotFoundException, NumberFormatException {
        JSONObject jSONObject;
        String strValueOf;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        boolean z = c1388b.obtainApp().obtainStatusBarMgr().isImmersive;
        if (c1388b.getFrameType() == 2) {
            jSONObject = c1388b.obtainApp().obtainThridInfo(IApp.ConfigProperty.ThridInfo.TitleNViewJsonData);
            strValueOf = String.valueOf(c1388b.obtainWebView().obtainWindowView().hashCode());
        } else if (c1388b.getFrameType() == 4) {
            strValueOf = String.valueOf(c1388b.obtainWebView().obtainWindowView().hashCode());
            JSONObject jSONObjectObtainThridInfo = c1388b.obtainApp().obtainThridInfo(IApp.ConfigProperty.ThridInfo.SecondWebviewJsonData);
            if (jSONObjectObtainThridInfo == null) {
                jSONObject = null;
            } else if (jSONObjectObtainThridInfo.has("titleNView")) {
                jSONObject = JSONUtil.getJSONObject(jSONObjectObtainThridInfo, "titleNView");
            } else if (jSONObjectObtainThridInfo.has("navigationbar")) {
                jSONObject = JSONUtil.getJSONObject(jSONObjectObtainThridInfo, "navigationbar");
            }
        } else if (c1388b.getFrameType() == 5) {
            strValueOf = String.valueOf(c1388b.obtainWebView().obtainWindowView().hashCode());
            if (objArr.length > 1 && (jSONObject3 = (JSONObject) objArr[1]) != null) {
                if (jSONObject3.has("titleNView")) {
                    jSONObject = JSONUtil.getJSONObject(jSONObject3, "titleNView");
                } else if (jSONObject3.has("navigationbar")) {
                    jSONObject = JSONUtil.getJSONObject(jSONObject3, "navigationbar");
                }
            }
        } else if (objArr.length > 1) {
            JSONObject jSONObject4 = (JSONObject) objArr[1];
            if (jSONObject4 != null) {
                if (jSONObject4.has("titleNView")) {
                    jSONObject2 = JSONUtil.getJSONObject(jSONObject4, "titleNView");
                } else if (jSONObject4.has("navigationbar")) {
                    jSONObject2 = JSONUtil.getJSONObject(jSONObject4, "navigationbar");
                }
                if (objArr.length <= 2) {
                }
            } else {
                jSONObject2 = null;
                if (objArr.length <= 2) {
                    JSONObject jSONObject5 = jSONObject2;
                    strValueOf = (String) objArr[2];
                    jSONObject = jSONObject5;
                } else {
                    jSONObject = jSONObject2;
                    strValueOf = null;
                }
            }
        } else {
            jSONObject = null;
            strValueOf = null;
        }
        m1168a(c1388b, z, jSONObject, strValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1168a(C1388b c1388b, boolean z, JSONObject jSONObject, String str) throws IllegalAccessException, JSONException, InstantiationException, ClassNotFoundException, NumberFormatException {
        String strChangeColorAlpha;
        String str2;
        String str3;
        String str4;
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if ((!jSONObject.has("backgroundcolor") || TextUtils.isEmpty(jSONObject.optString("backgroundcolor"))) && (!jSONObject.has("backgroundColor") || TextUtils.isEmpty(jSONObject.optString("backgroundColor")))) {
                jSONObject.remove("backgroundcolor");
                jSONObject.put("backgroundColor", "#F8F8F8");
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        String strOptString = jSONObject.optString("backgroundColor");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = jSONObject.optString("backgroundcolor");
        }
        String str5 = strOptString;
        boolean zEquals = "transparent".equals(jSONObject.optString("type"));
        String str6 = AbsoluteConst.JSON_VALUE_POSITION_ABSOLUTE;
        if (zEquals) {
            if (TextUtils.isEmpty(str5)) {
                strChangeColorAlpha = str5;
            } else {
                try {
                    strChangeColorAlpha = TitleNViewUtil.changeColorAlpha(str5, 0.0f);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } else if (!"float".equals(jSONObject.optString("type"))) {
            strChangeColorAlpha = TitleNViewUtil.changeColorAlpha(str5, 1.0f);
            str6 = "dock";
        }
        int statusHeight = DeviceInfo.getStatusHeight(c1388b.getContext());
        int scale = (!z || c1388b.obtainFrameOptions().isStatusbar || -1 == statusHeight) ? 0 : (int) (statusHeight / c1388b.obtainWebView().getScale());
        JSONObject jSONObjectObtainThridInfo = c1388b.obtainApp().obtainThridInfo(IApp.ConfigProperty.ThridInfo.SecondWebviewJsonData);
        if (2 == c1388b.getFrameType() && jSONObjectObtainThridInfo != null && "parent".equals(jSONObjectObtainThridInfo.optString("mode"))) {
            scale = 0;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.has("tags") ? jSONObject.optJSONArray("tags") : null;
        C1398l c1398l = c1388b.mWindowMgr;
        IMgr.MgrType mgrType = IMgr.MgrType.FeatureMgr;
        IWebview iWebviewObtainWebView = c1388b.obtainWebView();
        IWebview iWebviewObtainWebView2 = c1388b.obtainWebView();
        StringBuilder sb = new StringBuilder("{'top':'0px','left':'0px','height':'44px','width':'100%',");
        String str7 = "";
        if (scale > 0) {
            str2 = "'statusbar':{'background':'" + strChangeColorAlpha + "','backgroundnoalpha':'" + str5 + "'},";
        } else {
            str2 = "";
        }
        sb.append(str2);
        if (jSONObject.has("blurEffect")) {
            str3 = "'blurEffect':'" + jSONObject.optString("blurEffect") + "',";
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append("'backgroundColor':'");
        sb.append(strChangeColorAlpha);
        sb.append("','position':'");
        sb.append(str6);
        sb.append("','dock':'top'");
        if (jSONObject.has(Constants.Name.BACKGROUND_IMAGE)) {
            str4 = ",'backgroundImage':'" + jSONObject.optString(Constants.Name.BACKGROUND_IMAGE) + "'";
        } else {
            str4 = "";
        }
        sb.append(str4);
        if (jSONObject.has("redDotColor")) {
            str7 = ",'redDotColor':'" + jSONObject.optString("redDotColor") + "'";
        }
        sb.append(str7);
        sb.append(Operators.BLOCK_END_STR);
        c1398l.processEvent(mgrType, 10, new Object[]{iWebviewObtainWebView, "nativeobj", "View", new Object[]{c1388b, iWebviewObtainWebView2, str, str, JSONUtil.createJSONObject(sb.toString()), jSONArrayOptJSONArray, AbsoluteConst.NATIVE_TITLE_N_VIEW}});
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0101  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1166a(C1388b c1388b, C1388b c1388b2) throws JSONException {
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String strOptString5;
        String strChangeColorAlpha;
        String strOptString6;
        Object obj;
        String string;
        if (c1388b.obtainFrameOptions().titleNView != null) {
            JSONObject jSONObject = c1388b.obtainFrameOptions().titleNView;
            String titleNViewId = TitleNViewUtil.getTitleNViewId(c1388b);
            String str10 = Operators.SPACE_STR;
            if (jSONObject != null && !TextUtils.isEmpty(titleNViewId)) {
                try {
                    if ((!jSONObject.has("titletext") || jSONObject.getString("titletext") == null || Constants.Name.UNDEFINED.equals(jSONObject.getString("titletext"))) && (!jSONObject.has("titleText") || jSONObject.getString("titleText") == null || Constants.Name.UNDEFINED.equals(jSONObject.getString("titleText")))) {
                        jSONObject.remove("titletext");
                    }
                    if ((!jSONObject.has("titlecolor") || TextUtils.isEmpty(jSONObject.optString("titlecolor"))) && (!jSONObject.has("titleColor") || TextUtils.isEmpty(jSONObject.optString("titleColor")))) {
                        jSONObject.remove("titlecolor");
                        jSONObject.put("titleColor", "#000000");
                    }
                    if ((!jSONObject.has("titlesize") || TextUtils.isEmpty(jSONObject.optString("titlesize"))) && (!jSONObject.has("titleSize") || TextUtils.isEmpty(jSONObject.optString("titleSize")))) {
                        jSONObject.remove("titlesize");
                        jSONObject.put("titleSize", "17px");
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (jSONObject.has("titleText")) {
                    Object obj2 = jSONObject.get("titleText");
                    if (obj2 != null && (obj2 instanceof String)) {
                        string = obj2.toString();
                        str10 = string;
                    }
                    strOptString5 = jSONObject.optString("titleColor");
                    if (TextUtils.isEmpty(strOptString5)) {
                        strOptString5 = jSONObject.optString("titlecolor");
                    }
                    strChangeColorAlpha = strOptString5;
                    strOptString6 = jSONObject.optString("titleSize");
                    if (TextUtils.isEmpty(strOptString6)) {
                        strOptString6 = jSONObject.optString("titlesize");
                    }
                    String str11 = strOptString6;
                    if ("transparent".equals(jSONObject.optString("type")) && !TextUtils.isEmpty(strChangeColorAlpha)) {
                        try {
                            strChangeColorAlpha = TitleNViewUtil.changeColorAlpha(strChangeColorAlpha, 0.0f);
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    String strOptString7 = jSONObject.optString("titleOverflow");
                    String strOptString8 = jSONObject.optString("titleAlign");
                    String strOptString9 = jSONObject.optString("titleIcon");
                    String strOptString10 = jSONObject.optString("titleIconRadius");
                    String strOptString11 = jSONObject.optString("subtitleText");
                    strOptString = jSONObject.optString("subtitleColor");
                    strOptString2 = jSONObject.optString("subtitleSize");
                    strOptString3 = jSONObject.optString("subtitleOverflow");
                    strOptString4 = jSONObject.optString("titleIconWidth");
                    str9 = strChangeColorAlpha;
                    str4 = str10;
                    str8 = strOptString11;
                    str = strOptString8;
                    str2 = strOptString9;
                    str5 = str11;
                    str3 = "type";
                    str7 = strOptString10;
                    str6 = strOptString7;
                } else {
                    if (jSONObject.has("titletext") && (obj = jSONObject.get("titletext")) != null && (obj instanceof String)) {
                        string = obj.toString();
                        str10 = string;
                    }
                    strOptString5 = jSONObject.optString("titleColor");
                    if (TextUtils.isEmpty(strOptString5)) {
                    }
                    strChangeColorAlpha = strOptString5;
                    strOptString6 = jSONObject.optString("titleSize");
                    if (TextUtils.isEmpty(strOptString6)) {
                    }
                    String str112 = strOptString6;
                    if ("transparent".equals(jSONObject.optString("type"))) {
                        strChangeColorAlpha = TitleNViewUtil.changeColorAlpha(strChangeColorAlpha, 0.0f);
                    }
                    String strOptString72 = jSONObject.optString("titleOverflow");
                    String strOptString82 = jSONObject.optString("titleAlign");
                    String strOptString92 = jSONObject.optString("titleIcon");
                    String strOptString102 = jSONObject.optString("titleIconRadius");
                    String strOptString112 = jSONObject.optString("subtitleText");
                    strOptString = jSONObject.optString("subtitleColor");
                    strOptString2 = jSONObject.optString("subtitleSize");
                    strOptString3 = jSONObject.optString("subtitleOverflow");
                    strOptString4 = jSONObject.optString("titleIconWidth");
                    str9 = strChangeColorAlpha;
                    str4 = str10;
                    str8 = strOptString112;
                    str = strOptString82;
                    str2 = strOptString92;
                    str5 = str112;
                    str3 = "type";
                    str7 = strOptString102;
                    str6 = strOptString72;
                }
            } else {
                str = "";
                strOptString = str;
                strOptString2 = strOptString;
                strOptString3 = strOptString2;
                strOptString4 = strOptString3;
                str2 = strOptString4;
                str3 = "type";
                str4 = Operators.SPACE_STR;
                str5 = null;
                str6 = null;
                str7 = str2;
                str8 = str7;
                str9 = null;
            }
            C1398l c1398l = c1388b.mWindowMgr;
            String str12 = str3;
            IMgr.MgrType mgrType = IMgr.MgrType.FeatureMgr;
            String str13 = str4;
            String str14 = str9;
            c1398l.processEvent(mgrType, 1, new Object[]{c1388b.obtainWebView(), "nativeobj", AbsoluteConst.EVENTS_WEBVIEW_SHOW, JSONUtil.createJSONArray("['" + titleNViewId + "','" + titleNViewId + "']")});
            c1388b.mWindowMgr.processEvent(mgrType, 10, new Object[]{c1388b.obtainWebView(), "nativeobj", "addNativeView", new Object[]{c1388b, titleNViewId}});
            Object titleNView = TitleNViewUtil.getTitleNView(c1388b.mWindowMgr, c1388b.obtainWebView(), c1388b, titleNViewId);
            if (titleNView instanceof ITitleNView) {
                ITitleNView iTitleNView = (ITitleNView) titleNView;
                TitleNViewUtil.drawTitle(c1388b, iTitleNView, str13, str14, str5, str6, str, str2, str7, str8, strOptString, strOptString2, strOptString3, strOptString4);
                TitleNViewUtil.setTitleNViewPadding(iTitleNView, c1388b.obtainWebView(), c1388b.obtainFrameOptions().titleNView);
                TitleNViewUtil.setButtons(iTitleNView, c1388b.obtainFrameOptions().titleNView, c1388b2 != null ? c1388b2.obtainWebView() : null);
                TitleNViewUtil.setBackButton(iTitleNView, c1388b.obtainFrameOptions().titleNView, c1388b.getFrameType());
                if (jSONObject.optJSONObject("splitLine") != null) {
                    TitleNViewUtil.setSplitLine(iTitleNView, c1388b.obtainWebView(), null, jSONObject.optJSONObject("splitLine"), true, jSONObject.optString(str12));
                }
                TitleNViewUtil.setProgress(iTitleNView, c1388b.obtainFrameOptions().titleNView);
                TitleNViewUtil.setHomeButton(iTitleNView, c1388b.obtainFrameOptions().titleNView, c1388b.getFrameType());
                TitleNViewUtil.setCapsuleButtonStyle(iTitleNView, c1388b.obtainFrameOptions().titleNView);
                if (jSONObject.optJSONObject("searchInput") != null) {
                    TitleNViewUtil.setSearchInput(iTitleNView, c1388b.obtainFrameOptions().titleNView, c1388b2 != null ? c1388b2.obtainWebView() : null);
                }
                if (!PdrUtil.isEmpty(jSONObject.optString("backgroundRepeat"))) {
                    iTitleNView.setBackgroundRepeat(jSONObject.optString("backgroundRepeat"));
                }
                if (jSONObject.optJSONObject("shadow") != null) {
                    TitleNViewUtil.setShadow(iTitleNView, c1388b.obtainFrameOptions().titleNView);
                }
            }
        }
    }
}
