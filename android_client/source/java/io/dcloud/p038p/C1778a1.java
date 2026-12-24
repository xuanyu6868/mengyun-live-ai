package io.dcloud.p038p;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.a1 */
/* loaded from: classes2.dex */
public class C1778a1 {

    /* renamed from: a */
    private static C1778a1 f1605a;

    /* renamed from: b */
    private static List f1606b = new ArrayList();

    private C1778a1() {
    }

    /* renamed from: a */
    public static C1778a1 m1671a(Context context) {
        if (f1605a == null) {
            synchronized (C1778a1.class) {
                if (f1605a == null) {
                    f1605a = new C1778a1();
                }
            }
        }
        return f1605a;
    }

    /* renamed from: b */
    public void m1674b(RunnableC1935z0 runnableC1935z0) {
        f1606b.remove(runnableC1935z0);
    }

    /* renamed from: a */
    public void m1673a(RunnableC1935z0 runnableC1935z0) {
        f1606b.add(runnableC1935z0);
        C1933y4.m2993a().m2994a(runnableC1935z0);
    }

    /* renamed from: a */
    public List m1672a() {
        return f1606b;
    }
}
