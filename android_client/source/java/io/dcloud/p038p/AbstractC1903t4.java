package io.dcloud.p038p;

import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.t4 */
/* loaded from: classes2.dex */
public abstract class AbstractC1903t4 {
    /* renamed from: a */
    public static byte[] m2719a(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] ^ 8);
        }
        return bytes;
    }

    /* renamed from: b */
    public static String m2720b(String str) {
        return m2718a(m2724f(str));
    }

    /* renamed from: c */
    public static String m2721c(String str) {
        return TextUtils.isEmpty(str) ? str : m2718a(Base64.decode(str, 2));
    }

    /* renamed from: d */
    public static String m2722d(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("GBK");
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] ^ 8);
            }
            return new String(bytes, "GBK");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static String m2723e(String str) {
        return TextUtils.isEmpty(str) ? str : Base64.encodeToString(m2719a(str), 2);
    }

    /* renamed from: f */
    public static byte[] m2724f(String str) {
        if (str == null || str.length() < 2) {
            return new byte[0];
        }
        String lowerCase = str.toLowerCase();
        int length = lowerCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (Integer.parseInt(lowerCase.substring(i2, i2 + 2), 16) & 255);
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m2718a(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ 8);
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }
}
