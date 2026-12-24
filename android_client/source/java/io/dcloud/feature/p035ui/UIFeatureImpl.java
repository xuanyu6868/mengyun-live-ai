package io.dcloud.feature.p035ui;

import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.BaseFeature;
import io.dcloud.common.DHInterface.IWaiter;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.AbsoluteConst;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class UIFeatureImpl extends BaseFeature implements IWaiter {

    /* renamed from: a */
    C1604e f1127a = null;

    @Override // io.dcloud.common.DHInterface.BaseFeature, io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
        this.f1127a.m1496b(str);
    }

    @Override // io.dcloud.common.DHInterface.IWaiter
    public Object doForFeature(String str, Object obj) {
        C1602c c1602cM1388a;
        if ("findWebview".equals(str)) {
            String[] strArr = (String[]) obj;
            String str2 = strArr[0];
            String str3 = strArr[1];
            C1600a c1600a = (C1600a) this.f1127a.f1239b.get(str2);
            if (c1600a == null || (c1602cM1388a = c1600a.m1388a(str3, str3, str3)) == null) {
                return null;
            }
            return c1602cM1388a.f1201y.obtainWebView();
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.BaseFeature
    public String execute(IWebview iWebview, String str, JSONArray jSONArray) {
        return AbsoluteConst.UNI_SYNC_EXEC_METHOD.equals(str) ? this.f1127a.m1494a(iWebview, str, jSONArray) : this.f1127a.m1495b(iWebview, str, jSONArray);
    }

    @Override // io.dcloud.common.DHInterface.BaseFeature, io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1127a = new C1604e(absMgr, str);
    }
}
