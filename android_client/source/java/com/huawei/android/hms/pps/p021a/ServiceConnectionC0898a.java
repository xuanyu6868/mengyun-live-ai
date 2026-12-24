package com.huawei.android.hms.pps.p021a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.huawei.android.hms.pps.a.a */
/* loaded from: classes.dex */
public final class ServiceConnectionC0898a implements ServiceConnection {

    /* renamed from: a */
    public boolean f310a = false;

    /* renamed from: b */
    public final LinkedBlockingQueue<IBinder> f311b = new LinkedBlockingQueue<>(1);

    @Override // android.content.ServiceConnection
    public final native void onServiceConnected(ComponentName componentName, IBinder iBinder);

    @Override // android.content.ServiceConnection
    public final native void onServiceDisconnected(ComponentName componentName);
}
