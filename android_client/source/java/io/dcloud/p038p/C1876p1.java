package io.dcloud.p038p;

import android.content.Context;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.p1 */
/* loaded from: classes2.dex */
public class C1876p1 {

    /* renamed from: a */
    private static volatile C1876p1 f2266a;

    private C1876p1() {
    }

    /* renamed from: a */
    public static C1876p1 m2587a() {
        if (f2266a == null) {
            synchronized (C1876p1.class) {
                if (f2266a == null) {
                    f2266a = new C1876p1();
                }
            }
        }
        return f2266a;
    }

    /* renamed from: a */
    public String m2588a(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.containsKey("com.google.android.gms.ads.APPLICATION_ID")) {
                Method declaredMethod = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient").getDeclaredMethod("getAdvertisingIdInfo", Context.class);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, context);
                Method declaredMethod2 = objInvoke.getClass().getDeclaredMethod("getId", null);
                declaredMethod2.setAccessible(true);
                return (String) declaredMethod2.invoke(objInvoke, null);
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
