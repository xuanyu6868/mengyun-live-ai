package io.dcloud.p038p;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.common.callercontext.ContextChain;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.feature.p034gg.AolSplashUtil;
import io.dcloud.feature.p034gg.dcloud.ADHandler;
import io.dcloud.feature.p034gg.dcloud.GGSplashView;
import io.dcloud.feature.p035ui.navigator.QueryNotchTool;
import io.dcloud.p038p.C1855l4;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.entry.SplashAOLConfig;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.inters.DCIntAOL;
import io.dcloud.sdk.core.p039v3.inters.DCIntAOLListener;
import io.dcloud.sdk.core.p039v3.inters.DCIntAOLLoadListener;
import io.dcloud.sdk.core.p039v3.p045sp.DCSplashAOLLoadListener;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import io.dcloud.sdk.core.util.Const;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.v */
/* loaded from: classes2.dex */
public class C1910v extends C1855l4 {

    /* renamed from: E */
    private boolean f2391E;

    /* renamed from: F */
    private int f2392F;

    /* renamed from: G */
    private String f2393G;

    /* renamed from: H */
    private boolean f2394H;

    /* renamed from: I */
    InterfaceC1849k4 f2395I;

    /* renamed from: J */
    private String f2396J;

    /* renamed from: K */
    private String f2397K;

    /* renamed from: L */
    private boolean f2398L;

    /* renamed from: M */
    private boolean f2399M;

    /* renamed from: N */
    GGSplashView f2400N;

    /* renamed from: O */
    long f2401O;

    /* renamed from: P */
    private long f2402P;

    /* renamed from: Q */
    DCIntAOL f2403Q;

    /* renamed from: R */
    private boolean f2404R;

