package io.dcloud.p038p;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import io.dcloud.p038p.C1929y0;
import io.dcloud.sdk.base.entry.AdData;
import io.dcloud.sdk.base.entry.C1967a;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.m4 */
/* loaded from: classes2.dex */
public class C1861m4 {

    /* renamed from: a */
    private static int f2184a = 1;

    /* renamed from: b */
    private static C1929y0 f2185b;

    /* renamed from: c */
    private static SharedPreferences f2186c;

    /* renamed from: d */
    private static C1861m4 f2187d;

    /* renamed from: e */
    private static Map f2188e = new ConcurrentHashMap();

    C1861m4() {
    }

    /* renamed from: a */
    private C1929y0 m2466a(Context context) {
        if (f2185b == null) {
            synchronized (C1861m4.class) {
                if (f2185b == null) {
                    try {
                        f2185b = C1929y0.m2921a(new File(context.getFilesDir(), "dcloudcache"), f2184a, 1, 10240L);
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return f2185b;
    }

    /* renamed from: c */
    private static void m2468c(Context context) {
        if (f2186c == null) {
            synchronized (C1861m4.class) {
                if (f2186c == null) {
                    f2186c = context.getSharedPreferences("dcloudcache", 0);
                }
            }
        }
    }

    /* renamed from: b */
    public Map m2471b(Context context) {
        m2468c(context);
        Map<String, ?> all = f2186c.getAll();
        if (all != null) {
            for (String str : all.keySet()) {
                if (!TextUtils.isEmpty(str) && !f2188e.containsKey(str)) {
                    C1967a c1967a = new C1967a(str);
                    c1967a.m3174a((String) all.get(str));
                    f2188e.put(str, c1967a);
                }
            }
        }
        return f2188e;
    }

    /* renamed from: a */
    public static C1861m4 m2465a() {
        if (f2187d == null) {
            synchronized (C1861m4.class) {
                if (f2187d == null) {
                    f2187d = new C1861m4();
                    f2188e.clear();
                }
            }
        }
        return f2187d;
    }

    /* renamed from: b */
    public void m2472b(Context context, String str) {
        f2188e.remove(str);
        m2468c(context);
        SharedPreferences.Editor editorEdit = f2186c.edit();
        editorEdit.remove(str);
        editorEdit.apply();
        try {
            m2466a(context).m2946d(str);
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    private void m2467a(Context context, String str, String str2) {
        m2468c(context);
        SharedPreferences.Editor editorEdit = f2186c.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* renamed from: a */
    public void m2470a(Context context, AdData adData, String str) throws IOException {
        C1967a c1967a = new C1967a(adData.m3160k());
        c1967a.m3174a(adData.m3157h());
        c1967a.m3173a(adData);
        f2188e.put(adData.m3160k(), c1967a);
        try {
            m2467a(context, adData.m3160k(), adData.m3157h());
            C1929y0.c cVarM2943a = m2466a(context).m2943a(adData.m3160k());
            OutputStream outputStreamM2951a = cVarM2943a.m2951a(0);
            outputStreamM2951a.write(str.getBytes());
            outputStreamM2951a.close();
            cVarM2943a.m2953b();
            m2466a(context).flush();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public String m2469a(Context context, String str) {
        try {
            return m2466a(context).m2944b(str).getString(0);
        } catch (Exception unused) {
            return null;
        }
    }
}
