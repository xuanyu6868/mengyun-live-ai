package io.dcloud.p038p;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.weex.common.Constants;
import com.taobao.weex.common.WXConfig;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.p023ui.component.WXBasicComponentType;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.WebAppActivity;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IBoot;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.IConfusionMgr;
import io.dcloud.common.DHInterface.IDCloudWebviewClientListener;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IOnCreateSplashView;
import io.dcloud.common.DHInterface.IPdrModule;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebviewStateListener;
import io.dcloud.common.DHInterface.ReceiveSystemEventVoucher;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.p027io.UnicodeInputStream;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.p028ui.webview.WebViewFactory;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.MobilePhoneModel;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.core.permission.PermissionControler;
import io.dcloud.common.p032ui.PrivacyManager;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.AppStatus;
import io.dcloud.common.util.AppStatusBarManager;
import io.dcloud.common.util.AppStreamUtil;
import io.dcloud.common.util.Base64;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.CreateShortResultReceiver;
import io.dcloud.common.util.IOUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.LoadAppUtils;
import io.dcloud.common.util.Md5Utils;
import io.dcloud.common.util.NetworkTypeUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.TestUtil;
import io.dcloud.common.util.ThreadPool;
import io.dcloud.common.util.XmlUtil;
import io.dcloud.common.util.Zip4JUtil;
import io.dcloud.common.util.ZipUtils;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.feature.p034gg.dcloud.ADSim;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.e5 */
/* loaded from: classes2.dex */
class C1810e5 extends AbstractC1817f5 implements IApp, ISysEventListener {

    /* renamed from: H1 */
    public static String f1766H1 = "webapp";

    /* renamed from: B0 */
    ArrayList f1771B0;

    /* renamed from: R0 */
    private String f1809R0;

    /* renamed from: f0 */
    private String f1836f0;

    /* renamed from: g0 */
    private String f1838g0;

    /* renamed from: h0 */
    private String f1840h0;

    /* renamed from: i0 */
    private String f1842i0;

    /* renamed from: s */
    C1824g5 f1862s;

    /* renamed from: t1 */
    private IConfusionMgr f1867t1;

    /* renamed from: u1 */
    private String f1870u1;

    /* renamed from: y */
    C1892s f1880y;

    /* renamed from: t */
    BaseInfo.BaseAppInfo f1865t = null;

    /* renamed from: u */
    byte f1868u = 1;

    /* renamed from: v */
    boolean f1871v = false;

    /* renamed from: w */
    boolean f1874w = false;

    /* renamed from: x */
    boolean f1877x = false;

    /* renamed from: z */
    String f1883z = null;

    /* renamed from: A */
    String f1767A = "";

    /* renamed from: B */
    String f1770B = "";

    /* renamed from: C */
    String f1773C = "";

    /* renamed from: D */
    String f1776D = null;

    /* renamed from: E */
    String f1779E = "";

    /* renamed from: F */
    String f1782F = null;

    /* renamed from: G */
    String f1785G = null;

    /* renamed from: H */
    String f1788H = null;

    /* renamed from: I */
    String f1790I = null;

    /* renamed from: J */
    String f1792J = null;

    /* renamed from: K */
    String f1794K = null;

    /* renamed from: L */
    String f1796L = null;

    /* renamed from: M */
    boolean f1798M = true;

    /* renamed from: N */
    boolean f1800N = true;

    /* renamed from: O */
    boolean f1802O = true;

    /* renamed from: P */
    boolean f1804P = false;

    /* renamed from: Q */
    boolean f1806Q = true;

    /* renamed from: R */
    boolean f1808R = true;

    /* renamed from: S */
    boolean f1810S = false;

    /* renamed from: T */
    private String f1812T = null;

    /* renamed from: U */
    boolean f1814U = false;

    /* renamed from: V */
    private byte f1816V = 1;

    /* renamed from: W */
    private boolean f1818W = false;

    /* renamed from: X */
    private boolean f1820X = false;

    /* renamed from: Y */
    private boolean f1822Y = true;

    /* renamed from: Z */
    private boolean f1824Z = true;

    /* renamed from: a0 */
    private int f1826a0 = ADSim.INTISPLSH;

    /* renamed from: b0 */
    private int f1828b0 = 0;

    /* renamed from: c0 */
    private int f1830c0 = 0;

    /* renamed from: d0 */
    private String f1832d0 = null;

    /* renamed from: e0 */
    private String f1834e0 = null;

    /* renamed from: j0 */
    boolean f1844j0 = false;

    /* renamed from: k0 */
    private String f1846k0 = null;

    /* renamed from: l0 */
    String f1848l0 = null;

    /* renamed from: m0 */
    String f1850m0 = null;

    /* renamed from: n0 */
    String f1852n0 = null;

    /* renamed from: o0 */
    boolean f1854o0 = false;

    /* renamed from: p0 */
    String f1856p0 = "accept";

    /* renamed from: q0 */
    String f1858q0 = "file:///android_asset/data/dcloud_error.html";

    /* renamed from: r0 */
    String f1860r0 = null;

    /* renamed from: s0 */
    private String f1863s0 = null;

    /* renamed from: t0 */
    String f1866t0 = null;

    /* renamed from: u0 */
    private String f1869u0 = "-1";

    /* renamed from: v0 */
    private JSONObject f1872v0 = null;

    /* renamed from: w0 */
    private String f1875w0 = "";

    /* renamed from: x0 */
    private boolean f1878x0 = true;

    /* renamed from: y0 */
    private boolean f1881y0 = false;

    /* renamed from: z0 */
    private String f1884z0 = AbsoluteConst.UNI_V3;

    /* renamed from: A0 */
    private String f1768A0 = "fast";

    /* renamed from: C0 */
    HashMap f1774C0 = null;

    /* renamed from: D0 */
    JSONObject f1777D0 = null;

    /* renamed from: E0 */
    JSONObject f1780E0 = null;

    /* renamed from: F0 */
    JSONObject f1783F0 = null;

    /* renamed from: G0 */
    JSONObject f1786G0 = null;

    /* renamed from: H0 */
    JSONObject f1789H0 = null;

    /* renamed from: I0 */
    JSONObject f1791I0 = null;

    /* renamed from: J0 */
    JSONObject f1793J0 = null;

    /* renamed from: K0 */
    JSONObject f1795K0 = null;

    /* renamed from: L0 */
    JSONObject f1797L0 = null;

    /* renamed from: M0 */
    String f1799M0 = null;

    /* renamed from: N0 */
    String f1801N0 = null;

    /* renamed from: O0 */
    Intent f1803O0 = null;

    /* renamed from: P0 */
    IApp.IAppStatusListener f1805P0 = null;

    /* renamed from: Q0 */
    String f1807Q0 = null;

    /* renamed from: S0 */
    private String f1811S0 = "none";

    /* renamed from: T0 */
    boolean f1813T0 = false;

    /* renamed from: U0 */
    private boolean f1815U0 = false;

    /* renamed from: V0 */
    private boolean f1817V0 = false;

    /* renamed from: W0 */
    private String f1819W0 = "default";

    /* renamed from: X0 */
    private String f1821X0 = null;

    /* renamed from: Y0 */
    private String f1823Y0 = null;

    /* renamed from: Z0 */
    private String f1825Z0 = null;

    /* renamed from: a1 */
    private String f1827a1 = "";

    /* renamed from: b1 */
    protected boolean f1829b1 = false;

    /* renamed from: c1 */
    private boolean f1831c1 = false;

    /* renamed from: d1 */
    private boolean f1833d1 = false;

    /* renamed from: e1 */
    private String f1835e1 = null;

    /* renamed from: f1 */
    private String f1837f1 = null;

    /* renamed from: g1 */
    private boolean f1839g1 = false;

    /* renamed from: h1 */
    long f1841h1 = 0;

    /* renamed from: i1 */
    boolean f1843i1 = true;

    /* renamed from: j1 */
    boolean f1845j1 = false;

    /* renamed from: k1 */
    boolean f1847k1 = false;

    /* renamed from: l1 */
    ArrayList f1849l1 = new ArrayList();

    /* renamed from: m1 */
    ArrayList f1851m1 = new ArrayList();

    /* renamed from: n1 */
    String f1853n1 = null;

    /* renamed from: o1 */
    String f1855o1 = null;

    /* renamed from: p1 */
    private String f1857p1 = "";

    /* renamed from: q1 */
    private boolean f1859q1 = false;

    /* renamed from: r1 */
    private String f1861r1 = null;

    /* renamed from: s1 */
    private int f1864s1 = 1;

    /* renamed from: v1 */
    IWebviewStateListener f1873v1 = null;

    /* renamed from: w1 */
    boolean f1876w1 = false;

    /* renamed from: x1 */
    JSONObject f1879x1 = null;

    /* renamed from: y1 */
    private boolean f1882y1 = false;

    /* renamed from: z1 */
    private String f1885z1 = "none";

    /* renamed from: A1 */
    private String f1769A1 = AbsoluteConst.INSTALL_OPTIONS_FORCE;

    /* renamed from: B1 */
    private String f1772B1 = null;

    /* renamed from: C1 */
    private String f1775C1 = null;

    /* renamed from: D1 */
    boolean f1778D1 = true;

    /* renamed from: E1 */
    HashMap f1781E1 = null;

    /* renamed from: F1 */
    String f1784F1 = null;

