package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.util.List;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.c5 */
/* loaded from: classes2.dex */
public class C1796c5 extends AbstractC1922x implements AOLLoader.VAOLInteractionListener {

    /* renamed from: r */
    protected AOLLoader.VAOLInteractionListener f1691r;

    /* renamed from: s */
    protected InterfaceC1925x2 f1692s;

    /* renamed from: t */
    protected DCBaseAOL f1693t;

    /* renamed from: u */
    private boolean f1694u;

    /* renamed from: v */
    private boolean f1695v;

    /* renamed from: w */
    protected boolean f1696w;

    public C1796c5(Activity activity, int i) {
        super(activity);
        this.f1694u = false;
        this.f1695v = false;
        this.f1696w = false;
        this.f2091d = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m1822b(InterfaceC1925x2 interfaceC1925x2) {
        if (interfaceC1925x2 != null) {
            interfaceC1925x2.onError(-5021, AOLErrorUtil.getErrorMsg(-5021), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m1825d(int i, String str) {
        AOLLoader.VAOLInteractionListener vAOLInteractionListener = this.f1691r;
        if (vAOLInteractionListener != null) {
            vAOLInteractionListener.onShowError(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public /* synthetic */ void m1827m() {
        AOLLoader.VAOLInteractionListener vAOLInteractionListener = this.f1691r;
        if (vAOLInteractionListener != null) {
            vAOLInteractionListener.onClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public /* synthetic */ void m1828n() {
        AOLLoader.VAOLInteractionListener vAOLInteractionListener = this.f1691r;
        if (vAOLInteractionListener != null) {
            vAOLInteractionListener.onClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m1829o() {
        AOLLoader.VAOLInteractionListener vAOLInteractionListener = this.f1691r;
        if (vAOLInteractionListener != null) {
            vAOLInteractionListener.onShow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public /* synthetic */ void m1830p() {
        AOLLoader.VAOLInteractionListener vAOLInteractionListener = this.f1691r;
        if (vAOLInteractionListener != null) {
            vAOLInteractionListener.onSkip();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public /* synthetic */ void m1831q() {
        AOLLoader.VAOLInteractionListener vAOLInteractionListener = this.f1691r;
        if (vAOLInteractionListener != null) {
            vAOLInteractionListener.onVideoPlayEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ void m1832r() {
        AOLLoader.VAOLInteractionListener vAOLInteractionListener = this.f1691r;
        if (vAOLInteractionListener != null) {
            vAOLInteractionListener.onShowError(-5006, AOLErrorUtil.getErrorMsg(-5006));
        }
    }

    @Override // io.dcloud.p038p.AbstractC1922x
    /* renamed from: a */
    protected void mo1833a(final int i, final String str, final JSONArray jSONArray) {
        this.f1696w = false;
        this.f1693t = null;
        AbstractC1801d3.m1863b("uniAd-loadError", "code:" + i + ";message:" + str + ";detail:" + String.valueOf(jSONArray));
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1824c(i, str, jSONArray);
            }
        });
    }

    @Override // io.dcloud.p038p.AbstractC1922x
    /* renamed from: c */
    protected void mo1839c(final List list) {
        this.f1696w = false;
        this.f1693t = null;
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1826d(list);
            }
        });
    }

    public void destroy() {
        DCBaseAOL dCBaseAOL = this.f1693t;
        if (dCBaseAOL != null) {
            dCBaseAOL.destroy();
        }
    }

    public String getType() {
        return this.f1693t != null ? C1804e.m1872b().m1877c(this.f1693t.getType()) : "";
    }

    public boolean isLoading() {
        return this.f1696w;
    }

    /* renamed from: l */
    public boolean m1840l() {
        DCBaseAOL dCBaseAOL = this.f1693t;
        return dCBaseAOL != null && dCBaseAOL.isValid();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClick() {
        m3017a(mo2260a(), this.f1693t);
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1827m();
            }
        });
        Activity activityMo2260a = mo2260a();
        boolean z = this.f2091d == 9;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2091d);
        sb.append("_");
        DCBaseAOL dCBaseAOL = this.f1693t;
        sb.append(dCBaseAOL != null ? dCBaseAOL.getType() : "");
        AbstractC1830h4.m2064a(activityMo2260a, z, sb.toString());
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClose() {
        this.f1695v = false;
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1828n();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
        m3018a(mo2260a(), this.f1693t, j, str, i);
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShow() {
        this.f1694u = true;
        this.f1695v = true;
        m3019b(mo2260a(), this.f1693t);
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1829o();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShowError(final int i, final String str) {
        this.f1695v = false;
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1825d(i, str);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onSkip() {
        this.f1695v = false;
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1830p();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onVideoPlayEnd() {
        this.f1695v = false;
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1831q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m1823b(AOLLoader.GetConvertResultListener getConvertResultListener) {
        if (getConvertResultListener != null) {
            getConvertResultListener.onError(-5100, "type:" + getType() + ";code:-1;message:暂无缓存任务");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m1826d(List list) {
        if (list != null && list.size() > 0) {
            DCBaseAOL dCBaseAOL = (DCBaseAOL) list.get(0);
            this.f1693t = dCBaseAOL;
            dCBaseAOL.setVideoAdCallback(this);
            InterfaceC1925x2 interfaceC1925x2 = this.f1692s;
            if (interfaceC1925x2 != null) {
                interfaceC1925x2.onLoaded();
                return;
            }
            return;
        }
        InterfaceC1925x2 interfaceC1925x22 = this.f1692s;
        if (interfaceC1925x22 != null) {
            interfaceC1925x22.onError(-5005, AOLErrorUtil.getErrorMsg(-5005), null);
        }
    }

    /* renamed from: b */
    public void m1838b(final AOLLoader.RequestConvertResultListener requestConvertResultListener) {
        DCBaseAOL dCBaseAOL = this.f1693t;
        if (dCBaseAOL != null) {
            dCBaseAOL.requestRetryRewardConvert(requestConvertResultListener);
        } else {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1821a(requestConvertResultListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m1824c(int i, String str, JSONArray jSONArray) {
        InterfaceC1925x2 interfaceC1925x2 = this.f1692s;
        if (interfaceC1925x2 != null) {
            interfaceC1925x2.onError(i, str, jSONArray);
        }
    }

    /* renamed from: a */
    public void m1834a(Activity activity) {
        if (this.f1694u) {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1832r();
                }
            });
            return;
        }
        DCBaseAOL dCBaseAOL = this.f1693t;
        if (dCBaseAOL instanceof DCBaseAOLLoader) {
            ((DCBaseAOLLoader) dCBaseAOL).show(activity);
        }
    }

    /* renamed from: a */
    public void m1836a(AOLLoader.VAOLInteractionListener vAOLInteractionListener) {
        this.f1691r = vAOLInteractionListener;
    }

    /* renamed from: a */
    public void mo1760a(DCloudAOLSlot dCloudAOLSlot, final InterfaceC1925x2 interfaceC1925x2) {
        if (this.f1695v) {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    C1796c5.m1822b(interfaceC1925x2);
                }
            });
            return;
        }
        if (this.f1696w) {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    C1796c5.m1820a(interfaceC1925x2);
                }
            });
            return;
        }
        this.f1694u = false;
        m2236a(dCloudAOLSlot);
        this.f1692s = interfaceC1925x2;
        this.f1696w = true;
        AbstractC1787b3.m1766a().post(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m1820a(InterfaceC1925x2 interfaceC1925x2) {
        if (interfaceC1925x2 != null) {
            interfaceC1925x2.onError(-5017, AOLErrorUtil.getErrorMsg(-5017), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m1837a(boolean z) {
        this.f1696w = z;
    }

    /* renamed from: a */
    public void m1835a(final AOLLoader.GetConvertResultListener getConvertResultListener) {
        DCBaseAOL dCBaseAOL = this.f1693t;
        if (dCBaseAOL != null) {
            dCBaseAOL.getRetryRewardResult(getConvertResultListener);
        } else {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.c5$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1823b(getConvertResultListener);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m1821a(AOLLoader.RequestConvertResultListener requestConvertResultListener) {
        if (requestConvertResultListener != null) {
            requestConvertResultListener.onError(-5100, "type:" + getType() + ";code:-1;message:暂无缓存任务");
        }
    }
}
