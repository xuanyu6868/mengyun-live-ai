package io.dcloud.sdk.core.p039v3.drama;

import io.dcloud.sdk.core.entry.DCDramaInfo;
import java.util.Map;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface DCDramaUnlockListener {
    void showCustomAd(DCDramaInfo dCDramaInfo);

    void unlockEnd(DCDramaInfo dCDramaInfo, boolean z, String str, Map<String, Object> map);

    void unlockStart(DCDramaInfo dCDramaInfo, Map<String, Object> map);
}
