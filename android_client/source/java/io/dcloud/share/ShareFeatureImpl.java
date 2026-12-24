package io.dcloud.share;

import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IWebview;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class ShareFeatureImpl implements IFeature {

    /* renamed from: a */
    private C2001a f2933a;

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
        C2001a c2001a;
        if (str != null || (c2001a = this.f2933a) == null) {
            return;
        }
        c2001a.m3248a();
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) {
        return this.f2933a.m3246a(iWebview, str, strArr);
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f2933a = new C2001a(absMgr, str);
    }
}
