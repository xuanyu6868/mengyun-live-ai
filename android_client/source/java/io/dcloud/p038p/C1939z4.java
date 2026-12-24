package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.p038p.AbstractC1922x;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.IToggle;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import io.dcloud.sdk.core.util.Const;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.z4 */
/* loaded from: classes2.dex */
public class C1939z4 extends C1796c5 implements AbstractC1922x.a, IToggle {

    /* renamed from: A */
    private IToggle.CADLoadListener f2589A;

    /* renamed from: B */
    private boolean f2590B;

    /* renamed from: x */
    private C1870o1 f2591x;

    /* renamed from: y */
    protected boolean f2592y;

    /* renamed from: z */
    private List f2593z;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.z4$a */
    class a extends HashMap {
        a() {
            put(Const.DC_ADN, C1939z4.this);
        }
    }

    public C1939z4(Activity activity, int i) {
        super(activity, i);
        this.f2592y = false;
        this.f2593z = null;
        this.f2590B = false;
    }

    /* renamed from: b */
    private C1921w4 m3021b(C1905u0 c1905u0) {
        Iterator it = c1905u0.m2729d().iterator();
        while (it.hasNext()) {
            C1921w4 c1921w4 = (C1921w4) it.next();
            if (Const.TYPE_GM.equals(c1921w4.m2833l()) && c1921w4.m2842u()) {
                it.remove();
                return c1921w4;
            }
        }
        return null;
    }

    /* renamed from: c */
    private void m3022c(C1905u0 c1905u0) {
        C1921w4 c1921w4M3021b;
        IAdAdapter iAdAdapterM1876b = C1804e.m1872b().m1876b(Const.TYPE_GM);
        if (iAdAdapterM1876b == null || !c1905u0.m2727b().contains(Const.TYPE_GM) || (c1921w4M3021b = m3021b(c1905u0)) == null) {
            return;
        }
        m3020a(iAdAdapterM1876b, c1921w4M3021b);
    }

    @Override // io.dcloud.p038p.AbstractC1922x, io.dcloud.p038p.AbstractRunnableC1843j4
    /* renamed from: a */
    protected void mo2235a(C1905u0 c1905u0) {
        int i;
        if (AbstractC1862n.m2492f(mo2260a()) && (i = this.f2091d) != 14 && i != 5 && i != 7 && i != 11) {
            m3022c(c1905u0);
        }
        super.mo2235a(c1905u0);
    }

    /* renamed from: d */
    protected void mo2392d(int i, String str, JSONArray jSONArray) {
        super.mo1833a(i, str, jSONArray);
        if (mo2898g()) {
            m2896e();
        }
    }

    /* renamed from: e */
    protected void mo2393e(List list) {
        super.mo1839c(list);
        if (mo2898g()) {
            m2896e();
        }
    }

    @Override // io.dcloud.p038p.AbstractC1922x
    /* renamed from: g */
    public boolean mo2898g() {
        return this.f2592y;
    }

    @Override // io.dcloud.sdk.core.interfaces.IToggle
    public List getSuccessAds() {
        return this.f2593z;
    }

    /* renamed from: h */
    protected void m3023h() {
        this.f2590B = false;
        this.f2591x = null;
        this.f2592y = false;
        this.f2593z = null;
        this.f2589A = null;
    }

    @Override // io.dcloud.sdk.core.interfaces.IToggle
    public void setCADLoadListener(IToggle.CADLoadListener cADLoadListener) {
        this.f2589A = cADLoadListener;
    }

    /* renamed from: a */
    private void m3020a(IAdAdapter iAdAdapter, C1921w4 c1921w4) {
        this.f2592y = true;
        DCBaseAOLLoader ad = iAdAdapter.getAd(mo2260a(), this.f2089b);
        C1784b0 c1784b0M1789a = C1791c0.m1780a().m1789a(Const.TYPE_GM);
        if (c1784b0M1789a != null) {
            ad.initSDK(c1784b0M1789a.m1739a(), c1784b0M1789a.m1743b());
        }
        ad.setSlotAdInfo(c1921w4);
        ad.setLoadListener(this);
        ad.setLoadId(this.f2494n);
        this.f2089b.setRID(this.f2494n);
        ad.loadAd(new a());
    }

    @Override // io.dcloud.p038p.C1796c5, io.dcloud.p038p.AbstractC1922x
    /* renamed from: c */
    protected void mo1839c(List list) {
        if (this.f2592y) {
            this.f2593z = list;
            if (this.f2589A != null) {
                if (list != null && !list.isEmpty()) {
                    this.f2589A.onLoadSuccess(this.f2593z);
                    return;
                } else {
                    this.f2589A.onLoadFail(-5005, AOLErrorUtil.getErrorMsg(-5005));
                    return;
                }
            }
            return;
        }
        this.f1696w = false;
        mo2393e(list);
    }

    @Override // io.dcloud.p038p.AbstractC1922x.a
    /* renamed from: a */
    public void mo1694a(DCBaseAOLLoader dCBaseAOLLoader, List list, C1870o1 c1870o1) {
        if (this.f2592y) {
            this.f2591x = c1870o1;
            c1870o1.m2538f();
            ArrayList arrayList = new ArrayList();
            if (list == null) {
                arrayList.add(dCBaseAOLLoader);
            } else {
                arrayList.addAll(list);
            }
            this.f1696w = false;
            mo2393e(arrayList);
        }
    }

    @Override // io.dcloud.p038p.AbstractC1922x.a
    /* renamed from: a */
    public void mo1693a(DCBaseAOLLoader dCBaseAOLLoader, C1870o1 c1870o1) {
        if (this.f2592y) {
            this.f2591x = c1870o1;
            this.f1696w = false;
            mo2392d(-5005, AOLErrorUtil.getErrorMsg(-5005), new JSONArray().put(c1870o1.m2529b()));
        }
    }

    @Override // io.dcloud.p038p.C1796c5, io.dcloud.p038p.AbstractC1922x
    /* renamed from: a */
    protected void mo1833a(int i, String str, JSONArray jSONArray) {
        if (this.f2592y) {
            IToggle.CADLoadListener cADLoadListener = this.f2589A;
            if (cADLoadListener != null) {
                cADLoadListener.onLoadFail(i, jSONArray.toString());
                return;
            }
            return;
        }
        this.f1696w = false;
        mo2392d(i, str, jSONArray);
    }

    @Override // io.dcloud.p038p.AbstractC1938z3
    /* renamed from: a */
    protected void mo3016a(int i, String str, String str2, String str3, JSONArray jSONArray, long j) {
        if (this.f2592y) {
            C1870o1 c1870o1 = this.f2591x;
            if (c1870o1 == null) {
                return;
            } else {
                jSONArray.put(c1870o1.m2539g());
            }
        }
        if (this.f2590B) {
            return;
        }
        this.f2590B = true;
        super.mo3016a(i, str, str2, str3, jSONArray, j);
    }

    @Override // io.dcloud.p038p.C1796c5
    /* renamed from: a */
    public void mo1760a(DCloudAOLSlot dCloudAOLSlot, InterfaceC1925x2 interfaceC1925x2) {
        m3023h();
        super.mo1760a(dCloudAOLSlot, interfaceC1925x2);
    }
}
