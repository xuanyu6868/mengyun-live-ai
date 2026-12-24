package com.facebook.common.logging;

/* loaded from: classes.dex */
public class FLog {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static LoggingDelegate sHandler = FLogDefaultLoggingDelegate.getInstance();

    public static void setLoggingDelegate(LoggingDelegate loggingDelegate) {
        if (loggingDelegate == null) {
            throw new IllegalArgumentException();
        }
        sHandler = loggingDelegate;
    }

    public static boolean isLoggable(int i) {
        return sHandler.isLoggable(i);
    }

    public static void setMinimumLoggingLevel(int i) {
        sHandler.setMinimumLoggingLevel(i);
    }

    public static int getMinimumLoggingLevel() {
        return sHandler.getMinimumLoggingLevel();
    }

    /* renamed from: v */
    public static void m603v(String str, String str2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(str, str2);
        }
    }

    /* renamed from: v */
    public static void m604v(String str, String str2, Object obj) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(str, formatString(str2, obj));
        }
    }

    /* renamed from: v */
    public static void m605v(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: v */
    public static void m606v(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: v */
    public static void m607v(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: v */
    public static void m595v(Class<?> cls, String str) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(getTag(cls), str);
        }
    }

    /* renamed from: v */
    public static void m596v(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: v */
    public static void m597v(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: v */
    public static void m598v(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (isLoggable(2)) {
            m595v(cls, formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: v */
    public static void m599v(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: v */
    public static void m609v(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(str, formatString(str2, objArr));
        }
    }

    /* renamed from: v */
    public static void m610v(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo626v(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: v */
    public static void m601v(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo625v(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: v */
    public static void m602v(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo626v(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: v */
    public static void m608v(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo626v(str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m600v(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo626v(getTag(cls), str, th);
        }
    }

    /* renamed from: d */
    public static void m563d(String str, String str2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(str, str2);
        }
    }

    /* renamed from: d */
    public static void m564d(String str, String str2, Object obj) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(str, formatString(str2, obj));
        }
    }

    /* renamed from: d */
    public static void m565d(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: d */
    public static void m566d(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: d */
    public static void m567d(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: d */
    public static void m555d(Class<?> cls, String str) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(getTag(cls), str);
        }
    }

    /* renamed from: d */
    public static void m556d(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: d */
    public static void m557d(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: d */
    public static void m558d(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(getTag(cls), formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: d */
    public static void m559d(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: d */
    public static void m569d(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            m563d(str, formatString(str2, objArr));
        }
    }

    /* renamed from: d */
    public static void m570d(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            m568d(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: d */
    public static void m561d(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo619d(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m562d(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo620d(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: d */
    public static void m568d(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo620d(str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m560d(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo620d(getTag(cls), str, th);
        }
    }

    /* renamed from: i */
    public static void m587i(String str, String str2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(str, str2);
        }
    }

    /* renamed from: i */
    public static void m588i(String str, String str2, Object obj) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(str, formatString(str2, obj));
        }
    }

    /* renamed from: i */
    public static void m589i(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: i */
    public static void m590i(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: i */
    public static void m591i(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: i */
    public static void m579i(Class<?> cls, String str) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(getTag(cls), str);
        }
    }

    /* renamed from: i */
    public static void m580i(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: i */
    public static void m581i(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: i */
    public static void m582i(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(getTag(cls), formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: i */
    public static void m583i(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: i */
    public static void m593i(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(str, formatString(str2, objArr));
        }
    }

    /* renamed from: i */
    public static void m594i(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo624i(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: i */
    public static void m585i(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo623i(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: i */
    public static void m586i(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (isLoggable(4)) {
            sHandler.mo624i(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: i */
    public static void m592i(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo624i(str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m584i(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo624i(getTag(cls), str, th);
        }
    }

    /* renamed from: w */
    public static void m615w(String str, String str2) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo627w(str, str2);
        }
    }

    /* renamed from: w */
    public static void m611w(Class<?> cls, String str) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo627w(getTag(cls), str);
        }
    }

    /* renamed from: w */
    public static void m617w(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo627w(str, formatString(str2, objArr));
        }
    }

    /* renamed from: w */
    public static void m618w(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo628w(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: w */
    public static void m613w(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo627w(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: w */
    public static void m614w(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (isLoggable(5)) {
            m612w(cls, formatString(str, objArr), th);
        }
    }

    /* renamed from: w */
    public static void m616w(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo628w(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m612w(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo628w(getTag(cls), str, th);
        }
    }

    /* renamed from: e */
    public static void m575e(String str, String str2) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo621e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m571e(Class<?> cls, String str) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo621e(getTag(cls), str);
        }
    }

    /* renamed from: e */
    public static void m577e(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo621e(str, formatString(str2, objArr));
        }
    }

    /* renamed from: e */
    public static void m578e(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo622e(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m573e(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo621e(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: e */
    public static void m574e(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo622e(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m576e(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo622e(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m572e(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo622e(getTag(cls), str, th);
        }
    }

    public static void wtf(String str, String str2) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, str2);
        }
    }

    public static void wtf(Class<?> cls, String str) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), str);
        }
    }

    public static void wtf(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, formatString(str2, objArr));
        }
    }

    public static void wtf(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, formatString(str2, objArr), th);
        }
    }

    public static void wtf(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(str, objArr));
        }
    }

    public static void wtf(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(str, objArr), th);
        }
    }

    public static void wtf(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, str2, th);
        }
    }

    public static void wtf(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), str, th);
        }
    }

    private static String formatString(String str, Object... objArr) {
        return String.format(null, str, objArr);
    }

    private static String getTag(Class<?> cls) {
        return cls.getSimpleName();
    }
}
