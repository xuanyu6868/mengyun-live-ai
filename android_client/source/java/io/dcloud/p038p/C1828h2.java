package io.dcloud.p038p;

import com.taobao.weex.p022el.parse.Operators;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.h2 */
/* loaded from: classes2.dex */
public class C1828h2 {

    /* renamed from: a */
    public float f1970a;

    /* renamed from: b */
    public float f1971b;

    /* renamed from: c */
    public float f1972c;

    /* renamed from: d */
    public float f1973d;

    public C1828h2(float f, float f2, float f3, float f4) {
        this.f1970a = f;
        this.f1971b = f2;
        this.f1972c = f3;
        this.f1973d = f4;
    }

    /* renamed from: a */
    public void m2046a(float f, float f2, float f3, float f4) {
        this.f1970a = f;
        this.f1971b = f2;
        this.f1972c = f3;
        this.f1973d = f4;
    }

    public String toString() {
        return "IMGHoming{x=" + this.f1970a + ", y=" + this.f1971b + ", scale=" + this.f1972c + ", rotate=" + this.f1973d + Operators.BLOCK_END;
    }

    /* renamed from: a */
    public void m2047a(C1828h2 c1828h2) {
        this.f1972c *= c1828h2.f1972c;
        this.f1970a -= c1828h2.f1970a;
        this.f1971b -= c1828h2.f1971b;
    }

    /* renamed from: a */
    public static boolean m2045a(C1828h2 c1828h2, C1828h2 c1828h22) {
        return Float.compare(c1828h2.f1973d, c1828h22.f1973d) != 0;
    }
}
