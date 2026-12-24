package io.dcloud.p038p;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.utils.tools.TimeCalculator;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.p0 */
/* loaded from: classes2.dex */
public abstract class AbstractC1875p0 {

    /* renamed from: a */
    private static String f2264a = "";

    /* renamed from: b */
    private static String f2265b = "";

    /* renamed from: a */
    private static boolean m2582a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static String m2583b(String str) {
        if (TextUtils.isEmpty(f2264a)) {
            m2586e(str);
        }
        return f2264a;
    }

    /* renamed from: c */
    public static String m2584c(String str) {
        if (TextUtils.isEmpty(f2264a)) {
            m2586e(str);
        }
        return f2265b;
    }

    /* renamed from: d */
    private static String m2585d(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ec, code lost:
    
        if (r6.equals("XIAOMI") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0101, code lost:
    
        if (r6.equals("REALME") != false) goto L59;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m2586e(String str) {
        try {
            String strM2581a = m2581a(str);
            switch (strM2581a.hashCode()) {
                case -1881642058:
                    break;
                case -1706170181:
                    break;
                case -602397472:
                    if (strM2581a.equals("ONEPLUS")) {
                        f2264a = "HydrogenOS";
                        f2265b = m2585d("ro.rom.version");
                        break;
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                case 2432928:
                    if (strM2581a.equals("OPPO")) {
                        f2264a = "ColorOS";
                        f2265b = m2585d("ro.build.version.opporom");
                        break;
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                case 2634924:
                    if (strM2581a.equals("VIVO")) {
                        f2264a = "Funtouch";
                        f2265b = m2585d("ro.vivo.os.version");
                        break;
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                case 68924490:
                    if (strM2581a.equals("HONOR")) {
                        if (!m2582a()) {
                            if (!TextUtils.isEmpty(m2585d("ro.build.version.magic"))) {
                                f2264a = "MagicUI";
                                f2265b = m2585d("ro.build.version.magic");
                                break;
                            } else {
                                f2264a = "EMUI";
                                f2265b = m2585d("ro.build.version.emui");
                                break;
                            }
                        } else {
                            f2264a = "HarmonyOS";
                            if (!TextUtils.isEmpty(m2585d("hw_sc.build.platform.version"))) {
                                f2265b = m2585d("hw_sc.build.platform.version");
                                break;
                            } else {
                                f2265b = "";
                                break;
                            }
                        }
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                case 73239724:
                    if (strM2581a.equals("MEIZU")) {
                        f2264a = "Flyme";
                        f2265b = m2585d("ro.build.display.id");
                        break;
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                case 74632627:
                    if (strM2581a.equals("NUBIA")) {
                        f2264a = m2585d("ro.build.nubia.rom.name");
                        f2265b = m2585d("ro.build.nubia.rom.code");
                        break;
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                case 77852109:
                    if (strM2581a.equals("REDMI")) {
                        f2264a = "MIUI";
                        f2265b = m2585d("ro.miui.ui.version.name");
                        break;
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                case 2141820391:
                    if (strM2581a.equals("HUAWEI")) {
                        if (!m2582a()) {
                            f2264a = "EMUI";
                            f2265b = m2585d("ro.build.version.emui");
                            break;
                        } else {
                            f2265b = m2585d("hw_sc.build.platform.version");
                            f2264a = "HarmonyOS";
                            break;
                        }
                    }
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
                default:
                    f2264a = TimeCalculator.PLATFORM_ANDROID;
                    f2265b = Build.VERSION.RELEASE;
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m2581a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll(Operators.SPACE_STR, "").toUpperCase();
    }
}
