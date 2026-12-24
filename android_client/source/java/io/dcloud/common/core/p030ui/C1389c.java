package io.dcloud.common.core.p030ui;

import android.content.Context;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.p038p.C1909u4;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.c */
/* loaded from: classes.dex */
class C1389c extends C1388b {

    /* renamed from: C */
    TabBarWebview f650C;

    /* renamed from: D */
    C1388b f651D;

    C1389c(Context context, C1398l c1398l, IApp iApp, C1387a c1387a, int i, JSONObject jSONObject) {
        super(context, c1398l, iApp, c1387a, i, null);
        TabBarWebview tabBarWebview = new TabBarWebview(context, iApp, c1398l, this, jSONObject);
        this.f650C = tabBarWebview;
        this.f636l = tabBarWebview;
        tabBarWebview.setFrameId("tab");
    }

    /* renamed from: c */
    public void m997c(C1388b c1388b) {
        if (this.f650C.isInsertLauch()) {
            this.f650C.append(c1388b);
            m998d(c1388b);
        }
    }

    public boolean checkPagePathIsTab(String str) {
        TabBarWebview tabBarWebview = this.f650C;
        if (tabBarWebview != null) {
            return tabBarWebview.checkPagePathIsTab(str);
        }
        return false;
    }

    /* renamed from: d */
    public void m998d(C1388b c1388b) {
        this.f651D = c1388b;
        TabBarWebview tabBarWebview = this.f650C;
        if (tabBarWebview != null) {
            tabBarWebview.tabItemActive(c1388b);
        }
    }

    @Override // io.dcloud.common.core.p030ui.C1388b, io.dcloud.common.adapter.p028ui.AdaFrameView, io.dcloud.common.adapter.p028ui.AdaContainerFrameItem, io.dcloud.common.adapter.p028ui.AdaFrameItem
    public void dispose() {
        super.dispose();
        this.f651D = null;
        this.f650C = null;
    }

    @Override // io.dcloud.common.core.p030ui.C1388b, io.dcloud.common.adapter.p028ui.AdaFrameView
    protected void initMainView(Context context, int i, Object obj) {
        setMainView(new C1909u4(context));
    }

    public void removeFrameView(C1388b c1388b) {
        TabBarWebview tabBarWebview = this.f650C;
        if (tabBarWebview != null) {
            tabBarWebview.removeFrameView(c1388b);
        }
    }

    /* renamed from: u */
    public C1388b m999u() {
        return this.f651D;
    }
}
