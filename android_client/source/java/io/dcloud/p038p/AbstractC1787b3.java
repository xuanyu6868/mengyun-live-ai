package io.dcloud.p038p;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.b3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1787b3 {

    /* renamed from: a */
    private static volatile HandlerThread f1652a = new HandlerThread("dcloud_thread", -19);

    /* renamed from: b */
    private static volatile Handler f1653b;

    static {
        f1652a.start();
        f1653b = new Handler(f1652a.getLooper());
    }

    /* renamed from: a */
    public static Handler m1766a() {
        if (f1652a == null || !f1652a.isAlive()) {
            synchronized (AbstractC1787b3.class) {
                if (f1652a == null || !f1652a.isAlive()) {
                    f1652a = new HandlerThread("dcloud_thread", -19);
                    f1652a.start();
                    f1653b = new Handler(f1652a.getLooper());
                }
            }
        }
        return f1653b;
    }
}
