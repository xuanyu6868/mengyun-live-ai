package io.dcloud.p038p;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.util.Md5Utils;
import io.dcloud.p038p.AbstractC1874p;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.i4 */
/* loaded from: classes2.dex */
public class C1837i4 {

    /* renamed from: d */
    private static C1837i4 f2063d;

    /* renamed from: a */
    Context f2064a;

    /* renamed from: b */
    private AbstractC1874p.c f2065b;

    /* renamed from: c */
    String f2066c;

    private C1837i4(Context context, String str) {
        this.f2064a = context;
        this.f2066c = str;
        if (this.f2065b == null) {
            try {
                String strM2196a = m2196a(context);
                SharedPreferences orCreateBundle = C1370SP.getOrCreateBundle(context, str);
                String string = orCreateBundle.getString(strM2196a, null);
                if (string != null) {
                    this.f2065b = AbstractC1874p.m2554a(string);
                } else {
                    this.f2065b = AbstractC1874p.m2565c();
                    orCreateBundle.edit().putString(strM2196a, this.f2065b.toString()).commit();
                }
            } catch (GeneralSecurityException unused) {
            }
        }
    }

    /* renamed from: a */
    public static C1837i4 m2195a(Context context, String str) {
        if (f2063d == null) {
            synchronized (C1837i4.class) {
                if (f2063d == null) {
                    f2063d = new C1837i4(context, str);
                }
            }
        }
        return f2063d;
    }

    /* renamed from: c */
    private String m2198c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return AbstractC1874p.m2551a(str, this.f2065b).toString();
        } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m2199d(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            messageDigest.update(bytes, 0, bytes.length);
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public void m2202b(String str, String str2) throws IOException {
        try {
            File dir = this.f2064a.getDir(Md5Utils.md5(this.f2066c), 0);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File file = new File(dir, Md5Utils.md5(str));
            if (!file.exists()) {
                try {
                    dir.createNewFile();
                } catch (IOException unused) {
                }
            }
            try {
                FileWriter fileWriter = new FileWriter(file);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                bufferedWriter.write(m2198c(str2));
                bufferedWriter.flush();
                bufferedWriter.close();
                fileWriter.flush();
                fileWriter.close();
            } catch (IOException unused2) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private String m2196a(Context context) {
        return m2199d(AbstractC1874p.m2555a(context.getPackageName(), context.getPackageName().getBytes(), 1000).toString());
    }

    /* renamed from: a */
    public boolean m2201a(String str) {
        return new File(this.f2064a.getDir(Md5Utils.md5(this.f2066c), 0), Md5Utils.md5(str)).exists();
    }

    /* renamed from: a */
    public String m2200a(String str, String str2) {
        File file = new File(this.f2064a.getDir(Md5Utils.md5(this.f2066c), 0).getAbsolutePath() + "/" + Md5Utils.md5(str));
        if (file.exists()) {
            try {
                return m2197b(new String(DHFile.readAll(file)));
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    /* renamed from: b */
    private String m2197b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return AbstractC1874p.m2563b(new AbstractC1874p.a(str), this.f2065b);
        } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
            return null;
        }
    }
}
