package io.dcloud.p038p;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.weex.WXEnvironment;
import com.taobao.weex.common.WXConfig;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IBoot;
import io.dcloud.common.DHInterface.ICore;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IOnCreateSplashView;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.adapter.p028ui.webview.WebViewFactory;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.AsyncTaskHandler;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.DownloadUtil;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.MobilePhoneModel;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.core.p030ui.C1398l;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.TestUtil;
import io.dcloud.common.util.language.LanguageUtil;
import io.dcloud.common.util.net.NetMgr;
import io.dcloud.common.util.p033db.DCStorage;
import io.dcloud.feature.internal.sdk.SDK;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.l0 */
/* loaded from: classes2.dex */
class C1851l0 implements ICore {

    /* renamed from: o */
    private static C1851l0 f2140o;

    /* renamed from: a */
    boolean f2141a = false;

    /* renamed from: b */
    Context f2142b = null;

    /* renamed from: c */
    Context f2143c = null;

    /* renamed from: d */
    AbsMgr f2144d = null;

    /* renamed from: e */
    AbsMgr f2145e = null;

    /* renamed from: f */
    AbsMgr f2146f = null;

    /* renamed from: g */
    AbsMgr f2147g = null;

    /* renamed from: h */
    String f2148h = "CORE";

    /* renamed from: i */
    private ICore.ICoreStatusListener f2149i = null;

    /* renamed from: j */
    HashMap f2150j = null;

    /* renamed from: k */
    final int f2151k = 0;

    /* renamed from: l */
    final int f2152l = 1;

    /* renamed from: m */
    final int f2153m = 2;

    /* renamed from: n */
    final int f2154n = 3;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.l0$a */
    class a implements MessageHandler.IMessages {

        /* renamed from: a */
        final /* synthetic */ IApp f2155a;

        /* renamed from: b */
        final /* synthetic */ Activity f2156b;

        /* renamed from: c */
        final /* synthetic */ String f2157c;

