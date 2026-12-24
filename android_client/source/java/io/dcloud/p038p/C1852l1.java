package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.l1 */
/* loaded from: classes2.dex */
public class C1852l1 extends C1939z4 {

    /* renamed from: C */
    protected InterfaceC1779a2 f2165C;

    public C1852l1(Activity activity, int i) {
        super(activity, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m2389e(int i, String str, JSONArray jSONArray) {
        InterfaceC1779a2 interfaceC1779a2 = this.f2165C;
        if (interfaceC1779a2 != null) {
            interfaceC1779a2.onError(i, str, jSONArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m2390g(List list) {
        InterfaceC1779a2 interfaceC1779a2 = this.f2165C;
        if (interfaceC1779a2 != null) {
            interfaceC1779a2.onLoaded(list);
        }
    }

    /* renamed from: a */
    public void m2391a(DCloudAOLSlot dCloudAOLSlot, InterfaceC1779a2 interfaceC1779a2) {
        super.m3023h();
        m2236a(dCloudAOLSlot);
        this.f2165C = interfaceC1779a2;
        AbstractC1787b3.m1766a().post(this);
        this.f1696w = true;
    }

    @Override // io.dcloud.p038p.C1939z4
    /* renamed from: d */
    protected void mo2392d(final int i, final String str, final JSONArray jSONArray) {
        AbstractC1801d3.m1863b("uniAd-loadError", "code:" + i + ";message:" + str + ";detail:" + String.valueOf(jSONArray));
        if (mo2898g()) {
            m2896e();
        }
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.l1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2389e(i, str, jSONArray);
            }
        });
    }

    /* renamed from: f */
    protected List mo1853f(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1846k1((DCBaseAOL) it.next(), mo2260a()));
            }
        }
        return arrayList;
    }

    @Override // io.dcloud.p038p.C1939z4
    /* renamed from: e */
    protected void mo2393e(List list) {
        if (mo2898g()) {
            m2896e();
        }
        final List listMo1853f = mo1853f(list);
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.l1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2390g(listMo1853f);
            }
        });
    }
}
