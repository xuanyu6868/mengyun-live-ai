package io.dcloud.p038p;

import android.app.Activity;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.api.custom.UniAdCustomAdapter;
import io.dcloud.p038p.AbstractC1922x;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.a5 */
/* loaded from: classes2.dex */
public class C1782a5 implements InterfaceC1912v1, AbstractC1922x.a {

    /* renamed from: j */
    protected DCBaseAOL f1619j;

    /* renamed from: o */
    protected int f1624o;

    /* renamed from: q */
    private InterfaceC1844k f1626q;

    /* renamed from: r */
    protected final DCloudAOLSlot f1627r;

    /* renamed from: s */
    protected final Activity f1628s;

    /* renamed from: a */
    private boolean f1610a = false;

    /* renamed from: b */
    protected volatile boolean f1611b = false;

    /* renamed from: c */
    private final List f1612c = new ArrayList();

    /* renamed from: d */
    private final AtomicInteger f1613d = new AtomicInteger(0);

    /* renamed from: e */
    private final b f1614e = new b();

    /* renamed from: f */
    protected List f1615f = new ArrayList();

    /* renamed from: g */
    protected List f1616g = new ArrayList();

    /* renamed from: h */
    protected List f1617h = new ArrayList();

    /* renamed from: i */
    protected Map f1618i = new HashMap();

    /* renamed from: k */
    protected List f1620k = new ArrayList();

    /* renamed from: l */
    private final List f1621l = new ArrayList();

    /* renamed from: m */
    private final Map f1622m = new HashMap();

    /* renamed from: n */
    private final List f1623n = new ArrayList();

    /* renamed from: p */
    protected boolean f1625p = false;

    /* renamed from: t */
    protected int f1629t = Integer.MIN_VALUE;

    /* renamed from: u */
    private String f1630u = "";

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.a5$b */
    private static class b {

        /* renamed from: a */
        private Integer f1631a;

        /* renamed from: b */
        private Integer f1632b;

        private b() {
            this.f1631a = 0;
            this.f1632b = 0;
        }

        /* renamed from: a */
        public boolean m1713a(Integer num) {
            return (num.compareTo(this.f1631a) >= 0) && (num.compareTo(this.f1632b) <= 0);
        }

        /* renamed from: b */
        public boolean m1714b(Integer num) {
            return num.compareTo(this.f1632b) <= 0;
        }

        /* renamed from: c */
        public void m1715c(Integer num) {
            if (m1713a(num)) {
                return;
            }
            if (num.intValue() > this.f1632b.intValue()) {
                this.f1632b = num;
            } else if (num.intValue() < this.f1631a.intValue()) {
                this.f1631a = num;
            }
        }

        public String toString() {
            return String.format("[%s, %s]", this.f1631a, this.f1632b);
        }
    }

    public C1782a5(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        this.f1627r = dCloudAOLSlot;
        this.f1628s = activity;
    }

    /* renamed from: f */
    private void m1685f(int i) {
        AtomicInteger atomicInteger = (AtomicInteger) this.f1622m.get(Integer.valueOf(i));
        if (atomicInteger == null) {
            this.f1622m.put(Integer.valueOf(i), new AtomicInteger(0));
        } else {
            atomicInteger.decrementAndGet();
        }
    }

    /* renamed from: i */
    private void m1686i() throws IllegalAccessException, InstantiationException {
        AbstractC1801d3.m1866d("ordered request list");
        m1687n();
        if (mo1704g()) {
            m1710p();
        }
    }

    /* renamed from: n */
    private void m1687n() throws IllegalAccessException, InstantiationException {
        if (this.f1625p || this.f1611b) {
            return;
        }
        if (this.f1612c.size() <= 0) {
            m1710p();
            return;
        }
        C1921w4 c1921w4 = (C1921w4) this.f1612c.remove(0);
        DCBaseAOLLoader dCBaseAOLLoaderM1696b = m1696b(c1921w4);
        if (dCBaseAOLLoaderM1696b == null) {
            AbstractC1801d3.m1862b("load sub slot fail cfg:" + c1921w4.toString());
            this.f1613d.decrementAndGet();
            m1687n();
            return;
        }
        dCBaseAOLLoaderM1696b.setLoadListener(this);
        this.f1617h.add(dCBaseAOLLoaderM1696b);
        dCBaseAOLLoaderM1696b.setSlotAdInfo(c1921w4);
        dCBaseAOLLoaderM1696b.setLoadId(this.f1630u);
        dCBaseAOLLoaderM1696b.loadAd(null);
    }