    /* renamed from: G1 */
    boolean f1787G1 = false;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e5$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DHFile.deleteFile(BaseInfo.sBaseWap2AppTemplatePath + "wap2app_temp/");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e5$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DHFile.deleteFile(BaseInfo.sBaseWap2AppTemplatePath + "wap2app_temp/");
                DHFile.deleteFile(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template.zip");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e5$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ICallBack f1888a;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.e5$c$a */
        class a implements MessageHandler.IMessages {
            a() {
            }

            @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
            public void execute(Object obj) {
                c.this.f1888a.onCallBack(0, null);
            }
        }

        c(ICallBack iCallBack) {
            this.f1888a = iCallBack;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            String str = BaseInfo.sCacheFsAppsPath + C1810e5.this.f1917o + DeviceInfo.sSeparatorChar + BaseInfo.APP_WWW_FS_DIR;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Logger.m894d(C1810e5.f1766H1, C1810e5.this.f1917o + " copy resoure begin!!!");
            DHFile.delete(str);
            DHFile.copyDir(C1810e5.this.f1846k0, str);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Logger.m894d(C1810e5.f1766H1, C1810e5.this.f1917o + " copy resoure end!!! useTime=" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            C1810e5.this.f1816V = (byte) 0;
            C1810e5.this.setAppDataPath(str);
            C1810e5 c1810e5 = C1810e5.this;
            BaseInfo.BaseAppInfo baseAppInfo = c1810e5.f1865t;
            if (baseAppInfo != null) {
                baseAppInfo.saveToBundleData(c1810e5.getActivity());
            }
            MessageHandler.sendMessage(new a(), null);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e5$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f1891a;

        d(String str) {
            this.f1891a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            TestUtil.PointTime.commitTid(C1810e5.this.getActivity(), this.f1891a, null, C1810e5.this.f1801N0, 1);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e5$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DHFile.deleteFile(C1810e5.this.obtainAppTempPath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e5$f */
    static /* synthetic */ class f {

        /* renamed from: a */
        static final /* synthetic */ int[] f1894a;

        static {
            int[] iArr = new int[IApp.ConfigProperty.ThridInfo.values().length];
            f1894a = iArr;
            try {
                iArr[IApp.ConfigProperty.ThridInfo.OverrideUrlJsonData.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.OverrideResourceJsonData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.SecondWebviewJsonData.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.LaunchWebviewJsonData.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.TitleNViewJsonData.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.SitemapJsonData.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.URDJsonData.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.DirectPageJsonData.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1894a[IApp.ConfigProperty.ThridInfo.Tabbar.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    C1810e5(C1892s c1892s, String str, byte b2) {
        this.f1862s = null;
        this.f1880y = null;
        this.f1771B0 = null;
        this.f1880y = c1892s;
        this.f1917o = str;
        m1962b(b2);
        this.f1867t1 = C1839j0.m2209c();
        this.f1862s = new C1824g5();
        this.f1771B0 = new ArrayList(2);
        this.f1919q = AppRuntime.isUniApp(str);
    }

    /* renamed from: d */
    private void m1945d() {
    }

    /* renamed from: e */
    private void m1946e() throws JSONException {
        JSONObject jSONObject = this.f1795K0;
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("webviewid");
                if (TextUtils.isEmpty(strOptString)) {
                    this.f1795K0.put("webviewid", IntentConst.DIRECT_PAGE);
                }
                if (this.f1917o.equals(strOptString)) {
                    this.f1793J0 = this.f1795K0.optJSONObject("titleNView");
                    return;
                }
                JSONObject jSONObjectOptJSONObject = this.f1795K0.has("titleNView") ? this.f1795K0.optJSONObject("titleNView") : null;
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    this.f1795K0.put("titleNView", jSONObjectOptJSONObject);
                }
                jSONObjectOptJSONObject.put("autoBackButton", true);
                if (jSONObjectOptJSONObject.has("homeButton")) {
                    return;
                }
                jSONObjectOptJSONObject.put("homeButton", true);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    private boolean m1947e(String str) {
        return false;
    }

    /* renamed from: f */
    private void m1948f() {
        try {
            int iRename = DHFile.rename(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/", BaseInfo.sBaseWap2AppTemplatePath + "wap2app_temp/");
            DHFile.copyDir("data/wap2app", BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/");
            if (iRename == 1) {
                ThreadPool.self().addThreadTask(new a());
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: h */
    private JSONObject m1949h() {
        JSONObject jSONObjectM1933a = null;
        try {
            InputStream inputStreamObtainResInStream = obtainResInStream("_www/__template.json");
            if (inputStreamObtainResInStream == null) {
                return null;
            }
            jSONObjectM1933a = m1933a(inputStreamObtainResInStream);
            IOUtil.close(inputStreamObtainResInStream);
            return jSONObjectM1933a;
        } catch (Exception e2) {
            e2.printStackTrace();
            return jSONObjectM1933a;
        }
    }

    /* renamed from: i */
    private JSONObject m1950i() {
        ThreadPool threadPoolSelf;
        b bVar;
        JSONObject jSONObject = null;
        try {
            boolean z = true;
            boolean z2 = false;
            if (BaseInfo.sCoverApkRuning) {
                if (new File(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json").exists()) {
                    InputStream inputStream = PlatformUtil.getInputStream(BaseInfo.sBaseConfigTemplatePath);
                    JSONObject jSONObjectM1933a = m1933a(inputStream);
                    String strOptString = jSONObjectM1933a.optString("version");
                    IOUtil.close(inputStream);
                    InputStream inputStream2 = DHFile.getInputStream(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json");
                    JSONObject jSONObjectM1933a2 = m1933a(inputStream2);
                    String strOptString2 = jSONObjectM1933a2.optString("version");
                    IOUtil.close(inputStream2);
                    BaseInfo.mWap2appTemplateFiles.clear();
                    BaseInfo.mW2AE.clear();
                    if (BaseInfo.BaseAppInfo.compareVersion(strOptString, strOptString2)) {
                        m1948f();
                        jSONObject = jSONObjectM1933a;
                        z2 = true;
                    } else {
                        jSONObject = jSONObjectM1933a2;
                    }
                }
            }
            if (DHFile.isExist(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template.zip")) {
                DHFile.rename(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/", BaseInfo.sBaseWap2AppTemplatePath + "wap2app_temp/");
                try {
                    try {
                        ZipUtils.upZipFile(new File(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template.zip"), BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/");
                        threadPoolSelf = ThreadPool.self();
                        bVar = new b();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        threadPoolSelf = ThreadPool.self();
                        bVar = new b();
                        z = z2;
                    }
                    threadPoolSelf.addThreadTask(bVar);
                } catch (Throwable th) {
                    ThreadPool.self().addThreadTask(new b());
                    throw th;
                }
            } else {
                if (new File(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json").exists()) {
                    z = z2;
                } else {
                    m1948f();
                }
            }
            if (!z && !TextUtils.isEmpty(BaseInfo.sWap2AppTemplateVersion) && BaseInfo.mWap2appTemplateFiles.size() != 0 && this.f1867t1.getData("__w2a__template__") != null) {
                return jSONObject;
            }
            if (!DHFile.isExist(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json")) {
                return jSONObject;
            }
            InputStream inputStream3 = DHFile.getInputStream(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json");
            JSONObject jSONObjectM1933a3 = m1933a(inputStream3);
            IOUtil.close(inputStream3);
            BaseInfo.mWap2appTemplateFiles.clear();
            BaseInfo.mW2AE.clear();
            this.f1867t1.removeData("__w2a__template__");
            return jSONObjectM1933a3;
        } catch (Exception e3) {
            e3.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: l */
    private void m1951l() {
        String[] strArrSplit;
        this.f1781E1 = new HashMap();
        String string = C1370SP.getOrCreateBundle(getActivity(), this.f1917o + "_1").getString("Authorize", null);
        this.f1784F1 = string;
        if (string == null || (strArrSplit = string.split("&")) == null || strArrSplit.length <= 0) {
            return;
        }
        for (String str : strArrSplit) {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit2 = str.split("=");
                this.f1781E1.put(strArrSplit2[0], Integer.valueOf(Integer.parseInt(strArrSplit2[1])));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1952x() {
        boolean z;
        if (BaseInfo.isWap2AppAppid(this.f1917o)) {
            JSONObject jSONObjectM1950i = m1950i();
            String strOptString = jSONObjectM1950i == null ? BaseInfo.sWap2AppTemplateVersion : jSONObjectM1950i.optString("version");
            try {
                JSONObject jSONObjectM1949h = m1949h();
                if (jSONObjectM1949h != null) {
                    String strOptString2 = jSONObjectM1949h.optString("version");
                    if (TextUtils.isEmpty(strOptString2) || !BaseInfo.BaseAppInfo.compareVersion(strOptString2, strOptString)) {
                        z = false;
                    } else {
                        DHFile.deleteFile(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/");
                        BaseInfo.mWap2appTemplateFiles.clear();
                        BaseInfo.mW2AE.clear();
                        strOptString = strOptString2;
                        jSONObjectM1950i = jSONObjectM1949h;
                        z = true;
                    }
                }
                if (BaseInfo.mWap2appTemplateFiles.size() == 0) {
                    if (jSONObjectM1950i == null || !jSONObjectM1950i.has("files")) {
                        String[] list = new File(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/").list();
                        if (list != null) {
                            for (String str : list) {
                                BaseInfo.mWap2appTemplateFiles.add(str);
                            }
                        }
                    } else {
                        JSONArray jSONArrayOptJSONArray = jSONObjectM1950i.optJSONArray("files");
                        int length = jSONArrayOptJSONArray.length();
                        boolean z2 = obtainRunningAppMode() == 1;
                        for (int i = 0; i < length; i++) {
                            String strOptString3 = jSONArrayOptJSONArray.optString(i);
                            BaseInfo.mWap2appTemplateFiles.add(strOptString3);
                            if (z) {
                                if (z2) {
                                    DHFile.copyAssetsFile(BaseInfo.sBaseResAppsPath + this.f1917o + "/www/" + strOptString3, BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/" + strOptString3);
                                } else {
                                    DHFile.copyFile(BaseInfo.sCacheFsAppsPath + this.f1917o + "/www/" + strOptString3, BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/" + strOptString3, true, false);
                                }
                            }
                        }
                        if (z && !BaseInfo.mWap2appTemplateFiles.contains("__template.json")) {
                            if (z2) {
                                DHFile.copyAssetsFile(BaseInfo.sBaseResAppsPath + this.f1917o + "/www/__template.json", BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json");
                            } else {
                                DHFile.copyFile(BaseInfo.sCacheFsAppsPath + this.f1917o + "/www/__template.json", BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json", true, false);
                            }
                        }
                    }
                }
                if ((z || this.f1867t1.getData("__w2a__template__") == null) && jSONObjectM1950i != null && jSONObjectM1950i.has(IApp.ConfigProperty.CONFIG_CONFUSION)) {
                    byte[] bArrDecode2bytes = Base64.decode2bytes(jSONObjectM1950i.optString(IApp.ConfigProperty.CONFIG_CONFUSION));
                    Context activity = getActivity();
                    if (activity == null) {
                        activity = DeviceInfo.sApplicationContext;
                    }
                    String strHandleEncryption = this.f1867t1.handleEncryption(activity, bArrDecode2bytes);
                    if (PdrUtil.isEmpty(strHandleEncryption)) {
                        strHandleEncryption = "{}";
                    }
                    this.f1867t1.removeData("__w2a__template__");
                    this.f1867t1.recordEncryptionResources("__w2a__template__", new JSONObject(strHandleEncryption));
                }
                BaseInfo.sTemplateModifyTime = new File(BaseInfo.sBaseWap2AppTemplatePath + "wap2app__template/__template.json").lastModified();
                BaseInfo.sWap2AppTemplateVersion = strOptString;
                this.f1776D = strOptString;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void addAllFeaturePermission() {
        PermissionControler.registerRootPermission(this.f1917o);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void addFeaturePermission(String str) {
        this.f1771B0.add(str.toLowerCase(Locale.ENGLISH));
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void applyMani() throws JSONException, NoSuchAlgorithmException {
        try {
            m1959a(DHFile.getInputStream(DHFile.createFileHandler(m1955a(BaseInfo.sConfigXML))), this.f1917o, null);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void applySmartUpdate() {
        m1961a(false);
    }

    /* renamed from: b */
    void m1963b(InputStream inputStream) {
    }

    /* renamed from: b */
    boolean m1965b(String str, JSONObject jSONObject) {
        boolean z;
        HashMap<String, BaseInfo.BaseAppInfo> map;
        InputStream inputStream = null;
        try {
            this.f1917o = str;
            this.f1867t1.removeData(str);
            m1973k();
            if (this.f1816V == 0 || !((map = BaseInfo.mBaseAppInfoSet) == null || map.containsKey(this.f1917o))) {
                inputStream = DHFile.getInputStream(DHFile.createFileHandler(m1955a(BaseInfo.sConfigXML)));
                if (inputStream == null && (inputStream = PlatformUtil.getResInputStream(m1955a(BaseInfo.sConfigXML))) != null) {
                    this.f1816V = (byte) 1;
                }
            } else if (this.f1816V == 1) {
                inputStream = PlatformUtil.getResInputStream(m1955a(BaseInfo.sConfigXML));
            }
            if (BaseInfo.isWap2AppAppid(this.f1917o)) {
                m1952x();
                z = false;
            } else {
                z = true;
            }
            if (inputStream == null) {
                if (BaseInfo.isWap2AppAppid(this.f1917o) && !TextUtils.isEmpty(this.f1853n1)) {
                    return true;
                }
                if (m1978q() && !TextUtils.isEmpty(this.f1860r0)) {
                    return true;
                }
                C1824g5 c1824g5 = this.f1862s;
                c1824g5.f1957a = true;
                if (c1824g5.f1959c) {
                    c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_WWW_MANIFEST_NOT_EXIST, DOMException.MSG_RUNTIME_WGTU_WWW_MANIFEST_NOT_EXIST);
                } else {
                    c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGT_MANIFEST_NOT_EXIST, DOMException.MSG_RUNTIME_WGT_MANIFEST_NOT_EXIST);
                }
                return false;
            }
            boolean zM1959a = m1959a(inputStream, str, jSONObject);
            if (z) {
                m1952x();
            }
            C1824g5 c1824g52 = this.f1862s;
            if (c1824g52 != null && c1824g52.f1957a) {
                Logger.m901i("WebApp", "InstallError---msg=" + this.f1862s.f1958b);
            }
            IActivityHandler iActivityHandler = DCloudAdapterUtil.getIActivityHandler(getActivity());
            if (iActivityHandler != null) {
                iActivityHandler.updateSplash(this.f1866t0);
            }
            this.f1871v = true;
            return zM1959a;
        } catch (Exception e2) {
            Logger.m904w("parseConfig", e2);
            return false;
        } finally {
            IOUtil.close((InputStream) null);
        }
    }

    /* renamed from: c */
    void m1966c() {
        Activity activity = this.f1903a;
        if (activity != null && (activity instanceof WebAppActivity)) {
            ((WebAppActivity) activity).onAppActive(this.f1917o);
            ((WebAppActivity) this.f1903a).onAppActive(this);
        }
        diyStatusBarState();
        setStatus((byte) 3);
        this.f1904b.onAppActive(this);
        callSysEventListener(ISysEventListener.SysEventType.onWebAppForeground, IntentConst.obtainArgs(obtainWebAppIntent(), this.f1917o));
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean callSysEventListener(ISysEventListener.SysEventType sysEventType, Object obj) {
        HashMap map = this.f1774C0;
        boolean zOnExecute = false;
        if (map == null) {
            return false;
        }
        ArrayList arrayList = (ArrayList) map.get(sysEventType);
        ArrayList arrayList2 = (ArrayList) this.f1774C0.get(ISysEventListener.SysEventType.AllSystemEvent);
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        if (arrayList2 != null) {
            arrayList3.addAll(arrayList2);
        }
        for (int size = arrayList3.size() - 1; size >= 0; size--) {
            ISysEventListener iSysEventListener = (ISysEventListener) arrayList3.get(size);
            if (m1937a(iSysEventListener, sysEventType) && (zOnExecute || iSysEventListener.onExecute(sysEventType, obj)) && !m1936a(sysEventType)) {
                return zOnExecute;
            }
        }
        return zOnExecute;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean checkIsCustomPath() {
        return this.f1854o0;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void checkOrLoadlaunchWebview() {
        C1892s c1892s = this.f1880y;
        if (c1892s != null) {
            AdaFrameView adaFrameView = (AdaFrameView) c1892s.processEvent(IMgr.MgrType.WindowMgr, 46, obtainAppId());
            Logger.m894d("Direct_page", "checkOrLoadlaunchWebview " + manifestBeParsed() + ";adaFrameView=" + adaFrameView);
            this.f1876w1 = manifestBeParsed() ^ true;
            if (adaFrameView == null || !manifestBeParsed()) {
                return;
            }
            adaFrameView.obtainWebView().checkIfNeedLoadOriginalUrl();
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean checkPrivateDir(String str) {
        return str.startsWith(obtainAppDataPath()) || str.startsWith(BaseInfo.REL_PRIVATE_WWW_DIR);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String checkPrivateDirAndCopy2Temp(String str) throws IOException {
        if (obtainRunningAppMode() == 1 && checkPrivateDir(str)) {
            String str2 = "/" + BaseInfo.APP_WWW_FS_DIR;
            String strSubstring = str.substring(str.indexOf(str2) + str2.length());
            String str3 = this.f1846k0 + strSubstring;
            str = obtainAppTempPath() + strSubstring;
            if (!DHFile.exists(str)) {
                DHFile.copyAssetsFile(str3, str);
            }
        }
        return str;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean checkSchemeWhite(String str) {
        if (!m1978q()) {
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = this.f1851m1;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str2 = (String) obj;
                if (!TextUtils.equals(str2, "*")) {
                    if (str.startsWith(str2 + ":")) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean checkWhiteUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f1849l1.contains("*") || this.f1849l1.contains(str);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void clearRuntimeArgs() {
        this.f1779E = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    @Override // io.dcloud.common.DHInterface.IApp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String convert2AbsFullPath(String str, String str2) {
        boolean z = true;
        try {
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (PdrUtil.isEmpty(str2)) {
            if (!PdrUtil.isEmpty(str2)) {
                int iIndexOf = str2.indexOf(Operators.CONDITION_IF_STRING);
                if (iIndexOf > 0) {
                    str2 = str2.substring(0, iIndexOf);
                }
                if (str2.startsWith("_documents/")) {
                    return BaseInfo.sDocumentFullPath + str2.substring(11);
                }
                if (str2.startsWith(BaseInfo.REL_PUBLIC_DOCUMENTS_DIR)) {
                    return BaseInfo.sDocumentFullPath + str2.substring(10);
                }
                if (str2.startsWith(AbsoluteConst.MINI_SERVER_APP_DOC)) {
                    return obtainAppDocPath() + str2.substring(5);
                }
                if (str2.startsWith(BaseInfo.REL_PRIVATE_DOC_DIR)) {
                    return obtainAppDocPath() + str2.substring(4);
                }
                if (str2.startsWith("_downloads/")) {
                    return BaseInfo.sDownloadFullPath + str2.substring(11);
                }
                if (str2.startsWith(BaseInfo.REL_PUBLIC_DOWNLOADS_DIR)) {
                    return BaseInfo.sDownloadFullPath + str2.substring(10);
                }
                if (str2.startsWith(AbsoluteConst.MINI_SERVER_APP_WWW)) {
                    byte b2 = this.f1816V;
                    if (b2 != 1) {
                        if (b2 != 0) {
                            return str2;
                        }
                        return this.f1846k0 + str2.substring(5);
                    }
                    return BaseInfo.sBaseResAppsPath + this.f1917o + "/" + BaseInfo.APP_WWW_FS_DIR + str2.substring(5);
                }
                if (str2.startsWith(BaseInfo.REL_PRIVATE_WWW_DIR)) {
                    byte b3 = this.f1816V;
                    if (b3 != 1) {
                        if (b3 != 0) {
                            return str2;
                        }
                        return this.f1846k0 + str2.substring(4);
                    }
                    return BaseInfo.sBaseResAppsPath + this.f1917o + "/" + BaseInfo.APP_WWW_FS_DIR + str2.substring(4);
                }
                if (str2.startsWith(DeviceInfo.FILE_PROTOCOL)) {
                    return str2.substring(7);
                }
                if (str2.startsWith("content://") || str2.startsWith(DeviceInfo.sDeviceRootDir)) {
                    return str2;
                }
                if (str2.startsWith("http://localhost")) {
                    String strSubstring = str2.substring(16);
                    return convert2AbsFullPath(null, strSubstring.substring(strSubstring.indexOf("/") + 1));
                }
                if (!str2.startsWith("/") && str != null) {
                    z = false;
                } else if (str2.startsWith("/")) {
                    str2 = str2.substring(1);
                }
                if (str != null) {
                    if (str.startsWith(SDK.ANDROID_ASSET)) {
                        str = str.substring(22);
                    } else if (str.startsWith(DeviceInfo.FILE_PROTOCOL)) {
                        str = str.substring(7);
                    }
                }
                if (str != null && !z) {
                    return PdrUtil.standardizedURL(str, str2);
                }
                if (!z) {
                    return str2;
                }
                String strObtainAppDataPath = obtainAppDataPath();
                if (str != null && !PdrUtil.isEquals(str, strObtainAppDataPath) && str.contains("/www/")) {
                    strObtainAppDataPath = str.substring(0, str.indexOf("/www/") + 5);
                }
                return strObtainAppDataPath + m1940b(str2);
            }
        } else if (this.f1816V != 1 || !PlatformUtil.isResFileExists(str2)) {
            if (!DHFile.isExist(str2)) {
            }
        }
        return str2;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String convert2LocalFullPath(String str, String str2) throws Throwable {
        String strConvert2AbsFullPath = convert2AbsFullPath(str, str2);
        byte b2 = this.f1816V;
        if (b2 == 1 || DeviceInfo.isPrivateDirectory) {
            InputStream resInputStream = b2 == 1 ? PlatformUtil.getResInputStream(strConvert2AbsFullPath) : PlatformUtil.getInputStream(strConvert2AbsFullPath);
            if (resInputStream != null) {
                strConvert2AbsFullPath = obtainAppTempPath() + System.currentTimeMillis();
                try {
                    DHFile.writeFile(resInputStream, strConvert2AbsFullPath);
                    resInputStream.close();
                    return strConvert2AbsFullPath;
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return strConvert2AbsFullPath;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String convert2RelPath(String str) {
        try {
            int length = obtainAppDataPath().length();
            int length2 = obtainAppDocPath().length();
            int length3 = BaseInfo.sDocumentFullPath.length();
            int length4 = BaseInfo.sDownloadFullPath.length();
            if (str.startsWith(obtainAppDataPath())) {
                return BaseInfo.REL_PRIVATE_WWW_DIR + str.substring(length - 1);
            }
            int i = length - 1;
            if (str.startsWith(obtainAppDataPath().substring(0, i))) {
                return BaseInfo.REL_PRIVATE_WWW_DIR + str.substring(i, str.length());
            }
            if (str.startsWith(obtainAppDocPath())) {
                return BaseInfo.REL_PRIVATE_DOC_DIR + str.substring(length2 - 1);
            }
            int i2 = length2 - 1;
            if (str.startsWith(obtainAppDocPath().substring(0, i2))) {
                return BaseInfo.REL_PRIVATE_DOC_DIR + str.substring(i2);
            }
            if (str.startsWith(BaseInfo.sDocumentFullPath)) {
                return BaseInfo.REL_PUBLIC_DOCUMENTS_DIR + str.substring(length3 - 1);
            }
            int i3 = length3 - 1;
            if (str.startsWith(BaseInfo.sDocumentFullPath.substring(0, i3))) {
                return BaseInfo.REL_PUBLIC_DOCUMENTS_DIR + str.substring(i3);
            }
            if (str.startsWith(BaseInfo.sDownloadFullPath)) {
                return BaseInfo.REL_PUBLIC_DOWNLOADS_DIR + str.substring(length4 - 1);
            }
            int i4 = length4 - 1;
            if (!str.startsWith(BaseInfo.sDownloadFullPath.substring(0, i4))) {
                return str;
            }
            return BaseInfo.REL_PUBLIC_DOWNLOADS_DIR + str.substring(i4);
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String convert2WebviewFullPath(String str, String str2) {
        boolean z;
        if (!PdrUtil.isEmpty(str2)) {
            if (this.f1814U) {
                if (!str2.startsWith(DeviceInfo.HTTP_PROTOCOL)) {
                    return this.f1863s0 + str2;
                }
            } else if (!str2.startsWith(DeviceInfo.FILE_PROTOCOL) && !str2.startsWith(DeviceInfo.HTTP_PROTOCOL) && !str2.startsWith(DeviceInfo.HTTPS_PROTOCOL)) {
                try {
                    if (DHFile.isExist(str2)) {
                        return "file:///" + m1940b(str2);
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                if (str2.startsWith(DeviceInfo.sDeviceRootDir)) {
                    return DeviceInfo.FILE_PROTOCOL + str2;
                }
                if (str2.startsWith("/")) {
                    z = true;
                    str2 = str2.substring(1);
                } else {
                    z = false;
                }
                if (str2.startsWith(BaseInfo.REL_PRIVATE_WWW_DIR)) {
                    return obtainWebviewBaseUrl() + m1940b(str2.substring(4));
                }
                if (str2.startsWith(BaseInfo.REL_PUBLIC_DOCUMENTS_DIR)) {
                    return DeviceInfo.FILE_PROTOCOL + BaseInfo.sDocumentFullPath + m1940b(str2.substring(10));
                }
                if (str2.startsWith(BaseInfo.REL_PRIVATE_DOC_DIR)) {
                    return DeviceInfo.FILE_PROTOCOL + obtainAppDocPath() + m1940b(str2.substring(4));
                }
                if (str2.startsWith(BaseInfo.REL_PUBLIC_DOWNLOADS_DIR)) {
                    return DeviceInfo.FILE_PROTOCOL + BaseInfo.sDownloadFullPath + m1940b(str2.substring(10));
                }
                if (str != null && !z) {
                    return PdrUtil.standardizedURL(str, str2);
                }
                String strObtainWebviewBaseUrl = obtainWebviewBaseUrl();
                if (str != null && !PdrUtil.isEquals(str, strObtainWebviewBaseUrl) && str.contains("/www/")) {
                    strObtainWebviewBaseUrl = str.substring(0, str.indexOf("/www/") + 5);
                }
                return strObtainWebviewBaseUrl + m1940b(str2);
            }
        }
        return str2;
    }

    /* renamed from: d */
    JSONObject m1968d(String str) throws IOException {
        if (this.f1879x1 == null) {
            m1974m();
        }
        if (this.f1879x1 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return PdrUtil.getSitemapParameters(this.f1879x1, obtainAppId(), str);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void deleteAppTemp() {
        ThreadPool.self().addThreadTask(new e(), true);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void diyStatusBarState() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AppStatusBarManager appStatusBarManager = this.f1915m;
        if (appStatusBarManager == null) {
            return;
        }
        if (this.f1911i) {
            appStatusBarManager.setFullScreen(getActivity(), this.f1911i);
        } else {
            if (appStatusBarManager.checkImmersedStatusBar(getActivity(), this.f1829b1)) {
                BaseInfo.isImmersive = true;
                this.f1915m.setImmersive(getActivity(), true);
            } else {
                BaseInfo.isImmersive = false;
                this.f1915m.setImmersive(getActivity(), false);
            }
            if (getActivity() != null) {
                if (PdrUtil.isEmpty(this.f1821X0)) {
                    this.f1915m.setStatusBarColor(getActivity(), BaseInfo.mDeStatusBarBackground);
                } else {
                    this.f1915m.setStatusBarColor(getActivity(), this.f1821X0.startsWith("#") ? PdrUtil.stringToColor(this.f1821X0) : 0);
                }
            }
            this.f1915m.setStatusBarMode(getActivity(), this.f1827a1);
        }
        if (this.f1915m.isFullScreenOrImmersive()) {
            updateScreenInfo(2);
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String forceShortCut() {
        return this.f1769A1;
    }

    /* renamed from: g */
    boolean m1971g(String str) {
        setRuntimeArgs(str);
        setStatus((byte) 3);
        Object objProcessEvent = this.f1880y.processEvent(IMgr.MgrType.WindowMgr, 41, new Object[]{this, convert2WebviewFullPath(null, this.f1860r0), Boolean.valueOf(this.f1813T0)});
        if (objProcessEvent == null) {
            return true;
        }
        return Boolean.parseBoolean(String.valueOf(objProcessEvent));
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public IConfusionMgr getConfusionMgr() {
        return this.f1867t1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String getDirectPage() {
        return this.f1853n1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public IApp.IAppStatusListener getIAppStatusListener() {
        return this.f1805P0;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String getOriginalDirectPage() {
        return this.f1855o1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String getPathByType(byte b2) {
        if (b2 == 0) {
            return obtainAppDataPath();
        }
        if (b2 == 1) {
            return obtainAppDocPath();
        }
        if (b2 == 2) {
            return BaseInfo.sDocumentFullPath;
        }
        if (b2 == 3) {
            return BaseInfo.sDownloadFullPath;
        }
        if (b2 != -1) {
            return null;
        }
        return BaseInfo.sBaseResAppsPath + this.f1917o + "/" + BaseInfo.APP_WWW_FS_DIR;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String getPopGesture() {
        return this.f1811S0;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public int getQuitModel() {
        return this.f1864s1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String getSystemInfo() throws JSONException {
        try {
            if (DeviceInfo.sSystemInfo == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(DeviceInfo.sSystemInfo.toString());
            jSONObject.put("uniCompileVersion", this.f1869u0);
            jSONObject.put("uniRuntimeVersion", BaseInfo.uniVersionV3);
            jSONObject.put("browserName", WebViewFactory.isOther() ? "x5webview" : "chrome");
            jSONObject.put("appId", BaseInfo.sCurrentAppOriginalAppid);
            jSONObject.put(WXConfig.appName, this.f1866t0);
            if (SDK.isUniMP) {
                jSONObject.put(WXConfig.appVersion, this.f1767A);
                jSONObject.put("appVersionCode", this.f1770B);
            } else {
                jSONObject.put(WXConfig.appVersion, m1939b(getActivity()));
                jSONObject.put("appVersionCode", m1930a((Context) getActivity()));
            }
            jSONObject.put("appWgtVersion", this.f1767A);
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean isOnAppRunningMode() {
        return this.f1816V == 1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean isUniApp() {
        return this.f1919q;
    }

    /* renamed from: j */
    public float m1972j() {
        return (PermissionControler.checkPermission(this.f1917o, IFeature.F_DEVICE.toLowerCase(Locale.ENGLISH)) && getActivity() != null && NetworkTypeUtil.getNetworkType(getActivity()) == 4) ? 1000.0f : 0.0f;
    }

    /* renamed from: k */
    void m1973k() {
        if (PdrUtil.isEmpty(this.f1846k0) || !DeviceInfo.startsWithSdcard(this.f1846k0)) {
            setAppDataPath(BaseInfo.sCacheFsAppsPath + this.f1917o + "/" + BaseInfo.REAL_PRIVATE_WWW_DIR);
        }
        if (PdrUtil.isEmpty(this.f1772B1) || !DeviceInfo.startsWithSdcard(this.f1772B1)) {
            setAppDocPath(BaseInfo.sBaseFsAppsPath + this.f1917o + "/" + BaseInfo.REAL_PRIVATE_DOC_DIR);
        }
        if (PdrUtil.isEmpty(this.f1775C1) || !DeviceInfo.startsWithSdcard(this.f1775C1)) {
            this.f1775C1 = BaseInfo.sCacheFsAppsPath + this.f1917o + "/" + BaseInfo.APP_WEB_CHACHE;
        }
    }

    /* renamed from: m */
    void m1974m() throws IOException {
        File file = new File(m1944c(this.f1917o));
        if (file.exists()) {
            try {
                JSONObject jSONObject = new JSONObject(IOUtil.toString(new FileInputStream(file)));
                this.f1879x1 = jSONObject;
                this.f1773C = jSONObject.optString("version");
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        byte[] fileContent = PlatformUtil.getFileContent("data/sitemap/" + this.f1917o + ".json", 0);
        if (fileContent != null) {
            DHFile.writeFile(fileContent, 0, m1944c(this.f1917o));
            m1974m();
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean manifestBeParsed() {
        return this.f1871v || SDK.IntegratedMode.WEBVIEW == BaseInfo.sRuntimeMode;
    }

    /* renamed from: n */
    public boolean m1975n() {
        if (m1978q() && this.f1871v) {
            return this.f1804P;
        }
        return true;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean needRefreshApp() {
        return this.f1847k1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean needReload() {
        return this.f1845j1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m1976o() {
        String strOptString = "";
        if (!PdrUtil.isEmpty(BaseInfo.uniVersionV3)) {
            strOptString = BaseInfo.uniVersionV3;
        } else if (BaseInfo.SyncDebug) {
            String str = (PlatformUtil.getResInputStream("uni-jsframework-dev.js") == null || SDK.isUniMPSDK()) ? "uni-jsframework.js" : "uni-jsframework-dev.js";
            try {
                strOptString = new JSONObject(new BufferedReader(new InputStreamReader(getActivity().getAssets().open(str))).readLine().substring(2)).optString("version");
                BaseInfo.setUniVersionV3(strOptString, getActivity());
            } catch (IOException | JSONException unused) {
            }
        }
        return ((!PdrUtil.isEmpty(this.f1875w0) && this.f1875w0.contains(strOptString) && !this.f1878x0) || this.f1881y0 || !this.f1871v || this.f1869u0.equals("-1") || this.f1869u0.trim().equals(strOptString) || PdrUtil.isEmpty(strOptString) || !this.f1919q) ? false : true;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAdaptationJs() throws IOException {
        if (this.f1812T == null && !PdrUtil.isEmpty(this.f1794K)) {
            byte[] fileContent = PlatformUtil.getFileContent(m1955a(this.f1794K), obtainRunningAppMode() == 1 ? 0 : 2);
            if (fileContent != null) {
                this.f1812T = new String(fileContent);
            } else {
                this.f1812T = "";
            }
        }
        return this.f1812T;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppDataPath() {
        String str = this.f1846k0;
        if (str != null) {
            return str;
        }
        return this.f1917o + "/www/";
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppDocPath() {
        return this.f1772B1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppId() {
        return this.f1917o;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", this.f1917o);
            jSONObject.put("versionName", this.f1767A);
            jSONObject.put("name", this.f1866t0);
            jSONObject.put("versionCode", this.f1770B);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppLog() {
        return BaseInfo.sBaseFsAppsPath + this.f1917o + "/log/";
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppName() {
        return this.f1866t0;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public byte obtainAppStatus() {
        return this.f1868u;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppTempPath() {
        return BaseInfo.sBaseFsAppsPath + this.f1917o + "/temp/";
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppVersionCode() {
        return this.f1770B;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppVersionName() {
        return this.f1767A;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAppWebCachePath() {
        return this.f1775C1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainConfigProperty(String str) {
        if (PdrUtil.isEquals(str, "adid")) {
            return this.f1801N0;
        }
        if (PdrUtil.isEquals(str, "launchError")) {
            return this.f1799M0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_AUTOCLOSE)) {
            return String.valueOf(this.f1822Y);
        }
        if (PdrUtil.isEquals(str, "timeout")) {
            return String.valueOf(this.f1826a0);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_DELAY)) {
            return String.valueOf(this.f1828b0);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_SPLASHSCREEN)) {
            return String.valueOf(this.f1818W);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_WAITING)) {
            return String.valueOf(this.f1820X);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_H5PLUS)) {
            return String.valueOf(this.f1808R);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_funSetUA)) {
            return String.valueOf(this.f1810S);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_USER_AGENT)) {
            return this.f1796L;
        }
        if (PdrUtil.isEquals(str, "error")) {
            return this.f1858q0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_FULLSCREEN)) {
            return String.valueOf(this.f1911i);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_UNTRUSTEDCA)) {
            return this.f1856p0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_LOADED_TIME)) {
            return this.f1807Q0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_RAM_CACHE_MODE)) {
            return this.f1809R0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_JSERROR)) {
            return this.f1800N + "";
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_CRASH)) {
            return this.f1798M + "";
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_USE_ENCRYPTION)) {
            return this.f1815U0 + "";
        }
        if (PdrUtil.isEquals(str, "w2a_delay")) {
            return String.valueOf(this.f1830c0);
        }
        if (PdrUtil.isEquals(str, "w2a_autoclose")) {
            return String.valueOf(this.f1824Z);
        }
        if (PdrUtil.isEquals(str, "wap2app_running_mode")) {
            return this.f1802O + "";
        }
        if (PdrUtil.isEquals(str, "injection")) {
            return this.f1843i1 + "";
        }
        if (PdrUtil.isEquals(str, "event")) {
            return this.f1832d0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_TARGET)) {
            return this.f1834e0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_LPLUSERQUIRE)) {
            return this.f1836f0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_SPLUSERQUIRE)) {
            return this.f1838g0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_LGEOLOCATION)) {
            return this.f1840h0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_SGEOLOCATION)) {
            return this.f1842i0;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_BC)) {
            return this.f1821X0 + "";
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_MODE)) {
            return this.f1827a1;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_IMMERSED)) {
            return this.f1829b1 + "";
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_LAUNCH_ISSTATUS)) {
            return String.valueOf(this.f1831c1);
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_LAUNCH_STATUSBAR_COLOR)) {
            return this.f1835e1;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_SECOND_ISATATUS)) {
            return String.valueOf(this.f1833d1);
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_SECOND_STATUSBAR_COLOR)) {
            return this.f1837f1;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_MAP_COORD_TYPE)) {
            return this.f1857p1;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.UNIAPP_WEEX_JS_SERVICE)) {
            return String.valueOf(this.f1839g1);
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.APP_UNIAPP_VERSION)) {
            return this.f1869u0;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_UNIAPP_CONTROL)) {
            return this.f1919q ? this.f1884z0 : "h5+";
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.UNI_NVUE_DATA)) {
            JSONObject jSONObject = this.f1872v0;
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.toString();
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_CONCATENATE)) {
            return this.f1806Q + "";
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.NVUE_LAUNCH_MODE)) {
            return this.f1768A0;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSON_KEY_DEBUG_REFRESH)) {
            return this.f1861r1;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.UNI_RESTART_TO_DIRECT)) {
            return String.valueOf(this.f1859q1);
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.APP_IS_UNIAPP)) {
            return String.valueOf(this.f1919q);
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_USE_V3_ENCRYPTION)) {
            return String.valueOf(this.f1817V0);
        }
        if (PdrUtil.isEquals(str, IntentConst.UNIMP_RUN_EXTRA_INFO)) {
            return this.f1870u1;
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public IWebviewStateListener obtainLaunchPageStateListener() {
        return this.f1873v1;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public Object obtainMgrData(IMgr.MgrType mgrType, int i, Object[] objArr) {
        return this.f1880y.processEvent(mgrType, i, objArr);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainOriginalAppId() {
        return this.f1883z;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public InputStream obtainResInStream(String str, String str2) {
        String strConvert2AbsFullPath = convert2AbsFullPath(str, str2);
        byte b2 = this.f1816V;
        if (b2 == 1) {
            if (!PdrUtil.isDeviceRootDir(strConvert2AbsFullPath)) {
                return PlatformUtil.getResInputStream(strConvert2AbsFullPath);
            }
            try {
                return DHFile.getInputStream(DHFile.createFileHandler(strConvert2AbsFullPath));
            } catch (IOException e2) {
                Logger.m904w("WebApp.obtainResInStream", e2);
                return null;
            }
        }
        if (b2 != 0) {
            return null;
        }
        try {
            return DHFile.getInputStream(DHFile.createFileHandler(strConvert2AbsFullPath));
        } catch (IOException e3) {
            Logger.m904w("WebApp.obtainResInStream", e3);
            return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public byte obtainRunningAppMode() {
        return this.f1816V;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainRuntimeArgs(boolean z) {
        return z ? JSONObject.quote(this.f1779E) : this.f1779E;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public AppStatusBarManager obtainStatusBarMgr() {
        return this.f1915m;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public JSONObject obtainThridInfo(IApp.ConfigProperty.ThridInfo thridInfo) throws IOException {
        switch (f.f1894a[thridInfo.ordinal()]) {
            case 1:
                return this.f1777D0;
            case 2:
                return this.f1783F0;
            case 3:
                return this.f1786G0;
            case 4:
                return this.f1789H0;
            case 5:
                return this.f1793J0;
            case 6:
                m1974m();
                return this.f1879x1;
            case 7:
                return this.f1880y.f2323g;
            case 8:
                return this.f1795K0;
            case 9:
                return this.f1780E0;
            default:
                return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainVersionSitemap() {
        return this.f1773C;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public Intent obtainWebAppIntent() {
        return this.f1803O0;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainWebviewBaseUrl() {
        return m1931a(this.f1816V);
    }

    @Override // io.dcloud.common.DHInterface.ISysEventListener
    public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
        byte b2 = this.f1868u;
        if (b2 == 3) {
            return callSysEventListener(sysEventType, obj);
        }
        if (b2 == 1 && (sysEventType == ISysEventListener.SysEventType.onWebAppStop || sysEventType == ISysEventListener.SysEventType.onStop)) {
            m1980s();
        }
        return false;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void onSplashClosed() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        diyStatusBarState();
    }

    /* renamed from: p */
    public boolean m1977p() {
        return this.f1868u == 3;
    }

    /* renamed from: q */
    public boolean m1978q() {
        Intent intentObtainWebAppIntent = obtainWebAppIntent();
        if (intentObtainWebAppIntent != null) {
            boolean z = this.f1787G1;
            this.f1787G1 = intentObtainWebAppIntent.getBooleanExtra(IntentConst.IS_STREAM_APP, z) | z;
        }
        return this.f1787G1;
    }

    /* renamed from: r */
    public boolean m1979r() {
        Logger.m894d(Logger.AppMgr_TAG, this.f1917o + " onStop");
        IApp.IAppStatusListener iAppStatusListener = this.f1805P0;
        if (iAppStatusListener != null) {
            return iAppStatusListener.onStop();
        }
        return true;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void registerSysEventListener(ISysEventListener iSysEventListener, ISysEventListener.SysEventType sysEventType) {
        if (this.f1774C0 == null) {
            this.f1774C0 = new HashMap(1);
        }
        ArrayList arrayList = (ArrayList) this.f1774C0.get(sysEventType);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f1774C0.put(sysEventType, arrayList);
        }
        arrayList.add(iSysEventListener);
    }

    /* renamed from: s */
    public void m1980s() {
        this.f1849l1.clear();
        this.f1851m1.clear();
        Activity activity = this.f1903a;
        if (activity != null && (activity instanceof WebAppActivity)) {
            ((WebAppActivity) activity).onAppStop(this.f1917o);
        }
        Logger.m894d(Logger.AppMgr_TAG, "webapp.onStoped");
        BaseInfo.s_Runing_App_Count--;
        callSysEventListener(ISysEventListener.SysEventType.onWebAppStop, this);
        m1945d();
        PermissionUtil.removeTempPermission(this.f1903a, this.f1917o);
        m1941b();
        deleteAppTemp();
        PermissionControler.unregisterRootPermission(this.f1917o);
        this.f1880y.m2668e(this);
        if (getIAppStatusListener() != null) {
            getIAppStatusListener().onStoped(false, null);
        }
        this.f1880y.processEvent(IMgr.MgrType.WindowMgr, 25, this);
        PrivacyManager.getInstance().unRegisterPrivacyAgreeAllListener();
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setAppDataPath(String str) {
        if (this.f1816V == 1) {
            if (str.startsWith(BaseInfo.sBaseResAppsPath)) {
                this.f1846k0 = str;
                return;
            }
            this.f1846k0 = BaseInfo.sBaseResAppsPath + this.f1917o + "/" + BaseInfo.APP_WWW_FS_DIR;
            return;
        }
        if (new File(str).exists()) {
            this.f1846k0 = str;
            return;
        }
        if (str.startsWith(DeviceInfo.sCacheRootDir)) {
            this.f1846k0 = str;
            return;
        }
        this.f1846k0 = DeviceInfo.sCacheRootDir + "/" + str;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setAppDocPath(String str) {
        this.f1772B1 = PdrUtil.appendByDeviceRootDir(str);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setConfigProperty(String str, String str2) {
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_AUTOCLOSE)) {
            this.f1822Y = PdrUtil.parseBoolean(str2, this.f1822Y, false);
            return;
        }
        if (PdrUtil.isEquals(str, "commit")) {
            m1934a();
            return;
        }
        if (PdrUtil.isEquals(str, "timeout")) {
            this.f1826a0 = PdrUtil.parseInt(str2, this.f1826a0);
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_DELAY)) {
            this.f1828b0 = PdrUtil.parseInt(str2, this.f1828b0);
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_SPLASHSCREEN)) {
            this.f1818W = PdrUtil.parseBoolean(str2, this.f1818W, false);
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_WAITING)) {
            this.f1820X = PdrUtil.parseBoolean(str2, this.f1820X, false);
            return;
        }
        if (PdrUtil.isEquals(str, "name")) {
            this.f1866t0 = str2;
            return;
        }
        if (PdrUtil.isEquals(str, "name")) {
            this.f1785G = str2;
            return;
        }
        if (PdrUtil.isEquals(str, "email")) {
            this.f1788H = str2;
            return;
        }
        if (PdrUtil.isEquals(str, "url")) {
            this.f1792J = str2;
            return;
        }
        if (PdrUtil.isEquals(str, "name")) {
            this.f1767A = str2;
            BaseInfo.sLastAppVersionName = str2;
            return;
        }
        if (PdrUtil.isEquals(str, "code")) {
            this.f1770B = str2;
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_RUNMODE_LIBERATE)) {
            this.f1844j0 = PdrUtil.parseBoolean(str2, this.f1818W, false);
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_H5PLUS)) {
            this.f1808R = PdrUtil.parseBoolean(str2, true, false);
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_funSetUA)) {
            this.f1810S = PdrUtil.parseBoolean(str2, true, false);
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_USER_AGENT)) {
            this.f1796L = str2;
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_FULLSCREEN)) {
            this.f1911i = PdrUtil.parseBoolean(str2, this.f1911i, false);
            return;
        }
        if (PdrUtil.isEquals(str, "webcache_path")) {
            this.f1775C1 = str2;
            return;
        }
        if (PdrUtil.isEquals(str, "wap2app_running_mode")) {
            this.f1802O = PdrUtil.parseBoolean(str2, false, false);
            return;
        }
        if (PdrUtil.isEquals(str, IApp.ConfigProperty.CONFIG_LOADED_TIME)) {
            this.f1807Q0 = str2;
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_BC)) {
            this.f1821X0 = str2;
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_MODE)) {
            this.f1827a1 = str2;
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_IMMERSED)) {
            this.f1829b1 = Boolean.valueOf(str2).booleanValue();
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_LAUNCH_ISSTATUS)) {
            this.f1831c1 = Boolean.valueOf(str2).booleanValue();
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_LAUNCH_STATUSBAR_COLOR)) {
            this.f1835e1 = str2;
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_SECOND_ISATATUS)) {
            this.f1833d1 = Boolean.valueOf(str2).booleanValue();
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSONKEY_STATUSBAR_SECOND_STATUSBAR_COLOR)) {
            this.f1837f1 = str2;
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.UNIAPP_WEEX_JS_SERVICE)) {
            this.f1839g1 = Boolean.valueOf(str2).booleanValue();
            return;
        }
        if (PdrUtil.isEquals(str, AbsoluteConst.JSON_KEY_DEBUG_REFRESH)) {
            this.f1861r1 = str2;
        } else if (PdrUtil.isEquals(str, IApp.ConfigProperty.UNI_RESTART_TO_DIRECT)) {
            this.f1859q1 = Boolean.valueOf(str2).booleanValue();
        } else if (PdrUtil.isEquals(str, IntentConst.UNIMP_RUN_EXTRA_INFO)) {
            this.f1870u1 = str2;
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setDirectPage(String str) {
        this.f1853n1 = str;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setHideNavBarState(boolean z) {
        this.f1918p = z;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setIAppStatusListener(IApp.IAppStatusListener iAppStatusListener) {
        this.f1805P0 = iAppStatusListener;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setLaunchPageStateListener(IWebviewStateListener iWebviewStateListener) {
        this.f1873v1 = iWebviewStateListener;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setNeedRefreshApp(boolean z) {
        this.f1847k1 = z;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setQuitModel(int i) {
        this.f1864s1 = i;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setRuntimeArgs(String str) {
        if (PdrUtil.isEmpty(str)) {
            return;
        }
        this.f1779E = str;
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setStatus(byte b2) {
        this.f1868u = b2;
        if (b2 == 3) {
            this.f1841h1 = System.currentTimeMillis();
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void setWebAppActivity(Activity activity) {
        this.f1903a = activity;
        mo1956a(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012a A[Catch: Exception -> 0x01cb, MalformedURLException -> 0x01cd, TryCatch #6 {MalformedURLException -> 0x01cd, Exception -> 0x01cb, blocks: (B:48:0x011e, B:47:0x011b, B:53:0x012f, B:55:0x0142, B:57:0x0148, B:58:0x0150, B:59:0x0157, B:61:0x0167, B:63:0x0178, B:65:0x0186, B:66:0x0188, B:67:0x018a, B:69:0x0192, B:71:0x019a, B:73:0x01a2, B:75:0x01aa, B:76:0x01b2, B:77:0x01c2, B:80:0x01c7, B:51:0x012a), top: B:110:0x0065, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0157 A[Catch: JSONException -> 0x01c6, Exception -> 0x01cb, MalformedURLException -> 0x01cd, TryCatch #2 {JSONException -> 0x01c6, blocks: (B:55:0x0142, B:57:0x0148, B:58:0x0150, B:59:0x0157, B:61:0x0167, B:63:0x0178, B:65:0x0186, B:66:0x0188, B:67:0x018a, B:69:0x0192, B:71:0x019a, B:73:0x01a2, B:75:0x01aa, B:76:0x01b2, B:77:0x01c2), top: B:105:0x0142, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0167 A[Catch: JSONException -> 0x01c6, Exception -> 0x01cb, MalformedURLException -> 0x01cd, TryCatch #2 {JSONException -> 0x01c6, blocks: (B:55:0x0142, B:57:0x0148, B:58:0x0150, B:59:0x0157, B:61:0x0167, B:63:0x0178, B:65:0x0186, B:66:0x0188, B:67:0x018a, B:69:0x0192, B:71:0x019a, B:73:0x01a2, B:75:0x01aa, B:76:0x01b2, B:77:0x01c2), top: B:105:0x0142, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c2 A[Catch: JSONException -> 0x01c6, Exception -> 0x01cb, MalformedURLException -> 0x01cd, TRY_LEAVE, TryCatch #2 {JSONException -> 0x01c6, blocks: (B:55:0x0142, B:57:0x0148, B:58:0x0150, B:59:0x0157, B:61:0x0167, B:63:0x0178, B:65:0x0186, B:66:0x0188, B:67:0x018a, B:69:0x0192, B:71:0x019a, B:73:0x01a2, B:75:0x01aa, B:76:0x01b2, B:77:0x01c2), top: B:105:0x0142, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e2  */
    @Override // io.dcloud.common.DHInterface.IApp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setWebAppIntent(Intent intent) {
        URL url;
        String query;
        String str;
        JSONObject jSONObjectM1968d;
        JSONObject jSONObjectOptJSONObject;
        StringBuilder sb;
        char c2;
        boolean booleanExtra = intent.getBooleanExtra(IntentConst.EXE_NEW_INTENT, true);
        char c3 = 0;
        if (booleanExtra || this.f1803O0 == null) {
            this.f1803O0 = new Intent(intent);
            if (TextUtils.isEmpty(this.f1866t0)) {
                this.f1866t0 = this.f1803O0.getStringExtra(IntentConst.NAME);
            }
            String stringExtra = this.f1803O0.getStringExtra(IntentConst.FIRST_WEB_URL);
            if (!TextUtils.equals(this.f1860r0, "__no__")) {
                this.f1860r0 = stringExtra;
            }
            String stringExtra2 = this.f1803O0.getStringExtra(IntentConst.DIRECT_PAGE);
            if (!TextUtils.isEmpty(stringExtra2)) {
                try {
                    url = new URL(stringExtra2);
                    query = url.getQuery();
                } catch (MalformedURLException e2) {
                    e = e2;
                } catch (Exception e3) {
                    e = e3;
                }
                try {
                    if (query != null) {
                        if (query.contains("webviewParameter") || query.contains("__html5plusWebviewParameter")) {
                            String str2 = query.contains("webviewParameter") ? "webviewParameter" : "__html5plusWebviewParameter";
                            this.f1853n1 = url.getProtocol() + "://" + url.getHost() + url.getPath();
                            String[] strArrSplit = query.split("&");
                            if (strArrSplit != null) {
                                int i = 0;
                                boolean z = true;
                                String strDecode = null;
                                while (i < strArrSplit.length) {
                                    String[] strArrSplit2 = strArrSplit[i].split("=");
                                    if (str2.equals(strArrSplit2[c3])) {
                                        strDecode = URLDecoder.decode(strArrSplit2[1]);
                                    } else {
                                        if (z) {
                                            try {
                                                sb = new StringBuilder();
                                                c2 = 0;
                                            } catch (Exception e4) {
                                                e = e4;
                                                e.printStackTrace();
                                                i++;
                                                c3 = 0;
                                            }
                                            try {
                                                sb.append(this.f1853n1);
                                                sb.append(Operators.CONDITION_IF_STRING);
                                                this.f1853n1 = sb.toString();
                                                z = false;
                                            } catch (Exception e5) {
                                                e = e5;
                                                e.printStackTrace();
                                                i++;
                                                c3 = 0;
                                            }
                                        } else {
                                            c2 = 0;
                                            if (i < strArrSplit.length) {
                                                this.f1853n1 += "&";
                                            }
                                        }
                                        this.f1853n1 += strArrSplit2[c2] + "=" + strArrSplit2[1];
                                    }
                                    i++;
                                    c3 = 0;
                                }
                                str = strDecode;
                                String str3 = this.f1853n1;
                                this.f1855o1 = str3;
                                this.f1803O0.putExtra(IntentConst.DIRECT_PAGE, str3);
                                jSONObjectM1968d = m1968d(this.f1853n1);
                                this.f1795K0 = jSONObjectM1968d;
                                if (jSONObjectM1968d != null) {
                                    try {
                                        if (TextUtils.isEmpty(str)) {
                                            this.f1795K0 = new JSONObject();
                                        } else {
                                            this.f1795K0 = new JSONObject(str);
                                        }
                                        if (this.f1917o.equals(this.f1795K0.optString("webviewid"))) {
                                            m1946e();
                                        } else {
                                            if (!new File(m1955a(BaseInfo.sConfigXML)).exists()) {
                                                String strOptString = this.f1795K0.optString(IApp.ConfigProperty.CONFIG_LAUNCH_PATH);
                                                if (TextUtils.isEmpty(strOptString)) {
                                                    strOptString = this.f1853n1;
                                                }
                                                this.f1850m0 = strOptString;
                                            }
                                            if (this.f1795K0.has(AbsoluteConst.JSONKEY_STATUSBAR) && (jSONObjectOptJSONObject = this.f1795K0.optJSONObject(AbsoluteConst.JSONKEY_STATUSBAR)) != null && jSONObjectOptJSONObject.optBoolean(AbsoluteConst.JSONKEY_STATUSBAR_IMMERSED, true)) {
                                                this.f1831c1 = true;
                                                if (jSONObjectOptJSONObject.has("background")) {
                                                    this.f1835e1 = jSONObjectOptJSONObject.optString("background", this.f1821X0);
                                                }
                                            }
                                            this.f1803O0.removeExtra(IntentConst.DIRECT_PAGE);
                                            this.f1793J0 = this.f1795K0.optJSONObject("titleNView");
                                        }
                                    } catch (JSONException e6) {
                                        e6.printStackTrace();
                                    }
                                } else if (this.f1917o.equals(this.f1795K0.optString("webviewid"))) {
                                }
                            }
                        } else {
                            this.f1853n1 = stringExtra2;
                        }
                        str = null;
                        String str32 = this.f1853n1;
                        this.f1855o1 = str32;
                        this.f1803O0.putExtra(IntentConst.DIRECT_PAGE, str32);
                        jSONObjectM1968d = m1968d(this.f1853n1);
                        this.f1795K0 = jSONObjectM1968d;
                        if (jSONObjectM1968d != null) {
                        }
                    }
                } catch (MalformedURLException e7) {
                    e = e7;
                    e.printStackTrace();
                    if (!m1978q()) {
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e8) {
                    e = e8;
                    e.printStackTrace();
                    if (!m1978q()) {
                    }
                }
            }
        }
        if (!m1978q() && BaseInfo.isWap2AppAppid(this.f1917o) && !booleanExtra && intent.getBooleanExtra(IntentConst.WEBAPP_ACTIVITY_JUST_DOWNLOAD, false) && this.f1778D1) {
            this.f1880y.processEvent(IMgr.MgrType.WindowMgr, 50, this);
            this.f1778D1 = false;
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String shortcutQuit() {
        return this.f1885z1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.dcloud.common.DHInterface.IApp
    public void showSplash() {
        Activity activity = getActivity();
        if (activity instanceof IOnCreateSplashView) {
            activity.setIntent(this.f1803O0);
            ((IOnCreateSplashView) activity).onCreateSplash(activity);
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public boolean startFromShortCut() {
        return this.f1882y1;
    }

    /* renamed from: t */
    void m1981t() {
        PermissionControler.registerPermission(this.f1917o, this.f1771B0);
    }

    public String toString() {
        return this.f1866t0 + Operators.SUB + this.f1917o + Operators.SUB + super.toString();
    }

    /* renamed from: u */
    public void m1982u() {
        m1964b(false);
        setStatus((byte) 1);
        AppStatus.setAppStatus(this.f1917o, 0);
        this.f1880y.processEvent(IMgr.MgrType.FeatureMgr, 3, this.f1917o);
        Logger.m894d(Logger.AppMgr_TAG, this.f1917o + " will active change to unrunning");
        this.f1880y.processEvent(null, 0, this);
        WebViewFactory.sUsePermissionWebviews.clear();
        Log.e("打印日志", "应用退出");
        if (!SDK.isUniMPSDK() || PdrUtil.isUniMPHostForUniApp()) {
            return;
        }
        AbstractC1838j.m2203a();
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void unregisterSysEventListener(ISysEventListener iSysEventListener, ISysEventListener.SysEventType sysEventType) {
        ArrayList arrayList;
        HashMap map = this.f1774C0;
        if (map == null || (arrayList = (ArrayList) map.get(sysEventType)) == null) {
            return;
        }
        arrayList.remove(iSysEventListener);
        if (arrayList.isEmpty()) {
            this.f1774C0.remove(sysEventType);
        }
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public void updateDirectPage(String str) throws JSONException, IOException {
        if (TextUtils.isEmpty(str)) {
            str = this.f1853n1;
        }
        JSONObject jSONObjectM1968d = m1968d(str);
        if (jSONObjectM1968d != null) {
            this.f1795K0 = jSONObjectM1968d;
            m1946e();
            this.f1880y.processEvent(IMgr.MgrType.WindowMgr, 48, this);
        }
    }

    /* renamed from: v */
    public String m1983v() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", this.f1917o);
            jSONObject.put("version", this.f1767A);
            jSONObject.put("name", this.f1866t0);
            jSONObject.put("versionCode", this.f1770B);
            jSONObject.put("description", this.f1782F);
            jSONObject.put("author", this.f1785G);
            jSONObject.put("email", this.f1788H);
            jSONObject.put(IApp.ConfigProperty.CONFIG_LICENSE, this.f1790I);
            jSONObject.put("licensehref", this.f1792J);
            jSONObject.put(IApp.ConfigProperty.CONFIG_FEATURES, new JSONArray((Collection) this.f1771B0));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: w */
    void m1984w() {
        m1964b(true);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String obtainAuthority(String str) {
        String str2 = BaseInfo.sGlobalAuthority;
        if ((str2 != null && TextUtils.equals("*", str2)) || !m1978q() || TextUtils.isEmpty(str) || m1947e(this.f1917o)) {
            return IApp.AUTHORITY_AUTHORIZED;
        }
        JSONObject jSONObject = this.f1791I0;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (str.equalsIgnoreCase(next)) {
                    return this.f1791I0.optString(next, IApp.AUTHORITY_UNDETERMINED);
                }
            }
        }
        return IApp.AUTHORITY_UNDETERMINED;
    }

    /* JADX WARN: Removed duplicated region for block: B:287:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x08ab  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean m1959a(InputStream inputStream, String str, JSONObject jSONObject) throws JSONException, NoSuchAlgorithmException, IOException {
        String strHandleEncryption;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        boolean z5;
        JSONObject jSONObject5;
        boolean z6;
        String strOptString;
        JSONObject jSONObject6;
        String str12;
        boolean zIsEquals;
        JSONObject jSONObject7;
        boolean z7;
        boolean z8;
        String string;
        String str13;
        String str14;
        String str15;
        boolean z9;
        boolean z10;
        boolean z11;
        int i;
        boolean z12;
        int i2;
        String string2;
        JSONObject jSONObjectOptJSONObject;
        String str16;
        String str17;
        boolean z13;
        String str18;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        JSONArray jSONArrayNames;
        boolean z18;
        JSONArray jSONArray;
        JSONObject jSONObject8;
        boolean z19;
        boolean z20;
        boolean z21;
        int i3;
        int i4;
        StringBuilder sb;
        int iM1972j;
        JSONObject jSONObject9;
        JSONArray jSONArray2;
        int i5;
        JSONObject jSONObject10;
        JSONObject jSONObject11;
        String strOptString2;
        String str19;
        String str20;
        Context context;
        InputStream unicodeInputStream = inputStream;
        String str21 = str;
        this.f1845j1 = false;
        C1824g5 c1824g5 = this.f1862s;
        boolean z22 = c1824g5 != null && c1824g5.f1960d;
        this.f1851m1.addAll(AppStreamUtil.AppStreamSchemeWhiteDefaultList);
        Context activity = getActivity();
        if (activity == null) {
            activity = DeviceInfo.sApplicationContext;
        }
        if (unicodeInputStream != null) {
            try {
                if (!this.f1919q) {
                    unicodeInputStream = new UnicodeInputStream(unicodeInputStream, Charset.defaultCharset().name());
                }
                byte[] bytes = IOUtil.getBytes(unicodeInputStream);
                strHandleEncryption = this.f1867t1.handleEncryption(activity, bytes);
                if (strHandleEncryption != null) {
                    this.f1815U0 = true;
                } else {
                    this.f1815U0 = false;
                    strHandleEncryption = new String(bytes);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                Logger.m896e("parseConfig error=" + e2.getMessage());
            }
        } else {
            strHandleEncryption = "";
        }
        if (this.f1815U0 && z22 && BaseInfo.SyncDebug && !BaseInfo.isBase(activity) && z22) {
            c1824g5.f1957a = true;
            c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_BASE_DEBUG_WGT_INSTALL_ERROR_MALFORMED, DOMException.MSG_BASE_DEBUG_WGT_INSTALL_NOT_CONFUSION);
            return false;
        }
        try {
            JSONObject jSONObject12 = new JSONObject(strHandleEncryption);
            JSONObject jSONObject13 = JSONUtil.getJSONObject(jSONObject12, "version");
            String string3 = JSONUtil.getString(jSONObject13, "name");
            String string4 = JSONUtil.getString(jSONObject13, "code");
            BaseInfo.sLastAppVersionName = string3;
            String str22 = this.f1856p0;
            String appSignatureSHA1 = LoadAppUtils.getAppSignatureSHA1(activity);
            if (z22) {
                z = jSONObject != null ? Boolean.parseBoolean(JSONUtil.getString(jSONObject, AbsoluteConst.INSTALL_OPTIONS_FORCE)) : false;
                if (!z && !TextUtils.isEmpty(this.f1767A) && !BaseInfo.BaseAppInfo.compareVersion(string3, this.f1767A)) {
                    if (c1824g5.f1959c) {
                        c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_WWW_MANIFEST_VERSION_NOT_MATCH, DOMException.MSG_RUNTIME_WGTU_WWW_MANIFEST_VERSION_NOT_MATCH);
                    } else {
                        c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGT_MANIFEST_VERSION_NOT_MATCH, DOMException.MSG_RUNTIME_WGT_MANIFEST_VERSION_NOT_MATCH);
                    }
                    c1824g5.f1957a = true;
                    return false;
                }
            } else {
                z = false;
            }
            String string5 = JSONUtil.getString(jSONObject12, "id");
            BaseInfo.sCurrentAppOriginalAppid = string5;
            if (BaseInfo.ISDEBUG && (context = DeviceInfo.sApplicationContext) != null && BaseInfo.isBase(context)) {
                z2 = true;
            } else {
                z2 = PdrUtil.isEquals(str21, string5) && PdrUtil.isEquals(this.f1917o, string5);
                if (!z2) {
                    c1824g5.f1957a = true;
                    if (c1824g5.f1959c) {
                        c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_WWW_MANIFEST_ERROR_MALFORMED, DOMException.MSG_RUNTIME_WGTU_WWW_MANIFEST_APPID_NOT_MATCH);
                    } else {
                        c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGT_MANIFEST_APPID_NOT_MATCH, DOMException.MSG_RUNTIME_WGT_MANIFEST_APPID_NOT_MATCH);
                    }
                    Log.e("Appmgr", "appid config is wrong pExpectAppid=" + str21 + ";appid=" + string5);
                    return false;
                }
                str21 = string5;
            }
            String string6 = JSONUtil.getString(jSONObject12, "name");
            boolean z23 = z;
            if (AbstractC1802d4.m1869c()) {
                z3 = z22;
                z4 = z2;
                str2 = str22;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(appSignatureSHA1);
                z3 = z22;
                z4 = z2;
                str2 = str22;
                sb2.append(getConfusionMgr().decodeString(getConfusionMgr().getS5DS(), true, 60));
                appSignatureSHA1 = sb2.toString();
            }
            String str23 = appSignatureSHA1;
            String string7 = JSONUtil.getString(jSONObject12, "description");
            JSONObject jSONObject14 = JSONUtil.getJSONObject(jSONObject12, IApp.ConfigProperty.CONFIG_DEVELOPER);
            String string8 = JSONUtil.getString(jSONObject14, "name");
            String string9 = JSONUtil.getString(jSONObject14, "email");
            JSONUtil.getString(jSONObject14, "url");
            JSONObject jSONObject15 = JSONUtil.getJSONObject(jSONObject12, IApp.ConfigProperty.CONFIG_LICENSE);
            String string10 = JSONUtil.getString(jSONObject15, "url");
            JSONUtil.getString(jSONObject15, "description");
            String string11 = JSONUtil.getString(jSONObject12, IApp.ConfigProperty.CONFIG_LAUNCH_PATH);
            String string12 = JSONUtil.getString(jSONObject12, IApp.ConfigProperty.CONFIG_LAUNCH_PATH_W2A);
            boolean z24 = this.f1845j1 || !(TextUtils.isEmpty(this.f1848l0) || TextUtils.equals(string11, this.f1848l0));
            this.f1845j1 = z24;
            this.f1845j1 = z24 || !(TextUtils.isEmpty(this.f1852n0) || TextUtils.equals(string12, this.f1852n0));
            String string13 = JSONUtil.getString(jSONObject12, IApp.ConfigProperty.CONFIG_BASEURL);
            boolean z25 = !PdrUtil.isEmpty(this.f1863s0);
            JSONObject jSONObject16 = JSONUtil.getJSONObject(jSONObject12, IApp.ConfigProperty.CONFIG_PLUS);
            if (jSONObject16.has(IApp.ConfigProperty.CONFIG_CONFUSION)) {
                str4 = string11;
                JSONObject jSONObject17 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_CONFUSION);
                if (jSONObject17 == null) {
                    str3 = string7;
                    if (jSONObject16.optString(IApp.ConfigProperty.CONFIG_CONFUSION).startsWith("BQ81KwABAA")) {
                        this.f1815U0 = true;
                        this.f1817V0 = true;
                    }
                    if (this.f1867t1.recordEncryptionV3Resources(this.f1917o, jSONObject16.optString(IApp.ConfigProperty.CONFIG_CONFUSION))) {
                        this.f1815U0 = true;
                        this.f1817V0 = true;
                    }
                } else {
                    str3 = string7;
                    if (this.f1815U0) {
                        this.f1867t1.recordEncryptionResources(this.f1917o, jSONObject17);
                    }
                }
            } else {
                str3 = string7;
                str4 = string11;
            }
            PermissionUtil.isCheckPermissionDisabled = JSONUtil.getBoolean(jSONObject16, "checkPermissionDenied");
            JSONObject jSONObject18 = JSONUtil.getJSONObject(jSONObject16, AbsoluteConst.UNI_TABBAR_KEY);
            JSONObject jSONObject19 = JSONUtil.getJSONObject(jSONObject16, AbsoluteConst.JSONKEY_STATUSBAR);
            String strOptString3 = "none";
            if (jSONObject19 != null) {
                if (jSONObject19.has("background")) {
                    str5 = string5;
                    String strOptString4 = jSONObject19.optString("background");
                    if (!PdrUtil.isEmpty(strOptString4)) {
                        this.f1821X0 = strOptString4;
                    }
                } else {
                    str5 = string5;
                }
                if (jSONObject19.has("style")) {
                    str7 = string4;
                    this.f1827a1 = jSONObject19.optString("style", this.f1827a1);
                } else {
                    str7 = string4;
                }
                if (jSONObject19.has(AbsoluteConst.JSONKEY_STATUSBAR_IMMERSED)) {
                    String strOptString5 = jSONObject19.optString(AbsoluteConst.JSONKEY_STATUSBAR_IMMERSED);
                    this.f1916n = strOptString5;
                    str6 = string3;
                    if (!strOptString5.equals("supportedDevice") && !this.f1916n.equals("suggestedDevice")) {
                        if (!this.f1916n.equals("none")) {
                            this.f1829b1 = jSONObject19.optBoolean(AbsoluteConst.JSONKEY_STATUSBAR_IMMERSED, this.f1829b1);
                        } else {
                            this.f1829b1 = false;
                        }
                    } else {
                        this.f1829b1 = true;
                    }
                } else {
                    str6 = string3;
                }
            } else {
                str5 = string5;
                str6 = string3;
                str7 = string4;
            }
            JSONObject jSONObject20 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_LAUNCHWEBVIEW);
            String strOptString6 = null;
            if (jSONObject20 != null) {
                JSONObject jSONObject21 = JSONUtil.getJSONObject(jSONObject20, IApp.ConfigProperty.CONFIG_OVERRIDEURL);
                JSONArray jSONArray3 = JSONUtil.getJSONArray(jSONObject20, IApp.ConfigProperty.CONFIG_OVERRIDE_RESOURCE);
                if (jSONArray3 != null) {
                    str9 = str23;
                    jSONObject10 = new JSONObject();
                    str8 = str21;
                    try {
                        jSONObject10.put(WXInstanceApm.VALUE_ERROR_CODE_DEFAULT, jSONArray3);
                    } catch (JSONException e3) {
                        e3.printStackTrace();
                    }
                } else {
                    str8 = str21;
                    str9 = str23;
                    jSONObject10 = null;
                }
                boolean zOptBoolean = jSONObject20.optBoolean("injection", this.f1843i1);
                String strOptString7 = jSONObject20.optString("plusrequire", "normal");
                if (jSONObject20.has("titleNView")) {
                    jSONObject11 = JSONUtil.getJSONObject(jSONObject20, "titleNView");
                } else {
                    jSONObject11 = jSONObject20.has("navigationbar") ? JSONUtil.getJSONObject(jSONObject20, "navigationbar") : null;
                }
                if (jSONObject20.has("replacewebapi")) {
                    jSONObject4 = jSONObject11;
                    JSONObject jSONObjectOptJSONObject2 = jSONObject20.optJSONObject("replacewebapi");
                    if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("geolocation")) {
                        strOptString2 = jSONObjectOptJSONObject2.optString("geolocation", "none");
                        str19 = strOptString2;
                    }
                    str19 = "none";
                } else {
                    jSONObject4 = jSONObject11;
                    if (jSONObject20.has("geolocation")) {
                        strOptString2 = jSONObject20.optString("geolocation", "none");
                        str19 = strOptString2;
                    }
                    str19 = "none";
                }
                if (this.f1829b1 && jSONObject20.has(AbsoluteConst.JSONKEY_STATUSBAR)) {
                    this.f1831c1 = true;
                    JSONObject jSONObjectOptJSONObject3 = jSONObject20.optJSONObject(AbsoluteConst.JSONKEY_STATUSBAR);
                    if (jSONObjectOptJSONObject3 == null || !jSONObjectOptJSONObject3.has("background")) {
                        str20 = strOptString7;
                    } else {
                        str20 = strOptString7;
                        this.f1835e1 = jSONObjectOptJSONObject3.optString("background", this.f1821X0);
                    }
                } else {
                    str20 = strOptString7;
                }
                jSONObject3 = jSONObject10;
                jSONObject2 = jSONObject21;
                z5 = zOptBoolean;
                str10 = str19;
                str11 = str20;
            } else {
                str8 = str21;
                str9 = str23;
                str10 = "none";
                str11 = "normal";
                jSONObject2 = null;
                jSONObject3 = null;
                jSONObject4 = null;
                z5 = true;
            }
            if (jSONObject16.has("appWhitelist")) {
                JSONArray jSONArrayOptJSONArray = jSONObject16.optJSONArray("appWhitelist");
                jSONObject5 = jSONObject3;
                z6 = z5;
                int i6 = 0;
                while (i6 < jSONArrayOptJSONArray.length()) {
                    String strOptString8 = jSONArrayOptJSONArray.optString(i6);
                    if (TextUtils.isEmpty(strOptString8)) {
                        i5 = i6;
                    } else {
                        i5 = i6;
                        if (!this.f1849l1.contains(strOptString8)) {
                            this.f1849l1.add(strOptString8);
                        }
                    }
                    i6 = i5 + 1;
                }
            } else {
                jSONObject5 = jSONObject3;
                z6 = z5;
            }
            if (jSONObject16.has("schemeWhitelist")) {
                JSONArray jSONArrayOptJSONArray2 = jSONObject16.optJSONArray("schemeWhitelist");
                int i7 = 0;
                while (i7 < jSONArrayOptJSONArray2.length()) {
                    String strOptString9 = jSONArrayOptJSONArray2.optString(i7);
                    if (TextUtils.isEmpty(strOptString9)) {
                        jSONArray2 = jSONArrayOptJSONArray2;
                    } else {
                        jSONArray2 = jSONArrayOptJSONArray2;
                        if (!this.f1851m1.contains(strOptString9)) {
                            this.f1851m1.add(strOptString9);
                        }
                    }
                    i7++;
                    jSONArrayOptJSONArray2 = jSONArray2;
                }
            }
            JSONObject jSONObject22 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_SECONDWEBVIEW);
            if (jSONObject22 != null) {
                strOptString = jSONObject22.optString("plusrequire", "normal");
                if (jSONObject22.has("replacewebapi")) {
                    JSONObject jSONObjectOptJSONObject4 = jSONObject22.optJSONObject("replacewebapi");
                    if (jSONObjectOptJSONObject4 != null && jSONObjectOptJSONObject4.has("geolocation")) {
                        strOptString3 = jSONObjectOptJSONObject4.optString("geolocation", "none");
                    }
                } else if (jSONObject22.has("geolocation")) {
                    strOptString3 = jSONObject22.optString("geolocation", "none");
                }
                if (this.f1829b1 && jSONObject22.has(AbsoluteConst.JSONKEY_STATUSBAR)) {
                    this.f1833d1 = true;
                    JSONObject jSONObjectOptJSONObject5 = jSONObject22.optJSONObject(AbsoluteConst.JSONKEY_STATUSBAR);
                    if (jSONObjectOptJSONObject5 != null && jSONObjectOptJSONObject5.has("background")) {
                        this.f1837f1 = jSONObjectOptJSONObject5.optString("background", this.f1821X0);
                    }
                }
            } else {
                strOptString = "normal";
            }
            if (BaseInfo.isBase(this.f1880y.getContext())) {
                this.f1809R0 = JSONUtil.getString(jSONObject16, IApp.ConfigProperty.CONFIG_RAM_CACHE_MODE);
            }
            this.f1813T0 = jSONObject16.optBoolean(AbsoluteConst.JSON_KEY_HARDWARE_ACCELERATED, MobilePhoneModel.checkPhoneBanAcceleration(Build.BRAND) || (BaseInfo.isWap2AppAppid(this.f1917o) && m1978q()));
            this.f1811S0 = jSONObject16.optString("popGesture", this.f1811S0);
            JSONObject jSONObject23 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_CACHE);
            if (jSONObject23 != null) {
                String string14 = JSONUtil.getString(jSONObject23, "mode");
                if (TextUtils.isEmpty(string14)) {
                    string14 = this.f1819W0;
                }
                this.f1819W0 = string14;
            }
            JSONObject jSONObject24 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_CERS);
            boolean z26 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject24, IApp.ConfigProperty.CONFIG_CRASH), this.f1798M, false);
            boolean z27 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject24, IApp.ConfigProperty.CONFIG_JSERROR), this.f1800N, false);
            JSONObject jSONObjectOptJSONObject6 = jSONObject16.optJSONObject("compatible");
            String str24 = strOptString3;
            if (jSONObjectOptJSONObject6 != null && jSONObject16.has("uni-app")) {
                JSONObject jSONObjectOptJSONObject7 = jSONObject16.optJSONObject("uni-app");
                if (!m1938a(jSONObjectOptJSONObject7, c1824g5)) {
                    return false;
                }
                str12 = strOptString;
                this.f1919q = true;
                this.f1884z0 = AbsoluteConst.UNI_V3;
                jSONObject6 = jSONObject22;
                this.f1881y0 = jSONObjectOptJSONObject6.optBoolean("ignoreVersion", false);
                String strOptString10 = jSONObjectOptJSONObject6.optString("compilerVersion");
                this.f1875w0 = jSONObjectOptJSONObject6.optString("runtimeVersion");
                this.f1869u0 = jSONObjectOptJSONObject7.optString("compilerVersion");
                this.f1768A0 = jSONObjectOptJSONObject7.optString(AbsoluteConst.NVUE_LAUNCH_MODE, "normal");
                if (!PdrUtil.isEmpty(strOptString10) && strOptString10.trim().equals(this.f1869u0)) {
                    this.f1878x0 = false;
                }
            } else {
                jSONObject6 = jSONObject22;
                str12 = strOptString;
                if (jSONObject16.has("uni-app")) {
                    JSONObject jSONObjectOptJSONObject8 = jSONObject16.optJSONObject("uni-app");
                    if (!m1938a(jSONObjectOptJSONObject8, c1824g5)) {
                        return false;
                    }
                    this.f1919q = true;
                    this.f1869u0 = jSONObjectOptJSONObject8.optString("compilerVersion");
                    this.f1884z0 = AbsoluteConst.UNI_V3;
                    this.f1872v0 = jSONObjectOptJSONObject8.optJSONObject("nvue");
                    this.f1768A0 = jSONObjectOptJSONObject8.optString(AbsoluteConst.NVUE_LAUNCH_MODE, "normal");
                } else {
                    this.f1919q = false;
                }
            }
            if (SDK.isUniMPSDK()) {
                zIsEquals = true;
            } else {
                String string15 = JSONUtil.getString(jSONObject16, IApp.ConfigProperty.CONFIG_RUNMODE);
                if (TextUtils.isEmpty(string15) && this.f1919q) {
                    string15 = IApp.ConfigProperty.CONFIG_RUNMODE_LIBERATE;
                }
                zIsEquals = PdrUtil.isEquals(string15, IApp.ConfigProperty.CONFIG_RUNMODE_LIBERATE);
            }
            JSONObject jSONObject25 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_USER_AGENT);
            String string16 = JSONUtil.getString(jSONObject25, "value");
            boolean z28 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject25, IApp.ConfigProperty.CONFIG_CONCATENATE), this.f1806Q, false);
            JSONObject jSONObject26 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_USER_AGENT_ANDROID);
            String string17 = JSONUtil.getString(jSONObject26, "value");
            boolean z29 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject26, IApp.ConfigProperty.CONFIG_CONCATENATE), z28, false);
            String str25 = !TextUtils.isEmpty(string17) ? string17 : string16;
            JSONObject jSONObject27 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_SPLASHSCREEN);
            if (jSONObject27 != null) {
                SharedPreferences orCreateBundle = C1370SP.getOrCreateBundle(getActivity(), "pdr");
                StringBuilder sb3 = new StringBuilder();
                jSONObject7 = jSONObject2;
                sb3.append(this.f1917o);
                sb3.append(C1370SP.UPDATE_SPLASH_AUTOCLOSE);
                if (orCreateBundle.contains(sb3.toString())) {
                    z19 = orCreateBundle.getBoolean(this.f1917o + C1370SP.UPDATE_SPLASH_AUTOCLOSE, true);
                } else if (!JSONUtil.isNull(jSONObject27, IApp.ConfigProperty.CONFIG_AUTOCLOSE)) {
                    z19 = Boolean.parseBoolean(String.valueOf(JSONUtil.getString(jSONObject27, IApp.ConfigProperty.CONFIG_AUTOCLOSE)));
                } else {
                    z19 = false;
                    z20 = true;
                    if (z20) {
                        z8 = z29;
                        z21 = z20;
                    } else {
                        z21 = z20;
                        StringBuilder sb4 = new StringBuilder();
                        z8 = z29;
                        sb4.append(this.f1917o);
                        sb4.append(C1370SP.UPDATE_SPLASH_DELAY);
                        if (orCreateBundle.contains(sb4.toString())) {
                            i3 = orCreateBundle.getInt(this.f1917o + C1370SP.UPDATE_SPLASH_DELAY, 0);
                        } else if (!JSONUtil.isNull(jSONObject27, IApp.ConfigProperty.CONFIG_DELAY)) {
                            i3 = PdrUtil.parseInt(JSONUtil.getString(jSONObject27, IApp.ConfigProperty.CONFIG_DELAY), this.f1828b0);
                        }
                        i4 = i3;
                        sb = new StringBuilder();
                        z7 = zIsEquals;
                        sb.append(this.f1917o);
                        sb.append(C1370SP.UPDATE_SPLASH_AUTOCLOSE_W2A);
                        if (orCreateBundle.contains(sb.toString())) {
                            z19 = orCreateBundle.getBoolean(this.f1917o + C1370SP.UPDATE_SPLASH_AUTOCLOSE_W2A, z19);
                        } else if (!JSONUtil.isNull(jSONObject27, IApp.ConfigProperty.CONFIG_AUTOCLOSE_W2A)) {
                            z19 = Boolean.parseBoolean(String.valueOf(JSONUtil.getString(jSONObject27, IApp.ConfigProperty.CONFIG_AUTOCLOSE_W2A)));
                        }
                        if (z19) {
                            if (orCreateBundle.contains(this.f1917o + C1370SP.UPDATE_SPLASH_DELAY_W2A)) {
                                i3 = orCreateBundle.getInt(this.f1917o + C1370SP.UPDATE_SPLASH_DELAY_W2A, i3);
                            } else if (!JSONUtil.isNull(jSONObject27, IApp.ConfigProperty.CONFIG_DELAY_W2A)) {
                                i3 = PdrUtil.parseInt(JSONUtil.getString(jSONObject27, IApp.ConfigProperty.CONFIG_DELAY_W2A), this.f1830c0);
                            }
                            iM1972j = (int) (i3 + m1972j());
                        } else {
                            iM1972j = i3;
                        }
                        boolean z30 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject27, IApp.ConfigProperty.CONFIG_WAITING), this.f1820X, false);
                        string = JSONUtil.getString(jSONObject27, "event");
                        boolean z31 = z19;
                        String strOptString11 = jSONObject27.optString(IApp.ConfigProperty.CONFIG_TARGET, "default");
                        jSONObject9 = JSONUtil.getJSONObject(jSONObject27, "ads");
                        if (jSONObject9 != null) {
                            String strOptString12 = jSONObject9.optString("background", "#ffffff");
                            String strOptString13 = jSONObject9.optString("image", "");
                            z12 = z30;
                            i2 = i4;
                            z10 = z31;
                            str15 = strOptString11;
                            str14 = strOptString12;
                            z11 = z21;
                            str13 = strOptString13;
                            i = iM1972j;
                            z9 = true;
                        } else {
                            i = iM1972j;
                            z12 = z30;
                            z11 = z21;
                            i2 = i4;
                            z10 = z31;
                            z9 = true;
                            str15 = strOptString11;
                            str13 = null;
                            str14 = null;
                        }
                    }
                    i3 = 0;
                    i4 = 0;
                    sb = new StringBuilder();
                    z7 = zIsEquals;
                    sb.append(this.f1917o);
                    sb.append(C1370SP.UPDATE_SPLASH_AUTOCLOSE_W2A);
                    if (orCreateBundle.contains(sb.toString())) {
                    }
                    if (z19) {
                    }
                    boolean z302 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject27, IApp.ConfigProperty.CONFIG_WAITING), this.f1820X, false);
                    string = JSONUtil.getString(jSONObject27, "event");
                    boolean z312 = z19;
                    String strOptString112 = jSONObject27.optString(IApp.ConfigProperty.CONFIG_TARGET, "default");
                    jSONObject9 = JSONUtil.getJSONObject(jSONObject27, "ads");
                    if (jSONObject9 != null) {
                    }
                }
                z20 = z19;
                if (z20) {
                }
                i3 = 0;
                i4 = 0;
                sb = new StringBuilder();
                z7 = zIsEquals;
                sb.append(this.f1917o);
                sb.append(C1370SP.UPDATE_SPLASH_AUTOCLOSE_W2A);
                if (orCreateBundle.contains(sb.toString())) {
                }
                if (z19) {
                }
                boolean z3022 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject27, IApp.ConfigProperty.CONFIG_WAITING), this.f1820X, false);
                string = JSONUtil.getString(jSONObject27, "event");
                boolean z3122 = z19;
                String strOptString1122 = jSONObject27.optString(IApp.ConfigProperty.CONFIG_TARGET, "default");
                jSONObject9 = JSONUtil.getJSONObject(jSONObject27, "ads");
                if (jSONObject9 != null) {
                }
            } else {
                jSONObject7 = jSONObject2;
                z7 = zIsEquals;
                z8 = z29;
                string = null;
                str13 = null;
                str14 = null;
                str15 = null;
                z9 = false;
                z10 = false;
                z11 = true;
                i = 0;
                z12 = false;
                i2 = 0;
            }
            JSONObject jSONObject28 = JSONUtil.getJSONObject(jSONObject16, "error");
            if (jSONObject28 != null && !JSONUtil.isNull(jSONObject28, "url")) {
                string2 = JSONUtil.getString(jSONObject28, "url");
            } else {
                string2 = "file:///android_asset/data/dcloud_error.html";
            }
            JSONObject jSONObject29 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_SSL);
            String str26 = string;
            String string18 = (jSONObject29 == null || JSONUtil.isNull(jSONObject29, IApp.ConfigProperty.CONFIG_UNTRUSTEDCA)) ? str2 : JSONUtil.getString(jSONObject29, IApp.ConfigProperty.CONFIG_UNTRUSTEDCA);
            JSONObject jSONObject30 = JSONUtil.getJSONObject(jSONObject16, IApp.ConfigProperty.CONFIG_STREAM);
            int i8 = i;
            boolean zIsWap2AppAppid = BaseInfo.isWap2AppAppid(this.f1917o);
            this.f1804P = zIsWap2AppAppid;
            int i9 = i2;
            if (jSONObject30 != null) {
                this.f1804P = jSONObject30.optBoolean(IApp.ConfigProperty.CONFIG_COMPETENT, zIsWap2AppAppid);
                this.f1769A1 = jSONObject30.optString(IApp.ConfigProperty.CONFIG_SHORTCUT);
                this.f1885z1 = jSONObject30.optString("shortcutQuit");
                jSONObjectOptJSONObject = jSONObject30.optJSONObject(IApp.ConfigProperty.CONFIG_AUTHORITY);
            } else {
                jSONObjectOptJSONObject = null;
            }
            if (!this.f1804P) {
                BaseInfo.createAppTestFile(str8);
            } else {
                BaseInfo.removeTestFile(str8);
            }
            String str27 = f1766H1;
            StringBuilder sb5 = new StringBuilder();
            JSONObject jSONObject31 = jSONObjectOptJSONObject;
            sb5.append(this.f1917o);
            sb5.append(" app competent=");
            sb5.append(this.f1804P);
            Logger.m901i(str27, sb5.toString());
            if (this.f1919q || AbstractC1802d4.m1869c()) {
                str16 = str8;
                str17 = string18;
                z13 = z4;
            } else {
                String metaValue = AndroidResources.getMetaValue(getConfusionMgr().decryptStr("lkdg}lWixxcmq"));
                if (AbstractC1802d4.m1868b()) {
                    str16 = str8;
                    if (AbstractC1898t.m2706c(activity, str16)) {
                        str17 = string18;
                        z13 = true;
                        if (!z13) {
                            setStatus((byte) 4);
                            return false;
                        }
                    }
                    str17 = string18;
                    z13 = false;
                    if (!z13) {
                    }
                } else {
                    str16 = str8;
                    if (TextUtils.isEmpty(metaValue)) {
                        str17 = string18;
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(str16);
                        str17 = string18;
                        sb6.append(activity.getPackageName().toLowerCase(Locale.ENGLISH));
                        String strMd5 = Md5Utils.md5(sb6.toString() + str9);
                        if (!TextUtils.isEmpty(strMd5) && metaValue.equalsIgnoreCase(strMd5)) {
                            z13 = true;
                        }
                        if (!z13) {
                        }
                    }
                    z13 = false;
                    if (!z13) {
                    }
                }
            }
            JSONObject jSONObject32 = JSONUtil.getJSONObject(jSONObject16, "ads");
            String string19 = JSONUtil.getString(jSONObject16, "adid");
            JSONObject jSONObject33 = JSONUtil.getJSONObject(jSONObject16, "wap2app");
            boolean z32 = z13;
            if (jSONObject33 != null) {
                str18 = string19;
                strOptString6 = jSONObject33.optString("launchError", "tip");
            } else {
                str18 = string19;
            }
            String str28 = strOptString6;
            Intent intent = this.f1803O0;
            if (intent != null && intent.hasExtra(IntentConst.UNIMP_DIRECT_DATA)) {
                this.f1859q1 = true;
                this.f1861r1 = this.f1803O0.getStringExtra(IntentConst.UNIMP_DIRECT_DATA);
                this.f1803O0.removeExtra(IntentConst.UNIMP_DIRECT_DATA);
            }
            this.f1870u1 = IntentConst.obtainIntentStringExtra(this.f1803O0, IntentConst.UNIMP_RUN_EXTRA_INFO, true);
            if (jSONObject16.has("arguments")) {
                setRuntimeArgs(JSONUtil.getString(jSONObject16, "arguments"));
            } else {
                Intent intent2 = this.f1803O0;
                if (intent2 != null && intent2.hasExtra(IntentConst.UNIMP_RUN_ARGUMENTS)) {
                    setRuntimeArgs(this.f1803O0.getStringExtra(IntentConst.UNIMP_RUN_ARGUMENTS));
                }
            }
            boolean z33 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject12, IApp.ConfigProperty.CONFIG_FULLSCREEN), this.f1911i, false);
            Logger.m901i(f1766H1, this.f1917o + " app fullScreen=" + z33);
            ArrayList arrayList = new ArrayList();
            boolean zM1978q = m1978q();
            JSONObject jSONObject34 = JSONUtil.getJSONObject(jSONObject12, "permissions");
            if (jSONObject34 == null || (jSONArrayNames = jSONObject34.names()) == null) {
                z14 = z10;
                z15 = z33;
                z16 = z12;
                z17 = z32;
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                boolean z34 = z32;
                z15 = z33;
                z16 = z12;
                int i10 = 0;
                while (i10 < jSONArrayNames.length()) {
                    int i11 = i10;
                    String lowerCase = JSONUtil.getString(jSONArrayNames, i10).toLowerCase(Locale.ENGLISH);
                    arrayList.add(lowerCase);
                    if (lowerCase.equals("push")) {
                        jSONArray = jSONArrayNames;
                        z18 = z10;
                        PlatformUtil.APS_COVER = PdrUtil.parseBoolean(JSONUtil.getString(JSONUtil.getJSONObject(jSONObject34, lowerCase), IApp.ConfigProperty.CONFIG_COVER), PlatformUtil.APS_COVER, false);
                    } else {
                        z18 = z10;
                        jSONArray = jSONArrayNames;
                        if (lowerCase.equals("webview")) {
                            arrayList.add(AbsoluteConst.F_UI);
                        } else if (lowerCase.equals(AbsoluteConst.F_UI)) {
                            arrayList.add("webview");
                            arrayList.add("nativeui");
                            arrayList.add("navigator");
                        } else if (lowerCase.equals("maps") && (jSONObject8 = JSONUtil.getJSONObject(jSONObject34, IFeature.F_MAPS)) != null && jSONObject8.has(AbsoluteConst.JSONKEY_MAP_COORD_TYPE)) {
                            this.f1857p1 = JSONUtil.getString(jSONObject8, AbsoluteConst.JSONKEY_MAP_COORD_TYPE);
                        }
                    }
                    if (z3 && !z23 && !zM1978q && !PermissionControler.checkSafePermission(str16, lowerCase)) {
                        ArrayList arrayList2 = this.f1771B0;
                        if (arrayList2 != null && arrayList2.size() > 0) {
                            if (!this.f1771B0.contains(lowerCase)) {
                                if (stringBuffer.length() > 0) {
                                    stringBuffer.append(",");
                                }
                                stringBuffer.append(lowerCase);
                                z34 = false;
                            }
                        } else if (!((Boolean) this.f1880y.processEvent(IMgr.MgrType.FeatureMgr, 9, lowerCase)).booleanValue()) {
                            if (stringBuffer.length() > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(lowerCase);
                            z34 = false;
                        }
                    }
                    i10 = i11 + 1;
                    jSONArrayNames = jSONArray;
                    z10 = z18;
                }
                z14 = z10;
                if (!z34 && z3) {
                    c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_5PRUNTIME_LACK_MODULE, StringUtil.format(DOMException.MSG_RUNTIME_5PRUNTIME_LACK_MODULE, stringBuffer));
                    c1824g5.f1957a = true;
                    return false;
                }
                z17 = z34;
            }
            if (z17) {
                BaseInfo.BaseAppInfo baseAppInfo = this.f1865t;
                if (baseAppInfo != null) {
                    baseAppInfo.mAppVer = this.f1767A;
                }
                this.f1767A = str6;
                this.f1770B = str7;
                this.f1771B0 = arrayList;
                this.f1917o = str16;
                this.f1883z = str5;
                this.f1866t0 = string6;
                this.f1798M = z26;
                this.f1800N = z27;
                this.f1782F = str3;
                this.f1785G = string8;
                this.f1788H = string9;
                this.f1792J = string10;
                this.f1848l0 = str4;
                this.f1852n0 = string12;
                this.f1863s0 = string13;
                this.f1796L = str25;
                this.f1858q0 = string2;
                this.f1818W = z9;
                this.f1822Y = z11;
                this.f1824Z = z14;
                this.f1844j0 = z7;
                this.f1820X = z16;
                this.f1806Q = z8;
                this.f1911i = z15;
                this.f1814U = z25;
                String str29 = str17;
                this.f1856p0 = str29;
                BaseInfo.untrustedca = str29;
                this.f1828b0 = i9;
                this.f1830c0 = i8;
                this.f1832d0 = str26;
                this.f1834e0 = str15;
                this.f1777D0 = jSONObject7;
                this.f1783F0 = jSONObject5;
                this.f1843i1 = z6;
                this.f1786G0 = jSONObject6;
                this.f1789H0 = jSONObject20;
                this.f1793J0 = jSONObject4;
                this.f1791I0 = jSONObject31;
                this.f1797L0 = jSONObject32;
                this.f1801N0 = str18;
                this.f1836f0 = str11;
                this.f1838g0 = str12;
                this.f1840h0 = str10;
                this.f1842i0 = str24;
                this.f1823Y0 = str14;
                this.f1825Z0 = str13;
                this.f1799M0 = str28;
                this.f1780E0 = jSONObject18;
                m1951l();
                c1824g5.f1958b = m1983v();
            }
            c1824g5.f1957a = !z17;
            return z17;
        } catch (Exception e4) {
            e4.printStackTrace();
            c1824g5.f1957a = true;
            if (c1824g5.f1959c) {
                c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_WWW_MANIFEST_ERROR_MALFORMED, DOMException.MSG_RUNTIME_WGTU_WWW_MANIFEST_ERROR_MALFORMED);
                return false;
            }
            c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGT_MANIFEST_ERROR_MALFORMED, DOMException.MSG_RUNTIME_WGT_MANIFEST_ERROR_MALFORMED);
            return false;
        }
    }

    /* renamed from: g */
    public void m1970g() {
        ArrayList arrayList = this.f1771B0;
        if (arrayList != null) {
            arrayList.clear();
            this.f1771B0 = null;
        }
        HashMap map = this.f1774C0;
        if (map != null) {
            map.clear();
            this.f1774C0 = null;
        }
        this.f1867t1.removeData(this.f1917o);
        this.f1880y = null;
        this.f1865t = null;
        this.f1839g1 = false;
    }

    /* renamed from: c */
    private static PackageInfo m1943c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean m1967c(String str, JSONObject jSONObject) {
        String str2;
        String strObtainAppDataPath = obtainAppDataPath();
        StringBuilder sb = new StringBuilder();
        boolean zM1965b = false;
        sb.append(strObtainAppDataPath.substring(0, strObtainAppDataPath.length() - 1));
        sb.append("_backup");
        String string = sb.toString();
        byte b2 = this.f1816V;
        try {
            if (b2 == 1) {
                str2 = BaseInfo.sCacheFsAppsPath + this.f1917o + File.separatorChar + BaseInfo.APP_WWW_FS_DIR;
                try {
                    DHFile.deleteFile(str2);
                    string = str2.substring(0, str2.length() - 1) + "_backup";
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    C1824g5 c1824g5 = this.f1862s;
                    c1824g5.f1957a = true;
                    c1824g5.f1958b = StringUtil.format(DOMException.JSON_ERROR_INFO, 10, e.getMessage());
                    if (zM1965b) {
                    }
                    return zM1965b;
                }
            } else {
                if (b2 == 0) {
                    new File(strObtainAppDataPath).renameTo(new File(string));
                }
                str2 = strObtainAppDataPath;
            }
            File file = new File(str);
            if (Zip4JUtil.isEncryptedZip(file)) {
                Zip4JUtil.upZipFileWithPassword(file, str2, jSONObject.getString(Constants.Value.PASSWORD));
            } else {
                ZipUtils.upZipFile(file, str2);
            }
            m1962b((byte) 0);
            setAppDataPath(str2);
            zM1965b = m1965b(this.f1917o, jSONObject);
        } catch (Exception e3) {
            e = e3;
            str2 = strObtainAppDataPath;
        }
        if (zM1965b) {
            Logger.m897e(Logger.AppMgr_TAG, "unZipWebApp failed pFilePath=" + str);
            m1962b(b2);
            setAppDataPath(strObtainAppDataPath);
            try {
                DHFile.deleteFile(str2);
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            if (b2 == 0) {
                new File(string).renameTo(new File(str2));
            }
        } else {
            if (b2 == 0) {
                try {
                    DHFile.deleteFile(string);
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            BaseInfo.BaseAppInfo baseAppInfo = new BaseInfo.BaseAppInfo(this.f1917o, this.f1767A);
            this.f1865t = baseAppInfo;
            baseAppInfo.saveToBundleData(getActivity());
        }
        return zM1965b;
    }

    /* renamed from: f */
    boolean m1969f(String str) {
        if (!this.f1871v && this.f1877x) {
            return false;
        }
        Logger.m896e("Webapp start " + this.f1917o);
        Activity activity = this.f1903a;
        if (activity != null && (activity instanceof WebAppActivity)) {
            ((WebAppActivity) activity).onAppStart(this.f1917o);
            ((WebAppActivity) this.f1903a).onAppStart(this);
        }
        BaseInfo.s_Runing_App_Count++;
        this.f1874w = true;
        this.f1877x = !this.f1871v;
        setRuntimeArgs(str);
        return m1942b(5);
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public InputStream obtainResInStream(String str) {
        return obtainResInStream(null, str);
    }

    /* renamed from: c */
    private String m1944c(String str) {
        return BaseInfo.sBaseFsSitMapPath + str + "/_sitemap.json";
    }

    @Override // io.dcloud.common.DHInterface.IApp
    public String convert2AbsFullPath(String str) {
        return convert2AbsFullPath(null, str);
    }

    /* renamed from: b */
    void m1962b(byte b2) {
        this.f1816V = b2;
    }

    /* renamed from: b */
    private static String m1940b(String str) {
        return (str == null || str.length() <= 0 || str.charAt(0) != '/') ? str : m1940b(str.substring(1));
    }

    /* renamed from: b */
    private boolean m1942b(int i) {
        PermissionUtil.sUseStreamAppPermissionDialogCount = 0;
        WebViewFactory.sUsePermissionWebviews.clear();
        PermissionUtil.removeTempPermission(this.f1903a, this.f1917o);
        Logger.m897e(f1766H1, "start0 mAppid===" + this.f1917o);
        BaseInfo.sCurrentAppOriginalAppid = this.f1883z;
        BaseInfo.putStartupTimeData(this.f1917o, String.valueOf(System.currentTimeMillis()));
        BaseInfo.sProcessId = Process.myPid();
        String str = f1766H1;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1917o);
        sb.append(this.f1816V == 1 ? " APP_RUNNING_MODE" : " FS_RUNNING_MODE");
        Logger.m901i(str, sb.toString());
        m1981t();
        setStatus((byte) 3);
        IApp.IAppStatusListener iAppStatusListener = this.f1805P0;
        if (iAppStatusListener != null) {
            iAppStatusListener.onStart();
        }
        Logger.m901i(f1766H1, "mLaunchPath=" + this.f1848l0);
        Logger.m901i("download_manager", "webapp start task begin success appid=" + this.f1917o + " mLaunchPath=" + this.f1848l0);
        String str2 = TestUtil.START_STREAM_APP;
        StringBuilder sb2 = new StringBuilder("webapp start appid=");
        sb2.append(this.f1917o);
        TestUtil.print(str2, sb2.toString());
        BaseInfo.setLoadingLaunchePage(true, "start0");
        String stringExtra = getActivity().getIntent().getStringExtra(IntentConst.WEBAPP_ACTIVITY_LAUNCH_PATH);
        if (stringExtra != null && !"".equals(stringExtra.trim())) {
            getActivity().getIntent().removeExtra(IntentConst.WEBAPP_ACTIVITY_LAUNCH_PATH);
            if (!"about:blank".equals(stringExtra)) {
                stringExtra = convert2WebviewFullPath(null, stringExtra);
            }
            this.f1854o0 = true;
        } else if (BaseInfo.isWap2AppAppid(this.f1917o) && !TextUtils.isEmpty(this.f1852n0)) {
            stringExtra = convert2WebviewFullPath(null, this.f1852n0);
        } else {
            stringExtra = convert2WebviewFullPath(null, this.f1848l0);
        }
        if (m1935a((IApp) this) && !new File(m1955a(BaseInfo.sConfigXML)).exists()) {
            stringExtra = TextUtils.isEmpty(this.f1850m0) ? this.f1855o1 : this.f1850m0;
        }
        Uri data = getActivity().getIntent().getData();
        if (data != null && data.toString().endsWith(".html")) {
            stringExtra = data.toString();
        }
        if (this.f1859q1) {
            stringExtra = convert2WebviewFullPath(null, "__uniappview.html");
        }
        Object objProcessEvent = this.f1880y.processEvent(IMgr.MgrType.WindowMgr, i, new Object[]{this, stringExtra, Boolean.valueOf(this.f1813T0), this.f1819W0});
        if (objProcessEvent == null) {
            return true;
        }
        return Boolean.parseBoolean(String.valueOf(objProcessEvent));
    }

    /* renamed from: b */
    void m1964b(boolean z) {
        this.f1904b.onAppUnActive(this);
        if (z) {
            callSysEventListener(ISysEventListener.SysEventType.onWebAppPause, this);
            callSysEventListener(ISysEventListener.SysEventType.onWebAppBackground, this);
        }
        IApp.IAppStatusListener iAppStatusListener = this.f1805P0;
        if (iAppStatusListener != null) {
            iAppStatusListener.onPause(this, null);
        }
        setStatus((byte) 2);
    }

    /* renamed from: b */
    private void m1941b() {
        if (m1978q() || !AbstractC1898t.m2705c(getActivity())) {
            return;
        }
        ThreadPool.self().addThreadTask(new d(obtainAppId()));
    }

    /* renamed from: b */
    public static String m1939b(Context context) {
        return m1943c(context).versionName;
    }

    /* renamed from: a */
    private JSONObject m1933a(InputStream inputStream) {
        try {
            if (!this.f1919q) {
                inputStream = new UnicodeInputStream(inputStream, Charset.defaultCharset().name());
            }
            return new JSONObject(new String(IOUtil.getBytes(inputStream)));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // io.dcloud.p038p.AbstractC1817f5
    /* renamed from: a */
    void mo1956a(Activity activity) {
        super.mo1956a(activity);
        AppStatusBarManager appStatusBarManager = this.f1915m;
        if (appStatusBarManager != null) {
            appStatusBarManager.checkImmersedStatusBar(activity, this.f1829b1);
            this.f1915m.isFullScreen = isFullScreen();
        }
        this.f1914l.mJsonViewOption = JSONUtil.createJSONObject("{}");
        this.f1908f = PdrUtil.parseInt(C1370SP.getBundleData(getActivity(), BaseInfo.PDR, "StatusBarHeight"), 0);
        updateScreenInfo(4);
        this.f1882y1 = false;
        IActivityHandler iActivityHandler = DCloudAdapterUtil.getIActivityHandler(getActivity());
        if (!m1978q() && iActivityHandler != null) {
            HashMap map = new HashMap();
            map.put(CreateShortResultReceiver.KEY_VERSIONNAME, this.f1767A);
            map.put("appid", this.f1917o);
            map.put("name", this.f1866t0);
            map.put("adid", this.f1801N0);
            map.put("bg", this.f1823Y0);
            map.put(WXBasicComponentType.IMG, convert2AbsFullPath(this.f1825Z0));
            AbstractC1850l.m2366a(getActivity(), this.f1917o, "save", map);
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null && extras.containsKey(IntentConst.FROM_SHORT_CUT_STRAT) && extras.getBoolean(IntentConst.FROM_SHORT_CUT_STRAT)) {
                this.f1882y1 = true;
            }
            if (extras != null && extras.containsKey(IntentConst.WEBAPP_ACTIVITY_CREATE_SHORTCUT)) {
                this.f1769A1 = extras.getString(IntentConst.WEBAPP_ACTIVITY_CREATE_SHORTCUT);
            }
            if (extras != null && extras.containsKey("shortcutQuit")) {
                this.f1885z1 = extras.getString("shortcutQuit");
            }
            if (extras != null && extras.containsKey(IntentConst.START_FORCE_SHORT_QUIT)) {
                this.f1885z1 = extras.getString(IntentConst.START_FORCE_SHORT_QUIT);
            }
            if (intent.hasExtra(IntentConst.START_FORCE_SHORT)) {
                this.f1769A1 = intent.getStringExtra(IntentConst.START_FORCE_SHORT);
            }
            if (TextUtils.isEmpty(this.f1769A1)) {
                String launchType = BaseInfo.getLaunchType(intent);
                this.f1769A1 = AbsoluteConst.INSTALL_OPTIONS_FORCE;
                if (launchType.equals("scheme")) {
                    this.f1769A1 = "query";
                    return;
                }
                if (this.f1804P) {
                    this.f1769A1 = AbsoluteConst.INSTALL_OPTIONS_FORCE;
                    return;
                }
                String string = C1370SP.getOrCreateBundle(activity, "pdr").getString(AbsoluteConst.TEST_RUN + this.f1917o, null);
                if (!TextUtils.isEmpty(string) && string.equals("__am=t")) {
                    this.f1769A1 = AbsoluteConst.INSTALL_OPTIONS_FORCE;
                } else {
                    this.f1769A1 = "none";
                }
            }
        }
    }

    /* renamed from: a */
    String m1955a(String str) {
        return this.f1846k0 + str;
    }

    /* renamed from: a */
    void m1957a(ICallBack iCallBack) {
        if ((BaseInfo.ISDEBUG || this.f1844j0) && this.f1816V == 1) {
            ThreadPool.self().addThreadTask(new c(iCallBack), true);
        } else {
            iCallBack.onCallBack(0, null);
        }
    }

    /* renamed from: a */
    private boolean m1935a(IApp iApp) {
        return (TextUtils.isEmpty(iApp.getOriginalDirectPage()) || iApp.obtainWebAppIntent().hasExtra(IntentConst.DIRECT_PAGE)) ? false : true;
    }

    /* renamed from: a */
    boolean m1961a(boolean z) {
        if (z) {
            this.f1861r1 = null;
            this.f1880y.processEvent(IMgr.MgrType.WindowMgr, 76, this);
        }
        setAppDataPath(BaseInfo.sCacheFsAppsPath + this.f1917o + DeviceInfo.sSeparatorChar + BaseInfo.REAL_PRIVATE_WWW_DIR);
        boolean zM1965b = m1965b(this.f1917o, null);
        if (!zM1965b) {
            return zM1965b;
        }
        setConfigProperty(IApp.ConfigProperty.CONFIG_funSetUA, String.valueOf(false));
        PermissionUtil.clearUseRejectedCache();
        showSplash();
        this.f1880y.processEvent(IMgr.MgrType.FeatureMgr, 3, this.f1917o);
        callSysEventListener(ISysEventListener.SysEventType.onWebAppReStart, null);
        this.f1839g1 = false;
        TestUtil.record(AbsoluteConst.RUN_5AP_TIME_KEY);
        return m1942b(10);
    }

    /* renamed from: a */
    private void m1934a() {
        IPdrModule iPdrModuleM2690a;
        if (SDK.isUniMPSDK() && !PdrUtil.isUniMPHostForUniApp()) {
            AbstractC1838j.m2204a(this.f1903a, this.f1801N0);
        }
        if (this.f1919q) {
            return;
        }
        if (!SDK.isUniMPSDK()) {
            C1783b.m1735o().m1736a(this.f1903a);
        }
        if (m1978q() || (iPdrModuleM2690a = C1896s3.m2689a().m2690a("commit")) == null) {
            return;
        }
        String str = this.f1801N0;
        JSONObject jSONObject = this.f1880y.f2323g;
        iPdrModuleM2690a.execute("start_up", new Object[]{this, str, jSONObject != null ? jSONObject.optString("version") : "0.1"});
    }

    /* renamed from: a */
    public static int m1930a(Context context) {
        return m1943c(context).versionCode;
    }

    /* renamed from: a */
    IFrameView m1953a(IWebviewStateListener iWebviewStateListener) {
        m1981t();
        return (IFrameView) this.f1880y.processEvent(IMgr.MgrType.WindowMgr, 17, new Object[]{this, convert2WebviewFullPath(null, this.f1848l0), iWebviewStateListener});
    }

    /* renamed from: a */
    IFrameView m1954a(IWebviewStateListener iWebviewStateListener, IDCloudWebviewClientListener iDCloudWebviewClientListener) {
        m1981t();
        return (IFrameView) this.f1880y.processEvent(IMgr.MgrType.WindowMgr, 17, new Object[]{this, convert2WebviewFullPath(null, this.f1848l0), iWebviewStateListener, iDCloudWebviewClientListener});
    }

    /* renamed from: a */
    private boolean m1937a(ISysEventListener iSysEventListener, ISysEventListener.SysEventType sysEventType) {
        return !(iSysEventListener instanceof IBoot) || PdrUtil.parseBoolean(String.valueOf(this.f1880y.processEvent(null, 1, iSysEventListener)), false, false) || !(sysEventType == ISysEventListener.SysEventType.onStart || sysEventType == ISysEventListener.SysEventType.onStop || sysEventType == ISysEventListener.SysEventType.onPause || sysEventType == ISysEventListener.SysEventType.onResume) || (iSysEventListener instanceof ReceiveSystemEventVoucher);
    }

    /* renamed from: a */
    public static boolean m1936a(ISysEventListener.SysEventType sysEventType) {
        return (sysEventType == ISysEventListener.SysEventType.onKeyDown || sysEventType == ISysEventListener.SysEventType.onKeyUp || sysEventType == ISysEventListener.SysEventType.onKeyLongPress) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202 A[Catch: Exception -> 0x0289, LOOP:0: B:71:0x0200->B:72:0x0202, LOOP_END, TryCatch #1 {Exception -> 0x0289, blocks: (B:60:0x01d8, B:62:0x01df, B:66:0x01ed, B:68:0x01f5, B:70:0x01fb, B:72:0x0202, B:73:0x0223, B:75:0x0229, B:77:0x0239, B:79:0x023e, B:80:0x0255, B:82:0x025c, B:83:0x025f, B:85:0x0279, B:64:0x01e7), top: B:107:0x01d8, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0229 A[Catch: Exception -> 0x0289, TRY_LEAVE, TryCatch #1 {Exception -> 0x0289, blocks: (B:60:0x01d8, B:62:0x01df, B:66:0x01ed, B:68:0x01f5, B:70:0x01fb, B:72:0x0202, B:73:0x0223, B:75:0x0229, B:77:0x0239, B:79:0x023e, B:80:0x0255, B:82:0x025c, B:83:0x025f, B:85:0x0279, B:64:0x01e7), top: B:107:0x01d8, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a6  */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.File] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean m1960a(String str, JSONObject jSONObject) {
        String str2;
        boolean zM1959a;
        boolean z;
        ArrayList<XmlUtil.DHNode> elements;
        int size;
        int i;
        String str3;
        XmlUtil.DHNode element;
        C1824g5 c1824g5 = this.f1862s;
        c1824g5.f1959c = true;
        c1824g5.f1960d = true;
        String str4 = BaseInfo.sCacheFsAppsPath + this.f1917o + DeviceInfo.sSeparatorChar + BaseInfo.APP_WWW_FS_DIR;
        StringBuilder sb = new StringBuilder();
        sb.append(str4.substring(0, str4.length() - 1));
        sb.append("_unzip");
        char c2 = File.separatorChar;
        sb.append(c2);
        String string = sb.toString();
        String str5 = str4.substring(0, str4.length() - 1) + "_backup" + c2;
        String str6 = str4.substring(0, str4.length() - 1) + "_backup1" + c2;
        ?? file = new File(str);
        InputStream inputStream = null;
        String str7 = null;
        XmlUtil.DHNode dHNode = null;
        try {
            try {
                try {
                    try {
                        try {
                            DHFile.delete(string);
                            ZipUtils.upZipFile(file, string);
                            try {
                                file = DHFile.getInputStream(DHFile.createFileHandler(string + BaseInfo.WGTU_UPDATE_XML));
                            } catch (Exception e2) {
                                e = e2;
                                file = 0;
                            }
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                this.f1862s.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_UPDATE_ERROR_MALFORMED, DOMException.MSG_RUNTIME_WGTU_UPDATE_ERROR_MALFORMED);
                                this.f1862s.f1957a = true;
                                IOUtil.close((InputStream) file);
                                return false;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            str2 = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream = file;
                        IOUtil.close(inputStream);
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    file = 0;
                    str2 = null;
                }
                if (file == 0) {
                    this.f1862s.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_UPDATE_NOT_EXIST, DOMException.MSG_RUNTIME_WGTU_UPDATE_NOT_EXIST);
                    this.f1862s.f1957a = true;
                    IOUtil.close((InputStream) file);
                    return false;
                }
                XmlUtil.DHNode dHNodeXML_Parser = XmlUtil.XML_Parser(file);
                if (dHNodeXML_Parser != null) {
                    String attributeValue = XmlUtil.getAttributeValue(dHNodeXML_Parser, "appid");
                    String attributeValue2 = XmlUtil.getAttributeValue(XmlUtil.getElement(dHNodeXML_Parser, AbsoluteConst.XML_BASIS), "version");
                    if (!BaseInfo.ISDEBUG && !this.f1917o.equalsIgnoreCase(attributeValue)) {
                        this.f1862s.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_UPDATE_APPID_NOT_MATCH, DOMException.MSG_RUNTIME_WGTU_UPDATE_APPID_NOT_MATCH);
                    } else {
                        if (!this.f1767A.equals(attributeValue2) && !jSONObject.optBoolean(AbsoluteConst.INSTALL_OPTIONS_FORCE)) {
                            this.f1862s.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_UPDATE_VERSION_NOT_MATCH, DOMException.MSG_RUNTIME_WGTU_UPDATE_VERSION_NOT_MATCH);
                        }
                        str2 = string + BaseInfo.APP_WWW_FS_DIR;
                        try {
                            str3 = str2 + BaseInfo.sConfigXML;
                        } catch (IOException e6) {
                            e = e6;
                            e.printStackTrace();
                            this.f1862s.f1958b = DOMException.toJSON(-5, DOMException.MSG_IO_ERROR);
                            IOUtil.close((InputStream) file);
                            zM1959a = false;
                            if (zM1959a) {
                            }
                            return false;
                        }
                        if (DHFile.isExist(str3)) {
                            InputStream inputStream2 = DHFile.getInputStream(DHFile.createFileHandler(str3));
                            zM1959a = m1959a(inputStream2, this.f1917o, jSONObject);
                            IOUtil.close(inputStream2);
                            element = XmlUtil.getElement(dHNodeXML_Parser, AbsoluteConst.XML_REMOVE);
                            str7 = str2;
                            IOUtil.close((InputStream) file);
                            str2 = str7;
                            dHNode = element;
                            if (zM1959a) {
                                try {
                                    DHFile.deleteFile(str5);
                                    byte b2 = this.f1816V;
                                    if (b2 == 1) {
                                        DHFile.copyDir(this.f1846k0, str5);
                                    } else {
                                        if (b2 == 0) {
                                            DHFile.copyFile(str4, str5, true, false);
                                            z = true;
                                        }
                                        elements = XmlUtil.getElements(dHNode, AbsoluteConst.XML_ITEM);
                                        if (elements != null && !elements.isEmpty()) {
                                            size = elements.size();
                                            for (i = 0; i < size; i++) {
                                                DHFile.deleteFile(str5 + XmlUtil.getAttributeValue(elements.get(i), AbsoluteConst.XML_PATH));
                                            }
                                        }
                                        if (1 == DHFile.copyFile(str2, str5, true, false)) {
                                            DHFile.deleteFile(str5);
                                            this.f1862s.f1958b = DOMException.toJSON(-5, DOMException.MSG_IO_ERROR);
                                            this.f1862s.f1957a = true;
                                            return false;
                                        }
                                        try {
                                            DHFile.deleteFile(string);
                                            if (z) {
                                                DHFile.rename(str4, str6.substring(str6.substring(0, str6.length() - 1).lastIndexOf(47) + 1));
                                            }
                                            DHFile.rename(str5, BaseInfo.APP_WWW_FS_DIR);
                                            if (z) {
                                                DHFile.deleteFile(str6);
                                            }
                                            m1962b((byte) 0);
                                            setAppDataPath(str4);
                                            BaseInfo.BaseAppInfo baseAppInfo = new BaseInfo.BaseAppInfo(this.f1917o, this.f1767A);
                                            this.f1865t = baseAppInfo;
                                            baseAppInfo.saveToBundleData(getActivity());
                                        } catch (IOException e7) {
                                            e7.printStackTrace();
                                            this.f1862s.f1958b = DOMException.toJSON(-5, DOMException.MSG_IO_ERROR);
                                            this.f1862s.f1957a = true;
                                            return false;
                                        }
                                    }
                                    z = false;
                                    elements = XmlUtil.getElements(dHNode, AbsoluteConst.XML_ITEM);
                                    if (elements != null) {
                                        size = elements.size();
                                        while (i < size) {
                                        }
                                    }
                                    if (1 == DHFile.copyFile(str2, str5, true, false)) {
                                    }
                                } catch (Exception e8) {
                                    e8.printStackTrace();
                                    try {
                                        DHFile.deleteFile(string);
                                    } catch (IOException e9) {
                                        e9.printStackTrace();
                                    }
                                    this.f1862s.f1958b = DOMException.toJSON(-99, DOMException.MSG_UNKNOWN_ERROR);
                                    this.f1862s.f1957a = true;
                                    return false;
                                }
                            } else {
                                this.f1862s.f1957a = true;
                                try {
                                    DHFile.deleteFile(string);
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                            return false;
                        }
                        this.f1862s.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGTU_WWW_MANIFEST_NOT_EXIST, DOMException.MSG_RUNTIME_WGTU_WWW_MANIFEST_NOT_EXIST);
                        this.f1862s.f1957a = true;
                        IOUtil.close((InputStream) file);
                        return false;
                    }
                    element = null;
                    zM1959a = false;
                    IOUtil.close((InputStream) file);
                    str2 = str7;
                    dHNode = element;
                    if (zM1959a) {
                    }
                    return false;
                }
                throw new Exception();
            } catch (FileNotFoundException unused) {
                DHFile.delete(string);
                this.f1862s.f1958b = DOMException.toJSON(-4, DOMException.MSG_FILE_NOT_EXIST);
                this.f1862s.f1957a = true;
                IOUtil.close((InputStream) null);
                return false;
            } catch (Exception e11) {
                Logger.m905w(e11);
                DHFile.delete(string);
                this.f1862s.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_WGT_OR_WGTU_ERROR_MALFORMED, DOMException.MSG_RUNTIME_WGT_OR_WGTU_ERROR_MALFORMED);
                this.f1862s.f1957a = true;
                IOUtil.close((InputStream) null);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    private String m1931a(byte b2) {
        byte b3 = this.f1816V;
        if (b3 != 1) {
            if (b3 != 0) {
                return null;
            }
            return DeviceInfo.FILE_PROTOCOL + this.f1846k0;
        }
        return BaseInfo.sBaseResAppsFullPath + this.f1917o + "/" + BaseInfo.APP_WWW_FS_DIR;
    }

    /* renamed from: a */
    public void m1958a(String str, int i) {
        this.f1781E1.put(str, Integer.valueOf(i));
        if (TextUtils.isEmpty(this.f1784F1)) {
            this.f1784F1 = str + "=" + i;
        } else {
            this.f1784F1 += "&" + str + "=" + i;
        }
        C1370SP.getOrCreateBundle(getActivity(), this.f1917o + "_1").edit().putString("Authorize", this.f1784F1).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m1938a(JSONObject jSONObject, C1824g5 c1824g5) {
        boolean z;
        if (jSONObject == null || !jSONObject.has(IApp.ConfigProperty.CONFIG_UNIAPP_CONTROL)) {
            z = true;
        } else {
            String strOptString = jSONObject.optString(IApp.ConfigProperty.CONFIG_UNIAPP_CONTROL);
            if (TextUtils.isEmpty(strOptString) || !strOptString.equals(AbsoluteConst.UNI_V3)) {
                z = false;
            }
        }
        if (!z) {
            c1824g5.f1957a = true;
            c1824g5.f1958b = DOMException.toJSON(DOMException.CODE_RUNTIME_COMPONENTS_MODE_NOT_SUPPORT, DOMException.MSG_RUNTIME_COMPONENTS_MODE_NOT_SUPPORT);
        }
        return z;
    }
}
