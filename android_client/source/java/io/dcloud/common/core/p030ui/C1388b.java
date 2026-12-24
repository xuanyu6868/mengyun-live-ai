package io.dcloud.common.core.p030ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.dcloud.android.widget.AbsoluteLayout;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IWebAppRootView;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.p028ui.AdaWebViewParent;
import io.dcloud.common.adapter.p028ui.AdaWebview;
import io.dcloud.common.adapter.util.AnimOptions;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.ViewOptions;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.nineoldandroids.animation.Animator;
import io.dcloud.nineoldandroids.view.ViewHelper;
import io.dcloud.p038p.C1783b;
import java.util.ArrayList;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.b */
/* loaded from: classes.dex */
class C1388b extends AdaFrameView {

    /* renamed from: A */
    public static int f620A = 2;

    /* renamed from: B */
    public static int f621B = 3;

    /* renamed from: x */
    public static int f622x = 0;

    /* renamed from: y */
    public static int f623y = 0;

    /* renamed from: z */
    public static int f624z = 1;

    /* renamed from: a */
    boolean f625a;

    /* renamed from: b */
    ArrayList f626b;

    /* renamed from: c */
    ArrayList f627c;

    /* renamed from: d */
    boolean f628d;

    /* renamed from: e */
    private boolean f629e;

    /* renamed from: f */
    private boolean f630f;

    /* renamed from: g */
    boolean f631g;

    /* renamed from: h */
    boolean f632h;

    /* renamed from: i */
    boolean f633i;

    /* renamed from: j */
    IApp f634j;

    /* renamed from: k */
    C1387a f635k;

    /* renamed from: l */
    AdaWebview f636l;

    /* renamed from: m */
    AdaWebViewParent f637m;

    /* renamed from: n */
    byte f638n;

    /* renamed from: o */
    private boolean f639o;

    /* renamed from: p */
    ViewOptions f640p;

    /* renamed from: q */
    private Boolean f641q;

    /* renamed from: r */
    private int f642r;

    /* renamed from: s */
    boolean f643s;

    /* renamed from: t */
    Animator.AnimatorListener f644t;

    /* renamed from: u */
    boolean f645u;

    /* renamed from: v */
    boolean f646v;

    /* renamed from: w */
    private boolean f647w;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.b$a */
    class a implements Animator.AnimatorListener {

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.core.ui.b$a$a, reason: collision with other inner class name */
        class RunnableC2700a implements Runnable {
            RunnableC2700a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                if (C1388b.this.mWindowMgr != null) {
                    aVar.m995a();
                }
            }
        }

