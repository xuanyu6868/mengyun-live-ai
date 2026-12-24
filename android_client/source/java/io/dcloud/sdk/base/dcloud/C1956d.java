package io.dcloud.sdk.base.dcloud;

import android.app.Activity;
import android.content.Context;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.nostra13.dcloudimageloader.core.download.BaseImageDownloader;
import io.dcloud.p038p.AbstractC1903t4;
import io.dcloud.sdk.core.util.ReflectUtil;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.base.dcloud.d */
/* loaded from: classes2.dex */
public class C1956d {

    /* renamed from: a */
    WebView f2693a;

    /* renamed from: b */
    ViewGroup f2694b;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.d$a */
    class a extends WebViewClient {

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.base.dcloud.d$a$a, reason: collision with other inner class name */
        class RunnableC2711a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f2696a;

            RunnableC2711a(String str) {
                this.f2696a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C1956d.this.f2693a == null) {
                    return;
                }
                ADHandler.m3064a("adh", "onPageFinished-remove--url=" + this.f2696a);
                C1956d c1956d = C1956d.this;
                ViewGroup viewGroup = c1956d.f2694b;
                if (viewGroup != null) {
                    viewGroup.removeView(c1956d.f2693a);
                    C1956d.this.f2693a = null;
                }
            }
        }

        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            ADHandler.m3064a("adh", "onPageFinished---url=" + str);
            C1956d.this.f2694b.postDelayed(new RunnableC2711a(str), (long) C1955c.m3096a(BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT, 20000));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (sslErrorHandler != null) {
                ReflectUtil.invokeMethod(sslErrorHandler, "proceed", new Class[0], new Object[0]);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return TextUtils.isEmpty(str) || !str.toLowerCase(Locale.ENGLISH).startsWith("http");
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.d$b */
    class b implements DownloadListener {
        b() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        }
    }

    public C1956d(Context context) {
        if (context instanceof Activity) {
            this.f2694b = (ViewGroup) ((Activity) context).getWindow().getDecorView();
        }
        WebView webView = new WebView(context);
        this.f2693a = webView;
        webView.setVisibility(4);
        this.f2694b.addView(this.f2693a, new FrameLayout.LayoutParams(-1, -1));
        WebSettings settings = this.f2693a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        context.getApplicationContext().getCacheDir().getAbsolutePath();
        settings.setAllowFileAccess(false);
        ReflectUtil.invokeMethod(settings, AbstractC1903t4.m2721c("e218SWRkZ39OYWRtSWtrbXt7"), new Class[]{Boolean.TYPE}, Boolean.TRUE);
        settings.setSavePassword(false);
        this.f2693a.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f2693a.removeJavascriptInterface("accessibilityTraversal");
        this.f2693a.removeJavascriptInterface("accessibility");
        this.f2693a.setWebViewClient(new a());
        m3112a();
        this.f2693a.setDownloadListener(new b());
    }

    /* renamed from: a */
    private void m3112a() {
    }

    /* renamed from: a */
    public void m3113a(String str) {
        WebView webView = this.f2693a;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }
}
