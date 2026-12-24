package io.dcloud.sdk.core.p039v3.p041dw;

import android.app.Activity;
import io.dcloud.p038p.C1799d1;
import io.dcloud.p038p.C1846k1;
import io.dcloud.p038p.InterfaceC1779a2;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.p039v3.base.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCDrawAOLLoader extends DCBaseAOL {

    /* renamed from: b */
    protected C1799d1 f2868b;

    public DCDrawAOLLoader(Activity activity) {
        super(activity);
        this.f2868b = new C1799d1(activity);
    }

    public void load(DCloudAOLSlot dCloudAOLSlot, final DCDrawAOLLoadListener dCDrawAOLLoadListener) {
        if (getContext() != null && dCloudAOLSlot != null) {
            this.f2868b.m2391a(dCloudAOLSlot, new InterfaceC1779a2() { // from class: io.dcloud.sdk.core.v3.dw.DCDrawAOLLoader.1
                @Override // io.dcloud.p038p.InterfaceC1779a2
                public void onError(int i, String str, JSONArray jSONArray) {
                    DCDrawAOLLoadListener dCDrawAOLLoadListener2 = dCDrawAOLLoadListener;
                    if (dCDrawAOLLoadListener2 != null) {
                        dCDrawAOLLoadListener2.onError(i, str, jSONArray);
                    }
                }

                @Override // io.dcloud.p038p.InterfaceC1779a2
                public void onLoaded(List<C1846k1> list) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<C1846k1> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new DCDrawAOL(it.next()));
                    }
                    DCDrawAOLLoadListener dCDrawAOLLoadListener2 = dCDrawAOLLoadListener;
                    if (dCDrawAOLLoadListener2 != null) {
                        dCDrawAOLLoadListener2.onDrawAOLLoad(arrayList);
                    }
                }
            });
        } else if (dCDrawAOLLoadListener != null) {
            dCDrawAOLLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
        }
    }
}