        a() {
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            BaseInfo.sDoingAnimation = false;
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Logger.m897e("DHFrameView", "---------------------onAnimationEnd");
            AnimOptions animOptions = C1388b.this.getAnimOptions();
            C1388b.this.f641q = Boolean.FALSE;
            byte b = animOptions.mOption;
            if (b == 1) {
                C1388b.this.setVisibility(AdaFrameItem.GONE);
            } else if (b == 3) {
                C1388b.this.m986l();
            }
            BaseInfo.sDoingAnimation = false;
            if (C1388b.this.obtainMainView() == null) {
                return;
            }
            C1388b.this.obtainMainView().post(new RunnableC2700a());
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Logger.m897e("DHFrameView", "---------------------onAnimationStart");
            BaseInfo.sDoingAnimation = true;
            ((AdaFrameView) C1388b.this).mAnimationStarted = true;
            if (C1388b.this.getAnimOptions().mOption == 2) {
                C1388b.m964a(C1388b.this.obtainMainView(), ((AdaFrameItem) C1388b.this).mViewOptions.left, ((AdaFrameItem) C1388b.this).mViewOptions.top, "onAnimationStart");
            } else if (BaseInfo.isUniAppAppid(C1388b.this.obtainApp())) {
                C1388b.this.obtainWebView().setIWebViewFocusable(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m995a() {
            C1388b c1388b = C1388b.this;
            if (c1388b.mWindowMgr == null) {
                return;
            }
            byte b = c1388b.getAnimOptions().mOption;
            if (b == 0) {
                View view = AbstractC1395i.f732a;
                if (view != null) {
                    view.clearAnimation();
                }
                C1388b.this.m988n();
            } else if (b == 1) {
                C1388b.this.m983i();
            } else if (b == 2) {
                C1388b.this.m989o();
            } else if (b == 3) {
                C1388b.this.m985k();
            } else if (b == 4) {
                View view2 = AbstractC1395i.f732a;
                if (view2 != null) {
                    view2.clearAnimation();
                }
                C1388b.this.m987m();
            }
            C1388b.this.mWindowMgr.processEvent(IMgr.MgrType.WindowMgr, 70, null);
        }
    }

    C1388b(Context context, C1398l c1398l, IApp iApp, C1387a c1387a, int i, Object obj) {
        super(context, i, obj);
        this.f625a = false;
        this.f628d = false;
        this.f629e = true;
        this.f630f = false;
        this.f631g = false;
        this.f632h = false;
        this.f633i = false;
        this.f634j = null;
        this.f635k = null;
        this.f636l = null;
        this.f637m = null;
        this.f638n = (byte) 2;
        this.f639o = true;
        this.f640p = null;
        this.f641q = Boolean.FALSE;
        this.f642r = f623y;
        this.f643s = false;
        this.f644t = new a();
        this.f645u = false;
        this.f646v = true;
        this.f647w = false;
        this.lastShowTime = System.currentTimeMillis();
        f622x++;
        Logger.m901i("dhframeview", "construction Count=" + f622x);
        this.mWindowMgr = c1398l;
        this.f634j = iApp;
        this.f635k = c1387a;
        c1387a.m939c().add(this);
        this.f629e = iApp.isVerticalScreen();
        this.f630f = iApp.isFullScreen();
    }

    /* renamed from: c */
    public int m975c() {
        return this.f642r;
    }

    /* renamed from: d */
    boolean m978d() {
        ArrayList arrayList = this.f627c;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.adapter.p028ui.AdaContainerFrameItem, io.dcloud.common.adapter.p028ui.AdaFrameItem
    public void dispose() {
        Logger.m897e("DHFrameView", "dispose");
        super.dispose();
        if (this.f635k != null) {
            int frameType = getFrameType();
            if (frameType == 2) {
                this.f635k.f563f = null;
            } else if (frameType == 4) {
                this.f635k.f564g = null;
            } else if (frameType == 5) {
                this.f635k.f562e = null;
            }
            this.f635k.m940d().remove(this);
            m992r();
        }
        this.mWindowMgr = null;
        this.f634j = null;
        this.mParentFrameItem = null;
        this.f635k = null;
        this.f636l = null;
        this.f644t = null;
    }

    /* renamed from: e */
    boolean m979e() {
        ArrayList arrayList = this.f626b;
        return arrayList != null && arrayList.size() > 0;
    }

    /* renamed from: f */
    public boolean m980f() {
        return this.f647w;
    }

    /* renamed from: g */
    boolean m981g() {
        AnimOptions animOptions = getAnimOptions();
        return (animOptions == null || animOptions.mOption == 1) ? false : true;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameItem
    public AdaFrameItem getParent() {
        return this.f635k;
    }

    /* renamed from: h */
    void m982h() {
        if (this.f629e == this.f634j.isVerticalScreen() && this.f630f == this.f634j.isFullScreen()) {
            return;
        }
        StringBuilder sb = new StringBuilder("onPushToStack frame ");
        sb.append(this.f629e ? "调整为横屏状态" : "调整为竖屏状态");
        sb.append(this);
        Logger.m894d(Logger.ANIMATION_TAG, sb.toString());
        resize();
        this.f629e = this.f634j.isVerticalScreen();
        this.f630f = this.f634j.isFullScreen();
    }

    /* renamed from: i */
    void m983i() {
        setVisibility(AdaFrameItem.GONE);
        if (BaseInfo.isUniAppAppid(obtainApp())) {
            obtainWebView().setIWebViewFocusable(false);
        }
        m984j();
        m991q();
        m963a();
        clearAnimInfo();
        Logger.m894d(Logger.ANIMATION_TAG, "onCloseAnimationEnd;" + this);
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView
    protected void initMainView(Context context, int i, Object obj) {
        if (i != 1) {
            setMainView(new AbsoluteLayout(context, this, this.f634j));
        }
    }

    /* renamed from: j */
    public void m984j() {
        m974b(true);
    }

    /* renamed from: k */
    void m985k() {
        if (BaseInfo.isUniAppAppid(obtainApp())) {
            obtainWebView().setIWebViewFocusable(false);
        }
        dispatchFrameViewEvents("hide", null);
        if (!this.mViewOptions.hasBackground() && !this.isChildOfFrameView && obtainMainView() != null) {
            ViewHelper.setX(obtainMainView(), this.mViewOptions.left);
            ViewHelper.setY(obtainMainView(), this.mViewOptions.top);
            ViewHelper.setScaleX(obtainMainView(), 1.0f);
            ViewHelper.setScaleY(obtainMainView(), 1.0f);
            if (!this.mViewOptions.hasTransparentValue()) {
                ViewHelper.setAlpha(obtainMainView(), 1.0f);
            }
        }
        ViewOptions viewOptions = this.mViewOptions_animate;
        if (viewOptions != null) {
            updateFrameRelViewRect(viewOptions);
            this.mViewOptions_animate = null;
        }
        m984j();
        this.f632h = false;
        m963a();
        clearAnimInfo();
        Logger.m894d(Logger.ANIMATION_TAG, "onHideAnimationEnd;" + toString());
    }

    /* renamed from: l */
    void m986l() {
        setVisible(false, true);
    }

    /* renamed from: m */
    void m987m() {
        if (BaseInfo.isUniAppAppid(obtainApp())) {
            obtainWebView().setIWebViewFocusable(true);
        }
        if (BaseInfo.isUniAppAppid(obtainApp()) && !obtainWebView().isUniWebView()) {
            obtainWebView().obtainWindowView().requestFocus();
        }
        dispatchFrameViewEvents(AbsoluteConst.EVENTS_SHOW_ANIMATION_END, null);
        ViewOptions viewOptions = this.mViewOptions_animate;
        if (viewOptions != null) {
            updateFrameRelViewRect(viewOptions);
            this.mViewOptions_animate = null;
        }
        View viewObtainMainView = obtainMainView();
        ViewOptions viewOptions2 = this.mViewOptions;
        m964a(viewObtainMainView, viewOptions2.left, viewOptions2.top, "onHideShowAnimationEnd");
        m984j();
        this.inStack = true;
        m963a();
        clearAnimInfo();
        Logger.m894d(Logger.ANIMATION_TAG, "onHideShowAnimationEnd;" + toString());
    }

    /* renamed from: n */
    void m988n() {
        if (BaseInfo.isUniAppAppid(obtainApp())) {
            obtainWebView().setIWebViewFocusable(true);
        }
        if (BaseInfo.isUniAppAppid(obtainApp()) && !obtainWebView().isUniWebView()) {
            obtainWebView().obtainWindowView().requestFocus();
        }
        dispatchFrameViewEvents(AbsoluteConst.EVENTS_SHOW_ANIMATION_END, null);
        ViewOptions viewOptions = this.mViewOptions_animate;
        if (viewOptions != null) {
            updateFrameRelViewRect(viewOptions);
            this.mViewOptions_animate = null;
        }
        m984j();
        this.inStack = true;
        m963a();
        clearAnimInfo();
        Logger.m894d(Logger.ANIMATION_TAG, "onShowAnimationEnd;" + this);
        if (SDK.isUniMPSDK() || BaseInfo.isUniAppAppid(this.f634j)) {
            return;
        }
        C1783b.m1735o().m1736a(this.f634j.getActivity());
    }

    /* renamed from: o */
    void m989o() {
        AdaWebViewParent adaWebViewParentObtainWebviewParent = obtainFrameOptions().hasBackground() ? obtainWebviewParent() : this;
        ViewOptions viewOptionsObtainFrameOptions_Animate = adaWebViewParentObtainWebviewParent.obtainFrameOptions_Animate();
        if (viewOptionsObtainFrameOptions_Animate != null) {
            updateFrameRelViewRect(viewOptionsObtainFrameOptions_Animate);
            adaWebViewParentObtainWebviewParent.setFrameOptions_Animate(null);
        }
        View viewObtainMainView = obtainMainView();
        ViewOptions viewOptions = this.mViewOptions;
        m964a(viewObtainMainView, viewOptions.left, viewOptions.top, "onStyleChangedAnimationEnd");
        m984j();
        m963a();
        clearAnimInfo();
        Logger.m894d(Logger.ANIMATION_TAG, "onStyleChangedAnimationEnd;" + adaWebViewParentObtainWebviewParent.toString());
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameView
    public IApp obtainApp() {
        return this.f634j;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView
    public String obtainPrePlusreadyJs() {
        C1398l c1398l = this.mWindowMgr;
        return c1398l != null ? (String) c1398l.processEvent(IMgr.MgrType.FeatureMgr, 2, new Object[]{this.f634j, this}) : "";
    }

    @Override // io.dcloud.common.DHInterface.IFrameView
    public IWebAppRootView obtainWebAppRootView() {
        return this.f635k;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameView
    public IWebview obtainWebView() {
        return this.f636l;
    }

    @Override // io.dcloud.common.DHInterface.IFrameView
    public AdaWebViewParent obtainWebviewParent() {
        return this.f637m;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameView
    public AbsMgr obtainWindowMgr() {
        return this.mWindowMgr;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView
    public void onConfigurationChanged() throws NumberFormatException {
        super.onConfigurationChanged();
        resize();
        this.f629e = this.f634j.isVerticalScreen();
        this.f630f = this.f634j.isFullScreen();
        Logger.m895d(Logger.Android_System_TAG, "onConfigurationChanged", this);
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameViewStatus
    public void onDestroy() {
        super.onDestroy();
        f622x--;
        Logger.m901i("dhframeview", "onDestroy Count=" + f622x);
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.adapter.p028ui.AdaContainerFrameItem, io.dcloud.common.adapter.p028ui.AdaFrameItem
    public boolean onDispose() {
        if (getParentFrameItem() != null && (getParentFrameItem() instanceof C1389c)) {
            ((C1389c) getParentFrameItem()).removeFrameView(this);
        }
        return super.onDispose();
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameViewStatus
    public void onInit() {
        super.onInit();
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameViewStatus
    public void onLoading() {
        super.onLoading();
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaContainerFrameItem, io.dcloud.common.adapter.p028ui.AdaFrameItem
    public void onPopFromStack(boolean z) {
        super.onPopFromStack(z);
        IApp iApp = this.f634j;
        if (iApp == null) {
            StringBuilder sb = new StringBuilder("已经提前出栈了 ");
            sb.append(this.f629e ? "竖屏出栈" : "横屏出栈");
            sb.append(this);
            Logger.m894d(Logger.ANIMATION_TAG, sb.toString());
            return;
        }
        this.f629e = iApp.isVerticalScreen();
        this.f630f = this.f634j.isFullScreen();
        StringBuilder sb2 = new StringBuilder("onPopFromStack ");
        sb2.append(this.f629e ? "竖屏出栈" : "横屏出栈");
        sb2.append(this);
        Logger.m894d(Logger.ANIMATION_TAG, sb2.toString());
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameViewStatus
    public void onPreLoading() {
        super.onPreLoading();
        if (this.f638n == 0) {
            m994t();
        }
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameViewStatus
    public void onPreShow(IFrameView iFrameView) {
        super.onPreShow(iFrameView);
    }

    /* renamed from: p */
    public void m990p() {
        this.f645u = true;
        Logger.m894d(Logger.ANIMATION_TAG, "onWillDoAnimation " + this);
        C1387a c1387a = this.f635k;
        if (c1387a != null) {
            c1387a.f571n.m956a(this);
        }
        if (this.f628d) {
            ViewOptions viewOptionsObtainFrameOptions_Animate = obtainFrameOptions_Animate();
            ViewOptions viewOptions = this.mViewOptions;
            viewOptions.opacity = viewOptionsObtainFrameOptions_Animate.opacity;
            viewOptions.background = viewOptionsObtainFrameOptions_Animate.background;
            viewOptions.strBackground = viewOptionsObtainFrameOptions_Animate.strBackground;
            m973b(viewOptions, this, obtainWebviewParent(), (AdaFrameItem) obtainWebView());
        }
    }

    @Override // io.dcloud.common.DHInterface.IFrameView
    public void popFromViewStack() {
        if (this.isChildOfFrameView || !this.inStack) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        this.mWindowMgr.processEvent(IMgr.MgrType.WindowMgr, 27, arrayList);
    }

    @Override // io.dcloud.common.DHInterface.IFrameView
    public void pushToViewStack() {
        if (this.isChildOfFrameView || this.inStack) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        this.mWindowMgr.processEvent(IMgr.MgrType.WindowMgr, 28, arrayList);
    }

    /* renamed from: q */
    void m991q() {
        C1387a c1387a = this.f635k;
        if (c1387a != null) {
            c1387a.m947g(this);
        }
    }

    /* renamed from: r */
    public void m992r() {
        C1387a c1387a = this.f635k;
        if (c1387a != null) {
            c1387a.m939c().remove(this);
        }
    }

    /* renamed from: s */
    void m993s() {
        setAnimatorLinstener(this.f644t);
    }

    @Override // io.dcloud.common.DHInterface.IFrameView
    public void setNeedRender(boolean z) {
        this.f625a = z;
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameView
    public void setVisible(boolean z, boolean z2) {
        super.setVisible(z, z2);
        if (z && (getParentFrameItem() instanceof C1389c)) {
            ((C1389c) getParentFrameItem()).m998d(this);
        }
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.adapter.p028ui.AdaFrameItem
    public void startAnimator(int i) {
        chkUseCaptureAnimation(false, hashCode(), this.mSnapshot != null);
        super.startAnimator(i);
    }

    /* renamed from: t */
    void m994t() {
        m993s();
    }

    public String toString() {
        AdaWebview adaWebview = this.f636l;
        return adaWebview != null ? adaWebview.toString() : super.toString();
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.DHInterface.IFrameView
    public void transition(byte b) {
        if (this.f638n == b && b == 2) {
            m994t();
        }
    }

    /* renamed from: b */
    void m973b(ViewOptions viewOptions, AdaFrameItem adaFrameItem, AdaFrameItem adaFrameItem2, AdaFrameItem adaFrameItem3) {
        if (DeviceInfo.sDeviceSdkVer >= 11 && viewOptions.opacity != -1.0f) {
            adaFrameItem.obtainMainView().setAlpha(viewOptions.opacity);
        }
        if (viewOptions.webviewBGTransparent) {
            adaFrameItem3.setBgcolor(0);
        }
        if (viewOptions.isTabItem.booleanValue() && !PdrUtil.isEmpty(viewOptions.strTabBG)) {
            adaFrameItem.setBgcolor(PdrUtil.stringToColor(viewOptions.strTabBG));
            return;
        }
        if (viewOptions.hasBackground()) {
            adaFrameItem.setBgcolor(viewOptions.background);
        } else if (viewOptions.isTransparent()) {
            adaFrameItem2.setBgcolor(0);
            adaFrameItem3.setBgcolor(0);
            adaFrameItem.setBgcolor(0);
        }
    }

    /* renamed from: c */
    public void m976c(boolean z) {
        this.f635k.m953k();
        if (!this.isChildOfFrameView) {
            this.f635k.m936b(this);
            onPushToStack(isAutoPop());
            C1387a c1387a = this.f635k;
            if (c1387a != null) {
                if (c1387a.m940d().contains(this)) {
                    c1387a.m954l();
                } else {
                    c1387a.m942e(this);
                }
            }
        } else if (getParentFrameItem() != null) {
            this.f635k.m949h(this);
        }
        m971a(z);
    }

    /* renamed from: d */
    public void m977d(boolean z) {
        this.f647w = z;
    }

    /* renamed from: a */
    public void m968a(int i) {
        this.f642r = i;
    }

    /* renamed from: a */
    public void m971a(boolean z) {
        boolean z2 = true;
        boolean z3 = obtainMainView().getVisibility() == 0;
        setVisible(true, false);
        m990p();
        this.f641q = Boolean.TRUE;
        this.f643s = false;
        int i = obtainApp().getInt(0);
        int i2 = obtainApp().getInt(1);
        if ((i != obtainFrameOptions().width || obtainFrameOptions().height + 1 < i2) && (obtainFrameOptions().width != -1 || obtainFrameOptions().height != -1)) {
            z2 = false;
        }
        if ((z || BaseInfo.isDefaultAim) && !this.isChildOfFrameView && !z3) {
            if (z2 && PdrUtil.isEquals(getAnimOptions().mAnimType, AnimOptions.ANIM_POP_IN)) {
                AbstractC1395i.m1076a(this, 0);
            }
            if (z) {
                m993s();
                startAnimator(0);
            } else {
                m988n();
            }
        } else if (z && PdrUtil.isEquals(getAnimOptions().mAnimType, AnimOptions.ANIM_FADE_IN)) {
            m993s();
            startAnimator(0);
        } else {
            m988n();
        }
        this.f635k.m951i(this);
    }

    /* renamed from: b */
    public void m974b(boolean z) {
        this.f645u = false;
        this.mAnimationStarted = true;
        Logger.m894d(Logger.ANIMATION_TAG, "onDoneAnimation " + this);
        C1387a c1387a = this.f635k;
        if (c1387a != null) {
            this.f626b = null;
            if (c1387a.f571n.m955a() >= 1) {
                if (this.f646v) {
                    this.f635k.m936b(this);
                }
                this.f646v = true;
                if (!this.isChildOfFrameView) {
                    if (m979e()) {
                        Logger.m894d(Logger.ANIMATION_TAG, "on_Done_Animation 动画完后存在窗口入栈；" + this);
                        C1398l c1398l = this.mWindowMgr;
                        if (c1398l != null) {
                            c1398l.processEvent(IMgr.MgrType.WindowMgr, 28, this.f626b);
                        }
                    }
                    if (m978d()) {
                        Logger.m894d(Logger.ANIMATION_TAG, "on_Done_Animation 动画完后存在窗口出栈；" + this);
                        m965a(this.f627c);
                    } else {
                        ICallBack iCallBack = this.f635k.f558a;
                        if (iCallBack != null) {
                            iCallBack.onCallBack(-1, null);
                        }
                    }
                }
            }
            this.f635k.f571n.m957b(this);
            this.f627c = null;
            if (z) {
                this.f635k.m950i();
            }
        }
        if (obtainApp() == null || !obtainApp().needRefreshApp()) {
            return;
        }
        obtainApp().obtainMgrData(IMgr.MgrType.FeatureMgr, 1, new Object[]{obtainWebView(), "UI", "updateAppFrameViews", null});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    void m970a(ViewOptions viewOptions, AdaFrameItem adaFrameItem, AdaFrameItem adaFrameItem2, AdaFrameItem adaFrameItem3) {
        this.f640p = viewOptions;
        ((IWebview) adaFrameItem3).setScrollIndicator(viewOptions.getScrollIndicator());
        m973b(viewOptions, adaFrameItem, adaFrameItem2, adaFrameItem3);
    }

    /* renamed from: a */
    static void m964a(View view, int i, int i2, String str) {
        if (DeviceInfo.sDeviceSdkVer <= 10) {
            view.layout(i, i2, view.getRight() + i, view.getBottom() + i2);
        }
    }

    /* renamed from: a */
    private void m963a() {
        this.f626b = null;
        this.f627c = null;
        this.f628d = false;
    }

    /* renamed from: a */
    private void m965a(ArrayList arrayList) {
        Logger.m894d(Logger.ANIMATION_TAG, "removeFrameViewFromViewStack DoAnimation Frame=" + this + ";Will PopFrames=" + arrayList);
        this.mWindowMgr.processEvent(IMgr.MgrType.WindowMgr, 27, arrayList);
        ICallBack iCallBack = this.f635k.f558a;
        if (iCallBack != null) {
            iCallBack.onCallBack(-1, null);
        }
    }

    /* renamed from: a */
    public void m969a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = obtainMainView().getLayoutParams();
        if (layoutParams == null) {
            obtainMainView().setLayoutParams(new ViewGroup.LayoutParams(i, i2));
        } else {
            layoutParams.width = i;
            layoutParams.height = i2;
        }
    }

    /* renamed from: b */
    protected void m972b() {
        View viewM960a;
        try {
            viewM960a = m960a(obtainMainView());
        } catch (Exception e) {
            e.printStackTrace();
            viewM960a = null;
        }
        if (viewM960a != null) {
            if (viewM960a instanceof RecyclerView) {
                ((RecyclerView) viewM960a).scrollToPosition(0);
            } else {
                viewM960a.scrollTo(0, 0);
            }
        }
    }

    /* renamed from: a */
    private View m960a(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view.canScrollVertically(-1)) {
            return view;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return null;
            }
            View viewM960a = m960a(viewGroup.getChildAt(i));
            if (viewM960a != null) {
                return viewM960a;
            }
            i++;
        }
    }
}
