package io.dcloud.sdk.core.p039v3.p044pv;

import android.app.Activity;
import io.dcloud.p038p.C1852l1;
import io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLLoader;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCPreVideoLoader extends DCFeedAOLLoader {
    public DCPreVideoLoader(Activity activity) {
        super(activity);
    }

    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLLoader
    public void initLoader() {
        if (this.f2901b == null) {
            this.f2901b = new C1852l1(getContext(), 5);
        }
    }
}
