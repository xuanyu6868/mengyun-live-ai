package io.dcloud.sdk.core.p039v3.p042fd;

import android.app.Activity;
import io.dcloud.p038p.C1846k1;
import io.dcloud.p038p.C1852l1;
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
public class DCFeedAOLLoader extends DCBaseAOL {

    /* renamed from: b */
    protected C1852l1 f2901b;

    public DCFeedAOLLoader(Activity activity) {
        super(activity);
    }

    public void initLoader() {
        if (this.f2901b == null) {
            this.f2901b = new C1852l1(getContext(), 4);
        }
    }

    public void load(DCloudAOLSlot dCloudAOLSlot, final DCFeedAOLLoadListener dCFeedAOLLoadListener) {
        if (getContext() != null && dCloudAOLSlot != null) {
            initLoader();
            this.f2901b.m2391a(dCloudAOLSlot, new InterfaceC1779a2() { // from class: io.dcloud.sdk.core.v3.fd.DCFeedAOLLoader.1
                @Override // io.dcloud.p038p.InterfaceC1779a2
                public void onError(int i, String str, JSONArray jSONArray) {
                    DCFeedAOLLoadListener dCFeedAOLLoadListener2 = dCFeedAOLLoadListener;
                    if (dCFeedAOLLoadListener2 != null) {
                        dCFeedAOLLoadListener2.onError(i, str, jSONArray);
                    }
                }

                @Override // io.dcloud.p038p.InterfaceC1779a2
                public void onLoaded(List<C1846k1> list) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<C1846k1> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new DCFeedAOL(it.next()));
                    }
                    DCFeedAOLLoadListener dCFeedAOLLoadListener2 = dCFeedAOLLoadListener;
                    if (dCFeedAOLLoadListener2 != null) {
                        dCFeedAOLLoadListener2.onFeedAOLLoad(arrayList);
                    }
                }
            });
        } else if (dCFeedAOLLoadListener != null) {
            dCFeedAOLLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
        }
    }
}
