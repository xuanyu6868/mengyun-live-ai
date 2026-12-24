package io.dcloud.api.custom.type.draw;

import io.dcloud.api.custom.type.feed.UniAdCustomNativeAd;
import io.dcloud.p038p.InterfaceC1930y1;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class UniAdCustomDrawAd extends UniAdCustomNativeAd {
    public void onVideoPlayEnd() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 instanceof InterfaceC1930y1.a) {
            ((InterfaceC1930y1.a) interfaceC1930y1).onVideoPlayEnd();
        }
    }

    public void onVideoPlayError() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 instanceof InterfaceC1930y1.a) {
            ((InterfaceC1930y1.a) interfaceC1930y1).mo2516a();
        }
    }

    public void onVideoPlayPause() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 instanceof InterfaceC1930y1.a) {
            ((InterfaceC1930y1.a) interfaceC1930y1).mo2519c();
        }
    }

    public void onVideoPlayResume() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 instanceof InterfaceC1930y1.a) {
            ((InterfaceC1930y1.a) interfaceC1930y1).mo2521h();
        }
    }

    public void onVideoPlayStart() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 instanceof InterfaceC1930y1.a) {
            ((InterfaceC1930y1.a) interfaceC1930y1).mo2520d();
        }
    }
}
