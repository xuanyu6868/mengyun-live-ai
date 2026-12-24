package io.dcloud.p038p;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.BaseFeature;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IBoot;
import io.dcloud.common.DHInterface.ICore;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IWaiter;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.core.permission.PermissionControler;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.DataUtil;
import io.dcloud.common.util.ErrorDialogUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.j1 */
/* loaded from: classes2.dex */
public class C1840j1 extends AbsMgr implements IMgr.FeatureEvent {

    /* renamed from: a */
    private HashMap f2078a;

    /* renamed from: b */
    private HashMap f2079b;

    /* renamed from: c */
    private HashMap f2080c;

    /* renamed from: d */
    private HashMap f2081d;

    /* renamed from: e */
    private HashMap f2082e;

    /* renamed from: f */
    private String f2083f;

    /* renamed from: g */
    private ArrayList f2084g;

    /* renamed from: h */
    HashMap f2085h;

    public C1840j1(ICore iCore) {
        super(iCore, "featuremgr", IMgr.MgrType.FeatureMgr);
        this.f2078a = null;
        this.f2079b = null;
        this.f2080c = null;
        this.f2081d = null;
        this.f2082e = null;
        this.f2083f = null;
        this.f2084g = new ArrayList();
        this.f2085h = new HashMap();
        m2220b();
        if (m2227c()) {
            return;
        }
        m2227c();
    }

    /* renamed from: a */
    private Object m2210a(String str, Activity activity) {
        return null;
    }

    /* renamed from: a */
    private String m2213a(IApp iApp, IFrameView iFrameView) {
        String str = (String) this.f2085h.get(iApp.obtainAppId() + "_" + iApp.obtainAppVersionName());
        if (str != null) {
            return str;
        }
        String strM2214a = m2214a(iApp, iFrameView.obtainWebView());
        this.f2085h.put(iApp.obtainAppId() + "_" + iApp.obtainAppVersionName(), strM2214a);
        return strM2214a;
    }

    /* renamed from: a */
    private HashMap m2216a(HashMap map) {
        return map;
    }

