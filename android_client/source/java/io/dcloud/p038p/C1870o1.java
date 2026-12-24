package io.dcloud.p038p;

import android.text.TextUtils;
import androidtranscoder.format.MediaFormatExtraConstants;
import androidx.core.app.NotificationCompat;
import com.facebook.common.callercontext.ContextChain;
import com.taobao.weex.adapter.IWXUserTrackAdapter;
import com.taobao.weex.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.o1 */
/* loaded from: classes2.dex */
public class C1870o1 {

    /* renamed from: b */
    private String f2216b;

    /* renamed from: c */
    private String f2217c;

    /* renamed from: d */
    private String f2218d;

    /* renamed from: e */
    private String f2219e;

    /* renamed from: f */
    private int f2220f;

    /* renamed from: g */
    private int f2221g;

    /* renamed from: h */
    private String f2222h;

    /* renamed from: i */
    private JSONObject f2223i;

    /* renamed from: k */
    private int f2225k;

    /* renamed from: m */
    private String f2227m;

    /* renamed from: n */
    private String f2228n;

    /* renamed from: o */
    private String f2229o;

    /* renamed from: a */
    private long f2215a = 0;

    /* renamed from: j */
    private boolean f2224j = true;

    /* renamed from: l */
    private boolean f2226l = false;

    /* renamed from: a */
    public C1870o1 m2525a(long j) {
        this.f2215a = j;
        return this;
    }

    /* renamed from: b */
    public C1870o1 m2527b(int i) {
        this.f2225k = i;
        return this;
    }

    /* renamed from: c */
    public C1870o1 m2531c(String str) {
        this.f2217c = str;
        return this;
    }

    /* renamed from: d */
    public C1870o1 m2534d(String str) {
        this.f2216b = str;
        return this;
    }

    /* renamed from: e */
    public C1870o1 m2535e(String str) {
        this.f2218d = str;
        return this;
    }

    /* renamed from: f */
    public C1870o1 m2537f(String str) {
        this.f2219e = str;
        return this;
    }

    /* renamed from: g */
    public JSONObject m2539g() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.Value.TIME, this.f2215a);
            jSONObject.put("ret", this.f2220f);
            if (this.f2220f == 0) {
                jSONObject.put(IWXUserTrackAdapter.MONITOR_ERROR_MSG, this.f2223i);
            }
            jSONObject.put("tid", this.f2219e);
            jSONObject.put("mediaId", this.f2217c);
            jSONObject.put("slotId", this.f2218d);
            jSONObject.put("provider", this.f2216b);
            jSONObject.put(MediaFormatExtraConstants.KEY_LEVEL, this.f2225k);
            if (this.f2226l) {
                jSONObject.put("use", 1);
            }
            if (!TextUtils.isEmpty(this.f2227m)) {
                jSONObject.put("cav", this.f2227m);
            }
            if (!TextUtils.isEmpty(this.f2228n)) {
                jSONObject.put("csv", this.f2228n);
            }
            String str = this.f2229o;
            if (str != null) {
                jSONObject.put("cpm", str);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return m2539g().toString();
    }

    /* renamed from: a */
    public C1870o1 m2526a(String str) {
        this.f2227m = str;
        return this;
    }

    /* renamed from: b */
    public C1870o1 m2528b(String str) {
        this.f2228n = str;
        return this;
    }

    /* renamed from: c */
    public C1870o1 m2530c(int i) {
        this.f2220f = i;
        return this;
    }

    /* renamed from: d */
    public int m2533d() {
        return this.f2220f;
    }

    /* renamed from: e */
    public boolean m2536e() {
        return this.f2224j;
    }

    /* renamed from: f */
    public void m2538f() {
        this.f2226l = true;
    }

    /* renamed from: a */
    public C1870o1 m2523a(int i) {
        this.f2229o = String.valueOf(i);
        return this;
    }

    /* renamed from: b */
    public JSONObject m2529b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ContextChain.TAG_PRODUCT, this.f2216b);
            jSONObject.put("id", this.f2218d);
            jSONObject.put("code", this.f2221g);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.f2222h);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: c */
    public String m2532c() {
        return this.f2218d;
    }

    /* renamed from: a */
    public C1870o1 m2524a(int i, String str) throws JSONException {
        this.f2224j = i != -9999;
        this.f2221g = i;
        this.f2222h = str;
        JSONObject jSONObject = new JSONObject();
        this.f2223i = jSONObject;
        try {
            jSONObject.put("code", i);
            this.f2223i.put(NotificationCompat.CATEGORY_MESSAGE, str);
        } catch (JSONException unused) {
        }
        return this;
    }

    /* renamed from: a */
    public int m2522a() {
        return this.f2221g;
    }
}
