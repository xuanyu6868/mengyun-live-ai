package io.dcloud.sdk.core.p039v3.drama;

import android.app.Activity;
import io.dcloud.p038p.C1785b1;
import io.dcloud.p038p.InterfaceC1925x2;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.p039v3.base.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCDramaLoader extends DCBaseAOL {

    /* renamed from: b */
    private final C1785b1 f2851b;

    /* renamed from: c */
    private boolean f2852c;

    /* renamed from: d */
    private DCDramaService f2853d;

    public DCDramaLoader(Activity activity) {
        super(activity);
        this.f2851b = new C1785b1(activity, 11);
    }

    public void destroy() {
        this.f2852c = false;
        this.f2853d = null;
        this.f2851b.destroy();
    }

    public DCDramaService getDramaService() {
        return this.f2853d;
    }

    public String getType() {
        return this.f2851b.getType();
    }

    public boolean isLoaded() {
        return this.f2852c;
    }

    public boolean isValid() {
        return this.f2851b.m1840l();
    }

    public void load(DCloudAOLSlot dCloudAOLSlot, final DCDramaPageLoadListener dCDramaPageLoadListener) throws ClassNotFoundException {
        if (getContext() != null && dCloudAOLSlot != null) {
            this.f2852c = false;
            this.f2853d = null;
            this.f2851b.mo1760a(dCloudAOLSlot, new InterfaceC1925x2() { // from class: io.dcloud.sdk.core.v3.drama.DCDramaLoader.1
                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onError(int i, String str, JSONArray jSONArray) {
                    DCDramaLoader.this.f2852c = false;
                    DCDramaLoader.this.f2853d = null;
                    DCDramaPageLoadListener dCDramaPageLoadListener2 = dCDramaPageLoadListener;
                    if (dCDramaPageLoadListener2 != null) {
                        dCDramaPageLoadListener2.onError(i, str, jSONArray);
                    }
                }

                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onLoaded() {
                    DCDramaLoader.this.f2852c = true;
                    DCDramaLoader dCDramaLoader = DCDramaLoader.this;
                    dCDramaLoader.f2853d = new DCDramaService(dCDramaLoader, dCDramaLoader.f2851b);
                    DCDramaPageLoadListener dCDramaPageLoadListener2 = dCDramaPageLoadListener;
                    if (dCDramaPageLoadListener2 != null) {
                        dCDramaPageLoadListener2.onDramaPageLoad(DCDramaLoader.this.f2853d);
                    }
                }
            });
        } else {
            this.f2852c = false;
            this.f2853d = null;
            if (dCDramaPageLoadListener != null) {
                dCDramaPageLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
            }
        }
    }
}
