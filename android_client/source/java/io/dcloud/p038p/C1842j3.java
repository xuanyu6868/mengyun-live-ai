package io.dcloud.p038p;

import android.app.Application;
import io.dcloud.common.DHInterface.IConfusionMgr;
import io.dcloud.common.DHInterface.INativeAppInfo;
import java.lang.ref.SoftReference;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.j3 */
/* loaded from: classes2.dex */
public class C1842j3 implements INativeAppInfo {

    /* renamed from: a */
    private IConfusionMgr f2087a;

    /* renamed from: b */
    private SoftReference f2088b;

    public C1842j3(Application application) {
        m2230a(application);
        m2231a(this.f2087a);
    }

    /* renamed from: a */
    private void m2230a(Application application) {
        this.f2088b = new SoftReference(application);
    }

    @Override // io.dcloud.common.DHInterface.INativeAppInfo
    public Application getApplication() {
        SoftReference softReference = this.f2088b;
        if (softReference != null) {
            return (Application) softReference.get();
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.INativeAppInfo
    public IConfusionMgr getCofusionMgr() {
        return this.f2087a;
    }

    /* renamed from: a */
    private void m2231a(IConfusionMgr iConfusionMgr) {
        if (iConfusionMgr == null) {
            iConfusionMgr = C1839j0.m2209c();
        }
        this.f2087a = iConfusionMgr;
    }
}
