package io.dcloud;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IReflectAble;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.feature.internal.reflect.BroadcastReceiver;
import io.src.dcloud.adapter.DCloudBaseActivity;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.b */
/* loaded from: classes.dex */
abstract class AbstractActivityC1270b extends DCloudBaseActivity implements IActivityHandler, IReflectAble {

    /* renamed from: a */
    private int f509a = 0;

    /* renamed from: b */
    private HashMap f510b = new HashMap();

    /* renamed from: c */
    private HashMap f511c = new HashMap();

    AbstractActivityC1270b() {
    }

    /* renamed from: g */
    private void m887g() {
        Iterator it = this.f510b.values().iterator();
        while (it.hasNext()) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver((C1272c) it.next());
        }
        this.f510b.clear();
        Iterator it2 = this.f511c.values().iterator();
        while (it2.hasNext()) {
            unregisterReceiver((C1272c) it2.next());
        }
        this.f511c.clear();
    }

    public void callBack(String str, Bundle bundle) {
    }

    public int getActivityState() {
        return this.f509a;
    }

    public Context getContext() {
        return this.that;
    }

    public String getUrlByFilePath(String str, String str2) {
        return "";
    }

    public boolean isMultiProcessMode() {
        return false;
    }

    public void onAsyncStartAppEnd(String str, Object obj) {
    }

    public Object onAsyncStartAppStart(String str) {
        return null;
    }

    @Override // io.src.dcloud.adapter.DCloudBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f509a = 1;
        super.onCreate(bundle);
        AndroidResources.initAndroidResources(this.that);
    }

    @Override // io.src.dcloud.adapter.DCloudBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f509a = 0;
        super.onDestroy();
        try {
            m887g();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        this.f509a = 2;
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        this.f509a = 1;
        super.onResume();
    }

    public void registerLocalReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        C1272c c1272c = new C1272c(broadcastReceiver, intentFilter);
        try {
            LocalBroadcastManager.getInstance(this).registerReceiver(c1272c, intentFilter);
            this.f510b.put(broadcastReceiver.toString(), c1272c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        Intent intentRegisterReceiver;
        C1272c c1272c = new C1272c(broadcastReceiver, intentFilter);
        try {
            intentRegisterReceiver = registerReceiver(c1272c, intentFilter, str, handler);
        } catch (Exception e) {
            e = e;
            intentRegisterReceiver = null;
        }
        try {
            this.f511c.put(broadcastReceiver.toString(), c1272c);
            return intentRegisterReceiver;
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            return intentRegisterReceiver;
        }
    }

    public void sendLocalBroadcast(Intent intent) {
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        C1272c c1272c = (C1272c) this.f510b.remove(broadcastReceiver.toString());
        if (c1272c != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(c1272c);
        }
        C1272c c1272c2 = (C1272c) this.f511c.remove(broadcastReceiver.toString());
        if (c1272c2 != null) {
            unregisterReceiver(c1272c2);
        }
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        C1272c c1272c = new C1272c(broadcastReceiver, intentFilter);
        try {
            registerReceiver(c1272c, intentFilter);
            this.f511c.put(broadcastReceiver.toString(), c1272c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
