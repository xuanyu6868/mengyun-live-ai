package io.dcloud.sdk.base.dcloud;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.feature.p034gg.dcloud.ADSim;
import io.dcloud.p038p.AbstractC1798d0;
import io.dcloud.p038p.AbstractC1860m3;
import io.dcloud.p038p.C1778a1;
import io.dcloud.p038p.C1933y4;
import io.dcloud.p038p.InterfaceC1786b2;
import io.dcloud.p038p.RunnableC1935z0;
import io.dcloud.sdk.base.dcloud.ADHandler;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.base.dcloud.c */
/* loaded from: classes2.dex */
public class C1955c {

    /* renamed from: a */
    ADHandler.C1949e f2677a = null;

    /* renamed from: b */
    private Context f2678b;

    /* renamed from: c */
    Handler f2679c;

    /* renamed from: d */
    JSONObject f2680d;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.c$a */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 10000) {
                return;
            }
            C1955c.this.m3110c();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.c$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1955c c1955c = C1955c.this;
            c1955c.f2677a = c1955c.m3098a(c1955c.f2680d);
            ADHandler.C1949e c1949e = C1955c.this.f2677a;
            if (c1949e != null) {
                String strOptString = c1949e.m3078c() != null ? C1955c.this.f2677a.m3078c().optString("ua") : "";
                C1955c c1955c2 = C1955c.this;
                c1955c2.m3106a(c1955c2.f2677a.f2646g, strOptString);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.c$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f2683a;

        /* renamed from: b */
        final /* synthetic */ String f2684b;

        c(String str, String str2) {
            this.f2683a = str;
            this.f2684b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(this.f2683a) && this.f2683a.equalsIgnoreCase("webview")) {
                map.put(IWebview.USER_AGENT, ADHandler.m3053a("ua-webview"));
            }
            try {
                if (AbstractC1860m3.m2463a(this.f2684b, map, true) != null) {
                    C1955c.this.f2679c.sendEmptyMessage(ADSim.INTISPLSH);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.c$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1955c.this.m3099a();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.c$e */
    class e implements RunnableC1935z0.a {

        /* renamed from: a */
        final /* synthetic */ Context f2687a;

        /* renamed from: b */
        final /* synthetic */ String f2688b;

        /* renamed from: c */
        final /* synthetic */ String f2689c;

        /* renamed from: d */
        final /* synthetic */ String f2690d;

        /* renamed from: e */
        final /* synthetic */ String f2691e;

        /* renamed from: f */
        final /* synthetic */ C1778a1 f2692f;

        e(InterfaceC1786b2 interfaceC1786b2, Context context, String str, String str2, String str3, String str4, C1778a1 c1778a1) {
            this.f2687a = context;
            this.f2688b = str;
            this.f2689c = str2;
            this.f2690d = str3;
            this.f2691e = str4;
            this.f2692f = c1778a1;
        }

        @Override // io.dcloud.p038p.RunnableC1935z0.a
        /* renamed from: a */
        public void mo3000a(RunnableC1935z0 runnableC1935z0) {
            runnableC1935z0.m2995a();
            throw null;
        }

        @Override // io.dcloud.p038p.RunnableC1935z0.a
        /* renamed from: b */
        public void mo3001b(RunnableC1935z0 runnableC1935z0) {
            C1955c.m3108b(this.f2687a, this.f2688b, this.f2689c, this.f2690d, this.f2691e, 32);
            File file = new File(runnableC1935z0.m2998b());
            if (file.exists()) {
                file.delete();
            }
            this.f2692f.m1674b(runnableC1935z0);
        }
    }

    public C1955c(Context context, JSONObject jSONObject) {
        this.f2679c = null;
        this.f2680d = jSONObject;
        this.f2678b = context;
        this.f2679c = new a(context.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3110c() {
        ADHandler.m3064a("adh", "ADSim---view");
        Context context = this.f2678b;
        ADHandler.m3071c(context, this.f2677a, ADHandler.m3052a(context, "adid"));
        m3107b();
    }

    /* renamed from: d */
    public void m3111d() {
        this.f2679c.postDelayed(new b(), m3096a(250, 350));
    }

    /* renamed from: b */
    private void m3107b() {
        if (this.f2677a.m3079d()) {
            this.f2679c.postDelayed(new d(), m3096a(800, 2000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3106a(String str, String str2) {
        C1933y4.m2993a().m2994a(new c(str2, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3108b(final Context context, final String str, final String str2, final String str3, final String str4, final int i) {
        C1933y4.m2993a().m2994a(new Runnable() { // from class: io.dcloud.sdk.base.dcloud.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1798d0.m1845a(context, str, str2, str3, i, str4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ADHandler.C1949e m3098a(JSONObject jSONObject) {
        ADHandler.C1949e c1949e = new ADHandler.C1949e();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            c1949e.f2642c = jSONObject.optString("provider");
            c1949e.f2643d = jSONObject;
            c1949e.f2648i = jSONObject.optInt("es", 0);
            c1949e.f2649j = jSONObject.optInt("ec", 0);
            c1949e.f2646g = jSONObjectOptJSONObject.optString("src");
            c1949e.f2644e = "000";
            c1949e.f2647h = ADHandler.m3053a("appid");
        }
        return c1949e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3099a() {
        ADHandler.m3064a("adh", "ADSim---click");
        Context context = this.f2678b;
        ADHandler.m3057a(context, this.f2677a, ADHandler.m3052a(context, "adid"));
    }

    /* renamed from: a */
    public static int m3096a(int i, int i2) {
        return (int) (i + (Math.random() * ((i2 - i) + 1)));
    }

    /* renamed from: a */
    public static void m3100a(Context context, String str) {
        new C1956d(context).m3113a(str);
    }

    /* renamed from: a */
    public static void m3103a(Context context, String str, String str2, String str3, String str4, String str5, InterfaceC1786b2 interfaceC1786b2, String str6, String str7) {
        m3108b(context, str, str2, str3, str7, 29);
        C1778a1 c1778a1M1671a = C1778a1.m1671a(context.getApplicationContext());
        String absolutePath = context.getExternalFilesDir(null).getAbsolutePath();
        StringBuilder sb = new StringBuilder();
        sb.append(absolutePath);
        sb.append(absolutePath.endsWith("/") ? "" : "/");
        String str8 = sb.toString() + "/Download/ADSIM-INFO.io";
        File file = new File(str8);
        if (file.exists()) {
            file.delete();
        }
        for (RunnableC1935z0 runnableC1935z0 : c1778a1M1671a.m1672a()) {
            if (runnableC1935z0.m2999c().equals(str4)) {
                c1778a1M1671a.m1674b(runnableC1935z0);
            }
        }
        RunnableC1935z0 runnableC1935z02 = new RunnableC1935z0();
        runnableC1935z02.m2996a(context, str4, str8);
        runnableC1935z02.m2997a(new e(interfaceC1786b2, context, str, str2, str3, str7, c1778a1M1671a));
        c1778a1M1671a.m1673a(runnableC1935z02);
    }
}
