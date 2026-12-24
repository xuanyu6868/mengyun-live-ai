package com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.database.Cursor;

/* renamed from: com.meizu.flyme.openidsdk.b */
/* loaded from: classes.dex */
public class C0902b {

    /* renamed from: g */
    public static volatile C0902b f320g;

    /* renamed from: h */
    public static boolean f321h;

    /* renamed from: e */
    public Boolean f326e;

    /* renamed from: f */
    public BroadcastReceiver f327f;

    /* renamed from: a */
    public OpenId f322a = new OpenId("udid");

    /* renamed from: b */
    public OpenId f323b = new OpenId("oaid");

    /* renamed from: d */
    public OpenId f325d = new OpenId("vaid");

    /* renamed from: c */
    public OpenId f324c = new OpenId("aaid");

    /* renamed from: a */
    public static native ValueData m684a(Cursor cursor);

    /* renamed from: a */
    public static final native C0902b m685a();

    /* renamed from: b */
    public static native void m686b(String str);

    /* renamed from: a */
    public native OpenId m687a(String str);

    /* renamed from: a */
    public final native String m688a(Context context, OpenId openId);

    /* renamed from: a */
    public final native synchronized void m689a(Context context);

    /* renamed from: a */
    public final native boolean m690a(Context context, boolean z);
}
