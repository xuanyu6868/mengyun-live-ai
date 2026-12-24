package io.dcloud.feature.p034gg;

import android.text.TextUtils;
import io.dcloud.common.DHInterface.IReflectAble;
import io.dcloud.common.DHInterface.IWaiter;
import io.dcloud.feature.p034gg.dcloud.AolFeatureImpl;
import io.dcloud.p038p.AbstractC1908u3;
import java.io.IOException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class AolFeatureImplMgr implements IReflectAble, IWaiter {

    /* renamed from: a */
    public static final /* synthetic */ int f1016a = 0;
    static final AolFeatureImplMgr mSingleInstance = new AolFeatureImplMgr();
    String mAdType = null;

    public static IWaiter self() {
        return mSingleInstance;
    }

    public void clearAdType() {
        this.mAdType = null;
    }

    @Override // io.dcloud.common.DHInterface.IWaiter
    public Object doForFeature(String str, Object obj) throws IOException, ClassNotFoundException {
        if (TextUtils.isEmpty(this.mAdType)) {
            this.mAdType = AolSplashUtil.getPlashType();
        }
        Object objDoForFeature = AolFeatureImpl.doForFeature(str, obj);
        if (!str.equals("onWillCloseSplash") && !str.equals("onBack")) {
            return str.equals("adc") ? Boolean.valueOf(AbstractC1908u3.m2734a()) : objDoForFeature;
        }
        clearAdType();
        return objDoForFeature;
    }
}
