package io.dcloud.sdk.core.interfaces;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import io.dcloud.sdk.core.DCloudAOLManager;
import io.dcloud.sdk.core.entry.DCDramaInfo;
import io.dcloud.sdk.core.entry.DCRetryRewardEntry;
import io.dcloud.sdk.core.p039v3.p040cp.DCContentPage;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface AOLLoader {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface AOLStartCallback {
        void onError(int i, String str);

        void onSuccess();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface AdImage {
        int getHeight();

        String getUrl();

        int getWidth();

        boolean isValid();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface AdInteractionListener {
        void onAdClicked();

        void onAdShow();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface AdVideo {
        String getVideoUrl();

        void reportVideoAutoStart();

        void reportVideoBreak(long j);

        void reportVideoContinue(long j);

        void reportVideoError(long j, int i, int i2);

        void reportVideoFinish();

        void reportVideoPause(long j);

        void reportVideoStart();

        void reportVideoStartError(int i, int i2);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface AppDownloadListener {
        void onDownloadActive(long j, long j2, String str, String str2);

        void onDownloadFailed(long j, long j2, String str, String str2);

        void onDownloadFinished(long j, String str, String str2);

        void onDownloadPaused(long j, long j2, String str, String str2);

        void onIdle();

        void onInstalled(String str, String str2);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface AppInfo {
        String getApkSize();

        String getAppDownloadCount();

        String getAppName();

        String getAppPackageName();

        String getAppScore();

        String getAppVersion();

        String getDeveloperName();

        String getFunctionDescUrl();

        String getPermissionInfoUrl();

        String getPrivacyUrl();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface ContentPageVideoListener extends VAOLInteractionListener {
        void onComplete(DCContentPage.ContentPageItem contentPageItem);

        void onError(DCContentPage.ContentPageItem contentPageItem);

        void onPause(DCContentPage.ContentPageItem contentPageItem);

        void onResume(DCContentPage.ContentPageItem contentPageItem);

        void onStart(DCContentPage.ContentPageItem contentPageItem);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface DramaListener {
        void onFullDisplay(int i);

        void onNextPlaylet();

        void onPause();

        void onPlayComplete();

        void onPlayEnd();

        void onPlayError(int i, String str);

        void onPlayStart();

        void onProgress(long j);

        void onResume();

        void onSeek(long j, int i);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface DramaPageLoaderListener {
        void onError(int i, String str);

        void onSuccess();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface DramaResultListener {
        void onError(int i, String str);

        void onSuccess(List<DCDramaInfo> list, Map<String, Object> map);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface DramaRewardListener extends RewVAOLInteractionListener {
        void onLoadFail(int i, String str, JSONObject jSONObject);

        void onLoadSuccess();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface DramaUnlockListener {
        void showCustomAd(DCDramaInfo dCDramaInfo);

        void unlockEnd(DCDramaInfo dCDramaInfo, boolean z, String str, Map<String, Object> map);

        void unlockStart(DCDramaInfo dCDramaInfo, Map<String, Object> map);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface DrawAOLInteractionListener extends FeedAOLInteractionListener {
        void onEnd();

        void onError();

        void onPause();

        void onResume();

        void onStart();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface FeedAOLInteractionListener {
        void onClicked();

        void onClosed(String str);

        void onPaidGet(long j, String str, int i);

        void onRenderFail();

        void onRenderSuccess();

        void onShow();

        void onShowError();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface GetConvertResultListener {
        void onError(int i, String str);

        void onSuccess(DCRetryRewardEntry dCRetryRewardEntry, int i);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface NativeAOLInteractionListener extends NativeAOLListener {
        void destroy();

        Bitmap getAdLogo();

        AppInfo getAppInfo();

        String getButtonText();

        String getDescription();

        String getIconUrl();

        List<AdImage> getImageList();

        int getInteractionType();

        int getMaterialType();

        String getSource();

        String getTitle();

        double getVideoDuration();

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
        View getVideoView(Activity activity);

        boolean isExpressAd();

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
        void setAppDownloadListener(AppDownloadListener appDownloadListener);

        @Override // io.dcloud.sdk.core.interfaces.AOLLoader.NativeAOLListener
        void setVideoAdListener(VideoAdListener videoAdListener);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface NativeAOLListener {
        void dislike(Activity activity);

        View getVideoView(Activity activity);

        void registerViewForInteraction(Activity activity, FrameLayout frameLayout, List<View> list, List<View> list2, List<ImageView> list3);

        void setAppDownloadListener(AppDownloadListener appDownloadListener);

        void setVideoAdListener(VideoAdListener videoAdListener);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface RequestConvertResultListener {
        void onError(int i, String str);

        void onSuccess();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface RewVAOLInteractionListener extends VAOLInteractionListener {
        void onReward(JSONObject jSONObject);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface SplashAOLLoadListener {
        void onError(int i, String str);

        void redBag(View view, FrameLayout.LayoutParams layoutParams);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface VAOLInteractionListener {
        void onClick();

        void onClose();

        void onPaidGet(long j, String str, int i);

        void onShow();

        void onShowError(int i, String str);

        void onSkip();

        void onVideoPlayEnd();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface VideoAdListener {
        void onProgressUpdate(long j, long j2);

        void onVideoAdComplete();

        void onVideoAdPaused();

        void onVideoAdResume();

        void onVideoAdStartPlay();

        void onVideoError(int i, String str);

        void onVideoLoad();
    }

    boolean getPersonalAOL(Context context);

    void setPersonalAOL(Context context, boolean z);

    void setPrivacyConfig(DCloudAOLManager.PrivacyConfig privacyConfig);

    void start(AOLStartCallback aOLStartCallback);

    void updatePrivacyConfig(Context context, JSONObject jSONObject);

    Map<String, Object> verify(Map<String, Object> map);
}
