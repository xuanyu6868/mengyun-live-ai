package com.asus.msa.sdid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.asus.msa.SupplementaryDID.IDidAidlInterface;

/* loaded from: classes.dex */
public interface IDIDBinderStatusListener extends IInterface {

    public static abstract class Stub extends Binder implements IDIDBinderStatusListener {

        public static class Proxy implements IDIDBinderStatusListener {

            /* renamed from: a */
            public IBinder f99a;

            @Override // com.asus.msa.sdid.IDIDBinderStatusListener
            /* renamed from: a */
            public native void mo417a(IDidAidlInterface iDidAidlInterface);

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.asus.msa.sdid.IDIDBinderStatusListener
            /* renamed from: b */
            public native void mo418b();
        }

        public Stub() {
            attachInterface(this, "com.asus.msa.sdid.IDIDBinderStatusListener");
        }

        @Override // android.os.IInterface
        public native IBinder asBinder();

        @Override // android.os.Binder
        public native boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2);
    }

    /* renamed from: a */
    void mo417a(IDidAidlInterface iDidAidlInterface);

    /* renamed from: b */
    void mo418b();
}
