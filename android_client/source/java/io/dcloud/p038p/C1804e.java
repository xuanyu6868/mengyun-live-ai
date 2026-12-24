package io.dcloud.p038p;

import android.util.Log;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.util.Const;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.e */
/* loaded from: classes2.dex */
public class C1804e {

    /* renamed from: d */
    private static volatile C1804e f1717d;

    /* renamed from: a */
    private final Map f1718a = new HashMap();

    /* renamed from: b */
    private final Map f1719b = new a();

    /* renamed from: c */
    private final Map f1720c;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e$a */
    class a extends HashMap {
        a() {
            put(Const.TYPE_GG, "io.dcloud.sdk.poly.adapter.google.AdMobAdAdapter");
            put(Const.TYPE_PG, "io.dcloud.sdk.poly.adapter.pg.PGADAdapter");
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e$b */
    class b extends HashMap {
        b() {
            put(Const.TYPE_BD, "io.dcloud.sdk.poly.adapter.bd.BDAdAdapter");
            put(Const.TYPE_CSJ, "io.dcloud.sdk.poly.adapter.csj.CSJAdAdapter");
            put(Const.TYPE_GDT, "io.dcloud.sdk.poly.adapter.gdt.GDTADAdapter");
            put(Const.TYPE_SGM, "io.dcloud.sdk.poly.adapter.sgm.SGMADAdapter");
            put(Const.TYPE_KS, "io.dcloud.sdk.poly.adapter.ks.KSADAdapter");
            put(Const.TYPE_HW, "io.dcloud.sdk.poly.adapter.hw.HWAdAdapter");
            put(Const.TYPE_GM, "io.dcloud.sdk.poly.adapter.gm.DGMAdAdapter");
            putAll(C1804e.this.f1719b);
            put(Const.TYPE_WM, AbstractC1803d5.class.getName());
        }
    }

    private C1804e() {
        b bVar = new b();
        this.f1720c = bVar;
        for (K k : bVar.keySet()) {
            IAdAdapter iAdAdapterM1870a = m1870a((String) this.f1720c.get(k), k);
            if (iAdAdapterM1870a != null) {
                this.f1718a.put(k, iAdAdapterM1870a);
            }
        }
    }

    /* renamed from: b */
    public static C1804e m1872b() {
        if (f1717d == null) {
            synchronized (C1804e.class) {
                if (f1717d == null) {
                    f1717d = new C1804e();
                }
            }
        }
        return f1717d;
    }

    /* renamed from: c */
    public String m1877c(String str) {
        return this.f1719b.containsKey(str) ? Const.PROVIDER_TYPE_GLOBAL : Const.PROVIDER_TYPE_CHINA;
    }

    /* renamed from: a */
    public Map m1873a() {
        return this.f1718a;
    }

    /* renamed from: c */
    public List m1878c() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.addAll(this.f1718a.keySet());
        } catch (Exception unused) {
        }
        if (!arrayList.contains("dcloud")) {
            arrayList.add("dcloud");
        }
        return arrayList;
    }

    /* renamed from: a */
    private IAdAdapter m1870a(String str, String str2) {
        try {
            IAdAdapter iAdAdapter = (IAdAdapter) Class.forName(str).newInstance();
            if (!iAdAdapter.getAdapterSDKVersion().equalsIgnoreCase("1.9.9.82680")) {
                Log.e("uni-AD", str2 + " adapter version not match");
            }
            if (iAdAdapter.getSDKVersion() != null) {
                AbstractC1801d3.m1861a("uniAD", "SDKVersion:" + str2 + ":" + iAdAdapter.getSDKVersion());
            }
            return iAdAdapter;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public IAdAdapter m1876b(String str) {
        return (IAdAdapter) this.f1718a.get(str);
    }

    /* renamed from: a */
    public boolean m1875a(String str) {
        return this.f1720c.containsKey(str);
    }

    /* renamed from: a */
    public void m1874a(String str, IAdAdapter iAdAdapter) {
        this.f1718a.put(str, iAdAdapter);
    }
}
