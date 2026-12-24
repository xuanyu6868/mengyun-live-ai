package io.dcloud.p038p;

import io.dcloud.common.DHInterface.IPdrModule;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.s3 */
/* loaded from: classes2.dex */
public class C1896s3 {

    /* renamed from: b */
    private static C1896s3 f2377b;

    /* renamed from: a */
    private volatile ConcurrentMap f2378a = new ConcurrentHashMap();

    private C1896s3() {
    }

    /* renamed from: a */
    public static C1896s3 m2689a() {
        if (f2377b == null) {
            f2377b = new C1896s3();
        }
        return f2377b;
    }

    /* renamed from: b */
    public void m2693b() {
        Iterator it = this.f2378a.keySet().iterator();
        while (it.hasNext()) {
            IPdrModule iPdrModule = (IPdrModule) this.f2378a.remove((String) it.next());
            if (iPdrModule != null) {
                iPdrModule.onDestroy();
            }
        }
    }

    /* renamed from: a */
    public void m2692a(Map map) {
        if (map != null) {
            for (String str : map.keySet()) {
                m2691a(str, (Class) map.get(str));
            }
        }
    }

    /* renamed from: a */
    public void m2691a(String str, Class cls) {
        if (cls != null) {
            try {
                this.f2378a.put(str, (IPdrModule) cls.newInstance());
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
    }

    /* renamed from: a */
    public IPdrModule m2690a(String str) {
        if (this.f2378a.containsKey(str)) {
            return (IPdrModule) this.f2378a.get(str);
        }
        return null;
    }
}
