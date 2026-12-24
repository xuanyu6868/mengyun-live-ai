package io.dcloud.p038p;

import androidtranscoder.format.MediaFormatExtraConstants;
import com.facebook.common.callercontext.ContextChain;
import com.nostra13.dcloudimageloader.core.download.BaseImageDownloader;
import com.taobao.weex.p023ui.component.WXComponent;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.p038p.C1921w4;
import io.dcloud.sdk.core.util.Const;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.u0 */
/* loaded from: classes2.dex */
public class C1905u0 {

    /* renamed from: a */
    private String f2382a;

    /* renamed from: b */
    private int f2383b;

    /* renamed from: c */
    private int f2384c;

    /* renamed from: d */
    private int f2385d;

    /* renamed from: e */
    private List f2386e;

    /* renamed from: f */
    private int f2387f = 0;

    /* renamed from: g */
    private boolean f2388g = false;

    /* renamed from: h */
    private int f2389h = 1;

    /* renamed from: i */
    private final List f2390i = new ArrayList();

    /* renamed from: a */
    public C1905u0 m2725a(JSONObject jSONObject, int i) {
        this.f2382a = jSONObject.optString("adpid");
        this.f2383b = jSONObject.optInt("type", -1);
        int iOptInt = jSONObject.optInt("tto", 18000);
        this.f2384c = iOptInt;
        if (iOptInt < 1000) {
            this.f2384c = 18000;
        }
        int iOptInt2 = jSONObject.optInt("dsto", BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT);
        this.f2385d = iOptInt2;
        if (iOptInt2 < 1000) {
            this.f2385d = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
        }
        this.f2387f = jSONObject.optInt("sr", 0);
        this.f2388g = jSONObject.optInt("ord", 0) == 1;
        int iOptInt3 = jSONObject.optInt("ft", 1);
        this.f2389h = jSONObject.optInt("mt", 1);
        String strOptString = jSONObject.optString("vadpid", "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cfgs");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            if (this.f2386e == null) {
                this.f2386e = new ArrayList();
            }
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt4 = jSONObjectOptJSONObject.has("sto") ? jSONObjectOptJSONObject.optInt("sto", BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT) : this.f2385d;
                    if (iOptInt4 < 1000) {
                        iOptInt4 = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
                    }
                    C1921w4 c1921w4M2867a = new C1921w4.b().m2877e(jSONObjectOptJSONObject.optString("sid")).m2871c(jSONObjectOptJSONObject.optInt("cpm", -1)).m2873c(jSONObjectOptJSONObject.optInt("bdt", 0) == 1).m2878f(jSONObjectOptJSONObject.optInt(MediaFormatExtraConstants.KEY_LEVEL, -1)).m2879g(jSONObjectOptJSONObject.optInt(WXComponent.PROP_FS_MATCH_PARENT, -1)).m2872c(jSONObjectOptJSONObject.optString(ContextChain.TAG_PRODUCT)).m2881i(jSONObjectOptJSONObject.optInt("ss", -1)).m2882j(iOptInt4).m2883k(jSONObjectOptJSONObject.optInt(WXComponent.PROP_FS_WRAP_CONTENT, -1)).m2874d(iOptInt3).m2868b(this.f2383b).m2864a(jSONObjectOptJSONObject.optString("mrt")).m2869b(jSONObjectOptJSONObject.optString(AbsoluteConst.XML_PATH)).m2880h(jSONObjectOptJSONObject.optInt("mt", -1)).m2866a(jSONObjectOptJSONObject.optInt("end", 0) == 1).m2865a(jSONObjectOptJSONObject.optJSONObject("params")).m2863a(jSONObjectOptJSONObject.optInt("acpt", 0)).m2876e(this.f2389h).m2875d(strOptString).m2870b(this.f2383b != 5).m2867a();
                    if (!c1921w4M2867a.m2833l().equals(Const.TYPE_HW) || i != 3) {
                        this.f2390i.add(c1921w4M2867a.m2833l());
                        this.f2386e.add(c1921w4M2867a);
                    }
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public List m2727b() {
        return this.f2390i;
    }

    /* renamed from: c */
    public int m2728c() {
        return this.f2387f;
    }

    /* renamed from: d */
    public List m2729d() {
        return this.f2386e;
    }

    /* renamed from: e */
    public int m2730e() {
        return this.f2384c;
    }

    /* renamed from: f */
    public int m2731f() {
        return this.f2383b;
    }

    /* renamed from: g */
    public boolean m2732g() {
        return this.f2388g;
    }

    /* renamed from: a */
    public String m2726a() {
        return this.f2382a;
    }
}
