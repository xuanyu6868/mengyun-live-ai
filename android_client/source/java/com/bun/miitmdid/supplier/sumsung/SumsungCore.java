package com.bun.miitmdid.supplier.sumsung;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bun.lib.C0643a;
import com.bun.miitmdid.p004c.p008e.InterfaceC0659a;
import com.samsung.android.deviceidservice.IDeviceIdService;

/* loaded from: classes.dex */
public class SumsungCore {
    private static boolean DBG = false;
    private static String SAMSUNGTAG = "Samsung_DeviceIdService";
    private static String TAG = "SumsungCore library";
    private InterfaceC0659a mCallerCallBack;
    private ServiceConnection mConnection;
    private Context mContext;
    private IDeviceIdService mDeviceidInterface;

    /* renamed from: com.bun.miitmdid.supplier.sumsung.SumsungCore$a */
    class ServiceConnectionC0679a implements ServiceConnection {
        ServiceConnectionC0679a() {
        }

        @Override // android.content.ServiceConnection
        public native synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);
    }

    public SumsungCore(Context context, InterfaceC0659a interfaceC0659a) {
        this.mContext = null;
        this.mCallerCallBack = null;
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.mContext = context;
        this.mCallerCallBack = interfaceC0659a;
        this.mConnection = new ServiceConnectionC0679a();
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (this.mContext.bindService(intent, this.mConnection, 1)) {
            C0643a.m425b(TAG, "bindService Successful!");
            return;
        }
        this.mContext.unbindService(this.mConnection);
        C0643a.m425b(TAG, "bindService Failed!");
        InterfaceC0659a interfaceC0659a2 = this.mCallerCallBack;
        if (interfaceC0659a2 != null) {
            interfaceC0659a2.mo484b();
        }
    }

    static native /* synthetic */ IDeviceIdService access$002(SumsungCore sumsungCore, IDeviceIdService iDeviceIdService);

    static native /* synthetic */ InterfaceC0659a access$100(SumsungCore sumsungCore);

    static native /* synthetic */ String access$200();

    public native String getAAID();

    public native String getOAID();

    public native String getUDID();

    public native String getVAID();

    public native boolean isSupported();

    public native void shutdown();
}
