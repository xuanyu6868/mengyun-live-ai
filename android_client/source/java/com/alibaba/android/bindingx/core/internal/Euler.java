package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;

/* loaded from: classes.dex */
class Euler {
    private static final String DEFAULT_ORDER = "XYZ";
    String order;
    boolean isEuler = true;

    /* renamed from: x */
    double f49x = 0.0d;

    /* renamed from: y */
    double f50y = 0.0d;

    /* renamed from: z */
    double f51z = 0.0d;

    Euler() {
    }

    void setValue(double d, double d2, double d3, String str) {
        this.f49x = d;
        this.f50y = d2;
        this.f51z = d3;
        if (TextUtils.isEmpty(str)) {
            str = DEFAULT_ORDER;
        }
        this.order = str;
    }
}
