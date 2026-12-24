package io.dcloud.p038p;

import android.text.TextUtils;
import com.taobao.weex.p022el.parse.Operators;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.s2 */
/* loaded from: classes2.dex */
public class C1895s2 {

    /* renamed from: a */
    private String f2374a;

    /* renamed from: b */
    private int f2375b;

    /* renamed from: c */
    private int f2376c;

    public C1895s2(String str, int i, int i2) {
        this.f2374a = str;
        this.f2375b = i;
        this.f2376c = i2;
    }

    /* renamed from: a */
    public int m2685a() {
        return this.f2376c;
    }

    /* renamed from: b */
    public int m2686b() {
        return this.f2375b;
    }

    /* renamed from: c */
    public String m2687c() {
        return this.f2374a;
    }

    /* renamed from: d */
    public boolean m2688d() {
        return TextUtils.isEmpty(this.f2374a);
    }

    public String toString() {
        return "IMGText{text='" + this.f2374a + "', color=" + this.f2375b + Operators.BLOCK_END;
    }
}
