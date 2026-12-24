package io.dcloud.p038p;

import android.text.TextUtils;
import io.dcloud.sdk.poly.api.Platform;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.b0 */
/* loaded from: classes2.dex */
public class C1784b0 {

    /* renamed from: a */
    private String f1645a;

    /* renamed from: b */
    private String f1646b;

    /* renamed from: c */
    private JSONObject f1647c;

    /* renamed from: d */
    private JSONArray f1648d = new JSONArray();

    /* renamed from: e */
    private Platform f1649e;

    /* renamed from: f */
    private String f1650f;

    /* renamed from: g */
    private String f1651g;

    /* renamed from: a */
    public String m1739a() {
        return this.f1645a;
    }

    /* renamed from: b */
    public String m1743b() {
        return this.f1646b;
    }

    /* renamed from: c */
    public void m1746c(String str) {
        this.f1650f = str;
    }

    /* renamed from: d */
    public String m1747d() {
        return this.f1651g;
    }

    /* renamed from: e */
    public JSONObject m1749e() throws JSONException {
        if (m1752h()) {
            return this.f1647c;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", this.f1645a);
            jSONObject.put("appkey", this.f1646b);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: f */
    public JSONArray m1750f() {
        return this.f1648d;
    }

    /* renamed from: g */
    public Platform m1751g() {
        return this.f1649e;
    }

    /* renamed from: h */
    public boolean m1752h() {
        return !TextUtils.isEmpty(this.f1651g);
    }

    /* renamed from: a */
    public void m1741a(String str) {
        this.f1645a = str;
    }

    /* renamed from: b */
    public void m1744b(String str) {
        this.f1646b = str;
    }

    /* renamed from: c */
    public String m1745c() {
        return this.f1650f;
    }

    /* renamed from: d */
    public boolean m1748d(String str) {
        if (str.equals(this.f1645a)) {
            return true;
        }
        JSONArray jSONArray = this.f1648d;
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < this.f1648d.length(); i++) {
                if (str.equals(this.f1648d.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m1740a(Platform platform) {
        this.f1649e = platform;
    }

    /* renamed from: a */
    public boolean m1742a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return false;
        }
        this.f1645a = jSONObject.optString("appid");
        this.f1648d = jSONObject.optJSONArray("appidh");
        this.f1646b = jSONObject.optString("appkey");
        this.f1647c = jSONObject.optJSONObject("ext");
        this.f1651g = jSONObject.optString("ada");
        try {
            if (this.f1647c != null) {
                if (m1752h()) {
                    this.f1647c.put("appid", this.f1645a);
                } else {
                    if (this.f1649e == null) {
                        this.f1649e = new Platform();
                    }
                    this.f1649e.setType(this.f1650f);
                    this.f1649e.setPlatJson(this.f1647c);
                    return true;
                }
            } else {
                if (!m1752h()) {
                    return true;
                }
                JSONObject jSONObject2 = new JSONObject();
                this.f1647c = jSONObject2;
                jSONObject2.put("appid", this.f1645a);
            }
            return true;
        } catch (JSONException unused) {
            return true;
        }
    }
}
