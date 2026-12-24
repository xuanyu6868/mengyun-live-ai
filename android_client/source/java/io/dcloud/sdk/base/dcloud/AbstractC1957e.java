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
/* renamed from: io.dcloud.sdk.base.dcloud.e */
/* loaded from: classes2.dex */
public abstract class AbstractC1957e extends ADHandler {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.e$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f2699a;

        /* renamed from: b */
        final /* synthetic */ HashMap f2700b;

        a(String str, HashMap map) {
            this.f2699a = str;
            this.f2700b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC1860m3.m2463a(this.f2699a, this.f2700b, true);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    static void m3115a(JSONArray jSONArray, String str, ADHandler.C1949e c1949e) {
        HashMap map;
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optJSONObject(i).optString("url");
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
    static void m3116d(Context context, ADHandler.C1949e c1949e, String str) {
        JSONObject jSONObjectM3080e = c1949e.m3080e();
        if (jSONObjectM3080e != null) {
            m3115a(jSONObjectM3080e.optJSONArray("clktracker"), "clktracker", c1949e);
        }
        ADHandler.m3068b(context, c1949e, str);
    }

    /* renamed from: a */
    static void m3114a(Context context, ADHandler.C1949e c1949e, String str, String str2) {
        JSONObject jSONObjectM3080e = c1949e.m3080e();
        if (jSONObjectM3080e != null) {
            m3115a(jSONObjectM3080e.optJSONArray(str2), str2, c1949e);
        }
    }
}
