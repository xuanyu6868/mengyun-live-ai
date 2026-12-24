package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.p038p.AbstractC1862n;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.h3 */
/* loaded from: classes2.dex */
public class C1829h3 implements InterfaceC1912v1, InterfaceC1844k, InterfaceC1934z {

    /* renamed from: a */
    private C1782a5 f1974a;

    /* renamed from: d */
    private C1928y f1977d;

    /* renamed from: g */
    private int f1980g;

    /* renamed from: h */
    private InterfaceC1844k f1981h;

    /* renamed from: i */
    private int f1982i;

    /* renamed from: n */
    protected final DCloudAOLSlot f1987n;

    /* renamed from: o */
    protected final Activity f1988o;

    /* renamed from: b */
    private boolean f1975b = false;

    /* renamed from: c */
    private boolean f1976c = false;

    /* renamed from: e */
    private boolean f1978e = false;

    /* renamed from: f */
    private boolean f1979f = false;

    /* renamed from: j */
    private boolean f1983j = false;

    /* renamed from: k */
    private boolean f1984k = false;

    /* renamed from: l */
    private boolean f1985l = false;

    /* renamed from: m */
    private boolean f1986m = false;

    /* renamed from: p */
    private final List f1989p = new ArrayList();

    public C1829h3(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        this.f1987n = dCloudAOLSlot;
        this.f1988o = activity;
    }

    /* renamed from: m */
    private void m2048m() {
        boolean z = this.f1978e;
        if (z && this.f1975b) {
            if (m2056l()) {
                AbstractC1862n.a aVarM2474a = AbstractC1862n.m2474a(this.f1987n.getCount(), this.f1977d.mo1702e(), this.f1974a.mo1702e());
                if (aVarM2474a == null) {
                    m2057n();
                    return;
                }
                this.f1984k = true;
                for (DCBaseAOL dCBaseAOL : aVarM2474a.f2193d) {
                    if (dCBaseAOL.isSlotSupportBidding()) {
                        dCBaseAOL.biddingSuccess(aVarM2474a.f2191b, aVarM2474a.f2192c);
                    }
                }
                this.f1989p.addAll(aVarM2474a.f2193d);
            } else if (this.f1977d.mo1689a() >= this.f1974a.mo1689a()) {
                this.f1983j = true;
            } else {
                this.f1984k = true;
                this.f1977d.mo2052b(this.f1974a.mo1689a());
            }
            m2058o();
            return;
        }
        if (z && this.f1976c) {
            this.f1983j = true;
            this.f1989p.addAll(this.f1977d.mo1702e());
            m2058o();
            return;
        }
        boolean z2 = this.f1979f;
        if (z2 && this.f1975b) {
            this.f1984k = true;
            this.f1989p.addAll(this.f1974a.mo1702e());
            m2058o();
        } else if (z2 && this.f1976c) {
            m2057n();
        }
    }

