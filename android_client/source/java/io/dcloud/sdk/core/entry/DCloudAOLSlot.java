package io.dcloud.sdk.core.entry;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
@Deprecated
/* loaded from: classes2.dex */
public class DCloudAOLSlot {

    /* renamed from: a */
    private String f2800a;

    /* renamed from: b */
    private final String f2801b;

    /* renamed from: c */
    private final String f2802c;

    /* renamed from: d */
    private JSONObject f2803d;

    /* renamed from: e */
    private final int f2804e;

    /* renamed from: f */
    private final boolean f2805f;

    /* renamed from: g */
    private int f2806g;

    /* renamed from: h */
    private final String f2807h;

    /* renamed from: i */
    private String f2808i;

    /* renamed from: j */
    private final int f2809j;

    /* renamed from: k */
    private final int f2810k;

    /* renamed from: l */
    private int f2811l;

    /* renamed from: m */
    private DramaConfig f2812m;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static final class Builder {

        /* renamed from: a */
        private String f2813a;

        /* renamed from: b */
        private String f2814b;

        /* renamed from: c */
        private String f2815c;

        /* renamed from: e */
        private int f2817e;

        /* renamed from: f */
        private int f2818f;

        /* renamed from: j */
        private DramaConfig f2822j;

        /* renamed from: d */
        private int f2816d = 3;

        /* renamed from: g */
        private boolean f2819g = false;

        /* renamed from: h */
        private final int f2820h = 1;

        /* renamed from: i */
        private String f2821i = "";

        public Builder adpid(String str) {
            this.f2813a = str;
            return this;
        }

        public DCloudAOLSlot build() {
            return new DCloudAOLSlot(this);
        }

        public Builder count(int i) {
            this.f2816d = i;
            return this;
        }

        public Builder extra(String str) {
            this.f2815c = str;
            return this;
        }

        public Builder height(int i) {
            this.f2818f = i;
            return this;
        }

        public Builder setDramaConfig(DramaConfig dramaConfig) {
            this.f2822j = dramaConfig;
            return this;
        }

        public Builder setEI(String str) {
            this.f2821i = str;
            return this;
        }

        public Builder setVideoSoundEnable(boolean z) {
            this.f2819g = z;
            return this;
        }

        public Builder userId(String str) {
            this.f2814b = str;
            return this;
        }

        public Builder width(int i) {
            this.f2817e = i;
            return this;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static class DramaConfig {

        /* renamed from: a */
        private int f2823a = 1;

        /* renamed from: b */
        private int f2824b = 1;

        public int getFreeCount() {
            return this.f2823a;
        }

        public int getLockCount() {
            return this.f2824b;
        }

        public void setFreeCount(int i) {
            this.f2823a = i;
            if (i > 20) {
                this.f2823a = 20;
            }
        }

        public void setLockCount(int i) {
            this.f2824b = i;
            if (i > 10) {
                this.f2824b = 10;
            }
        }
    }

    public String getAdpid() {
        return this.f2800a;
    }

    public JSONObject getConfig() {
        return this.f2803d;
    }

    public int getCount() {
        return this.f2804e;
    }

    public DramaConfig getDramaConfig() {
        return this.f2812m;
    }

    public String getEI() {
        return this.f2807h;
    }

    public String getExt() {
        return this.f2802c;
    }

    public String getExtra() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("extra", this.f2802c);
            jSONObject.put("ruu", this.f2808i);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public int getHeight() {
        return this.f2810k;
    }

    public int getOrientation() {
        return this.f2806g;
    }

    public int getType() {
        return this.f2811l;
    }

    public String getUserId() {
        return this.f2801b;
    }

    public int getWidth() {
        return this.f2809j;
    }

    public boolean isVideoSoundEnable() {
        return this.f2805f;
    }

    public void setAdpid(String str) {
        this.f2800a = str;
    }

    public void setConfig(JSONObject jSONObject) {
        this.f2803d = jSONObject;
    }

    public void setRID(String str) {
        this.f2808i = str;
    }

    public void setType(int i) {
        this.f2811l = i;
    }

    private DCloudAOLSlot(Builder builder) {
        this.f2806g = 1;
        this.f2811l = -1;
        this.f2800a = builder.f2813a;
        this.f2801b = builder.f2814b;
        this.f2802c = builder.f2815c;
        this.f2804e = builder.f2816d > 0 ? Math.min(builder.f2816d, 3) : 3;
        this.f2809j = builder.f2817e;
        this.f2810k = builder.f2818f;
        this.f2806g = 1;
        this.f2805f = builder.f2819g;
        this.f2807h = builder.f2821i;
        this.f2812m = builder.f2822j;
    }
}
