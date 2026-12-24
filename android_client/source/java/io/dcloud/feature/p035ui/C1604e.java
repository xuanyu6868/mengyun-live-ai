package io.dcloud.feature.p035ui;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.p028ui.webview.WebResUtil;
import io.dcloud.common.adapter.util.AnimOptions;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.adapter.util.ViewOptions;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.nineoldandroids.animation.Animator;
import io.dcloud.nineoldandroids.animation.ValueAnimator;
import io.dcloud.nineoldandroids.view.ViewHelper;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.ui.e */
/* loaded from: classes2.dex */
public class C1604e {

    /* renamed from: e */
    private static HashMap f1237e;

    /* renamed from: a */
    AbsMgr f1238a;

    /* renamed from: b */
    HashMap f1239b = new HashMap(1);

    /* renamed from: c */
    final boolean f1240c = false;

    /* renamed from: d */
    String f1241d;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.e$a */
    class a implements MessageHandler.IMessages {

        /* renamed from: a */
        final /* synthetic */ C1600a f1242a;

        /* renamed from: b */
        final /* synthetic */ C1602c f1243b;

        a(C1600a c1600a, C1602c c1602c) {
            this.f1242a = c1600a;
            this.f1243b = c1602c;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) {
            this.f1242a.m1411g(this.f1243b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.e$b */
    class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ View f1245a;

        b(View view) {
            this.f1245a = view;
        }

        @Override // io.dcloud.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!(this.f1245a.getLayoutParams() instanceof AbsoluteLayout.LayoutParams)) {
                if (this.f1245a.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                    ViewHelper.setX(this.f1245a, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    return;
                }
                return;
            }
            AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) this.f1245a.getLayoutParams();
            layoutParams.height = this.f1245a.getHeight();
            layoutParams.width = this.f1245a.getWidth();
            try {
                ViewHelper.setX(this.f1245a, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            } catch (Exception unused) {
                ViewHelper.setX(this.f1245a, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
            this.f1245a.requestLayout();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.e$c */
    class c implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ View f1247a;

        /* renamed from: b */
        final /* synthetic */ C1602c f1248b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1249c;

        /* renamed from: d */
        final /* synthetic */ String f1250d;

        /* renamed from: e */
        final /* synthetic */ String f1251e;

        c(View view, C1602c c1602c, IWebview iWebview, String str, String str2) {
            this.f1247a = view;
            this.f1248b = c1602c;
            this.f1249c = iWebview;
            this.f1250d = str;
            this.f1251e = str2;
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws JSONException {
            C1602c c1602c;
            if (this.f1247a == null || (c1602c = this.f1248b) == null || c1602c.m1480r() == null) {
                return;
            }
            int iM1484a = C1604e.this.m1484a(this.f1247a);
            int width = this.f1247a.getWidth();
            if (iM1484a >= PlatformUtil.SCREEN_WIDTH(this.f1247a.getContext()) || iM1484a <= (-width)) {
                this.f1248b.f1201y.popFromViewStack();
            }
            if (this.f1249c != null && !TextUtils.isEmpty(this.f1250d)) {
                String strM1475m = this.f1248b.m1475m();
                if (TextUtils.isEmpty(strM1475m)) {
                    strM1475m = "";
                }
                Deprecated_JSUtil.execCallback(this.f1249c, this.f1250d, StringUtil.format("{\"id\":\"%s\",\"target\":%s}", strM1475m, this.f1248b.mo1430h()), JSUtil.f931OK, true, true);
            }
            if (TextUtils.isEmpty(this.f1251e)) {
                return;
            }
            if ("hide".equals(this.f1251e)) {
                C1602c c1602c2 = this.f1248b;
                c1602c2.mo1416a(c1602c2.m1480r(), "hide", JSONUtil.createJSONArray("[null,null,null]"));
            } else if (AbsoluteConst.EVENTS_CLOSE.equals(this.f1251e)) {
                C1602c c1602c3 = this.f1248b;
                c1602c3.mo1416a(c1602c3.m1480r(), AbsoluteConst.EVENTS_CLOSE, JSONUtil.createJSONArray("[null,null,null]"));
            }
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.e$d */
    static /* synthetic */ class d {

        /* renamed from: a */
        static final /* synthetic */ int[] f1253a;

        static {
            int[] iArr = new int[e.values().length];
            f1253a = iArr;
            try {
                iArr[e.findWindowByName.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1253a[e.getTopWebview.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1253a[e.prefetchURL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1253a[e.prefetchURLs.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1253a[e.enumWindow.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1253a[e.getWapLaunchWebview.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1253a[e.getLaunchWebview.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1253a[e.getSecondWebview.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1253a[e.currentWebview.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1253a[e.createView.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1253a[e.setcallbackid.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1253a[e.debug.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f1253a[e.defaultHardwareAccelerated.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f1253a[e.startAnimation.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f1253a[e.getDisplayWebview.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f1253a[e.__callNativeModuleSync.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f1253a[e.postMessageToUniNView.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.e$e */
    private enum e {
        findWindowByName,
        enumWindow,
        getLaunchWebview,
        getWapLaunchWebview,
        currentWebview,
        getTopWebview,
        createView,
        setcallbackid,
        debug,
        setLogs,
        isLogs,
        defaultHardwareAccelerated,
        startAnimation,
        getSecondWebview,
        getDisplayWebview,
        updateAppFrameViews,
        prefetchURL,
        prefetchURLs,
        postMessageToUniNView,
        __callNativeModuleSync
    }

    C1604e(AbsMgr absMgr, String str) {
        this.f1238a = null;
        this.f1238a = absMgr;
        this.f1241d = str;
        m1490a();
    }

    /* renamed from: c */
    public static String m1493c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.startsWith("./") ? str.substring(2) : str.startsWith("../") ? str.substring(3) : str.startsWith(".../") ? str.substring(4) : str;
    }

    /* renamed from: b */
    public synchronized String m1495b(IWebview iWebview, String str, JSONArray jSONArray) {
        return m1494a(iWebview, str, jSONArray);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: a */
    public java.lang.String m1494a(io.dcloud.common.DHInterface.IWebview r29, java.lang.String r30, org.json.JSONArray r31) {
        /*
            Method dump skipped, instructions count: 2442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.dcloud.feature.p035ui.C1604e.m1494a(io.dcloud.common.DHInterface.IWebview, java.lang.String, org.json.JSONArray):java.lang.String");
    }

    /* renamed from: b */
    public void m1497b(String str, C1600a c1600a, IFrameView iFrameView) {
        String strValueOf = String.valueOf(iFrameView.hashCode());
        IWebview iWebviewObtainWebView = iFrameView.obtainWebView();
        String strObtainUrl = iWebviewObtainWebView.obtainUrl();
        AdaFrameView adaFrameView = (AdaFrameView) iFrameView;
        JSONObject jSONObject = adaFrameView.obtainFrameOptions() != null ? adaFrameView.obtainFrameOptions().mJsonViewOption : null;
        String strObtainFrameId = iWebviewObtainWebView.obtainFrameId();
        String str2 = !PdrUtil.isEmpty(strObtainFrameId) ? strObtainFrameId : iFrameView.getFrameType() == 2 ? str : strObtainUrl;
        C1602c c1602c = new C1602c(c1600a, strObtainUrl, str2, strValueOf, jSONObject);
        String str3 = str2;
        c1602c.m1418a(iFrameView.getContext(), c1600a, iFrameView.obtainWebView(), strValueOf, jSONObject);
        c1602c.f1173F = iFrameView.getFrameType() != 2 || adaFrameView.obtainMainView().getVisibility() == 0;
        c1602c.f1176I = true;
        adaFrameView.addFrameViewListener(c1602c);
        c1602c.m1451a(iFrameView, str3);
        c1600a.m1408e(c1602c);
        c1600a.m1392a(str, c1602c, 0);
        MessageHandler.sendMessage(new a(c1600a, c1602c), null);
    }

    /* renamed from: b */
    public void m1496b(String str) {
        if (PdrUtil.isEmpty(str)) {
            Iterator it = this.f1239b.values().iterator();
            while (it.hasNext()) {
                ((C1600a) it.next()).m1389a();
            }
            this.f1239b.clear();
            return;
        }
        C1600a c1600a = (C1600a) this.f1239b.get(str);
        if (c1600a != null) {
            Logger.m894d(Logger.MAIN_TAG, "UIWidgetMgr.dispose pAppid=" + str);
            c1600a.m1389a();
        }
        this.f1239b.remove(str);
    }

    /* renamed from: a */
    private void m1492a(String str, C1600a c1600a, IFrameView iFrameView) {
        IWebview iWebviewObtainWebView = iFrameView.obtainWebView();
        String strValueOf = String.valueOf(iWebviewObtainWebView.obtainFrameId());
        String strObtainUrl = iWebviewObtainWebView.obtainUrl();
        String strObtainFrameId = iWebviewObtainWebView.obtainFrameId();
        String str2 = !PdrUtil.isEmpty(strObtainFrameId) ? strObtainFrameId : strObtainUrl;
        C1602c c1602c = new C1602c(c1600a, strObtainUrl, str2, strValueOf, null);
        c1602c.m1418a(iFrameView.getContext(), c1600a, iWebviewObtainWebView, strValueOf, null);
        c1602c.f1173F = false;
        c1602c.f1176I = false;
        c1602c.m1457a(true);
        iFrameView.addFrameViewListener(c1602c);
        c1602c.m1451a(iFrameView, str2);
        c1600a.m1408e(c1602c);
        c1600a.m1392a(str, c1602c, 0);
    }

    /* renamed from: a */
    private C1602c m1488a(C1600a c1600a, IWebview iWebview, JSONArray jSONArray, IApp iApp, String str, boolean z) throws NumberFormatException {
        String string;
        C1602c c1602cM1387a = c1600a.m1387a(iWebview.obtainFrameView());
        String strOptString = jSONArray.optString(0);
        Log.e("UIWidgetMgr", "new -- JSNWindow=" + strOptString);
        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(1);
        String strOptString2 = jSONArray.optString(2);
        JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(4);
        JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(5);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject("{}");
            string = "";
        } else {
            string = JSONUtil.getString(jSONObjectOptJSONObject, "name");
            if (TextUtils.isEmpty(string)) {
                string = JSONUtil.getString(jSONObjectOptJSONObject, "webviewid");
            }
        }
        C1602c c1602cM1487a = m1487a(c1600a, iWebview, iApp, strOptString, string, str, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, jSONArrayOptJSONArray, z);
        if (c1602cM1387a != null) {
            c1602cM1387a.m1461b(c1602cM1487a);
        }
        if (strOptString2 != null) {
            c1602cM1487a.f1155b.put(iWebview.getWebviewANID(), strOptString2);
        }
        AnimOptions animOptions = ((AdaFrameItem) c1602cM1487a.f1201y).getAnimOptions();
        ViewOptions viewOptionsObtainFrameOptions = ((AdaFrameItem) c1602cM1487a.f1201y).obtainFrameOptions();
        c1602cM1487a.f1178K = viewOptionsObtainFrameOptions.hasBackground();
        animOptions.parseTransition(viewOptionsObtainFrameOptions.transition);
        animOptions.parseTransform(viewOptionsObtainFrameOptions.transform);
        return c1602cM1487a;
    }

    /* renamed from: a */
    private C1602c m1487a(C1600a c1600a, IWebview iWebview, IApp iApp, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray, boolean z) throws NumberFormatException {
        String str4;
        String str5;
        C1602c c1602cM1386a;
        String str6;
        String str7;
        char c2;
        C1602c c1602c;
        String strOptString;
        String str8;
        String strConvert2LocalFullPath;
        String str9;
        Logger.m896e("createNWindow pUrl=" + str);
        boolean zOptBoolean = jSONObject.optBoolean("directPage", false);
        int iOptInt = jSONObject.optInt("winType", 0);
        String strConvert2WebviewFullPath = iApp.convert2WebviewFullPath(iOptInt == 0 ? iWebview.obtainFullUrl() : null, str);
        int i = zOptBoolean ? 5 : iOptInt;
        if (z) {
            str5 = strConvert2WebviewFullPath;
            str4 = null;
        } else {
            str4 = strConvert2WebviewFullPath;
            str5 = null;
        }
        iApp.obtainWebviewBaseUrl();
        m1491a(iWebview, iApp, str4);
        String strObtainAppId = iApp.obtainAppId();
        boolean zIsEmpty = PdrUtil.isEmpty(str);
        if (i == 4) {
            c1602cM1386a = c1600a.m1386a(4);
        } else {
            c1602cM1386a = i == 5 ? c1600a.m1386a(5) : null;
        }
        if (c1602cM1386a == null) {
            str7 = strObtainAppId;
            c2 = 0;
            c1602c = new C1602c(c1600a, str4, str2, str3, jSONObject);
            str6 = str2;
        } else {
            str6 = str2;
            str7 = strObtainAppId;
            c2 = 0;
            c1602c = c1602cM1386a;
        }
        c1602c.f1200x = jSONObject2;
        AbsMgr absMgr = this.f1238a;
        IMgr.MgrType mgrType = IMgr.MgrType.WindowMgr;
        Integer numValueOf = Integer.valueOf(i);
        Object[] objArr = new Object[3];
        objArr[c2] = str;
        objArr[1] = jSONObject;
        objArr[2] = str3;
        IFrameView iFrameViewObtainFrameView = iWebview.obtainFrameView();
        Object[] objArr2 = new Object[5];
        objArr2[c2] = numValueOf;
        objArr2[1] = iApp;
        objArr2[2] = objArr;
        objArr2[3] = iFrameViewObtainFrameView;
        objArr2[4] = c1602c;
        IFrameView iFrameView = (IFrameView) absMgr.processEvent(mgrType, 3, objArr2);
        if (z) {
            iFrameView.obtainWebView().setOriginalUrl(str5);
        }
        if (jSONArray != null) {
            c1602c.f1198v = jSONArray;
            c1602c.f1199w = iWebview;
        }
        c1602c.m1451a(iFrameView, str6);
        IWebview iWebviewObtainWebView = c1602c.f1201y.obtainWebView();
        if (jSONObject.has("plusrequire")) {
            iWebviewObtainWebView.setWebviewProperty("plusrequire", jSONObject.optString("plusrequire"));
        }
        if (jSONObject.has("replacewebapi")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("replacewebapi");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("geolocation")) {
                iWebviewObtainWebView.setWebviewProperty("geolocation", jSONObjectOptJSONObject.optString("geolocation"));
            }
        } else if (jSONObject.has("geolocation")) {
            iWebviewObtainWebView.setWebviewProperty("geolocation", jSONObject.optString("geolocation"));
        }
        if (jSONObject.has("injection")) {
            iWebviewObtainWebView.setWebviewProperty("injection", String.valueOf(jSONObject.optBoolean("injection")));
        }
        if (jSONObject.has(IApp.ConfigProperty.CONFIG_OVERRIDE_RESOURCE)) {
            iWebviewObtainWebView.setOverrideResourceRequest(jSONObject.optJSONArray(IApp.ConfigProperty.CONFIG_OVERRIDE_RESOURCE));
        }
        if (jSONObject.has(IApp.ConfigProperty.CONFIG_OVERRIDEURL)) {
            iWebviewObtainWebView.setOverrideUrlLoadingData(jSONObject.optJSONObject(IApp.ConfigProperty.CONFIG_OVERRIDEURL));
        }
        if (BaseInfo.isWap2AppAppid(str7) && (iWebviewObtainWebView.obtainFrameView().getFrameType() == 4 || iWebviewObtainWebView.obtainFrameView().getFrameType() == 5)) {
            if (iWebviewObtainWebView.getWebviewProperty("plusrequire").equals("none")) {
                str9 = null;
            } else {
                str9 = null;
                iWebviewObtainWebView.appendPreloadJsFile(iApp.convert2AbsFullPath(null, "_www/__wap2app.js"));
                iWebviewObtainWebView.appendPreloadJsFile(iApp.convert2AbsFullPath(null, "_www/__wap2appconfig.js"));
            }
            iWebviewObtainWebView.setPreloadJsFile(iApp.convert2AbsFullPath(iWebview.obtainFullUrl(), "_www/server_index_append.js"), true);
            String strConvert2AbsFullPath = iApp.convert2AbsFullPath(str9, "_www/server_index_append.css");
            if (new File(strConvert2AbsFullPath).exists()) {
                iWebviewObtainWebView.setCssFile(strConvert2AbsFullPath, str9);
            } else {
                String strConvert2AbsFullPath2 = iApp.convert2AbsFullPath(str9, "_www/__wap2app.css");
                if (new File(strConvert2AbsFullPath2).exists()) {
                    iWebviewObtainWebView.setCssFile(strConvert2AbsFullPath2, str9);
                }
            }
        }
        if (jSONObject.has("appendCss")) {
            strOptString = jSONObject.optString("appendCss");
        } else {
            strOptString = jSONObject.has("preloadcss") ? jSONObject.optString("preloadcss") : null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            str8 = null;
        } else {
            str8 = null;
            iWebviewObtainWebView.setCssFile(null, strOptString);
        }
        if (jSONObject.has("appendJs")) {
            strConvert2LocalFullPath = iApp.convert2LocalFullPath(str8, jSONObject.optString("appendJs"));
        } else {
            strConvert2LocalFullPath = jSONObject.has("preloadjs") ? iApp.convert2LocalFullPath(str8, jSONObject.optString("preloadjs")) : str8;
        }
        if (!TextUtils.isEmpty(strConvert2LocalFullPath)) {
            iWebviewObtainWebView.appendPreloadJsFile(strConvert2LocalFullPath);
        }
        if (!zIsEmpty) {
            if (i == 6 && jSONObject.has(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS)) {
                c1602c.f1201y.obtainWebView().setLoadURLHeads(str4, JSONUtil.toMap(jSONObject.optJSONObject(IApp.ConfigProperty.CONFIG_ADDITIONAL_HTTPHEADERS)));
            }
            c1602c.f1201y.obtainWebView().loadUrl(str4);
        }
        String str10 = str6;
        c1602c.m1418a(iWebview.getContext(), c1600a, iFrameView.obtainWebView(), str3, jSONObject);
        iFrameView.obtainMainView().setVisibility(4);
        if (DeviceInfo.sDeviceSdkVer >= 11) {
            c1600a.m1396b(iFrameView);
        }
        c1600a.m1408e(c1602c);
        c1602c.m1458a(jSONObject, false);
        Logger.m894d(Logger.VIEW_VISIBLE_TAG, str7 + " createNWindow webview_name=" + str10);
        return c1602c;
    }

    /* renamed from: a */
    private void m1491a(IWebview iWebview, IApp iApp, String str) {
        if (!BaseInfo.isBase(iWebview.getContext()) || TextUtils.isEmpty(str)) {
            return;
        }
        String strObtainUrl = iWebview.obtainUrl();
        if (str.startsWith(DeviceInfo.HTTP_PROTOCOL) || strObtainUrl.startsWith(DeviceInfo.HTTP_PROTOCOL) || str.startsWith(DeviceInfo.HTTPS_PROTOCOL) || strObtainUrl.startsWith(DeviceInfo.HTTPS_PROTOCOL)) {
            return;
        }
        String originalUrl = WebResUtil.getOriginalUrl(strObtainUrl);
        String originalUrl2 = WebResUtil.getOriginalUrl(str);
        Log.i(AbsoluteConst.HBUILDER_TAG, StringUtil.format(AbsoluteConst.OPENLOG, m1493c(WebResUtil.getHBuilderPrintUrl(iApp.convert2RelPath(originalUrl))), m1493c(WebResUtil.getHBuilderPrintUrl(iApp.convert2RelPath(originalUrl2)))));
    }

    /* renamed from: a */
    public static AbstractC1601b m1486a(String str) throws IllegalAccessException, InstantiationException {
        if (PdrUtil.isEmpty(str)) {
            return null;
        }
        try {
            Object objNewInstance = Class.forName((String) f1237e.get(str.toLowerCase(Locale.ENGLISH))).newInstance();
            if (objNewInstance instanceof AbstractC1601b) {
                return (AbstractC1601b) objNewInstance;
            }
            return null;
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return null;
        } catch (InstantiationException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private void m1490a() {
        f1237e = (HashMap) this.f1238a.processEvent(IMgr.MgrType.FeatureMgr, 4, this.f1241d);
    }

    /* renamed from: a */
    private ValueAnimator m1489a(View view, int i, int i2, String str, IWebview iWebview, String str2, C1602c c1602c) {
        ValueAnimator valueAnimatorOfFloat;
        if (view.getLayoutParams() instanceof AbsoluteLayout.LayoutParams) {
            valueAnimatorOfFloat = ValueAnimator.ofInt(i, i2);
        } else {
            valueAnimatorOfFloat = view.getLayoutParams() instanceof FrameLayout.LayoutParams ? ValueAnimator.ofFloat(i, i2) : null;
        }
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new b(view));
        valueAnimatorOfFloat.addListener(new c(view, c1602c, iWebview, str2, str));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m1484a(View view) {
        if (view == null) {
            return 0;
        }
        if (!(view.getLayoutParams() instanceof AbsoluteLayout.LayoutParams) && !(view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return 0;
        }
        float x = ViewHelper.getX(view);
        return (int) x;
    }
}
