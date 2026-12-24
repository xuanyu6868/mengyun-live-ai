package io.dcloud.sdk.core.p039v3.p042fd;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import io.dcloud.p038p.C1846k1;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCFeedAOL implements AOLLoader.FeedAOLInteractionListener, AOLLoader.NativeAOLInteractionListener {

    /* renamed from: a */
    private C1846k1 f2899a;

    /* renamed from: b */
    protected DCFeedAOLListener f2900b;

    public DCFeedAOL(C1846k1 c1846k1) {
        this.f2899a = c1846k1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m3236a() {
        this.f2899a.m2265p();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public void destroy() {
        C1846k1 c1846k1 = this.f2899a;
        if (c1846k1 != null) {
            c1846k1.destroy();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void dislike(Activity activity) {
        this.f2899a.dislike(activity);
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public Bitmap getAdLogo() {
        return this.f2899a.getAdLogo();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public AOLLoader.AppInfo getAppInfo() {
        return this.f2899a.getAppInfo();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getButtonText() {
        return this.f2899a.getButtonText();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getDescription() {
        return this.f2899a.getDescription();
    }

    public View getFeedAOLView(Activity activity) {
        C1846k1 c1846k1 = this.f2899a;
        if (c1846k1 != null) {
            return c1846k1.m2261a(activity);
        }
        return null;
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getIconUrl() {
        return this.f2899a.getIconUrl();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public List<AOLLoader.AdImage> getImageList() {
        return this.f2899a.getImageList();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public int getInteractionType() {
        return this.f2899a.getInteractionType();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public int getMaterialType() {
        return this.f2899a.getMaterialType();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getSource() {
        return this.f2899a.getSource();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public String getTitle() {
        return this.f2899a.getTitle();
    }

    public String getType() {
        C1846k1 c1846k1 = this.f2899a;
        return c1846k1 != null ? c1846k1.getType() : "";
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener
    public double getVideoDuration() {
        return this.f2899a.getVideoDuration();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener, io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public View getVideoView(Activity activity) {
        if (Thread.currentThread() == MainHandlerUtil.getMainHandler().getLooper().getThread()) {
            return this.f2899a.getVideoView(activity);
        }
        throw new RuntimeException("getVideoView must be called on the main thread");
    }

    public boolean isExpressAd() {
        return this.f2899a.isExpressAd();
    }

    public boolean isValid() {
        C1846k1 c1846k1 = this.f2899a;
        return c1846k1 != null && c1846k1.m2264c();
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onClicked() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener != null) {
            dCFeedAOLListener.onClick();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onClosed(String str) {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener != null) {
            dCFeedAOLListener.onClosed(str);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onRenderFail() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener != null) {
            dCFeedAOLListener.onRenderFail();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onRenderSuccess() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener != null) {
            dCFeedAOLListener.onRenderSuccess();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onShow() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener != null) {
            dCFeedAOLListener.onShow();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.FeedAOLInteractionListener
    public void onShowError() {
        DCFeedAOLListener dCFeedAOLListener = this.f2900b;
        if (dCFeedAOLListener != null) {
            dCFeedAOLListener.onShowError();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void registerViewForInteraction(Activity activity, FrameLayout frameLayout, List<View> list, List<View> list2, List<ImageView> list3) {
        this.f2899a.m2262a(this);
        this.f2899a.registerViewForInteraction(activity, frameLayout, list, list2, list3);
    }

    public void render() {
        C1846k1 c1846k1 = this.f2899a;
        if (c1846k1 != null) {
            c1846k1.m2262a(this);
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.sdk.core.v3.fd.DCFeedAOL$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m3236a();
                }
            });
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener, io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void setAppDownloadListener(AOLLoader.AppDownloadListener appDownloadListener) {
        this.f2899a.setAppDownloadListener(appDownloadListener);
    }

    public void setFeedAOLListener(DCFeedAOLListener dCFeedAOLListener) {
        this.f2900b = dCFeedAOLListener;
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLInteractionListener, io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
    public void setVideoAdListener(AOLLoader.VideoAdListener videoAdListener) {
        this.f2899a.setVideoAdListener(videoAdListener);
    }
}
