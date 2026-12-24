package com.facebook.common.logging;

/* loaded from: classes.dex */
public interface LoggingDelegate {
    /* renamed from: d */
    void mo619d(String str, String str2);

    /* renamed from: d */
    void mo620d(String str, String str2, Throwable th);

    /* renamed from: e */
    void mo621e(String str, String str2);

    /* renamed from: e */
    void mo622e(String str, String str2, Throwable th);

    int getMinimumLoggingLevel();

    /* renamed from: i */
    void mo623i(String str, String str2);

    /* renamed from: i */
    void mo624i(String str, String str2, Throwable th);

    boolean isLoggable(int i);

    void log(int i, String str, String str2);

    void setMinimumLoggingLevel(int i);

    /* renamed from: v */
    void mo625v(String str, String str2);

    /* renamed from: v */
    void mo626v(String str, String str2, Throwable th);

    /* renamed from: w */
    void mo627w(String str, String str2);

    /* renamed from: w */
    void mo628w(String str, String str2, Throwable th);

    void wtf(String str, String str2);

    void wtf(String str, String str2, Throwable th);
}
