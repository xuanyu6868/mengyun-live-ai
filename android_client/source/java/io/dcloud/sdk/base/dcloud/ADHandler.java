package io.dcloud.sdk.base.dcloud;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.dcloud.android.widget.dialog.DCloudAlertDialog;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.feature.uniapp.adapter.AbsURIAdapter;
import io.dcloud.p038p.AbstractC1790c;
import io.dcloud.p038p.AbstractC1798d0;
import io.dcloud.p038p.AbstractC1811f;
import io.dcloud.p038p.AbstractC1856m;
import io.dcloud.p038p.AbstractC1860m3;
import io.dcloud.p038p.AbstractC1873o4;
import io.dcloud.p038p.AbstractC1917w0;
import io.dcloud.p038p.C1778a1;
import io.dcloud.p038p.C1893s0;
import io.dcloud.p038p.C1933y4;
import io.dcloud.p038p.InterfaceC1900t1;
import io.dcloud.p038p.RunnableC1935z0;
import io.dcloud.sdk.core.util.ReflectUtil;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public abstract class ADHandler {

    /* renamed from: a */
    private static LinkedList f2626a;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static class InstallReceiver extends BroadcastReceiver {

        /* renamed from: a */
        C1949e f2627a;

        /* renamed from: b */
        String f2628b;

        public InstallReceiver(C1949e c1949e, String str) {
            this.f2627a = c1949e;
            this.f2628b = str;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (this.f2628b.equals(intent.getData().getSchemeSpecificPart())) {
                String strOptString = this.f2627a.m3077b().optString("tid");
                String strM3052a = ADHandler.m3052a(context, "adid");
                C1949e c1949e = this.f2627a;
                ADHandler.m3067b(31, context, strOptString, strM3052a, c1949e, c1949e.f2647h);
                context.unregisterReceiver(this);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$a */
    class RunnableC1945a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1952h f2629a;

        RunnableC1945a(InterfaceC1952h interfaceC1952h) {
            this.f2629a = interfaceC1952h;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2629a.execute();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$b */
    class RunnableC1946b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C1949e f2630a;

        /* renamed from: b */
        final /* synthetic */ Context f2631b;

        /* renamed from: c */
        final /* synthetic */ String f2632c;

        /* renamed from: d */
        final /* synthetic */ String f2633d;

        RunnableC1946b(C1949e c1949e, Context context, String str, String str2) {
            this.f2630a = c1949e;
            this.f2631b = context;
            this.f2632c = str;
            this.f2633d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectM3078c = this.f2630a.m3078c();
            if (jSONObjectM3078c != null && jSONObjectM3078c.has("ua")) {
                jSONObjectM3078c.optString("ua");
            }
            ADHandler.m3067b(50, this.f2631b, this.f2632c, this.f2633d, this.f2630a, C1893s0.m2671d().m2676b().getAppId());
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$c */
    class C1947c implements InterfaceC1950f {

        /* renamed from: a */
        final /* synthetic */ C1949e f2634a;

        /* renamed from: b */
        final /* synthetic */ Context f2635b;

        C1947c(C1949e c1949e, Context context) {
            this.f2634a = c1949e;
            this.f2635b = context;
        }

        @Override // io.dcloud.sdk.base.dcloud.ADHandler.InterfaceC1950f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void operate(File file) throws IOException {
            ADHandler.f2626a.add(file);
            ADHandler.m3069b(this.f2635b, file, this.f2634a);
        }

        @Override // io.dcloud.sdk.base.dcloud.ADHandler.InterfaceC1950f
        public boolean find() {
            return this.f2634a.m3076a();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$d */
    class C1948d implements InterfaceC1952h {

        /* renamed from: a */
        final /* synthetic */ JSONObject f2636a;

        /* renamed from: b */
        final /* synthetic */ String f2637b;

        /* renamed from: c */
        final /* synthetic */ String f2638c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC1951g f2639d;

        C1948d(JSONObject jSONObject, String str, String str2, InterfaceC1951g interfaceC1951g) {
            this.f2636a = jSONObject;
            this.f2637b = str;
            this.f2638c = str2;
            this.f2639d = interfaceC1951g;
        }

        @Override // io.dcloud.sdk.base.dcloud.ADHandler.InterfaceC1952h
        public void execute() throws IOException {
            HashMap map;
            byte[] bArrM2463a = null;
            if (this.f2636a.has("ua") && this.f2636a.optString("ua").equalsIgnoreCase("webview")) {
                map = new HashMap();
                map.put(IWebview.USER_AGENT, ADHandler.m3053a("ua-webview"));
            } else {
                map = null;
            }
            try {
                bArrM2463a = AbstractC1860m3.m2463a(this.f2637b, map, true);
            } catch (Exception unused) {
            }
            StringBuilder sb = new StringBuilder("download file is nulll");
            sb.append(bArrM2463a == null);
            sb.append("src=");
            sb.append(this.f2637b);
            ADHandler.m3064a("adh", sb.toString());
            if (bArrM2463a == null) {
                this.f2639d.mo2785b();
            } else {
                AbstractC1917w0.m2804a(bArrM2463a, 0, this.f2638c);
                this.f2639d.mo2784a();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$e */
    public static class C1949e {

        /* renamed from: a */
        MotionEvent f2640a;

        /* renamed from: b */
        MotionEvent f2641b;

        /* renamed from: c */
        String f2642c;

        /* renamed from: d */
        JSONObject f2643d;

        /* renamed from: e */
        public Object f2644e;

        /* renamed from: f */
        String f2645f;

        /* renamed from: g */
        String f2646g;

        /* renamed from: h */
        String f2647h;

        /* renamed from: k */
        String f2650k;

        /* renamed from: i */
        int f2648i = 0;

        /* renamed from: j */
        int f2649j = 0;

        /* renamed from: l */
        public String f2651l = "";

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$e$a */
        class a extends BroadcastReceiver {

            /* renamed from: a */
            final /* synthetic */ InterfaceC1900t1 f2652a;

            a(InterfaceC1900t1 interfaceC1900t1) {
                this.f2652a = interfaceC1900t1;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    long longExtra = intent.getLongExtra("end", 0L) - intent.getLongExtra("begin", 0L);
                    ADHandler.m3064a("ADReceive", "useTime=" + longExtra);
                    if (longExtra <= 3000) {
                        this.f2652a.onReceiver(null);
                    }
                    ADHandler.m3064a("ADReceive", "unregisterReceiver");
                    context.unregisterReceiver(this);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$e$b */
        class b implements RunnableC1935z0.a {

            /* renamed from: a */
            final /* synthetic */ Context f2654a;

            /* renamed from: b */
            final /* synthetic */ String f2655b;

            /* renamed from: c */
            final /* synthetic */ String f2656c;

            /* renamed from: d */
            final /* synthetic */ String f2657d;

            b(Context context, String str, String str2, String str3) {
                this.f2654a = context;
                this.f2655b = str;
                this.f2656c = str2;
                this.f2657d = str3;
            }

            @Override // io.dcloud.p038p.RunnableC1935z0.a
            /* renamed from: a */
            public void mo3000a(RunnableC1935z0 runnableC1935z0) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                Context context = this.f2654a;
                String str = this.f2655b;
                String str2 = this.f2656c;
                C1949e c1949e = C1949e.this;
                ADHandler.m3067b(30, context, str, str2, c1949e, c1949e.f2647h);
                PackageInfo packageInfoM1779f = AbstractC1790c.m1779f(this.f2654a, this.f2657d);
                if (packageInfoM1779f != null) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addDataScheme("package");
                    this.f2654a.registerReceiver(new InstallReceiver(C1949e.this, packageInfoM1779f.packageName), intentFilter);
                }
                try {
                    Class.forName("io.dcloud.feature.pack.FileUtils").getDeclaredMethod("addFileToSystem", Context.class, String.class, String.class).invoke(null, this.f2654a, this.f2654a.getPackageName() + ".dc.fileprovider", this.f2657d);
                } catch (Exception unused) {
                }
            }

            @Override // io.dcloud.p038p.RunnableC1935z0.a
            /* renamed from: b */
            public void mo3001b(RunnableC1935z0 runnableC1935z0) {
                Context context = this.f2654a;
                String str = this.f2655b;
                String str2 = this.f2656c;
                C1949e c1949e = C1949e.this;
                ADHandler.m3067b(32, context, str, str2, c1949e, c1949e.f2647h);
            }
        }

        /* renamed from: a */
        public void m3075a(String str) {
            this.f2650k = str;
        }

        /* renamed from: b */
        JSONObject m3077b() {
            return this.f2643d.optJSONObject("data");
        }

        /* renamed from: c */
        JSONObject m3078c() {
            return this.f2643d;
        }

        /* renamed from: d */
        boolean m3079d() {
            return this.f2649j == 1;
        }

        /* renamed from: e */
        JSONObject m3080e() {
            return this.f2643d.optJSONObject("report");
        }

        /* renamed from: a */
        public boolean m3076a() {
            return (this.f2643d == null || this.f2644e == null) ? false : true;
        }

        /* renamed from: a */
        void m3073a(Context context, InterfaceC1900t1 interfaceC1900t1) {
            if (interfaceC1900t1 != null) {
                a aVar = new a(interfaceC1900t1);
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("ad_receive");
                    LocalBroadcastManager.getInstance(context).registerReceiver(aVar, intentFilter);
                    ADHandler.m3064a("ADReceive", "registerReceiver");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* renamed from: a */
        public void m3074a(Context context, String str, String str2) {
            String str3;
            AbstractC1790c.m1773a(context);
            C1778a1 c1778a1M1671a = C1778a1.m1671a(context);
            List listM1672a = c1778a1M1671a.m1672a();
            JSONObject jSONObjectOptJSONObject = this.f2643d.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("url");
            String strOptString2 = jSONObjectOptJSONObject.optString("downloadAppName");
            Iterator it = listM1672a.iterator();
            while (it.hasNext()) {
                if (((RunnableC1935z0) it.next()).m2999c().equals(strOptString)) {
                    return;
                }
            }
            String str4 = AbstractC1811f.f1895a;
            if (TextUtils.isEmpty(strOptString2)) {
                str3 = null;
            } else {
                str3 = strOptString2 + str4;
            }
            String strM2437a = AbstractC1856m.m2437a(strOptString, str4, str3);
            String absolutePath = context.getExternalFilesDir(null).getAbsolutePath();
            StringBuilder sb = new StringBuilder();
            sb.append(absolutePath);
            sb.append(absolutePath.endsWith("/") ? "" : "/");
            String str5 = sb.toString() + "Download/" + strM2437a;
            ADHandler.m3067b(29, context, str, str2, this, this.f2647h);
            RunnableC1935z0 runnableC1935z0 = new RunnableC1935z0();
            runnableC1935z0.m2996a(context, strOptString, str5);
            runnableC1935z0.m2997a(new b(context, str, str2, str5));
            c1778a1M1671a.m1673a(runnableC1935z0);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$f */
    interface InterfaceC1950f {
        boolean find();

        void operate(Object obj);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$g */
    public interface InterfaceC1951g {
        /* renamed from: a */
        void mo2784a();

        /* renamed from: b */
        void mo2785b();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.ADHandler$h */
    interface InterfaceC1952h {
        void execute();
    }

    /* renamed from: a */
    static void m3064a(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3067b(final int i, final Context context, final String str, final String str2, final C1949e c1949e, final String str3) {
        C1933y4.m2993a().m2994a(new Runnable() { // from class: io.dcloud.sdk.base.dcloud.ADHandler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ADHandler.m3060a(context, str3, str, str2, i, c1949e);
            }
        });
    }

    /* renamed from: c */
    static void m3071c(Context context, C1949e c1949e, String str) {
        if ("wanka".equals(c1949e.f2642c)) {
            AbstractC1953a.m3091f(context, c1949e, str);
        } else if ("youdao".equals(c1949e.f2642c)) {
            AbstractC1954b.m3095f(context, c1949e, str);
        } else if ("common".equals(c1949e.f2642c)) {
            AbstractC1957e.m3114a(context, c1949e, str, "imptracker");
        }
    }

    /* renamed from: b */
    static void m3068b(Context context, C1949e c1949e, String str) {
        JSONObject jSONObjectM3077b = c1949e.m3077b();
        String strOptString = c1949e.m3077b().optString("tid");
        if (jSONObjectM3077b.has("dplk") && AbstractC1790c.m1777d(context, jSONObjectM3077b.optString("dplk"))) {
            if (c1949e.m3079d()) {
                return;
            }
            C1933y4.m2993a().m2994a(new RunnableC1946b(c1949e, context, strOptString, str));
            if ("wanka".equals(c1949e.f2642c)) {
                AbstractC1953a.m3090e(context, c1949e, str);
                return;
            } else if ("youdao".equals(c1949e.f2642c)) {
                AbstractC1954b.m3094e(context, c1949e, str);
                return;
            } else {
                if ("common".equals(c1949e.f2642c)) {
                    AbstractC1957e.m3114a(context, c1949e, str, "dptracker");
                    return;
                }
                return;
            }
        }
        String strOptString2 = jSONObjectM3077b.optString("action");
        if (TextUtils.equals("url", strOptString2)) {
            if (c1949e.m3079d()) {
                C1955c.m3100a(context, jSONObjectM3077b.optString("url"));
                return;
            } else {
                AbstractC1790c.m1778e(context, jSONObjectM3077b.optString("url"));
                return;
            }
        }
        if (!TextUtils.equals(AbsoluteConst.SPNAME_DOWNLOAD, strOptString2)) {
            if (!TextUtils.equals("browser", strOptString2) || c1949e.m3079d()) {
                return;
            }
            AbstractC1790c.m1776c(context, jSONObjectM3077b.optString("url"));
            return;
        }
        if (jSONObjectM3077b.has("expires")) {
            try {
                new SimpleDateFormat("yy-MM-dd HH:mm:ss", Locale.ENGLISH).parse(jSONObjectM3077b.optString("expires")).getTime();
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        String strOptString3 = c1949e.m3078c() != null ? c1949e.m3078c().optString("ua") : "";
        if (c1949e.m3079d()) {
            C1955c.m3103a(context, c1949e.f2647h, strOptString, str, jSONObjectM3077b.optString("url"), jSONObjectM3077b.optString(AbsURIAdapter.BUNDLE), null, strOptString3, c1949e.f2650k);
        } else {
            c1949e.m3074a(context, strOptString, str);
        }
    }

    /* renamed from: a */
    public static String m3053a(String str) {
        str.getClass();
        str.hashCode();
        switch (str) {
            case "adid":
                return C1893s0.m2671d().m2676b().getAdId();
            case "appid":
                return C1893s0.m2671d().m2676b().getAppId();
            case "ua-webview":
                return AbstractC1873o4.m2550e(C1893s0.m2671d().m2678c());
            default:
                return null;
        }
    }

    /* renamed from: a */
    public static String m3052a(Context context, String str) {
        return m3053a(str);
    }

    /* renamed from: a */
    private static void m3063a(InterfaceC1952h interfaceC1952h) {
        if (interfaceC1952h != null) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                C1933y4.m2993a().m2994a(new RunnableC1945a(interfaceC1952h));
            } else {
                interfaceC1952h.execute();
            }
        }
    }

    /* renamed from: a */
    static String m3054a(String str, JSONObject jSONObject) {
        try {
            return str.replace("${User-Agent}", URLEncoder.encode(jSONObject.optString("u-a"), "utf-8")).replace("${click_id}", jSONObject.optString("click_id")).replace("${down_x}", String.valueOf(jSONObject.optInt("down_x", DCloudAlertDialog.DARK_THEME))).replace("${down_y}", String.valueOf(jSONObject.optInt("down_y", DCloudAlertDialog.DARK_THEME))).replace("${up_x}", String.valueOf(jSONObject.optInt("up_x", DCloudAlertDialog.DARK_THEME))).replace("${up_y}", String.valueOf(jSONObject.optInt("up_y", DCloudAlertDialog.DARK_THEME))).replace("${relative_down_x}", String.valueOf(jSONObject.optInt("relative_down_x", DCloudAlertDialog.DARK_THEME))).replace("${relative_down_y}", String.valueOf(jSONObject.optInt("relative_down_y", DCloudAlertDialog.DARK_THEME))).replace("${relative_up_x}", String.valueOf(jSONObject.optInt("relative_up_x", DCloudAlertDialog.DARK_THEME))).replace("${relative_up_y}", String.valueOf(jSONObject.optInt("relative_up_y", DCloudAlertDialog.DARK_THEME)));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m3060a(Context context, String str, String str2, String str3, int i, C1949e c1949e) {
        AbstractC1798d0.m1845a(context, str, str2, str3, i, c1949e.f2650k);
    }

    /* renamed from: a */
    static void m3057a(Context context, C1949e c1949e, String str) {
        if ("wanka".equals(c1949e.f2642c)) {
            AbstractC1953a.m3089d(context, c1949e, str);
            return;
        }
        if ("youdao".equals(c1949e.f2642c)) {
            AbstractC1954b.m3093d(context, c1949e, str);
        } else if ("common".equals(c1949e.f2642c)) {
            AbstractC1957e.m3116d(context, c1949e, str);
        } else {
            m3068b(context, c1949e, str);
        }
    }

    /* renamed from: a */
    private static void m3065a(File[] fileArr) {
        if (fileArr == null) {
            return;
        }
        for (int i = 0; i < fileArr.length - 1; i++) {
            int i2 = 0;
            while (i2 < (fileArr.length - 1) - i) {
                int i3 = i2 + 1;
                if (Long.parseLong(fileArr[i2].getName()) < Long.parseLong(fileArr[i3].getName())) {
                    File file = fileArr[i2];
                    fileArr[i2] = fileArr[i3];
                    fileArr[i3] = file;
                }
                i2 = i3;
            }
        }
    }

    /* renamed from: a */
    private static void m3058a(Context context, InterfaceC1950f interfaceC1950f) throws InterruptedException {
        File file = new File(m3051a(context));
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        m3065a(fileArrListFiles);
        for (File file2 : fileArrListFiles) {
            if (!interfaceC1950f.find()) {
                for (File file3 : file2.listFiles()) {
                    if (Long.parseLong(file3.getName()) > System.currentTimeMillis()) {
                        if (!interfaceC1950f.find()) {
                            for (File file4 : file3.listFiles()) {
                                interfaceC1950f.operate(file4);
                                if (interfaceC1950f.find()) {
                                    break;
                                }
                            }
                        }
                    } else {
                        AbstractC1917w0.m2805a(file3);
                    }
                }
            } else {
                AbstractC1917w0.m2805a(file2);
            }
        }
    }

    /* renamed from: b */
    public static C1949e m3066b(Context context, String str) {
        return m3050a(context, str, new C1949e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3069b(Context context, File file, C1949e c1949e) throws IOException {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        try {
            String str = new String(AbstractC1917w0.m2812e(file.getAbsolutePath() + "/data.json"));
            if (!TextUtils.isEmpty(str) && (jSONObjectOptJSONObject = (jSONObject = new JSONObject(str)).optJSONObject("data")) != null) {
                c1949e.f2642c = jSONObject.optString("provider");
                c1949e.f2643d = jSONObject;
                c1949e.f2648i = jSONObject.optInt("es", 0);
                c1949e.f2649j = jSONObject.optInt("ec", 0);
                String strOptString = jSONObjectOptJSONObject.optString("src");
                c1949e.f2646g = strOptString;
                c1949e.f2651l = jSONObjectOptJSONObject.optString("tid", "");
                boolean zEndsWith = strOptString.toLowerCase(Locale.ENGLISH).endsWith(".gif");
                StringBuilder sb = new StringBuilder();
                sb.append(file.getAbsolutePath());
                sb.append("/");
                sb.append(zEndsWith ? "img.gif" : "img.png");
                String string = sb.toString();
                String str2 = file.getAbsolutePath() + "/s.txt";
                if (!new File(string).exists() || new File(str2).exists()) {
                    return;
                }
                if (zEndsWith) {
                    c1949e.f2644e = ReflectUtil.newInstance("pl.droidsonroids.gif.GifDrawable", new Class[]{String.class}, new Object[]{jSONObject.optString("srcPath")});
                } else {
                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(string);
                    if (bitmapDecodeFile != null) {
                        c1949e.f2644e = bitmapDecodeFile;
                    }
                }
                c1949e.f2645f = string;
                new File(str2).createNewFile();
                AbstractC1917w0.m2805a((Object) file.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    static C1949e m3050a(Context context, String str, C1949e c1949e) throws InterruptedException, IOException {
        c1949e.f2647h = str;
        f2626a = new LinkedList();
        m3058a(context, new C1947c(c1949e, context));
        if (!c1949e.m3076a() && f2626a.size() != 0) {
            for (int i = 0; i < f2626a.size(); i++) {
                new File(((File) f2626a.get(i)).getAbsolutePath() + "/s.txt").delete();
                if (i == 0) {
                    m3069b(context, (File) f2626a.get(i), c1949e);
                }
            }
        }
        return c1949e;
    }

    /* renamed from: a */
    private static String m3051a(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return "/sdcard/Android/data/" + context.getPackageName() + "/cache/ad/";
        }
        return externalCacheDir.getAbsolutePath() + "/ad/";
    }

    /* renamed from: b */
    static void m3070b(Context context, JSONObject jSONObject, long j, InterfaceC1951g interfaceC1951g) throws JSONException, IOException, ParseException {
        String strM3051a = m3051a(context);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        Date date = new SimpleDateFormat("yy-MM-dd HH:mm:ss", Locale.ENGLISH).parse(jSONObjectOptJSONObject.optString("expires"));
        if (date.getTime() > System.currentTimeMillis()) {
            String strOptString = jSONObjectOptJSONObject.optString("src");
            m3062a(context, jSONObject, jSONObjectOptJSONObject.optString("tid"), strOptString, strM3051a + j + "/" + date.getTime() + "/" + URLEncoder.encode(strOptString, "utf-8").hashCode() + "/", interfaceC1951g);
            return;
        }
        interfaceC1951g.mo2785b();
    }

    /* renamed from: a */
    private static void m3062a(Context context, JSONObject jSONObject, String str, String str2, String str3, InterfaceC1951g interfaceC1951g) throws JSONException, IOException {
        if (jSONObject != null && jSONObject.has("es") && jSONObject.getInt("es") == 1) {
            new C1955c(context, jSONObject).m3111d();
            return;
        }
        System.currentTimeMillis();
        AbstractC1917w0.m2804a(str.getBytes(), 0, str3 + "tid.txt");
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(str2.endsWith(".gif") ? "img.gif" : "img.png");
        String string = sb.toString();
        jSONObject.put("srcPath", string);
        AbstractC1917w0.m2804a(jSONObject.toString().getBytes(), 0, str3 + "data.json");
        m3063a(new C1948d(jSONObject, str2, string, interfaceC1951g));
    }

    /* renamed from: a */
    public static void m3061a(Context context, JSONObject jSONObject, long j, InterfaceC1951g interfaceC1951g) {
        try {
            m3070b(context, jSONObject, j, interfaceC1951g);
        } catch (Exception unused) {
            interfaceC1951g.mo2785b();
        }
    }
}
