package io.dcloud.p038p;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.i2 */
/* loaded from: classes2.dex */
public class C1835i2 extends ValueAnimator {

    /* renamed from: a */
    private boolean f2053a = false;

    /* renamed from: b */
    private C1841j2 f2054b;

    public C1835i2() {
        setInterpolator(new AccelerateDecelerateInterpolator());
    }

    /* renamed from: a */
    public void m2190a(C1828h2 c1828h2, C1828h2 c1828h22) {
        setObjectValues(c1828h2, c1828h22);
        this.f2053a = C1828h2.m2045a(c1828h2, c1828h22);
    }

    @Override // android.animation.ValueAnimator
    public void setObjectValues(Object... objArr) {
        super.setObjectValues(objArr);
        if (this.f2054b == null) {
            this.f2054b = new C1841j2();
        }
        setEvaluator(this.f2054b);
    }

    /* renamed from: a */
    public boolean m2191a() {
        return this.f2053a;
    }
}
