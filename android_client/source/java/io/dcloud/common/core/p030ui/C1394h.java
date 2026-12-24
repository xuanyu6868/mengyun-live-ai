package io.dcloud.common.core.p030ui;

import android.text.TextUtils;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IJsInterface;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IReflectAble;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.TestUtil;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.h */
/* loaded from: classes.dex */
class C1394h implements IJsInterface, IReflectAble {

    /* renamed from: e */
    static boolean f725e = false;

    /* renamed from: f */
    static final Class[] f726f = {String.class, String.class};

    /* renamed from: a */
    AbsMgr f727a;

    /* renamed from: b */
    IWebview f728b;

    /* renamed from: c */
    String f729c;

    /* renamed from: d */
    MessageHandler.IMessages f730d = new a();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.h$a */
    class a implements MessageHandler.IMessages {
        a() {
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            Object[] objArr = (Object[]) obj;
            C1394h.this.exec(String.valueOf(objArr[0]), String.valueOf(objArr[1]), (JSONArray) objArr[2]);
        }
    }

    C1394h(IWebview iWebview) {
        this.f727a = null;
        this.f728b = null;
        this.f729c = null;
        this.f728b = iWebview;
        this.f729c = iWebview.obtainFrameView().obtainApp().obtainAppId();
        this.f727a = this.f728b.obtainFrameView().obtainWindowMgr();
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    public String exec(String str, String str2, String str3) {
        return exec(str, str2, JSONUtil.createJSONArray(str3));
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    public void forceStop(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f727a.processEvent(IMgr.MgrType.WindowMgr, 20, str);
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    public String prompt(String str, String str2) throws JSONException {
        if (!f725e) {
            TestUtil.record("JsInterfaceImpl", Thread.currentThread());
            f725e = true;
        }
        if (str2 != null && str2.length() > 3 && str2.substring(0, 4).equals("pdr:")) {
            try {
                JSONArray jSONArray = new JSONArray(str2.substring(4));
                String string = jSONArray.getString(0);
                String string2 = jSONArray.getString(1);
                boolean z = jSONArray.getBoolean(2);
                JSONArray jSONArrayCreateJSONArray = JSONUtil.createJSONArray(str);
                if (!z) {
                    return exec(string, string2, jSONArrayCreateJSONArray);
                }
                MessageHandler.sendMessage(this.f730d, new Object[]{string, string2, jSONArrayCreateJSONArray});
                return null;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    public String exec(String str, String str2, JSONArray jSONArray) {
        if (this.f728b.getContext() == null) {
            return "";
        }
        try {
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            "io.dcloud.HBuilder".equals(this.f728b.getContext().getPackageName());
            return String.valueOf(this.f727a.processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{this.f728b, lowerCase, str2, jSONArray}));
        } catch (Exception e) {
            Logger.m904w("JsInterfaceImpl.exec pApiFeatureName=" + str + ";pActionName=" + str2 + ";pArgs=" + String.valueOf(jSONArray), e);
            return null;
        }
    }
}
