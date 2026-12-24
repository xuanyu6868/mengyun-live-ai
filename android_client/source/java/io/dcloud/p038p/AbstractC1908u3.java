package io.dcloud.p038p;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import io.dcloud.sdk.core.DCloudAOLManager;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.u3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1908u3 extends DCloudAOLManager {
    /* renamed from: a */
    public static void m2733a(Context context, DCloudAOLManager.InitConfig initConfig, InterfaceC1906u1 interfaceC1906u1) {
        if (context == null || initConfig == null) {
            throw new NullPointerException("context or config is null");
        }
        if (((context instanceof Activity) || (context instanceof Application)) && !DCloudAOLManager.f2774c.get()) {
            DCloudAOLManager.f2774c.set(true);
            if (DCloudAOLManager.f2773b == null) {
                C1893s0 c1893s0M2671d = C1893s0.m2671d();
                c1893s0M2671d.m2677b(context);
                c1893s0M2671d.m2675a(initConfig);
                c1893s0M2671d.m2674a(interfaceC1906u1);
                DCloudAOLManager.f2773b = c1893s0M2671d;
                c1893s0M2671d.m2679e();
                c1893s0M2671d.m2673a(context);
            }
        }
    }

    /* renamed from: a */
    public static boolean m2734a() {
        return C1804e.m1872b().m1878c().size() > 1;
    }
}
