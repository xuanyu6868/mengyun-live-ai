package com.alibaba.android.bindingx.core.internal;

/* loaded from: classes.dex */
class Vector3 {

    /* renamed from: x */
    double f64x;

    /* renamed from: y */
    double f65y;

    /* renamed from: z */
    double f66z;

    Vector3(double d, double d2, double d3) {
        this.f64x = d;
        this.f65y = d2;
        this.f66z = d3;
    }

    void set(double d, double d2, double d3) {
        this.f64x = d;
        this.f65y = d2;
        this.f66z = d3;
    }

    Vector3 applyQuaternion(Quaternion quaternion) {
        double d = this.f64x;
        double d2 = this.f65y;
        double d3 = this.f66z;
        double d4 = quaternion.f57x;
        double d5 = quaternion.f58y;
        double d6 = quaternion.f59z;
        double d7 = quaternion.f56w;
        double d8 = ((d7 * d) + (d5 * d3)) - (d6 * d2);
        double d9 = ((d7 * d2) + (d6 * d)) - (d4 * d3);
        double d10 = ((d7 * d3) + (d4 * d2)) - (d5 * d);
        double d11 = -d4;
        double d12 = ((d * d11) - (d2 * d5)) - (d3 * d6);
        double d13 = -d6;
        double d14 = -d5;
        this.f64x = (((d8 * d7) + (d12 * d11)) + (d9 * d13)) - (d10 * d14);
        this.f65y = (((d9 * d7) + (d12 * d14)) + (d10 * d11)) - (d8 * d13);
        this.f66z = (((d10 * d7) + (d12 * d13)) + (d8 * d14)) - (d9 * d11);
        return this;
    }
}
