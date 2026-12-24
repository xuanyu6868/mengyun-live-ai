package io.dcloud.sdk.core.util;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class MainHandlerUtil {

    /* renamed from: a */
    private static volatile Handler f2839a = new Handler(Looper.getMainLooper());

    public static Handler getMainHandler() {
        if (f2839a == null) {
            synchronized (MainHandlerUtil.class) {
                if (f2839a == null) {
                    f2839a = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f2839a;
    }
}
