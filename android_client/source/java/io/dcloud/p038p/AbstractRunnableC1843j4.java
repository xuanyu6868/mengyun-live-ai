package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.p038p.C1791c0;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.j4 */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC1843j4 extends AbstractC1938z3 implements Runnable {

    /* renamed from: b */
    protected DCloudAOLSlot f2089b;

    /* renamed from: c */
    protected final Activity f2090c;

    /* renamed from: d */
    protected int f2091d;

    /* renamed from: e */
    private C1791c0.c f2092e;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.j4$a */
    class a extends C1791c0.c {
        a(String str) {
            super(str);
        }

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1797a(JSONObject jSONObject) {
            AbstractRunnableC1843j4.this.m2237a(jSONObject);
        }

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1796a(int i, String str) {
            AbstractRunnableC1843j4.this.m2238b(i, str);
        }
    }

    public AbstractRunnableC1843j4(Activity activity) {
        this.f2090c = activity;
    }

    /* renamed from: d */
    private void m2232d() {
        if (this.f2092e == null) {
            this.f2092e = new a(this.f2089b.getAdpid());
        }
        C1791c0.m1780a().m1792a(this.f2090c, mo2239c(), this.f2092e);
    }

    /* renamed from: a */
    protected abstract void mo2233a(int i, String str);

    /* renamed from: a */
    protected abstract void mo2235a(C1905u0 c1905u0);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m2236a(DCloudAOLSlot dCloudAOLSlot) {
        this.f2089b = dCloudAOLSlot;
        dCloudAOLSlot.setType(this.f2091d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m2238b(int i, String str) {
        mo2233a(i, str);
    }

    /* renamed from: c */
    protected int mo2239c() {
        return 2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1893s0.m2671d().m2680f();
        m2232d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m2237a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            mo2235a(new C1905u0().m2725a(jSONObject, mo2239c()));
        } else {
            mo2233a(-5001, AOLErrorUtil.getErrorMsg(-5001));
        }
    }

    /* renamed from: a */
    protected void m2234a(C1791c0.c cVar) {
        this.f2092e = cVar;
    }
}
