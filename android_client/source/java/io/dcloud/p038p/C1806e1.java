package io.dcloud.p038p;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.weex.WXEnvironment;
import java.io.File;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.e1 */
/* loaded from: classes2.dex */
public class C1806e1 {

    /* renamed from: a */
    private static String[] f1727a = {"sdcard/Android/data/com.bluestacks.home", "sdcard/Android/data/com.bluestacks.settings", "sdcard/Android/data/com.microvirt.guide", "sdcard/Android/data/com.microvirt.launcher2"};

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e1$b */
    public static class b {

        /* renamed from: a */
        public int f1728a;

        /* renamed from: b */
        public String f1729b;

        public b(int i, String str) {
            this.f1728a = i;
            this.f1729b = str;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e1$c */
    private static class c {

        /* renamed from: a */
        private static final C1806e1 f1730a = new C1806e1();
    }

    /* renamed from: b */
    private String m1888b(String str) {
        String strM1886a = m1886a(str);
        if (TextUtils.isEmpty(strM1886a)) {
            return null;
        }
        return strM1886a;
    }

    /* renamed from: c */
    private b m1890c() {
        String strM1888b = m1888b("ro.build.flavor");
        if (strM1888b == null) {
            return new b(0, null);
        }
        String lowerCase = strM1888b.toLowerCase(Locale.ENGLISH);
        return new b((lowerCase.contains("vbox") || lowerCase.contains("sdk_gphone")) ? 1 : 2, strM1888b);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private b m1892d() {
        String strM1888b = m1888b("ro.hardware");
        char c2 = 0;
        if (strM1888b == null) {
            return new b(0, null);
        }
        String lowerCase = strM1888b.toLowerCase(Locale.ENGLISH);
        lowerCase.getClass();
        lowerCase.hashCode();
        int i = 2;
        switch (lowerCase.hashCode()) {
            case -1367724016:
                if (!lowerCase.equals("cancro")) {
                    c2 = 65535;
                    break;
                }
                break;
            case -822798509:
                if (lowerCase.equals("vbox86")) {
                    c2 = 1;
                    break;
                }
                break;
            case 109271:
                if (lowerCase.equals("nox")) {
                    c2 = 2;
                    break;
                }
                break;
            case 3570999:
                if (lowerCase.equals("ttvm")) {
                    c2 = 3;
                    break;
                }
                break;
            case 3613077:
                if (lowerCase.equals("vbox")) {
                    c2 = 4;
                    break;
                }
                break;
            case 100361430:
                if (lowerCase.equals("intel")) {
                    c2 = 5;
                    break;
                }
                break;
            case 937844646:
                if (lowerCase.equals("android_x86")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i = 1;
                break;
        }
        return new b(i, strM1888b);
    }

    /* renamed from: e */
    private b m1893e() {
        String strM1888b = m1888b("ro.product.manufacturer");
        if (strM1888b == null) {
            return new b(0, null);
        }
        String lowerCase = strM1888b.toLowerCase(Locale.ENGLISH);
        return new b((lowerCase.contains("genymotion") || lowerCase.contains("netease")) ? 1 : 2, strM1888b);
    }

    /* renamed from: f */
    private b m1894f() {
        String strM1888b = m1888b("ro.product.model");
        if (strM1888b == null) {
            return new b(0, null);
        }
        String lowerCase = strM1888b.toLowerCase(Locale.ENGLISH);
        return new b((lowerCase.contains("google_sdk") || lowerCase.contains("emulator") || lowerCase.contains("android sdk built for x86")) ? 1 : 2, strM1888b);
    }

    /* renamed from: g */
    private b m1895g() {
        String strM1888b = m1888b("ro.board.platform");
        if (strM1888b == null) {
            return new b(0, null);
        }
        return new b(strM1888b.toLowerCase(Locale.ENGLISH).contains(WXEnvironment.f331OS) ? 1 : 2, strM1888b);
    }

    /* renamed from: h */
    public static b m1896h() {
        int i = 0;
        int i2 = 0;
        int i3 = 2;
        while (true) {
            String[] strArr = f1727a;
            if (i >= strArr.length) {
                break;
            }
            if (new File(strArr[i]).exists()) {
                i2++;
            } else {
                i3 = 0;
            }
            if (i2 > 2) {
                break;
            }
            i++;
        }
        return new b(i2 != 1 ? i2 != 2 ? i3 : 1 : 0, "PkgName");
    }

    /* renamed from: i */
    public static final C1806e1 m1897i() {
        return c.f1730a;
    }

    /* renamed from: a */
    public boolean m1898a(Context context) {
        int i;
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        int i2 = m1892d().f1728a;
        if (i2 == 0) {
            i = 1;
        } else {
            if (i2 == 1) {
                return true;
            }
            i = 0;
        }
        int i3 = m1896h().f1728a;
        if (i3 == 0) {
            i++;
        } else if (i3 == 1) {
            return true;
        }
        int i4 = m1890c().f1728a;
        if (i4 == 0) {
            i++;
        } else if (i4 == 1) {
            return true;
        }
        int i5 = m1894f().f1728a;
        if (i5 == 0) {
            i++;
        } else if (i5 == 1) {
            return true;
        }
        int i6 = m1893e().f1728a;
        if (i6 == 0) {
            i++;
        } else if (i6 == 1) {
            return true;
        }
        int i7 = m1887b().f1728a;
        if (i7 == 0) {
            i++;
        } else if (i7 == 1) {
            return true;
        }
        int i8 = m1895g().f1728a;
        if (i8 == 0) {
            i++;
        } else if (i8 == 1) {
            return true;
        }
        int i9 = m1885a().f1728a;
        if (i9 == 0) {
            i += 2;
        } else if (i9 == 1) {
            return true;
        }
        if (!m1891c(context)) {
            i++;
        }
        if (!m1889b(context)) {
            i++;
        }
        return i > 3;
    }

    private C1806e1() {
    }

    /* renamed from: b */
    private b m1887b() {
        String strM1888b = m1888b("ro.product.board");
        if (strM1888b == null) {
            return new b(0, null);
        }
        String lowerCase = strM1888b.toLowerCase(Locale.ENGLISH);
        return new b((lowerCase.contains(WXEnvironment.f331OS) || lowerCase.contains("goldfish")) ? 1 : 2, strM1888b);
    }

    /* renamed from: c */
    private boolean m1891c(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* renamed from: b */
    private boolean m1889b(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
    }

    /* renamed from: a */
    private String m1886a(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    private b m1885a() {
        String strM1888b = m1888b("gsm.version.baseband");
        if (strM1888b == null) {
            return new b(0, null);
        }
        return new b(strM1888b.contains("1.0.0.0") ? 1 : 2, strM1888b);
    }
}
