package io.dcloud.p038p;

import android.content.Context;
import io.dcloud.p038p.AbstractC1919w2;
import java.io.File;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.t0 */
/* loaded from: classes2.dex */
public abstract class AbstractC1899t0 {

    /* renamed from: a */
    private static boolean f2380a = false;

    /* renamed from: a */
    public static C1927x4 m2708a(AbstractC1919w2.c cVar, Context context, String str, String str2, String str3, String str4) {
        m2709a(context);
        return new C1927x4(cVar, context, str, str2, str3, str4);
    }

    /* renamed from: a */
    private static void m2709a(Context context) {
        File[] fileArrListFiles;
        if (f2380a) {
            return;
        }
        f2380a = true;
        if (context != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
                File file = new File(context.getCacheDir().getAbsolutePath() + "/dcloud_ad/img/");
                if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.lastModified() < jCurrentTimeMillis) {
                        file2.delete();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
