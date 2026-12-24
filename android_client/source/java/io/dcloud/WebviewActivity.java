package io.dcloud;

import android.R;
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
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.ClipboardManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.webkit.internal.AssetHelper;
import com.alibaba.fastjson.asm.Opcodes;
import com.dcloud.android.widget.toast.ToastCompat;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.ILoadCallBack;
import io.dcloud.common.adapter.p028ui.webview.WebViewFactory;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.DownloadUtil;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.DialogUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.LoadAppUtils;
import io.dcloud.common.util.NotificationUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a;
import io.dcloud.p038p.AbstractC1813f1;
import io.src.dcloud.adapter.DCloudBaseActivity;
import java.io.File;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class WebviewActivity extends DCloudBaseActivity implements View.OnClickListener {
    public static final String isLocalHtmlParam = "isLocalHtml";
    public static final String noPermissionAllowParam = "isNoPermissionAllowParam";

    /* renamed from: a */
    private TextView f414a;

    /* renamed from: b */
    private TextView f415b;

    /* renamed from: c */
    private TextView f416c;

    /* renamed from: d */
    private TextView f417d;

    /* renamed from: e */
    private TextView f418e;

    /* renamed from: f */
    private C1266e f419f;

    /* renamed from: g */
    private FrameLayout f420g;

    /* renamed from: h */
    private WebView f421h;

    /* renamed from: i */
    private boolean f422i;

    /* renamed from: j */
    private String f423j = null;
    public ArrayList<String> mAppStreamSchemeWhiteDefaultList = new ArrayList<>();

    /* renamed from: k */
    private boolean f424k = false;

    /* renamed from: l */
    private boolean f425l = false;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.WebviewActivity$a */
    class C1262a extends WebChromeClient {
        C1262a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            super.onGeolocationPermissionsShowPrompt(str, callback);
            if (WebviewActivity.this.f425l) {
                callback.invoke(str, false, false);
            } else {
                callback.invoke(str, true, false);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            if (WebviewActivity.this.f424k) {
                return;
            }
            if (WebviewActivity.this.f419f.getParent() == null) {
                WebviewActivity.this.f420g.addView(WebviewActivity.this.f419f);
                WebviewActivity.this.f419f.m859c();
            } else if (WebviewActivity.this.f422i) {
                WebviewActivity.this.f422i = false;
                WebviewActivity.this.f419f.m859c();
            }
            WebviewActivity.this.f419f.setVisibility(0);
            if (WebviewActivity.this.f419f.m858b() <= i) {
                WebviewActivity.this.f419f.m857a(i);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (WebviewActivity.this.f416c == null || TextUtils.isEmpty(str) || str.startsWith("http") || str.startsWith("https")) {
                return;
            }
            WebviewActivity.this.f416c.setText(str);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.WebviewActivity$b */
    class C1263b extends WebViewClient {

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.WebviewActivity$b$a */
        class a implements View.OnClickListener {

            /* renamed from: a */
            final /* synthetic */ Intent f428a;

            a(Intent intent) {
                this.f428a = intent;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WebviewActivity.this.startActivity(this.f428a);
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.WebviewActivity$b$b */
        class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            final /* synthetic */ AlertDialog f430a;

            /* renamed from: b */
            final /* synthetic */ SslError f431b;

            /* renamed from: c */
            final /* synthetic */ SslErrorHandler f432c;

            b(AlertDialog alertDialog, SslError sslError, SslErrorHandler sslErrorHandler) {
                this.f430a = alertDialog;
                this.f431b = sslError;
                this.f432c = sslErrorHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i == -2) {
                    this.f430a.cancel();
                    this.f430a.dismiss();
                } else if (i == -3) {
                    this.f431b.getCertificate().getIssuedBy();
                } else if (i == -1) {
                    WebViewFactory.setSslHandlerState(this.f432c, 1);
                    this.f430a.dismiss();
                }
            }
        }

        C1263b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            WebviewActivity.this.f415b.setVisibility(webView.canGoBack() ? 0 : 4);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (sslErrorHandler != null) {
                String str = BaseInfo.untrustedca;
                if (PdrUtil.isEquals(str, "refuse")) {
                    sslErrorHandler.cancel();
                    return;
                }
                if (!PdrUtil.isEquals(str, "warning")) {
                    WebViewFactory.setSslHandlerState(sslErrorHandler, 1);
                    return;
                }
                AlertDialog alertDialogCreate = new AlertDialog.Builder(webView.getContext()).create();
                alertDialogCreate.setIcon(R.drawable.ic_secure);
                alertDialogCreate.setTitle(WebviewActivity.this.getString(C1271R.string.dcloud_common_safety_warning));
                alertDialogCreate.setCanceledOnTouchOutside(false);
                String url = sslError.getUrl();
                String string = WebviewActivity.this.getString(C1271R.string.dcloud_common_certificate_continue);
                if (!TextUtils.isEmpty(url)) {
                    string = url + "\n" + string;
                }
                alertDialogCreate.setMessage(string);
                b bVar = new b(alertDialogCreate, sslError, sslErrorHandler);
                alertDialogCreate.setButton(-2, WebviewActivity.this.getString(R.string.cancel), bVar);
                alertDialogCreate.setButton(-1, WebviewActivity.this.getString(R.string.ok), bVar);
                alertDialogCreate.show();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) throws URISyntaxException {
            Intent intent;
            String lowerCase = !TextUtils.isEmpty(str) ? str.toLowerCase(Locale.ENGLISH) : "";
            if (TextUtils.isEmpty(lowerCase) || str.startsWith("streamapp://") || lowerCase.startsWith(DeviceInfo.HTTP_PROTOCOL) || lowerCase.startsWith(DeviceInfo.HTTPS_PROTOCOL) || lowerCase.contains("streamapp://")) {
                webView.loadUrl(str);
                WebviewActivity.this.f422i = true;
                return true;
            }
            if (!TextUtils.isEmpty(lowerCase)) {
                ArrayList<String> arrayList = WebviewActivity.this.mAppStreamSchemeWhiteDefaultList;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    String str2 = arrayList.get(i);
                    i++;
                    if (lowerCase.startsWith(str2 + ":")) {
                        try {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                            if (BaseInfo.isDefense) {
                                intent2.setSelector(null);
                                intent2.setComponent(null);
                                intent2.addCategory("android.intent.category.BROWSABLE");
                            }
                            WebviewActivity.this.startActivity(intent2);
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
                PackageManager packageManager = WebviewActivity.this.getPackageManager();
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
                    String str3 = WebviewActivity.this.getString(C1271R.string.dcloud_common_soon_open) + "\"Android system\"" + WebviewActivity.this.getString(C1271R.string.dcloud_common_app_open_now);
                    CharSequence charSequenceLoadLabel = 1 == listQueryIntentActivities.size() ? listQueryIntentActivities.get(0).loadLabel(packageManager) : "";
                    if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                        str3 = WebviewActivity.this.getString(C1271R.string.dcloud_common_soon_open) + JSUtil.QUOTE + ((Object) charSequenceLoadLabel) + JSUtil.QUOTE + WebviewActivity.this.getString(C1271R.string.dcloud_common_app_open_now);
                    }
                    WebviewActivity webviewActivity = WebviewActivity.this;
                    DialogUtil.showAlertDialog(webviewActivity.that, str3, webviewActivity.getString(C1271R.string.dcloud_common_open), WebviewActivity.this.getString(C1271R.string.dcloud_common_cancel), new a(intent), null, null, null, false, 1, 0, (int) (WebviewActivity.this.getResources().getDisplayMetrics().widthPixels * 0.9d));
                }
            } catch (Exception unused2) {
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.WebviewActivity$c */
    class C1264c implements DownloadListener {

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.WebviewActivity$c$a */
        class a implements View.OnClickListener {

            /* renamed from: a */
            final /* synthetic */ String f435a;

            /* renamed from: b */
            final /* synthetic */ String f436b;

            /* renamed from: c */
            final /* synthetic */ String f437c;

            /* renamed from: d */
            final /* synthetic */ String f438d;

            /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
            /* renamed from: io.dcloud.WebviewActivity$c$a$a, reason: collision with other inner class name */
            class C2698a implements ILoadCallBack {
                C2698a() {
                }

                @Override // io.dcloud.common.DHInterface.ILoadCallBack
                public Object onCallBack(int i, Context context, Object obj) {
                    if (obj == null && i == -1 && context == null) {
                        Intent intent = new Intent();
                        a aVar = a.this;
                        WebviewActivity webviewActivity = WebviewActivity.this;
                        NotificationUtil.showNotification(webviewActivity.that, aVar.f438d, webviewActivity.getString(C1271R.string.dcloud_common_download_failed), intent, -1, -1, intent.hashCode(), true);
                        return null;
                    }
                    String strValueOf = String.valueOf(obj);
                    String mimeType = PdrUtil.getMimeType(strValueOf);
                    if (strValueOf.startsWith(DeviceInfo.FILE_PROTOCOL)) {
                        strValueOf = strValueOf.substring(7);
                    }
                    if (strValueOf.startsWith("content://")) {
                        strValueOf = PlatformUtil.getFilePathFromContentUri(Uri.parse(strValueOf), WebviewActivity.this.that.getContentResolver());
                        mimeType = PdrUtil.getMimeType(strValueOf);
                    }
                    Intent dataAndTypeIntent = LoadAppUtils.getDataAndTypeIntent(context, strValueOf, mimeType);
                    a aVar2 = a.this;
                    WebviewActivity webviewActivity2 = WebviewActivity.this;
                    NotificationUtil.showNotification(webviewActivity2.that, aVar2.f438d, webviewActivity2.getString(C1271R.string.dcloud_common_download_complete), dataAndTypeIntent, PdrR.DRAWABLE_DCLOUD_WEBVIEW_DOWNLOAD_PIN_AROUND, PdrR.DRAWABLE_DCLOUD_WEBVIEW_DOWNLOAD_PIN, 1, true);
                    return null;
                }
            }

            a(String str, String str2, String str3, String str4) {
                this.f435a = str;
                this.f436b = str2;
                this.f437c = str3;
                this.f438d = str4;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DownloadUtil.getInstance(WebviewActivity.this.that).startRequest(WebviewActivity.this.that, this.f435a, this.f436b, this.f437c, this.f438d, new C2698a());
            }
        }

        C1264c() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            try {
                try {
                    if (DeviceInfo.sDeviceSdkVer <= 8) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse(str));
                        WebviewActivity.this.startActivity(intent);
                        return;
                    }
                    String str5 = Environment.getExternalStorageDirectory().getPath() + File.separator + Environment.DIRECTORY_DOWNLOADS;
                    String downloadFilename = PdrUtil.getDownloadFilename(str3, str4, str);
                    String str6 = WebviewActivity.this.getString(C1271R.string.dcloud_common_download_do_file) + downloadFilename;
                    if (0 < j) {
                        str6 = str6 + "【" + new BigDecimal(j).divide(new BigDecimal(1048576L), 2, 4).floatValue() + "MB】";
                    }
                    WebviewActivity webviewActivity = WebviewActivity.this;
                    DialogUtil.showAlertDialog(webviewActivity.that, str6, webviewActivity.getString(C1271R.string.dcloud_common_download), WebviewActivity.this.getString(C1271R.string.dcloud_common_cancel), new a(str, str4, str5, downloadFilename), null, null, null, false, 0, 80, (int) (WebviewActivity.this.getResources().getDisplayMetrics().widthPixels * 0.9d));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setData(Uri.parse(str));
                WebviewActivity.this.startActivity(intent2);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.WebviewActivity$d */
    class C1265d implements AlertDialogC1617a.b {
        C1265d() {
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public void initCancelText(TextView textView) {
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public void initTextItem(int i, TextView textView, String str) {
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public boolean onDismiss(int i) {
            return false;
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public void onItemClick(int i) {
            if (i == 1) {
                if (WebviewActivity.this.f421h != null) {
                    WebviewActivity.this.f422i = true;
                    WebviewActivity.this.f421h.reload();
                    return;
                }
                return;
            }
            if (i == 2) {
                WebviewActivity.this.m846h();
            } else if (i == 3) {
                WebviewActivity.this.m849j();
            } else {
                if (i != 4) {
                    return;
                }
                WebviewActivity.this.m851k();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.WebviewActivity$e */
    static class C1266e extends View {

        /* renamed from: a */
        int f442a;

        /* renamed from: b */
        float f443b;

        /* renamed from: c */
        int f444c;

        /* renamed from: d */
        Paint f445d;

        /* renamed from: e */
        int f446e;

        /* renamed from: f */
        int f447f;

        /* renamed from: g */
        int f448g;

        /* renamed from: h */
        int f449h;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.WebviewActivity$e$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1266e c1266e = C1266e.this;
                int i = c1266e.f448g - 5;
                c1266e.f448g = i;
                if (i > 0) {
                    c1266e.postDelayed(this, 5L);
                } else {
                    ViewGroup viewGroup = (ViewGroup) c1266e.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(C1266e.this);
                    }
                }
                C1266e.this.invalidate();
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.WebviewActivity$e$b */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1266e c1266e = C1266e.this;
                int i = c1266e.f447f;
                int i2 = c1266e.f446e;
                int i3 = 10;
                int i4 = (i - i2) / 10;
                if (i4 <= 10) {
                    i3 = 1;
                    if (i4 >= 1) {
                        i3 = i4;
                    }
                }
                int i5 = i2 + i3;
                c1266e.f446e = i5;
                if (i > i5) {
                    c1266e.postDelayed(this, 5L);
                } else if (i >= c1266e.f442a) {
                    c1266e.m856a();
                }
                C1266e.this.invalidate();
            }
        }

        C1266e(Context context) {
            super(context);
            this.f444c = 0;
            this.f445d = new Paint();
            this.f446e = 0;
            this.f447f = 0;
            this.f448g = 255;
            this.f442a = context.getResources().getDisplayMetrics().widthPixels;
            this.f443b = PdrUtil.pxFromDp(2.0f, getResources().getDisplayMetrics());
        }

        /* renamed from: a */
        void m856a() {
            postDelayed(new a(), 50L);
        }

        /* renamed from: b */
        public int m858b() {
            return this.f449h;
        }

        /* renamed from: c */
        public void m859c() {
            this.f448g = 255;
            this.f446e = 0;
            this.f447f = 0;
            this.f449h = 0;
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            this.f445d.setColor(Color.argb(this.f448g, 0, Opcodes.IFEQ, 68));
            float f = this.f444c;
            canvas.drawRect(0.0f, f, this.f446e, f + this.f443b, this.f445d);
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            setMeasuredDimension(this.f442a, this.f444c + ((int) this.f443b));
        }

        /* renamed from: a */
        void m857a(int i) {
            this.f449h = i;
            int i2 = (this.f442a * i) / 100;
            if (this.f446e >= this.f447f) {
                postDelayed(new b(), 5L);
            }
            this.f447f = i2;
        }
    }

    /* renamed from: l */
    private void m853l() {
        if (getIntent() != null) {
            if (getIntent().hasExtra("url")) {
                this.f423j = getIntent().getStringExtra("url");
            }
            if (getIntent().hasExtra(isLocalHtmlParam)) {
                this.f424k = getIntent().getBooleanExtra(isLocalHtmlParam, false);
            }
            if (getIntent().hasExtra(noPermissionAllowParam)) {
                this.f425l = getIntent().getBooleanExtra(noPermissionAllowParam, false);
            }
        }
        this.mAppStreamSchemeWhiteDefaultList.add("weixin");
        this.mAppStreamSchemeWhiteDefaultList.add("alipay");
        this.mAppStreamSchemeWhiteDefaultList.add("alipays");
        this.mAppStreamSchemeWhiteDefaultList.add("alipayqr");
    }

    /* renamed from: m */
    private void m854m() {
        findViewById(C1271R.id.status_bar_view).setLayoutParams(new LinearLayout.LayoutParams(-1, DeviceInfo.getStatusHeight(this)));
        this.f414a = (TextView) findViewById(PdrR.WEBVIEW_ACTIVITY_LAYOUT_BACK);
        this.f415b = (TextView) findViewById(PdrR.WEBVIEW_ACTIVITY_LAYOUT_CLOSE);
        this.f416c = (TextView) findViewById(PdrR.WEBVIEW_ACTIVITY_LAYOUT_TITLE);
        this.f418e = (TextView) findViewById(PdrR.WEBVIEW_ACTIVITY_LAYOUT_REFRESH);
        this.f417d = (TextView) findViewById(PdrR.WEBVIEW_ACTIVITY_LAYOUT_MENU);
        this.f420g = (FrameLayout) findViewById(PdrR.WEBVIEW_ACTIVITY_LAYOUT_CONTENT);
        C1266e c1266e = new C1266e(this.that);
        this.f419f = c1266e;
        if (this.f424k) {
            c1266e.setVisibility(8);
            this.f417d.setVisibility(4);
        }
        WebView webView = (WebView) findViewById(PdrR.WEBVIEW_ACTIVITY_LAYOUT_WEBVIEW);
        this.f421h = webView;
        m835a(webView);
        int iPxFromDp = PdrUtil.pxFromDp(23.0f, getResources().getDisplayMetrics());
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(getAssets(), "fonts/dcloud_iconfont.ttf");
        this.f414a.setText("\ue601");
        this.f414a.setTypeface(typefaceCreateFromAsset);
        float f = iPxFromDp;
        this.f414a.getPaint().setTextSize(f);
        this.f415b.setText("\ue650");
        this.f415b.setTypeface(typefaceCreateFromAsset);
        this.f415b.getPaint().setTextSize(f);
        this.f415b.setVisibility(4);
        this.f418e.setText("\ue606");
        this.f418e.setTypeface(typefaceCreateFromAsset);
        this.f418e.getPaint().setTextSize(f);
        this.f417d.setText("\ue606");
        this.f417d.setTypeface(typefaceCreateFromAsset);
        this.f417d.getPaint().setTextSize(f);
        this.f414a.setOnClickListener(this);
        this.f415b.setOnClickListener(this);
        this.f417d.setOnClickListener(this);
    }

    /* renamed from: n */
    private void m855n() {
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        Intent intent = getIntent();
        if (intent == null || !"POP".equals(intent.getStringExtra("ANIM"))) {
            overridePendingTransition(0, PdrR.ANIM_DCLOUD_SLIDE_OUT_TO_RIGHT);
        } else {
            overridePendingTransition(0, C1271R.anim.dcloud_pop_out);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, NumberFormatException {
        if (view == this.f414a) {
            if (m843g()) {
                return;
            }
            finish();
        } else if (view == this.f415b) {
            finish();
        } else if (view == this.f417d) {
            m848i();
        }
    }

    @Override // io.src.dcloud.adapter.DCloudBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        setImmersive(this);
        super.onCreate(bundle);
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        setContentView(PdrR.WEBVIEW_ACTIVITY_LAYOUT);
        m853l();
        m854m();
        if (!TextUtils.isEmpty(this.f423j)) {
            this.f421h.loadUrl(this.f423j);
        }
        if (i < 36 || AndroidResources.sAppTargetSdkVersion < 36) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(C1271R.id.webview), new OnApplyWindowInsetsListener() { // from class: io.dcloud.WebviewActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return WebviewActivity.m834a(view, windowInsetsCompat);
            }
        });
    }

    @Override // io.src.dcloud.adapter.DCloudBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        try {
            WebView webView = this.f421h;
            if (webView != null) {
                if (webView.getParent() != null) {
                    ((ViewGroup) this.f421h.getParent()).removeView(this.f421h);
                }
                this.f421h.clearHistory();
                this.f421h.clearCache(true);
                this.f421h.destroy();
            }
            this.f421h = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 != i) {
            return super.onKeyDown(i, keyEvent);
        }
        boolean zM843g = m843g();
        return !zM843g ? super.onKeyDown(i, keyEvent) : zM843g;
    }

    public void setImmersive(Activity activity) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        int i;
        if (activity != null) {
            int i2 = Build.VERSION.SDK_INT;
            Window window = activity.getWindow();
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility() | 1280;
            window.setStatusBarColor(0);
            if (i2 >= 23) {
                try {
                    Class<?> cls = Class.forName("android.view.View");
                    i = cls.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(cls);
                } catch (Exception e) {
                    e.printStackTrace();
                    i = 8192;
                }
                systemUiVisibility |= i;
            }
            window.getDecorView().setSystemUiVisibility(systemUiVisibility);
        }
    }

    /* renamed from: g */
    private boolean m843g() {
        WebView webView = this.f421h;
        if (webView == null) {
            return false;
        }
        if (webView.canGoBack()) {
            this.f422i = true;
            this.f421h.goBack();
            this.f416c.setText(this.f421h.getTitle());
            return true;
        }
        if (this.f421h.canGoBack()) {
            return false;
        }
        finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m846h() {
        ((ClipboardManager) getSystemService("clipboard")).setText(this.f421h.getUrl());
        ToastCompat.makeText((Context) this.that, (CharSequence) (getString(C1271R.string.dcloud_common_copy_clipboard) + this.f421h.getUrl()), 1).show();
    }

    /* renamed from: i */
    private void m848i() throws JSONException, NumberFormatException {
        setTheme(PdrR.WEBVIEW_ACTIVITY_LAYOUT_ACTS_STYLE_ActionSheetStyleIOS7);
        AlertDialogC1617a alertDialogC1617a = new AlertDialogC1617a(this.that);
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbsoluteConst.JSON_KEY_TITLE, getString(C1271R.string.dcloud_common_refresh));
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AbsoluteConst.JSON_KEY_TITLE, getString(C1271R.string.dcloud_common_copy_link));
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(AbsoluteConst.JSON_KEY_TITLE, getString(C1271R.string.dcloud_common_open_browser));
            jSONArray.put(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(AbsoluteConst.JSON_KEY_TITLE, getString(C1271R.string.dcloud_common_share_page));
            jSONArray.put(jSONObject4);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        alertDialogC1617a.m1533b(getString(C1271R.string.dcloud_common_cancel));
        alertDialogC1617a.m1529a(jSONArray);
        alertDialogC1617a.m1527a(new C1265d());
        alertDialogC1617a.m1530a(true);
        alertDialogC1617a.m1539j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m849j() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(this.f421h.getUrl()));
            startActivity(Intent.createChooser(intent, getString(C1271R.string.dcloud_common_open_web)));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m851k() {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
            intent.putExtra("android.intent.extra.SUBJECT", this.f421h.getTitle());
            intent.putExtra("android.intent.extra.TEXT", this.f421h.getUrl());
            intent.setFlags(268435456);
            startActivity(Intent.createChooser(intent, getString(C1271R.string.dcloud_common_share)));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ WindowInsetsCompat m834a(View view, WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                Insets insets = windowInsetsCompat.getInsets(WindowInsets.Type.navigationBars());
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = insets.bottom;
                marginLayoutParams.topMargin = insets.top;
                marginLayoutParams.leftMargin = insets.left;
                marginLayoutParams.rightMargin = insets.right;
            }
        }
        return WindowInsetsCompat.CONSUMED;
    }

    /* renamed from: a */
    private void m835a(WebView webView) {
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            settings.setDomStorageEnabled(true);
            Class[] clsArr = {Boolean.TYPE};
            Object[] objArr = {Boolean.TRUE};
            settings.setAllowFileAccess(false);
            PlatformUtil.invokeMethod(settings, AbstractC1813f1.m1988a("f2l4TWBgY3tKZWBpTW9vaX9/KjZhM2Q4OGZhLTRiYTAtNDc5Zi05NDIyLWU1YWFiZTE1ODk3Yjc2", true, 12), clsArr, objArr);
            settings.setSavePassword(false);
            WebViewFactory.openJSEnabled(settings, null);
            webView.setFocusable(true);
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibilityTraversal");
            webView.removeJavascriptInterface("accessibility");
            webView.setWebChromeClient(new C1262a());
            webView.setWebViewClient(new C1263b());
        }
        m855n();
        if (webView == null) {
            return;
        }
        webView.setDownloadListener(new C1264c());
    }
}
