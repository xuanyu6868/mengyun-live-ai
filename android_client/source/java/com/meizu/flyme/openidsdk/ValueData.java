package com.meizu.flyme.openidsdk;

/* loaded from: classes.dex */
public class ValueData {

    /* renamed from: a */
    public String f317a;

    /* renamed from: b */
    public int f318b;

    /* renamed from: c */
    public long f319c = System.currentTimeMillis() + 86400000;

    public ValueData(String str, int i) {
        this.f317a = str;
        this.f318b = i;
    }

    public native String toString();
}
