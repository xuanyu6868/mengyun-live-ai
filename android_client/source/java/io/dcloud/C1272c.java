package io.dcloud;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.c */
/* loaded from: classes.dex */
class C1272c extends BroadcastReceiver {

    /* renamed from: a */
    io.dcloud.feature.internal.reflect.BroadcastReceiver f515a;

    /* renamed from: b */
    IntentFilter f516b;

    C1272c(io.dcloud.feature.internal.reflect.BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f515a = broadcastReceiver;
        this.f516b = intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        IntentFilter intentFilter;
        if (this.f515a == null || (intentFilter = this.f516b) == null || !intentFilter.hasAction(intent.getAction())) {
            return;
        }
        this.f515a.onReceive(context, intent);
    }
}
