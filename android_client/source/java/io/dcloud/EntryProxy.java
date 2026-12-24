package io.dcloud;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.CookieSyncManager;
import android.widget.FrameLayout;
import com.dcloud.android.widget.toast.ToastCompat;
import io.dcloud.application.DCLoudApplicationImpl;
import io.dcloud.common.DHInterface.ICore;
import io.dcloud.common.DHInterface.IOnCreateSplashView;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.core.p030ui.DCKeyboardManager;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.RuningAcitvityUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.p038p.C1890r3;
import java.util.ArrayList;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class EntryProxy {

    /* renamed from: d */
    public static boolean f364d = false;

    /* renamed from: e */
    private static EntryProxy f365e;

    /* renamed from: a */
    private ArrayList f366a = new ArrayList(1);

    /* renamed from: b */
    boolean f367b = false;

    /* renamed from: c */
    C1890r3 f368c = null;

    private EntryProxy() {
    }

    private void clearData() {
        Logger.m894d("EntryProxy", " clearData");
        f365e = null;
        f364d = false;
        this.f367b = false;
        AndroidResources.clearData();
        BaseInfo.clearData();
        this.f368c = null;
    }

    public static EntryProxy getInstnace() {
        return f365e;
    }

    public static EntryProxy init(Activity activity, ICore.ICoreStatusListener iCoreStatusListener) {
        f364d = true;
        Context applicationContext = activity.getApplicationContext();
        DCLoudApplicationImpl.self().setContext(applicationContext);
        AndroidResources.initAndroidResources(applicationContext);
        EntryProxy entryProxy = f365e;
        if (entryProxy != null) {
            entryProxy.f368c.m2630a().setmCoreListener(iCoreStatusListener);
            if (f365e.f368c.m2637b() != applicationContext) {
                f365e.destroy(activity);
            }
        }
        if (f365e == null) {
            f365e = new EntryProxy();
            CookieSyncManager.createInstance(applicationContext);
            f365e.f368c = new C1890r3(applicationContext, iCoreStatusListener);
        }
        f365e.f366a.add(activity);
        return f365e;
    }

    public void destroy(Activity activity) {
        onStop(activity);
    }

    public boolean didCreate() {
        return this.f367b;
    }

    public ICore getCoreHandler() {
        C1890r3 c1890r3 = this.f368c;
        if (c1890r3 != null) {
            return c1890r3.m2630a();
        }
        return null;
    }

    public Activity getEntryActivity() {
        if (this.f366a.size() > 0) {
            return (Activity) this.f366a.get(0);
        }
        return null;
    }

    public boolean onActivityExecute(Activity activity, ISysEventListener.SysEventType sysEventType, Object obj) {
        C1890r3 c1890r3 = this.f368c;
        if (c1890r3 != null) {
            return c1890r3.m2635a(activity, sysEventType, obj);
        }
        return false;
    }

    public void onConfigurationChanged(Activity activity, int i) {
        C1890r3 c1890r3 = this.f368c;
        if (c1890r3 != null) {
            c1890r3.m2632a(activity, i);
        }
    }

    @Deprecated
    public boolean onCreate(Bundle bundle, FrameLayout frameLayout, SDK.IntegratedMode integratedMode, IOnCreateSplashView iOnCreateSplashView) {
        return onCreate(bundle, integratedMode, iOnCreateSplashView);
    }

    public void onNewIntent(Activity activity, Intent intent) {
        C1890r3 c1890r3 = this.f368c;
        if (c1890r3 != null) {
            c1890r3.m2633a(activity, intent);
        }
    }

    public void onPause(Activity activity) {
        C1890r3 c1890r3 = this.f368c;
        if (c1890r3 != null) {
            c1890r3.m2631a(activity);
        }
        CookieSyncManager.getInstance().stopSync();
    }

    public void onResume(Activity activity) {
        C1890r3 c1890r3 = this.f368c;
        if (c1890r3 != null) {
            c1890r3.m2638b(activity);
        }
        CookieSyncManager.getInstance().startSync();
    }

    public void onStop(Activity activity) {
        try {
            DCKeyboardManager.getInstance().onStop();
            RuningAcitvityUtil.isRuningActivity = false;
            BaseInfo.isFirstRun = false;
            this.f366a.remove(activity);
            if (this.f366a.size() == 0) {
                C1890r3 c1890r3 = this.f368c;
                if (c1890r3 == null) {
                    clearData();
                } else if (c1890r3.m2639c(activity)) {
                    clearData();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated
    public boolean onCreate(Bundle bundle, SDK.IntegratedMode integratedMode, IOnCreateSplashView iOnCreateSplashView) {
        return onCreate((Activity) this.f366a.get(r0.size() - 1), bundle, integratedMode, iOnCreateSplashView);
    }

    public boolean onCreate(Activity activity, Bundle bundle, SDK.IntegratedMode integratedMode, IOnCreateSplashView iOnCreateSplashView) {
        RuningAcitvityUtil.isRuningActivity = true;
        DCKeyboardManager.getInstance().onCreate(activity);
        AndroidResources.initAndroidResources(activity.getBaseContext());
        this.f368c.m2634a(activity, bundle, integratedMode, iOnCreateSplashView);
        if (BaseInfo.SyncDebug && !activity.getPackageName().equals(activity.getResources().getString(PdrR.DCLOUD_PACKAGE_NAME_BASE))) {
            ToastCompat.makeText((Context) activity, PdrR.DCLOUD_SYNC_DEBUD_MESSAGE, 0).show();
        }
        return true;
    }

    @Deprecated
    public boolean onCreate(Bundle bundle) {
        return onCreate(bundle, (FrameLayout) null, (SDK.IntegratedMode) null, (IOnCreateSplashView) null);
    }

    public static EntryProxy init(Activity activity) {
        return init(activity, null);
    }
}
