package io.dcloud.sdk.core.module;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.nostra13.dcloudimageloader.core.download.BaseImageDownloader;
import io.dcloud.p038p.AbstractC1787b3;
import io.dcloud.p038p.AbstractC1801d3;
import io.dcloud.p038p.AbstractC1862n;
import io.dcloud.p038p.AbstractC1922x;
import io.dcloud.p038p.C1804e;
import io.dcloud.p038p.C1870o1;
import io.dcloud.p038p.C1921w4;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.util.Const;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import io.dcloud.sdk.poly.api.Platform;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public abstract class DCBaseAOLLoader extends AbstractC1977a {
    private final int S_T_O;
    private boolean isLoadFinished;
    private AbstractC1922x.a listener;
    private final Handler timeoutHandler;
    private int timeoutTimeStamp;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.core.module.DCBaseAOLLoader$a */
    private static class RunnableC1975a implements Runnable {

        /* renamed from: a */
        private final DCBaseAOLLoader f2829a;

        /* renamed from: b */
        private final int f2830b;

        /* renamed from: c */
        private final int f2831c;

        /* renamed from: d */
        private final String f2832d;

        /* renamed from: e */
        private final List f2833e;

        public RunnableC1975a(DCBaseAOLLoader dCBaseAOLLoader, List list, int i, int i2, String str) {
            this.f2829a = dCBaseAOLLoader;
            this.f2830b = i;
            this.f2831c = i2;
            this.f2832d = str;
            this.f2833e = list;
            if (list != null) {
                AbstractC1801d3.m1866d("sub slot ads:" + list.size());
            }
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            C1870o1 c1870o1 = new C1870o1();
            c1870o1.m2531c(this.f2829a.getAppId()).m2535e(this.f2829a.getSlotId()).m2527b(this.f2829a.level).m2534d(this.f2829a.getType()).m2537f(this.f2829a.getTid()).m2525a(this.f2829a.getLoadTotalTime());
            if (this.f2829a.isCustom()) {
                c1870o1.m2526a(AbstractC1862n.m2476a(this.f2829a)).m2528b(AbstractC1862n.m2486b(this.f2829a));
            }
            int i = this.f2830b;
            if (i == 1) {
                c1870o1.m2530c(i);
                if (this.f2829a.isSlotSupportBidding()) {
                    c1870o1.m2523a(this.f2829a.getBiddingECPM());
                }
                this.f2829a.listener.mo1694a(this.f2829a, this.f2833e, c1870o1);
                return;
            }
            if (i == 0) {
                c1870o1.m2530c(i);
                c1870o1.m2524a(this.f2831c, this.f2832d);
                this.f2829a.listener.mo1693a(this.f2829a, c1870o1);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.core.module.DCBaseAOLLoader$b */
    private class HandlerC1976b extends Handler {
        public HandlerC1976b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            DCBaseAOLLoader.this.loadFail(-5000, "timeout");
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    public DCBaseAOLLoader(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        super(dCloudAOLSlot, activity);
        this.isLoadFinished = false;
        this.S_T_O = 1;
        this.timeoutTimeStamp = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
        setStatus(-1);
        this.timeoutHandler = new HandlerC1976b(AbstractC1787b3.m1766a().getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m3194a(Map map) {
        try {
            load(map);
        } catch (Throwable th) {
            loadFail(-4002, th.getMessage());
        }
    }

    /* renamed from: m */
    private boolean m3195m() {
        if (TextUtils.isEmpty(getAppId())) {
            return !C1804e.m1872b().m1875a(getType()) || getType().equalsIgnoreCase("dcloud") || getType().equalsIgnoreCase(Const.TYPE_WM);
        }
        if (getType().equalsIgnoreCase(Const.TYPE_SGM)) {
            return !TextUtils.isEmpty(getAppKey());
        }
        return true;
    }

    /* renamed from: n */
    private boolean m3196n() {
        return getSlot().getType() == 10 || getSlot().getType() == 4 || getSlot().getType() == 5;
    }

    protected abstract void init(String str, String str2);

    public void initSDK(IAdAdapter iAdAdapter, JSONObject jSONObject) {
    }

    public abstract void load(Map<String, Object> map);

    public final void loadAd(final Map<String, Object> map) {
        setStatus(-1);
        if (!m3195m()) {
            loadFail(-9999, "");
            return;
        }
        if (TextUtils.isEmpty(getSlotId())) {
            loadFail(-9999, "");
            return;
        }
        startLoadTime();
        if (runOnMain()) {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.sdk.core.module.DCBaseAOLLoader$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m3194a(map);
                }
            });
        } else {
            try {
                load(map);
            } catch (Throwable th) {
                loadFail(-4002, th.getMessage());
            }
        }
        this.timeoutHandler.sendEmptyMessageDelayed(1, this.timeoutTimeStamp);
    }

    public final void loadFail(int i, String str) {
        if (this.isLoadFinished) {
            return;
        }
        setFail(i, str);
        this.isLoadFinished = true;
        this.timeoutHandler.removeMessages(1);
        AbstractC1787b3.m1766a().post(new RunnableC1975a(this, null, 0, i, str));
    }

    public final void loadSuccess() {
        if (m3196n()) {
            loadFail(-5001, "回调接口调用失败，应该使用loadSuccess(List obj)");
        } else {
            loadSuccess(null);
        }
    }

    public C1870o1 makeFillRate() {
        C1870o1 c1870o1 = new C1870o1();
        setSlotTimeout();
        c1870o1.m2531c(getAppId()).m2527b(this.level).m2535e(getSlotId()).m2534d(getType()).m2537f(getTid()).m2525a(getLoadTotalTime());
        c1870o1.m2530c(getAdStatus());
        if (isSlotSupportBidding()) {
            c1870o1.m2523a(getBiddingECPM());
        }
        if (isCustom()) {
            c1870o1.m2526a(AbstractC1862n.m2476a(this)).m2528b(AbstractC1862n.m2486b(this));
        }
        return c1870o1;
    }

    protected boolean runOnMain() {
        return false;
    }

    public void setLoadListener(AbstractC1922x.a aVar) {
        this.listener = aVar;
    }

    public void setPlatform(Platform platform, String str) {
    }

    public void setSlotAdInfo(C1921w4 c1921w4) {
        setSlot(c1921w4.m2836o());
        this.plat = c1921w4.m2833l();
        setSlotSupportBidding(c1921w4.m2842u());
        if (!isSlotSupportBidding()) {
            setBiddingECPM(c1921w4.m2824c());
        }
        this.showSort = c1921w4.m2835n();
        this.timeoutTimeStamp = c1921w4.m2837p();
        this.level = c1921w4.m2827f();
        this.type = c1921w4.m2823b();
        setFeedType(c1921w4.m2825d());
        setMiniRequestType(c1921w4.m2829h());
        setEnd(c1921w4.m2839r());
        setPath(c1921w4.m2832k());
        setMiniType(c1921w4.m2830i());
        setParams(c1921w4.m2831j());
        setAcpt(c1921w4.m2821a());
        setIntersType(c1921w4.m2826e());
        setExpressAd(c1921w4.m2840s());
        getExtraData().put(2001, c1921w4.m2834m());
        AbstractC1801d3.m1866d("load sub slot cfg:" + c1921w4.toString());
    }

    public void show(Activity activity) {
    }

    public void showIn(ViewGroup viewGroup) {
    }

    public void initSDK(String str, String str2) {
        setAppId(str);
        setAppKey(str2);
        init(str, str2);
    }

    public final void initSDK(String str, IAdAdapter iAdAdapter, JSONObject jSONObject) {
        setAppId(str);
        initSDK(iAdAdapter, jSONObject);
    }

    public final void loadSuccess(List<? extends DCBaseAOL> list) {
        if (!m3196n()) {
            list = null;
        }
        List<? extends DCBaseAOL> list2 = list;
        if (this.isLoadFinished) {
            return;
        }
        if (list2 != null) {
            for (DCBaseAOL dCBaseAOL : list2) {
                dCBaseAOL.level = this.level;
                dCBaseAOL.setSlotSupportBidding(isSlotSupportBidding());
                dCBaseAOL.setBiddingECPM(getBiddingECPM());
                dCBaseAOL.showSort = this.showSort;
                dCBaseAOL.type = this.type;
                dCBaseAOL.setSlot(getSlotId());
                dCBaseAOL.setAppId(getAppId());
                dCBaseAOL.setFeedType(getFeedType());
                dCBaseAOL.setLoadId(getLoadId());
                dCBaseAOL.plat = this.plat;
            }
        }
        setSuccess();
        this.isLoadFinished = true;
        this.timeoutHandler.removeMessages(1);
        AbstractC1787b3.m1766a().post(new RunnableC1975a(this, list2, 1, 0, null));
    }
}
