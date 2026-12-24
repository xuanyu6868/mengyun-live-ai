package io.dcloud.sdk.core.p039v3.p045sp;

import android.app.Activity;
import android.view.ViewGroup;
import io.dcloud.p038p.AbstractC1862n;
import io.dcloud.p038p.C1855l4;
import io.dcloud.p038p.InterfaceC1925x2;
import io.dcloud.sdk.core.entry.SplashAOLConfig;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.base.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCSplashAOL extends DCBaseAOL implements AOLLoader.VAOLInteractionListener {

    /* renamed from: b */
    C1855l4 f2916b;

    /* renamed from: c */
    private DCSplashAOLListener f2917c;

    public DCSplashAOL(Activity activity) {
        super(activity);
        this.f2916b = new C1855l4(activity, 1);
    }

    public boolean isSplashOpen() {
        return AbstractC1862n.m2490d(getContext());
    }

    public boolean isValid() {
        C1855l4 c1855l4 = this.f2916b;
        return c1855l4 != null && c1855l4.m1840l();
    }

    public void load(SplashAOLConfig splashAOLConfig, final DCSplashAOLLoadListener dCSplashAOLLoadListener) {
        if (getContext() == null || splashAOLConfig == null) {
            if (dCSplashAOLLoadListener != null) {
                dCSplashAOLLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
                return;
            }
            return;
        }
        C1855l4 c1855l4 = this.f2916b;
        if (c1855l4 != null) {
            c1855l4.m2429a(splashAOLConfig, new InterfaceC1925x2() { // from class: io.dcloud.sdk.core.v3.sp.DCSplashAOL.1
                public void getConfig(JSONObject jSONObject) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    try {
                        dCSplashAOLLoadListener.getClass().getDeclaredMethod("getConfig", JSONObject.class).invoke(dCSplashAOLLoadListener, jSONObject);
                    } catch (Exception unused) {
                    }
                }

                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onError(int i, String str, JSONArray jSONArray) {
                    dCSplashAOLLoadListener.onError(i, str, jSONArray);
                }

                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onLoaded() {
                    dCSplashAOLLoadListener.onSplashAOLLoad();
                }
            });
        } else if (dCSplashAOLLoadListener != null) {
            dCSplashAOLLoadListener.onError(-5015, AOLErrorUtil.getErrorMsg(-5015), null);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClick() {
        DCSplashAOLListener dCSplashAOLListener = this.f2917c;
        if (dCSplashAOLListener != null) {
            dCSplashAOLListener.onClick();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClose() {
        DCSplashAOLListener dCSplashAOLListener = this.f2917c;
        if (dCSplashAOLListener != null) {
            dCSplashAOLListener.onClose();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShow() {
        DCSplashAOLListener dCSplashAOLListener = this.f2917c;
        if (dCSplashAOLListener != null) {
            dCSplashAOLListener.onShow();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShowError(int i, String str) {
        DCSplashAOLListener dCSplashAOLListener = this.f2917c;
        if (dCSplashAOLListener != null) {
            dCSplashAOLListener.onShowError(i, str);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onSkip() {
        DCSplashAOLListener dCSplashAOLListener = this.f2917c;
        if (dCSplashAOLListener != null) {
            dCSplashAOLListener.onSkip();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onVideoPlayEnd() {
        DCSplashAOLListener dCSplashAOLListener = this.f2917c;
        if (dCSplashAOLListener != null) {
            dCSplashAOLListener.onVideoPlayEnd();
        }
    }

    public void setSplashAOLListener(DCSplashAOLListener dCSplashAOLListener) {
        this.f2917c = dCSplashAOLListener;
        C1855l4 c1855l4 = this.f2916b;
        if (c1855l4 != null) {
            c1855l4.m1836a(this);
        }
    }

    public void show(Activity activity) {
    }

    @Deprecated
    public void showIn(ViewGroup viewGroup) {
        C1855l4 c1855l4 = this.f2916b;
        if (c1855l4 != null) {
            c1855l4.mo2428a(viewGroup);
        }
    }

    public void show(ViewGroup viewGroup) {
        showIn(viewGroup);
    }
}
