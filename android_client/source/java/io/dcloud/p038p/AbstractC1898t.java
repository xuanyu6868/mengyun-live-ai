package io.dcloud.p038p;

import android.content.Context;
import io.dcloud.common.util.Base64;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.LoadAppUtils;
import io.dcloud.common.util.Md5Utils;
import io.dcloud.common.util.PdrUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.t */
/* loaded from: classes2.dex */
public abstract class AbstractC1898t {
    /* renamed from: a */
    private static boolean m2701a(Context context, String str) throws JSONException {
        if (AbstractC1802d4.m1868b() && !PdrUtil.isEmpty(AbstractC1802d4.m1867a())) {
            try {
                JSONArray jSONArray = new JSONObject(new String(m2702a(Base64.decode2bytes(AbstractC1802d4.m1867a()), m2700a(AbstractC1813f1.m1994d())))).getJSONArray("appkeys");
                String strM2704b = m2704b(context, str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getString(i);
                    if (!PdrUtil.isEmpty(string) && PdrUtil.isEquals(string, strM2704b)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: b */
    private static String m2704b(Context context, String str) {
        if (PdrUtil.isEmpty(str)) {
            str = m2698a();
        }
        return Md5Utils.md5((str + m2699a(context)) + m2703b(context) + AbstractC1813f1.m1988a(AbstractC1813f1.m1985a(), true, 60));
    }

    /* renamed from: c */
    public static boolean m2705c(Context context) {
        return (AbstractC1802d4.m1868b() && m2701a(context, (String) null)) ? false : true;
    }

    /* renamed from: d */
    public static boolean m2707d(Context context, String str) {
        return (AbstractC1802d4.m1868b() && m2701a(context, str)) ? false : true;
    }

    /* renamed from: c */
    public static boolean m2706c(Context context, String str) {
        return m2701a(context, str);
    }

    /* renamed from: b */
    private static String m2703b(Context context) {
        return LoadAppUtils.getAppSignatureSHA1(context);
    }

    /* renamed from: a */
    private static String m2699a(Context context) {
        return context.getPackageName().toLowerCase(Locale.ENGLISH);
    }

    /* renamed from: a */
    private static String m2698a() {
        return BaseInfo.sDefaultBootApp;
    }

    /* renamed from: a */
    private static Key m2700a(String str) throws IOException {
        try {
            return KeyFactory.getInstance(AbstractC1813f1.m1987a("WltJ")).generatePublic(new X509EncodedKeySpec(Base64.decode2bytes(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m2702a(byte[] bArr, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        try {
            Cipher cipher = Cipher.getInstance(AbstractC1813f1.m1987a("WltJJ01LSidYQ0tbOVhpbGxhZm8="));
            cipher.init(2, key);
            int blockSize = cipher.getBlockSize();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
            int i = 0;
            while (true) {
                int i2 = i * blockSize;
                if (bArr.length - i2 > 0) {
                    byteArrayOutputStream.write(cipher.doFinal(bArr, i2, blockSize));
                    i++;
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
