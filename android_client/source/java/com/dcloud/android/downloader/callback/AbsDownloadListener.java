package com.dcloud.android.downloader.callback;

import java.lang.ref.SoftReference;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class AbsDownloadListener implements DownloadListener {
    private SoftReference<Object> userTag;

    public AbsDownloadListener() {
    }

    public SoftReference<Object> getUserTag() {
        return this.userTag;
    }

    public void setUserTag(SoftReference<Object> softReference) {
        this.userTag = softReference;
    }

    public AbsDownloadListener(SoftReference<Object> softReference) {
        this.userTag = softReference;
    }
}
