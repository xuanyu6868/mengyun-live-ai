package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.sdk.core.module.DCBaseAOL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.d1 */
/* loaded from: classes2.dex */
public class C1799d1 extends C1852l1 {
    public C1799d1(Activity activity) {
        super(activity, 10);
    }

    @Override // io.dcloud.p038p.C1852l1
    /* renamed from: f */
    protected List mo1853f(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1792c1((DCBaseAOL) it.next(), mo2260a()));
            }
        }
        return arrayList;
    }
}
