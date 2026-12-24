package io.dcloud.sdk.core.p039v3.inters;

import android.app.Activity;
import io.dcloud.p038p.C1796c5;
import io.dcloud.p038p.C1939z4;
import io.dcloud.p038p.InterfaceC1925x2;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.base.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCIntAOL extends DCBaseAOL implements AOLLoader.VAOLInteractionListener {

    /* renamed from: b */
    private final C1796c5 f2908b;

    /* renamed from: c */
    private DCIntAOLListener f2909c;

    public DCIntAOL(Activity activity) {
        super(activity);
        this.f2908b = new C1939z4(activity, 15);
    }

    public String getType() {
        C1796c5 c1796c5 = this.f2908b;
        return c1796c5 == null ? "" : c1796c5.getType();
    }

    public boolean isValid() {
        C1796c5 c1796c5 = this.f2908b;
        if (c1796c5 != null) {
            return c1796c5.m1840l();
        }
        return false;
    }

    public void load(DCloudAOLSlot dCloudAOLSlot, final DCIntAOLLoadListener dCIntAOLLoadListener) {
        if (getContext() == null || dCloudAOLSlot == null) {
            if (dCIntAOLLoadListener != null) {
                dCIntAOLLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
                return;
            }
            return;
        }
        C1796c5 c1796c5 = this.f2908b;
        if (c1796c5 != null) {
            c1796c5.mo1760a(dCloudAOLSlot, new InterfaceC1925x2() { // from class: io.dcloud.sdk.core.v3.inters.DCIntAOL.1
                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onError(int i, String str, JSONArray jSONArray) {
                    DCIntAOLLoadListener dCIntAOLLoadListener2 = dCIntAOLLoadListener;
                    if (dCIntAOLLoadListener2 != null) {
                        dCIntAOLLoadListener2.onError(i, str, jSONArray);
                    }
                }

                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onLoaded() {
                    DCIntAOLLoadListener dCIntAOLLoadListener2 = dCIntAOLLoadListener;
                    if (dCIntAOLLoadListener2 != null) {
                        dCIntAOLLoadListener2.onInterstitialAOLLoad();
                    }
                }
            });
        } else if (dCIntAOLLoadListener != null) {
            dCIntAOLLoadListener.onError(-5015, AOLErrorUtil.getErrorMsg(-5015), null);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClick() {
        DCIntAOLListener dCIntAOLListener = this.f2909c;
        if (dCIntAOLListener != null) {
            dCIntAOLListener.onClick();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClose() {
        DCIntAOLListener dCIntAOLListener = this.f2909c;
        if (dCIntAOLListener != null) {
            dCIntAOLListener.onClose();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShow() {
        DCIntAOLListener dCIntAOLListener = this.f2909c;
        if (dCIntAOLListener != null) {
            dCIntAOLListener.onShow();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShowError(int i, String str) {
        DCIntAOLListener dCIntAOLListener = this.f2909c;
        if (dCIntAOLListener != null) {
            dCIntAOLListener.onShowError(i, str);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onSkip() {
        DCIntAOLListener dCIntAOLListener = this.f2909c;
        if (dCIntAOLListener != null) {
            dCIntAOLListener.onSkip();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onVideoPlayEnd() {
        DCIntAOLListener dCIntAOLListener = this.f2909c;
        if (dCIntAOLListener != null) {
            dCIntAOLListener.onVideoPlayEnd();
        }
    }

    public void setInterstitialAOLListener(DCIntAOLListener dCIntAOLListener) {
        this.f2909c = dCIntAOLListener;
        C1796c5 c1796c5 = this.f2908b;
        if (c1796c5 != null) {
            c1796c5.m1836a(this);
        }
    }

    public void show(Activity activity) {
        C1796c5 c1796c5 = this.f2908b;
        if (c1796c5 != null) {
            c1796c5.m1834a(activity);
        }
    }
}
