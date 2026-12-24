package com.bun.miitmdid.p004c.p013j.p014b;

import android.database.ContentObserver;

/* renamed from: com.bun.miitmdid.c.j.b.c */
/* loaded from: classes.dex */
public class C0669c extends ContentObserver {

    /* renamed from: a */
    private String f223a;

    /* renamed from: b */
    private int f224b;

    /* renamed from: c */
    private C0668b f225c;

    public C0669c(C0668b c0668b, int i, String str) {
        super(null);
        this.f225c = c0668b;
        this.f224b = i;
        this.f223a = str;
    }

    @Override // android.database.ContentObserver
    public native void onChange(boolean z);
}
