package io.dcloud.sdk.poly.api;

import io.dcloud.common.constant.AbsoluteConst;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class Platform {

    /* renamed from: a */
    private String f2920a;

    /* renamed from: b */
    private String f2921b;

    /* renamed from: c */
    private String f2922c;

    /* renamed from: d */
    private String f2923d;

    /* renamed from: e */
    private String f2924e;

    /* renamed from: f */
    private String f2925f;

    /* renamed from: g */
    private JSONObject f2926g;

    public String getAppid() {
        return this.f2925f;
    }

    public String getEc() {
        return this.f2923d;
    }

    public String getEr() {
        return this.f2922c;
    }

    public JSONObject getRewardJson() {
        return this.f2926g;
    }

    public String getSplash() {
        return this.f2921b;
    }

    public String getTid() {
        return this.f2924e;
    }

    public String getType() {
        return this.f2920a;
    }

    public void setPlatJson(JSONObject jSONObject) {
        this.f2922c = jSONObject.optString("er");
        this.f2923d = jSONObject.optString("ec");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("splash");
        if (jSONObjectOptJSONObject != null) {
            this.f2921b = jSONObjectOptJSONObject.toString();
            this.f2924e = jSONObjectOptJSONObject.optString("tid");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(AbsoluteConst.XML_APP);
            if (jSONObjectOptJSONObject2 != null) {
                this.f2925f = jSONObjectOptJSONObject2.optString("app_id");
            }
        }
        this.f2926g = jSONObject.optJSONObject("reward");
    }

    public void setType(String str) {
        this.f2920a = str;
    }
}
