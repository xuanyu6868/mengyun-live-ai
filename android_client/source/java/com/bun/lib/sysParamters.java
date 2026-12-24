package com.bun.lib;

import android.content.Context;
import android.content.pm.PackageInfo;

/* loaded from: classes.dex */
public class sysParamters {

    /* renamed from: d */
    private static volatile sysParamters f130d;

    /* renamed from: a */
    private String f131a;

    /* renamed from: b */
    private String f132b;

    /* renamed from: c */
    private String f133c;
    private String sdk_version = "10012";
    private String sdk_vname = "1.0.12";

    private sysParamters() {
    }

    /* renamed from: a */
    private static native PackageInfo m432a(Context context, String str);

    /* renamed from: a */
    public static native String m433a(Context context);

    /* renamed from: a */
    public static native String m434a(String str, String str2);

    /* renamed from: e */
    public static native String m435e();

    /* renamed from: f */
    public static native sysParamters m436f();

    /* renamed from: g */
    public static native String m437g();

    /* renamed from: h */
    private static native String m438h();

    /* renamed from: a */
    public native String m439a();

    /* renamed from: b */
    public native String m440b();

    /* renamed from: c */
    public native String m441c();

    /* renamed from: d */
    public native String m442d();
}
