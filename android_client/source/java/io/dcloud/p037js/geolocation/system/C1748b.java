package io.dcloud.p037js.geolocation.system;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import io.dcloud.common.adapter.util.Logger;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.js.geolocation.system.b */
/* loaded from: classes2.dex */
public class C1748b implements LocationListener {

    /* renamed from: a */
    private Context f1586a;

    /* renamed from: b */
    private LocationManager f1587b;

    /* renamed from: c */
    private C1747a f1588c;

    /* renamed from: e */
    private Location f1590e;

    /* renamed from: f */
    private boolean f1591f;

    /* renamed from: d */
    private boolean f1589d = false;

    /* renamed from: g */
    long f1592g = System.currentTimeMillis();

    public C1748b(Context context, C1747a c1747a) {
        this.f1591f = false;
        this.f1588c = c1747a;
        this.f1586a = context;
        this.f1587b = (LocationManager) context.getSystemService("location");
        this.f1591f = false;
    }

    /* renamed from: a */
    private void m1655a(boolean z) {
        this.f1589d = z;
        if (z) {
            this.f1592g = System.currentTimeMillis();
        }
    }

    /* renamed from: b */
    public void m1658b() {
        if (this.f1591f) {
            this.f1587b.removeUpdates(this);
        }
        this.f1591f = false;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        Logger.m893d("GpsListener: The location has been updated!");
        m1655a(true);
        this.f1590e = location;
        this.f1588c.m1651a(location, C1747a.f1566s);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        this.f1591f = false;
        if (this.f1589d) {
            return;
        }
        this.f1588c.m1650a(C1747a.f1563p, "GPS provider disabled.", C1747a.f1566s);
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        Logger.m893d("GpsListener: The provider " + str + " is enabled");
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
        Logger.m893d("GpsListener: The status of the provider " + str + " has changed");
        if (i == 0) {
            Logger.m893d("GpsListener: " + str + " is OUT OF SERVICE");
            this.f1588c.m1650a(C1747a.f1563p, "GPS out of service.", C1747a.f1566s);
            return;
        }
        if (i == 1) {
            Logger.m893d("GpsListener: " + str + " is TEMPORARILY_UNAVAILABLE");
            return;
        }
        Logger.m893d("GpsListener: " + str + " is Available");
    }

    /* renamed from: a */
    public boolean m1657a() {
        if (System.currentTimeMillis() - this.f1592g >= 10000) {
            this.f1589d = false;
        }
        return this.f1589d;
    }

    /* renamed from: a */
    public void m1656a(int i) {
        if (this.f1591f) {
            return;
        }
        this.f1591f = true;
        this.f1587b.requestLocationUpdates("gps", i, 0.0f, this);
    }
}
