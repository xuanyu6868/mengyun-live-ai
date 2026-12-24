package io.dcloud.sdk.base.dcloud;

import android.content.Context;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.p038p.AbstractC1860m3;
import io.dcloud.p038p.C1933y4;
import io.dcloud.sdk.base.dcloud.ADHandler;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.base.dcloud.b */
/* loaded from: classes2.dex */
abstract class AbstractC1954b extends ADHandler {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f2675a;

        /* renamed from: b */
        final /* synthetic */ HashMap f2676b;

        a(String str, HashMap map) {
            this.f2675a = str;
            this.f2676b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC1860m3.m2463a(this.f2675a, this.f2676b, true);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    static void m3092a(JSONArray jSONArray, String str, ADHandler.C1949e c1949e) {
        HashMap map;
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                ADHandler.m3064a("ADHandler_youdao", str + ";url=" + strOptString);
                JSONObject jSONObjectM3078c = c1949e.m3078c();
                if (jSONObjectM3078c != null && jSONObjectM3078c.has("ua") && jSONObjectM3078c.optString("ua").equalsIgnoreCase("webview")) {
                    map = new HashMap();
                    map.put(IWebview.USER_AGENT, ADHandler.m3053a("ua-webview"));
                } else {
                    map = null;
                }
                C1933y4.m2993a().m2994a(new a(strOptString, map));
            }
        }
    }

    /* renamed from: d */
    static void m3093d(Context context, ADHandler.C1949e c1949e, String str) {
        JSONObject jSONObjectM3080e = c1949e.m3080e();
        if (jSONObjectM3080e != null) {
            m3092a(jSONObjectM3080e.optJSONArray("clktrackers"), "clktrackers", c1949e);
        }
        ADHandler.m3068b(context, c1949e, str);
    }

    /* renamed from: e */
    static void m3094e(Context context, ADHandler.C1949e c1949e, String str) {
        JSONObject jSONObjectM3080e = c1949e.m3080e();
        if (jSONObjectM3080e != null) {
            m3092a(jSONObjectM3080e.optJSONArray("dptrackers"), "dptrackers", c1949e);
        }
    }

    /* renamed from: f */
    static void m3095f(Context context, ADHandler.C1949e c1949e, String str) {
        JSONObject jSONObjectM3080e = c1949e.m3080e();
        if (jSONObjectM3080e != null) {
            m3092a(jSONObjectM3080e.optJSONArray("imptracker"), "imptracker", c1949e);
        }
    }
}
