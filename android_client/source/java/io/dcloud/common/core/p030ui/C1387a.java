package io.dcloud.common.core.p030ui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Region;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.dcloud.android.graphics.Region;
import com.dcloud.android.widget.AbsoluteLayout;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.FeatureMessageDispatcher;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IOnCreateSplashView;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebAppRootView;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaContainerFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.p028ui.AdaUniWebView;
import io.dcloud.common.adapter.p028ui.AdaWebview;
import io.dcloud.common.adapter.p028ui.CustomeizedInputConnection;
import io.dcloud.common.adapter.p028ui.DHImageView;
import io.dcloud.common.adapter.p028ui.RecordView;
import io.dcloud.common.adapter.p028ui.WebParentView;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.AnimOptions;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.EventActionInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.adapter.util.ViewOptions;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.core.permission.PermissionControler;
import io.dcloud.common.p032ui.blur.AppEventForBlurManager;
import io.dcloud.common.p032ui.blur.DCBlurDraweeView;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.AppStatus;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.TestUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.p038p.AbstractC1850l;
import io.dcloud.p038p.C1909u4;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Stack;
import java.util.Vector;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.a */
/* loaded from: classes.dex */
class C1387a extends AdaContainerFrameItem implements ISysEventListener, IWebAppRootView {

    /* renamed from: A */
    protected String f556A;

    /* renamed from: B */
    private DHImageView f557B;

    /* renamed from: a */
    ICallBack f558a;

    /* renamed from: b */
    private Stack f559b;

    /* renamed from: c */
    private ArrayList f560c;

    /* renamed from: d */
    C1388b f561d;

    /* renamed from: e */
    C1388b f562e;

    /* renamed from: f */
    C1388b f563f;

    /* renamed from: g */
    C1388b f564g;

    /* renamed from: h */
    boolean f565h;

    /* renamed from: i */
    String f566i;

    /* renamed from: j */
    IApp f567j;

    /* renamed from: k */
    public boolean f568k;

    /* renamed from: l */
    private final int f569l;

    /* renamed from: m */
    IActivityHandler f570m;

    /* renamed from: n */
    k f571n;

    /* renamed from: o */
    ICallBack f572o;

    /* renamed from: p */
    long f573p;

    /* renamed from: q */
    boolean f574q;

    /* renamed from: r */
    boolean f575r;

    /* renamed from: s */
    private boolean f576s;

    /* renamed from: t */
    int f577t;

    /* renamed from: u */
    private boolean f578u;

    /* renamed from: v */
    private ArrayList f579v;

    /* renamed from: w */
    private m f580w;

    /* renamed from: x */
    private n f581x;

    /* renamed from: y */
    protected byte f582y;

    /* renamed from: z */
    protected String f583z;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f584a;

