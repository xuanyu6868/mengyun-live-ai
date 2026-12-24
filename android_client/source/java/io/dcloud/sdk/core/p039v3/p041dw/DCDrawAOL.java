package io.dcloud.sdk.core.p039v3.p041dw;

import android.app.Activity;
import android.view.View;
import io.dcloud.p038p.C1846k1;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOL;
import io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOLListener;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCDrawAOL extends DCFeedAOL implements AOLLoader.DrawAOLInteractionListener {
    public DCDrawAOL(C1846k1 c1846k1) {
        super(c1846k1);
    }

    public View getDrawAOLView(Activity activity) {
        return getFeedAOLView(activity);
    }

    @Override // io.dcloud.sdk.core.p039v3.p042fd.DCFeedAOL, io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public boolean isExpressAd() {
        return true;
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DrawAOLInteractionListener
    public void onEnd() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener instanceof DCDrawAOLListener) {
            ((DCDrawAOLListener) dCFeedAOLListener).onEnd();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DrawAOLInteractionListener
    public void onError() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener instanceof DCDrawAOLListener) {
            dCFeedAOLListener.onShowError();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DrawAOLInteractionListener
    public void onPause() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener instanceof DCDrawAOLListener) {
            ((DCDrawAOLListener) dCFeedAOLListener).onPause();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DrawAOLInteractionListener
    public void onResume() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener instanceof DCDrawAOLListener) {
            ((DCDrawAOLListener) dCFeedAOLListener).onResume();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DrawAOLInteractionListener
    public void onStart() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener instanceof DCDrawAOLListener) {
            ((DCDrawAOLListener) dCFeedAOLListener).onStart();
        }
    }

    public void setDrawAOLListener(DCDrawAOLListener dCDrawAOLListener) {
        this.f2900b = dCDrawAOLListener;
    }
}
