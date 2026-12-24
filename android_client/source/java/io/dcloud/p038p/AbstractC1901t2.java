package io.dcloud.p038p;

import android.graphics.Matrix;
import android.graphics.RectF;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.t2 */
/* loaded from: classes2.dex */
public abstract class AbstractC1901t2 {

    /* renamed from: a */
    private static final Matrix f2381a = new Matrix();

    /* renamed from: a */
    public static int m2710a(int i) {
        int i2 = 1;
        for (int i3 = i; i3 > 1; i3 >>= 1) {
            i2 <<= 1;
        }
        return i2 != i ? i2 << 1 : i2;
    }

    /* renamed from: a */
    public static void m2713a(RectF rectF, RectF rectF2) {
        rectF2.offset(rectF.centerX() - rectF2.centerX(), rectF.centerY() - rectF2.centerY());
    }

    /* renamed from: b */
    public static C1828h2 m2717b(RectF rectF, RectF rectF2, float f, float f2) {
        C1828h2 c1828h2 = new C1828h2(0.0f, 0.0f, 1.0f, 0.0f);
        if (!rectF2.contains(rectF)) {
            if (rectF2.width() < rectF.width() && rectF2.height() < rectF.height()) {
                c1828h2.f1972c = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
            }
            RectF rectF3 = new RectF();
            Matrix matrix = f2381a;
            float f3 = c1828h2.f1972c;
            matrix.setScale(f3, f3, f, f2);
            matrix.mapRect(rectF3, rectF2);
            if (rectF3.width() < rectF.width()) {
                c1828h2.f1970a += rectF.centerX() - rectF3.centerX();
            } else {
                float f4 = rectF3.left;
                float f5 = rectF.left;
                if (f4 > f5) {
                    c1828h2.f1970a += f5 - f4;
                } else {
                    float f6 = rectF3.right;
                    float f7 = rectF.right;
                    if (f6 < f7) {
                        c1828h2.f1970a += f7 - f6;
                    }
                }
            }
            if (rectF3.height() < rectF.height()) {
                c1828h2.f1971b += rectF.centerY() - rectF3.centerY();
                return c1828h2;
            }
            float f8 = rectF3.top;
            float f9 = rectF.top;
            if (f8 > f9) {
                c1828h2.f1971b += f9 - f8;
                return c1828h2;
            }
            float f10 = rectF3.bottom;
            float f11 = rectF.bottom;
            if (f10 < f11) {
                c1828h2.f1971b += f11 - f10;
            }
        }
        return c1828h2;
    }

    /* renamed from: a */
    public static void m2714a(RectF rectF, RectF rectF2, float f) {
        m2715a(rectF, rectF2, f, f, f, f);
    }

    /* renamed from: a */
    public static void m2715a(RectF rectF, RectF rectF2, float f, float f2, float f3, float f4) {
        if (rectF.isEmpty() || rectF2.isEmpty()) {
            return;
        }
        if (rectF.width() < f + f3) {
            f = 0.0f;
            f3 = 0.0f;
        }
        if (rectF.height() < f2 + f4) {
            f2 = 0.0f;
            f4 = 0.0f;
        }
        float fMin = Math.min(((rectF.width() - f) - f3) / rectF2.width(), ((rectF.height() - f2) - f4) / rectF2.height());
        rectF2.set(0.0f, 0.0f, rectF2.width() * fMin, rectF2.height() * fMin);
        rectF2.offset((rectF.centerX() + ((f - f3) / 2.0f)) - rectF2.centerX(), (rectF.centerY() + ((f2 - f4) / 2.0f)) - rectF2.centerY());
    }

    /* renamed from: a */
    public static C1828h2 m2712a(RectF rectF, RectF rectF2, boolean z) {
        C1828h2 c1828h2 = new C1828h2(0.0f, 0.0f, 1.0f, 0.0f);
        if (!rectF2.contains(rectF) || z) {
            if (z || (rectF2.width() < rectF.width() && rectF2.height() < rectF.height())) {
                c1828h2.f1972c = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
            }
            RectF rectF3 = new RectF();
            Matrix matrix = f2381a;
            float f = c1828h2.f1972c;
            matrix.setScale(f, f, rectF2.centerX(), rectF2.centerY());
            matrix.mapRect(rectF3, rectF2);
            if (rectF3.width() < rectF.width()) {
                c1828h2.f1970a += rectF.centerX() - rectF3.centerX();
            } else {
                float f2 = rectF3.left;
                float f3 = rectF.left;
                if (f2 > f3) {
                    c1828h2.f1970a += f3 - f2;
                } else {
                    float f4 = rectF3.right;
                    float f5 = rectF.right;
                    if (f4 < f5) {
                        c1828h2.f1970a += f5 - f4;
                    }
                }
            }
            if (rectF3.height() < rectF.height()) {
                c1828h2.f1971b += rectF.centerY() - rectF3.centerY();
                return c1828h2;
            }
            float f6 = rectF3.top;
            float f7 = rectF.top;
            if (f6 > f7) {
                c1828h2.f1971b += f7 - f6;
                return c1828h2;
            }
            float f8 = rectF3.bottom;
            float f9 = rectF.bottom;
            if (f8 < f9) {
                c1828h2.f1971b += f9 - f8;
            }
        }
        return c1828h2;
    }

    /* renamed from: b */
    public static C1828h2 m2716b(RectF rectF, RectF rectF2) {
        C1828h2 c1828h2 = new C1828h2(0.0f, 0.0f, 1.0f, 0.0f);
        if (rectF.equals(rectF2)) {
            return c1828h2;
        }
        c1828h2.f1972c = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        RectF rectF3 = new RectF();
        Matrix matrix = f2381a;
        float f = c1828h2.f1972c;
        matrix.setScale(f, f, rectF2.centerX(), rectF2.centerY());
        matrix.mapRect(rectF3, rectF2);
        c1828h2.f1970a += rectF.centerX() - rectF3.centerX();
        c1828h2.f1971b += rectF.centerY() - rectF3.centerY();
        return c1828h2;
    }

    /* renamed from: a */
    public static C1828h2 m2711a(RectF rectF, RectF rectF2, float f, float f2) {
        C1828h2 c1828h2 = new C1828h2(0.0f, 0.0f, 1.0f, 0.0f);
        if (!rectF2.contains(rectF)) {
            if (rectF2.width() < rectF.width() || rectF2.height() < rectF.height()) {
                c1828h2.f1972c = Math.max(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
            }
            RectF rectF3 = new RectF();
            Matrix matrix = f2381a;
            float f3 = c1828h2.f1972c;
            matrix.setScale(f3, f3, f, f2);
            matrix.mapRect(rectF3, rectF2);
            float f4 = rectF3.left;
            float f5 = rectF.left;
            if (f4 > f5) {
                c1828h2.f1970a += f5 - f4;
            } else {
                float f6 = rectF3.right;
                float f7 = rectF.right;
                if (f6 < f7) {
                    c1828h2.f1970a += f7 - f6;
                }
            }
            float f8 = rectF3.top;
            float f9 = rectF.top;
            if (f8 > f9) {
                c1828h2.f1971b += f9 - f8;
                return c1828h2;
            }
            float f10 = rectF3.bottom;
            float f11 = rectF.bottom;
            if (f10 < f11) {
                c1828h2.f1971b += f11 - f10;
            }
        }
        return c1828h2;
    }
}
