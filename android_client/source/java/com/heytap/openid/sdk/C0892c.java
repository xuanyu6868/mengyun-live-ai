package com.heytap.openid.sdk;

import android.content.Context;
import android.content.ServiceConnection;
import com.heytap.openid.InterfaceC0889a;

/* renamed from: com.heytap.openid.sdk.c */
/* loaded from: classes.dex */
public class C0892c {

    /* renamed from: a */
    public InterfaceC0889a f304a = null;

    /* renamed from: b */
    public String f305b = null;

    /* renamed from: c */
    public String f306c = null;

    /* renamed from: d */
    public final Object f307d = new Object();

    /* renamed from: e */
    public ServiceConnection f308e = new ServiceConnectionC0891b(this);

    /* renamed from: com.heytap.openid.sdk.c$a */
    private static class a {

        /* renamed from: a */
        public static final C0892c f309a = new C0892c(null);
    }

    public /* synthetic */ C0892c(ServiceConnectionC0891b serviceConnectionC0891b) {
    }

    /* renamed from: a */
    public native synchronized String m669a(Context context, String str);

    /* renamed from: a */
    public native boolean m670a(Context context);

    /* renamed from: b */
    public final native String m671b(Context context, String str);
}
