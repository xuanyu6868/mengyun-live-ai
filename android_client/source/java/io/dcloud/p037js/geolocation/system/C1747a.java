package io.dcloud.p037js.geolocation.system;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.js.geolocation.system.a */
/* loaded from: classes2.dex */
public class C1747a {

    /* renamed from: p */
    public static int f1563p = 2;

    /* renamed from: q */
    public static int f1564q = 0;

    /* renamed from: r */
    public static int f1565r = 1;

    /* renamed from: s */
    public static int f1566s = 0;

    /* renamed from: t */
    public static int f1567t = 1;

    /* renamed from: u */
    public static int f1568u = 2;

    /* renamed from: b */
    private Timer f1570b;

    /* renamed from: c */
    private b f1571c;

    /* renamed from: d */
    private TimerTask f1572d;

    /* renamed from: e */
    String f1573e;

    /* renamed from: h */
    String f1576h;

    /* renamed from: i */
    IWebview f1577i;

    /* renamed from: j */
    private Context f1578j;

    /* renamed from: k */
    LocationManager f1579k;

    /* renamed from: a */
    public int f1569a = Integer.MAX_VALUE;

    /* renamed from: l */
    String f1580l = null;

    /* renamed from: m */
    String f1581m = null;

    /* renamed from: n */
    IWebview f1582n = null;

    /* renamed from: o */
    int f1583o = 0;

    /* renamed from: f */
    C1748b f1574f = null;

