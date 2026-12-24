package com.heytap.openid.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: com.heytap.openid.sdk.b */
/* loaded from: classes.dex */
public class ServiceConnectionC0891b implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ C0892c f303a;

    public ServiceConnectionC0891b(C0892c c0892c) {
        this.f303a = c0892c;
    }

    @Override // android.content.ServiceConnection
    public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

    @Override // android.content.ServiceConnection
    public native void onServiceDisconnected(ComponentName componentName);
}
