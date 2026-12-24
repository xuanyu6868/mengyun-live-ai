package io.dcloud.p038p;

import android.app.Application;
import android.content.Context;
import io.dcloud.p038p.C1791c0;
import io.dcloud.sdk.core.DCloudAOLManager;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.util.AdUtil;
import io.dcloud.sdk.poly.base.utils.PrivacyManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.s0 */
/* loaded from: classes2.dex */
public class C1893s0 implements AOLLoader {

    /* renamed from: g */
    private static volatile C1893s0 f2356g;

    /* renamed from: a */
    private DCloudAOLManager.InitConfig f2357a;

    /* renamed from: b */
    private InterfaceC1906u1 f2358b;

    /* renamed from: c */
    private Context f2359c;

    /* renamed from: e */
    private boolean f2361e = false;

    /* renamed from: f */
    private volatile boolean f2362f = false;

    /* renamed from: d */
    private C1825h f2360d = new C1825h();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s0$b */
    class b extends C1791c0.c {
        b(String str) {
            super(str);
        }

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1796a(int i, String str) {
        }

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1797a(JSONObject jSONObject) {
        }
    }

    private C1893s0() {
    }

    /* renamed from: d */
    public static C1893s0 m2671d() {
        if (f2356g == null) {
            synchronized (C1893s0.class) {
                if (f2356g == null) {
                    f2356g = new C1893s0();
                    f2356g.f2358b = new C1836i3();
                }
            }
        }
        return f2356g;
    }

    /* renamed from: b */
    public DCloudAOLManager.InitConfig m2676b() {
        return this.f2357a;
    }

    /* renamed from: c */
    public Context m2678c() {
        return this.f2359c;
    }

    /* renamed from: e */
    public void m2679e() {
        Context context = this.f2359c;
        if (context != null) {
            try {
                boolean z = true;
                if (1 != context.getPackageManager().getApplicationInfo(this.f2359c.getPackageName(), 128).metaData.getInt("UNIAD_ENV_TYPE")) {
                    z = false;
                }
                this.f2361e = z;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: f */
    public boolean m2680f() {
        return this.f2362f;
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader
    public boolean getPersonalAOL(Context context) {
        return AdUtil.getPersonalAd(context);
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader
    public void setPersonalAOL(Context context, boolean z) {
        AdUtil.setPersonalAd(context, z);
        Map mapM1873a = C1804e.m1872b().m1873a();
        Iterator it = mapM1873a.keySet().iterator();
        while (it.hasNext()) {
            ((IAdAdapter) mapM1873a.get((String) it.next())).setPersonalAd(z);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader
    public void setPrivacyConfig(DCloudAOLManager.PrivacyConfig privacyConfig) {
        PrivacyManager.getInstance().updateConfig(privacyConfig);
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader
    public void start(AOLLoader.AOLStartCallback aOLStartCallback) {
        if (!this.f2362f) {
            C1791c0.m1780a().m1792a(this.f2359c, 1, new a("", new AtomicBoolean(false), aOLStartCallback));
        } else if (aOLStartCallback != null) {
            aOLStartCallback.onSuccess();
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader
    public void updatePrivacyConfig(Context context, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        AdUtil.setCustomPrivacyConfig(context, jSONObject.toString());
        DCloudAOLManager.PrivacyConfig privacyConfig = AdUtil.getPrivacyConfig(jSONObject);
        Iterator it = C1804e.m1872b().m1878c().iterator();
        while (it.hasNext()) {
            IAdAdapter iAdAdapterM1876b = C1804e.m1872b().m1876b((String) it.next());
            if (iAdAdapterM1876b != null) {
                iAdAdapterM1876b.updatePrivacyConfig(privacyConfig);
            }
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader
    public Map verify(Map map) {
        return C1791c0.m1780a().m1790a(map);
    }

    /* renamed from: b */
    public void m2677b(Context context) {
        this.f2359c = context;
        if (context instanceof Application) {
            AbstractC1830h4.m2065a((Application) context);
        } else if (context != null) {
            AbstractC1830h4.m2065a((Application) context.getApplicationContext());
        }
    }

    /* renamed from: a */
    public void m2675a(DCloudAOLManager.InitConfig initConfig) {
        this.f2357a = initConfig;
    }

    /* renamed from: a */
    public InterfaceC1906u1 m2672a() {
        return this.f2358b;
    }

    /* renamed from: a */
    public void m2674a(InterfaceC1906u1 interfaceC1906u1) {
        this.f2358b = interfaceC1906u1;
    }

    /* renamed from: a */
    public void m2673a(Context context) {
        C1791c0.m1780a().m1792a(context, 1, new b(""));
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s0$a */
    class a extends C1791c0.c {

        /* renamed from: b */
        final /* synthetic */ AtomicBoolean f2363b;

        /* renamed from: c */
        final /* synthetic */ AOLLoader.AOLStartCallback f2364c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, AtomicBoolean atomicBoolean, AOLLoader.AOLStartCallback aOLStartCallback) {
            super(str);
            this.f2363b = atomicBoolean;
            this.f2364c = aOLStartCallback;
        }

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1797a(JSONObject jSONObject) {
            if (this.f2363b.compareAndSet(false, true)) {
                Context applicationContext = C1893s0.this.f2359c.getApplicationContext();
                C1791c0 c1791c0M1780a = C1791c0.m1780a();
                if (applicationContext == null) {
                    applicationContext = C1893s0.this.f2359c;
                }
                c1791c0M1780a.m1795c(applicationContext);
                C1893s0.this.f2362f = true;
                AOLLoader.AOLStartCallback aOLStartCallback = this.f2364c;
                if (aOLStartCallback != null) {
                    aOLStartCallback.onSuccess();
                }
            }
        }

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1796a(int i, String str) {
            AOLLoader.AOLStartCallback aOLStartCallback;
            if (this.f2363b.compareAndSet(false, true) && (aOLStartCallback = this.f2364c) != null) {
                aOLStartCallback.onError(i, str);
            }
        }
    }
}
