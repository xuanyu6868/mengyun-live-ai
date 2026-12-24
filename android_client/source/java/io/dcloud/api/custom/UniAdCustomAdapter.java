package io.dcloud.api.custom;

import android.app.Activity;
import io.dcloud.api.custom.base.UniAdPrivacyConfig;
import io.dcloud.api.custom.type.UniAdCustomBaseLoader;
import io.dcloud.api.custom.type.draw.UniAdCustomDrawAdLoader;
import io.dcloud.api.custom.type.feed.UniAdCustomNativeAdLoader;
import io.dcloud.api.custom.type.full.UniAdCustomFullScreenVideoLoader;
import io.dcloud.api.custom.type.interstitial.UniAdCustomInterstitialLoader;
import io.dcloud.api.custom.type.reward.UniAdCustomRewardLoader;
import io.dcloud.api.custom.type.splash.UniAdCustomSplashLoader;
import io.dcloud.p038p.C1863n0;
import io.dcloud.sdk.core.DCloudAOLManager;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class UniAdCustomAdapter implements IAdAdapter {

    /* renamed from: a */
    private boolean f497a = false;

    /* renamed from: b */
    private final List f498b = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.api.custom.UniAdCustomAdapter$a */
    public interface InterfaceC1268a {
        /* renamed from: a */
        void mo883a();

        /* renamed from: a */
        void mo884a(int i, String str);
    }

    public final void addInitListener(InterfaceC1268a interfaceC1268a) {
        if (this.f498b.contains(interfaceC1268a)) {
            return;
        }
        this.f498b.add(interfaceC1268a);
    }

    @Override // io.dcloud.sdk.core.adapter.IAdAdapter
    public final DCBaseAOLLoader getAd(Activity activity, DCloudAOLSlot dCloudAOLSlot) {
        UniAdCustomBaseLoader adsByType = getAdsByType(dCloudAOLSlot.getType());
        if (adsByType == null) {
            return null;
        }
        int type = dCloudAOLSlot.getType();
        if (type != 1) {
            if (type != 4) {
                if (type != 7) {
                    if (type != 15) {
                        if (type != 9) {
                            if (type != 10 || !(adsByType instanceof UniAdCustomDrawAdLoader)) {
                                return null;
                            }
                        } else if (!(adsByType instanceof UniAdCustomRewardLoader)) {
                            return null;
                        }
                    } else if (!(adsByType instanceof UniAdCustomInterstitialLoader)) {
                        return null;
                    }
                } else if (!(adsByType instanceof UniAdCustomFullScreenVideoLoader)) {
                    return null;
                }
            } else if (!(adsByType instanceof UniAdCustomNativeAdLoader)) {
                return null;
            }
        } else if (!(adsByType instanceof UniAdCustomSplashLoader)) {
            return null;
        }
        C1863n0 c1863n0 = new C1863n0(dCloudAOLSlot, activity);
        c1863n0.m2501a(adsByType);
        return c1863n0;
    }

    @Override // io.dcloud.sdk.core.adapter.IAdAdapter
    public final String getAdapterSDKVersion() {
        return String.valueOf(getAdapterVersion());
    }

    public abstract int getAdapterVersion();

    public abstract UniAdCustomBaseLoader getAdsByType(int i);

    @Override // io.dcloud.sdk.core.adapter.IAdAdapter
    public abstract String getSDKVersion();

    public final boolean isInitSuccess() {
        return this.f497a;
    }

    @Override // io.dcloud.sdk.core.adapter.IAdAdapter
    public final boolean isSupport() {
        return true;
    }

    public final void onInitFail(int i, String str) {
        this.f497a = false;
        Iterator it = this.f498b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1268a) it.next()).mo884a(i, str);
        }
    }

    public final void onInitSuccess() {
        this.f497a = true;
        Iterator it = this.f498b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1268a) it.next()).mo883a();
        }
    }

    public final void removeInitListener(InterfaceC1268a interfaceC1268a) {
        this.f498b.remove(interfaceC1268a);
    }

    public void setPrivacyConfig(UniAdPrivacyConfig uniAdPrivacyConfig) {
    }

    @Override // io.dcloud.sdk.core.adapter.IAdAdapter
    public final void updatePrivacyConfig(DCloudAOLManager.PrivacyConfig privacyConfig) {
        setPrivacyConfig(new UniAdPrivacyConfig(privacyConfig));
    }
}
