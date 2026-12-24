package io.dcloud.p038p;

import android.content.Context;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.z0 */
/* loaded from: classes2.dex */
public class RunnableC1935z0 implements Runnable {

    /* renamed from: a */
    private a f2570a;

    /* renamed from: b */
    private Context f2571b;

    /* renamed from: c */
    private String f2572c;

    /* renamed from: d */
    private String f2573d;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.z0$a */
    public interface a {
        /* renamed from: a */
        void mo3000a(RunnableC1935z0 runnableC1935z0);

        /* renamed from: b */
        void mo3001b(RunnableC1935z0 runnableC1935z0);
    }

    /* renamed from: a */
    public void m2996a(Context context, String str, String str2) {
        this.f2571b = context;
        this.f2572c = str;
        this.f2573d = str2;
    }

    /* renamed from: b */
    public String m2998b() {
        return this.f2573d;
    }

    /* renamed from: c */
    public String m2999c() {
        return this.f2572c;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        InputStream inputStreamM2454a = AbstractC1860m3.m2454a(this.f2572c, HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT, true, new String[1]);
        a aVar = this.f2570a;
        if (aVar != null) {
            if (inputStreamM2454a == null) {
                aVar.mo3001b(this);
            } else {
                AbstractC1917w0.m2802a(inputStreamM2454a, this.f2573d);
                this.f2570a.mo3000a(this);
            }
        }
    }

    /* renamed from: a */
    public void m2997a(a aVar) {
        this.f2570a = aVar;
    }

    /* renamed from: a */
    public Context m2995a() {
        return this.f2571b;
    }
}
