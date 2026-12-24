package io.dcloud.p037js.geolocation.system;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import io.dcloud.common.adapter.util.Logger;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.js.geolocation.system.c */
/* loaded from: classes2.dex */
public class C1749c implements LocationListener {

    /* renamed from: a */
    private Context f1593a;

    /* renamed from: b */
    private LocationManager f1594b;

    /* renamed from: c */
    private C1747a f1595c;

    /* renamed from: d */
    private boolean f1596d = false;

    /* renamed from: e */
    private Location f1597e;

    /* renamed from: f */
    private boolean f1598f;

    public C1749c(Context context, C1747a c1747a) {
        this.f1598f = false;
        this.f1595c = c1747a;
        this.f1593a = context;
        this.f1594b = (LocationManager) context.getSystemService("location");
        this.f1598f = false;
    }

    /* renamed from: a */
    public void m1660a(int i) {
        if (this.f1598f) {
            return;
        }
        this.f1598f = true;
        this.f1594b.requestLocationUpdates("network", i, 0.0f, this);
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        Logger.m893d("NetworkListener: The location has been updated!");
        this.f1596d = true;
        this.f1597e = location;
        this.f1595c.m1651a(location, C1747a.f1567t);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        C1748b c1748b;
        this.f1598f = false;
        if (!this.f1596d && ((c1748b = this.f1595c.f1574f) == null || !c1748b.m1657a())) {
            this.f1595c.m1650a(C1747a.f1563p, "The provider " + str + " is disabled", C1747a.f1567t);
        }
        Logger.m893d("NetworkListener: The provider " + str + " is disabled");
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        Logger.m893d("NetworkListener: The provider " + str + " is enabled");
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
        Logger.m893d("NetworkListener: The status of the provider " + str + " has changed");
        if (i == 0) {
            Logger.m893d("NetworkListener: " + str + " is OUT OF SERVICE");
            return;
        }
        if (i == 1) {
            Logger.m893d("NetworkListener: " + str + " is TEMPORARILY_UNAVAILABLE");
            return;
        }
        Logger.m893d("NetworkListener: " + str + " is Available");
    }

    /* renamed from: a */
    public void m1659a() {
        if (this.f1598f) {
            this.f1594b.removeUpdates(this);
        }
        this.f1598f = false;
    }
}
