package io.dcloud.share;

import android.webkit.WebView;
import io.dcloud.common.DHInterface.IReflectAble;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.util.Deprecated_JSUtil;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class ShareAuthorizeView extends AdaFrameItem implements IReflectAble {

    /* renamed from: a */
    private String f2930a;

    /* renamed from: b */
    private WebView f2931b;

    /* renamed from: c */
    private IWebview f2932c;

    public ShareAuthorizeView(IWebview iWebview, String str) {
        super(iWebview.getContext());
        this.f2932c = iWebview;
        this.f2930a = str;
        WebView webView = new WebView(iWebview.getContext());
        this.f2931b = webView;
        m3242a(webView);
        setMainView(this.f2931b);
    }

    /* renamed from: a */
    private void m3242a(WebView webView) {
    }

    public void load(C2001a c2001a, String str) {
        AbsWebviewClient absWebviewClient = (AbsWebviewClient) PlatformUtil.invokeMethod(c2001a.m3247a(str), "getWebviewClient", null, new Class[]{ShareAuthorizeView.class}, new Object[]{this});
        this.f2931b.setWebViewClient(absWebviewClient);
        this.f2931b.loadUrl(absWebviewClient.getInitUrl());
    }

    public void onauthenticated(String str) {
        Deprecated_JSUtil.execCallback(this.f2932c, this.f2930a, "{type:'" + str + "'}", 1, true, true);
    }

    public void onerror(String str) {
        Deprecated_JSUtil.execCallback(this.f2932c, this.f2930a, str, 9, false, true);
    }

    public void onloaded() {
        Deprecated_JSUtil.execCallback(this.f2932c, this.f2930a, "{evt:'load'}", 1, true, true);
    }
}