    /* renamed from: c */
    private void m2222c(String str) {
        if (((IFeature) this.f2080c.get(str)) == null) {
            try {
                IFeature iFeature = (IFeature) Class.forName(str).newInstance();
                this.f2080c.put(str, iFeature);
                iFeature.init(this, str);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0023 A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    HashMap m2228d() {
        IBoot iBoot;
        InstantiationException e;
        IllegalAccessException e2;
        ClassNotFoundException e3;
        ClassCastException e4;
        HashMap map = this.f2082e;
        HashMap map2 = this.f2081d;
        PdrUtil.loadProperties2HashMap(map2, this.f2079b, this.f2078a, BaseInfo.s_properties);
        Set<String> setKeySet = map2.keySet();
        if (setKeySet != null) {
            map = new HashMap(2);
            this.f2082e = map;
            for (String str : setKeySet) {
                IBoot iBootM2044b = AbstractC1827h1.m2044b(this, str);
                if (iBootM2044b == null) {
                    try {
                        iBoot = (IBoot) Class.forName((String) map2.get(str)).newInstance();
                        try {
                            if (iBoot instanceof BaseFeature) {
                                ((BaseFeature) iBoot).init(this, str);
                            }
                        } catch (ClassCastException e5) {
                            e4 = e5;
                            Logger.m897e(Logger.MAIN_TAG, "FeatureMgr.loadBootOptions " + e4.getMessage());
                            iBootM2044b = iBoot;
                            if (iBootM2044b != null) {
                            }
                        } catch (ClassNotFoundException e6) {
                            e3 = e6;
                            Logger.m897e(Logger.MAIN_TAG, "FeatureMgr.loadBootOptions " + e3.getMessage());
                            iBootM2044b = iBoot;
                            if (iBootM2044b != null) {
                            }
                        } catch (IllegalAccessException e7) {
                            e2 = e7;
                            Logger.m894d(Logger.MAIN_TAG, "FeatureMgr.loadBootOptions " + e2.getMessage());
                            iBootM2044b = iBoot;
                            if (iBootM2044b != null) {
                            }
                        } catch (InstantiationException e8) {
                            e = e8;
                            Logger.m894d(Logger.MAIN_TAG, "FeatureMgr.loadBootOptions " + e.getMessage());
                            iBootM2044b = iBoot;
                            if (iBootM2044b != null) {
                            }
                        }
                    } catch (ClassCastException e9) {
                        iBoot = iBootM2044b;
                        e4 = e9;
                    } catch (ClassNotFoundException e10) {
                        iBoot = iBootM2044b;
                        e3 = e10;
                    } catch (IllegalAccessException e11) {
                        iBoot = iBootM2044b;
                        e2 = e11;
                    } catch (InstantiationException e12) {
                        iBoot = iBootM2044b;
                        e = e12;
                    }
                    iBootM2044b = iBoot;
                }
                if (iBootM2044b != null) {
                    map.put(str, iBootM2044b);
                }
            }
        }
        HashMap mapM2216a = m2216a(map);
        m2217a(this.f2079b.values().iterator());
        Iterator it = this.f2078a.values().iterator();
        while (it.hasNext()) {
            m2217a(((HashMap) it.next()).values().iterator());
        }
        return mapM2216a;
    }

    @Override // io.dcloud.common.DHInterface.AbsMgr
    public void dispose() {
        HashMap map = this.f2080c;
        if (map != null) {
            Collection collectionValues = map.values();
            if (collectionValues != null) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((IFeature) it.next()).dispose(null);
                }
            }
            this.f2080c.clear();
            this.f2080c = null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IMgr
    public Object processEvent(IMgr.MgrType mgrType, int i, Object obj) {
        try {
        } catch (Throwable th) {
            Logger.m904w("FeatureMgr.processEvent", th);
        }
        if (!checkMgrId(mgrType)) {
            return this.mCore.dispatchEvent(mgrType, i, obj);
        }
        switch (i) {
            case 0:
                this.f2080c = new HashMap(1);
                this.f2079b = new HashMap(1);
                this.f2078a = new HashMap(1);
                this.f2082e = new HashMap();
                this.f2081d = new HashMap(1);
                return m2228d();
            case 1:
                Object[] objArr = (Object[]) obj;
                return AbsoluteConst.UNI_SYNC_EXEC_METHOD.equalsIgnoreCase(String.valueOf(objArr[2])) ? m2215a(objArr) : m2219b(objArr);
            case 2:
                Object[] objArr2 = (Object[]) obj;
                String strM2213a = m2213a((IApp) objArr2[0], (IFrameView) objArr2[1]);
                if (strM2213a == null) {
                    Process.killProcess(Process.myPid());
                }
                return strM2213a;
            case 3:
                m2225a(String.valueOf(obj));
                return null;
            case 4:
                return this.f2078a.get(String.valueOf(obj));
            case 5:
                String[] strArr = (String[]) obj;
                String str = strArr[0];
                String str2 = strArr[1];
                String str3 = strArr[2];
                if (!PdrUtil.isEmpty(str) && !PdrUtil.isEmpty(str2)) {
                    this.f2079b.put(str.toLowerCase(Locale.ENGLISH), str2);
                }
                if (!PdrUtil.isEmpty(str3)) {
                    this.f2084g.add(str3);
                }
                return null;
            case 6:
            case 7:
            default:
                return null;
            case 8:
                String[] strArr2 = (String[]) obj;
                return Boolean.valueOf(PermissionControler.checkPermission(strArr2[0], strArr2[1]));
            case 9:
                return Boolean.valueOf(m2221b(String.valueOf(obj)));
            case 10:
                try {
                    Object[] objArr3 = (Object[]) obj;
                    Object obj2 = objArr3[0];
                    IFeature iFeatureM2226b = m2226b(String.valueOf(objArr3[1]), obj2 instanceof IWebview ? ((IWebview) obj2).getActivity() : obj2 instanceof IApp ? ((IApp) obj2).getActivity() : null);
                    if (iFeatureM2226b instanceof IWaiter) {
                        return ((IWaiter) iFeatureM2226b).doForFeature(String.valueOf(objArr3[2]), objArr3[3]);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return null;
            case 11:
                m2222c((String) ((Object[]) obj)[0]);
                return null;
        }
    }

    /* renamed from: b */
    private String m2218b(IApp iApp) {
        String metaValue = AndroidResources.getMetaValue("DCLOUD_UNIPUSH");
        return (PdrUtil.isEmpty(metaValue) || !Boolean.valueOf(metaValue).booleanValue()) ? "" : "window.__isUniPush__ = true;";
    }

    /* renamed from: b */
    private synchronized String m2219b(Object[] objArr) {
        return m2215a(objArr);
    }

    /* renamed from: a */
    public String m2223a(IWebview iWebview) {
        StringBuffer stringBuffer = new StringBuffer();
        String webviewUUID = iWebview.getWebviewUUID();
        if (PdrUtil.isEmpty(webviewUUID)) {
            webviewUUID = String.valueOf(iWebview.obtainFrameView().hashCode());
        }
        stringBuffer.append("window.__HtMl_Id__= '" + webviewUUID + "';");
        if (PdrUtil.isEmpty(iWebview.obtainFrameId())) {
            stringBuffer.append("window.__WebVieW_Id__= undefined;");
        } else {
            stringBuffer.append("window.__WebVieW_Id__= '" + iWebview.obtainFrameId() + "';");
        }
        stringBuffer.append("try{window.plus.__tag__='_plus_all_'}catch(e){}");
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public boolean m2227c() {
        try {
            if (BaseInfo.ISDEBUG && DHFile.isExist("/sdcard/dcloud/all.js")) {
                this.f2083f = new String(PlatformUtil.getFileContent("/sdcard/dcloud/all.js", 2));
            } else {
                this.f2083f = new String(PlatformUtil.getFileContent(DCloudAdapterUtil.getRuntimeJsPath(), 1));
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    IFeature m2226b(String str, Activity activity) {
        String str2;
        ClassNotFoundException e;
        IFeature iFeature;
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",");
            String str3 = strArrSplit[0];
            str2 = strArrSplit[1];
            str = str3;
        } else {
            str2 = null;
        }
        IFeature iFeature2 = (IFeature) this.f2080c.get(str);
        if (iFeature2 == null) {
            String str4 = (String) this.f2079b.get(str);
            if (!PdrUtil.isEmpty(str4)) {
                str2 = str4;
            }
            if (str2 != null && this.f2082e.containsKey(str)) {
                IBoot iBoot = (IBoot) this.f2082e.get(str);
                if ((iBoot instanceof BaseFeature) && str2.equals(iBoot.getClass().getName())) {
                    iFeature2 = (BaseFeature) iBoot;
                }
            }
            if (iFeature2 == null) {
                if (str2 != null) {
                    try {
                        IFeature iFeatureM2043a = AbstractC1827h1.m2043a(this, str);
                        if (iFeatureM2043a == null) {
                            iFeature = (IFeature) Class.forName(str2).newInstance();
                            try {
                                this.f2080c.put(str, iFeature);
                                iFeature.init(this, str);
                                return iFeature;
                            } catch (ClassNotFoundException e2) {
                                e = e2;
                                Logger.m901i("featuremgr", "loadFeature error " + e.toString());
                                try {
                                    IFeature iFeature3 = (IFeature) m2210a(str, activity);
                                    if (iFeature3 == null) {
                                        return iFeature3;
                                    }
                                    try {
                                        this.f2080c.put(str, iFeature3);
                                        iFeature3.init(this, str);
                                        return iFeature3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        iFeature = iFeature3;
                                        e.printStackTrace();
                                        return iFeature;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            } catch (IllegalAccessException e5) {
                                e = e5;
                                iFeature2 = iFeature;
                                e.printStackTrace();
                                return iFeature2;
                            } catch (InstantiationException e6) {
                                e = e6;
                                iFeature2 = iFeature;
                                e.printStackTrace();
                                return iFeature2;
                            }
                        } else {
                            this.f2080c.put(str, iFeatureM2043a);
                            return iFeatureM2043a;
                        }
                    } catch (ClassNotFoundException e7) {
                        IFeature iFeature4 = iFeature2;
                        e = e7;
                        iFeature = iFeature4;
                    } catch (IllegalAccessException e8) {
                        e = e8;
                    } catch (InstantiationException e9) {
                        e = e9;
                    }
                } else {
                    try {
                        IFeature iFeature5 = (IFeature) m2210a(str, activity);
                        if (iFeature5 == null) {
                            return iFeature5;
                        }
                        try {
                            this.f2080c.put(str, iFeature5);
                            iFeature5.init(this, str);
                            return iFeature5;
                        } catch (Exception e10) {
                            e = e10;
                            iFeature2 = iFeature5;
                            e.printStackTrace();
                            return iFeature2;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                return iFeature2;
            }
            this.f2080c.put(str, iFeature2);
        }
        return iFeature2;
    }

    /* renamed from: a */
    private String m2214a(IApp iApp, IWebview iWebview) {
        String str;
        StringBuffer stringBuffer = new StringBuffer("javascript:function __load__plus__(){try{");
        int i = Build.VERSION.SDK_INT;
        if (TextUtils.isEmpty(this.f2083f) || this.f2083f.length() < 400) {
            return null;
        }
        stringBuffer.append("window._____isDebug_____=" + BaseInfo.ISDEBUG + ";");
        stringBuffer.append("window._____platform_____=1;");
        stringBuffer.append("window._____platform_os_version_____=" + i + ";");
        stringBuffer.append(this.f2083f);
        if (PermissionControler.checkPermission(iApp.obtainAppId(), IFeature.F_DEVICE.toLowerCase(Locale.ENGLISH)) || !iApp.manifestBeParsed()) {
            if (PdrUtil.isEmpty(DeviceInfo.DEVICESTATUS_JS)) {
                DeviceInfo.getDevicestatus_js(iApp);
            }
            stringBuffer.append(DeviceInfo.DEVICESTATUS_JS);
        }
        SDK.IntegratedMode integratedMode = BaseInfo.sRuntimeMode;
        StringBuilder sb = new StringBuilder("window.__NWin_Enable__=");
        sb.append(integratedMode == SDK.IntegratedMode.WEBVIEW ? String.valueOf(false) : String.valueOf(true));
        sb.append(";");
        stringBuffer.append(sb.toString());
        if (PermissionControler.checkPermission(iApp.obtainAppId(), IFeature.F_RUNTIME) || !iApp.manifestBeParsed()) {
            String strObtainConfigProperty = iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_LOADED_TIME);
            if (BaseInfo.ISAMU) {
                str = StringUtil.format(AbsoluteConst.JS_RUNTIME_VERSIONs, iApp.obtainAppVersionName(), "1.9.9.82680", iApp.obtainAppId(), strObtainConfigProperty);
            } else {
                str = StringUtil.format(AbsoluteConst.JS_RUNTIME_VERSIONs, AndroidResources.mApplicationInfo.versionName, "1.9.9.82680", iApp.obtainAppId(), strObtainConfigProperty);
            }
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, str));
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format(AbsoluteConst.JS_RUNTIME_ARGUMENTS, DataUtil.utf8ToUnicode(iApp.obtainRuntimeArgs(true)))));
            String launcherData = BaseInfo.getLauncherData(iApp.obtainAppId());
            if (!PdrUtil.isEmpty(iApp.obtainWebAppIntent())) {
                String stringExtra = iApp.obtainWebAppIntent().getStringExtra(IntentConst.FROM_STREAM_OPEN_FLAG);
                if (!TextUtils.isEmpty(stringExtra) && !TextUtils.equals(stringExtra, iApp.obtainAppId())) {
                    launcherData = launcherData + ":" + stringExtra;
                }
            }
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format(AbsoluteConst.JS_RUNTIME_LAUNCHER, launcherData)));
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format(AbsoluteConst.JS_RUNTIME_CHANNEL, BaseInfo.getAnalysisChannel())));
            String bundleData = C1370SP.getBundleData(iApp.getActivity(), "pdr", iApp.obtainAppId() + AbsoluteConst.LAUNCHTYPE);
            if (TextUtils.isEmpty(bundleData)) {
                bundleData = "default";
            }
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format(AbsoluteConst.JS_RUNTIME_ORIGIN, bundleData)));
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format(AbsoluteConst.JS_RUNTIME_STARTUPTIME, String.valueOf(BaseInfo.getStartupTimeData(iApp.obtainAppId())))));
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format(AbsoluteConst.JS_RUNTIME_PROCESSID, Long.valueOf(BaseInfo.sProcessId))));
            stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format("p.runtime.versionCode = %d;", Integer.valueOf(AndroidResources.versionCode))));
            if (BaseInfo.isUniAppAppid(iApp)) {
                stringBuffer.append(StringUtil.format(AbsoluteConst.JS_RUNTIME_BASE, StringUtil.format("p.runtime.uniVersion = '%s';", BaseInfo.uniVersionV3)));
            }
        }
        if (PermissionControler.checkPermission(iApp.obtainAppId(), IFeature.F_NAVIGATOR)) {
            DeviceInfo.updateStatusBarHeight(iWebview.getActivity());
            stringBuffer.append(String.format(Locale.UK, AbsoluteConst.JS_NAVIGATOR_STATUSBAR_HEIGHT, Float.valueOf(DeviceInfo.sStatusBarHeight / iWebview.getScale())));
        }
        int size = this.f2084g.size();
        for (int i2 = 0; i2 < size; i2++) {
            stringBuffer.append((String) this.f2084g.get(i2));
        }
        stringBuffer.append(m2211a());
        stringBuffer.append("}catch(e){console.log('__load__plus__ function error=' + e);}}window.__load__plus__&&window.__load__plus__();");
        stringBuffer.append(m2212a(iApp));
        stringBuffer.append(m2218b(iApp));
        return stringBuffer.toString();
    }

    /* renamed from: b */
    private void m2220b() {
        try {
            AbstractC1834i1.m2189a(Class.forName("io.dcloud.feature.d").getConstructor(Context.class).newInstance(getContext()));
        } catch (Exception unused) {
            Logger.m896e("fmgr no dp");
        }
    }

    /* renamed from: b */
    private boolean m2221b(String str) {
        return this.f2079b.containsKey(str);
    }

    /* renamed from: a */
    private String m2212a(IApp iApp) {
        if (!BaseInfo.isUniNViewBackgroud()) {
            return "";
        }
        String str = (String) processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iApp, "weex,io.dcloud.feature.weex.WeexFeature", "getUniNViewModules", null});
        if (PdrUtil.isEmpty(str)) {
            return "";
        }
        return "window.__NATIVE_PLUGINS__ = " + str + ";window.__NATIVE_PLUGINS_REGISTERED__ = true;";
    }

    /* renamed from: a */
    private String m2211a() {
        StringBuffer stringBuffer = new StringBuffer(";Object.defineProperty(plus.screen,\"resolutionHeight\",{get:function(){var e=window,l=e.__html5plus__&&e.__html5plus__.isReady?e.__html5plus__:n.plus&&n.plus.isReady?n.plus:window.plus;return l.bridge.execSync(\"Device\",\"s.resolutionHeight\",[])}}),Object.defineProperty(plus.screen,\"resolutionWidth\",{get:function(){var e=window,l=e.__html5plus__&&e.__html5plus__.isReady?e.__html5plus__:n.plus&&n.plus.isReady?n.plus:window.plus;return l.bridge.execSync(\"Device\",\"s.resolutionWidth\",[])}}),Object.defineProperty(plus.display,\"resolutionHeight\",{get:function(){var e=window,l=e.__html5plus__&&e.__html5plus__.isReady?e.__html5plus__:n.plus&&n.plus.isReady?n.plus:window.plus;return l.bridge.execSync(\"Device\",\"d.resolutionHeight\",[])}}),Object.defineProperty(plus.display,\"resolutionWidth\",{get:function(){var e=window,l=e.__html5plus__&&e.__html5plus__.isReady?e.__html5plus__:n.plus&&n.plus.isReady?n.plus:window.plus;return l.bridge.execSync(\"Device\",\"d.resolutionWidth\",[])}});;plus.webview.__test__('save');");
        stringBuffer.append("plus.webview.__test__('update');");
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private String m2215a(Object[] objArr) {
        IWebview iWebview = (IWebview) objArr[0];
        String lowerCase = String.valueOf(objArr[1]).toLowerCase(Locale.ENGLISH);
        String strValueOf = String.valueOf(objArr[2]);
        JSONArray jSONArray = (JSONArray) objArr[3];
        String str = null;
        strArrJsonArrayToStringArr = null;
        String[] strArrJsonArrayToStringArr = null;
        str = null;
        str = null;
        str = null;
        if (iWebview != null && iWebview.obtainApp() != null && iWebview.obtainFrameView() != null && iWebview.obtainFrameView().obtainWebView() != null) {
            IFeature iFeatureM2226b = m2226b(lowerCase, iWebview.getActivity());
            if (iFeatureM2226b != null) {
                if (iFeatureM2226b instanceof BaseFeature) {
                    BaseFeature baseFeature = (BaseFeature) iFeatureM2226b;
                    if (!baseFeature.isOldMode()) {
                        return baseFeature.execute(iWebview, strValueOf, jSONArray);
                    }
                }
                if (jSONArray != null) {
                    try {
                        strArrJsonArrayToStringArr = JSUtil.jsonArrayToStringArr(jSONArray);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                return iFeatureM2226b.execute(iWebview, strValueOf, strArrJsonArrayToStringArr);
            }
            str = "";
            if (iWebview.obtainFrameView().getFrameType() != 3 && !PermissionControler.checkSafePermission(iWebview.obtainApp().obtainAppId(), lowerCase)) {
                Logger.m897e("featuremgr", "not found " + lowerCase + " feature plugin ; action=" + strValueOf + ";" + StringUtil.format(getContext().getString(C1271R.string.dcloud_feature_error_tips), lowerCase));
                m2224a(iWebview, lowerCase);
            }
        }
        return str;
    }

    /* renamed from: a */
    private void m2217a(Iterator it) {
        if (SDK.isUniMPSDK()) {
            return;
        }
        while (it.hasNext()) {
            String strValueOf = String.valueOf(PlatformUtil.invokeMethod((String) it.next(), "getJsContent"));
            if (!PdrUtil.isEmpty(strValueOf)) {
                this.f2084g.add(strValueOf);
            }
        }
    }

    /* renamed from: a */
    public void m2225a(String str) {
        String str2;
        Collection collectionValues;
        HashMap map = this.f2080c;
        if (map != null && (collectionValues = map.values()) != null) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                try {
                    ((IFeature) it.next()).dispose(str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        HashMap map2 = this.f2085h;
        if (map2 != null) {
            Iterator it2 = map2.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    str2 = null;
                    break;
                }
                str2 = (String) it2.next();
                if (str2.startsWith(str + "_")) {
                    break;
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f2085h.remove(str2);
        }
    }

    /* renamed from: a */
    public void m2224a(IWebview iWebview, String str) {
        Dialog lossDialog = ErrorDialogUtil.getLossDialog(iWebview, StringUtil.format(iWebview.getContext().getString(C1271R.string.dcloud_feature_error_tips2) + "https://ask.dcloud.net.cn/article/283", str), "https://ask.dcloud.net.cn/article/283", str);
        if (lossDialog != null) {
            lossDialog.show();
        }
    }
}
