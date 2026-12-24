package io.dcloud.p038p;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.nostra13.dcloudimageloader.core.download.BaseImageDownloader;
import io.dcloud.WebAppActivity;
import io.dcloud.p038p.AbstractC1919w2;
import io.dcloud.sdk.base.dcloud.ADHandler;
import io.dcloud.sdk.base.dcloud.C1959g;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import io.dcloud.sdk.poly.api.Platform;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.v0 */
/* loaded from: classes2.dex */
public class C1911v0 extends DCBaseAOLLoader implements AbstractC1919w2.c {

    /* renamed from: a */
    private C1927x4 f2414a;

    /* renamed from: b */
    private Platform f2415b;

    /* renamed from: c */
    private String f2416c;

    /* renamed from: d */
    private ADHandler.C1949e f2417d;

    /* renamed from: e */
    private Handler f2418e;

    /* renamed from: f */
    private int f2419f;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v0$a */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1911v0.this.loadFail(-9999, "");
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v0$b */
    class b implements InterfaceC1868o {
        b() {
        }

        @Override // io.dcloud.p038p.InterfaceC1868o
        public void onClicked() {
            if (C1911v0.this.getVideoAdCallback() != null) {
                C1911v0.this.getVideoAdCallback().onClick();
            }
        }

        @Override // io.dcloud.p038p.InterfaceC1868o
        public void onFinishShow() {
            if (C1911v0.this.getVideoAdCallback() != null) {
                C1911v0.this.getVideoAdCallback().onClose();
            }
        }

