package io.dcloud.common.core.p030ui;

import android.content.Context;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.adapter.p028ui.AdaUniWebView;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.d */
/* loaded from: classes.dex */
public class C1390d extends AdaUniWebView {
    protected C1390d(Context context, C1388b c1388b, String str, String str2, JSONObject jSONObject, boolean z) {
        super(context, c1388b.obtainApp(), c1388b, str, str2, jSONObject, z);
        c1388b.f636l = this;
        c1388b.f637m = getWebviewParent();
    }

    @Override // io.dcloud.common.adapter.p028ui.AdaUniWebView, io.dcloud.common.DHInterface.IWebview
    public IApp obtainApp() {
        if (obtainFrameView() != null) {
            return obtainFrameView().obtainApp();
        }
        return null;
    }
}
