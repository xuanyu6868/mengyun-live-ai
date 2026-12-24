package io.dcloud.sdk.core.interfaces;

import io.dcloud.sdk.core.module.DCBaseAOL;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface IToggle {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface CADLoadListener {
        void onLoadFail(int i, String str);

        void onLoadSuccess(List<? extends DCBaseAOL> list);
    }

    List<DCBaseAOL> getSuccessAds();

    boolean isLoading();

    void setCADLoadListener(CADLoadListener cADLoadListener);
}
