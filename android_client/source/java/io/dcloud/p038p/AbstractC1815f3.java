package io.dcloud.p038p;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.f3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1815f3 {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.f3$a */
    public static class a {

        /* renamed from: a */
        public long f1899a;

        /* renamed from: b */
        public long f1900b;

        /* renamed from: c */
        public long f1901c;

        /* renamed from: d */
        public long f1902d;
    }

    /* renamed from: a */
    public static long m1997a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: b */
    public static long m1999b() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }

    /* renamed from: a */
    public static a m1998a(Context context) {
        a aVar = new a();
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            aVar.f1900b = memoryInfo.availMem;
            aVar.f1899a = memoryInfo.totalMem;
            aVar.f1901c = m1997a();
            aVar.f1902d = m1999b();
            return aVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return aVar;
        }
    }
}
