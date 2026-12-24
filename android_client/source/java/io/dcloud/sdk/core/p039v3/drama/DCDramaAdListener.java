package io.dcloud.sdk.core.p039v3.drama;

import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface DCDramaAdListener {
    void onClick();

    void onClose();

    void onLoadFail(int i, String str, JSONObject jSONObject);

    void onLoadSuccess();

    void onReward(JSONObject jSONObject);

    void onShow();

    void onShowError(int i, String str);

    void onSkip();

    void onVideoPlayEnd();
}
