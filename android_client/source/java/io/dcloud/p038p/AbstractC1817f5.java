package io.dcloud.p038p;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import io.dcloud.common.DHInterface.IAppInfo;
import io.dcloud.common.DHInterface.IOnCreateSplashView;
import io.dcloud.common.DHInterface.IWebAppRootView;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.adapter.util.ViewRect;
import io.dcloud.common.util.AppStatusBarManager;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.f5 */
/* loaded from: classes2.dex */
public abstract class AbstractC1817f5 implements IAppInfo {

    /* renamed from: m */
    AppStatusBarManager f1915m;

    /* renamed from: a */
    protected Activity f1903a = null;

    /* renamed from: b */
    protected IWebAppRootView f1904b = null;

    /* renamed from: c */
    private IOnCreateSplashView f1905c = null;

    /* renamed from: d */
    public int f1906d = 0;

    /* renamed from: e */
    public int f1907e = 0;

    /* renamed from: f */
    public int f1908f = 0;

    /* renamed from: g */
    public int f1909g = 0;

    /* renamed from: h */
    public int f1910h = 0;

    /* renamed from: i */
    protected boolean f1911i = false;

    /* renamed from: j */
    private boolean f1912j = false;

    /* renamed from: k */
    private int f1913k = 0;

    /* renamed from: l */
    ViewRect f1914l = new ViewRect();

    /* renamed from: n */
    public String f1916n = "none";

    /* renamed from: o */
    public String f1917o = null;

    /* renamed from: p */
    protected boolean f1918p = false;

    /* renamed from: q */
    protected boolean f1919q = false;

    /* renamed from: r */
    private RelativeLayout f1920r = null;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.f5$a */
    class a implements MessageHandler.IMessages {

        /* renamed from: a */
        final /* synthetic */ String f1921a;

        a(String str) {
            this.f1921a = str;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            if ("landscape".equals(this.f1921a)) {
                AbstractC1817f5.this.f1903a.setRequestedOrientation(6);
                return;
            }
            if ("landscape-primary".equals(this.f1921a)) {
                AbstractC1817f5.this.f1903a.setRequestedOrientation(0);
                return;
            }
            if ("landscape-secondary".equals(this.f1921a)) {
                AbstractC1817f5.this.f1903a.setRequestedOrientation(8);
                return;
            }
            if ("portrait".equals(this.f1921a)) {
                AbstractC1817f5.this.f1903a.setRequestedOrientation(7);
                return;
            }
            if ("portrait-primary".equals(this.f1921a)) {
                AbstractC1817f5.this.f1903a.setRequestedOrientation(1);
            } else if ("portrait-secondary".equals(this.f1921a)) {
                AbstractC1817f5.this.f1903a.setRequestedOrientation(9);
            } else {
                AbstractC1817f5.this.f1903a.setRequestedOrientation(4);
            }
        }
    }

    /* renamed from: a */
    void mo1956a(Activity activity) {
        if (this.f1915m == null) {
            this.f1915m = new AppStatusBarManager(activity, this);
        }
        this.f1903a = activity;
    }

