package io.dcloud.p038p;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ICore;
import io.dcloud.common.DHInterface.IOnCreateSplashView;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.feature.internal.sdk.SDK;
import java.io.File;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.r3 */
/* loaded from: classes2.dex */
public class C1890r3 {

    /* renamed from: a */
    Context f2307a;

    /* renamed from: b */
    C1851l0 f2308b;

    /* renamed from: c */
    private long f2309c = 0;

    public C1890r3(Context context, ICore.ICoreStatusListener iCoreStatusListener) {
        this.f2308b = null;
        this.f2307a = context;
        this.f2308b = C1851l0.m2372a(context, iCoreStatusListener);
    }

    /* renamed from: a */
    public void m2634a(Activity activity, Bundle bundle, SDK.IntegratedMode integratedMode, IOnCreateSplashView iOnCreateSplashView) {
        Bundle extras;
        if (iOnCreateSplashView != null && integratedMode != SDK.IntegratedMode.WEBAPP && integratedMode != SDK.IntegratedMode.WEBVIEW) {
            iOnCreateSplashView.onCreateSplash(null);
        }
        this.f2308b.m2383a(activity, bundle, integratedMode);
        Intent intent = activity.getIntent();
        String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("appid");
        if (PdrUtil.isEmpty(string)) {
            string = BaseInfo.sDefaultBootApp;
        }
        if (SDK.isUniMPSDK()) {
            m2629a(activity, (Intent) null, (IOnCreateSplashView) null, string);
        } else if (m2636a(intent, string) && BaseInfo.sRuntimeMode == null) {
            m2629a(activity, activity.getIntent(), (IOnCreateSplashView) null, string);
        }
    }

    /* renamed from: b */
    public void m2638b(Activity activity) {
        this.f2309c = System.currentTimeMillis();
        Logger.m900i("onResume resumeTime=" + this.f2309c);
        this.f2308b.m2387c(activity);
    }

    /* renamed from: c */
    public boolean m2639c(Activity activity) {
        Logger.m900i("onStop");
        if (!this.f2308b.m2388d(activity)) {
            return false;
        }
        this.f2308b = null;
        return true;
    }

    /* renamed from: b */
    public Context m2637b() {
        return this.f2307a;
    }

    /* renamed from: a */
    boolean m2636a(Intent intent, String str) {
        boolean booleanExtra = intent.getBooleanExtra(IntentConst.WEBAPP_ACTIVITY_HAS_STREAM_SPLASH, false);
        if (booleanExtra) {
            if (TextUtils.isEmpty(str)) {
                str = intent.getStringExtra("appid");
            }
            String str2 = BaseInfo.sCacheFsAppsPath + str + "/www/";
            if (new File(str2).exists()) {
                File file = new File(str2 + "/manifest.json");
                if (file.exists() && file.length() > 0) {
                    return true;
                }
            }
            if (intent.hasExtra(IntentConst.DIRECT_PAGE) && BaseInfo.isWap2AppAppid(str)) {
                return true;
            }
        }
        return !booleanExtra;
    }

    /* renamed from: a */
    public IApp m2629a(Activity activity, Intent intent, IOnCreateSplashView iOnCreateSplashView, String str) {
        String strObtainArgs = IntentConst.obtainArgs(intent, str);
        Logger.m900i("onStart appid=" + str + ";intentArgs=" + strObtainArgs);
        if (iOnCreateSplashView == null) {
            this.f2308b.m2384a(activity, str, strObtainArgs);
            return null;
        }
        return this.f2308b.m2380a(activity, str, strObtainArgs, iOnCreateSplashView);
    }

    /* renamed from: a */
    public boolean m2635a(Activity activity, ISysEventListener.SysEventType sysEventType, Object obj) {
        if (!m2636a(activity.getIntent(), (String) null) && !"all".equalsIgnoreCase(BaseInfo.sSplashExitCondition)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f2309c;
        if (jCurrentTimeMillis - j > 500) {
            return this.f2308b.onActivityExecute(activity, sysEventType, obj);
        }
        return j > 0 && sysEventType == ISysEventListener.SysEventType.onKeyUp;
    }

    /* renamed from: a */
    public void m2631a(Activity activity) {
        Logger.m900i("onPause");
        this.f2308b.m2386b(activity);
        this.f2309c = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m2633a(Activity activity, Intent intent) {
        Bundle extras;
        String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("appid");
        String strObtainArgs = IntentConst.obtainArgs(intent, string);
        if (!PdrUtil.isEmpty(string)) {
            this.f2308b.m2381a(activity, string, strObtainArgs, activity instanceof IOnCreateSplashView ? (IOnCreateSplashView) activity : null, intent.getBooleanExtra(IntentConst.EXE_NEW_INTENT, true));
        } else {
            this.f2308b.onActivityExecute(activity, ISysEventListener.SysEventType.onNewIntent, strObtainArgs);
        }
    }

    /* renamed from: a */
    public void m2632a(Activity activity, int i) {
        Logger.m901i(Logger.LAYOUT_TAG, "onConfigurationChanged pConfig=" + i);
        this.f2308b.onActivityExecute(activity, ISysEventListener.SysEventType.onConfigurationChanged, 1);
    }

    /* renamed from: a */
    public ICore m2630a() {
        return this.f2308b;
    }
}
