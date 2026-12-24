package io.dcloud.api.custom.type.feed;

import android.view.View;
import io.dcloud.p038p.InterfaceC1930y1;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class UniAdCustomNativeAd {

    /* renamed from: a */
    protected InterfaceC1930y1 f507a;

    /* renamed from: b */
    private int f508b = 0;

    /* renamed from: a */
    public void m886a(InterfaceC1930y1 interfaceC1930y1) {
        this.f507a = interfaceC1930y1;
        render();
    }

    public abstract void destroy();

    public final int getBidPrice() {
        return this.f508b;
    }

    public abstract View getNativeAd();

    public final void onAdClicked() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 != null) {
            interfaceC1930y1.onAdClicked();
        }
    }

    public final void onAdClosed(String str) {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 != null) {
            interfaceC1930y1.mo2518a(str);
        }
    }

    public final void onAdShow() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 != null) {
            interfaceC1930y1.onAdShow();
        }
    }

    public void onBidFail(int i, int i2) {
    }

    public void onBidSuccess(int i, int i2) {
    }

    public void onRenderFail(int i, String str) {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 != null) {
            interfaceC1930y1.onRenderFail();
        }
    }

    public void onRenderSuccess() {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 != null) {
            interfaceC1930y1.onRenderSuccess();
        }
    }

    public final void onShowError(int i, String str) {
        InterfaceC1930y1 interfaceC1930y1 = this.f507a;
        if (interfaceC1930y1 != null) {
            interfaceC1930y1.onShowError(i, str);
        }
    }

    public abstract void render();

    public final void setBidPrice(int i) {
        this.f508b = i;
    }
}
