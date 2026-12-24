package io.dcloud.feature.uniapp.utils;

import com.taobao.weex.utils.WXLogUtils;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes2.dex */
public class UniLogUtils extends WXLogUtils {
    public static final String UNI_PERF_TAG = "uni_perf";
    public static final String UNI_TAG = "uni";

    /* renamed from: d */
    public static void m1567d(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m783d(UNI_TAG, str);
    }

    /* renamed from: e */
    public static void m1569e(String str) {
        WXLogUtils.m787e(UNI_TAG, str);
    }

    /* renamed from: i */
    public static void m1571i(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m791i(UNI_TAG, str);
    }

    public static void info(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m791i(UNI_TAG, str);
    }

    /* renamed from: v */
    public static void m1573v(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m797v(UNI_TAG, str);
    }

    /* renamed from: w */
    public static void m1574w(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m800w(UNI_TAG, str);
    }

    /* renamed from: d */
    public static void m1568d(String str, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m783d(str, new String(bArr));
    }

    /* renamed from: e */
    public static void m1570e(String str, byte[] bArr) {
        WXLogUtils.m787e(str, new String(bArr));
    }

    /* renamed from: i */
    public static void m1572i(String str, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m791i(str, new String(bArr));
    }

    /* renamed from: w */
    public static void m1575w(String str, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m800w(str, new String(bArr));
    }
}
