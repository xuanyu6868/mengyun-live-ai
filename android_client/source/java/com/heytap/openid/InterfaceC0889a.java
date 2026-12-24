package com.heytap.openid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.heytap.openid.a */
/* loaded from: classes.dex */
public interface InterfaceC0889a extends IInterface {

    /* renamed from: com.heytap.openid.a$a */
    public static abstract class a extends Binder implements InterfaceC0889a {

        /* renamed from: com.heytap.openid.a$a$a, reason: collision with other inner class name */
        private static class C2697a implements InterfaceC0889a {

            /* renamed from: a */
            public IBinder f300a;

            public C2697a(IBinder iBinder) {
                this.f300a = iBinder;
            }

            /* renamed from: a */
            public native String m662a(String str, String str2, String str3);

            @Override // android.os.IInterface
            public native IBinder asBinder();
        }

        /* renamed from: a */
        public static native InterfaceC0889a m661a(IBinder iBinder);
    }
}
