package io.dcloud.p038p;

import android.app.Activity;
import android.text.TextUtils;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.util.BaseInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.c4 */
/* loaded from: classes2.dex */
class C1795c4 {

    /* renamed from: a */
    C1892s f1688a;

    /* renamed from: b */
    private ArrayList f1689b = new ArrayList();

    /* renamed from: c */
    private ArrayList f1690c;

    C1795c4(C1892s c1892s) {
        this.f1688a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        BaseInfo.sRunningApp = arrayList;
        this.f1690c = arrayList;
        this.f1688a = c1892s;
    }

    /* renamed from: a */
    boolean m1814a(C1810e5 c1810e5, ISysEventListener.SysEventType sysEventType, Object obj) {
        boolean z = c1810e5 == null;
        int size = this.f1689b.size();
        int i = size - 1;
        C1810e5 c1810e52 = null;
        boolean zOnExecute = false;
        while (true) {
            if (i < 0) {
                break;
            }
            C1810e5 c1810e53 = (C1810e5) this.f1689b.get(i);
            if (!z ? c1810e53 == c1810e5 : z) {
                zOnExecute |= c1810e53.onExecute(sysEventType, obj);
                if (zOnExecute && !C1810e5.m1936a(sysEventType)) {
                    c1810e52 = c1810e53;
                    break;
                }
                c1810e52 = c1810e53;
            }
            i--;
        }
        if (zOnExecute || !sysEventType.equals(ISysEventListener.SysEventType.onKeyUp) || size <= 1 || c1810e52 == null || ((Integer) ((Object[]) obj)[0]).intValue() != 4) {
            return zOnExecute;
        }
        this.f1688a.processEvent(IMgr.MgrType.WindowMgr, 20, c1810e52);
        return true;
    }

    /* renamed from: b */
    C1810e5 m1816b(String str) {
        C1810e5 c1810e5;
        ArrayList arrayList = this.f1689b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c1810e5 = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            c1810e5 = (C1810e5) obj;
            if (TextUtils.equals(c1810e5.obtainAppId(), str)) {
                break;
            }
        }
        Logger.m894d("AppCache", "removeWebApp " + c1810e5 + ";mAppIdList=" + this.f1690c);
        this.f1689b.remove(c1810e5);
        this.f1690c.remove(str);
        return c1810e5;
    }

    /* renamed from: c */
    public C1810e5 m1817c() {
        ArrayList arrayList = this.f1689b;
        if (arrayList != null && arrayList.size() == 1) {
            return (C1810e5) this.f1689b.get(0);
        }
        ArrayList arrayList2 = this.f1689b;
        if (arrayList2 == null || arrayList2.size() < 1) {
            return null;
        }
        C1810e5 c1810e5 = (C1810e5) this.f1689b.get(0);
        long j = c1810e5.f1841h1;
        for (int i = 1; i < this.f1689b.size(); i++) {
            C1810e5 c1810e52 = (C1810e5) this.f1689b.get(i);
            long j2 = c1810e52.f1841h1;
            if (j < j2) {
                c1810e5 = c1810e52;
                j = j2;
            }
        }
        return c1810e5;
    }

    /* renamed from: d */
    public C1810e5 m1818d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1810e5 c1810e5 = null;
        for (int i = 0; i < this.f1689b.size(); i++) {
            C1810e5 c1810e52 = (C1810e5) this.f1689b.get(i);
            long j = c1810e52.f1841h1;
            if (j < jCurrentTimeMillis) {
                c1810e5 = c1810e52;
                jCurrentTimeMillis = j;
            }
        }
        return c1810e5;
    }

    /* renamed from: e */
    protected int m1819e() {
        return this.f1689b.size();
    }

    /* renamed from: b */
    protected C1810e5 m1815b() {
        long j = 0;
        C1810e5 c1810e5 = null;
        for (int size = this.f1689b.size() - 1; size >= 0; size--) {
            C1810e5 c1810e52 = (C1810e5) this.f1689b.get(size);
            if (c1810e52.f1868u == 3) {
                long j2 = c1810e52.f1841h1;
                if (j2 > j) {
                    c1810e5 = c1810e52;
                    j = j2;
                }
            }
        }
        return c1810e5;
    }

    /* renamed from: a */
    protected C1810e5 m1811a(String str) {
        int iIndexOf = this.f1690c.indexOf(str);
        if (iIndexOf >= 0) {
            return (C1810e5) this.f1689b.get(iIndexOf);
        }
        return null;
    }

    /* renamed from: a */
    void m1813a(String str, C1810e5 c1810e5) {
        this.f1690c.add(str);
        this.f1689b.add(c1810e5);
    }

    /* renamed from: a */
    protected C1810e5 m1810a(Activity activity, C1810e5 c1810e5) {
        if (this.f1689b.contains(c1810e5)) {
            return null;
        }
        System.currentTimeMillis();
        if (this.f1689b.size() >= BaseInfo.s_Runing_App_Count_Max) {
            return m1818d();
        }
        return null;
    }

    /* renamed from: a */
    void m1812a() {
        this.f1689b.clear();
        this.f1690c.clear();
    }
}
