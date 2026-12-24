package io.dcloud.api.custom.type;

import android.app.Activity;
import io.dcloud.api.custom.base.UniAdSlot;
import io.dcloud.api.custom.type.feed.UniAdCustomNativeAd;
import io.dcloud.p038p.InterfaceC1924x1;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class UniAdCustomBaseLoader {

    /* renamed from: a */
    protected InterfaceC1924x1 f506a;

    /* renamed from: a */
    public final void m885a(Activity activity, UniAdSlot uniAdSlot, InterfaceC1924x1 interfaceC1924x1) {
        this.f506a = interfaceC1924x1;
        try {
            load(activity, uniAdSlot);
        } catch (Throwable unused) {
            onLoadFail(-4002, AOLErrorUtil.getErrorMsg(-4002));
        }
    }

    public abstract void destroy();

    public int getBidType() {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            return interfaceC1924x1.mo2503e();
        }
        return 0;
    }

    public abstract boolean isReady();

    public abstract void load(Activity activity, UniAdSlot uniAdSlot);

    public void onAdClicked() {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.onAdClicked();
        }
    }

    public void onAdClosed() {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.mo2506i();
        }
    }

    public void onAdPlayEnd() {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.mo2505g();
        }
    }

    public void onAdPlayError(int i, String str) {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.mo2499a(i, str);
        }
    }

    public void onAdShow() {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.onAdShow();
        }
    }

    public void onAdSkip() {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.mo2502b();
        }
    }

    public void onBidFail(int i, int i2) {
    }

    public void onBidSuccess(int i, int i2) {
    }

    public void onLoadFail(int i, String str) {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.onLoadFail(i, str);
        }
    }

    public void onLoadSuccess(List<? extends UniAdCustomNativeAd> list) {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.onLoadSuccess(list);
        }
    }

    public void setBidPrice(int i) {
        Object obj = this.f506a;
        if ((obj instanceof DCBaseAOL) && ((DCBaseAOL) obj).isSlotSupportBidding()) {
            ((DCBaseAOL) this.f506a).setBiddingECPM(i);
        }
    }

    public abstract void show(Object obj);

    public void onLoadSuccess() {
        InterfaceC1924x1 interfaceC1924x1 = this.f506a;
        if (interfaceC1924x1 != null) {
            interfaceC1924x1.onLoadSuccess();
        }
    }
}
