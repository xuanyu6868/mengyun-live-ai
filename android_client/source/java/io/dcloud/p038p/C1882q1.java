package io.dcloud.p038p;

import android.content.Context;
import android.util.Log;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.p037js.geolocation.GeoManagerBase;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.q1 */
/* loaded from: classes2.dex */
public class C1882q1 {

    /* renamed from: a */
    AbsMgr f2285a;

    /* renamed from: b */
    GeoManagerBase f2286b = null;

    /* renamed from: c */
    GeoManagerBase f2287c = null;

    /* renamed from: d */
    GeoManagerBase f2288d = null;

    /* renamed from: e */
    boolean f2289e = false;

    public C1882q1(AbsMgr absMgr) {
        this.f2285a = absMgr;
    }

    /* renamed from: a */
    private GeoManagerBase m2605a(String str) {
        GeoManagerBase geoManagerBase;
        try {
            return (!str.equals("io.dcloud.js.geolocation.amap.AMapGeoManager") || (geoManagerBase = (GeoManagerBase) PlatformUtil.invokeMethod(str, "getInstance", null, new Class[]{Context.class}, new Object[]{this.f2285a.getContext()})) == null) ? (GeoManagerBase) Class.forName(str).getConstructor(Context.class).newInstance(this.f2285a.getContext()) : geoManagerBase;
        } catch (Exception unused) {
            Log.w("geoLoaction", str + " exception");
            return null;
        }
    }

    /* renamed from: a */
    public String m2606a(IWebview iWebview, String str, String[] strArr) {
        GeoManagerBase geoManagerBaseM2604a;
        if ("clearWatch".equals(str)) {
            GeoManagerBase geoManagerBase = this.f2288d;
            if (geoManagerBase != null && geoManagerBase.hasKey(strArr[0])) {
                geoManagerBaseM2604a = this.f2288d;
            } else {
                GeoManagerBase geoManagerBase2 = this.f2287c;
                if (geoManagerBase2 != null && geoManagerBase2.hasKey(strArr[0])) {
                    geoManagerBaseM2604a = this.f2287c;
                } else {
                    GeoManagerBase geoManagerBase3 = this.f2286b;
                    geoManagerBaseM2604a = (geoManagerBase3 == null || !geoManagerBase3.hasKey(strArr[0])) ? null : this.f2286b;
                }
            }
        } else {
            geoManagerBaseM2604a = m2604a(iWebview, strArr[4], strArr[3], strArr[0]);
        }
        if (geoManagerBaseM2604a != null) {
            geoManagerBaseM2604a.execute(iWebview, str, strArr);
        }
        return null;
    }

    /* renamed from: a */
    private GeoManagerBase m2604a(IWebview iWebview, String str, String str2, String str3) {
        GeoManagerBase geoManagerBaseM2605a;
        GeoManagerBase geoManagerBaseM2605a2;
        String str4 = PdrUtil.isEmpty(str2) ? "wgs84" : str2;
        if (PdrUtil.isEmpty(str)) {
            if (PdrUtil.isEquals(str4, "wgs84")) {
                geoManagerBaseM2605a2 = this.f2288d;
                if (geoManagerBaseM2605a2 == null) {
                    geoManagerBaseM2605a2 = m2605a("io.dcloud.js.geolocation.system.LocalGeoManager");
                }
                this.f2288d = geoManagerBaseM2605a2;
            } else if (PdrUtil.isEquals(str4, "gcj02")) {
                geoManagerBaseM2605a2 = this.f2287c;
                if (geoManagerBaseM2605a2 == null) {
                    geoManagerBaseM2605a2 = m2605a("io.dcloud.js.geolocation.amap.AMapGeoManager");
                }
                this.f2287c = geoManagerBaseM2605a2;
                if (geoManagerBaseM2605a2 == null) {
                    if (geoManagerBaseM2605a2 == null) {
                        geoManagerBaseM2605a2 = m2605a("io.dcloud.js.geolocation.baidu.BaiduGeoManager");
                    }
                    this.f2287c = geoManagerBaseM2605a2;
                }
            } else if (PdrUtil.isEquals(str4, "bd09") || PdrUtil.isEquals(str4, "bd09ll") || PdrUtil.isEquals(str4, "gcj02")) {
                geoManagerBaseM2605a2 = this.f2287c;
                if (geoManagerBaseM2605a2 == null) {
                    geoManagerBaseM2605a2 = m2605a("io.dcloud.js.geolocation.baidu.BaiduGeoManager");
                }
                this.f2287c = geoManagerBaseM2605a2;
            } else {
                geoManagerBaseM2605a2 = null;
            }
            if (geoManagerBaseM2605a2 == null) {
                Deprecated_JSUtil.execCallback(iWebview, str3, DOMException.toJSON(18, "not support " + str4), JSUtil.ERROR, true, false);
            }
            return geoManagerBaseM2605a2;
        }
        if (PdrUtil.isEquals("baidu", str)) {
            geoManagerBaseM2605a = this.f2286b;
            if (geoManagerBaseM2605a == null) {
                geoManagerBaseM2605a = m2605a("io.dcloud.js.geolocation.baidu.BaiduGeoManager");
            }
            this.f2286b = geoManagerBaseM2605a;
        } else if (PdrUtil.isEquals("amap", str)) {
            geoManagerBaseM2605a = this.f2287c;
            if (geoManagerBaseM2605a == null) {
                geoManagerBaseM2605a = m2605a("io.dcloud.js.geolocation.amap.AMapGeoManager");
            }
            this.f2287c = geoManagerBaseM2605a;
        } else {
            geoManagerBaseM2605a = this.f2288d;
            if (geoManagerBaseM2605a == null) {
                geoManagerBaseM2605a = m2605a("io.dcloud.js.geolocation.system.LocalGeoManager");
            }
            this.f2288d = geoManagerBaseM2605a;
        }
        if (geoManagerBaseM2605a == null) {
            Deprecated_JSUtil.execCallback(iWebview, str3, DOMException.toJSON(17, DOMException.MSG_GEOLOCATION_PROVIDER_ERROR), JSUtil.ERROR, true, false);
        }
        return geoManagerBaseM2605a;
    }

    /* renamed from: a */
    public void m2607a() {
        GeoManagerBase geoManagerBase = this.f2286b;
        if (geoManagerBase != null) {
            geoManagerBase.onDestroy();
        }
        GeoManagerBase geoManagerBase2 = this.f2288d;
        if (geoManagerBase2 != null) {
            geoManagerBase2.onDestroy();
        }
        GeoManagerBase geoManagerBase3 = this.f2287c;
        if (geoManagerBase3 != null) {
            geoManagerBase3.onDestroy();
        }
    }
}
