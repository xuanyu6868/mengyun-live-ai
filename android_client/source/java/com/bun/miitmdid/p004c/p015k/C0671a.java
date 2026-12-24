package com.bun.miitmdid.p004c.p015k;

import android.content.Context;
import com.bun.lib.C0643a;
import java.lang.reflect.Method;

/* renamed from: com.bun.miitmdid.c.k.a */
/* loaded from: classes.dex */
public class C0671a {

    /* renamed from: a */
    private static Object f226a;

    /* renamed from: b */
    private static Class<?> f227b;

    /* renamed from: c */
    private static Method f228c;

    /* renamed from: d */
    private static Method f229d;

    /* renamed from: e */
    private static Method f230e;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f227b = cls;
            f226a = cls.newInstance();
        } catch (Exception e) {
            C0643a.m421a("IdentifierManager", "reflect exception!", e);
        }
        try {
            Class<?> cls2 = f227b;
            if (cls2 != null) {
                f228c = cls2.getMethod("getOAID", Context.class);
            }
        } catch (Exception e2) {
            C0643a.m421a("IdentifierManager", "reflect exception!", e2);
        }
        try {
            Class<?> cls3 = f227b;
            if (cls3 != null) {
                f229d = cls3.getMethod("getVAID", Context.class);
            }
        } catch (Exception e3) {
            C0643a.m421a("IdentifierManager", "reflect exception!", e3);
        }
        try {
            Class<?> cls4 = f227b;
            if (cls4 != null) {
                f230e = cls4.getMethod("getAAID", Context.class);
            }
        } catch (Exception e4) {
            C0643a.m421a("IdentifierManager", "reflect exception!", e4);
        }
    }

    /* renamed from: a */
    public static native String m520a(Context context);

    /* renamed from: a */
    private static native String m521a(Context context, Method method);

    /* renamed from: a */
    public static native boolean m522a();

    /* renamed from: b */
    public static native String m523b(Context context);

    /* renamed from: c */
    public static native String m524c(Context context);
}
