package io.dcloud.p038p;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.p038p.AbstractC1862n;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.x */
/* loaded from: classes2.dex */
public abstract class AbstractC1922x extends AbstractRunnableC1843j4 implements InterfaceC1844k {

    /* renamed from: f */
    private final List f2486f;

    /* renamed from: g */
    private final List f2487g;

    /* renamed from: h */
    private InterfaceC1912v1 f2488h;

    /* renamed from: i */
    private boolean f2489i;

    /* renamed from: j */
    private final Handler f2490j;

    /* renamed from: k */
    private final int f2491k;

    /* renamed from: l */
    private final int f2492l;

    /* renamed from: m */
    private long f2493m;

    /* renamed from: n */
    protected String f2494n;

    /* renamed from: o */
    private boolean f2495o;

    /* renamed from: p */
    private C1905u0 f2496p;

    /* renamed from: q */
    private Set f2497q;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.x$a */
    public interface a {
        /* renamed from: a */
        void mo1693a(DCBaseAOLLoader dCBaseAOLLoader, C1870o1 c1870o1);

        /* renamed from: a */
        void mo1694a(DCBaseAOLLoader dCBaseAOLLoader, List list, C1870o1 c1870o1);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.x$b */
    private class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AbstractC1922x.this.m2895k();
        }
    }

    public AbstractC1922x(Activity activity) {
        super(activity);
        this.f2486f = new ArrayList();
        this.f2487g = new ArrayList();
        this.f2489i = false;
        this.f2491k = 3;
        this.f2492l = 18000;
        this.f2493m = 0L;
        this.f2494n = "";
        this.f2495o = false;
        this.f2497q = new HashSet();
        this.f2490j = new b(AbstractC1787b3.m1766a().getLooper());
    }

    /* renamed from: c */
    private void m2892c(int i, String str) {
        m2890b(i, str, null);
    }

    /* renamed from: h */
    private void m2893h() {
        this.f2089b.setRID(this.f2494n);
        long jM2730e = this.f2496p.m2730e() - (SystemClock.elapsedRealtime() - this.f2493m);
        if (jM2730e <= 0) {
            m2892c(-5005, AOLErrorUtil.getErrorMsg(-5018));
            return;
        }
        this.f2490j.removeMessages(3);
        this.f2490j.sendEmptyMessageDelayed(3, jM2730e);
        if (this.f2091d != this.f2496p.m2731f() && (this.f2091d != 4 || this.f2496p.m2731f() != 5)) {
            m2892c(-5011, AOLErrorUtil.getErrorMsg(-5011));
            return;
        }
        List listM2729d = this.f2496p.m2729d();
        if (listM2729d == null || listM2729d.isEmpty()) {
            m2892c(-5019, AOLErrorUtil.getErrorMsg(-5019));
            return;
        }
        if (m2889a(this.f2496p, listM2729d)) {
            return;
        }
        AbstractC1801d3.m1860a("level load finish.total:" + this.f2486f.size());
        Iterator it = this.f2486f.iterator();
        while (it.hasNext()) {
            AbstractC1801d3.m1860a(((InterfaceC1912v1) it.next()).toString());
        }
        m2894j();
    }

    /* renamed from: j */
    private void m2894j() {
        if (this.f2486f.size() <= 0 || this.f2489i) {
            if (this.f2488h != null) {
                if (!mo2898g()) {
                    ((InterfaceC1934z) this.f2488h).mo2054f();
                }
                m2891b(this.f2488h.mo1702e());
            }
            m2896e();
            return;
        }
        InterfaceC1912v1 interfaceC1912v1 = (InterfaceC1912v1) this.f2486f.remove(0);
        InterfaceC1912v1 interfaceC1912v12 = this.f2488h;
        if (interfaceC1912v12 == null || interfaceC1912v12.mo1689a() <= 0) {
            this.f2487g.add(interfaceC1912v1);
            interfaceC1912v1.mo1695a(this.f2494n);
            interfaceC1912v1.mo1705h();
            return;
        }
        AbstractC1801d3.m1860a("is necessary to load next:" + interfaceC1912v1.mo1703e(this.f2488h.mo1689a()) + ",next level:" + interfaceC1912v1.mo1698c());
        if (!interfaceC1912v1.mo1703e(this.f2488h.mo1689a())) {
            m2894j();
            return;
        }
        interfaceC1912v1.mo1699c(this.f2488h.mo1689a());
        this.f2487g.add(interfaceC1912v1);
        interfaceC1912v1.mo1695a(this.f2494n);
        interfaceC1912v1.mo1705h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m2895k() {
        this.f2489i = true;
        AbstractC1801d3.m1862b("this slot:time out");
        if (this.f2487g.isEmpty()) {
            m2888a(new JSONArray());
            return;
        }
        for (InterfaceC1912v1 interfaceC1912v1 : this.f2487g) {
            if (!interfaceC1912v1.mo1704g()) {
                interfaceC1912v1.mo1707k();
            }
        }
    }

    /* renamed from: a */
    protected abstract void mo1833a(int i, String str, JSONArray jSONArray);

    @Override // io.dcloud.p038p.AbstractC1938z3
    /* renamed from: b */
    protected boolean mo2263b() {
        return 1 == this.f2496p.m2728c();
    }

    /* renamed from: c */
    protected abstract void mo1839c(List list);

    /* renamed from: e */
    protected void m2896e() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f2493m;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f2487g.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((InterfaceC1912v1) it.next()).mo1700d());
        }
        JSONArray jSONArray = new JSONArray();
        m2887a(arrayList, jSONArray, jElapsedRealtime);
        m2888a(jSONArray);
    }

    /* renamed from: f */
    boolean m2897f() {
        int i = this.f2091d;
        return i == 10 || i == 4 || i == 5;
    }

    /* renamed from: g */
    public boolean mo2898g() {
        return false;
    }

    /* renamed from: i */
    public DCBaseAOLLoader mo2055i() {
        return null;
    }

    @Override // io.dcloud.p038p.AbstractRunnableC1843j4, java.lang.Runnable
    public void run() {
        this.f2494n = UUID.randomUUID().toString();
        this.f2487g.clear();
        this.f2486f.clear();
        this.f2497q.clear();
        this.f2488h = null;
        this.f2489i = false;
        this.f2495o = false;
        this.f2490j.sendEmptyMessageDelayed(3, 18000L);
        this.f2493m = SystemClock.elapsedRealtime();
        super.run();
    }

    @Override // io.dcloud.p038p.AbstractRunnableC1843j4
    /* renamed from: a */
    protected void mo2235a(C1905u0 c1905u0) {
        this.f2496p = c1905u0;
        this.f2089b.setAdpid(c1905u0.m2726a());
        m2893h();
    }

    @Override // io.dcloud.p038p.InterfaceC1844k
    /* renamed from: b */
    public void mo2053b(InterfaceC1912v1 interfaceC1912v1) {
        m2894j();
    }

    /* renamed from: b */
    private void m2890b(int i, String str, JSONArray jSONArray) {
        if (this.f2495o) {
            return;
        }
        this.f2495o = true;
        AbstractC1801d3.m1862b("this slot:all fail");
        this.f2490j.removeMessages(3);
        mo1833a(i, str, jSONArray);
    }

    @Override // io.dcloud.p038p.AbstractRunnableC1843j4
    /* renamed from: a */
    protected void mo2233a(int i, String str) {
        m2890b(i, str, null);
    }

    /* renamed from: a */
    private boolean m2889a(C1905u0 c1905u0, List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        C1928y c1928y = null;
        while (it.hasNext()) {
            C1921w4 c1921w4 = (C1921w4) it.next();
            int iM2827f = c1921w4.m2827f();
            if (c1921w4.m2842u()) {
                if (c1928y == null) {
                    c1928y = new C1928y(this.f2089b, this.f2090c);
                    c1928y.mo1690a(c1905u0.m2731f());
                    if (c1905u0.m2732g()) {
                        c1928y.mo1706j();
                    }
                }
                c1928y.mo1701d(iM2827f);
                c1928y.mo1692a(c1921w4);
            } else {
                InterfaceC1912v1 interfaceC1912v1 = (InterfaceC1912v1) map.get(Integer.valueOf(iM2827f));
                if (interfaceC1912v1 != null) {
                    interfaceC1912v1.mo1692a(c1921w4);
                } else {
                    C1782a5 c1782a5 = new C1782a5(this.f2089b, this.f2090c);
                    if (c1905u0.m2732g()) {
                        c1782a5.mo1706j();
                    }
                    c1782a5.mo1690a(c1905u0.m2731f());
                    c1782a5.mo1691a(this);
                    c1782a5.mo1701d(c1921w4.m2827f());
                    c1782a5.mo1692a(c1921w4);
                    map.put(Integer.valueOf(c1921w4.m2827f()), c1782a5);
                }
            }
        }
        if (c1928y != null) {
            if (map.containsKey(Integer.valueOf(c1928y.mo1698c()))) {
                C1829h3 c1829h3 = new C1829h3(this.f2089b, this.f2090c);
                c1829h3.m2051a(c1928y);
                c1829h3.m2049a((C1782a5) map.get(Integer.valueOf(c1928y.mo1698c())));
                c1829h3.mo1701d(c1928y.mo1698c());
                c1829h3.mo1691a(this);
                c1829h3.mo1690a(c1905u0.m2731f());
                if (c1905u0.m2732g()) {
                    c1829h3.mo1706j();
                }
                map.put(Integer.valueOf(c1928y.mo1698c()), c1829h3);
            } else {
                c1928y.mo1691a(this);
                map.put(Integer.valueOf(c1928y.mo1698c()), c1928y);
            }
        }
        this.f2486f.addAll(map.values());
        if (this.f2486f.size() > 1) {
            Collections.sort(this.f2486f, new Comparator() { // from class: io.dcloud.p.x$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return AbstractC1922x.m2884a((InterfaceC1912v1) obj, (InterfaceC1912v1) obj2);
                }
            });
            return false;
        }
        if (map.size() == 1) {
            return false;
        }
        m2892c(-5020, AOLErrorUtil.getErrorMsg(-5020));
        return true;
    }

    /* renamed from: b */
    private void m2891b(List list) {
        if (this.f2495o) {
            return;
        }
        this.f2495o = true;
        if (AbstractC1923x0.f2499a) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                DCBaseAOL dCBaseAOL = (DCBaseAOL) it.next();
                AbstractC1801d3.m1860a("success!index:" + i + ";ad:" + dCBaseAOL.toString() + ";type:" + dCBaseAOL.getType() + ",id:" + dCBaseAOL.getSlotId() + ",isbid:" + dCBaseAOL.isSlotSupportBidding() + ",bidPrice:" + dCBaseAOL.getBiddingECPM());
                i++;
            }
        }
        this.f2490j.removeMessages(3);
        m2886a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m2884a(InterfaceC1912v1 interfaceC1912v1, InterfaceC1912v1 interfaceC1912v12) {
        return Integer.compare(interfaceC1912v1.mo1698c(), interfaceC1912v12.mo1698c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.dcloud.p038p.AbstractC1938z3
    /* renamed from: a */
    public Activity mo2260a() {
        return this.f2090c;
    }

    @Override // io.dcloud.p038p.InterfaceC1844k
    /* renamed from: a */
    public void mo2050a(InterfaceC1912v1 interfaceC1912v1) {
        AbstractC1801d3.m1860a("level load success.current:" + interfaceC1912v1.mo1698c() + ",is bid:" + interfaceC1912v1.mo1697b());
        if (interfaceC1912v1.mo1697b()) {
            this.f2488h = interfaceC1912v1;
            m2894j();
            return;
        }
        InterfaceC1912v1 interfaceC1912v12 = this.f2488h;
        if (interfaceC1912v12 != null && (interfaceC1912v12 instanceof InterfaceC1934z)) {
            if (m2897f()) {
                AbstractC1862n.a aVarM2474a = AbstractC1862n.m2474a(this.f2089b.getCount(), this.f2488h.mo1702e(), interfaceC1912v1.mo1702e());
                if (aVarM2474a == null) {
                    this.f2488h = null;
                    m2894j();
                    return;
                }
                if (!mo2898g()) {
                    for (DCBaseAOL dCBaseAOL : aVarM2474a.f2193d) {
                        if (dCBaseAOL.isSlotSupportBidding()) {
                            dCBaseAOL.biddingSuccess(aVarM2474a.f2191b, aVarM2474a.f2192c);
                        }
                    }
                }
                m2891b(aVarM2474a.f2193d);
            } else if (interfaceC1912v1.mo1689a() > this.f2488h.mo1689a()) {
                ((InterfaceC1934z) this.f2488h).mo2052b(interfaceC1912v1.mo1689a());
                m2891b(interfaceC1912v1.mo1702e());
            } else {
                if (!mo2898g()) {
                    ((InterfaceC1934z) this.f2488h).mo2054f();
                }
                m2891b(this.f2488h.mo1702e());
            }
        } else {
            m2891b(interfaceC1912v1.mo1702e());
        }
        m2896e();
    }

    /* renamed from: a */
    private void m2887a(List list, JSONArray jSONArray, long j) {
        if (list.isEmpty()) {
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1870o1 c1870o1 = (C1870o1) it.next();
            if (c1870o1.m2536e()) {
                if (this.f2497q.contains(c1870o1.m2532c())) {
                    c1870o1.m2538f();
                }
                if (c1870o1.m2533d() == 0) {
                    jSONArray.put(c1870o1.m2529b());
                }
                jSONArray2.put(c1870o1.m2539g());
            }
        }
        AbstractC1801d3.m1862b("collection data:load time:" + j);
        mo3016a(this.f2496p.m2731f(), this.f2089b.getAdpid(), this.f2496p.m2732g() ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT, this.f2089b.getEI(), jSONArray2, j);
    }

    /* renamed from: a */
    private void m2888a(JSONArray jSONArray) {
        if (this.f2489i) {
            m2890b(-5005, AOLErrorUtil.getErrorMsg(-5018), jSONArray);
        } else {
            m2890b(-5005, AOLErrorUtil.getErrorMsg(-5005), jSONArray);
        }
    }

    /* renamed from: a */
    private void m2886a(List list) {
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f2497q.add(((DCBaseAOL) it.next()).getSlotId());
            }
        }
        mo1839c(list);
    }
}
