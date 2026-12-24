package io.dcloud.sdk.core.entry;

import io.dcloud.common.constant.AbsoluteConst;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCDramaInfo {

    /* renamed from: a */
    private long f2781a;

    /* renamed from: b */
    private String f2782b;

    /* renamed from: c */
    private String f2783c;

    /* renamed from: d */
    private String f2784d;

    /* renamed from: e */
    private int f2785e;

    /* renamed from: f */
    private String f2786f;

    /* renamed from: g */
    private int f2787g;

    /* renamed from: h */
    private int f2788h;

    /* renamed from: i */
    private int f2789i;

    /* renamed from: j */
    private int f2790j;

    /* renamed from: k */
    private int f2791k;

    /* renamed from: l */
    private long f2792l;

    public int getCategoryId() {
        return this.f2785e;
    }

    public String getCategoryName() {
        return this.f2786f;
    }

    public String getCoverUrl() {
        return this.f2783c;
    }

    public int getCurrentEpisode() {
        return this.f2787g;
    }

    public String getDesc() {
        return this.f2784d;
    }

    public long getDramaId() {
        return this.f2781a;
    }

    public long getDuration() {
        return this.f2792l;
    }

    public int getGroupId() {
        return this.f2789i;
    }

    public int getStyleType() {
        return this.f2791k;
    }

    public String getTitle() {
        return this.f2782b;
    }

    public int getTotalEpisodes() {
        return this.f2788h;
    }

    public int getUnlockIndex() {
        return this.f2790j;
    }

    public void setCategoryId(int i) {
        this.f2785e = i;
    }

    public void setCategoryName(String str) {
        this.f2786f = str;
    }

    public void setCoverUrl(String str) {
        this.f2783c = str;
    }

    public void setCurrentEpisode(int i) {
        this.f2787g = i;
    }

    public void setDesc(String str) {
        this.f2784d = str;
    }

    public void setDramaId(long j) {
        this.f2781a = j;
    }

    public void setDuration(long j) {
        this.f2792l = j;
    }

    public void setGroupId(int i) {
        this.f2789i = i;
    }

    public void setStyleType(int i) {
        this.f2791k = i;
    }

    public void setTitle(String str) {
        this.f2782b = str;
    }

    public void setTotalEpisodes(int i) {
        this.f2788h = i;
    }

    public void setUnlockIndex(int i) {
        this.f2790j = i;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f2781a);
            jSONObject.put("dramaId", this.f2781a);
            String str = this.f2782b;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put(AbsoluteConst.JSON_KEY_TITLE, str);
            String str3 = this.f2783c;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("coverUrl", str3);
            String str4 = this.f2784d;
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("desc", str4);
            jSONObject.put("categoryId", this.f2785e);
            String str5 = this.f2786f;
            if (str5 != null) {
                str2 = str5;
            }
            jSONObject.put("categoryName", str2);
            jSONObject.put("currentEpisode", this.f2787g);
            jSONObject.put("totalEpisodes", this.f2788h);
            jSONObject.put("groupId", this.f2789i);
            jSONObject.put("unlockIndex", this.f2790j);
            jSONObject.put("styleType", this.f2791k);
            jSONObject.put("duration", this.f2792l);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
