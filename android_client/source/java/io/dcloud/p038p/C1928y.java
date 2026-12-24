package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.y */
/* loaded from: classes2.dex */
public class C1928y extends C1782a5 implements InterfaceC1934z {

    /* renamed from: v */
    private int f2515v;

    /* renamed from: w */
    private int f2516w;

    public C1928y(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        super(dCloudAOLSlot, activity);
        this.f2515v = 0;
        this.f2516w = 0;
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public int mo1689a() {
        return super.mo1689a();
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: b */
    public boolean mo1697b() {
        return true;
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: c */
    public void mo1699c(int i) {
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: d */
    public void mo1701d(int i) {
        int i2 = this.f1629t;
        if (i < i2 || i2 < 0) {
            this.f1629t = i;
        }
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: e */
    public boolean mo1703e(int i) {
        return true;
    }

    @Override // io.dcloud.p038p.InterfaceC1934z
    /* renamed from: f */
    public void mo2054f() {
        List list = this.f1620k;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((DCBaseAOL) it.next()).biddingSuccess(this.f2515v, this.f2516w);
            }
        }
        DCBaseAOL dCBaseAOL = this.f1619j;
        if (dCBaseAOL != null) {
            dCBaseAOL.biddingSuccess(this.f2515v, this.f2516w);
        }
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: k */
    public void mo1707k() {
        this.f1625p = true;
        if (this.f1611b) {
            return;
        }
        m1708l();
        if (this.f1615f.isEmpty()) {
            m1710p();
        } else {
            mo1712r();
        }
    }

    @Override // io.dcloud.p038p.C1782a5
    /* renamed from: r */
    protected void mo1712r() {
        if (mo1704g() || this.f1625p) {
            if (!m1709m()) {
                if (this.f1615f.size() <= 0) {
                    m1710p();
                    return;
                }
                AbstractC1862n.m2483a(this.f1615f);
                DCBaseAOL dCBaseAOL = (DCBaseAOL) this.f1615f.remove(0);
                this.f1619j = dCBaseAOL;
                this.f1617h.remove(dCBaseAOL);
                this.f2515v = this.f1619j.getBiddingECPM();
                if (this.f1615f.size() >= 1) {
                    DCBaseAOL dCBaseAOL2 = (DCBaseAOL) this.f1615f.remove(0);
                    this.f1617h.remove(dCBaseAOL2);
                    int biddingECPM = dCBaseAOL2.getBiddingECPM();
                    this.f2516w = biddingECPM;
                    dCBaseAOL2.biddingFail(this.f2515v, biddingECPM, 2);
                    Iterator it = this.f1615f.iterator();
                    while (it.hasNext()) {
                        ((DCBaseAOL) it.next()).biddingFail(this.f2515v, this.f2516w, 2);
                    }
                }
                Iterator it2 = this.f1616g.iterator();
                while (it2.hasNext()) {
                    ((DCBaseAOLLoader) it2.next()).biddingFail(this.f2515v, this.f2516w, 3);
                }
                m1711q();
                return;
            }
            if (this.f1618i.size() <= 0) {
                m1710p();
                return;
            }
            Iterator it3 = this.f1618i.values().iterator();
            ArrayList arrayList = new ArrayList();
            while (it3.hasNext()) {
                arrayList.addAll((Collection) it3.next());
            }
            AbstractC1862n.m2483a(arrayList);
            AbstractC1801d3.m1860a("level load success,total ads:" + arrayList.size());
            if (arrayList.size() > this.f1627r.getCount()) {
                List listSubList = arrayList.subList(0, this.f1627r.getCount());
                this.f1620k = listSubList;
                this.f2515v = ((DCBaseAOL) listSubList.get(0)).getBiddingECPM();
                List listSubList2 = arrayList.subList(this.f1627r.getCount(), arrayList.size());
                this.f2516w = ((DCBaseAOL) listSubList2.get(0)).getBiddingECPM();
                Iterator it4 = listSubList2.iterator();
                while (it4.hasNext()) {
                    ((DCBaseAOL) it4.next()).biddingFail(this.f2515v, this.f2516w, 2);
                }
            } else {
                this.f2515v = ((DCBaseAOL) arrayList.get(0)).getBiddingECPM();
                this.f1620k = arrayList;
            }
            m1711q();
        }
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.AbstractC1922x.a
    /* renamed from: a */
    public void mo1694a(DCBaseAOLLoader dCBaseAOLLoader, List list, C1870o1 c1870o1) throws IllegalAccessException, InstantiationException {
        if (this.f1625p || this.f1611b) {
            dCBaseAOLLoader.biddingFail(this.f2515v, this.f2516w, 1);
        }
        super.mo1694a(dCBaseAOLLoader, list, c1870o1);
    }

    @Override // io.dcloud.p038p.InterfaceC1934z
    /* renamed from: b */
    public void mo2052b(int i) {
        DCBaseAOL dCBaseAOL = this.f1619j;
        if (dCBaseAOL != null) {
            dCBaseAOL.biddingFail(i, this.f2515v, 2);
        }
    }

    @Override // io.dcloud.p038p.C1782a5, io.dcloud.p038p.AbstractC1922x.a
    /* renamed from: a */
    public void mo1693a(DCBaseAOLLoader dCBaseAOLLoader, C1870o1 c1870o1) throws IllegalAccessException, InstantiationException {
        if (this.f1625p || this.f1611b) {
            if (c1870o1.m2522a() == -5000) {
                dCBaseAOLLoader.biddingFail(this.f2515v, this.f2516w, 1);
            } else {
                dCBaseAOLLoader.biddingFail(this.f2515v, this.f2516w, 3);
            }
        }
        super.mo1693a(dCBaseAOLLoader, c1870o1);
    }
}
