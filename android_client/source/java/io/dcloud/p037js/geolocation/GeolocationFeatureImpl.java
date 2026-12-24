package io.dcloud.p037js.geolocation;

import android.text.TextUtils;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.FeatureMessageDispatcher;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.p038p.C1882q1;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class GeolocationFeatureImpl implements IFeature {

    /* renamed from: a */
    private C1882q1 f1555a;

    /* renamed from: b */
    private boolean f1556b = false;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.geolocation.GeolocationFeatureImpl$a */
    class C1745a extends PermissionUtil.StreamPermissionRequest {

        /* renamed from: a */
        final /* synthetic */ IWebview f1557a;

        /* renamed from: b */
        final /* synthetic */ String f1558b;

        /* renamed from: c */
        final /* synthetic */ String[] f1559c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1745a(IApp iApp, IWebview iWebview, String str, String[] strArr) {
            super(iApp);
            this.f1557a = iWebview;
            this.f1558b = str;
            this.f1559c = strArr;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            Deprecated_JSUtil.execCallback(this.f1557a, this.f1559c[0], DOMException.toJSON(22, DOMException.MSG_GEOLOCATION_PERMISSION_ERROR), JSUtil.ERROR, true, false);
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            if (GeolocationFeatureImpl.this.f1556b) {
                return;
            }
            GeolocationFeatureImpl.this.f1556b = true;
            GeolocationFeatureImpl.this.f1555a.m2606a(this.f1557a, this.f1558b, this.f1559c);
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f1555a.m2607a();
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) {
        if (FeatureMessageDispatcher.contains("record_address")) {
            this.f1555a.m2606a(iWebview, str, strArr);
            return null;
        }
        AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Geolocation-" + str);
        this.f1556b = false;
        PermissionUtil.usePermission(iWebview.getActivity(), IFeature.F_GEOLOCATION, PermissionUtil.PMS_LOCATION, 2, new C1745a(iWebview.obtainApp(), iWebview, str, strArr));
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1555a = new C1882q1(absMgr);
    }
}
