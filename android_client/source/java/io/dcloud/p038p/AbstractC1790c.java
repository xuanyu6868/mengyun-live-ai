package io.dcloud.p038p;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;
import io.dcloud.sdk.activity.WebViewActivity;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.net.URISyntaxException;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.c */
/* loaded from: classes2.dex */
public abstract class AbstractC1790c {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.c$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f1665a;

        /* renamed from: b */
        final /* synthetic */ String f1666b;

        a(Context context, String str) {
            this.f1665a = context;
            this.f1666b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.f1665a, this.f1666b, 0).show();
        }
    }

    /* renamed from: a */
    public static boolean m1774a(Context context, String str) {
        if (str == null) {
            return false;
        }
        if (str.equals(context.getPackageName())) {
            return true;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 256) != null;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static void m1775b(Context context, String str) {
        MainHandlerUtil.getMainHandler().post(new a(context, str));
    }

    /* renamed from: c */
    public static void m1776c(Context context, String str) {
        try {
            Intent intent = new Intent();
            if (!Build.BRAND.equalsIgnoreCase("vivo") && m1774a(context, "com.android.browser")) {
                intent.setPackage("com.android.browser");
            }
            intent.setData(Uri.parse(str));
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            Log.e("ADUtils", "openBrowser exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public static boolean m1777d(Context context, String str) throws URISyntaxException {
        try {
            Intent uri = Intent.parseUri(str, 1);
            uri.setSelector(null);
            uri.setComponent(null);
            uri.addCategory("android.intent.category.BROWSABLE");
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(uri, 65536);
            if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
                return false;
            }
            uri.setFlags(268435456);
            context.startActivity(uri);
            return true;
        } catch (Exception e) {
            Log.e("ADUtils", "openDeepLink exception: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: e */
    public static void m1778e(Context context, String str) {
        try {
            Intent intent = new Intent();
            int i = WebViewActivity.f2595o;
            intent.setClass(context, WebViewActivity.class);
            intent.putExtra("url", str);
            intent.setData(Uri.parse(str));
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            Log.e("ADUtils", "openUrl exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    public static PackageInfo m1779f(Context context, String str) {
        return context.getPackageManager().getPackageArchiveInfo(str, 1);
    }

    /* renamed from: a */
    public static void m1773a(Context context) {
        m1775b(context, "已开始下载，完成后自动打开安装界面");
    }
}
