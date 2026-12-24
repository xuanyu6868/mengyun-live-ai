package io.dcloud.sdk.core.p039v3.rew;

import android.app.Activity;
import io.dcloud.p038p.C1781a4;
import io.dcloud.p038p.InterfaceC1925x2;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.base.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCRewAOL extends DCBaseAOL implements AOLLoader.RewVAOLInteractionListener {

    /* renamed from: b */
    private C1781a4 f2912b;

    /* renamed from: c */
    private DCRewAOLListener f2913c;

    public DCRewAOL(Activity activity) {
        super(activity);
        this.f2912b = new C1781a4(activity);
    }

    public void destroy() {
        C1781a4 c1781a4 = this.f2912b;
        if (c1781a4 != null) {
            c1781a4.destroy();
        }
    }

    public void getRetryRewardResult(AOLLoader.GetConvertResultListener getConvertResultListener) {
        this.f2912b.m1835a(getConvertResultListener);
    }

    public String getType() {
        C1781a4 c1781a4 = this.f2912b;
        return c1781a4 == null ? "" : c1781a4.getType();
    }

    public boolean isValid() {
        C1781a4 c1781a4 = this.f2912b;
        if (c1781a4 != null) {
            return c1781a4.m1840l();
        }
        return false;
    }

    public void load(DCloudAOLSlot dCloudAOLSlot, final DCRewAOLLoadListener dCRewAOLLoadListener) {
        if (getContext() == null || dCloudAOLSlot == null) {
            if (dCRewAOLLoadListener != null) {
                dCRewAOLLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
                return;
            }
            return;
        }
        C1781a4 c1781a4 = this.f2912b;
        if (c1781a4 != null) {
            c1781a4.mo1760a(dCloudAOLSlot, new InterfaceC1925x2() { // from class: io.dcloud.sdk.core.v3.rew.DCRewAOL.1
                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onError(int i, String str, JSONArray jSONArray) {
                    DCRewAOLLoadListener dCRewAOLLoadListener2 = dCRewAOLLoadListener;
                    if (dCRewAOLLoadListener2 != null) {
                        dCRewAOLLoadListener2.onError(i, str, jSONArray);
                    }
                }

                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onLoaded() {
                    DCRewAOLLoadListener dCRewAOLLoadListener2 = dCRewAOLLoadListener;
                    if (dCRewAOLLoadListener2 != null) {
                        dCRewAOLLoadListener2.onRewardAOLLoad();
                    }
                }
            });
        } else if (dCRewAOLLoadListener != null) {
            dCRewAOLLoadListener.onError(-5015, AOLErrorUtil.getErrorMsg(-5015), null);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClick() {
        DCRewAOLListener dCRewAOLListener = this.f2913c;
        if (dCRewAOLListener != null) {
            dCRewAOLListener.onClick();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClose() {
        DCRewAOLListener dCRewAOLListener = this.f2913c;
        if (dCRewAOLListener != null) {
            dCRewAOLListener.onClose();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.RewVAOLInteractionListener
    public void onReward(JSONObject jSONObject) {
        DCRewAOLListener dCRewAOLListener = this.f2913c;
        if (dCRewAOLListener != null) {
            dCRewAOLListener.onReward(jSONObject);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShow() {
        DCRewAOLListener dCRewAOLListener = this.f2913c;
        if (dCRewAOLListener != null) {
            dCRewAOLListener.onShow();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShowError(int i, String str) {
        DCRewAOLListener dCRewAOLListener = this.f2913c;
        if (dCRewAOLListener != null) {
            dCRewAOLListener.onShowError(i, str);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onSkip() {
        DCRewAOLListener dCRewAOLListener = this.f2913c;
        if (dCRewAOLListener != null) {
            dCRewAOLListener.onSkip();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onVideoPlayEnd() {
        DCRewAOLListener dCRewAOLListener = this.f2913c;
        if (dCRewAOLListener != null) {
            dCRewAOLListener.onVideoPlayEnd();
        }
    }

    public void requestRetryRewardConvert(AOLLoader.RequestConvertResultListener requestConvertResultListener) {
        this.f2912b.m1838b(requestConvertResultListener);
    }

    public void setRewardAOLListener(DCRewAOLListener dCRewAOLListener) {
        this.f2913c = dCRewAOLListener;
        C1781a4 c1781a4 = this.f2912b;
        if (c1781a4 != null) {
            c1781a4.m1836a(this);
        }
    }

    public void show(Activity activity) {
        C1781a4 c1781a4 = this.f2912b;
        if (c1781a4 != null) {
            c1781a4.m1834a(activity);
        }
    }
}
