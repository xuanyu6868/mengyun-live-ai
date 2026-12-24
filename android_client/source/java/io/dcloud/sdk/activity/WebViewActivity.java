package io.dcloud.sdk.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.ClipboardManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.webkit.internal.AssetHelper;
import com.alibaba.fastjson.asm.Opcodes;
import io.dcloud.WebviewActivity;
import io.dcloud.base.C1271R;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.p038p.AbstractC1903t4;
import io.dcloud.p038p.AlertDialogC1818g;
import io.dcloud.sdk.core.util.ReflectUtil;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class WebViewActivity extends Activity implements View.OnClickListener {

    /* renamed from: o */
    public static final /* synthetic */ int f2595o = 0;

    /* renamed from: a */
    private TextView f2596a;

    /* renamed from: b */
    private TextView f2597b;

    /* renamed from: c */
    private TextView f2598c;

    /* renamed from: d */
    private TextView f2599d;

    /* renamed from: e */
    private TextView f2600e;

    /* renamed from: f */
    private C1944e f2601f;

    /* renamed from: g */
    private FrameLayout f2602g;

    /* renamed from: h */
    private WebView f2603h;

    /* renamed from: i */
    private boolean f2604i;

    /* renamed from: j */
    private String f2605j = null;

    /* renamed from: k */
    public ArrayList f2606k = new ArrayList();

    /* renamed from: l */
    private boolean f2607l = false;

    /* renamed from: m */
    private boolean f2608m = false;

    /* renamed from: n */
    public Map f2609n = new C1940a();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.activity.WebViewActivity$a */
    class C1940a extends HashMap {
        C1940a() {
            put("X-Requested-With", "");
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.activity.WebViewActivity$b */
    class C1941b extends WebChromeClient {
        C1941b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            super.onGeolocationPermissionsShowPrompt(str, callback);
            if (WebViewActivity.this.f2608m) {
                callback.invoke(str, false, false);
            } else {
                callback.invoke(str, true, false);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            if (WebViewActivity.this.f2607l) {
                return;
            }
            if (WebViewActivity.this.f2601f.getParent() == null) {
                WebViewActivity.this.f2602g.addView(WebViewActivity.this.f2601f);
                WebViewActivity.this.f2601f.m3049c();
            } else if (WebViewActivity.this.f2604i) {
                WebViewActivity.this.f2604i = false;
                WebViewActivity.this.f2601f.m3049c();
            }
            WebViewActivity.this.f2601f.setVisibility(0);
            if (WebViewActivity.this.f2601f.m3048b() <= i) {
                WebViewActivity.this.f2601f.m3047a(i);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (WebViewActivity.this.f2598c == null || TextUtils.isEmpty(str) || str.startsWith("http") || str.startsWith("https")) {
                return;
            }
            WebViewActivity.this.f2598c.setText(str);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.activity.WebViewActivity$c */
    class C1942c extends WebViewClient {

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.activity.WebViewActivity$c$a */
        class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            final /* synthetic */ Intent f2613a;

            a(Intent intent) {
                this.f2613a = intent;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                WebViewActivity.this.startActivity(this.f2613a);
            }
        }

        C1942c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            WebViewActivity.this.f2597b.setVisibility(webView.canGoBack() ? 0 : 4);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (sslErrorHandler != null) {
                WebViewActivity.this.m3045a(sslErrorHandler, "proceed", new Class[0], new Object[0]);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) throws URISyntaxException {
            Intent intent;
            String lowerCase = !TextUtils.isEmpty(str) ? str.toLowerCase(Locale.ENGLISH) : "";
            if (TextUtils.isEmpty(lowerCase) || str.startsWith("streamapp://") || lowerCase.startsWith(DeviceInfo.HTTP_PROTOCOL) || lowerCase.startsWith(DeviceInfo.HTTPS_PROTOCOL) || lowerCase.contains("streamapp://")) {
                webView.loadUrl(str, WebViewActivity.this.f2609n);
                WebViewActivity.this.f2604i = true;
                return true;
            }
            if (!TextUtils.isEmpty(lowerCase)) {
                ArrayList arrayList = WebViewActivity.this.f2606k;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (lowerCase.startsWith(((String) obj) + ":")) {
                        try {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                            intent2.setSelector(null);
                            intent2.setComponent(null);
                            intent2.addCategory("android.intent.category.BROWSABLE");
                            WebViewActivity.this.startActivity(intent2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                }
            }
            try {
                if (lowerCase.startsWith("intent://")) {
                    intent = Intent.parseUri(str, 1);
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setComponent(null);
                    intent.setSelector(null);
                } else {
                    intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                }
                PackageManager packageManager = WebViewActivity.this.getPackageManager();
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                    String str2 = "即将打开\"Android system\"应用, \n立即打开?";
                    CharSequence charSequenceLoadLabel = 1 == listQueryIntentActivities.size() ? listQueryIntentActivities.get(0).loadLabel(packageManager) : "";
                    if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                        str2 = "即将打开\"" + ((Object) charSequenceLoadLabel) + "\"应用, \n立即打开?";
                    }
                    new AlertDialog.Builder(WebViewActivity.this).setMessage(str2).setPositiveButton("打开", new a(intent)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create().show();
                }
            } catch (Exception unused2) {
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.activity.WebViewActivity$d */
    class C1943d implements AlertDialogC1818g.b {
        C1943d() {
        }

        @Override // io.dcloud.p038p.AlertDialogC1818g.b
        public void initCancelText(TextView textView) {
        }

        @Override // io.dcloud.p038p.AlertDialogC1818g.b
        public void initTextItem(int i, TextView textView, String str) {
        }

        @Override // io.dcloud.p038p.AlertDialogC1818g.b
        public boolean onDismiss(int i) {
            return false;
        }

        @Override // io.dcloud.p038p.AlertDialogC1818g.b
        public void onItemClick(int i) {
            if (i == 1) {
                if (WebViewActivity.this.f2603h != null) {
                    WebViewActivity.this.f2604i = true;
                    WebViewActivity.this.f2603h.reload();
                    return;
                }
                return;
            }
            if (i == 2) {
                WebViewActivity.this.m3029b();
            } else if (i == 3) {
                WebViewActivity.this.m3032d();
            } else {
                if (i != 4) {
                    return;
                }
                WebViewActivity.this.m3035e();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.activity.WebViewActivity$e */
    static class C1944e extends View {

        /* renamed from: a */
        int f2616a;

        /* renamed from: b */
        float f2617b;

        /* renamed from: c */
        int f2618c;

        /* renamed from: d */
        Paint f2619d;

        /* renamed from: e */
        int f2620e;

        /* renamed from: f */
        int f2621f;

        /* renamed from: g */
        int f2622g;

        /* renamed from: h */
        int f2623h;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.activity.WebViewActivity$e$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1944e c1944e = C1944e.this;
                int i = c1944e.f2622g - 5;
                c1944e.f2622g = i;
                if (i > 0) {
                    c1944e.postDelayed(this, 5L);
                } else {
                    ViewGroup viewGroup = (ViewGroup) c1944e.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(C1944e.this);
                    }
                }
                C1944e.this.invalidate();
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.activity.WebViewActivity$e$b */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1944e c1944e = C1944e.this;
                int i = c1944e.f2621f;
                int i2 = c1944e.f2620e;
                int i3 = 10;
                int i4 = (i - i2) / 10;
                if (i4 <= 10) {
                    i3 = 1;
                    if (i4 >= 1) {
                        i3 = i4;
                    }
                }
                int i5 = i2 + i3;
                c1944e.f2620e = i5;
                if (i > i5) {
                    c1944e.postDelayed(this, 5L);
                } else if (i >= c1944e.f2616a) {
                    c1944e.m3046a();
                }
                C1944e.this.invalidate();
            }
        }

        C1944e(Context context) {
            super(context);
            this.f2618c = 0;
            this.f2619d = new Paint();
            this.f2620e = 0;
            this.f2621f = 0;
            this.f2622g = 255;
            this.f2616a = context.getResources().getDisplayMetrics().widthPixels;
            this.f2617b = WebViewActivity.pxFromDp(2.0f, getResources().getDisplayMetrics());
        }

        /* renamed from: a */
        void m3046a() {
            postDelayed(new a(), 50L);
        }

        /* renamed from: b */
        public int m3048b() {
            return this.f2623h;
        }

        /* renamed from: c */
        public void m3049c() {
            this.f2622g = 255;
            this.f2620e = 0;
            this.f2621f = 0;
            this.f2623h = 0;
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.f2619d.setColor(Color.argb(this.f2622g, 0, Opcodes.IFEQ, 68));
            float f = this.f2618c;
            canvas.drawRect(0.0f, f, this.f2620e, f + this.f2617b, this.f2619d);
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            setMeasuredDimension(this.f2616a, this.f2618c + ((int) this.f2617b));
        }

        /* renamed from: a */
        void m3047a(int i) {
            this.f2623h = i;
            int i2 = (this.f2616a * i) / 100;
            if (this.f2620e >= this.f2621f) {
                postDelayed(new b(), 5L);
            }
            this.f2621f = i2;
        }
    }

    /* renamed from: h */
    private void m3041h() {
    }

    public static int pxFromDp(float f, DisplayMetrics displayMetrics) {
        return Math.round(TypedValue.applyDimension(1, f, displayMetrics));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        getIntent();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        if (view == this.f2596a) {
            if (m3025a()) {
                return;
            }
            finish();
        } else if (view == this.f2597b) {
            finish();
        } else if (view == this.f2599d) {
            m3030c();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        setContentView(C1271R.layout.dcloud_ad_activity_webview);
        m3037f();
        m3038g();
        if (TextUtils.isEmpty(this.f2605j)) {
            return;
        }
        this.f2603h.loadUrl(this.f2605j, this.f2609n);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            WebView webView = this.f2603h;
            if (webView != null) {
                if (webView.getParent() != null) {
                    ((ViewGroup) this.f2603h.getParent()).removeView(this.f2603h);
                }
                this.f2603h.clearHistory();
                this.f2603h.clearCache(true);
                this.f2603h.destroy();
            }
            this.f2603h = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 != i) {
            return super.onKeyDown(i, keyEvent);
        }
        boolean zM3025a = m3025a();
        return !zM3025a ? super.onKeyDown(i, keyEvent) : zM3025a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3029b() {
        ((ClipboardManager) getSystemService("clipboard")).setText(this.f2603h.getUrl());
        Toast.makeText(this, "拷贝到剪切板" + this.f2603h.getUrl(), 1).show();
    }

    /* renamed from: c */
    private void m3030c() throws JSONException {
        AlertDialogC1818g alertDialogC1818g = new AlertDialogC1818g(this);
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbsoluteConst.JSON_KEY_TITLE, "刷新");
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AbsoluteConst.JSON_KEY_TITLE, "复制链接");
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(AbsoluteConst.JSON_KEY_TITLE, "使用浏览器打开");
            jSONArray.put(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(AbsoluteConst.JSON_KEY_TITLE, "分享页面");
            jSONArray.put(jSONObject4);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        alertDialogC1818g.m2015a("取消");
        alertDialogC1818g.m2016a(jSONArray);
        alertDialogC1818g.m2014a(new C1943d());
        alertDialogC1818g.m2017a(true);
        alertDialogC1818g.m2021i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3032d() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(this.f2603h.getUrl()));
            startActivity(Intent.createChooser(intent, "打开网页"));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m3035e() {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
            intent.putExtra("android.intent.extra.SUBJECT", this.f2603h.getTitle());
            intent.putExtra("android.intent.extra.TEXT", this.f2603h.getUrl());
            intent.setFlags(268435456);
            startActivity(Intent.createChooser(intent, "分享"));
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    private void m3037f() {
        if (getIntent() != null) {
            if (getIntent().hasExtra("url")) {
                this.f2605j = getIntent().getStringExtra("url");
            }
            if (getIntent().hasExtra(WebviewActivity.isLocalHtmlParam)) {
                this.f2607l = getIntent().getBooleanExtra(WebviewActivity.isLocalHtmlParam, false);
            }
            if (getIntent().hasExtra(WebviewActivity.noPermissionAllowParam)) {
                this.f2608m = getIntent().getBooleanExtra(WebviewActivity.noPermissionAllowParam, false);
            }
        }
        this.f2606k.add("weixin");
        this.f2606k.add("alipay");
        this.f2606k.add("alipays");
        this.f2606k.add("alipayqr");
    }

    /* renamed from: g */
    private void m3038g() {
        Typeface typefaceCreateFromAsset;
        this.f2596a = (TextView) findViewById(C1271R.id.back);
        this.f2597b = (TextView) findViewById(C1271R.id.close);
        this.f2598c = (TextView) findViewById(C1271R.id.title);
        this.f2600e = (TextView) findViewById(C1271R.id.refresh);
        this.f2599d = (TextView) findViewById(C1271R.id.menu);
        this.f2602g = (FrameLayout) findViewById(C1271R.id.content);
        C1944e c1944e = new C1944e(this);
        this.f2601f = c1944e;
        if (this.f2607l) {
            c1944e.setVisibility(8);
            this.f2599d.setVisibility(4);
        }
        WebView webView = (WebView) findViewById(C1271R.id.webview);
        this.f2603h = webView;
        m3024a(webView);
        int iPxFromDp = pxFromDp(23.0f, getResources().getDisplayMetrics());
        try {
            typefaceCreateFromAsset = Typeface.createFromAsset(getAssets(), "dcloud_uni_ad/dcloud_iconfont.ttf");
        } catch (Exception unused) {
            typefaceCreateFromAsset = Typeface.createFromAsset(getAssets(), "fonts/dcloud_iconfont.ttf");
        }
        this.f2596a.setText("\ue601");
        this.f2596a.setTypeface(typefaceCreateFromAsset);
        float f = iPxFromDp;
        this.f2596a.getPaint().setTextSize(f);
        this.f2597b.setText("\ue650");
        this.f2597b.setTypeface(typefaceCreateFromAsset);
        this.f2597b.getPaint().setTextSize(f);
        this.f2597b.setVisibility(4);
        this.f2600e.setText("\ue606");
        this.f2600e.setTypeface(typefaceCreateFromAsset);
        this.f2600e.getPaint().setTextSize(f);
        this.f2599d.setText("\ue606");
        this.f2599d.setTypeface(typefaceCreateFromAsset);
        this.f2599d.getPaint().setTextSize(f);
        this.f2596a.setOnClickListener(this);
        this.f2597b.setOnClickListener(this);
        this.f2599d.setOnClickListener(this);
    }

    /* renamed from: a */
    private void m3024a(WebView webView) {
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            settings.setDomStorageEnabled(true);
            Class[] clsArr = {Boolean.TYPE};
            Object[] objArr = {Boolean.TRUE};
            settings.setAllowFileAccess(false);
            ReflectUtil.invokeMethod(settings, AbstractC1903t4.m2721c("e218SWRkZ39OYWRtSWtrbXt7"), clsArr, objArr);
            settings.setSavePassword(false);
            settings.setJavaScriptEnabled(true);
            webView.setFocusable(true);
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibilityTraversal");
            webView.removeJavascriptInterface("accessibility");
            webView.setWebChromeClient(new C1941b());
            webView.setWebViewClient(new C1942c());
        }
        m3041h();
    }

    /* renamed from: a */
    private boolean m3025a() {
        WebView webView = this.f2603h;
        if (webView == null) {
            return false;
        }
        if (webView.canGoBack()) {
            this.f2604i = true;
            this.f2603h.goBack();
            this.f2598c.setText(this.f2603h.getTitle());
            return true;
        }
        if (this.f2603h.canGoBack()) {
            return false;
        }
        finish();
        return true;
    }

    /* renamed from: a */
    public Object m3045a(Object obj, String str, Class[] clsArr, Object... objArr) {
        if (obj == null) {
            return null;
        }
        try {
            Method method = obj.getClass().getMethod(str, clsArr);
            method.setAccessible(true);
            if (objArr.length == 0) {
                objArr = null;
            }
            return method.invoke(obj, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