    /* renamed from: g */
    C1749c f1575g = null;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.geolocation.system.a$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C1747a c1747a = C1747a.this;
            if (c1747a.f1577i == null || c1747a.f1576h == null || PdrUtil.isEmpty(c1747a.f1580l)) {
                return;
            }
            C1747a c1747a2 = C1747a.this;
            Deprecated_JSUtil.excCallbackSuccess(c1747a2.f1577i, c1747a2.f1576h, c1747a2.f1580l, true, true);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.geolocation.system.a$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C1747a c1747a = C1747a.this;
            if (c1747a.f1574f == null && c1747a.f1575g == null) {
                return;
            }
            c1747a.m1650a(C1747a.f1563p, "get location fail.", C1747a.f1568u);
        }
    }

    C1747a(Context context, String str) {
        this.f1573e = str;
        this.f1578j = context;
        this.f1579k = (LocationManager) context.getSystemService("location");
        if (this.f1570b == null) {
            this.f1570b = new Timer();
        }
    }

    /* renamed from: a */
    public void m1649a() {
        m1654c(f1568u);
    }

    /* renamed from: b */
    boolean m1653b(IWebview iWebview, int i, String str, int i2) {
        this.f1577i = iWebview;
        this.f1576h = str;
        this.f1569a = i2;
        return m1647a(i, f1565r);
    }

    /* renamed from: c */
    void m1654c(int i) {
        m1646a(-1);
        if (this.f1583o <= 0) {
            if (i == f1566s) {
                C1748b c1748b = this.f1574f;
                if (c1748b != null) {
                    c1748b.m1658b();
                    this.f1574f = null;
                }
            } else if (i == f1567t) {
                C1749c c1749c = this.f1575g;
                if (c1749c != null) {
                    c1749c.m1659a();
                    this.f1575g = null;
                }
            } else {
                C1748b c1748b2 = this.f1574f;
                if (c1748b2 != null) {
                    c1748b2.m1658b();
                    this.f1574f = null;
                }
                C1749c c1749c2 = this.f1575g;
                if (c1749c2 != null) {
                    c1749c2.m1659a();
                    this.f1575g = null;
                }
            }
            if (this.f1570b != null) {
                b bVar = this.f1571c;
                if (bVar != null) {
                    bVar.cancel();
                    this.f1571c = null;
                }
                TimerTask timerTask = this.f1572d;
                if (timerTask != null) {
                    timerTask.cancel();
                    this.f1572d = null;
                }
            }
            this.f1580l = null;
            this.f1583o = 0;
        }
        Logger.m894d("GeoListener", "mUseCount=" + this.f1583o);
    }

    /* renamed from: a */
    private String m1645a(Location location, String str) {
        return StringUtil.format("{latitude:%f,longitude:%f,altitude:%f,accuracy:%f,heading:%f,velocity:%f,altitudeAccuracy:%d,timestamp:new Date('%s'),coordsType:'%s'}", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()), Double.valueOf(location.getAltitude()), Float.valueOf(location.getAccuracy()), Float.valueOf(location.getBearing()), Float.valueOf(location.getSpeed()), 0, Long.valueOf(location.getTime()), str);
    }

    /* renamed from: b */
    private void m1648b(int i) {
        if (this.f1570b != null) {
            b bVar = this.f1571c;
            if (bVar != null) {
                bVar.cancel();
            }
            b bVar2 = new b();
            this.f1571c = bVar2;
            this.f1570b.schedule(bVar2, i);
        }
    }

    /* renamed from: a */
    void m1651a(Location location, int i) {
        String str;
        IWebview iWebview;
        Log.i("geoListener", "successType==" + i);
        String strM1645a = m1645a(location, "wgs84");
        String str2 = this.f1581m;
        if (str2 != null && (iWebview = this.f1582n) != null) {
            Deprecated_JSUtil.excCallbackSuccess(iWebview, str2, strM1645a, true, false);
            m1654c(f1568u);
            this.f1581m = null;
            this.f1582n = null;
        }
        IWebview iWebview2 = this.f1577i;
        if (iWebview2 == null || (str = this.f1576h) == null) {
            return;
        }
        if (this.f1580l == null) {
            Deprecated_JSUtil.excCallbackSuccess(iWebview2, str, strM1645a, true, true);
        }
        this.f1580l = strM1645a;
    }

    /* renamed from: a */
    void m1650a(int i, String str, int i2) {
        String str2;
        IWebview iWebview;
        Log.i("geoListener", "failType==" + i2);
        m1654c(i2);
        String str3 = this.f1581m;
        if (str3 != null && (iWebview = this.f1582n) != null && this.f1574f == null && this.f1575g == null) {
            Deprecated_JSUtil.excCallbackError(iWebview, str3, DOMException.toJSON(i, str), true);
        }
        IWebview iWebview2 = this.f1577i;
        if (iWebview2 == null || (str2 = this.f1576h) == null || this.f1574f != null || this.f1575g != null) {
            return;
        }
        this.f1580l = null;
        Deprecated_JSUtil.excCallbackError(iWebview2, str2, DOMException.toJSON(i, str), true);
    }

    /* renamed from: a */
    void m1652a(IWebview iWebview, int i, String str, int i2) {
        this.f1582n = iWebview;
        this.f1581m = str;
        this.f1569a = i2;
        m1647a(i, f1564q);
    }

    /* renamed from: a */
    private void m1646a(int i) {
        this.f1583o += i;
        Logger.m894d("GeoListener", "mUseCount=" + this.f1583o);
    }

    /* renamed from: a */
    private boolean m1647a(int i, int i2) {
        b bVar;
        if (this.f1583o == 0) {
            if (this.f1574f == null && this.f1579k.isProviderEnabled("gps")) {
                this.f1574f = new C1748b(this.f1578j, this);
            }
            if (this.f1575g == null && this.f1579k.isProviderEnabled("network")) {
                this.f1575g = new C1749c(this.f1578j, this);
            }
            C1748b c1748b = this.f1574f;
            if (c1748b != null) {
                c1748b.m1656a(i);
            }
            C1749c c1749c = this.f1575g;
            if (c1749c != null) {
                c1749c.m1660a(i);
            }
            if (i2 == f1564q) {
                m1648b(this.f1569a);
            }
        }
        if (i2 == f1565r) {
            if (this.f1570b != null && (bVar = this.f1571c) != null) {
                bVar.cancel();
            }
            a aVar = new a();
            this.f1572d = aVar;
            long j = i;
            this.f1570b.schedule(aVar, j, j);
        }
        m1646a(1);
        if (this.f1575g != null || this.f1574f != null) {
            return true;
        }
        m1650a(f1563p, "get location fail.", f1568u);
        return false;
    }
}
