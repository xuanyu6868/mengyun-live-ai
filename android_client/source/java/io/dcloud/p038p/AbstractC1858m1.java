package io.dcloud.p038p;

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.m1 */
/* loaded from: classes2.dex */
public abstract class AbstractC1858m1 {
    /* renamed from: a */
    public static boolean m2443a(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) || i >= 30;
    }
}
