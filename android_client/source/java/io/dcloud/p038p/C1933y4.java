package io.dcloud.p038p;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.y4 */
/* loaded from: classes2.dex */
public class C1933y4 {

    /* renamed from: b */
    private static C1933y4 f2568b;

    /* renamed from: a */
    ThreadPoolExecutor f2569a = new ThreadPoolExecutor(3, 6, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());

    private C1933y4() {
    }

    /* renamed from: a */
    public static C1933y4 m2993a() {
        if (f2568b == null) {
            synchronized (C1933y4.class) {
                if (f2568b == null) {
                    f2568b = new C1933y4();
                }
            }
        }
        return f2568b;
    }

    /* renamed from: a */
    public void m2994a(Runnable runnable) {
        this.f2569a.execute(runnable);
    }
}
