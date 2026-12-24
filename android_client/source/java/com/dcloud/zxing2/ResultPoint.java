package com.dcloud.zxing2;

import com.dcloud.zxing2.common.detector.MathUtils;
import com.taobao.weex.p022el.parse.Operators;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class ResultPoint {

    /* renamed from: x */
    private final float f251x;

    /* renamed from: y */
    private final float f252y;

    public ResultPoint(float f, float f2) {
        this.f251x = f;
        this.f252y = f2;
    }

    private static float crossProductZ(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3) {
        float f = resultPoint2.f251x;
        float f2 = resultPoint2.f252y;
        return ((resultPoint3.f251x - f) * (resultPoint.f252y - f2)) - ((resultPoint3.f252y - f2) * (resultPoint.f251x - f));
    }

    public static float distance(ResultPoint resultPoint, ResultPoint resultPoint2) {
        return MathUtils.distance(resultPoint.f251x, resultPoint.f252y, resultPoint2.f251x, resultPoint2.f252y);
    }

    public static void orderBestPatterns(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        float fDistance = distance(resultPointArr[0], resultPointArr[1]);
        float fDistance2 = distance(resultPointArr[1], resultPointArr[2]);
        float fDistance3 = distance(resultPointArr[0], resultPointArr[2]);
        if (fDistance2 >= fDistance && fDistance2 >= fDistance3) {
            resultPoint = resultPointArr[0];
            resultPoint2 = resultPointArr[1];
            resultPoint3 = resultPointArr[2];
        } else if (fDistance3 < fDistance2 || fDistance3 < fDistance) {
            resultPoint = resultPointArr[2];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[1];
        } else {
            resultPoint = resultPointArr[1];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[2];
        }
        if (crossProductZ(resultPoint2, resultPoint, resultPoint3) < 0.0f) {
            ResultPoint resultPoint4 = resultPoint3;
            resultPoint3 = resultPoint2;
            resultPoint2 = resultPoint4;
        }
        resultPointArr[0] = resultPoint2;
        resultPointArr[1] = resultPoint;
        resultPointArr[2] = resultPoint3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ResultPoint) {
            ResultPoint resultPoint = (ResultPoint) obj;
            if (this.f251x == resultPoint.f251x && this.f252y == resultPoint.f252y) {
                return true;
            }
        }
        return false;
    }

    public final float getX() {
        return this.f251x;
    }

    public final float getY() {
        return this.f252y;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f251x) * 31) + Float.floatToIntBits(this.f252y);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(25);
        sb.append(Operators.BRACKET_START);
        sb.append(this.f251x);
        sb.append(Operators.ARRAY_SEPRATOR);
        sb.append(this.f252y);
        sb.append(Operators.BRACKET_END);
        return sb.toString();
    }
}