    public int checkSelfPermission(String str, String str2) {
        return PermissionUtil.checkSelfPermission(this.f1903a, str, str2);
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void clearMaskLayerCount() {
        this.f1913k = 0;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public Activity getActivity() {
        return this.f1903a;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public ViewRect getAppViewRect() {
        return this.f1914l;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo, io.dcloud.common.DHInterface.IType_IntValue
    public int getInt(int i) {
        if (i == 0) {
            return this.f1906d;
        }
        if (i == 1) {
            return this.f1910h;
        }
        if (i != 2) {
            return -1;
        }
        return this.f1907e;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public int getMaskLayerCount() {
        return this.f1913k;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public IOnCreateSplashView getOnCreateSplashView() {
        return this.f1905c;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public int getRequestedOrientation() {
        return this.f1903a.getRequestedOrientation();
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public boolean isFullScreen() {
        return this.f1911i;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public boolean isVerticalScreen() {
        return this.f1903a.getResources().getConfiguration().orientation == 1;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public IWebAppRootView obtainWebAppRootView() {
        return this.f1904b;
    }

    public void requestPermissions(String[] strArr, int i) {
        PermissionUtil.requestPermissions(this.f1903a, strArr, i);
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void setFullScreen(boolean z) {
        if (BaseInfo.sGlobalFullScreen != z) {
            this.f1911i = z;
            AppStatusBarManager appStatusBarManager = this.f1915m;
            if (appStatusBarManager != null) {
                appStatusBarManager.setFullScreen(getActivity(), z);
            }
            updateScreenInfo(this.f1911i ? 2 : 3);
        }
        BaseInfo.sGlobalFullScreen = z;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void setMaskLayer(boolean z) {
        this.f1912j = z;
        if (z) {
            this.f1913k++;
            return;
        }
        int i = this.f1913k - 1;
        this.f1913k = i;
        if (i < 0) {
            this.f1913k = 0;
        }
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void setOnCreateSplashView(IOnCreateSplashView iOnCreateSplashView) {
        this.f1905c = iOnCreateSplashView;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void setRequestedOrientation(String str) {
        try {
            MessageHandler.sendMessage(new a(str), 48L, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void setWebAppRootView(IWebAppRootView iWebAppRootView) {
        this.f1904b = iWebAppRootView;
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void updateScreenInfo(int i) {
        if (Build.VERSION.SDK_INT >= 36 && AndroidResources.sAppTargetSdkVersion >= 36) {
            View viewFindViewById = this.f1903a.findViewById(R.id.content);
            View decorView = this.f1903a.getWindow().getDecorView();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
            if (viewFindViewById != null && (viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
                WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
                if (rootWindowInsets != null) {
                    Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
                    int i2 = insets.left;
                    marginLayoutParams.leftMargin = i2;
                    int i3 = insets.right;
                    marginLayoutParams.rightMargin = i3;
                    int i4 = insets.bottom;
                    marginLayoutParams.bottomMargin = i4;
                    layoutParams.leftMargin = i2;
                    layoutParams.rightMargin = i3;
                    layoutParams.height = i4 - insets.top;
                }
            }
            View viewFindViewById2 = this.f1903a.findViewById(R.id.navigationBarBackground);
            if (viewFindViewById2 != null) {
                if (this.f1920r == null) {
                    this.f1920r = new RelativeLayout(this.f1903a);
                }
                if (this.f1920r.getBackground() == null) {
                    this.f1920r.setBackgroundColor(Color.parseColor("#FCFCFC"));
                }
                if (this.f1920r.getParent() == null) {
                    ((ViewGroup) viewFindViewById2.getParent()).addView(this.f1920r, viewFindViewById2.getLayoutParams());
                } else {
                    this.f1920r.setLayoutParams(viewFindViewById2.getLayoutParams());
                }
            } else if (layoutParams.height > 0) {
                if (this.f1920r == null) {
                    this.f1920r = new RelativeLayout(this.f1903a);
                }
                if (this.f1920r.getBackground() == null) {
                    this.f1920r.setBackgroundColor(Color.parseColor("#FCFCFC"));
                }
                if (this.f1920r.getParent() == null) {
                    ((ViewGroup) decorView).addView(this.f1920r, layoutParams);
                } else if (this.f1920r.getParent() == decorView) {
                    this.f1920r.setLayoutParams(layoutParams);
                } else {
                    ((ViewGroup) this.f1920r.getParent()).removeView(this.f1920r);
                    ((ViewGroup) decorView).addView(this.f1920r, layoutParams);
                }
            }
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
        }
        if (!this.f1911i && this.f1908f == 0) {
            Rect rect = new Rect();
            this.f1903a.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int i5 = rect.top;
            this.f1908f = i5;
            if (i5 > 0) {
                C1370SP.setBundleData(getActivity(), BaseInfo.PDR, "StatusBarHeight", String.valueOf(this.f1908f));
            }
        }
        DisplayMetrics displayMetrics = this.f1903a.getResources().getDisplayMetrics();
        int i6 = displayMetrics.widthPixels;
        int i7 = displayMetrics.heightPixels;
        boolean z = i6 < i7;
        boolean zIsAllScreenDevice = PdrUtil.isAllScreenDevice(this.f1903a);
        if (zIsAllScreenDevice) {
            this.f1903a.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            int i8 = displayMetrics.widthPixels;
            int i9 = displayMetrics.heightPixels;
            if (i8 <= i9 || !z) {
                AppStatusBarManager appStatusBarManager = this.f1915m;
                if (appStatusBarManager != null && !appStatusBarManager.isFullScreenOrImmersive()) {
                    i9 -= this.f1908f;
                }
                i7 = i9;
                boolean z2 = PdrUtil.isNavigationBarExist(this.f1903a) && !this.f1918p;
                int navigationBarHeight = PdrUtil.getNavigationBarHeight(this.f1903a);
                if (this.f1903a.getResources().getConfiguration().orientation == 1) {
                    if (z2) {
                        i7 -= navigationBarHeight;
                    }
                } else if (z2) {
                    i6 = i8 - navigationBarHeight;
                }
                i6 = i8;
            }
        }
        this.f1907e = i7;
        if (i == 2) {
            if (this.f1919q) {
                View viewFindViewById3 = this.f1903a.findViewById(R.id.content);
                this.f1906d = viewFindViewById3.getMeasuredWidth();
                this.f1910h = viewFindViewById3.getMeasuredHeight();
            } else {
                this.f1906d = i6;
                this.f1910h = i7;
            }
        } else if (i == 1) {
            this.f1906d = i6;
            if (zIsAllScreenDevice) {
                this.f1910h = i7;
            } else {
                this.f1910h = i7 - (this.f1915m.isFullScreenOrImmersive() ? 0 : this.f1908f);
            }
        } else {
            IWebAppRootView iWebAppRootView = this.f1904b;
            if (iWebAppRootView != null) {
                this.f1906d = iWebAppRootView.obtainMainView().getWidth();
                this.f1910h = this.f1904b.obtainMainView().getHeight();
            } else {
                this.f1906d = i6;
                this.f1910h = i7;
            }
        }
        int i10 = this.f1907e;
        int i11 = this.f1910h;
        if (i10 < i11) {
            this.f1907e = i11;
        }
        this.f1914l.onScreenChanged(this.f1906d, i11);
    }

    /* renamed from: a */
    public void m2002a(int i) {
        if (Build.VERSION.SDK_INT >= 36 && AndroidResources.sAppTargetSdkVersion >= 36) {
            try {
                if (this.f1920r == null) {
                    this.f1920r = new RelativeLayout(this.f1903a);
                }
                RelativeLayout relativeLayout = this.f1920r;
                if (relativeLayout != null) {
                    relativeLayout.setBackgroundColor(i);
                    return;
                }
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        this.f1903a.getWindow().setNavigationBarColor(i);
    }

    @Override // io.dcloud.common.DHInterface.IAppInfo
    public void setRequestedOrientation(int i) {
        this.f1903a.setRequestedOrientation(i);
    }
}
