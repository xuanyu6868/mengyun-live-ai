package io.dcloud.net;

import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IWebview;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DownloaderFeatureImpl implements IFeature {
    DownloadJSMgr mDownloadMgr = null;

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
        DownloadJSMgr downloadJSMgr = this.mDownloadMgr;
        if (downloadJSMgr != null) {
            downloadJSMgr.dispose();
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) {
        return this.mDownloadMgr.execute(iWebview, str, strArr);
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.mDownloadMgr = DownloadJSMgr.getInstance();
    }
}