    /* renamed from: a */
    public void m2049a(C1782a5 c1782a5) {
        this.f1974a = c1782a5;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1692a(C1921w4 c1921w4) {
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: b */
    public boolean mo1697b() {
        return this.f1983j;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: c */
    public void mo1699c(int i) {
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: d */
    public void mo1701d(int i) {
        this.f1980g = i;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: e */
    public boolean mo1703e(int i) {
        return true;
    }

    @Override // io.dcloud.p038p.InterfaceC1934z
    /* renamed from: f */
    public void mo2054f() {
        if (mo1697b()) {
            this.f1977d.mo2054f();
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: g */
    public boolean mo1704g() {
        C1782a5 c1782a5 = this.f1974a;
        return c1782a5 != null && this.f1977d != null && c1782a5.mo1704g() && this.f1977d.mo1704g();
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: h */
    public void mo1705h() throws IllegalAccessException, JSONException, InstantiationException {
        if (this.f1985l) {
            m2057n();
            return;
        }
        C1928y c1928y = this.f1977d;
        if (c1928y != null) {
            c1928y.mo1691a(this);
            this.f1977d.mo1705h();
        }
        C1782a5 c1782a5 = this.f1974a;
        if (c1782a5 != null) {
            c1782a5.mo1691a(this);
            this.f1974a.mo1705h();
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1844k
    /* renamed from: i */
    public DCBaseAOLLoader mo2055i() {
        return null;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: j */
    public void mo1706j() {
        if (this.f1983j) {
            this.f1977d.mo1706j();
        }
        if (this.f1984k) {
            this.f1974a.mo1706j();
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: k */
    public void mo1707k() {
        this.f1985l = true;
        C1928y c1928y = this.f1977d;
        if (c1928y != null) {
            c1928y.mo1707k();
        }
        C1782a5 c1782a5 = this.f1974a;
        if (c1782a5 != null) {
            c1782a5.mo1707k();
        }
    }

    /* renamed from: l */
    boolean m2056l() {
        int i = this.f1982i;
        return i == 10 || i == 4 || i == 5;
    }

    /* renamed from: n */
    protected void m2057n() {
        if (this.f1986m) {
            return;
        }
        this.f1986m = true;
        InterfaceC1844k interfaceC1844k = this.f1981h;
        if (interfaceC1844k != null) {
            interfaceC1844k.mo2053b(this);
        }
    }

    /* renamed from: o */
    protected void m2058o() {
        if (this.f1986m) {
            return;
        }
        this.f1986m = true;
        InterfaceC1844k interfaceC1844k = this.f1981h;
        if (interfaceC1844k != null) {
            interfaceC1844k.mo2050a(this);
        }
    }

    public String toString() {
        return "Bidding:" + this.f1977d.toString() + ",Usual:" + this.f1974a.toString();
    }

    /* renamed from: a */
    public void m2051a(C1928y c1928y) {
        this.f1977d = c1928y;
    }

    @Override // io.dcloud.p038p.InterfaceC1844k
    /* renamed from: b */
    public void mo2053b(InterfaceC1912v1 interfaceC1912v1) {
        if (interfaceC1912v1 == this.f1974a) {
            this.f1976c = true;
        } else if (interfaceC1912v1 == this.f1977d) {
            this.f1979f = true;
        }
        m2048m();
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: c */
    public int mo1698c() {
        return this.f1980g;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: d */
    public List mo1700d() {
        ArrayList arrayList = new ArrayList();
        C1928y c1928y = this.f1977d;
        if (c1928y != null) {
            arrayList.addAll(c1928y.mo1700d());
        }
        C1782a5 c1782a5 = this.f1974a;
        if (c1782a5 != null) {
            arrayList.addAll(c1782a5.mo1700d());
        }
        return arrayList;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: e */
    public List mo1702e() {
        if (m2056l()) {
            return this.f1989p;
        }
        if (this.f1983j) {
            return this.f1977d.mo1702e();
        }
        if (this.f1984k) {
            return this.f1974a.mo1702e();
        }
        return null;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1691a(InterfaceC1844k interfaceC1844k) {
        this.f1981h = interfaceC1844k;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public int mo1689a() {
        if (m2056l()) {
            if (this.f1989p.isEmpty()) {
                return -1;
            }
            AbstractC1862n.m2483a(this.f1989p);
            return ((DCBaseAOL) this.f1989p.get(r0.size() - 1)).getBiddingECPM();
        }
        if (this.f1983j) {
            return this.f1977d.mo1689a();
        }
        if (this.f1984k) {
            return this.f1974a.mo1689a();
        }
        return -1;
    }

    @Override // io.dcloud.p038p.InterfaceC1934z
    /* renamed from: b */
    public void mo2052b(int i) {
        if (mo1697b()) {
            this.f1977d.mo2052b(i);
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1690a(int i) {
        this.f1982i = i;
        C1928y c1928y = this.f1977d;
        if (c1928y != null) {
            c1928y.mo1690a(i);
        }
        C1782a5 c1782a5 = this.f1974a;
        if (c1782a5 != null) {
            c1782a5.mo1690a(i);
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1695a(String str) {
        C1928y c1928y = this.f1977d;
        if (c1928y != null) {
            c1928y.mo1695a(str);
        }
        C1782a5 c1782a5 = this.f1974a;
        if (c1782a5 != null) {
            c1782a5.mo1695a(str);
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1844k
    /* renamed from: a */
    public void mo2050a(InterfaceC1912v1 interfaceC1912v1) {
        if (interfaceC1912v1 == this.f1974a) {
            this.f1975b = true;
        } else if (interfaceC1912v1 == this.f1977d) {
            this.f1978e = true;
        }
        m2048m();
    }
}
