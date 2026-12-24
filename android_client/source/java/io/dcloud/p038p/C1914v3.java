package io.dcloud.p038p;

import android.content.Context;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.feature.p034gg.dcloud.ADHandler;
import io.dcloud.p038p.InterfaceC1906u1;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.v3 */
/* loaded from: classes2.dex */
public class C1914v3 extends AbstractC1916w {

    /* renamed from: a */
    InterfaceC1906u1.a[] f2425a;

    /* renamed from: b */
    Context f2426b;

    /* renamed from: c */
    boolean f2427c = false;

    /* renamed from: d */
    JSONObject f2428d = new JSONObject();

    public C1914v3() {
        if (DHFile.hasFile()) {
            AbstractC1923x0.m2899a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m2789c(Context context) throws IOException, ClassNotFoundException {
        ADHandler.pull(context, C1893s0.m2671d().m2676b().getAppId());
    }

    @Override // io.dcloud.p038p.C1836i3, io.dcloud.p038p.InterfaceC1906u1
    /* renamed from: a */
    public void mo2193a(final Context context, int i, InterfaceC1906u1.a... aVarArr) {
        this.f2427c = true;
        if (i != 1) {
            MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.v3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws IOException, ClassNotFoundException {
                    C1914v3.m2789c(context);
                }
            });
        } else {
            this.f2425a = aVarArr;
            this.f2426b = context;
        }
    }

    /* renamed from: b */
    public HashMap m2792b(Context context) {
        return AbstractC1932y3.m2988a(context);
    }

    /* renamed from: a */
    public void m2791a(JSONObject jSONObject) {
        String[] strArr;
        Context context;
        JSONArray jSONArrayNames = jSONObject.names();
        C1881q0 c1881q0 = null;
        if (jSONArrayNames != null) {
            strArr = new String[jSONArrayNames.length()];
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                strArr[i] = jSONArrayNames.optString(i);
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            try {
                c1881q0 = new C1881q0(jSONObject, strArr);
            } catch (JSONException unused) {
            }
        }
        if (c1881q0 != null && c1881q0.has("7C61656D") && (context = this.f2426b) != null) {
            m2194a(c1881q0, context);
        }
        InterfaceC1906u1.a[] aVarArr = this.f2425a;
        if (aVarArr != null) {
            for (InterfaceC1906u1.a aVar : aVarArr) {
                if (c1881q0 == null) {
                    aVar.mo1791a(-5007, "数据解析异常");
                } else {
                    aVar.mo1793a(c1881q0);
                }
            }
        }
    }

    /* renamed from: a */
    public void m2790a(int i, String str) {
        InterfaceC1906u1.a[] aVarArr = this.f2425a;
        if (aVarArr != null) {
            for (InterfaceC1906u1.a aVar : aVarArr) {
                aVar.mo1791a(i, str);
            }
        }
    }
}
