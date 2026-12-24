package io.dcloud.p038p;

import android.app.Activity;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.PointerIconCompat;
import io.dcloud.feature.barcode2.decoding.CaptureActivityHandler;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.k1 */
/* loaded from: classes2.dex */
public class C1846k1 extends AbstractC1938z3 implements AOLLoader.FeedAOLInteractionListener, AOLLoader.NativeAOLInteractionListener, AOLLoader.AppDownloadListener, AOLLoader.VideoAdListener {

    /* renamed from: b */
    private final DCBaseAOL f2094b;

    /* renamed from: c */
    private View f2095c;

    /* renamed from: d */
    private final Activity f2096d;

    /* renamed from: e */
    protected AOLLoader.FeedAOLInteractionListener f2097e;

    /* renamed from: f */
    private SparseArray f2098f;

    /* renamed from: g */
    private AOLLoader.AppDownloadListener f2099g;

    /* renamed from: h */
    private AOLLoader.VideoAdListener f2100h;

    public C1846k1(DCBaseAOL dCBaseAOL, Activity activity) {
        this.f2098f = new SparseArray();
        this.f2094b = dCBaseAOL;
        this.f2096d = activity;
        dCBaseAOL.setFeedAdCallback(this);
        this.f2098f = dCBaseAOL.getNativeAdInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2245a(String str) {
        AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener = this.f2097e;
        if (feedAOLInteractionListener != null) {
            feedAOLInteractionListener.onClosed(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m2249d() {
        AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener = this.f2097e;
        if (feedAOLInteractionListener != null) {
            feedAOLInteractionListener.onClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m2250e() {
        AOLLoader.AppDownloadListener appDownloadListener = this.f2099g;
        if (appDownloadListener != null) {
            appDownloadListener.onIdle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m2251f() {
        AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener = this.f2097e;
        if (feedAOLInteractionListener != null) {
            feedAOLInteractionListener.onRenderFail();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m2252g() {
        AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener = this.f2097e;
        if (feedAOLInteractionListener != null) {
            feedAOLInteractionListener.onRenderSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public /* synthetic */ void m2253h() {
        AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener = this.f2097e;
        if (feedAOLInteractionListener != null) {
            feedAOLInteractionListener.onShow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m2254j() {
        AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener = this.f2097e;
        if (feedAOLInteractionListener != null) {
            feedAOLInteractionListener.onShowError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void m2255k() {
        AOLLoader.VideoAdListener videoAdListener = this.f2100h;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public /* synthetic */ void m2256l() {
        AOLLoader.VideoAdListener videoAdListener = this.f2100h;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdPaused();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public /* synthetic */ void m2257m() {
        AOLLoader.VideoAdListener videoAdListener = this.f2100h;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public /* synthetic */ void m2258n() {
        AOLLoader.VideoAdListener videoAdListener = this.f2100h;
        if (videoAdListener != null) {
            videoAdListener.onVideoAdStartPlay();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m2259o() {
        AOLLoader.VideoAdListener videoAdListener = this.f2100h;
        if (videoAdListener != null) {
            videoAdListener.onVideoLoad();
        }
    }

    @Override // io.dcloud.p038p.AbstractC1938z3
    /* renamed from: b */
    protected boolean mo2263b() {
        return false;
    }

    /* renamed from: c */
    public boolean m2264c() {
        DCBaseAOL dCBaseAOL = this.f2094b;
        return dCBaseAOL != null && dCBaseAOL.isValid();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public void destroy() {
        DCBaseAOL dCBaseAOL = this.f2094b;
        if (dCBaseAOL != null) {
            dCBaseAOL.destroy();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void dislike(Activity activity) {
        Object obj = this.f2094b;
        if (obj instanceof AOLLoader.NativeAOLListener) {
            ((AOLLoader.NativeAOLListener) obj).dislike(activity);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public Bitmap getAdLogo() {
        return null;
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public AOLLoader.AppInfo getAppInfo() {
        Object obj = this.f2098f.get(1006, null);
        if (obj instanceof AOLLoader.AppInfo) {
            return (AOLLoader.AppInfo) obj;
        }
        return null;
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getButtonText() {
        return this.f2098f.get(1000, "").toString();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getDescription() {
        return this.f2098f.get(1001, "").toString();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getIconUrl() {
        return this.f2098f.get(1002, "").toString();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public List getImageList() {
        return (List) this.f2098f.get(PointerIconCompat.TYPE_VERTICAL_TEXT, Collections.EMPTY_LIST);
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public int getInteractionType() {
        return ((Integer) this.f2098f.get(PointerIconCompat.TYPE_CROSSHAIR, 0)).intValue();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public int getMaterialType() {
        return ((Integer) this.f2098f.get(PointerIconCompat.TYPE_TEXT, 0)).intValue();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getSource() {
        return this.f2098f.get(1003, "").toString();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getTitle() {
        return this.f2098f.get(1004, "").toString();
    }

    public String getType() {
        return this.f2094b != null ? C1804e.m1872b().m1877c(this.f2094b.getType()) : "";
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public double getVideoDuration() {
        return Double.parseDouble(this.f2098f.get(1010, 0).toString());
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener, io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public View getVideoView(Activity activity) {
        Object obj = this.f2094b;
        if (obj instanceof AOLLoader.NativeAOLListener) {
            return ((AOLLoader.NativeAOLListener) obj).getVideoView(activity);
        }
        return null;
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public boolean isExpressAd() {
        SparseArray sparseArray = this.f2098f;
        return sparseArray == null || ((Boolean) sparseArray.get(CaptureActivityHandler.CODE_DECODE_portrait, Boolean.TRUE)).booleanValue();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onClicked() {
        m3017a(this.f2096d, this.f2094b);
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2249d();
            }
        });
        View view = this.f2095c;
        Activity activity = this.f2096d;
        StringBuilder sb = new StringBuilder("4_");
        DCBaseAOL dCBaseAOL = this.f2094b;
        sb.append(dCBaseAOL != null ? dCBaseAOL.getType() : "");
        AbstractC1830h4.m2067a(view, activity, sb.toString());
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onClosed(final String str) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2245a(str);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.AppDownloadListener
    public void onDownloadActive(final long j, final long j2, final String str, final String str2) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2243a(j, j2, str, str2);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.AppDownloadListener
    public void onDownloadFailed(final long j, final long j2, final String str, final String str2) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2247b(j, j2, str, str2);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.AppDownloadListener
    public void onDownloadFinished(final long j, final String str, final String str2) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2244a(j, str, str2);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.AppDownloadListener
    public void onDownloadPaused(final long j, final long j2, final String str, final String str2) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2248c(j, j2, str, str2);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.AppDownloadListener
    public void onIdle() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2250e();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.AppDownloadListener
    public void onInstalled(final String str, final String str2) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2246a(str, str2);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
        m3018a(mo2260a(), this.f2094b, j, str, i);
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
    public void onProgressUpdate(final long j, final long j2) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2242a(j, j2);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onRenderFail() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2251f();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onRenderSuccess() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2252g();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onShow() {
        m3019b(this.f2096d, this.f2094b);
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2253h();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onShowError() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2254j();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
    public void onVideoAdComplete() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2255k();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
    public void onVideoAdPaused() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2256l();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
    public void onVideoAdResume() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2257m();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
    public void onVideoAdStartPlay() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2258n();
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
    public void onVideoError(final int i, final String str) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2241a(i, str);
            }
        });
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VideoAdListener
    public void onVideoLoad() {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.k1$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2259o();
            }
        });
    }

    /* renamed from: p */
    public void m2265p() {
        DCBaseAOL dCBaseAOL = this.f2094b;
        if (dCBaseAOL != null) {
            dCBaseAOL.render();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void registerViewForInteraction(Activity activity, FrameLayout frameLayout, List list, List list2, List list3) {
        this.f2095c = frameLayout;
        Object obj = this.f2094b;
        if (obj instanceof AOLLoader.NativeAOLListener) {
            ((AOLLoader.NativeAOLListener) obj).registerViewForInteraction(activity, frameLayout, list, list2, list3);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener, io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void setAppDownloadListener(AOLLoader.AppDownloadListener appDownloadListener) {
        Object obj = this.f2094b;
        if (obj instanceof AOLLoader.NativeAOLListener) {
            ((AOLLoader.NativeAOLListener) obj).setAppDownloadListener(this);
            this.f2099g = appDownloadListener;
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener, io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void setVideoAdListener(AOLLoader.VideoAdListener videoAdListener) {
        Object obj = this.f2094b;
        if (obj instanceof AOLLoader.NativeAOLListener) {
            ((AOLLoader.NativeAOLListener) obj).setVideoAdListener(this);
            this.f2100h = videoAdListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m2247b(long j, long j2, String str, String str2) {
        AOLLoader.AppDownloadListener appDownloadListener = this.f2099g;
        if (appDownloadListener != null) {
            appDownloadListener.onDownloadFailed(j, j2, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m2248c(long j, long j2, String str, String str2) {
        AOLLoader.AppDownloadListener appDownloadListener = this.f2099g;
        if (appDownloadListener != null) {
            appDownloadListener.onDownloadPaused(j, j2, str, str2);
        }
    }

    /* renamed from: a */
    public View m2261a(Activity activity) {
        DCBaseAOL dCBaseAOL = this.f2094b;
        View expressAdView = dCBaseAOL != null ? dCBaseAOL.getExpressAdView(activity) : null;
        this.f2095c = expressAdView;
        return expressAdView;
    }

    @Override // io.dcloud.p038p.AbstractC1938z3
    /* renamed from: a */
    protected Activity mo2260a() {
        return this.f2096d;
    }

    /* renamed from: a */
    public void m2262a(AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener) {
        this.f2097e = feedAOLInteractionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2243a(long j, long j2, String str, String str2) {
        AOLLoader.AppDownloadListener appDownloadListener = this.f2099g;
        if (appDownloadListener != null) {
            appDownloadListener.onDownloadActive(j, j2, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2244a(long j, String str, String str2) {
        AOLLoader.AppDownloadListener appDownloadListener = this.f2099g;
        if (appDownloadListener != null) {
            appDownloadListener.onDownloadFinished(j, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2246a(String str, String str2) {
        AOLLoader.AppDownloadListener appDownloadListener = this.f2099g;
        if (appDownloadListener != null) {
            appDownloadListener.onInstalled(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2241a(int i, String str) {
        AOLLoader.VideoAdListener videoAdListener = this.f2100h;
        if (videoAdListener != null) {
            videoAdListener.onVideoError(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2242a(long j, long j2) {
        AOLLoader.VideoAdListener videoAdListener = this.f2100h;
        if (videoAdListener != null) {
            videoAdListener.onProgressUpdate(j, j2);
        }
    }
}
