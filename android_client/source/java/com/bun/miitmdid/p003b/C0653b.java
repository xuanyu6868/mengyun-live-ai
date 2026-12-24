package com.bun.miitmdid.p003b;

import android.content.Context;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bun.miitmdid.b.b */
/* loaded from: classes.dex */
public class C0653b {

    /* renamed from: h */
    private static boolean f140h;

    /* renamed from: a */
    private String f141a = null;

    /* renamed from: b */
    private b f142b = null;

    /* renamed from: c */
    private Object f143c = null;

    /* renamed from: d */
    private Map<String, String> f144d = new HashMap();

    /* renamed from: e */
    private Map<String, String> f145e = new HashMap();

    /* renamed from: f */
    private Map<String, String> f146f = new HashMap();

    /* renamed from: g */
    private String f147g = "GET";

    /* renamed from: com.bun.miitmdid.b.b$a */
    class a extends AsyncTask<Void, Void, c> {

        /* renamed from: a */
        C0653b f148a;

        a() {
            this.f148a = C0653b.this;
        }

        /* renamed from: a */
        protected native c m465a(Void... voidArr);

        /* renamed from: a */
        protected native void m466a(c cVar);

        @Override // android.os.AsyncTask
        protected native /* bridge */ /* synthetic */ c doInBackground(Void[] voidArr);

        @Override // android.os.AsyncTask
        protected native /* bridge */ /* synthetic */ void onPostExecute(c cVar);
    }

    /* renamed from: com.bun.miitmdid.b.b$b */
    public interface b {
        /* renamed from: a */
        void mo467a(Exception exc, int i, String str);
    }

    /* renamed from: com.bun.miitmdid.b.b$c */
    private class c {

        /* renamed from: a */
        private String f150a;

        /* renamed from: b */
        private int f151b;

        /* renamed from: c */
        private Exception f152c;

        public c(C0653b c0653b, String str, Exception exc, int i) {
            this.f150a = str;
            this.f152c = exc;
            this.f151b = i;
        }

        /* renamed from: a */
        static native /* synthetic */ Exception m468a(c cVar);

        /* renamed from: b */
        static native /* synthetic */ int m469b(c cVar);

        /* renamed from: c */
        static native /* synthetic */ String m470c(c cVar);
    }

    private C0653b(Context context) {
    }

    /* renamed from: a */
    public static native C0653b m449a(Context context);

    /* renamed from: a */
    static native /* synthetic */ String m450a(C0653b c0653b);

    /* renamed from: a */
    private native void m451a(HttpURLConnection httpURLConnection);

    /* renamed from: b */
    private native c m452b();

    /* renamed from: b */
    static native /* synthetic */ c m453b(C0653b c0653b);

    /* renamed from: b */
    private static native void m454b(String str);

    /* renamed from: c */
    private native c m455c();

    /* renamed from: c */
    static native /* synthetic */ c m456c(C0653b c0653b);

    /* renamed from: d */
    static native /* synthetic */ b m457d(C0653b c0653b);

    /* renamed from: d */
    private native String m458d();

    /* renamed from: a */
    public native C0653b m459a();

    /* renamed from: a */
    public native C0653b m460a(b bVar);

    /* renamed from: a */
    public native C0653b m461a(Object obj);

    /* renamed from: a */
    public native C0653b m462a(String str);

    /* renamed from: a */
    public native C0653b m463a(String str, String str2);

    /* renamed from: a */
    public native C0653b m464a(Map<String, String> map);
}
