package com.zui.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public interface IDeviceidInterface extends IInterface {

    public static abstract class Stub extends Binder implements IDeviceidInterface {

        private static class Proxy implements IDeviceidInterface {

            /* renamed from: a */
            private IBinder f355a;

            Proxy(IBinder iBinder) {
                this.f355a = iBinder;
            }

            @Override // com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: a */
            public native boolean mo803a();

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.zui.deviceidservice.IDeviceidInterface
            public native String getAAID(String str);

            @Override // com.zui.deviceidservice.IDeviceidInterface
            public native String getOAID();

            @Override // com.zui.deviceidservice.IDeviceidInterface
            public native String getUDID();

            @Override // com.zui.deviceidservice.IDeviceidInterface
            public native String getVAID(String str);
        }

        public Stub() {
            attachInterface(this, "com.zui.deviceidservice.IDeviceidInterface");
        }

        /* renamed from: a */
        public static native IDeviceidInterface m804a(IBinder iBinder);

        @Override // android.os.IInterface
        public native IBinder asBinder();

        @Override // android.os.Binder
        public native boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2);
    }

    /* renamed from: a */
    boolean mo803a();

    String getAAID(String str);

    String getOAID();

    String getUDID();

    String getVAID(String str);
}
