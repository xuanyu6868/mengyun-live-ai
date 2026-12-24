package io.dcloud.common.core.p030ui;

import android.content.Context;
import android.view.animation.Animation;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IDCloudWebviewClientListener;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IJsInterface;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.adapter.p028ui.AdaWebview;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.util.Birdge;
import io.dcloud.common.util.DLGeolocation;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.e */
/* loaded from: classes.dex */
class C1391e extends AdaWebview {
    protected C1391e(Context context, AbsMgr absMgr, C1388b c1388b) {
        super(context, c1388b);
        Logger.m894d("dhwebview", "DHWebview0");
        c1388b.f636l = this;
        c1388b.f637m = getWebviewParent();
        if (!c1388b.obtainFrameOptions().mDisablePlus) {
            addJsInterface("_bridge", (IJsInterface) new Birdge(new C1394h(this)));
        }
        addJsInterface("_dlGeolocation", (IJsInterface) new DLGeolocation(this));
        Logger.m894d("dhwebview", "DHWebview hashcode=" + c1388b.hashCode());
    }

    @Override // io.dcloud.common.DHInterface.IWebview
    public IApp obtainApp() {
        if (obtainFrameView() != null) {
            return obtainFrameView().obtainApp();
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IWebview
    public void show(Animation animation) {
        IFrameView iFrameViewObtainFrameView = obtainFrameView();
        ((C1388b) iFrameViewObtainFrameView).setVisible(true, true);
        iFrameViewObtainFrameView.obtainWindowMgr().processEvent(IMgr.MgrType.WindowMgr, 1, new Object[]{iFrameViewObtainFrameView, animation});
    }

    protected C1391e(Context context, AbsMgr absMgr, C1388b c1388b, IDCloudWebviewClientListener iDCloudWebviewClientListener) {
        super(context, c1388b, iDCloudWebviewClientListener);
        Logger.m894d("dhwebview", "DHWebview0");
        c1388b.f636l = this;
        c1388b.f637m = getWebviewParent();
        if (!c1388b.obtainFrameOptions().mDisablePlus) {
            addJsInterface("_bridge", (IJsInterface) new Birdge(new C1394h(this)));
        }
        addJsInterface("_dlGeolocation", (IJsInterface) new DLGeolocation(this));
        Logger.m894d("dhwebview", "DHWebview hashcode=" + c1388b.hashCode());
    }
}
