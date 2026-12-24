package io.dcloud.p038p;

import android.content.Context;
import android.text.TextUtils;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.sdk.core.DCloudAOLManager;
import java.lang.reflect.Field;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.m0 */
/* loaded from: classes2.dex */
public abstract class AbstractC1857m0 {
    /* renamed from: a */
    public static Object m2439a() throws NoSuchFieldException, SecurityException {
        try {
            String str = BaseInfo.sGlobalUserAgent;
            Field declaredField = BaseInfo.class.getDeclaredField("sBaseVersion");
            declaredField.setAccessible(true);
            return declaredField.get(BaseInfo.class);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return DCloudAOLManager.getVersion();
        }
    }

    /* renamed from: c */
    public static int m2442c() {
        return 0;
    }

    /* renamed from: b */
    public static String m2441b() {
        try {
            return Locale.forLanguageTag((String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.locale")).getCountry();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m2440a(Context context) {
        String string;
        String packageName = context.getPackageName();
        try {
            string = context.getPackageManager().getApplicationInfo(packageName, 128).metaData.getString("DCLOUD_STREAMAPP_CHANNEL");
        } catch (Exception unused) {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        return packageName + "|" + C1893s0.m2671d().m2676b().getAppId() + "|" + C1893s0.m2671d().m2676b().getAdId();
    }
}
