package io.dcloud.sdk.core.p039v3.p043fs;

import android.app.Activity;
import io.dcloud.p038p.C1796c5;
import io.dcloud.p038p.InterfaceC1925x2;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.base.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCFSAOL extends DCBaseAOL implements AOLLoader.VAOLInteractionListener {

    /* renamed from: b */
    private final C1796c5 f2904b;

    /* renamed from: c */
    private DCFSAOLListener f2905c;

    public DCFSAOL(Activity activity) {
        super(activity);
        this.f2904b = new C1796c5(activity, 7);
    }

    public String getType() {
        C1796c5 c1796c5 = this.f2904b;
        return c1796c5 == null ? "" : c1796c5.getType();
    }

    public boolean isValid() {
        C1796c5 c1796c5 = this.f2904b;
        if (c1796c5 != null) {
            return c1796c5.m1840l();
        }
        return false;
    }

    public void load(DCloudAOLSlot dCloudAOLSlot, final DCFSAOLLoadListener dCFSAOLLoadListener) {
        if (getContext() == null || dCloudAOLSlot == null) {
            if (dCFSAOLLoadListener != null) {
                dCFSAOLLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
                return;
            }
            return;
        }
        C1796c5 c1796c5 = this.f2904b;
        if (c1796c5 != null) {
            c1796c5.mo1760a(dCloudAOLSlot, new InterfaceC1925x2() { // from class: io.dcloud.sdk.core.v3.fs.DCFSAOL.1
                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onError(int i, String str, JSONArray jSONArray) {
                    DCFSAOLLoadListener dCFSAOLLoadListener2 = dCFSAOLLoadListener;
                    if (dCFSAOLLoadListener2 != null) {
                        dCFSAOLLoadListener2.onError(i, str, jSONArray);
                    }
                }

                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onLoaded() {
                    DCFSAOLLoadListener dCFSAOLLoadListener2 = dCFSAOLLoadListener;
                    if (dCFSAOLLoadListener2 != null) {
                        dCFSAOLLoadListener2.onFullScreenAOLLoad();
                    }
                }
            });
        } else if (dCFSAOLLoadListener != null) {
            dCFSAOLLoadListener.onError(-5015, AOLErrorUtil.getErrorMsg(-5015), null);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClick() {
        DCFSAOLListener dCFSAOLListener = this.f2905c;
        if (dCFSAOLListener != null) {
            dCFSAOLListener.onClick();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClose() {
        DCFSAOLListener dCFSAOLListener = this.f2905c;
        if (dCFSAOLListener != null) {
            dCFSAOLListener.onClose();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShow() {
        DCFSAOLListener dCFSAOLListener = this.f2905c;
        if (dCFSAOLListener != null) {
            dCFSAOLListener.onShow();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShowError(int i, String str) {
        DCFSAOLListener dCFSAOLListener = this.f2905c;
        if (dCFSAOLListener != null) {
            dCFSAOLListener.onShowError(i, str);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onSkip() {
        DCFSAOLListener dCFSAOLListener = this.f2905c;
        if (dCFSAOLListener != null) {
            dCFSAOLListener.onSkip();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onVideoPlayEnd() {
        DCFSAOLListener dCFSAOLListener = this.f2905c;
        if (dCFSAOLListener != null) {
            dCFSAOLListener.onVideoPlayEnd();
        }
    }

    public void setFullScreenAOLListener(DCFSAOLListener dCFSAOLListener) {
        this.f2905c = dCFSAOLListener;
        C1796c5 c1796c5 = this.f2904b;
        if (c1796c5 != null) {
            c1796c5.m1836a(this);
        }
    }

    public void show(Activity activity) {
        C1796c5 c1796c5 = this.f2904b;
        if (c1796c5 != null) {
            c1796c5.m1834a(activity);
        }
    }
}
