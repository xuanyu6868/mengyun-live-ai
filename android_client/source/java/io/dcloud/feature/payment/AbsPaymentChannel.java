package io.dcloud.feature.payment;

import android.content.Context;
import io.dcloud.common.DHInterface.IReflectAble;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class AbsPaymentChannel implements IReflectAble {

    /* renamed from: a */
    private String f1060a;
    protected String description;
    protected String featureName;

    /* renamed from: id */
    protected String f1061id;
    protected Context mContext;
    protected final IPaymentListener mListener = new C1587a();
    protected IWebview mWebview;
    protected String name;
    protected boolean serviceReady;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.payment.AbsPaymentChannel$a */
    class C1587a implements IPaymentListener {
        C1587a() {
        }

        @Override // io.dcloud.feature.payment.IPaymentListener
        public void onError(int i, String str) {
            String json = DOMException.toJSON(i, str);
            AbsPaymentChannel absPaymentChannel = AbsPaymentChannel.this;
            Deprecated_JSUtil.execCallback(absPaymentChannel.mWebview, absPaymentChannel.f1060a, json, JSUtil.ERROR, true, false);
        }

        @Override // io.dcloud.feature.payment.IPaymentListener
        public void onSuccess(PaymentResult paymentResult) {
            AbsPaymentChannel absPaymentChannel = AbsPaymentChannel.this;
            JSUtil.execCallback(absPaymentChannel.mWebview, absPaymentChannel.f1060a, paymentResult.toJSONObject(), JSUtil.f931OK, false);
        }
    }

    public String getFullDescription() {
        return this.featureName + this.description;
    }

    public void init(Context context) {
        this.mContext = context;
    }

    protected abstract void installService();

    protected void isReadyToPay(String str, String str2) {
    }

    protected abstract void request(String str);

    public JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f1061id);
            jSONObject.put("description", this.description);
            jSONObject.put("serviceReady", this.serviceReady);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public void updateWebview(IWebview iWebview) {
        this.mWebview = iWebview;
    }

    /* renamed from: a */
    final void m1347a(String str, String str2) {
        this.f1060a = str2;
        request(str);
    }
}
