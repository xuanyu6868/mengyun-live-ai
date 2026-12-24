package io.dcloud.sdk.core.p039v3.p041dw;

import io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface DCDrawAOLListener extends DCFeedAOLListener {
    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener
    void onClick();

    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener
    void onClosed(String str);

    void onEnd();

    void onPause();

    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener
    void onRenderFail();

    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener
    void onRenderSuccess();

    void onResume();

    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener
    void onShow();

    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener
    void onShowError();

    void onStart();
}