    /* renamed from: o */
    private void m1688o() throws IllegalAccessException, InstantiationException {
        if (!mo1697b()) {
            ArrayList arrayList = new ArrayList();
            if (this.f1618i.size() > 0) {
                if (this.f1621l.size() <= 0) {
                    for (List list : this.f1618i.values()) {
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        if (arrayList.size() >= this.f1627r.getCount()) {
                            break;
                        }
                    }
                } else {
                    for (Integer num : this.f1621l) {
                        for (DCBaseAOL dCBaseAOL : this.f1615f) {
                            if (dCBaseAOL.getShowSort() == num.intValue()) {
                                List list2 = (List) this.f1618i.get(dCBaseAOL);
                                if (list2 != null) {
                                    arrayList.addAll(list2);
                                }
                                if (arrayList.size() >= this.f1627r.getCount()) {
                                    break;
                                }
                            }
                        }
                        if (m1682a(num) > 0) {
                            break;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                if (arrayList.size() >= this.f1627r.getCount()) {
                    this.f1620k.addAll(arrayList.subList(0, this.f1627r.getCount()));
                    m1711q();
                } else if (mo1704g()) {
                    this.f1620k.addAll(arrayList);
                    m1711q();
                }
            }
        }
        mo1712r();
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1692a(C1921w4 c1921w4) {
        this.f1614e.m1715c(Integer.valueOf(c1921w4.m2824c()));
        this.f1612c.add(c1921w4);
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: b */
    public boolean mo1697b() {
        return false;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: c */
    public int mo1698c() {
        return this.f1629t;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: d */
    public void mo1701d(int i) {
        this.f1629t = i;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: e */
    public boolean mo1703e(int i) {
        return this.f1614e.m1714b(Integer.valueOf(i));
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: g */
    public boolean mo1704g() {
        return this.f1625p || this.f1613d.get() <= 0;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: h */
    public void mo1705h() throws IllegalAccessException, JSONException, InstantiationException {
        if (this.f1612c.isEmpty()) {
            m1710p();
            return;
        }
        if (this.f1625p) {
            m1710p();
            return;
        }
        m1684b(Operators.PLUS);
        if (mo1697b()) {
            m1683a(false);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (this.f1612c.size() <= 1) {
            this.f1613d.incrementAndGet();
            m1686i();
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1921w4 c1921w4 : this.f1612c) {
            this.f1613d.incrementAndGet();
            if (c1921w4.m2841t()) {
                try {
                    int iM2838q = c1921w4.m2838q();
                    if (iM2838q > 0) {
                        jSONObject.put(c1921w4.m2836o(), iM2838q);
                    }
                    int iM2828g = c1921w4.m2828g();
                    if (iM2828g > 0) {
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(c1921w4.m2833l());
                        jSONArray.put(iM2828g);
                        jSONObject2.put(c1921w4.m2836o(), jSONArray);
                    }
                } catch (Exception unused) {
                }
            }
            linkedHashMap.put(c1921w4.m2836o(), c1921w4);
        }
        if (jSONObject.length() <= 0 && jSONObject2.length() <= 0) {
            if (this.f1610a) {
                m1686i();
                return;
            } else {
                m1683a(false);
                return;
            }
        }
        List listM2477a = AbstractC1862n.m2477a(this.f1628s, new ArrayList(linkedHashMap.keySet()), this.f1627r.getAdpid(), jSONObject, jSONObject2);
        this.f1612c.clear();
        Iterator it = listM2477a.iterator();
        while (it.hasNext()) {
            C1921w4 c1921w42 = (C1921w4) linkedHashMap.get((String) it.next());
            if (c1921w42 != null) {
                this.f1612c.add(c1921w42);
            }
        }
        if (this.f1610a) {
            m1686i();
        } else {
            m1683a(true);
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: j */
    public void mo1706j() {
        if (this instanceof C1928y) {
            return;
        }
        this.f1610a = true;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: k */
    public void mo1707k() {
        this.f1625p = true;
        if (this.f1611b) {
            return;
        }
        m1708l();
        if (this.f1615f.isEmpty()) {
            m1710p();
            return;
        }
        Collections.sort(this.f1615f, new Comparator() { // from class: io.dcloud.p.a5$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1782a5.m1681a((DCBaseAOL) obj, (DCBaseAOL) obj2);
            }
        });
        if (!m1709m()) {
            this.f1619j = (DCBaseAOL) this.f1615f.get(0);
            m1711q();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f1615f.iterator();
        while (it.hasNext()) {
            List list = (List) this.f1618i.get((DCBaseAOL) it.next());
            if (list != null) {
                arrayList.addAll(list);
            }
            if (arrayList.size() >= this.f1627r.getCount()) {
                break;
            }
        }
        if (arrayList.size() <= 0) {
            m1710p();
            return;
        }
        if (arrayList.size() > this.f1627r.getCount()) {
            this.f1620k.addAll(arrayList.subList(0, this.f1627r.getCount()));
        } else {
            this.f1620k.addAll(arrayList);
        }
        m1711q();
    }

    /* renamed from: l */
    protected void m1708l() {
        if (this.f1617h.isEmpty()) {
            return;
        }
        this.f1617h.removeAll(this.f1615f);
        this.f1617h.removeAll(this.f1616g);
        Iterator it = this.f1617h.iterator();
        while (it.hasNext()) {
            this.f1623n.add(((DCBaseAOLLoader) it.next()).makeFillRate());
        }
        this.f1617h.clear();
    }

    /* renamed from: m */
    boolean m1709m() {
        int i = this.f1624o;
        return i == 10 || i == 4 || i == 5;
    }

    /* renamed from: p */
    protected void m1710p() {
        if (this.f1611b) {
            return;
        }
        AbstractC1801d3.m1860a("current level load fail.level:" + this.f1629t);
        this.f1611b = true;
        m1708l();
        InterfaceC1844k interfaceC1844k = this.f1626q;
        if (interfaceC1844k != null) {
            interfaceC1844k.mo2053b(this);
        }
    }

    /* renamed from: q */
    protected void m1711q() {
        if (this.f1611b) {
            return;
        }
        if (m1709m()) {
            AbstractC1801d3.m1860a("current level load success.level:" + this.f1629t + ";count:" + this.f1620k.size());
        } else {
            AbstractC1801d3.m1860a("current level load success.level:" + this.f1629t + ";slot:" + this.f1619j.getSlotId() + ";ss:" + this.f1619j.getShowSort());
        }
        this.f1611b = true;
        m1708l();
        InterfaceC1844k interfaceC1844k = this.f1626q;
        if (interfaceC1844k != null) {
            interfaceC1844k.mo2050a(this);
        }
    }

    /* renamed from: r */
    protected void mo1712r() throws IllegalAccessException, InstantiationException {
        if (mo1704g()) {
            if (this.f1615f.isEmpty()) {
                m1710p();
            }
        } else if (this.f1610a) {
            m1686i();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("print all slot cfg:level:");
        sb.append(this.f1629t);
        sb.append(";");
        for (C1921w4 c1921w4 : this.f1612c) {
            sb.append(c1921w4.m2833l());
            sb.append(":");
            sb.append(c1921w4.m2836o());
            sb.append(":show:");
            sb.append(c1921w4.m2835n());
            sb.append(",");
        }
        return sb.toString();
    }

    /* renamed from: b */
    protected DCBaseAOLLoader m1696b(C1921w4 c1921w4) throws IllegalAccessException, InstantiationException {
        InterfaceC1844k interfaceC1844k;
        IAdAdapter iAdAdapterM1876b = C1804e.m1872b().m1876b(c1921w4.m2833l());
        C1784b0 c1784b0M1789a = C1791c0.m1780a().m1789a(c1921w4.m2833l());
        if (iAdAdapterM1876b == null && !C1804e.m1872b().m1875a(c1921w4.m2833l())) {
            if (c1784b0M1789a != null && c1784b0M1789a.m1752h()) {
                try {
                    Object objNewInstance = Class.forName(c1784b0M1789a.m1747d()).newInstance();
                    if (objNewInstance instanceof UniAdCustomAdapter) {
                        C1804e.m1872b().m1874a(c1921w4.m2833l(), (UniAdCustomAdapter) objNewInstance);
                        iAdAdapterM1876b = (UniAdCustomAdapter) objNewInstance;
                    }
                } catch (Exception unused) {
                }
            } else if (this.f1624o == 1 && (iAdAdapterM1876b = C1804e.m1872b().m1876b("dcloud")) == null) {
                iAdAdapterM1876b = new C1887r0();
                C1804e.m1872b().m1874a("dcloud", iAdAdapterM1876b);
            }
        }
        if (iAdAdapterM1876b == null || !iAdAdapterM1876b.isSupport()) {
            return null;
        }
        if (c1921w4.m2833l().equalsIgnoreCase("dcloud") && (interfaceC1844k = this.f1626q) != null) {
            DCBaseAOLLoader dCBaseAOLLoaderMo2055i = interfaceC1844k.mo2055i();
            dCBaseAOLLoaderMo2055i.setPlatform(null, "dcloud");
            return dCBaseAOLLoaderMo2055i;
        }
        DCBaseAOLLoader ad = iAdAdapterM1876b.getAd(this.f1628s, this.f1627r);
        if (c1784b0M1789a == null || ad == null) {
            return null;
        }
        if (c1784b0M1789a.m1752h()) {
            ad.initSDK(c1784b0M1789a.m1739a(), iAdAdapterM1876b, c1784b0M1789a.m1749e());
        } else {
            ad.initSDK(c1784b0M1789a.m1739a(), c1784b0M1789a.m1743b());
            if (c1784b0M1789a.m1751g() != null) {
                ad.setPlatform(c1784b0M1789a.m1751g(), c1784b0M1789a.m1745c());
            }
        }
        return ad;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: c */
    public void mo1699c(int i) {
        Iterator it = this.f1612c.iterator();
        while (it.hasNext()) {
            if (((C1921w4) it.next()).m2824c() <= i) {
                it.remove();
            }
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: d */
    public List mo1700d() {
        return this.f1623n;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: e */
    public List mo1702e() {
        if (m1709m()) {
            return this.f1620k;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f1619j);
        return arrayList;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1691a(InterfaceC1844k interfaceC1844k) {
        this.f1626q = interfaceC1844k;
    }

    /* renamed from: a */
    private void m1683a(boolean z) throws IllegalAccessException, InstantiationException {
        AtomicInteger atomicInteger;
        int i = 0;
        this.f1613d.set(0);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (C1921w4 c1921w4 : this.f1612c) {
            DCBaseAOLLoader dCBaseAOLLoaderM1696b = m1696b(c1921w4);
            if (dCBaseAOLLoaderM1696b != null) {
                this.f1613d.incrementAndGet();
                if (z) {
                    c1921w4.m2822a(i2);
                    i2++;
                }
                dCBaseAOLLoaderM1696b.setSlotAdInfo(c1921w4);
                dCBaseAOLLoaderM1696b.setLoadListener(this);
                arrayList.add(dCBaseAOLLoaderM1696b);
                if (!this.f1621l.contains(Integer.valueOf(c1921w4.m2835n()))) {
                    this.f1621l.add(Integer.valueOf(c1921w4.m2835n()));
                }
                if (this.f1622m.containsKey(Integer.valueOf(c1921w4.m2835n()))) {
                    atomicInteger = (AtomicInteger) this.f1622m.get(Integer.valueOf(c1921w4.m2835n()));
                } else {
                    atomicInteger = new AtomicInteger(0);
                }
                atomicInteger.incrementAndGet();
                this.f1622m.put(Integer.valueOf(c1921w4.m2835n()), atomicInteger);
            } else {
                AbstractC1801d3.m1862b("load sub slot fail cfg:" + c1921w4.toString());
            }
        }
        AbstractC1801d3.m1860a("level start load.current:" + this.f1629t + ",valid ads:" + arrayList.size());
        if (arrayList.size() > 0) {
            if (this.f1621l.size() > 1) {
                Collections.sort(this.f1621l);
            }
            this.f1617h.addAll(arrayList);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                DCBaseAOLLoader dCBaseAOLLoader = (DCBaseAOLLoader) obj;
                dCBaseAOLLoader.setLoadId(this.f1630u);
                dCBaseAOLLoader.loadAd(null);
            }
            return;
        }
        m1710p();
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public int mo1689a() {
        if (m1709m()) {
            List list = this.f1620k;
            if (list == null || list.isEmpty()) {
                return -1;
            }
            AbstractC1862n.m2483a(this.f1620k);
            return ((DCBaseAOL) this.f1620k.get(r0.size() - 1)).getBiddingECPM();
        }
        DCBaseAOL dCBaseAOL = this.f1619j;
        if (dCBaseAOL != null) {
            return dCBaseAOL.getBiddingECPM();
        }
        return -1;
    }

    /* renamed from: b */
    private void m1684b(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 70; i++) {
            sb.append(str);
        }
        AbstractC1801d3.m1866d(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m1681a(DCBaseAOL dCBaseAOL, DCBaseAOL dCBaseAOL2) {
        return Integer.compare(dCBaseAOL.getShowSort(), dCBaseAOL2.getShowSort());
    }

    @Override // io.dcloud.p038p.AbstractC1922x.a
    /* renamed from: a */
    public void mo1694a(DCBaseAOLLoader dCBaseAOLLoader, List list, C1870o1 c1870o1) throws IllegalAccessException, InstantiationException {
        if (!this.f1630u.equalsIgnoreCase(dCBaseAOLLoader.getLoadId()) || this.f1625p || this.f1611b) {
            return;
        }
        this.f1613d.decrementAndGet();
        this.f1615f.add(dCBaseAOLLoader);
        this.f1623n.add(c1870o1);
        m1685f(dCBaseAOLLoader.getShowSort());
        AbstractC1801d3.m1866d("level ad load success!current sub slot:" + dCBaseAOLLoader.getSlotId() + ";ss;" + dCBaseAOLLoader.getShowSort() + ";type;" + dCBaseAOLLoader.getType());
        if (m1709m()) {
            this.f1618i.put(dCBaseAOLLoader, list);
        }
        if (m1709m()) {
            if (this.f1610a) {
                this.f1620k.addAll(list);
                m1711q();
                mo1712r();
            } else {
                m1688o();
            }
        } else {
            if (!mo1697b()) {
                if (this.f1621l.size() > 1 && !this.f1610a) {
                    for (Integer num : this.f1621l) {
                        if (dCBaseAOLLoader.getShowSort() > num.intValue()) {
                            AbstractC1801d3.m1860a("check ss smaller than this.ss:" + num + ";unfinished ss count:" + m1682a(num));
                            if (m1682a(num) > 0) {
                                break;
                            }
                        }
                    }
                    this.f1619j = dCBaseAOLLoader;
                    m1711q();
                } else {
                    this.f1619j = dCBaseAOLLoader;
                    m1711q();
                }
            }
            mo1712r();
        }
        m1684b(Operators.SUB);
    }

    /* renamed from: a */
    private int m1682a(Integer num) {
        AtomicInteger atomicInteger = (AtomicInteger) this.f1622m.get(num);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // io.dcloud.p038p.AbstractC1922x.a
    /* renamed from: a */
    public void mo1693a(DCBaseAOLLoader dCBaseAOLLoader, C1870o1 c1870o1) throws IllegalAccessException, InstantiationException {
        if (!this.f1630u.equalsIgnoreCase(dCBaseAOLLoader.getLoadId()) || this.f1625p || this.f1611b) {
            return;
        }
        this.f1613d.decrementAndGet();
        this.f1616g.add(dCBaseAOLLoader);
        this.f1623n.add(c1870o1);
        m1685f(dCBaseAOLLoader.getShowSort());
        AbstractC1801d3.m1862b("level ad load fail.current sub slot:" + dCBaseAOLLoader.getSlotId() + ";ss:" + dCBaseAOLLoader.getShowSort() + ";type:" + dCBaseAOLLoader.getType());
        if (m1709m()) {
            m1688o();
        } else {
            if (this.f1621l.size() > 1 && !this.f1610a && !mo1697b() && this.f1615f.size() > 0) {
                for (Integer num : this.f1621l) {
                    if (dCBaseAOLLoader.getShowSort() <= num.intValue()) {
                        Iterator it = this.f1615f.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            DCBaseAOL dCBaseAOL = (DCBaseAOL) it.next();
                            if (dCBaseAOL.getShowSort() == num.intValue()) {
                                AbstractC1801d3.m1862b("check ss large than this.slot:" + dCBaseAOL.getSlotId() + ";ss:" + dCBaseAOL.getShowSort());
                                this.f1619j = dCBaseAOL;
                                m1711q();
                                break;
                            }
                        }
                        if (m1682a(num) > 0) {
                            break;
                        }
                    } else if (dCBaseAOLLoader.getShowSort() > num.intValue()) {
                        AbstractC1801d3.m1862b("check ss smaller than this.ss:" + num + ";unfinished ss count:" + m1682a(num));
                        if (m1682a(num) > 0) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            mo1712r();
        }
        m1684b(Operators.SUB);
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1690a(int i) {
        this.f1624o = i;
    }

    @Override // io.dcloud.p038p.InterfaceC1912v1
    /* renamed from: a */
    public void mo1695a(String str) {
        this.f1630u = str;
    }
}
