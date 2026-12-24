package io.dcloud.sdk.core.entry;

import com.taobao.weex.common.WXConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCRetryRewardEntry {

    /* renamed from: a */
    private final String f2793a;

    /* renamed from: b */
    private final String f2794b;

    /* renamed from: c */
    private final String f2795c;

    /* renamed from: d */
    private final String f2796d;

    /* renamed from: e */
    private final int f2797e;

    /* renamed from: f */
    private final String f2798f;

    /* renamed from: g */
    private final int f2799g;

    public DCRetryRewardEntry(String str, String str2, String str3, String str4, int i, String str5, int i2) {
        this.f2793a = str;
        this.f2794b = str2;
        this.f2795c = str3;
        this.f2796d = str4;
        this.f2797e = i;
        this.f2798f = str5;
        this.f2799g = i2;
    }

    public String getAdSource() {
        return this.f2794b;
    }

    public String getAppIconUrl() {
        return this.f2795c;
    }

    public String getAppName() {
        return this.f2796d;
    }

    public int getConvertType() {
        return this.f2797e;
    }

    public String getProductName() {
        return this.f2793a;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("productName", this.f2793a);
            jSONObject.put("appIconUrl", this.f2795c);
            jSONObject.put(WXConfig.appName, this.f2796d);
            jSONObject.put("convertType", this.f2797e);
            jSONObject.put("adDescription", this.f2798f);
            jSONObject.put("interactionType", this.f2799g);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
