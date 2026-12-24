package io.dcloud.p038p;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import io.dcloud.common.util.net.NetWork;
import io.dcloud.p038p.C1888r1;
import io.dcloud.p038p.InterfaceC1906u1;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.i3 */
/* loaded from: classes2.dex */
public class C1836i3 implements InterfaceC1906u1 {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.i3$a */
    class a extends ArrayList {

        /* renamed from: a */
        final /* synthetic */ int f2055a;

        a(int i) {
            this.f2055a = i;
            addAll(i != 1 ? AbstractC1894s1.f2371e : AbstractC1894s1.f2370d);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.i3$b */
    class b implements C1888r1.b {

        /* renamed from: a */
        String[] f2057a = new String[1];

        /* renamed from: b */
        final /* synthetic */ InterfaceC1906u1.a[] f2058b;

        /* renamed from: c */
        final /* synthetic */ String f2059c;

        /* renamed from: d */
        final /* synthetic */ HashMap f2060d;

        /* renamed from: e */
        final /* synthetic */ Context f2061e;

        b(InterfaceC1906u1.a[] aVarArr, String str, HashMap map, Context context) {
            this.f2058b = aVarArr;
            this.f2059c = str;
            this.f2060d = map;
            this.f2061e = context;
        }

        @Override // io.dcloud.p038p.C1888r1.b
        /* renamed from: a */
        public void mo1851a(C1888r1.a aVar) {
        }

        @Override // io.dcloud.p038p.C1888r1.b
        /* renamed from: b */
        public boolean mo1852b(C1888r1.a aVar) {
            byte[] bArrM2462a = AbstractC1860m3.m2462a(aVar.m2626a(), this.f2059c, this.f2060d, this.f2057a);
            if (bArrM2462a == null) {
                return false;
            }
            try {
                C1881q0 c1881q0 = new C1881q0(new String(bArrM2462a));
                if (c1881q0.has("7C61656D")) {
                    C1836i3.this.m2194a(c1881q0, this.f2061e);
                }
                if (!c1881q0.has("6C697C69")) {
                    for (InterfaceC1906u1.a aVar2 : this.f2058b) {
                        aVar2.mo1791a(-1, AOLErrorUtil.getErrorMsg(-5007));
                    }
                    return true;
                }
                c1881q0.put("6C697C69", new C1881q0(new String(AbstractC1797d.m1842a(Base64.decode(c1881q0.getString("6C697C69"), 2), AbstractC1820g1.m2025b(), AbstractC1820g1.m2023a()))));
                for (InterfaceC1906u1.a aVar3 : this.f2058b) {
                    aVar3.mo1793a(c1881q0);
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                for (InterfaceC1906u1.a aVar4 : this.f2058b) {
                    aVar4.mo1791a(-1, AOLErrorUtil.getErrorMsg(-5007));
                }
                return true;
            }
        }

        @Override // io.dcloud.p038p.C1888r1.b
        public void onNoOnePicked() {
            for (InterfaceC1906u1.a aVar : this.f2058b) {
                aVar.mo1791a(-1, this.f2057a[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m2192b(Context context, int i, InterfaceC1906u1.a[] aVarArr) throws UnsupportedEncodingException {
        String strEncode;
        String strEncodeToString = Base64.encodeToString(AbstractC1797d.m1843b(AbstractC1831h5.m2171a(new C1881q0(AbstractC1932y3.m2988a(context)).toString()), AbstractC1820g1.m2025b(), AbstractC1820g1.m2023a()), 2);
        AbstractC1801d3.m1865c("uniAd-msg", strEncodeToString);
        try {
            strEncode = URLEncoder.encode(strEncodeToString, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            strEncode = null;
        }
        String str = "edata=" + strEncode;
        HashMap map = new HashMap();
        map.put(NetWork.CONTENT_TYPE, "application/x-www-form-urlencoded;charset=utf-8");
        C1888r1.m2622a().m2624a(context, new a(i), i != 1 ? "ThirdConfig" : "Splash", new b(aVarArr, str, map, context));
    }

    @Override // io.dcloud.p038p.InterfaceC1906u1
    /* renamed from: a */
    public void mo2193a(final Context context, final int i, final InterfaceC1906u1.a... aVarArr) {
        if (C1893s0.m2671d().m2676b() != null && !TextUtils.isEmpty(C1893s0.m2671d().m2676b().getAdId()) && !TextUtils.isEmpty(C1893s0.m2671d().m2676b().getAppId())) {
            C1933y4.m2993a().m2994a(new Runnable() { // from class: io.dcloud.p.i3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws UnsupportedEncodingException {
                    this.f$0.m2192b(context, i, aVarArr);
                }
            });
            return;
        }
        for (InterfaceC1906u1.a aVar : aVarArr) {
            aVar.mo1791a(-5016, AOLErrorUtil.getErrorMsg(-5016));
        }
    }

    /* renamed from: a */
    protected void m2194a(C1881q0 c1881q0, Context context) throws NumberFormatException {
        long j;
        try {
            j = Long.parseLong(AbstractC1862n.m2488c(context));
        } catch (Exception unused) {
            j = 0;
        }
        long jOptLong = c1881q0.optLong("7C61656D");
        if (j > 0 && jOptLong > 0 && !AbstractC1862n.m2484a(j * 1000, 1000 * jOptLong)) {
            AbstractC1862n.m2479a(context);
        }
        AbstractC1862n.m2481a(context, String.valueOf(jOptLong));
    }
}
