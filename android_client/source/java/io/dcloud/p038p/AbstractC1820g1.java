package io.dcloud.p038p;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.g1 */
/* loaded from: classes2.dex */
public abstract class AbstractC1820g1 {

    /* renamed from: a */
    private static String f1944a;

    /* renamed from: b */
    private static String f1945b;

    /* renamed from: a */
    public static String m2023a() {
        if (TextUtils.isEmpty(f1945b)) {
            try {
                f1945b = m2024a("@\\ED=XD][Z]F\\AEM");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f1945b;
    }

    /* renamed from: b */
    public static String m2025b() {
        if (TextUtils.isEmpty(f1944a)) {
            try {
                f1944a = m2024a("LKdg}l.:\"8V9+>88");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f1944a;
    }

    /* renamed from: a */
    private static String m2024a(String str) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes("GBK");
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] ^ 8);
        }
        return new String(bytes, "GBK");
    }
}
