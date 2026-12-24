package io.dcloud.sdk.core.adapter;

import android.app.Activity;
import android.content.Context;
import io.dcloud.sdk.core.DCloudAOLManager;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface IAdAdapter {
    DCBaseAOLLoader getAd(Activity activity, DCloudAOLSlot dCloudAOLSlot);

    String getAdapterSDKVersion();

    String getSDKVersion();

    void init(Context context, JSONObject jSONObject);

    boolean isSupport();

    void setPersonalAd(boolean z);

    void updatePrivacyConfig(DCloudAOLManager.PrivacyConfig privacyConfig);
}
