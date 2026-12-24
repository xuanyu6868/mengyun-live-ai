package io.dcloud.api.custom.type.interstitial;

import android.app.Activity;
import io.dcloud.api.custom.type.UniAdCustomBaseLoader;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class UniAdCustomInterstitialLoader extends UniAdCustomBaseLoader {
    public abstract void show(Activity activity);

    @Override // io.dcloud.api.custom.type.UniAdCustomBaseLoader
    public final void show(Object obj) {
        show((Activity) obj);
    }
}
