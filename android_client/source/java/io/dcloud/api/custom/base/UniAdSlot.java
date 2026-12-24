package io.dcloud.api.custom.base;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class UniAdSlot {

    /* renamed from: a */
    private String f500a;

    /* renamed from: b */
    private int f501b = 0;

    /* renamed from: c */
    private int f502c = 0;

    /* renamed from: d */
    private int f503d = 3;

    /* renamed from: e */
    private String f504e;

    /* renamed from: f */
    private String f505f;

    public int getAdCount() {
        return this.f503d;
    }

    public String getExtra() {
        return this.f504e;
    }

    public int getHeight() {
        return this.f502c;
    }

    public String getSlotId() {
        return this.f500a;
    }

    public String getUserId() {
        return this.f505f;
    }

    public int getWidth() {
        return this.f501b;
    }

    public void setAdCount(int i) {
        this.f503d = i;
    }

    public void setExtra(String str) {
        this.f504e = str;
    }

    public void setHeight(int i) {
        this.f502c = i;
    }

    public void setSlotId(String str) {
        this.f500a = str;
    }

    public void setUserId(String str) {
        this.f505f = str;
    }

    public void setWidth(int i) {
        this.f501b = i;
    }

    public String toString() {
        return "UniAdSlot{slotId='" + this.f500a + "', width=" + this.f501b + ", height=" + this.f502c + ", adCount=" + this.f503d + ", extra='" + this.f504e + "', userId='" + this.f505f + "'}";
    }
}
