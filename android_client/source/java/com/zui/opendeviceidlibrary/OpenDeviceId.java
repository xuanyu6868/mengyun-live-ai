package com.zui.opendeviceidlibrary;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.zui.deviceidservice.IDeviceidInterface;

/* loaded from: classes.dex */
public class OpenDeviceId {

    /* renamed from: c */
    private static String f356c = "OpenDeviceId library";

    /* renamed from: d */
    private static boolean f357d;

    /* renamed from: a */
    private IDeviceidInterface f358a;

    /* renamed from: b */
    private CallBack f359b;

    /* renamed from: com.zui.opendeviceidlibrary.OpenDeviceId$1 */
    class ServiceConnectionC11971 implements ServiceConnection {

        /* renamed from: a */
        final /* synthetic */ OpenDeviceId f360a;

        @Override // android.content.ServiceConnection
        public native synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);
    }

    public interface CallBack {
        /* renamed from: a */
        void m809a(OpenDeviceId openDeviceId);
    }

    /* renamed from: a */
    static native /* synthetic */ IDeviceidInterface m805a(OpenDeviceId openDeviceId, IDeviceidInterface iDeviceidInterface);

    /* renamed from: a */
    static native /* synthetic */ CallBack m806a(OpenDeviceId openDeviceId);

    /* renamed from: a */
    static native /* synthetic */ void m807a(OpenDeviceId openDeviceId, String str);

    /* renamed from: a */
    private native void m808a(String str);
}
