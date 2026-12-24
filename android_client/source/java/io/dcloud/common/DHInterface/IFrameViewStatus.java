package io.dcloud.common.DHInterface;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public interface IFrameViewStatus {
    public static final byte STATUS_ON_DESTROY = 4;
    public static final byte STATUS_ON_INIT = 0;
    public static final byte STATUS_ON_LOADING = 2;
    public static final byte STATUS_ON_PAGE_CHANGED = 5;
    public static final byte STATUS_ON_PRESHOW = 3;
    public static final byte STATUS_ON_PRE_LOADING = 1;

    void addFrameViewListener(IEventCallback iEventCallback);

    byte obtainStatus();

    void onDestroy();

    void onInit();

    void onLoading();

    void onPreLoading();

    void onPreShow(IFrameView iFrameView);

    void removeFrameViewListener(IEventCallback iEventCallback);
}
