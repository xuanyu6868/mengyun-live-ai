package io.dcloud.sdk.core.p039v3.drama;

import io.dcloud.sdk.core.entry.DCDramaInfo;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface DCDramaResultListener {
    void onError(int i, String str);

    void onSuccess(List<DCDramaInfo> list, Map<String, Object> map);
}