        static {
            int[] iArr = new int[ISysEventListener.SysEventType.values().length];
            f584a = iArr;
            try {
                iArr[ISysEventListener.SysEventType.onPause.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onResume.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onSimStateChanged.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onDeviceNetChanged.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onNewIntent.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onConfigurationChanged.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onKeyboardShow.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onKeyboardHide.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onWebAppBackground.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onWebAppForeground.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onWebAppTrimMemory.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f584a[ISysEventListener.SysEventType.onSplashclosed.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$b */
    class b implements ICallBack {
        b() {
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            C1388b c1388bM948h;
            String strValueOf = String.valueOf(obj);
            if (TextUtils.isEmpty(strValueOf) || !strValueOf.equals("com.huawei.intent.action.CLICK_STATUSBAR") || C1387a.this.obtainMainView().getParent() == null || (c1388bM948h = C1387a.this.m948h()) == null) {
                return null;
            }
            c1388bM948h.m972b();
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$c */
    class c implements MessageHandler.IMessages {

        /* renamed from: a */
        final /* synthetic */ C1388b f586a;

        c(C1388b c1388b) {
            this.f586a = c1388b;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            if (C1387a.this.f559b == null || this.f586a == null) {
                return;
            }
            Logger.m893d("DHAppRootView.popFrameView frame" + this.f586a);
            C1387a.this.f559b.remove(this.f586a);
            C1387a.this.m929a(this.f586a);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$d */
    class d implements MessageHandler.IMessages {

        /* renamed from: a */
        final /* synthetic */ ArrayList f588a;

        d(ArrayList arrayList) {
            this.f588a = arrayList;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            try {
                if (C1387a.this.f559b != null) {
                    for (int size = C1387a.this.f559b.size() - 1; size >= 0; size--) {
                        C1388b c1388b = (C1388b) C1387a.this.f559b.get(size);
                        if (!this.f588a.contains(c1388b)) {
                            C1398l c1398l = c1388b.mWindowMgr;
                            if (c1398l != null) {
                                c1398l.processEvent(IMgr.MgrType.WindowMgr, 22, c1388b);
                            }
                            c1388b.f632h = true;
                        }
                    }
                }
            } catch (Exception e) {
                Logger.m904w("DHAppRootView onConfigurationChanged", e);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IActivityHandler iActivityHandler = C1387a.this.f570m;
            if (iActivityHandler != null) {
                iActivityHandler.showSplashWaiting();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$f */
    class f implements MessageHandler.IMessages {

        /* renamed from: a */
        final /* synthetic */ boolean f591a;

        /* renamed from: b */
        final /* synthetic */ C1387a f592b;

        /* renamed from: c */
        final /* synthetic */ int f593c;

        f(boolean z, C1387a c1387a, int i) {
            this.f591a = z;
            this.f592b = c1387a;
            this.f593c = i;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            Logger.m894d("approotview", "closeSplashScreen1;autoClose=" + this.f591a + ";mAppid" + C1387a.this.f566i);
            C1387a.this.m927a(this.f592b, this.f593c);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C1387a f595a;

        /* renamed from: b */
        final /* synthetic */ int f596b;

        g(C1387a c1387a, int i) {
            this.f595a = c1387a;
            this.f596b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1387a.this.f576s = false;
            C1387a.this.m927a(this.f595a, this.f596b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$h */
    class h implements ICallBack {
        h() {
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            IApp iApp;
            C1387a.this.f567j.onSplashClosed();
            C1387a c1387a = C1387a.this;
            if (!c1387a.f574q || (iApp = c1387a.f567j) == null) {
                c1387a.f575r = true;
                return null;
            }
            iApp.callSysEventListener(ISysEventListener.SysEventType.onSplashclosed, this);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$i */
    class i implements ViewTreeObserver.OnGlobalLayoutListener {
        i() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View viewObtainMainView = C1387a.this.obtainMainView();
            C1387a.this.onRootViewGlobalLayout(viewObtainMainView);
            if (viewObtainMainView == null || DeviceInfo.sDeviceSdkVer < 16 || viewObtainMainView.getViewTreeObserver() == null) {
                return;
            }
            viewObtainMainView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            viewObtainMainView.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$j */
    class j implements MessageHandler.IMessages {
        j() {
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            ArrayList arrayList = C1387a.this.f579v;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ((ICallBack) obj2).onCallBack(-1, null);
            }
            C1387a.this.f579v.clear();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$l */
    class l extends AbstractC1397k {

        /* renamed from: t */
        Paint f606t;

        /* renamed from: u */
        int f607u;

        /* renamed from: v */
        int f608v;

        /* renamed from: w */
        int f609w;

        /* renamed from: x */
        int f610x;

        /* renamed from: y */
        String f611y;

        /* renamed from: z */
        c f612z;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.core.ui.a$l$a */
        class a implements ICallBack {
            a() {
            }

            @Override // io.dcloud.common.DHInterface.ICallBack
            public Object onCallBack(int i, Object obj) {
                l.this.f779l.m935b();
                C1387a.this.f558a = null;
                return null;
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.core.ui.a$l$b */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() throws NumberFormatException {
                if (C1387a.this.f560c != null) {
                    ArrayList arrayList = C1387a.this.f560c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        C1388b c1388b = (C1388b) obj;
                        if (!c1388b.isChildOfFrameView) {
                            c1388b.resize();
                        }
                    }
                }
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.core.ui.a$l$c */
        class c implements Runnable {

            /* renamed from: a */
            int f615a = 0;

            /* renamed from: b */
            boolean f616b = false;

            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!this.f616b) {
                    this.f615a = 0;
                    return;
                }
                this.f615a++;
                l.this.invalidate();
                this.f615a %= 4;
                l.this.postDelayed(this, 500L);
            }
        }

        public l(Context context, C1387a c1387a) {
            super(context, c1387a);
            this.f606t = new Paint();
            this.f611y = "";
            this.f612z = new c();
            this.f606t.setColor(-13421773);
            this.f606t.setTextSize((int) (DeviceInfo.DEFAULT_FONT_SIZE * DeviceInfo.sDensity * 1.2d));
            setTag("AppRootView");
            String string = context.getString(C1271R.string.dcloud_common_in_the_buffer);
            this.f611y = string;
            this.f607u = (int) this.f606t.measureText(string);
            this.f608v = (int) this.f606t.measureText("...");
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchConfigurationChanged(Configuration configuration) {
            super.dispatchConfigurationChanged(configuration);
            if (!BaseInfo.sDoingAnimation) {
                this.f779l.m935b();
            } else {
                C1387a.this.f558a = new a();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            super.dispatchDraw(canvas);
            if (C1387a.this.f567j.getMaskLayerCount() <= 0) {
                this.f612z.f616b = false;
                return;
            }
            c cVar = this.f612z;
            if (!cVar.f616b) {
                cVar.f616b = true;
                cVar.run();
            }
            canvas.drawColor(-2013265920);
            canvas.drawText(this.f611y, this.f609w, this.f610x, this.f606t);
            int i = this.f612z.f615a;
            if (i == 1) {
                canvas.drawText(Operators.DOT_STR, this.f609w + this.f607u, this.f610x, this.f606t);
            } else if (i == 2) {
                canvas.drawText(PdrUtil.FILE_PATH_ENTRY_BACK, this.f609w + this.f607u, this.f610x, this.f606t);
            } else if (i == 3) {
                canvas.drawText("...", this.f609w + this.f607u, this.f610x, this.f606t);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (C1387a.this.f567j.getMaskLayerCount() > 0) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.View
        protected void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            ((AdaFrameItem) C1387a.this).mViewOptions.onScreenChanged();
            PlatformUtil.RESET_H_W();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            this.f609w = ((C1387a.this.f567j.getInt(0) - this.f607u) - this.f608v) / 2;
            this.f610x = (int) (C1387a.this.f567j.getInt(2) * 0.8d);
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            if (AdaWebview.sCustomeizedInputConnection != null && i2 != 0 && i4 != 0) {
                int i5 = getResources().getDisplayMetrics().heightPixels;
                int i6 = getResources().getDisplayMetrics().heightPixels / 4;
                if (Math.abs(i2 - i5) > i6 || Math.abs(i2 - i4) > i6) {
                    if (i2 <= i4 || Math.abs(i2 - i4) <= i6) {
                        AdaWebview.sCustomeizedInputConnection.showRecordView(i2, true);
                    } else {
                        AdaWebview.sCustomeizedInputConnection.closeRecordView();
                    }
                }
            }
            C1387a.this.f567j.updateScreenInfo(6);
            C1387a.this.f567j.callSysEventListener(ISysEventListener.SysEventType.onSizeChanged, new int[]{i, i2, i3, i4});
            ((AdaFrameItem) C1387a.this).mViewOptions.onScreenChanged(i, i2);
            post(new b());
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$m */
    class m implements Comparator {
        m() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1388b c1388b, C1388b c1388b2) {
            if (c1388b.getFrameType() == 3) {
                return 1;
            }
            if (c1388b2.getFrameType() == 3) {
                return -1;
            }
            int i = c1388b.mZIndex - c1388b2.mZIndex;
            return i == 0 ? c1388b.lastShowTime > c1388b2.lastShowTime ? 1 : -1 : i;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$n */
    class n implements Comparator {
        n() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AdaFrameItem adaFrameItem, AdaFrameItem adaFrameItem2) {
            boolean z = adaFrameItem instanceof IFrameView;
            if (z && ((IFrameView) adaFrameItem).getFrameType() == 3) {
                return 1;
            }
            if (z && ((IFrameView) adaFrameItem).getFrameType() == 3) {
                return -1;
            }
            int i = adaFrameItem.mZIndex - adaFrameItem2.mZIndex;
            return i == 0 ? adaFrameItem.lastShowTime > adaFrameItem2.lastShowTime ? 1 : -1 : i;
        }
    }

    public C1387a(Context context, IApp iApp, C1388b c1388b) {
        super(context);
        this.f558a = null;
        this.f559b = null;
        this.f560c = null;
        this.f561d = null;
        this.f562e = null;
        this.f563f = null;
        this.f564g = null;
        this.f565h = true;
        this.f566i = null;
        this.f567j = null;
        this.f568k = false;
        this.f569l = 2;
        this.f571n = new k();
        this.f572o = new b();
        this.f573p = System.currentTimeMillis();
        this.f574q = false;
        this.f575r = false;
        this.f576s = false;
        this.f577t = 0;
        this.f578u = true;
        this.f579v = new ArrayList();
        this.f580w = new m();
        this.f581x = new n();
        this.f557B = null;
        this.f574q = BaseInfo.sRuntimeMode != null;
        this.f567j = iApp;
        this.f570m = DCloudAdapterUtil.getIActivityHandler(iApp.getActivity());
        this.f566i = iApp.obtainAppId();
        setMainView(new l(context, this));
        this.f559b = new Stack();
        this.f560c = new ArrayList();
        iApp.setWebAppRootView(this);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onPause);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onResume);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onDeviceNetChanged);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onNewIntent);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onConfigurationChanged);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onSimStateChanged);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onKeyboardShow);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onWebAppBackground);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onWebAppForeground);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onKeyboardHide);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onWebAppTrimMemory);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onSplashclosed);
        if (PermissionControler.checkPermission(this.f566i, IFeature.F_DEVICE.toLowerCase(Locale.ENGLISH))) {
            String bundleData = C1370SP.getBundleData(context, BaseInfo.PDR, "last_notify_net_type");
            String netWorkType = DeviceInfo.getNetWorkType(context);
            if (!PdrUtil.isEquals(bundleData, netWorkType)) {
                Logger.m894d("NetCheckReceiver", "netchange last_net_type:" + bundleData + ";cur_net_type:" + netWorkType);
                C1370SP.setBundleData(context, BaseInfo.PDR, "last_notify_net_type", netWorkType);
            }
        }
        this.f570m.addClickStatusbarCallBack(this.f572o);
    }

    /* renamed from: a */
    private void m911a(View view) {
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public boolean didCloseSplash() {
        return this.f574q;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaContainerFrameItem, io.dcloud.common.adapter.p028ui.AdaFrameItem
    public synchronized void dispose() {
        m924a();
        this.f559b = null;
        this.f560c = null;
        DHImageView dHImageView = this.f557B;
        if (dHImageView != null) {
            dHImageView.setImageBitmap(null);
            this.f557B = null;
        }
        super.dispose();
        this.f570m.removeClickStatusbarCallBack(this.f572o);
        RecordView recordView = AdaWebview.mRecordView;
        if (recordView != null) {
            recordView.dispose();
        }
        AdaWebview.mRecordView = null;
    }

    /* renamed from: f */
    C1388b m944f() {
        return m922a(4);
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public IFrameView findFrameViewB(IFrameView iFrameView) {
        if (!this.f560c.contains(iFrameView)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        m926a(iFrameView, arrayList);
        m913a(arrayList);
        if (arrayList.size() <= 1 && arrayList.size() == 1) {
            return (IFrameView) arrayList.get(0);
        }
        return null;
    }

    /* renamed from: g */
    void m947g(C1388b c1388b) {
        MessageHandler.sendMessage(new c(c1388b), null);
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public void goHome(IFrameView iFrameView) {
        if (iFrameView instanceof C1388b) {
            C1388b c1388b = (C1388b) iFrameView;
            c1388b.getAnimOptions().mOption = (byte) 1;
            c1388b.getAnimOptions().mAnimType = "none";
            c1388b.mWindowMgr.processEvent(IMgr.MgrType.WindowMgr, 2, iFrameView);
        }
    }

    /* renamed from: h */
    public C1388b m948h() {
        Stack stack = this.f559b;
        C1388b c1388b = null;
        if (stack != null && !stack.isEmpty()) {
            for (int size = this.f559b.size() - 1; size >= 0; size--) {
                c1388b = (C1388b) this.f559b.get(size);
                if (c1388b.obtainMainView().getVisibility() == 0 && !c1388b.isChildOfFrameView) {
                    return c1388b;
                }
            }
        }
        return c1388b;
    }

    /* renamed from: i */
    void m950i() {
        Stack stack = this.f559b;
        if (stack == null || stack.isEmpty()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        for (int size = this.f559b.size() - 1; size >= 0; size--) {
            C1388b c1388b = (C1388b) this.f559b.get(size);
            View viewObtainMainView = c1388b.obtainMainView();
            if (!c1388b.isChildOfFrameView) {
                if (bool.booleanValue() || viewObtainMainView.getVisibility() != 0) {
                    viewObtainMainView.setImportantForAccessibility(4);
                } else {
                    viewObtainMainView.setImportantForAccessibility(0);
                    bool = Boolean.TRUE;
                }
            }
        }
    }

    /* renamed from: j */
    public void m952j() {
        if (obtainMainView() instanceof AbstractC1397k) {
            ((AbstractC1397k) obtainMainView()).m1157c();
        }
    }

    /* renamed from: k */
    void m953k() {
        Collections.sort(this.f560c, this.f580w);
    }

    /* renamed from: l */
    void m954l() {
        Collections.sort(this.f559b, this.f580w);
        int size = this.f559b.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C1388b) this.f559b.get(i2)).obtainMainView().bringToFront();
        }
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public void onAppActive(IApp iApp) {
        m917b(iApp);
        BaseInfo.sCurrentAppOriginalAppid = iApp.obtainOriginalAppId();
        iApp.getActivity();
        if (this.f570m != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (iApp.obtainStatusBarMgr().isTemporaryFullScreen && !iApp.obtainStatusBarMgr().isImmersive && !iApp.isFullScreen() && !this.f574q) {
                layoutParams.topMargin = DeviceInfo.sStatusBarHeight;
            }
            this.f570m.setViewAsContentView(obtainMainView(), layoutParams);
        }
        Logger.m894d(Logger.MAIN_TAG, iApp.obtainAppId() + " onAppActive setContentView");
        m911a(obtainMainView());
        FeatureMessageDispatcher.dispatchMessage("app_open", 1);
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public void onAppStart(IApp iApp) {
        this.f574q = false;
        this.f575r = false;
        if (iApp != null) {
            m925a(iApp);
        }
        obtainMainView().getViewTreeObserver().addOnGlobalLayoutListener(new i());
        obtainMainView().setBackgroundColor(-1);
        onAppActive(iApp);
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public void onAppStop(IApp iApp) {
        onAppUnActive(iApp);
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public void onAppUnActive(IApp iApp) {
    }

    @Override // io.dcloud.common.DHInterface.IWebAppRootView
    public void onRootViewGlobalLayout(View view) {
        if (isDisposed()) {
            return;
        }
        if (AdaWebview.ScreemOrientationChangedNeedLayout) {
            AdaWebview.ScreemOrientationChangedNeedLayout = false;
            this.f567j.updateScreenInfo(3);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (Math.abs(width - this.f567j.getInt(0)) > 100) {
            return;
        }
        int i2 = height - this.f567j.getInt(1);
        if (!this.f567j.isVerticalScreen()) {
            i2 = width - this.f567j.getInt(0);
        }
        if (i2 != 0) {
            this.f567j.updateScreenInfo(3);
        }
        if (view.getHeight() != this.f577t && view.getHeight() == this.f567j.getInt(1)) {
            PlatformUtil.RESET_H_W();
            if (!this.f578u) {
                BaseInfo.sFullScreenChanged = true;
            }
            this.f578u = false;
        }
        this.f577t = view.getHeight();
    }

    void reload(boolean z) {
        for (int size = this.f560c.size() - 1; size >= 0; size--) {
            IWebview iWebviewObtainWebView = ((C1388b) this.f560c.get(size)).obtainWebView();
            if (iWebviewObtainWebView != null) {
                iWebviewObtainWebView.reload();
            }
            if (!z) {
                return;
            }
        }
    }

    /* renamed from: b */
    public void m935b() {
        Logger.m894d(Logger.ANIMATION_TAG, "AppRootView dispatchConfigurationChanged(横竖屏切换、全屏非全屏切换、虚拟返回键栏隐藏显示) 引发调整栈窗口");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m914a(arrayList2, arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            C1388b c1388b = (C1388b) obj;
            boolean zContains = this.f559b.contains(c1388b);
            C1398l c1398l = c1388b.mWindowMgr;
            if (c1398l != null) {
                c1398l.processEvent(IMgr.MgrType.WindowMgr, 8, c1388b);
            }
            c1388b.f633i = !zContains;
        }
        MessageHandler.sendMessage(new d(arrayList2), null);
    }

    /* renamed from: c */
    int m938c(C1388b c1388b) {
        return this.f559b.indexOf(c1388b);
    }

    /* renamed from: d */
    Stack m940d() {
        return this.f559b;
    }

    /* renamed from: e */
    int m942e(C1388b c1388b) {
        int i2;
        int i3;
        int i4;
        int iIndexOf = this.f560c.indexOf(c1388b);
        int size = this.f559b.size() - 1;
        while (true) {
            if (size < 0) {
                i3 = 0;
                break;
            }
            C1388b c1388b2 = (C1388b) this.f559b.get(size);
            int iIndexOf2 = this.f560c.indexOf(c1388b2);
            if (iIndexOf2 >= 0 && iIndexOf > iIndexOf2 && c1388b2.getFrameType() != 3 && !c1388b2.isTabItem()) {
                i3 = size + 1;
                break;
            }
            size--;
        }
        if (i3 != 0) {
            ViewGroup viewGroupObtainMainViewGroup = obtainMainViewGroup();
            int childCount = viewGroupObtainMainViewGroup.getChildCount();
            i4 = i3;
            int i5 = 0;
            for (i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroupObtainMainViewGroup.getChildAt(i2);
                if ((childAt instanceof AbsoluteLayout) || (childAt instanceof C1909u4)) {
                    i5++;
                } else {
                    i4++;
                }
                if (i5 >= i3) {
                    break;
                }
            }
        } else {
            i4 = i3;
        }
        m912a(c1388b, i3, i4);
        if (BaseInfo.isUniAppAppid(c1388b.obtainApp())) {
            if (c1388b.obtainWebView() != null) {
                c1388b.obtainWebView().setIWebViewFocusable(true);
            }
            c1388b.changeWebParentViewRect();
        }
        return i3;
    }

    /* renamed from: f */
    public void m945f(C1388b c1388b) {
        AnimOptions animOptions = c1388b.getAnimOptions();
        animOptions.mOption = this.f582y;
        animOptions.mAnimType = this.f583z;
        animOptions.mAnimType_close = this.f556A;
    }

    /* renamed from: g */
    public void m946g() {
        if (!AndroidResources.sIMEAlive || this.f579v.size() <= 0) {
            return;
        }
        MessageHandler.sendMessage(new j(), BaseInfo.isUniAppAppid(this.f567j) ? 50 : 500, null);
    }

    /* renamed from: c */
    ArrayList m939c() {
        return this.f560c;
    }

    /* renamed from: d */
    boolean m941d(C1388b c1388b) {
        ArrayList arrayList = this.f560c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            C1388b c1388b2 = (C1388b) obj;
            if (c1388b != c1388b2 && !c1388b2.isChildOfFrameView && c1388b2.obtainMainView().getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03b4  */
    @Override // io.dcloud.common.DHInterface.ISysEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
        int size;
        CustomeizedInputConnection customeizedInputConnection;
        String bundleData;
        EventActionInfo eventActionInfo;
        String str = "";
        EventActionInfo eventActionInfo2 = null;
        String str2 = null;
        eventActionInfo2 = null;
        switch (a.f584a[sysEventType.ordinal()]) {
            case 1:
                AppStatus.setAppStatus(this.f566i, 2);
                str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, "pause");
                eventActionInfo2 = new EventActionInfo("pause");
                if (this.f560c != null && !TextUtils.isEmpty(str)) {
                    for (size = this.f560c.size() - 1; size >= 0; size--) {
                        IWebview iWebviewObtainWebView = ((C1388b) this.f560c.get(size)).obtainWebView();
                        if (iWebviewObtainWebView != null) {
                            if ((iWebviewObtainWebView instanceof AdaUniWebView) && eventActionInfo2 != null) {
                                ((AdaUniWebView) iWebviewObtainWebView).fireEvent(eventActionInfo2);
                            } else {
                                iWebviewObtainWebView.loadUrl(str);
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                AppStatus.setAppStatus(this.f566i, 1);
                str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_RESUME);
                if (!AndroidResources.sIMEAlive && (customeizedInputConnection = AdaWebview.sCustomeizedInputConnection) != null) {
                    customeizedInputConnection.closeRecordView();
                }
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(new Date(this.f573p));
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(new Date(System.currentTimeMillis()));
                if (calendar.get(5) != calendar2.get(5)) {
                    BaseInfo.run5appEndTime = 0L;
                    this.f567j.setConfigProperty("commit", String.valueOf(this.f573p));
                    this.f573p = calendar2.getTimeInMillis();
                }
                eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_RESUME);
                if (this.f560c != null) {
                    while (size >= 0) {
                    }
                    break;
                }
                break;
            case 3:
                if (PermissionControler.checkPermission(this.f566i, IFeature.F_DEVICE.toLowerCase(Locale.ENGLISH))) {
                    String str3 = StringUtil.format("plus.device.imsi = ['%s'];", DeviceInfo.getUpdateIMSI());
                    str = (AbsoluteConst.PROTOCOL_JAVASCRIPT + str3) + StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_IMSI_CHANGE);
                    eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_IMSI_CHANGE, str3);
                }
                if (this.f560c != null) {
                }
                break;
            case 4:
                if (PermissionControler.checkPermission(this.f566i, IFeature.F_DEVICE.toLowerCase(Locale.ENGLISH))) {
                    String bundleData2 = C1370SP.getBundleData(getContext(), BaseInfo.PDR, "last_notify_net_type");
                    String netWorkType = DeviceInfo.getNetWorkType(getContext());
                    if (!PdrUtil.isEquals(bundleData2, netWorkType)) {
                        Logger.m894d("NetCheckReceiver", "netchange last_net_type:" + bundleData2 + ";cur_net_type:" + netWorkType);
                        C1370SP.setBundleData(getContext(), BaseInfo.PDR, "last_notify_net_type", netWorkType);
                        String str4 = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_NETCHANGE);
                        String str5 = StringUtil.format("plus.device.imsi = ['%s'];", DeviceInfo.getUpdateIMSI());
                        str = AbsoluteConst.PROTOCOL_JAVASCRIPT + str5 + str4;
                        eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_NETCHANGE, str5);
                        if (this.f560c != null) {
                        }
                    }
                }
                break;
            case 5:
                this.f567j.setRuntimeArgs(String.valueOf(obj));
                String strObtainIntentStringExtra = IntentConst.obtainIntentStringExtra(getActivity().getIntent(), IntentConst.UNIMP_RUN_EXTRA_INFO, true);
                if (!PdrUtil.isEmpty(strObtainIntentStringExtra)) {
                    this.f567j.setConfigProperty(IntentConst.UNIMP_RUN_EXTRA_INFO, strObtainIntentStringExtra);
                }
                String launchType = BaseInfo.getLaunchType(getActivity().getIntent());
                BaseInfo.putLauncherData(this.f567j.obtainAppId(), launchType);
                String bundleData3 = C1370SP.getBundleData(getContext(), "pdr", this.f567j.obtainAppId() + AbsoluteConst.LAUNCHTYPE);
                if (TextUtils.isEmpty(bundleData3)) {
                    bundleData3 = "default";
                }
                String str6 = StringUtil.format(AbsoluteConst.JS_RUNTIME_ARGUMENTS, this.f567j.obtainRuntimeArgs(true));
                String str7 = StringUtil.format(AbsoluteConst.JS_RUNTIME_LAUNCHER, launchType);
                String str8 = StringUtil.format(AbsoluteConst.JS_RUNTIME_ORIGIN, bundleData3);
                str = (AbsoluteConst.PROTOCOL_JAVASCRIPT + StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, str6) + StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, str7) + StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, str8)) + StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_NEW_INTENT);
                eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_NEW_INTENT, AbsoluteConst.JS_RUNTIME_V8_BASE + str6 + str7 + str8);
                if (this.f560c != null) {
                }
                break;
            case 6:
                this.f567j.updateScreenInfo(1);
                if (SDK.isUniMP) {
                    bundleData = SDK.hostAppThemeDark;
                } else {
                    bundleData = C1370SP.getBundleData(getContext(), C1370SP.DARK_MODE_BUNDLE_FORMAT, C1370SP.DARK_MODE_KEY);
                    if (PdrUtil.isEmpty(bundleData)) {
                        bundleData = AndroidResources.getMetaValue("DCLOUD_DARK_MODE");
                    }
                }
                if (PdrUtil.isEquals("auto", bundleData)) {
                    String str9 = DeviceInfo.isSystemNightMode(getContext()).booleanValue() ? DCBlurDraweeView.DARK : DCBlurDraweeView.LIGHT;
                    str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE_PARAMETER_OF_UISTYLE, AbsoluteConst.EVENTS_UISTYLECHANGE, str9);
                    HashMap map = new HashMap();
                    map.put("uistyle", str9);
                    eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_UISTYLECHANGE, map);
                    AppRuntime.switchAllWebViewDarkMode(m939c());
                    if (this.f560c != null) {
                    }
                }
                break;
            case 7:
                str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_KEYBOARD_SHOW);
                eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_KEYBOARD_SHOW);
                if (this.f560c != null) {
                }
                break;
            case 8:
                str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_KEYBOARD_HIDE);
                eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_KEYBOARD_HIDE);
                if (this.f560c != null) {
                }
                break;
            case 9:
                str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, "background");
                eventActionInfo2 = new EventActionInfo("background");
                if (this.f560c != null) {
                }
                break;
            case 10:
                String launcherData = BaseInfo.getLauncherData(this.f567j.obtainAppId());
                if (this.f567j.obtainWebAppIntent().getBooleanExtra(IntentConst.IS_WEBAPP_REPLY, false)) {
                    launcherData = "default";
                } else {
                    this.f567j.setRuntimeArgs(String.valueOf(obj));
                    String str10 = StringUtil.format(AbsoluteConst.JS_RUNTIME_ARGUMENTS, this.f567j.obtainRuntimeArgs(true));
                    String str11 = StringUtil.format(AbsoluteConst.JS_RUNTIME_LAUNCHER, launcherData);
                    str = AbsoluteConst.PROTOCOL_JAVASCRIPT + StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, str10) + StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, str11);
                    str2 = str10 + str11;
                }
                str = str + StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE_PARAMETER, AbsoluteConst.EVENTS_WEBAPP_FOREGROUND, launcherData);
                HashMap map2 = new HashMap();
                map2.put("active", launcherData);
                eventActionInfo = new EventActionInfo(AbsoluteConst.EVENTS_WEBAPP_FOREGROUND, str2, map2);
                eventActionInfo2 = eventActionInfo;
                if (this.f560c != null) {
                }
                break;
            case 11:
                str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_WEBAPP_TRIMMEMORY);
                eventActionInfo2 = new EventActionInfo(AbsoluteConst.EVENTS_WEBAPP_TRIMMEMORY);
                if (this.f560c != null) {
                }
                break;
            case 12:
                AppEventForBlurManager.onSplashclosed();
                str = StringUtil.format(AbsoluteConst.EVENTS_DOCUMENT_EXECUTE_TEMPLATE, AbsoluteConst.EVENTS_SPLASH_CLOSED);
                eventActionInfo = new EventActionInfo(AbsoluteConst.EVENTS_SPLASH_CLOSED);
                AbstractC1850l.m2366a(this.f567j.getActivity(), null, "onSplashclosed", null);
                eventActionInfo2 = eventActionInfo;
                if (this.f560c != null) {
                }
                break;
            default:
                if (this.f560c != null) {
                }
                break;
        }
        return false;
    }

    /* renamed from: a */
    private void m912a(C1388b c1388b, int i2, int i3) {
        Logger.m893d("DHAppRootView.pushFrameView" + c1388b);
        this.f559b.insertElementAt(c1388b, i2);
        addFrameItem(c1388b, i3);
    }

    /* renamed from: h */
    void m949h(C1388b c1388b) {
        ArrayList<AdaFrameItem> arrayList = c1388b.getParentFrameItem().mChildArrayList;
        if (arrayList.size() > 1) {
            Collections.sort(arrayList, this.f581x);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                AdaFrameItem adaFrameItem = arrayList.get(i2);
                i2++;
                AdaFrameItem adaFrameItem2 = adaFrameItem;
                if (adaFrameItem2.obtainMainView() != null) {
                    if (!(adaFrameItem2.obtainMainView() instanceof WebParentView)) {
                        adaFrameItem2.obtainMainView().bringToFront();
                    }
                } else {
                    arrayList2.add(adaFrameItem2);
                }
            }
            if (arrayList2.size() > 0) {
                arrayList.removeAll(arrayList2);
            }
        }
        m951i(c1388b);
    }

    void reload(String str) {
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length > 0 && BaseInfo.isUniNViewBackgroud() && this.f560c.size() > 0) {
            C1388b c1388b = (C1388b) this.f560c.get(0);
            c1388b.mWindowMgr.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{c1388b.obtainApp(), "weex,io.dcloud.feature.weex.WeexFeature", "updateServiceReload", null});
        }
        for (int size = this.f560c.size() - 1; size >= 0; size--) {
            C1388b c1388b2 = (C1388b) this.f560c.get(size);
            IWebview iWebviewObtainWebView = c1388b2.obtainWebView();
            boolean z = c1388b2.obtainFrameOptions().mUniNViewJson != null;
            if (iWebviewObtainWebView != null) {
                for (String str2 : strArrSplit) {
                    if (z) {
                        if (str2.endsWith(".js")) {
                            c1388b2.mWindowMgr.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{c1388b2.obtainApp(), "weex,io.dcloud.feature.weex.WeexFeature", "updateReload", new Object[]{str2}});
                        }
                    } else if (iWebviewObtainWebView.obtainUrl().startsWith(str2)) {
                        iWebviewObtainWebView.reload();
                        break;
                    } else if (!(iWebviewObtainWebView instanceof TabBarWebview) || !((TabBarWebview) iWebviewObtainWebView).checkUrlToReload(str2)) {
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.a$k */
    class k {

        /* renamed from: a */
        int f601a = 0;

        /* renamed from: b */
        Vector f602b = new Vector();

        /* renamed from: c */
        private boolean f603c = false;

        k() {
        }

        /* renamed from: a */
        void m956a(C1388b c1388b) {
            this.f602b.add(c1388b);
            int i = this.f601a + 1;
            this.f601a = i;
            if (i > 1) {
                this.f603c = true;
            } else {
                this.f601a = 1;
                this.f603c = false;
            }
        }

        /* renamed from: b */
        void m957b(C1388b c1388b) {
            this.f602b.remove(c1388b);
            this.f601a--;
        }

        /* renamed from: a */
        int m955a() {
            return this.f601a;
        }
    }

    /* renamed from: a */
    private void m914a(ArrayList arrayList, ArrayList arrayList2) {
        Region region;
        Region region2 = new Region(2);
        for (int size = this.f560c.size() - 1; size >= 0; size--) {
            C1388b c1388b = (C1388b) this.f560c.get(size);
            if (c1388b.obtainMainView().getVisibility() == 0) {
                ViewOptions viewOptionsObtainFrameOptions = c1388b.obtainFrameOptions();
                if (!c1388b.isChildOfFrameView) {
                    if (c1388b.f625a) {
                        m933a(region2, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, viewOptionsObtainFrameOptions.width, viewOptionsObtainFrameOptions.height);
                        region = region2;
                        m937b(arrayList, c1388b);
                    } else {
                        region = region2;
                        c1388b.m982h();
                        if (m932a(region)) {
                            if (m934a(arrayList2, c1388b)) {
                                return;
                            }
                        } else {
                            if (viewOptionsObtainFrameOptions.hasTransparentValue()) {
                                region2 = region;
                            } else {
                                region2 = region;
                                if (m933a(region2, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, viewOptionsObtainFrameOptions.width, viewOptionsObtainFrameOptions.height)) {
                                    if (m934a(arrayList2, c1388b)) {
                                        return;
                                    }
                                }
                            }
                            m937b(arrayList, c1388b);
                        }
                    }
                    region2 = region;
                }
            } else if (m934a(arrayList2, c1388b)) {
                return;
            }
        }
    }

    /* renamed from: b */
    void m936b(C1388b c1388b) {
        byte b2 = c1388b.getAnimOptions().mOption;
        if ((!c1388b.f628d && !c1388b.inStack && c1388b.obtainFrameOptions().hasTransparentValue()) || c1388b.obtainMainView().getVisibility() != 0) {
            if (b2 == 3 || b2 == 1) {
                ArrayList arrayList = new ArrayList();
                m934a(arrayList, c1388b);
                c1388b.f627c = arrayList;
                if (b2 != 1) {
                    return;
                }
            } else {
                if (b2 == 2) {
                    return;
                }
                if (b2 == 4 || b2 == 0) {
                    ArrayList arrayList2 = new ArrayList();
                    m937b(arrayList2, c1388b);
                    c1388b.f626b = arrayList2;
                    return;
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Region region = new Region(2);
        for (int size = this.f560c.size() - 1; size >= 0; size--) {
            C1388b c1388b2 = (C1388b) this.f560c.get(size);
            if (c1388b2.obtainMainView().getVisibility() == 0) {
                if (c1388b2.isChildOfFrameView) {
                    continue;
                } else {
                    c1388b2.m982h();
                    ViewOptions viewOptionsObtainFrameOptions = c1388b2.obtainFrameOptions();
                    if (b2 == 4 || b2 == 0) {
                        if ((m932a(region) || region.getFillScreenCounter() > 2) && c1388b != c1388b2) {
                            if (m934a(arrayList3, c1388b2)) {
                                break;
                            }
                        } else if (!viewOptionsObtainFrameOptions.hasTransparentValue() && m933a(region, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, viewOptionsObtainFrameOptions.width, viewOptionsObtainFrameOptions.height)) {
                            if (m934a(arrayList3, c1388b2)) {
                                break;
                            }
                        } else {
                            m937b(arrayList4, c1388b2);
                        }
                    } else if (b2 == 2) {
                        ViewOptions viewOptionsObtainFrameOptions_Animate = c1388b2.obtainFrameOptions_Animate();
                        if (c1388b2 == c1388b && viewOptionsObtainFrameOptions_Animate != null) {
                            viewOptionsObtainFrameOptions = viewOptionsObtainFrameOptions_Animate;
                        }
                        if (m932a(region)) {
                            if (m934a(arrayList3, c1388b2)) {
                                break;
                            }
                        } else if (!viewOptionsObtainFrameOptions.hasTransparentValue() && m933a(region, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, viewOptionsObtainFrameOptions.width, viewOptionsObtainFrameOptions.height)) {
                            if (m934a(arrayList3, c1388b2)) {
                                break;
                            }
                        } else {
                            m937b(arrayList4, c1388b2);
                        }
                    } else if (b2 == 3 || b2 == 1) {
                        if (c1388b2 == c1388b) {
                            m934a(arrayList3, c1388b2);
                        } else if (m932a(region)) {
                            m934a(arrayList3, c1388b2);
                        } else if (!viewOptionsObtainFrameOptions.hasTransparentValue() && m933a(region, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, viewOptionsObtainFrameOptions.width, viewOptionsObtainFrameOptions.height)) {
                            if (m934a(arrayList3, c1388b2)) {
                                break;
                            }
                        } else {
                            m937b(arrayList4, c1388b2);
                        }
                    }
                }
            } else {
                if (m934a(arrayList3, c1388b2)) {
                    break;
                }
            }
        }
        c1388b.f627c = arrayList3;
        c1388b.f626b = arrayList4;
    }

    /* renamed from: i */
    void m951i(C1388b c1388b) {
        if (c1388b.getParentFrameItem() == null) {
            return;
        }
        c1388b.getParentFrameItem().sortNativeViewBringToFront();
    }

    /* renamed from: e */
    C1388b m943e() {
        return m922a(2);
    }

    /* renamed from: a */
    boolean m932a(Region region) {
        boolean zQuickContains = region.quickContains(0, 0, this.f567j.getInt(0), this.f567j.getInt(1));
        if (region.fillWholeScreen() || !zQuickContains) {
            return zQuickContains;
        }
        region.setEmpty();
        region.count();
        return false;
    }

    /* renamed from: a */
    boolean m934a(ArrayList arrayList, C1388b c1388b) {
        arrayList.add(c1388b);
        return false;
    }

    /* renamed from: a */
    boolean m933a(Region region, int i2, int i3, int i4, int i5) {
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        boolean zQuickContains = region.quickContains(i2, i3, i6, i7);
        if (!zQuickContains) {
            region.op(i2, i3, i6, i7, Region.Op.UNION);
        }
        return zQuickContains;
    }

    /* renamed from: a */
    void m929a(C1388b c1388b) {
        Logger.m893d("DHAppRootView.closeFrameView pFrameView=" + c1388b);
        c1388b.onDestroy();
        removeFrameItem(c1388b);
        System.gc();
    }

    /* renamed from: a */
    public void m924a() {
        Logger.m893d(this.f566i + " clearFrameView");
        ArrayList arrayList = this.f560c;
        if (arrayList != null) {
            int size = arrayList.size();
            C1388b[] c1388bArr = new C1388b[size];
            this.f560c.toArray(c1388bArr);
            for (int i2 = 0; i2 < size; i2++) {
                try {
                    c1388bArr[i2].onDestroy();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.f560c.clear();
        }
        clearView();
        Stack stack = this.f559b;
        if (stack != null) {
            stack.clear();
        }
    }

    /* renamed from: a */
    void m925a(IApp iApp) {
        if (Boolean.parseBoolean(iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_WAITING))) {
            obtainMainView().postDelayed(new e(), 100L);
        }
    }

    /* renamed from: a */
    C1388b m922a(int i2) {
        ArrayList arrayList = this.f560c;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            C1388b c1388b = (C1388b) obj;
            if (c1388b.getFrameType() == i2) {
                return c1388b;
            }
        }
        return null;
    }

    /* renamed from: a */
    void m928a(C1387a c1387a, C1388b c1388b, int i2, boolean z, int i3) {
        if (c1388b != null) {
            Logger.m894d("approotview", "closeSplashScreen0 delay=" + i2 + ";autoClose=" + z + ";mAppid" + this.f566i);
            if (c1388b.obtainMainView() != null) {
                MessageHandler.sendMessage(new f(z, c1387a, i3), Math.max(i2, 150), c1388b);
                return;
            }
            Logger.m894d("approotview", "closeSplashScreen2;autoClose;mAppid" + this.f566i);
            m927a(c1387a, i3);
        }
    }

    /* renamed from: a */
    void m927a(C1387a c1387a, int i2) {
        Log.e("Html5Plus-SplashClosed", System.currentTimeMillis() + "");
        Log.e(Logger.MAIN_TAG, "closeSplashScreen0 appid=" + this.f566i + ";" + (i2 > 10) + ";closeSplashDid=" + this.f574q);
        if (c1387a != null && !this.f574q) {
            if (this.f576s) {
                return;
            }
            boolean z = this.f570m != null ? !r0.hasAdService() : true;
            IActivityHandler iActivityHandler = this.f570m;
            if (iActivityHandler != null) {
                if (!iActivityHandler.hasAdService()) {
                    Object objInvokeMethod = PlatformUtil.invokeMethod("io.dcloud.feature.gg.dcloud.ADHandler", "SplashAdIsEnable", null, new Class[]{Context.class}, new Object[]{c1387a.getContext()});
                    if ((objInvokeMethod instanceof Boolean) && ((Boolean) objInvokeMethod).booleanValue()) {
                        long jAbs = Math.abs(System.currentTimeMillis() - BaseInfo.splashCreateTime);
                        if (jAbs < 2500) {
                            this.f576s = true;
                            MessageHandler.postDelayed(new g(c1387a, i2), 2500 - jAbs);
                            return;
                        }
                    }
                }
                if (z) {
                    this.f570m.closeAppStreamSplash(this.f566i);
                }
                BaseInfo.setLoadingLaunchePage(false, "closeSplashScreen0");
                try {
                    ((FrameLayout.LayoutParams) obtainMainView().getLayoutParams()).topMargin = 0;
                } catch (Exception e2) {
                    Logger.m897e("Exception", "e.getMessage()==" + e2.getMessage());
                }
                if (z) {
                    this.f567j.onSplashClosed();
                } else {
                    this.f570m.setSplashCloseListener(this.f566i, new h());
                }
            } else {
                IApp iApp = this.f567j;
                if (iApp != null) {
                    iApp.diyStatusBarState();
                }
            }
            BaseInfo.run5appEndTime = TestUtil.getUseTime(AbsoluteConst.RUN_5AP_TIME_KEY, "");
            TestUtil.delete(AbsoluteConst.RUN_5AP_TIME_KEY);
            this.f567j.setConfigProperty("commit", String.valueOf(this.f573p));
            IOnCreateSplashView onCreateSplashView = this.f567j.getOnCreateSplashView();
            if (onCreateSplashView != null) {
                onCreateSplashView.onCloseSplash();
            }
            DCKeyboardManager.getInstance().dhAppRootIsReady(this);
            BaseInfo.splashCloseTime = System.currentTimeMillis();
            IApp iApp2 = this.f567j;
            if ((iApp2 != null && z) || this.f575r) {
                iApp2.callSysEventListener(ISysEventListener.SysEventType.onSplashclosed, this);
            }
        }
        this.f574q = true;
    }

    /* renamed from: b */
    void m937b(ArrayList arrayList, C1388b c1388b) {
        arrayList.add(c1388b);
    }

    /* renamed from: b */
    private void m917b(IApp iApp) {
        iApp.setFullScreen(PdrUtil.parseBoolean(iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_FULLSCREEN), false, false));
    }

    /* renamed from: a */
    public Object m923a(View view, ICallBack iCallBack) {
        if (!AndroidResources.sIMEAlive) {
            return iCallBack.onCallBack(-1, null);
        }
        DeviceInfo.hideIME(obtainMainView());
        this.f579v.add(iCallBack);
        return null;
    }

    /* renamed from: a */
    private void m913a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        int i3 = this.f567j.getInt(0);
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            C1388b c1388b = (C1388b) obj;
            ViewOptions viewOptionsObtainFrameOptions = c1388b.obtainFrameOptions();
            int i4 = viewOptionsObtainFrameOptions.width;
            if (i4 == -1) {
                i4 = i3;
            }
            int i5 = viewOptionsObtainFrameOptions.left;
            if (i5 + i4 <= 0 || i5 >= i3 || viewOptionsObtainFrameOptions.right + i4 <= 0) {
                arrayList2.add(c1388b);
            }
        }
        arrayList.removeAll(arrayList2);
    }

    /* renamed from: a */
    public void m926a(IFrameView iFrameView, ArrayList arrayList) {
        if (this.f560c.contains(iFrameView)) {
            int iIndexOf = this.f560c.indexOf(iFrameView);
            if (this.f560c != null) {
                com.dcloud.android.graphics.Region region = new com.dcloud.android.graphics.Region();
                for (int i2 = iIndexOf - 1; i2 >= 0; i2--) {
                    C1388b c1388b = (C1388b) this.f560c.get(i2);
                    if (!c1388b.isChildOfFrameView && c1388b.obtainMainView().getVisibility() == 0) {
                        arrayList.add(c1388b);
                        ViewOptions viewOptionsObtainFrameOptions = c1388b.obtainFrameOptions();
                        m933a(region, viewOptionsObtainFrameOptions.left, viewOptionsObtainFrameOptions.top, viewOptionsObtainFrameOptions.width, viewOptionsObtainFrameOptions.height);
                    }
                    if (m932a(region)) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m930a(C1388b c1388b, C1388b c1388b2) {
        AnimOptions animOptions = c1388b.getAnimOptions();
        this.f582y = animOptions.mOption;
        animOptions.mOption = c1388b2.getAnimOptions().mOption;
        this.f583z = animOptions.mAnimType;
        animOptions.mAnimType = c1388b2.getAnimOptions().mAnimType;
        this.f556A = animOptions.mAnimType_close;
        animOptions.mAnimType_close = c1388b2.getAnimOptions().mAnimType_close;
    }

    /* renamed from: a */
    public DHImageView m921a(C1388b c1388b, int i2, boolean z) {
        boolean z2;
        DHImageView dHImageView;
        long jCurrentTimeMillis = System.currentTimeMillis();
        l lVar = (l) obtainMainView();
        if (c1388b.mNativeView != null) {
            if (this.f557B == null) {
                this.f557B = lVar.getLeftImageView();
            }
            if (c1388b.mNativeView.isAnimate()) {
                this.f557B.removeNativeView();
                c1388b.mNativeView = null;
            } else {
                if (this.f557B.getParent() != lVar) {
                    if (this.f557B.getParent() != null) {
                        ((ViewGroup) this.f557B.getParent()).removeView(this.f557B);
                    }
                    lVar.addView(this.f557B);
                }
                this.f557B.addNativeView(c1388b, c1388b.mNativeView);
                this.f557B.setImageBitmap(null);
                this.f557B.bringToFront();
                this.f557B.setVisibility(0);
                return this.f557B;
            }
        }
        if (m931a((ViewGroup) lVar)) {
            DHImageView dHImageView2 = this.f557B;
            if (dHImageView2 != null) {
                dHImageView2.clear();
                this.f557B = null;
            }
            return null;
        }
        Bitmap bitmapCaptureView = c1388b.mSnapshot;
        if (bitmapCaptureView != null) {
            z2 = false;
        } else {
            if (1 == i2 && (dHImageView = this.f557B) != null && dHImageView.getBitmap() != null && this.f557B.getTag() != null && c1388b.hashCode() == ((Integer) this.f557B.getTag()).intValue()) {
                if (this.f557B.getParent() != lVar) {
                    if (this.f557B.getParent() != null) {
                        ((ViewGroup) this.f557B.getParent()).removeView(this.f557B);
                    }
                    lVar.addView(this.f557B);
                }
                this.f557B.removeNativeView();
                this.f557B.bringToFront();
                this.f557B.setVisibility(0);
                return this.f557B;
            }
            bitmapCaptureView = PlatformUtil.captureView(c1388b.obtainMainView());
            z2 = true;
        }
        if (bitmapCaptureView != null && !PlatformUtil.isWhiteBitmap(bitmapCaptureView)) {
            if (this.f557B == null) {
                this.f557B = lVar.getLeftImageView();
            }
            if (this.f557B.getParent() != lVar) {
                if (this.f557B.getParent() != null) {
                    ((ViewGroup) this.f557B.getParent()).removeView(this.f557B);
                }
                lVar.addView(this.f557B);
            }
            this.f557B.bringToFront();
            this.f557B.setImageBitmap(bitmapCaptureView);
            this.f557B.removeNativeView();
            this.f557B.setVisibility(0);
        } else {
            DHImageView dHImageView3 = this.f557B;
            if (dHImageView3 != null) {
                dHImageView3.clear();
                this.f557B = null;
            }
        }
        DHImageView dHImageView4 = this.f557B;
        if (dHImageView4 != null) {
            if (dHImageView4.isSlipping()) {
                return null;
            }
            this.f557B.refreshImagerView();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("==============B截图耗时=");
        long j2 = jCurrentTimeMillis2 - jCurrentTimeMillis;
        sb.append(j2);
        Logger.m901i("mabo", sb.toString());
        if (j2 >= BaseInfo.sTimeoutCapture) {
            int i3 = BaseInfo.sTimeOutCount + 1;
            BaseInfo.sTimeOutCount = i3;
            if (i3 > BaseInfo.sTimeOutMax) {
                BaseInfo.sAnimationCaptureB = false;
            }
        } else if (z2) {
            BaseInfo.sTimeOutCount = 0;
        }
        return this.f557B;
    }

    /* renamed from: a */
    public boolean m931a(ViewGroup viewGroup) {
        DHImageView dHImageView = this.f557B;
        return (dHImageView == null || dHImageView.mBitmapHeight <= 0 || ((long) viewGroup.getHeight()) == this.f557B.mBitmapHeight) ? false : true;
    }
}
