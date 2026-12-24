package io.dcloud.p038p;

import android.app.Activity;
import android.view.ViewGroup;
import io.dcloud.api.custom.UniAdCustomAdapter;
import io.dcloud.api.custom.base.UniAdPrivacyConfig;
import io.dcloud.api.custom.base.UniAdSlot;
import io.dcloud.api.custom.type.UniAdCustomBaseLoader;
import io.dcloud.api.custom.type.feed.UniAdCustomNativeAd;
import io.dcloud.p038p.InterfaceC1924x1;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import io.dcloud.sdk.core.util.AdUtil;
import io.dcloud.sdk.core.util.ScreenUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.n0 */
/* loaded from: classes2.dex */
public class C1863n0 extends DCBaseAOLLoader implements InterfaceC1924x1, InterfaceC1924x1.a {

    /* renamed from: a */
    private JSONObject f2197a;

    /* renamed from: b */
    private UniAdCustomAdapter f2198b;

    /* renamed from: c */
    private UniAdCustomBaseLoader f2199c;

    public C1863n0(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        super(dCloudAOLSlot, activity);
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public void biddingFail(int i, int i2, int i3) {
        UniAdCustomBaseLoader uniAdCustomBaseLoader = this.f2199c;
        if (uniAdCustomBaseLoader != null) {
            uniAdCustomBaseLoader.onBidFail(i, i3);
        }
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public void biddingSuccess(int i, int i2) {
        UniAdCustomBaseLoader uniAdCustomBaseLoader = this.f2199c;
        if (uniAdCustomBaseLoader != null) {
            uniAdCustomBaseLoader.onBidSuccess(i, i2);
        }
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public void destroy() {
        UniAdCustomBaseLoader uniAdCustomBaseLoader = this.f2199c;
        if (uniAdCustomBaseLoader != null) {
            uniAdCustomBaseLoader.destroy();
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    /* renamed from: e */
    public int mo2503e() {
        return isSlotSupportBidding() ? 1 : 0;
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1.a
    /* renamed from: f */
    public void mo2504f() throws JSONException {
        if (getVideoAdCallback() instanceof C1781a4) {
            ((C1781a4) getVideoAdCallback()).onReward(new JSONObject());
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    /* renamed from: g */
    public void mo2505g() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onVideoPlayEnd();
        }
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public int getBiddingECPM() {
        return super.getBiddingECPM();
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    /* renamed from: i */
    public void mo2506i() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onClose();
        }
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    protected void init(String str, String str2) {
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void initSDK(IAdAdapter iAdAdapter, JSONObject jSONObject) {
        this.f2198b = (UniAdCustomAdapter) iAdAdapter;
        this.f2197a = jSONObject;
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public boolean isCustom() {
        return true;
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public boolean isValid() {
        UniAdCustomBaseLoader uniAdCustomBaseLoader = this.f2199c;
        return uniAdCustomBaseLoader != null && uniAdCustomBaseLoader.isReady();
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void load(Map map) {
        UniAdSlot uniAdSlot = new UniAdSlot();
        uniAdSlot.setSlotId(getSlotId());
        uniAdSlot.setExtra(getSlot().getExtra());
        uniAdSlot.setUserId(getSlot().getUserId());
        int width = getSlot().getWidth();
        if (width <= 0) {
            width = ScreenUtil.m3201dw(getActivity());
        }
        uniAdSlot.setWidth(width);
        uniAdSlot.setHeight(getSlot().getHeight());
        uniAdSlot.setAdCount(getSlot().getCount());
        m2500a(getActivity(), uniAdSlot);
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    public void onAdClicked() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onClick();
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    public void onAdShow() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onShow();
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    public void onLoadFail(int i, String str) {
        loadFail(i, str);
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    public void onLoadSuccess() {
        loadSuccess();
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void show(Activity activity) {
        if (isValid()) {
            this.f2199c.show(activity);
        } else if (getVideoAdCallback() != null) {
            getVideoAdCallback().onShowError(-5008, AOLErrorUtil.getErrorMsg(-5008));
        }
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void showIn(ViewGroup viewGroup) {
        if (isValid()) {
            this.f2199c.show(viewGroup);
        } else if (getVideoAdCallback() != null) {
            getVideoAdCallback().onShowError(-5008, AOLErrorUtil.getErrorMsg(-5008));
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.n0$a */
    class a implements UniAdCustomAdapter.InterfaceC1268a {

        /* renamed from: a */
        final /* synthetic */ Activity f2200a;

        /* renamed from: b */
        final /* synthetic */ UniAdSlot f2201b;

        a(Activity activity, UniAdSlot uniAdSlot) {
            this.f2200a = activity;
            this.f2201b = uniAdSlot;
        }

        @Override // io.dcloud.api.custom.UniAdCustomAdapter.InterfaceC1268a
        /* renamed from: a */
        public void mo883a() {
            C1863n0.this.f2199c.m885a(this.f2200a, this.f2201b, C1863n0.this);
            C1863n0.this.f2198b.removeInitListener(this);
        }

        @Override // io.dcloud.api.custom.UniAdCustomAdapter.InterfaceC1268a
        /* renamed from: a */
        public void mo884a(int i, String str) {
            C1863n0.this.loadFail(i, str);
            C1863n0.this.f2198b.removeInitListener(this);
        }
    }

    /* renamed from: a */
    public void m2501a(UniAdCustomBaseLoader uniAdCustomBaseLoader) {
        this.f2199c = uniAdCustomBaseLoader;
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    /* renamed from: b */
    public void mo2502b() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onSkip();
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    public void onLoadSuccess(List list) {
        if (list == null || list.isEmpty()) {
            loadFail(-5004, AOLErrorUtil.getErrorMsg(200000));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UniAdCustomNativeAd uniAdCustomNativeAd = (UniAdCustomNativeAd) it.next();
            C1869o0 c1869o0 = new C1869o0(getSlot(), getActivity());
            c1869o0.m2517a(uniAdCustomNativeAd);
            if (isSlotSupportBidding()) {
                c1869o0.setBiddingECPM(uniAdCustomNativeAd.getBidPrice());
            }
            arrayList.add(c1869o0);
        }
        loadSuccess(arrayList);
    }

    /* renamed from: a */
    public void m2500a(Activity activity, UniAdSlot uniAdSlot) {
        if (this.f2199c != null) {
            UniAdCustomAdapter uniAdCustomAdapter = this.f2198b;
            if (uniAdCustomAdapter != null) {
                if (uniAdCustomAdapter.isInitSuccess()) {
                    this.f2199c.m885a(activity, uniAdSlot, this);
                    return;
                }
                this.f2198b.addInitListener(new a(activity, uniAdSlot));
                try {
                    this.f2198b.setPrivacyConfig(new UniAdPrivacyConfig(AdUtil.getCustomPrivacyConfig()));
                    this.f2198b.init(getActivity(), this.f2197a);
                    return;
                } catch (Exception unused) {
                    loadFail(-4001, AOLErrorUtil.getErrorMsg(-4001));
                    return;
                }
            }
            loadFail(-4001, AOLErrorUtil.getErrorMsg(-4001));
            return;
        }
        loadFail(-4001, AOLErrorUtil.getErrorMsg(-4001));
    }

    @Override // io.dcloud.p038p.InterfaceC1924x1
    /* renamed from: a */
    public void mo2499a(int i, String str) {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onShowError(-5100, "type:" + getType() + ";code:" + i + ";message:" + str);
        }
    }
}
