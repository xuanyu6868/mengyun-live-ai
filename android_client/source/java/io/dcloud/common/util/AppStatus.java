package io.dcloud.common.util;

import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class AppStatus {
    public static final int ACTIVE = 1;
    public static final int STOPPED = 0;
    public static final int UN_ACTIVIE = 2;
    private static HashMap<String, Integer> sMaps = new HashMap<>();

    public static int getAppStatus(String str) {
        if (sMaps.containsKey(str)) {
            return sMaps.get(str).intValue();
        }
        return 0;
    }

    public static void setAppStatus(String str, int i) {
        sMaps.put(str, Integer.valueOf(i));
    }
}
