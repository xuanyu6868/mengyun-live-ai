package io.dcloud.p038p;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import io.dcloud.sdk.base.entry.AdData;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.w2 */
/* loaded from: classes2.dex */
public abstract class AbstractC1919w2 {

    /* renamed from: a */
    protected c f2432a;

    /* renamed from: b */
    private Context f2433b;

    /* renamed from: c */
    protected String f2434c;

    /* renamed from: d */
    protected AdData f2435d;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.w2$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f2436a;

        /* renamed from: b */
        final /* synthetic */ String f2437b;

        a(int i, String str) {
            this.f2436a = i;
            this.f2437b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1919w2.this.f2432a.onError(this.f2436a, this.f2437b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.w2$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1919w2.this.f2432a.mo2783l();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.w2$c */
    public interface c {
        /* renamed from: a */
        void mo2779a(int i, String str);

        /* renamed from: j */
        void mo2781j();

        /* renamed from: k */
        void mo2782k();

        /* renamed from: l */
        void mo2783l();

        void onAdClicked();

        void onAdShow();

        void onError(int i, String str);
    }

    public AbstractC1919w2(c cVar, Context context, String str) {
        this.f2432a = cVar;
        this.f2433b = context;
        this.f2434c = str;
    }

    /* renamed from: a */
    public void m2815a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            m2814a(60010, "广告容器不可见");
        } else if (this.f2435d == null) {
            m2814a(60005, "数据解析失败");
        } else {
            new ViewOnClickListenerC1879p4(viewGroup.getContext(), this.f2432a, this.f2435d).m2596a(viewGroup);
        }
    }

    /* renamed from: b */
    public Context m2816b() {
        return this.f2433b;
    }

    /* renamed from: a */
    protected void m2814a(int i, String str) {
        if (this.f2432a != null) {
            new Handler(Looper.getMainLooper()).post(new a(i, str));
        }
    }

    /* renamed from: a */
    protected void m2813a() {
        if (this.f2432a != null) {
            new Handler(Looper.getMainLooper()).post(new b());
        }
    }
}
