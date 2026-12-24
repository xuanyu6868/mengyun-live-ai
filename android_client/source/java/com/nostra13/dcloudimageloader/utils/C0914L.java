package com.nostra13.dcloudimageloader.utils;

import android.util.Log;
import com.nostra13.dcloudimageloader.core.ImageLoader;

/* renamed from: com.nostra13.dcloudimageloader.utils.L */
/* loaded from: classes.dex */
public final class C0914L {
    private static volatile boolean DISABLED = false;
    private static final String LOG_FORMAT = "%1$s\n%2$s";

    private C0914L() {
    }

    public static void enableLogging() {
        DISABLED = false;
    }

    public static void disableLogging() {
        DISABLED = true;
    }

    /* renamed from: d */
    public static void m691d(String str, Object... objArr) {
        log(3, null, str, objArr);
    }

    /* renamed from: i */
    public static void m695i(String str, Object... objArr) {
        log(4, null, str, objArr);
    }

    /* renamed from: w */
    public static void m696w(String str, Object... objArr) {
        log(5, null, str, objArr);
    }

    /* renamed from: e */
    public static void m693e(Throwable th) {
        log(6, th, null, new Object[0]);
    }

    /* renamed from: e */
    public static void m692e(String str, Object... objArr) {
        log(6, null, str, objArr);
    }

    /* renamed from: e */
    public static void m694e(Throwable th, String str, Object... objArr) {
        log(6, th, str, objArr);
    }

    private static void log(int i, Throwable th, String str, Object... objArr) {
        if (DISABLED) {
            return;
        }
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        if (th != null) {
            if (str == null) {
                str = th.getMessage();
            }
            str = String.format(LOG_FORMAT, str, Log.getStackTraceString(th));
        }
        Log.println(i, ImageLoader.TAG, str);
    }
}
