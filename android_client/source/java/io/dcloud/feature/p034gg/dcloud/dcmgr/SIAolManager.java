package io.dcloud.feature.p034gg.dcloud.dcmgr;

import android.app.Activity;
import android.os.SystemClock;
import android.widget.FrameLayout;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.p038p.C1910v;
import io.dcloud.sdk.core.entry.SplashAOLConfig;
import io.dcloud.sdk.core.p039v3.p045sp.DCSplashAOLLoadListener;
import io.src.dcloud.adapter.DCloudAdapterUtil;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class SIAolManager {
    private static SIAolManager instance;
    private long loadTime = 0;
    C1910v wrapper;

    public static SIAolManager getInstance() {
        if (instance == null) {
            synchronized (SIAolManager.class) {
                if (instance == null) {
                    SIAolManager sIAolManager = new SIAolManager();
                    instance = sIAolManager;
                    return sIAolManager;
                }
            }
        }
        return instance;
    }

    public void load(Activity activity) {
        this.wrapper = new C1910v(activity);
        this.wrapper.m2767a(new SplashAOLConfig.Builder().width(0).height(0).build(), (DCSplashAOLLoadListener) null, true);
        this.loadTime = SystemClock.elapsedRealtime();
    }

    public void show(Activity activity) {
        IActivityHandler iActivityHandler = DCloudAdapterUtil.getIActivityHandler(activity);
        if (iActivityHandler == null || this.wrapper == null) {
            return;
        }
        FrameLayout frameLayoutObtainActivityContentView = iActivityHandler.obtainActivityContentView();
        if (this.wrapper.m2768a(this.loadTime)) {
            this.wrapper.m2765a(activity, "", frameLayoutObtainActivityContentView);
        }
    }
}