    /* renamed from: S */
    private boolean f2405S;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v$b */
    class b implements AOLLoader.VAOLInteractionListener {
        b() {
        }

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
        public void onClick() {
        }

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
        public void onClose() {
            C1910v.this.m2763u();
        }

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
        public void onPaidGet(long j, String str, int i) {
        }

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
        public void onShow() {
        }

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
        public void onShowError(int i, String str) {
            C1910v.this.m2763u();
        }

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
        public void onSkip() {
            C1910v.this.m2763u();
        }

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
        public void onVideoPlayEnd() {
            C1910v.this.m2763u();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v$c */
    class c implements DCIntAOLListener {
        c() {
        }

        @Override // io.dcloud.sdk.core.p039v3.inters.DCIntAOLListener
        public void onClick() {
        }

        @Override // io.dcloud.sdk.core.p039v3.inters.DCIntAOLListener
        public void onClose() {
            AolSplashUtil.setShowInterstitialAd(false);
        }

        @Override // io.dcloud.sdk.core.p039v3.inters.DCIntAOLListener
        public void onShow() {
            AolSplashUtil.setShowInterstitialAd(true);
        }

        @Override // io.dcloud.sdk.core.p039v3.inters.DCIntAOLListener
        public void onShowError(int i, String str) {
            AolSplashUtil.setShowInterstitialAd(false);
        }

        @Override // io.dcloud.sdk.core.p039v3.inters.DCIntAOLListener
        public void onSkip() {
        }

        @Override // io.dcloud.sdk.core.p039v3.inters.DCIntAOLListener
        public void onVideoPlayEnd() {
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v$d */
    class d implements DCIntAOLLoadListener {
        d() {
        }

        @Override // io.dcloud.sdk.core.p039v3.base.DCBaseAOLLoadListener
        public void onError(int i, String str, JSONArray jSONArray) {
            C1910v.this.f2404R = true;
        }

        @Override // io.dcloud.sdk.core.p039v3.inters.DCIntAOLLoadListener
        public void onInterstitialAOLLoad() {
            C1910v.this.f2404R = true;
            if (!C1910v.this.f2405S || C1910v.this.f2402P <= 0 || C1910v.this.f2402P <= SystemClock.elapsedRealtime()) {
                return;
            }
            C1910v c1910v = C1910v.this;
            c1910v.f2403Q.show(c1910v.mo2260a());
        }
    }

    public C1910v(Activity activity) {
        super(activity, 1);
        this.f2391E = false;
        this.f2392F = 0;
        this.f2393G = "";
        this.f2394H = false;
        this.f2396J = "";
        this.f2397K = "";
        this.f2398L = false;
        this.f2399M = false;
        this.f2401O = 0L;
        this.f2402P = 0L;
        this.f2404R = false;
        this.f2405S = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m2763u() {
        GGSplashView gGSplashView = this.f2400N;
        if (gGSplashView != null) {
            gGSplashView.onFinishShow();
        }
    }

    /* renamed from: v */
    public void m2769v() {
        this.f2404R = false;
        if (TextUtils.isEmpty(this.f2393G) || AolSplashUtil.isShowingInterstitialAd()) {
            return;
        }
        DCloudAOLSlot dCloudAOLSlotBuild = new DCloudAOLSlot.Builder().adpid(this.f2393G).build();
        DCIntAOL dCIntAOL = new DCIntAOL(mo2260a());
        this.f2403Q = dCIntAOL;
        dCIntAOL.setInterstitialAOLListener(new c());
        this.f2403Q.load(dCloudAOLSlotBuild, new d());
    }

    /* renamed from: w */
    public void m2770w() {
        if (this.f2404R) {
            DCIntAOL dCIntAOL = this.f2403Q;
            if (dCIntAOL == null || !dCIntAOL.isValid()) {
                return;
            }
            this.f2403Q.show(mo2260a());
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.f2392F;
        if (i <= 0) {
            i = 2500;
        }
        this.f2402P = jElapsedRealtime + i;
        this.f2405S = true;
    }

    @Override // io.dcloud.p038p.C1855l4
    /* renamed from: b */
    protected void mo2430b(final RelativeLayout relativeLayout, final FrameLayout.LayoutParams layoutParams) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.v$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2749c(relativeLayout, layoutParams);
            }
        });
    }

    @Override // io.dcloud.p038p.C1939z4, io.dcloud.p038p.C1796c5, io.dcloud.p038p.AbstractC1922x
    /* renamed from: c */
    protected void mo1839c(List list) {
        super.mo1839c(list);
    }

    @Override // io.dcloud.p038p.C1855l4, io.dcloud.p038p.AbstractRunnableC1843j4
    /* renamed from: c */
    protected int mo2239c() {
        if (this.f2398L) {
            return 3;
        }
        return super.mo2239c();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v$a */
    class a extends C1855l4.b {

        /* renamed from: d */
        final /* synthetic */ boolean f2406d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z) {
            super();
            this.f2406d = z;
        }

        @Override // io.dcloud.p038p.C1855l4.b, io.dcloud.p038p.C1791c0.d
        /* renamed from: a */
        public void mo1799a(JSONArray jSONArray) {
            if (jSONArray == null || jSONArray.length() <= 0) {
                return;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString("action", "").equals("redPackage")) {
                    C1910v.this.m2431b(jSONObjectOptJSONObject);
                }
            }
        }

        @Override // io.dcloud.p038p.C1855l4.b, io.dcloud.p038p.C1791c0.d, io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1797a(JSONObject jSONObject) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (jSONObject == null || jSONObject.length() == 0) {
                C1910v.this.mo2233a(-5001, AOLErrorUtil.getErrorMsg(-5001));
                return;
            }
            SplashAOLConfig splashAOLConfigM2432t = C1910v.this.m2432t();
            InterfaceC1849k4 interfaceC1849k4 = C1910v.this.f2395I;
            if (interfaceC1849k4 != null) {
                try {
                    interfaceC1849k4.mo2362a(jSONObject);
                    splashAOLConfigM2432t = C1910v.this.f2395I.mo2364b();
                    if (!C1910v.this.f2395I.mo2363a()) {
                        super.mo1796a(-5000, "");
                        return;
                    }
                } catch (Exception unused) {
                }
                if (!AbstractC1862n.m2490d(C1910v.this.mo2260a())) {
                    super.mo1796a(-5000, "");
                    return;
                }
            }
            if (splashAOLConfigM2432t != null) {
                C1910v.this.m2236a(new DCloudAOLSlot.Builder().height(splashAOLConfigM2432t.getHeight()).width(splashAOLConfigM2432t.getWidth()).build());
            }
            if (this.f2406d && C1804e.m1872b().m1878c().contains(Const.TYPE_HW)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cfgs");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    int i = 0;
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString(ContextChain.TAG_PRODUCT).equals(Const.TYPE_HW)) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                    }
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            jSONArrayOptJSONArray.remove(((Integer) obj).intValue());
                        }
                        try {
                            jSONObject.put("cfgs", jSONArrayOptJSONArray);
                        } catch (JSONException unused2) {
                        }
                    }
                }
            }
            super.mo1797a(jSONObject);
        }

        @Override // io.dcloud.p038p.C1855l4.b, io.dcloud.p038p.C1791c0.d, io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1796a(int i, String str) {
            super.mo1796a(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m2749c(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams) {
        InterfaceC1925x2 interfaceC1925x2 = this.f1692s;
        if (interfaceC1925x2 instanceof InterfaceC1849k4) {
            ((InterfaceC1849k4) interfaceC1925x2).redBag(relativeLayout, layoutParams);
        }
    }

    @Override // io.dcloud.p038p.C1939z4, io.dcloud.p038p.C1796c5, io.dcloud.p038p.AbstractC1922x
    /* renamed from: a */
    protected void mo1833a(int i, String str, JSONArray jSONArray) {
        super.mo1833a(i, str, jSONArray);
    }

    /* renamed from: a */
    public void m2767a(SplashAOLConfig splashAOLConfig, DCSplashAOLLoadListener dCSplashAOLLoadListener, boolean z) {
        this.f2400N = null;
        this.f2398L = z;
        m2234a(new a(z));
        m2741a(dCSplashAOLLoadListener, z);
        this.f2401O = SystemClock.elapsedRealtime();
        this.f2391E = false;
        this.f2399M = false;
        super.m2429a(splashAOLConfig, this.f2395I);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v$e */
    class e implements InterfaceC1849k4 {

        /* renamed from: a */
        final /* synthetic */ DCSplashAOLLoadListener f2411a;

        /* renamed from: b */
        final /* synthetic */ boolean f2412b;

        e(DCSplashAOLLoadListener dCSplashAOLLoadListener, boolean z) {
            this.f2411a = dCSplashAOLLoadListener;
            this.f2412b = z;
        }

        @Override // io.dcloud.p038p.InterfaceC1849k4
        /* renamed from: a */
        public void mo2362a(JSONObject jSONObject) {
            if (jSONObject != null) {
                try {
                    C1910v.this.f2394H = jSONObject.optInt("fs", 0) == 1;
                    C1910v.this.f2396J = jSONObject.optString("fr");
                    C1910v.this.f2397K = jSONObject.optString("frt");
                    if (jSONObject.has("cpadpid")) {
                        C1910v.this.f2393G = jSONObject.optString("cpadpid");
                        C1910v.this.f2392F = jSONObject.optInt("fwt");
                        C1910v c1910v = C1910v.this;
                        c1910v.f2392F = c1910v.f2392F <= 0 ? 2500 : C1910v.this.f2392F;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // io.dcloud.p038p.InterfaceC1849k4
        /* renamed from: b */
        public SplashAOLConfig mo2364b() {
            return new SplashAOLConfig.Builder().width(m2772a((Context) C1910v.this.f2090c)).height(C1910v.this.f2394H ? m2771a(C1910v.this.f2090c) : (m2771a(C1910v.this.f2090c) / 20) * 17).build();
        }

        @Override // io.dcloud.p038p.InterfaceC1925x2
        public void onError(int i, String str, JSONArray jSONArray) {
            C1910v.this.f2391E = true;
            C1910v.this.f2399M = false;
            C1910v.this.m1837a(false);
            DCSplashAOLLoadListener dCSplashAOLLoadListener = this.f2411a;
            if (dCSplashAOLLoadListener != null) {
                dCSplashAOLLoadListener.onError(i, str, jSONArray);
            }
        }

        @Override // io.dcloud.p038p.InterfaceC1925x2
        public void onLoaded() {
            C1910v.this.f2391E = true;
            C1910v.this.f2399M = true;
            C1910v.this.m1837a(false);
            DCSplashAOLLoadListener dCSplashAOLLoadListener = this.f2411a;
            if (dCSplashAOLLoadListener != null) {
                dCSplashAOLLoadListener.onSplashAOLLoad();
            }
        }

        @Override // io.dcloud.p038p.InterfaceC1849k4
        public void redBag(View view, FrameLayout.LayoutParams layoutParams) {
            DCSplashAOLLoadListener dCSplashAOLLoadListener = this.f2411a;
            if (dCSplashAOLLoadListener != null) {
                dCSplashAOLLoadListener.redBag(view, layoutParams);
            }
        }

        /* renamed from: a */
        private int m2771a(Activity activity) {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            return (PdrUtil.hasNavBar(activity) && PdrUtil.isNavigationBarShowing(activity)) ? i - PdrUtil.getNavigationBarHeight(activity) : i;
        }

        /* renamed from: a */
        private int m2772a(Context context) {
            return context.getResources().getDisplayMetrics().widthPixels;
        }

        @Override // io.dcloud.p038p.InterfaceC1849k4
        /* renamed from: a */
        public boolean mo2363a() {
            if (!ADHandler.SplashAdIsEnable(C1910v.this.mo2260a()).booleanValue()) {
                return false;
            }
            boolean z = this.f2412b;
            if (z) {
                return z && "1".equals(C1910v.this.f2396J);
            }
            return true;
        }
    }

    @Override // io.dcloud.p038p.C1855l4
    /* renamed from: a */
    public void mo2428a(ViewGroup viewGroup) {
        m1836a(new b());
        super.mo2428a(viewGroup);
    }

    /* renamed from: a */
    public void m2766a(View view) {
        GGSplashView gGSplashView;
        if ((this.f1693t == null || !C1804e.m1872b().m1877c(this.f1693t.getType()).equals(Const.PROVIDER_TYPE_GLOBAL)) && (gGSplashView = this.f2400N) != null) {
            gGSplashView.onWillCloseSplash();
        }
    }

    /* renamed from: a */
    public View m2764a(Activity activity, String str, ICallBack iCallBack) {
        if (!this.f2391E || !this.f2399M) {
            return null;
        }
        if (this.f2400N == null) {
            GGSplashView gGSplashView = new GGSplashView(activity);
            this.f2400N = gGSplashView;
            gGSplashView.showAd(this);
        }
        if (this.f2394H) {
            this.f2400N.getBottomIcon().setVisibility(8);
        }
        this.f2400N.setPullTime(this.f2401O);
        this.f2400N.setAppid(str);
        this.f2400N.setCallBack(iCallBack);
        return this.f2400N;
    }

    /* renamed from: a */
    public void m2765a(final Activity activity, String str, final ViewGroup viewGroup) {
        m2769v();
        if (this.f2391E && this.f2399M) {
            m2764a(activity, str, new ICallBack() { // from class: io.dcloud.p.v$$ExternalSyntheticLambda1
                @Override // io.dcloud.common.DHInterface.ICallBack
                public final Object onCallBack(int i, Object obj) {
                    return this.f$0.m2736a(viewGroup, activity, i, obj);
                }
            });
            viewGroup.addView(this.f2400N);
            if (BaseInfo.sGlobalFullScreen) {
                return;
            }
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.flags |= 1024;
            if (QueryNotchTool.hasNotchInScreen(activity) && Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
            return;
        }
        m2770w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ Object m2736a(ViewGroup viewGroup, Activity activity, int i, Object obj) {
        viewGroup.removeView(this.f2400N);
        if (!BaseInfo.sGlobalFullScreen) {
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.flags &= -1025;
            if (QueryNotchTool.hasNotchInScreen(activity) && Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 0;
            }
            window.setAttributes(attributes);
        }
        m2770w();
        return null;
    }

    /* renamed from: a */
    public boolean m2768a(long j) throws NumberFormatException {
        long j2;
        try {
            j2 = Long.parseLong(this.f2397K);
        } catch (Exception unused) {
            j2 = 0;
        }
        if (j2 <= 0) {
            j2 = 180000;
        }
        return j + j2 < SystemClock.elapsedRealtime() && ("1".equals(this.f2396J) || !TextUtils.isEmpty(this.f2393G));
    }

    /* renamed from: a */
    private void m2741a(DCSplashAOLLoadListener dCSplashAOLLoadListener, boolean z) {
        this.f2395I = new e(dCSplashAOLLoadListener, z);
    }
}
