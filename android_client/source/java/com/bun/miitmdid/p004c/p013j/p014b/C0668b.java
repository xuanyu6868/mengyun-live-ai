package com.bun.miitmdid.p004c.p013j.p014b;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.bun.miitmdid.c.j.b.b */
/* loaded from: classes.dex */
public class C0668b {

    /* renamed from: a */
    private static Context f209a;

    /* renamed from: b */
    private static boolean f210b;

    /* renamed from: c */
    private static C0668b f211c;

    /* renamed from: d */
    private static C0667a f212d;

    /* renamed from: e */
    private static C0669c f213e;

    /* renamed from: f */
    private static C0669c f214f;

    /* renamed from: g */
    private static C0669c f215g;

    /* renamed from: h */
    private static Object f216h = new Object();

    /* renamed from: i */
    private static HandlerThread f217i;

    /* renamed from: j */
    private static Handler f218j;

    /* renamed from: k */
    private static String f219k;

    /* renamed from: l */
    private static String f220l;

    /* renamed from: m */
    private static String f221m;

    /* renamed from: n */
    private static String f222n;

    /* renamed from: com.bun.miitmdid.c.j.b.b$a */
    static final class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public native void handleMessage(Message message);
    }

    private C0668b() {
    }

    /* renamed from: a */
    public static native C0668b m502a(Context context);

    /* renamed from: a */
    public static native String m503a(String str, String str2);

    /* renamed from: a */
    private static native void m504a(Context context, int i, String str);

    /* renamed from: b */
    private native void m505b(int i, String str);

    /* renamed from: c */
    static native /* synthetic */ C0667a m506c();

    /* renamed from: c */
    static native /* synthetic */ String m507c(String str);

    /* renamed from: d */
    static native /* synthetic */ Object m508d();

    /* renamed from: e */
    public static native void m509e();

    /* renamed from: f */
    private static native void m510f();

    /* renamed from: a */
    public native String m511a();

    /* renamed from: a */
    public native String m512a(String str);

    /* renamed from: a */
    public native void m513a(int i, String str);

    /* renamed from: b */
    public native String m514b(String str);

    /* renamed from: b */
    public native boolean m515b();
}
