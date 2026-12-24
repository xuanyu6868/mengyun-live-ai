package com.bun.miitmdid.supplier.msa;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bun.lib.InterfaceC0645c;
import com.bun.miitmdid.p004c.p008e.InterfaceC0659a;

/* loaded from: classes.dex */
public class MsaClient {
    private static String TAG = "MSA Client library";
    private static String TARGET_PACKAGE = "com.mdid.msa";
    private InterfaceC0659a _BindService;
    private ServiceConnection mConnection;
    private Context mContext;
    private InterfaceC0645c mDeviceidInterface;

    /* renamed from: com.bun.miitmdid.supplier.msa.MsaClient$a */
    class ServiceConnectionC0676a implements ServiceConnection {

        /* renamed from: a */
        final /* synthetic */ InterfaceC0659a f234a;

        ServiceConnectionC0676a(InterfaceC0659a interfaceC0659a) {
            this.f234a = interfaceC0659a;
        }

        @Override // android.content.ServiceConnection
        public native synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);
    }

    public MsaClient(Context context, InterfaceC0659a interfaceC0659a) {
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.mContext = context;
        this._BindService = interfaceC0659a;
        this.mConnection = new ServiceConnectionC0676a(interfaceC0659a);
    }

    public static native boolean CheckService(Context context);

    public static native void StartMsaKlService(Context context, String str);

    static native /* synthetic */ InterfaceC0645c access$000(MsaClient msaClient);

    static native /* synthetic */ InterfaceC0645c access$002(MsaClient msaClient, InterfaceC0645c interfaceC0645c);

    static native /* synthetic */ String access$100();

    public native void BindService(String str);

    public native String getAAID();

    public native String getOAID();

    public native String getUDID();

    public native String getVAID();

    public native boolean isSupported();

    public native void shutdown();
}
