package io.dcloud.sdk.core.p039v3.drama;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public interface DCDramaListener {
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