        a(IApp iApp, Activity activity, String str) {
            this.f2155a = iApp;
            this.f2156b = activity;
            this.f2157c = str;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            IApp iApp = this.f2155a;
            if (iApp != null) {
                C1851l0.this.m2376a(this.f2156b, iApp);
            }
            Object objDispatchEvent = C1851l0.this.dispatchEvent(IMgr.MgrType.WindowMgr, 32, new Object[]{this.f2156b, this.f2157c});
            if ((objDispatchEvent instanceof Boolean ? ((Boolean) objDispatchEvent).booleanValue() : false) || !TextUtils.equals(BaseInfo.sLastRunApp, this.f2157c)) {
                return;
            }
            BaseInfo.sLastRunApp = null;
            this.f2156b.finish();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.l0$b */
    class b implements AsyncTaskHandler.IAsyncTaskListener {

        /* renamed from: a */
        final /* synthetic */ String f2159a;

        /* renamed from: b */
        final /* synthetic */ Activity f2160b;

        /* renamed from: c */
        final /* synthetic */ String f2161c;

        b(String str, Activity activity, String str2) {
            this.f2159a = str;
            this.f2160b = activity;
            this.f2161c = str2;
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onCancel() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteBegin() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteEnd(Object obj) {
            C1851l0 c1851l0 = C1851l0.this;
            Activity activity = this.f2160b;
            c1851l0.m2380a(activity, this.f2159a, this.f2161c, activity instanceof IOnCreateSplashView ? (IOnCreateSplashView) activity : null);
            if (!SDK.isUniMPSDK() || obj == null) {
                return;
            }
            ComponentCallbacks2 componentCallbacks2 = this.f2160b;
            if (componentCallbacks2 instanceof IActivityHandler) {
                ((IActivityHandler) componentCallbacks2).onAsyncStartAppEnd(this.f2159a, obj);
            }
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public Object onExecuting() {
            try {
                String str = TextUtils.isEmpty(this.f2159a) ? BaseInfo.sDefaultBootApp : this.f2159a;
                DCStorage dCStorage = DCStorage.getDCStorage(this.f2160b);
                if (dCStorage != null) {
                    dCStorage.checkSPstorageToDB(this.f2160b, str);
                }
            } catch (Exception unused) {
            }
            if (SDK.isUniMPSDK()) {
                ComponentCallbacks2 componentCallbacks2 = this.f2160b;
                if (componentCallbacks2 instanceof IActivityHandler) {
                    return ((IActivityHandler) componentCallbacks2).onAsyncStartAppStart(this.f2159a);
                }
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.l0$c */
    static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f2163a;

        /* renamed from: b */
        static final /* synthetic */ int[] f2164b;

        static {
            int[] iArr = new int[IMgr.MgrType.values().length];
            f2164b = iArr;
            try {
                iArr[IMgr.MgrType.AppMgr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2164b[IMgr.MgrType.NetMgr.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2164b[IMgr.MgrType.FeatureMgr.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2164b[IMgr.MgrType.WindowMgr.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ISysEventListener.SysEventType.values().length];
            f2163a = iArr2;
            try {
                iArr2[ISysEventListener.SysEventType.onStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2163a[ISysEventListener.SysEventType.onStop.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2163a[ISysEventListener.SysEventType.onPause.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2163a[ISysEventListener.SysEventType.onResume.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private C1851l0() {
    }

    /* renamed from: b */
    public void m2386b(Activity activity) {
        ISysEventListener.SysEventType sysEventType = ISysEventListener.SysEventType.onPause;
        m2378a(activity, sysEventType, (Object) null);
        if (this.f2141a) {
            AbsMgr absMgr = this.f2146f;
            if (absMgr != null) {
                absMgr.onExecute(sysEventType, null);
            }
            onActivityExecute(activity, sysEventType, null);
        }
        System.gc();
    }

    /* renamed from: c */
    public void m2387c(Activity activity) {
        ISysEventListener.SysEventType sysEventType = ISysEventListener.SysEventType.onResume;
        m2378a(activity, sysEventType, (Object) null);
        this.f2146f.onExecute(sysEventType, null);
        onActivityExecute(activity, sysEventType, null);
    }

    /* renamed from: d */
    public boolean m2388d(Activity activity) {
        DownloadUtil.getInstance(activity).stop();
        PlatformUtil.invokeMethod("io.dcloud.feature.apsqh.QHNotifactionReceiver", "doSaveNotifications", null, new Class[]{Context.class}, new Object[]{activity.getBaseContext()});
        try {
            ISysEventListener.SysEventType sysEventType = ISysEventListener.SysEventType.onStop;
            onActivityExecute(activity, sysEventType, null);
            this.f2141a = false;
            BaseInfo.setLoadingLaunchePage(false, "onStop");
            m2378a(activity, sysEventType, (Object) null);
            f2140o = null;
            this.f2144d.dispose();
            this.f2144d = null;
            this.f2145e.dispose();
            this.f2145e = null;
            this.f2146f.dispose();
            this.f2146f = null;
            this.f2147g.dispose();
            this.f2147g = null;
            Logger.m897e(Logger.MAIN_TAG, "core exit");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    @Override // io.dcloud.common.DHInterface.ICore
    public Object dispatchEvent(IMgr.MgrType mgrType, int i, Object obj) {
        AbsMgr absMgr;
        if (mgrType == null) {
            return m2373a(i, obj);
        }
        try {
            if (f2140o == null) {
                f2140o = this;
            }
            int i2 = c.f2164b[mgrType.ordinal()];
            if (i2 == 1) {
                AbsMgr absMgr2 = f2140o.f2145e;
                if (absMgr2 != null) {
                    return absMgr2.processEvent(mgrType, i, obj);
                }
            } else if (i2 == 2) {
                AbsMgr absMgr3 = f2140o.f2146f;
                if (absMgr3 != null) {
                    return absMgr3.processEvent(mgrType, i, obj);
                }
            } else if (i2 == 3) {
                AbsMgr absMgr4 = f2140o.f2147g;
                if (absMgr4 != null) {
                    return absMgr4.processEvent(mgrType, i, obj);
                }
            } else if (i2 == 4 && (absMgr = f2140o.f2144d) != null) {
                return absMgr.processEvent(mgrType, i, obj);
            }
            return null;
        } catch (Exception e) {
            Logger.m904w("Core.dispatchEvent", e);
            return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.ICore
    public Context obtainActivityContext() {
        return this.f2143c;
    }

    @Override // io.dcloud.common.DHInterface.ICore
    public Context obtainContext() {
        return this.f2142b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.dcloud.common.DHInterface.ICore
    public boolean onActivityExecute(Activity activity, ISysEventListener.SysEventType sysEventType, Object obj) {
        String string;
        Bundle extras;
        if (obj instanceof IApp) {
            string = ((IApp) obj).obtainAppId();
        } else {
            string = BaseInfo.sRuntimeMode != null ? null : BaseInfo.sDefaultBootApp;
            Intent intent = activity.getIntent();
            if (intent != null && (extras = intent.getExtras()) != null && extras.containsKey("appid")) {
                string = extras.getString("appid");
            }
        }
        Object objDispatchEvent = dispatchEvent(IMgr.MgrType.AppMgr, 1, new Object[]{sysEventType, obj, string});
        ISysEventListener.SysEventType sysEventType2 = ISysEventListener.SysEventType.onKeyUp;
        if (!sysEventType.equals(sysEventType2) || objDispatchEvent == null || ((Boolean) objDispatchEvent).booleanValue() || ((Integer) ((Object[]) obj)[0]).intValue() != 4) {
            return Boolean.parseBoolean(String.valueOf(objDispatchEvent));
        }
        if (sysEventType.equals(sysEventType2)) {
            if (activity instanceof IActivityHandler) {
                ((IActivityHandler) activity).closeAppStreamSplash(string);
            }
            m2382a(activity, activity.getIntent(), (IApp) null, string);
        }
        return true;
    }

    @Override // io.dcloud.common.DHInterface.ICore
    public void onRestart(Context context) {
        Collection<IBoot> collectionValues;
        HashMap map = this.f2150j;
        if (map == null || (collectionValues = map.values()) == null) {
            return;
        }
        for (IBoot iBoot : collectionValues) {
            if (iBoot != null) {
                iBoot.onRestart(context);
            }
        }
    }

    @Override // io.dcloud.common.DHInterface.ICore
    public void setmCoreListener(ICore.ICoreStatusListener iCoreStatusListener) {
        this.f2149i = iCoreStatusListener;
    }

    /* renamed from: a */
    public static C1851l0 m2372a(Context context, ICore.ICoreStatusListener iCoreStatusListener) {
        if (f2140o == null) {
            f2140o = new C1851l0();
        }
        C1851l0 c1851l0 = f2140o;
        c1851l0.f2142b = context;
        c1851l0.f2149i = iCoreStatusListener;
        SDK.initSDK(c1851l0);
        return f2140o;
    }

    /* renamed from: a */
    public void m2383a(Activity activity, Bundle bundle, SDK.IntegratedMode integratedMode) {
        this.f2143c = activity;
        DownloadUtil.getInstance(activity);
        WebViewFactory.resetSysWebViewState();
        m2374a();
        m2375a(activity);
        BaseInfo.sRuntimeMode = integratedMode;
        if (integratedMode != null) {
            BaseInfo.USE_ACTIVITY_HANDLE_KEYEVENT = true;
        }
        if (this.f2141a) {
            return;
        }
        DCloudAdapterUtil.getIActivityHandler(activity);
        m2377a(activity.getApplicationContext());
        Logger.m900i("Core onInit mode=" + integratedMode);
        m2378a(activity, ISysEventListener.SysEventType.onStart, bundle);
        Logger.m900i("Core onInit mCoreListener=" + this.f2149i);
        try {
            SDK.IntegratedMode integratedMode2 = BaseInfo.sRuntimeMode;
            if (integratedMode2 != null && integratedMode2 != SDK.IntegratedMode.RUNTIME) {
                ICore.ICoreStatusListener iCoreStatusListener = this.f2149i;
                if (iCoreStatusListener != null) {
                    iCoreStatusListener.onCoreInitEnd(this);
                    return;
                }
                return;
            }
            ICore.ICoreStatusListener iCoreStatusListener2 = this.f2149i;
            if (iCoreStatusListener2 != null) {
                iCoreStatusListener2.onCoreInitEnd(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m2375a(Activity activity) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = Build.MANUFACTURER;
            jSONObject.put("deviceBrand", str);
            jSONObject.put("deviceModel", Build.MODEL);
            jSONObject.put("deviceType", DeviceInfo.getSystemUIModeType(activity));
            jSONObject.put("uniPlatform", AbsoluteConst.XML_APP);
            jSONObject.put(WXConfig.osName, WXEnvironment.f331OS);
            jSONObject.put("osAndroidAPILevel", Build.VERSION.SDK_INT);
            jSONObject.put("osVersion", Build.VERSION.RELEASE);
            jSONObject.put("osLanguage", LanguageUtil.getDeviceDefLocalLanguage());
            jSONObject.put("romName", AbstractC1875p0.m2583b(str));
            jSONObject.put("romVersion", AbstractC1875p0.m2584c(Build.BRAND));
        } catch (Exception unused) {
        }
        DeviceInfo.sSystemInfo = jSONObject;
    }

    /* renamed from: a */
    private void m2377a(Context context) throws IOException, ParseException {
        TestUtil.record("core", Thread.currentThread());
        this.f2147g = new C1840j1(this);
        this.f2150j = (HashMap) dispatchEvent(IMgr.MgrType.FeatureMgr, 0, this.f2142b);
        BaseInfo.parseControl(context, this, this.f2149i);
        Logger.initLogger(context);
        DeviceInfo.init(context);
        this.f2145e = new C1892s(this);
        this.f2144d = new C1398l(this);
        this.f2146f = new NetMgr(this);
        this.f2141a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2376a(Activity activity, IApp iApp) {
        onActivityExecute(activity, ISysEventListener.SysEventType.onWebAppStop, iApp);
    }

    /* renamed from: a */
    public void m2382a(Activity activity, Intent intent, IApp iApp, String str) {
        boolean z = this.f2149i != null ? !r7.onCoreStop() : true;
        this.f2143c = null;
        if (iApp != null) {
            dispatchEvent(IMgr.MgrType.AppMgr, 13, iApp);
        }
        if (z) {
            IActivityHandler iActivityHandler = DCloudAdapterUtil.getIActivityHandler(activity);
            TextUtils.equals(activity.getIntent().getStringExtra("appid"), str);
            if (iActivityHandler != null && iApp == null) {
                if (MobilePhoneModel.HUAWEI.equalsIgnoreCase(Build.MANUFACTURER) && Build.VERSION.SDK_INT >= 24) {
                    if (iApp != null) {
                        m2376a(activity, iApp);
                    }
                    Object objDispatchEvent = dispatchEvent(IMgr.MgrType.WindowMgr, 32, new Object[]{activity, str});
                    if (!(objDispatchEvent instanceof Boolean ? ((Boolean) objDispatchEvent).booleanValue() : false)) {
                        activity.finish();
                    }
                } else {
                    MessageHandler.sendMessage(new a(iApp, activity, str), 10, null);
                }
            } else {
                activity.finish();
            }
        }
        BaseInfo.sGlobalFullScreen = false;
    }

    /* renamed from: a */
    public IApp m2380a(Activity activity, String str, String str2, IOnCreateSplashView iOnCreateSplashView) {
        return m2381a(activity, str, str2, iOnCreateSplashView, false);
    }

    /* renamed from: a */
    boolean m2385a(Intent intent, String str) {
        String str2 = BaseInfo.sCacheFsAppsPath + str + "/www/";
        if (new File(str2).exists()) {
            File file = new File(str2 + "/manifest.json");
            if (file.exists() && file.length() > 0) {
                return true;
            }
        }
        if (intent.hasExtra(IntentConst.DIRECT_PAGE) && BaseInfo.isWap2AppAppid(str)) {
            return true;
        }
        return !intent.getBooleanExtra(IntentConst.WEBAPP_ACTIVITY_HAS_STREAM_SPLASH, false);
    }

    /* renamed from: a */
    public IApp m2381a(Activity activity, String str, String str2, IOnCreateSplashView iOnCreateSplashView, boolean z) {
        TestUtil.record("GET_STATUS_BY_APPID");
        Logger.m893d("syncStartApp " + str);
        IMgr.MgrType mgrType = IMgr.MgrType.AppMgr;
        Object objDispatchEvent = dispatchEvent(mgrType, 12, str);
        byte b2 = objDispatchEvent != null ? Byte.parseByte(String.valueOf(objDispatchEvent)) : (byte) 1;
        TestUtil.print("GET_STATUS_BY_APPID");
        boolean zM2385a = m2385a(activity.getIntent(), str);
        if (1 == b2) {
            Logger.m893d("syncStartApp " + str + " STATUS_UN_RUNNING");
            if (iOnCreateSplashView != null) {
                Logger.m893d("syncStartApp " + str + " ShowSplash");
                iOnCreateSplashView.onCreateSplash(activity);
            }
        }
        if (!zM2385a) {
            return null;
        }
        try {
            TestUtil.record(TestUtil.START_APP_SET_ROOTVIEW, "启动" + str);
            IApp iApp = (IApp) dispatchEvent(mgrType, 0, new Object[]{activity, str, str2});
            iApp.setOnCreateSplashView(iOnCreateSplashView);
            if (z && (3 == b2 || 2 == b2)) {
                onActivityExecute(activity, ISysEventListener.SysEventType.onNewIntent, str2);
            }
            return iApp;
        } catch (Exception unused) {
            Logger.m893d("syncStartApp appid=" + str);
            return null;
        }
    }

    /* renamed from: a */
    public void m2384a(Activity activity, String str, String str2) {
        AsyncTaskHandler.executeThreadTask(new b(str, activity, str2));
    }

    /* renamed from: a */
    private void m2378a(Context context, ISysEventListener.SysEventType sysEventType, Object obj) {
        Collection<IBoot> collectionValues;
        HashMap map = this.f2150j;
        if (map == null || (collectionValues = map.values()) == null) {
            return;
        }
        for (IBoot iBoot : collectionValues) {
            if (iBoot != null) {
                try {
                    int i = c.f2163a[sysEventType.ordinal()];
                    if (i == 1) {
                        iBoot.onStart(context, (Bundle) obj, new String[]{BaseInfo.sDefaultBootApp});
                    } else if (i == 2) {
                        iBoot.onStop();
                    } else if (i == 3) {
                        iBoot.onPause();
                    } else if (i == 4) {
                        iBoot.onResume();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    private Object m2373a(int i, Object obj) {
        Activity activity;
        IApp iApp;
        Intent intentObtainWebAppIntent;
        String strObtainAppId;
        if (i == -1) {
            return BaseInfo.sRuntimeMode;
        }
        if (i != 0) {
            if (i == 1) {
                return Boolean.valueOf(this.f2150j.containsValue((IBoot) obj));
            }
            if (i != 2) {
                return null;
            }
            Object[] objArr = (Object[]) obj;
            m2380a((Activity) objArr[0], (String) objArr[1], (String) objArr[2], (IOnCreateSplashView) objArr[3]);
            return null;
        }
        if (obj instanceof IApp) {
            iApp = (IApp) obj;
            activity = iApp.getActivity();
            intentObtainWebAppIntent = iApp.obtainWebAppIntent();
            strObtainAppId = iApp.obtainAppId();
        } else if (obj instanceof Object[]) {
            Object[] objArr2 = (Object[]) obj;
            activity = (Activity) objArr2[0];
            intentObtainWebAppIntent = (Intent) objArr2[1];
            strObtainAppId = (String) objArr2[2];
            iApp = null;
        } else {
            activity = null;
            iApp = null;
            intentObtainWebAppIntent = null;
            strObtainAppId = null;
        }
        if (!SDK.isUniMPSDK()) {
            C1783b.m1735o().m1738p();
        }
        m2382a(activity, intentObtainWebAppIntent, iApp, strObtainAppId);
        return null;
    }

    /* renamed from: a */
    private void m2374a() {
        String str;
        String str2;
        String metaValue = AndroidResources.getMetaValue("DCLOUD_LOCALE");
        if (PdrUtil.isEmpty(metaValue) || metaValue.equalsIgnoreCase("default")) {
            return;
        }
        String[] strArrSplit = metaValue.split("_");
        String upperCase = "";
        String lowerCase = (strArrSplit.length <= 0 || (str2 = strArrSplit[0]) == null) ? "" : str2.toLowerCase(Locale.ENGLISH);
        if (strArrSplit.length > 1 && (str = strArrSplit[1]) != null) {
            upperCase = str.toUpperCase();
        }
        Locale.setDefault(new Locale(lowerCase, upperCase));
    }
}
