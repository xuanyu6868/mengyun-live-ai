package io.dcloud.p038p;

import android.graphics.RectF;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.d2 */
/* loaded from: classes2.dex */
public interface InterfaceC1800d2 {

    /* renamed from: a */
    public static final float[] f1702a = {0.0f, 1.0f, 0.33f, 0.66f};

    /* renamed from: b */
    public static final float[] f1703b = {0.0f, 3.0f, -3.0f};

    /* renamed from: c */
    public static final float[] f1704c = {0.0f, 48.0f, -48.0f};

    /* renamed from: d */
    public static final byte[] f1705d = {8, 8, 9, 8, 6, 8, 4, 8, 4, 8, 4, 1, 4, 10, 4, 8, 4, 4, 6, 4, 9, 4, 8, 4, 8, 4, 8, 6, 8, 9, 8, 8};

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.d2$a */
    public enum a {
        LEFT(1),
        RIGHT(2),
        TOP(4),
        BOTTOM(8),
        LEFT_TOP(5),
        RIGHT_TOP(6),
        LEFT_BOTTOM(9),
        RIGHT_BOTTOM(10);


        /* renamed from: j */
        static final int[] f1714j = {1, -1};

        /* renamed from: a */
        int f1716a;

        a(int i) {
            this.f1716a = i;
        }

        /* renamed from: a */
        public void m1859a(RectF rectF, RectF rectF2, float f, float f2, float[] fArr, boolean z) {
            float fAbs;
            float fHeight;
            float fAbs2;
            int i;
            float[] fArrM1857a = m1857a(rectF, 0.0f, 0.0f);
            float[] fArrM1857a2 = m1857a(rectF2, 150.72f, 150.72f);
            float[] fArrM1857a3 = m1857a(rectF2, 0.0f, 0.0f);
            int i2 = this.f1716a;
            if (z) {
                fArrM1857a2 = m1857a(rectF2, 150.72f, (150.72f / fArr[0]) * fArr[1]);
                int[] iArr = {(int) (Math.abs(f) / f), (int) (Math.abs(f2) / f2)};
                int i3 = this.f1716a;
                if (i3 == 4) {
                    rectF2.top += f2;
                    fAbs = iArr[1] * Math.abs(rectF2.width() - ((rectF2.height() / fArr[1]) * fArr[0]));
                    fHeight = f2;
                    i2 = 5;
                } else if (i3 == 8) {
                    rectF2.bottom += f2;
                    fAbs = iArr[1] * Math.abs(rectF2.width() - ((rectF2.height() / fArr[1]) * fArr[0]));
                    fHeight = f2;
                    i2 = 10;
                } else {
                    if (i3 == 1) {
                        i2 = 5;
                    }
                    if (i3 == 2) {
                        i2 = 10;
                    }
                    if ((i2 & 2) != 0) {
                        rectF2.right += f;
                    } else if ((i2 & 1) != 0) {
                        rectF2.left += f;
                    }
                    fHeight = rectF2.height() - ((rectF2.width() / fArr[0]) * fArr[1]);
                    if (i2 == 5 || i2 == 10) {
                        fAbs2 = Math.abs(fHeight);
                        i = iArr[0];
                    } else {
                        if (i2 == 6 || i2 == 9) {
                            fAbs2 = Math.abs(fHeight);
                            i = -iArr[0];
                        }
                        fAbs = f;
                    }
                    fHeight = i * fAbs2;
                    fAbs = f;
                }
            } else {
                fAbs = f;
                fHeight = f2;
            }
            float[] fArr2 = {fAbs, 0.0f, fHeight};
            int i4 = 0;
            for (int i5 = 4; i4 < i5; i5 = 4) {
                if (((1 << i4) & i2) != 0) {
                    int i6 = f1714j[i4 & 1];
                    float f3 = i6;
                    fArrM1857a3[i4] = f3 * m1854a((fArrM1857a3[i4] + fArr2[i4 & 2]) * f3, f3 * fArrM1857a[i4], fArrM1857a2[i6 + i4] * f3);
                }
                i4++;
            }
            rectF2.set(fArrM1857a3[0], fArrM1857a3[2], fArrM1857a3[1], fArrM1857a3[3]);
        }

        /* renamed from: a */
        public static float m1854a(float f, float f2, float f3) {
            return Math.min(Math.max(f, f2), f3);
        }

        /* renamed from: a */
        public static float[] m1857a(RectF rectF, float f, float f2) {
            return new float[]{rectF.left + f, rectF.right - f, rectF.top + f2, rectF.bottom - f2};
        }

        /* renamed from: a */
        public static boolean m1856a(RectF rectF, float f, float f2, float f3) {
            return rectF.left + f < f2 && rectF.right - f > f2 && rectF.top + f < f3 && rectF.bottom - f > f3;
        }

        /* renamed from: a */
        public static a m1855a(int i) {
            for (a aVar : values()) {
                if (aVar.f1716a == i) {
                    return aVar;
                }
            }
            return null;
        }
    }
}
