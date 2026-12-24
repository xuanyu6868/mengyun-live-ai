package io.dcloud.p038p;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.IWaiter;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.language.LanguageUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.feature.p034gg.AolFeatureImplMgr;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.l */
/* loaded from: classes2.dex */
public abstract class AbstractC1850l {

    /* renamed from: a */
    private static Class f2139a;

    /* renamed from: a */
    public static void m2367a(Application application) {
        IWaiter iWaiterM2370b = m2370b();
        if (iWaiterM2370b != null) {
            iWaiterM2370b.doForFeature("onAppCreate", application);
        }
    }

    /* renamed from: b */
    private static IWaiter m2370b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (m2371c()) {
            try {
                Object objInvoke = f2139a.getMethod("self", null).invoke(null, null);
                if (objInvoke instanceof IWaiter) {
                    return (IWaiter) objInvoke;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m2371c() {
        if (f2139a != null) {
            return true;
        }
        try {
            int i = AolFeatureImplMgr.f1016a;
            f2139a = AolFeatureImplMgr.class;
        } catch (Exception unused) {
        }
        return f2139a != null;
    }

    /* renamed from: a */
    public static void m2368a(Context context) {
        IWaiter iWaiterM2370b = m2370b();
        DeviceInfo.sApplicationContext = context;
        if (iWaiterM2370b != null) {
            iWaiterM2370b.doForFeature("onAppAttachBaseContext", context);
        }
    }

    /* renamed from: a */
    public static Object m2366a(Context context, String str, String str2, Object obj) {
        IWaiter iWaiterM2370b;
        if (SDK.isUniMPSDK()) {
            return null;
        }
        if ((!PdrUtil.checkIntl() || ((PdrUtil.checkIntl() && LanguageUtil.getDeviceDefCountry().equalsIgnoreCase(C1839j0.m2209c().decryptStr("GJ", (byte) 4))) || (PdrUtil.checkIntl() && m2369a()))) && (iWaiterM2370b = m2370b()) != null) {
            return iWaiterM2370b.doForFeature(str2, new Object[]{context, str, obj});
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m2369a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        IWaiter iWaiterM2370b = m2370b();
        if (iWaiterM2370b != null) {
            return ((Boolean) iWaiterM2370b.doForFeature("adc", null)).booleanValue();
        }
        return false;
    }

    /* renamed from: a */
    public static View m2365a(Activity activity, ICallBack iCallBack, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        IWaiter iWaiterM2370b = m2370b();
        if (iWaiterM2370b != null) {
            return (View) iWaiterM2370b.doForFeature("onCreateAdSplash", new Object[]{activity, iCallBack, str});
        }
        return null;
    }
}