        @Override // io.dcloud.p038p.InterfaceC1868o
        public void onShow() {
            if (C1911v0.this.getVideoAdCallback() != null) {
                C1911v0.this.getVideoAdCallback().onShow();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.v0$c */
    class c implements ADHandler.InterfaceC1951g {
        c() {
        }

        @Override // io.dcloud.sdk.base.dcloud.ADHandler.InterfaceC1951g
        /* renamed from: a */
        public void mo2784a() {
            if (C1911v0.this.getAdStatus() != -1) {
                return;
            }
            ADHandler.C1949e c1949eM3066b = ADHandler.m3066b(C1911v0.this.getActivity(), C1893s0.m2671d().m2676b().getAppId());
            if (!c1949eM3066b.m3076a()) {
                C1911v0.this.loadFail(-9999, "");
                return;
            }
            C1911v0.this.f2417d = c1949eM3066b;
            C1911v0.this.f2417d.m3075a(C1911v0.this.getDCloudId());
            C1911v0.this.loadSuccess();
        }

        @Override // io.dcloud.sdk.base.dcloud.ADHandler.InterfaceC1951g
        /* renamed from: b */
        public void mo2785b() {
            if (C1911v0.this.getAdStatus() != -1) {
                return;
            }
            ADHandler.C1949e c1949eM3066b = ADHandler.m3066b(C1911v0.this.getActivity(), C1893s0.m2671d().m2676b().getAppId());
            if (!c1949eM3066b.m3076a()) {
                C1911v0.this.loadFail(-9999, "");
                return;
            }
            C1911v0.this.f2417d = c1949eM3066b;
            C1911v0.this.f2417d.m3075a(C1911v0.this.getDCloudId());
            C1911v0.this.loadSuccess();
        }
    }

    public C1911v0(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        super(dCloudAOLSlot, activity);
        this.f2416c = "";
        this.f2418e = new a(Looper.getMainLooper());
        this.f2419f = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m2776b(ViewGroup viewGroup) {
        this.f2414a.m2815a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void m2775a(ViewGroup viewGroup) {
        new C1959g(getActivity(), this.f2417d, viewGroup, new b()).m3127b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m2778o() throws JSONException, UnsupportedEncodingException {
        C1927x4 c1927x4M2708a = AbstractC1899t0.m2708a(this, getActivity(), this.f2415b.getSplash(), getSlotId(), this.f2415b.getEr(), this.f2415b.getEc());
        this.f2414a = c1927x4M2708a;
        c1927x4M2708a.m2916c();
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public void destroy() {
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public String getAppId() {
        Platform platform = this.f2415b;
        return platform == null ? "" : platform.getAppid();
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public String getTid() {
        Platform platform = this.f2415b;
        if (platform != null) {
            return platform.getTid();
        }
        ADHandler.C1949e c1949e = this.f2417d;
        return c1949e != null ? c1949e.f2651l : "";
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public String getType() {
        Platform platform = this.f2415b;
        return platform == null ? this.f2416c : platform.getType();
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void init(String str, String str2) {
    }

    @Override // io.dcloud.sdk.core.module.AbstractC1977a
    public boolean isNeedReport() {
        if (TextUtils.isEmpty(this.f2416c) || this.f2416c.equals("dcloud")) {
            return false;
        }
        return super.isNeedReport();
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public boolean isValid() {
        return true;
    }

    @Override // io.dcloud.p038p.AbstractC1919w2.c
    /* renamed from: j */
    public void mo2781j() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onClose();
        }
    }

    @Override // io.dcloud.p038p.AbstractC1919w2.c
    /* renamed from: k */
    public void mo2782k() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onSkip();
        }
    }

    @Override // io.dcloud.p038p.AbstractC1919w2.c
    /* renamed from: l */
    public void mo2783l() {
        loadSuccess();
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void load(Map map) {
        if (TextUtils.isEmpty(this.f2416c)) {
            loadFail(-9999, "");
            return;
        }
        if (this.f2416c.equals("dcloud")) {
            AbstractC1801d3.m1861a("uniAd", "load base");
            this.f2418e.sendEmptyMessageDelayed(this.f2419f, WebAppActivity.SPLASH_SECOND);
        } else if (this.f2415b == null) {
            loadFail(-9999, "");
        } else {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.v0$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws JSONException, UnsupportedEncodingException {
                    this.f$0.m2778o();
                }
            });
        }
    }

    @Override // io.dcloud.p038p.AbstractC1919w2.c
    public void onAdClicked() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onClick();
        }
    }

    @Override // io.dcloud.p038p.AbstractC1919w2.c
    public void onAdShow() {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onShow();
        }
    }

    @Override // io.dcloud.p038p.AbstractC1919w2.c
    public void onError(int i, String str) {
        loadFail(i, str);
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public boolean runOnMain() {
        return false;
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void setPlatform(Platform platform, String str) {
        this.f2415b = platform;
        this.f2416c = str;
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOLLoader
    public void showIn(final ViewGroup viewGroup) {
        if ((this.f2414a == null && this.f2417d == null) || TextUtils.isEmpty(this.f2416c)) {
            if (getVideoAdCallback() != null) {
                getVideoAdCallback().onShowError(-5008, AOLErrorUtil.getErrorMsg(-5008));
                return;
            }
            return;
        }
        if (viewGroup == null) {
            if (getVideoAdCallback() != null) {
                getVideoAdCallback().onShowError(-5014, AOLErrorUtil.getErrorMsg(-5014));
            }
        } else {
            if (this.f2416c.equals("dcloud")) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    m2775a(viewGroup);
                    return;
                } else {
                    MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.v0$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m2775a(viewGroup);
                        }
                    });
                    return;
                }
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.f2414a.m2815a(viewGroup);
            } else {
                MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.v0$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m2776b(viewGroup);
                    }
                });
            }
        }
    }

    @Override // io.dcloud.p038p.AbstractC1919w2.c
    /* renamed from: a */
    public void mo2779a(int i, String str) {
        if (getVideoAdCallback() != null) {
            getVideoAdCallback().onShowError(-5100, "code" + i + ";message:" + str);
        }
    }

    /* renamed from: a */
    public void m2780a(JSONArray jSONArray, boolean z) {
        AbstractC1801d3.m1861a("uniAd-finish", String.valueOf(jSONArray) + "::::::" + z);
        if (this.f2418e.hasMessages(this.f2419f)) {
            this.f2418e.removeMessages(this.f2419f);
            if (z) {
                if (jSONArray != null && jSONArray.length() != 0) {
                    c cVar = new c();
                    boolean z2 = true;
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            ADHandler.m3061a(getActivity(), jSONObjectOptJSONObject, System.currentTimeMillis(), cVar);
                            z2 = false;
                        }
                    }
                    if (z2) {
                        loadFail(-9999, "");
                        return;
                    }
                    return;
                }
                ADHandler.C1949e c1949eM3066b = ADHandler.m3066b(getActivity(), C1893s0.m2671d().m2676b().getAppId());
                if (c1949eM3066b.m3076a()) {
                    this.f2417d = c1949eM3066b;
                    c1949eM3066b.m3075a(getDCloudId());
                    loadSuccess();
                    return;
                }
                loadFail(-9999, "");
                return;
            }
            loadFail(-9999, "");
        }
    }
}
