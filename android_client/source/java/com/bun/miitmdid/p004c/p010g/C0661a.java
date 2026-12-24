package com.bun.miitmdid.p004c.p010g;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bun.miitmdid.p004c.p008e.InterfaceC0659a;
import com.zui.deviceidservice.IDeviceidInterface;

/* renamed from: com.bun.miitmdid.c.g.a */
/* loaded from: classes.dex */
public class C0661a {

    /* renamed from: e */
    private static String f188e = "OpenDeviceId library";

    /* renamed from: f */
    private static boolean f189f;

    /* renamed from: a */
    private Context f190a;

    /* renamed from: b */
    private IDeviceidInterface f191b;

    /* renamed from: c */
    private ServiceConnection f192c;

    /* renamed from: d */
    private InterfaceC0659a f193d;

    /* renamed from: com.bun.miitmdid.c.g.a$a */
    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public native synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);
    }

    public C0661a(Context context, InterfaceC0659a interfaceC0659a) {
        this.f190a = null;
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.f190a = context;
        this.f193d = interfaceC0659a;
        this.f192c = new a();
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        if (this.f190a.bindService(intent, this.f192c, 1)) {
            m489b("bindService Successful!");
            return;
        }
        m489b("bindService Failed!");
        InterfaceC0659a interfaceC0659a2 = this.f193d;
        if (interfaceC0659a2 != null) {
            interfaceC0659a2.mo484b();
        }
    }

    /* renamed from: a */
    static native /* synthetic */ InterfaceC0659a m485a(C0661a c0661a);

    /* renamed from: a */
    static native /* synthetic */ IDeviceidInterface m486a(C0661a c0661a, IDeviceidInterface iDeviceidInterface);

    /* renamed from: a */
    static native /* synthetic */ void m487a(C0661a c0661a, String str);

    /* renamed from: a */
    private native void m488a(String str);

    /* renamed from: b */
    private native void m489b(String str);

    /* renamed from: a */
    public native String m490a();

    /* renamed from: b */
    public native String m491b();

    /* renamed from: c */
    public native String m492c();

    /* renamed from: d */
    public native String m493d();

    /* renamed from: e */
    public native boolean m494e();

    /* renamed from: f */
    public native void m495f();
}
