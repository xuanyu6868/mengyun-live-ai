package io.dcloud.feature.payment;

import android.app.Application;
import android.content.Context;
import io.dcloud.application.DCloudApplication;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.feature.uniapp.adapter.AbsURIAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class PaymentFeatureImpl implements IFeature {

    /* renamed from: a */
    String f1063a;

    /* renamed from: b */
    AbsMgr f1064b;

    /* renamed from: c */
    Context f1065c;

    /* renamed from: d */
    ArrayList f1066d = null;

    /* renamed from: a */
    private void m1350a(IWebview iWebview) throws IllegalAccessException, InstantiationException {
        HashMap map = (HashMap) this.f1064b.processEvent(IMgr.MgrType.FeatureMgr, 4, this.f1063a);
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            try {
                Object objNewInstance = Class.forName((String) map.get(str)).newInstance();
                if (objNewInstance instanceof AbsPaymentChannel) {
                    AbsPaymentChannel absPaymentChannel = (AbsPaymentChannel) objNewInstance;
                    absPaymentChannel.init(this.f1065c);
                    absPaymentChannel.name = str;
                    absPaymentChannel.featureName = this.f1063a;
                    if (absPaymentChannel.f1061id == null) {
                        absPaymentChannel.f1061id = str;
                    }
                    this.f1066d.add(absPaymentChannel);
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InstantiationException e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) throws IllegalAccessException, InstantiationException {
        AbsPaymentChannel absPaymentChannelM1348a;
        AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Payment-getUserInfo");
        if ("getChannels".equals(str)) {
            if (this.f1066d.isEmpty()) {
                m1350a(iWebview);
            }
            JSUtil.execCallback(iWebview, strArr[0], m1349a(), JSUtil.f931OK, false);
            return null;
        }
        if (AbsURIAdapter.REQUEST.equals(str)) {
            AbsPaymentChannel absPaymentChannelM1348a2 = m1348a(strArr[0]);
            String str2 = strArr[1];
            String str3 = strArr[2];
            if (absPaymentChannelM1348a2 == null) {
                Deprecated_JSUtil.execCallback(iWebview, str3, StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(IPaymentListener.CODE_UNKNOWN), "not found channel"), JSUtil.ERROR, true, false);
                return null;
            }
            if (absPaymentChannelM1348a2.f1061id.equalsIgnoreCase("wxpay")) {
                Application application = iWebview.getActivity().getApplication();
                if (application instanceof DCloudApplication) {
                    ((DCloudApplication) application).stopB2FOnce();
                }
            }
            absPaymentChannelM1348a2.updateWebview(iWebview);
            absPaymentChannelM1348a2.m1347a(str2, str3);
            return null;
        }
        if ("installService".equals(str)) {
            AbsPaymentChannel absPaymentChannelM1348a3 = m1348a(strArr[0]);
            if (absPaymentChannelM1348a3 == null) {
                return null;
            }
            absPaymentChannelM1348a3.updateWebview(iWebview);
            absPaymentChannelM1348a3.installService();
            return null;
        }
        if (!"isReadyToPay".equals(str) || (absPaymentChannelM1348a = m1348a(strArr[0])) == null) {
            return null;
        }
        absPaymentChannelM1348a.updateWebview(iWebview);
        absPaymentChannelM1348a.isReadyToPay(strArr[1], strArr[2]);
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1063a = str;
        this.f1064b = absMgr;
        this.f1065c = absMgr.getContext();
        this.f1066d = new ArrayList(2);
    }

    /* renamed from: a */
    private JSONArray m1349a() {
        JSONArray jSONArray = new JSONArray();
        int size = this.f1066d.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(((AbsPaymentChannel) this.f1066d.get(i)).toJSONObject());
        }
        return jSONArray;
    }

    /* renamed from: a */
    private AbsPaymentChannel m1348a(String str) {
        ArrayList arrayList = this.f1066d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AbsPaymentChannel absPaymentChannel = (AbsPaymentChannel) obj;
            if (absPaymentChannel.f1061id.equals(str)) {
                return absPaymentChannel;
            }
        }
        return null;
    }
}
