package io.dcloud.sdk.core.util;

import android.content.Context;
import android.util.Base64;
import io.dcloud.p038p.AbstractC1787b3;
import io.dcloud.p038p.AbstractC1797d;
import io.dcloud.p038p.AbstractC1816f4;
import io.dcloud.p038p.AbstractC1831h5;
import io.dcloud.p038p.AbstractC1857m0;
import io.dcloud.p038p.AbstractC1860m3;
import io.dcloud.p038p.AbstractC1915v4;
import io.dcloud.p038p.C1866n3;
import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class RequestUtils {
    public static String get(Context context, String str) {
        return AbstractC1816f4.m2000a(context, "dcloud-ads", str);
    }

    public static String getDid(Context context) {
        return AbstractC1915v4.m2795a(context, true, true);
    }

    public static String getOid(Context context) {
        return C1866n3.m2509a().m2513c(context);
    }

    public static String getPost(String str, String str2, String str3) {
        return Base64.encodeToString(AbstractC1797d.m1843b(AbstractC1831h5.m2171a(str), str2, str3), 2);
    }

    public static byte[] httpGet(String str, HashMap<String, String> map) {
        return AbstractC1860m3.m2463a(str, (HashMap) map, true);
    }

    public static byte[] httpPost(String str, String str2, HashMap<String, String> map) {
        return AbstractC1860m3.m2459a(str, str2, map);
    }

    /* renamed from: mc */
    public static String m3199mc(Context context) {
        return AbstractC1857m0.m2440a(context);
    }

    public static void postMessage(Runnable runnable) {
        AbstractC1787b3.m1766a().post(runnable);
    }

    public static void save(Context context, String str, String str2) {
        AbstractC1816f4.m2001a(context, "dcloud-ads", str, str2);
    }
}
