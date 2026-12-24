package io.dcloud.sdk.base.dcloud;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.facebook.common.util.UriUtil;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.feature.uniapp.adapter.AbsURIAdapter;
import io.dcloud.p038p.AbstractC1790c;
import io.dcloud.p038p.AbstractC1860m3;
import io.dcloud.p038p.C1933y4;
import io.dcloud.p038p.InterfaceC1918w1;
import io.dcloud.sdk.base.dcloud.ADHandler;
import java.net.URISyntaxException;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.base.dcloud.a */
/* loaded from: classes2.dex */
abstract class AbstractC1953a extends ADHandler {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.a$a */
    class a implements InterfaceC1918w1 {

        /* renamed from: a */
        final /* synthetic */ ADHandler.C1949e f2659a;

        /* renamed from: b */
        final /* synthetic */ Context f2660b;

        /* renamed from: c */
        final /* synthetic */ String f2661c;

        a(ADHandler.C1949e c1949e, Context context, String str) {
            this.f2659a = c1949e;
            this.f2660b = context;
            this.f2661c = str;
        }

        @Override // io.dcloud.p038p.InterfaceC1918w1
        public Object onCallBack(int i, Object obj) throws JSONException {
            JSONObject jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject("data");
            String strOptString = jSONObjectOptJSONObject.optString("dstlink");
            String strOptString2 = jSONObjectOptJSONObject.optString("clickid");
            String strOptString3 = this.f2659a.m3077b().optString("tid");
            try {
                this.f2659a.m3078c().put("click_id", strOptString2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Context context = this.f2660b;
            ADHandler.C1949e c1949e = this.f2659a;
            AbstractC1953a.m3086b(context, c1949e, strOptString, c1949e.f2647h, strOptString3, this.f2661c, c1949e.m3078c());
            if (this.f2659a.m3079d()) {
                return null;
            }
            AbstractC1790c.m1773a(this.f2660b);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.a$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ADHandler.C1949e f2662a;

        /* renamed from: b */
        final /* synthetic */ Context f2663b;

        /* renamed from: c */
        final /* synthetic */ String f2664c;

        b(ADHandler.C1949e c1949e, Context context, String str) {
            this.f2662a = c1949e;
            this.f2663b = context;
            this.f2664c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strOptString = this.f2662a.m3077b().optString("url");
            String strOptString2 = this.f2662a.m3077b().optString("tid");
            Context context = this.f2663b;
            ADHandler.C1949e c1949e = this.f2662a;
            AbstractC1953a.m3086b(context, c1949e, strOptString, c1949e.f2647h, strOptString2, this.f2664c, c1949e.m3078c());
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.a$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONArray f2665a;

        /* renamed from: b */
        final /* synthetic */ ADHandler.C1949e f2666b;

        /* renamed from: c */
        final /* synthetic */ Context f2667c;

        c(JSONArray jSONArray, ADHandler.C1949e c1949e, Context context) {
            this.f2665a = jSONArray;
            this.f2666b = c1949e;
            this.f2667c = context;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (this.f2665a != null) {
                for (int i = 0; i < this.f2665a.length(); i++) {
                    try {
                        JSONObject jSONObjectOptJSONObject = this.f2665a.optJSONObject(i);
                        int iOptInt = jSONObjectOptJSONObject.optInt("template_type");
                        JSONObject jSONObjectM3078c = this.f2666b.m3078c();
                        boolean z = jSONObjectM3078c.has("ua") && jSONObjectM3078c.optString("ua").equalsIgnoreCase("webview");
                        jSONObjectM3078c.put("u-a", ADHandler.m3053a("ua-webview"));
                        String strM3054a = ADHandler.m3054a(jSONObjectOptJSONObject.optString("url"), jSONObjectM3078c);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("http_method");
                        String strOptString = jSONObjectOptJSONObject.optString(UriUtil.LOCAL_CONTENT_SCHEME);
                        if (iOptInt != 1) {
                            AbstractC1953a.m3088b(strM3054a, strOptString, iOptInt2, 2, false, null, "clktrackers", z);
                        } else if (this.f2666b.m3079d()) {
                            C1955c.m3100a(this.f2667c, strM3054a);
                        } else {
                            AbstractC1790c.m1778e(this.f2667c, strM3054a);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.a$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f2668a;

        /* renamed from: b */
        final /* synthetic */ int f2669b;

        /* renamed from: c */
        final /* synthetic */ String f2670c;

        /* renamed from: d */
        final /* synthetic */ String f2671d;

        /* renamed from: e */
        final /* synthetic */ boolean f2672e;

        /* renamed from: f */
        final /* synthetic */ int f2673f;

        /* renamed from: g */
        final /* synthetic */ InterfaceC1918w1 f2674g;

        d(boolean z, int i, String str, String str2, boolean z2, int i2, InterfaceC1918w1 interfaceC1918w1) {
            this.f2668a = z;
            this.f2669b = i;
            this.f2670c = str;
            this.f2671d = str2;
            this.f2672e = z2;
            this.f2673f = i2;
            this.f2674g = interfaceC1918w1;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap map;
            byte[] bArrM2463a = null;
            if (this.f2668a) {
                map = new HashMap();
                map.put(IWebview.USER_AGENT, ADHandler.m3053a("ua-webview"));
            } else {
                map = null;
            }
            int i = this.f2669b;
            if (i == 0) {
                try {
                    bArrM2463a = AbstractC1860m3.m2463a(this.f2670c, map, true);
                } catch (Exception unused) {
                }
            } else if (i == 1) {
                bArrM2463a = AbstractC1860m3.m2459a(this.f2670c, this.f2671d, map);
            }
            if (!this.f2672e || bArrM2463a == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArrM2463a));
                if (jSONObject.optInt("ret") == 0) {
                    InterfaceC1918w1 interfaceC1918w1 = this.f2674g;
                    if (interfaceC1918w1 != null) {
                        interfaceC1918w1.onCallBack(1, jSONObject);
                        return;
                    }
                    return;
                }
                String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                AbstractC1953a.m3087b("handleTrackers_wanka Runnable Error url=" + this.f2670c + ";msg=" + strOptString);
                int i2 = this.f2673f;
                if (i2 > 0) {
                    AbstractC1953a.m3088b(this.f2670c, strOptString, this.f2669b, i2, this.f2672e, this.f2674g, null, this.f2668a);
                }
                AbstractC1860m3.m2463a(this.f2670c, map, true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3086b(Context context, ADHandler.C1949e c1949e, String str, String str2, String str3, String str4, JSONObject jSONObject) {
    }

    /* renamed from: d */
    static void m3089d(Context context, ADHandler.C1949e c1949e, String str) throws JSONException, URISyntaxException {
        int iOptInt = c1949e.m3077b().optInt("template", 0);
        String strOptString = c1949e.m3077b().optString("action");
        if (iOptInt == 1) {
            if (c1949e.m3079d()) {
                return;
            }
            JSONArray jSONArrayOptJSONArray = c1949e.m3080e().optJSONArray("clktrackers");
            if (AbsoluteConst.SPNAME_DOWNLOAD.equals(strOptString)) {
                m3084a(jSONArrayOptJSONArray, c1949e.m3078c(), new a(c1949e, context, str), "clktrackers");
                return;
            } else {
                if ("url".equals(strOptString)) {
                    m3082a(context, c1949e, jSONArrayOptJSONArray, c1949e.f2647h, str);
                    return;
                }
                return;
            }
        }
        JSONArray jSONArrayOptJSONArray2 = c1949e.m3080e().optJSONArray("clktrackers");
        if (jSONArrayOptJSONArray2 != null) {
            m3085a(jSONArrayOptJSONArray2, c1949e.m3078c(), "clktrackers");
        }
        if (!AbsoluteConst.SPNAME_DOWNLOAD.equals(strOptString)) {
            ADHandler.m3068b(context, c1949e, str);
            return;
        }
        String strOptString2 = c1949e.m3077b().optString(AbsURIAdapter.BUNDLE);
        if (TextUtils.isEmpty(strOptString2) || !AbstractC1790c.m1774a(context, strOptString2)) {
            C1933y4.m2993a().m2994a(new b(c1949e, context, str));
            if (c1949e.m3079d()) {
                return;
            }
            AbstractC1790c.m1773a(context);
            return;
        }
        if (c1949e.m3079d()) {
            return;
        }
        try {
            Intent uri = Intent.parseUri(c1949e.m3077b().optString("dplk"), 1);
            uri.setFlags(268435456);
            uri.setSelector(null);
            uri.setComponent(null);
            uri.addCategory("android.intent.category.BROWSABLE");
            if (context.getPackageManager().resolveActivity(uri, 65536) != null) {
                context.startActivity(uri);
            }
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    static void m3090e(Context context, ADHandler.C1949e c1949e, String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray = c1949e.m3080e().optJSONArray("dplktrackers");
        if (jSONArrayOptJSONArray != null) {
            m3085a(jSONArrayOptJSONArray, c1949e.m3078c(), "dplktrackers");
        }
    }

    /* renamed from: f */
    static void m3091f(Context context, ADHandler.C1949e c1949e, String str) throws JSONException {
        JSONObject jSONObjectM3080e = c1949e.m3080e();
        if (jSONObjectM3080e != null) {
            m3085a(jSONObjectM3080e.optJSONArray("imptrackers"), c1949e.m3078c(), "imptrackers");
        }
    }

    /* renamed from: b */
    static void m3087b(String str) {
        ADHandler.m3064a("wanka", str);
    }

    /* renamed from: a */
    private static void m3082a(Context context, ADHandler.C1949e c1949e, JSONArray jSONArray, String str, String str2) {
        C1933y4.m2993a().m2994a(new c(jSONArray, c1949e, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3088b(String str, String str2, int i, int i2, boolean z, InterfaceC1918w1 interfaceC1918w1, String str3, boolean z2) {
        int i3 = i2 - 1;
        m3087b("handleTrackers_wanka template = " + (z ? 1 : 0) + "; t_count=" + i3 + "; tagMsg " + str3 + ";  url=" + str);
        C1933y4.m2993a().m2994a(new d(z2, i, str, str2, z, i3, interfaceC1918w1));
    }

    /* renamed from: a */
    private static void m3085a(JSONArray jSONArray, JSONObject jSONObject, String str) throws JSONException {
        m3084a(jSONArray, jSONObject, (InterfaceC1918w1) null, str);
    }

    /* renamed from: a */
    private static void m3084a(JSONArray jSONArray, JSONObject jSONObject, InterfaceC1918w1 interfaceC1918w1, String str) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            int iOptInt = jSONObjectOptJSONObject.optInt("template_type");
            boolean z = jSONObject.has("ua") && jSONObject.optString("ua").equalsIgnoreCase("webview");
            try {
                jSONObject.put("u-a", ADHandler.m3053a("ua-webview"));
            } catch (JSONException unused) {
            }
            m3088b(ADHandler.m3054a(jSONObjectOptJSONObject.optString("url"), jSONObject), jSONObjectOptJSONObject.optString(UriUtil.LOCAL_CONTENT_SCHEME), jSONObjectOptJSONObject.optInt("http_method"), 2, iOptInt == 1, interfaceC1918w1, str, z);
        }
    }
}
