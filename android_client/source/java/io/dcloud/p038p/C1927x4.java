package io.dcloud.p038p;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.weex.p023ui.component.WXBasicComponentType;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.net.NetWork;
import io.dcloud.p038p.AbstractC1919w2;
import io.dcloud.sdk.base.entry.AdData;
import io.dcloud.sdk.base.entry.C1967a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.x4 */
/* loaded from: classes2.dex */
public class C1927x4 extends AbstractC1919w2 {

    /* renamed from: e */
    ExecutorService f2501e;

    /* renamed from: f */
    private String f2502f;

    /* renamed from: g */
    private String f2503g;

    /* renamed from: h */
    private String f2504h;

    /* renamed from: i */
    private String f2505i;

    /* renamed from: j */
    private String f2506j;

    /* renamed from: k */
    private JSONObject f2507k;

    /* renamed from: l */
    private HashMap f2508l;

    /* renamed from: m */
    private String f2509m;

    /* renamed from: n */
    private String f2510n;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.x4$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f2511a;

        a(String str) {
            this.f2511a = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, IllegalAccessException, SecurityException, IOException, IllegalArgumentException {
            String[] strArr = new String[1];
            byte[] bArrM2462a = AbstractC1860m3.m2462a(C1927x4.this.f2503g, this.f2511a, C1927x4.this.f2508l, strArr);
            if (bArrM2462a == null) {
                C1927x4 c1927x4 = C1927x4.this;
                StringBuilder sb = new StringBuilder("网络请求失败：");
                String str = strArr[0];
                if (str == null) {
                    str = "data null";
                }
                sb.append(str);
                c1927x4.m2814a(60003, sb.toString());
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArrM2462a));
                AdData adData = new AdData();
                adData.m3152c(C1927x4.this.m2816b());
                jSONObject.put("appid", C1927x4.this.f2502f);
                jSONObject.put("adpid", C1927x4.this.f2434c);
                jSONObject.put("tid", C1927x4.this.f2504h);
                jSONObject.put("did", C1927x4.this.f2509m);
                jSONObject.put("adid", C1927x4.this.f2510n);
                adData.m3147a(jSONObject, new C2710a(adData), true);
            } catch (JSONException e) {
                C1927x4.this.m2814a(60006, e.getMessage());
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.x4$a$a, reason: collision with other inner class name */
        class C2710a implements AdData.InterfaceC1966e {

            /* renamed from: a */
            final /* synthetic */ AdData f2513a;

            C2710a(AdData adData) {
                this.f2513a = adData;
            }

            @Override // io.dcloud.sdk.base.entry.AdData.InterfaceC1966e
            /* renamed from: a */
            public void mo2917a() {
                C1927x4.this.f2435d = this.f2513a;
                C1927x4.this.m2813a();
            }

            @Override // io.dcloud.sdk.base.entry.AdData.InterfaceC1966e
            /* renamed from: a */
            public void mo2918a(int i, String str) {
                try {
                    for (C1967a c1967a : C1861m4.m2465a().m2471b(C1927x4.this.m2816b()).values()) {
                        if (!c1967a.m3175b()) {
                            AdData adData = new AdData();
                            c1967a.m3172a(C1927x4.this.m2816b(), adData);
                            if (adData.m3163n() && adData.m3162m() && adData.m3151c().equals(C1927x4.this.f2502f) && adData.m3159j().equals(C1927x4.this.f2504h) && C1927x4.this.f2435d == null) {
                                C1927x4.this.f2435d = adData;
                                C1927x4.this.m2813a();
                                return;
                            }
                        } else {
                            C1861m4.m2465a().m2472b(C1927x4.this.m2816b(), c1967a.m3171a());
                        }
                    }
                } catch (Exception unused) {
                }
                C1927x4.this.m2814a(i, str);
            }
        }
    }

    public C1927x4(AbstractC1919w2.c cVar, Context context, String str, String str2, String str3, String str4) {
        this(cVar, context, str2);
        this.f2505i = str3;
        this.f2506j = str4;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f2509m = jSONObject.optString("did");
            this.f2510n = jSONObject.optString("adid");
            this.f2503g = jSONObject.optString("url");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbsoluteConst.XML_APP);
            this.f2507k = jSONObjectOptJSONObject;
            this.f2502f = jSONObjectOptJSONObject.optString("app_id");
            this.f2504h = jSONObject.optString("tid");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(WXBasicComponentType.HEADER);
            if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() <= 0) {
                return;
            }
            this.f2508l = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.f2508l.put(next, jSONObjectOptJSONObject2.optString(next));
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: c */
    public void m2916c() throws JSONException, UnsupportedEncodingException {
        if (TextUtils.isEmpty(this.f2503g)) {
            m2814a(60001, "广告请求地址出错");
            return;
        }
        JSONObject jSONObject = this.f2507k;
        if (jSONObject != null && jSONObject.length() > 0) {
            if (!TextUtils.isEmpty(this.f2434c)) {
                try {
                    this.f2507k.put("adp_id", this.f2434c);
                } catch (JSONException unused) {
                }
            }
            JSONObject jSONObjectM2546a = AbstractC1873o4.m2546a(m2816b());
            try {
                jSONObjectM2546a.put(AbsoluteConst.XML_APP, this.f2507k);
            } catch (JSONException unused2) {
            }
            String string = jSONObjectM2546a.toString();
            if ("1".equals(this.f2505i)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(this.f2506j);
                    jSONObject2.optString("method");
                    String strEncodeToString = Base64.encodeToString(AbstractC1797d.m1843b(AbstractC1831h5.m2171a(string), jSONObject2.optString(IApp.ConfigProperty.CONFIG_KEY), jSONObject2.optString("iv")), 2);
                    try {
                        strEncodeToString = URLEncoder.encode(strEncodeToString, "utf-8");
                    } catch (UnsupportedEncodingException unused3) {
                    }
                    string = "edata=" + strEncodeToString;
                } catch (Exception unused4) {
                }
            } else {
                if (this.f2508l == null) {
                    this.f2508l = new HashMap();
                }
                if (!this.f2508l.containsKey(NetWork.CONTENT_TYPE)) {
                    this.f2508l.put(NetWork.CONTENT_TYPE, "application/json");
                }
            }
            this.f2501e.execute(new a(string));
            return;
        }
        m2814a(60002, "广告配置异常");
    }

    private C1927x4(AbstractC1919w2.c cVar, Context context, String str) {
        super(cVar, context, str);
        this.f2501e = Executors.newSingleThreadExecutor();
        this.f2502f = "";
        this.f2503g = "";
        this.f2505i = "";
        this.f2506j = "";
    }
}
