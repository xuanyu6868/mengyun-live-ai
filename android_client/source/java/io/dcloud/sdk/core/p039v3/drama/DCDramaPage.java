package io.dcloud.sdk.core.p039v3.drama;

import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface DCDramaPage {
    void destroy();

    Fragment getFragment();

    void setDramaAdListener(DCDramaAdListener dCDramaAdListener);

    void setDramaListener(DCDramaListener dCDramaListener);

    void setDramaUnlockListener(DCDramaUnlockListener dCDramaUnlockListener);

    void setHideBack(boolean z);

    void setLoadListener(DCDramaPageLoaderListener dCDramaPageLoaderListener);
}
