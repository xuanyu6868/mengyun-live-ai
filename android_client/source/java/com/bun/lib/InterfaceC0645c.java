package com.bun.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.bun.lib.c */
/* loaded from: classes.dex */
public interface InterfaceC0645c extends IInterface {

    /* renamed from: com.bun.lib.c$a */
    public static abstract class a extends Binder implements InterfaceC0645c {

        /* renamed from: com.bun.lib.c$a$a, reason: collision with other inner class name */
        private static class C2696a implements InterfaceC0645c {

            /* renamed from: a */
            private IBinder f129a;

            C2696a(IBinder iBinder) {
                this.f129a = iBinder;
            }

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.bun.lib.InterfaceC0645c
            /* renamed from: c */
            public native boolean mo430c();

            @Override // com.bun.lib.InterfaceC0645c
            public native String getAAID();

            @Override // com.bun.lib.InterfaceC0645c
            public native String getOAID();

            @Override // com.bun.lib.InterfaceC0645c
            public native String getVAID();

            @Override // com.bun.lib.InterfaceC0645c
            public native boolean isSupported();

            @Override // com.bun.lib.InterfaceC0645c
            public native void shutDown();
        }

        /* renamed from: a */
        public static native InterfaceC0645c m431a(IBinder iBinder);
    }

    /* renamed from: c */
    boolean mo430c();

    String getAAID();

    String getOAID();

    String getVAID();

    boolean isSupported();

    void shutDown();
}
