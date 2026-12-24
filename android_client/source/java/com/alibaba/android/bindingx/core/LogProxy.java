package com.alibaba.android.bindingx.core;

import android.util.Log;
import com.alibaba.android.bindingx.core.internal.BindingXConstants;
import io.dcloud.common.constant.AbsoluteConst;
import java.util.Map;

/* loaded from: classes.dex */
public final class LogProxy {
    private static final String KEY_DEBUG = "debug";
    public static boolean sEnableLog = false;

    public static void enableLogIfNeeded(Map<String, Object> map) {
        Object obj;
        boolean zEquals;
        if (map == null || (obj = map.get("debug")) == null) {
            return;
        }
        if (obj instanceof Boolean) {
            zEquals = ((Boolean) obj).booleanValue();
        } else {
            zEquals = obj instanceof String ? AbsoluteConst.TRUE.equals((String) obj) : false;
        }
        sEnableLog = zEquals;
    }

    /* renamed from: i */
    public static void m406i(String str) {
        if (sEnableLog) {
            Log.i(BindingXConstants.TAG, str);
        }
    }

    /* renamed from: i */
    public static void m407i(String str, Throwable th) {
        if (sEnableLog) {
            Log.i(BindingXConstants.TAG, str, th);
        }
    }

    /* renamed from: v */
    public static void m408v(String str) {
        if (sEnableLog) {
            Log.v(BindingXConstants.TAG, str);
        }
    }

    /* renamed from: v */
    public static void m409v(String str, Throwable th) {
        if (sEnableLog) {
            Log.v(BindingXConstants.TAG, str, th);
        }
    }

    /* renamed from: d */
    public static void m402d(String str) {
        if (sEnableLog) {
            Log.d(BindingXConstants.TAG, str);
        }
    }

    /* renamed from: d */
    public static void m403d(String str, Throwable th) {
        if (sEnableLog) {
            Log.d(BindingXConstants.TAG, str, th);
        }
    }

    /* renamed from: w */
    public static void m410w(String str) {
        if (sEnableLog) {
            Log.w(BindingXConstants.TAG, str);
        }
    }

    /* renamed from: w */
    public static void m411w(String str, Throwable th) {
        if (sEnableLog) {
            Log.w(BindingXConstants.TAG, str, th);
        }
    }

    /* renamed from: e */
    public static void m404e(String str) {
        if (sEnableLog) {
            Log.e(BindingXConstants.TAG, str);
        }
    }

    /* renamed from: e */
    public static void m405e(String str, Throwable th) {
        if (sEnableLog) {
            Log.e(BindingXConstants.TAG, str, th);
        }
    }
}
