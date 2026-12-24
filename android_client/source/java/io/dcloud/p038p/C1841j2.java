package io.dcloud.p038p;

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.j2 */
/* loaded from: classes2.dex */
public class C1841j2 implements TypeEvaluator {

    /* renamed from: a */
    private C1828h2 f2086a;

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1828h2 evaluate(float f, C1828h2 c1828h2, C1828h2 c1828h22) {
        float f2 = c1828h2.f1970a;
        float f3 = f2 + ((c1828h22.f1970a - f2) * f);
        float f4 = c1828h2.f1971b;
        float f5 = f4 + ((c1828h22.f1971b - f4) * f);
        float f6 = c1828h2.f1972c;
        float f7 = f6 + ((c1828h22.f1972c - f6) * f);
        float f8 = c1828h2.f1973d;
        float f9 = f8 + (f * (c1828h22.f1973d - f8));
        C1828h2 c1828h23 = this.f2086a;
        if (c1828h23 == null) {
            this.f2086a = new C1828h2(f3, f5, f7, f9);
        } else {
            c1828h23.m2046a(f3, f5, f7, f9);
        }
        return this.f2086a;
    }
}
