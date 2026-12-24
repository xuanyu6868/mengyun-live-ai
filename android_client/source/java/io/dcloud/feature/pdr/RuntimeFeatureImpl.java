package io.dcloud.feature.pdr;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.alibaba.android.bindingx.core.internal.BindingXConstants;
import com.alibaba.fastjson.JSON;
import com.facebook.common.util.UriUtil;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.PandoraEntry;
import io.dcloud.PdrR;
import io.dcloud.WebAppActivity;
import io.dcloud.WebviewActivity;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.DHInterface.message.ActionBus;
import io.dcloud.common.DHInterface.message.action.BadgeSyncAction;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.constant.StringConst;
import io.dcloud.common.p032ui.Info.AndroidPrivacyResponse;
import io.dcloud.common.p032ui.PrivacyManager;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.CustomPath;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.LoadAppUtils;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.p038p.h4$$ExternalSyntheticApiModelOutline0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class RuntimeFeatureImpl implements IFeature, MessageHandler.IMessages {

    /* renamed from: a */
    final String f1092a = PandoraEntry.class.getName();

    /* renamed from: b */
    AbsMgr f1093b = null;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.RuntimeFeatureImpl$a */
    class C1593a extends Thread {

        /* renamed from: a */
        final /* synthetic */ String[] f1094a;

        /* renamed from: b */
        final /* synthetic */ String f1095b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1096c;

        C1593a(String[] strArr, String str, IWebview iWebview) {
            this.f1094a = strArr;
            this.f1095b = str;
            this.f1096c = iWebview;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String[] strArr = this.f1094a;
            String str = strArr[1];
            Object[] objArr = (Object[]) RuntimeFeatureImpl.this.f1093b.processEvent(IMgr.MgrType.AppMgr, 4, new Object[]{this.f1095b, !PdrUtil.isEmpty(strArr[2]) ? JSONUtil.createJSONObject(this.f1094a[2]) : null, this.f1096c});
            boolean zBooleanValue = Boolean.valueOf(String.valueOf(objArr[0])).booleanValue();
            String strValueOf = String.valueOf(objArr[1]);
            if (zBooleanValue) {
                Deprecated_JSUtil.execCallback(this.f1096c, str, strValueOf, JSUtil.ERROR, true, false);
            } else {
                Deprecated_JSUtil.execCallback(this.f1096c, str, strValueOf, JSUtil.f931OK, true, false);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.RuntimeFeatureImpl$b */
    class C1594b implements PrivacyManager.InterfaceC1407b {

        /* renamed from: a */
        final /* synthetic */ IWebview f1098a;

        /* renamed from: b */
        final /* synthetic */ String f1099b;

        /* renamed from: c */
        final /* synthetic */ WebAppActivity f1100c;

        C1594b(IWebview iWebview, String str, WebAppActivity webAppActivity) {
            this.f1098a = iWebview;
            this.f1099b = str;
            this.f1100c = webAppActivity;
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo880a(String str) {
            JSUtil.execCallback(this.f1098a, this.f1099b, new JSONObject(), JSUtil.ERROR, false);
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: b */
        public void mo881b(AndroidPrivacyResponse androidPrivacyResponse) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", 2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            JSUtil.execCallback(this.f1098a, this.f1099b, jSONObject, JSUtil.f931OK, false);
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.feature.pdr.RuntimeFeatureImpl$b$a */
        class a implements PrivacyManager.InterfaceC1407b {
            a() {
            }

            @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
            /* renamed from: a */
            public void mo880a(String str) {
                JSONObject jSONObject = new JSONObject();
                C1594b c1594b = C1594b.this;
                JSUtil.execCallback(c1594b.f1098a, c1594b.f1099b, jSONObject, JSUtil.ERROR, false);
            }

            @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
            /* renamed from: b */
            public void mo881b(AndroidPrivacyResponse androidPrivacyResponse) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 2);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                C1594b c1594b = C1594b.this;
                JSUtil.execCallback(c1594b.f1098a, c1594b.f1099b, jSONObject, JSUtil.f931OK, false);
            }

            @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
            /* renamed from: a */
            public void mo878a() throws JSONException {
                C1594b.this.f1100c.onPrivacySureAction();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 1);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                C1594b c1594b = C1594b.this;
                JSUtil.execCallback(c1594b.f1098a, c1594b.f1099b, jSONObject, JSUtil.f931OK, false);
            }

            @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
            /* renamed from: a */
            public void mo879a(AndroidPrivacyResponse androidPrivacyResponse) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", -1);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                C1594b c1594b = C1594b.this;
                JSUtil.execCallback(c1594b.f1098a, c1594b.f1099b, jSONObject, JSUtil.f931OK, false);
            }
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo878a() throws JSONException {
            this.f1100c.onPrivacySureAction();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", 1);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            JSUtil.execCallback(this.f1098a, this.f1099b, jSONObject, JSUtil.f931OK, false);
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo879a(AndroidPrivacyResponse androidPrivacyResponse) throws JSONException {
            if (TextUtils.isEmpty(androidPrivacyResponse.second.message)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", -1);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                JSUtil.execCallback(this.f1098a, this.f1099b, jSONObject, JSUtil.f931OK, false);
                return;
            }
            PrivacyManager.getInstance().showPrivacyDialog(this.f1100c, new a(), true, true);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.RuntimeFeatureImpl$c */
    class C1595c implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ IWebview f1103a;

        /* renamed from: b */
        final /* synthetic */ String f1104b;

        C1595c(IWebview iWebview, String str) {
            this.f1103a = iWebview;
            this.f1104b = str;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            if (i == 1) {
                return null;
            }
            Deprecated_JSUtil.excCallbackError(this.f1103a, this.f1104b, String.valueOf(obj), true);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.RuntimeFeatureImpl$d */
    class C1596d implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ IWebview f1106a;

        /* renamed from: b */
        final /* synthetic */ String f1107b;

        C1596d(IWebview iWebview, String str) {
            this.f1106a = iWebview;
            this.f1107b = str;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            if (i == 1) {
                Deprecated_JSUtil.execCallback(this.f1106a, this.f1107b, "{}", JSUtil.f931OK, true, false);
                return null;
            }
            Deprecated_JSUtil.excCallbackError(this.f1106a, this.f1107b, String.valueOf(obj), true);
            return null;
        }
    }

    /* renamed from: a */
    private void m1365a(IWebview iWebview, String str, String str2) throws Throwable {
        String strValueOf = (TextUtils.isEmpty(str) || str.equals(WXInstanceApm.VALUE_ERROR_CODE_DEFAULT)) ? "" : String.valueOf(Math.max(0, Integer.valueOf(str).intValue()));
        try {
            String str3 = Build.MANUFACTURER;
            if (str3.equalsIgnoreCase("Xiaomi")) {
                m1368b(iWebview, strValueOf, str2);
                return;
            }
            if (str3.equalsIgnoreCase("samsung")) {
                m1370c(iWebview, strValueOf);
                return;
            }
            Locale locale = Locale.ENGLISH;
            if (str3.toLowerCase(locale).contains("sony")) {
                m1371d(iWebview, strValueOf);
                return;
            }
            if (str3.toLowerCase(locale).contains("huawei")) {
                m1372e(iWebview, strValueOf);
                return;
            }
            if (str3.toLowerCase(locale).contains("vivo")) {
                m1374g(iWebview, strValueOf);
            } else if (str3.toLowerCase(locale).contains("oppo")) {
                m1373f(iWebview, strValueOf);
            } else if (str3.toLowerCase(locale).contains("honor")) {
                m1367b(iWebview, strValueOf);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m1368b(IWebview iWebview, String str, String str2) throws Throwable {
        JSONObject jSONObject;
        Notification.Builder builder;
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        NotificationManager notificationManager = (NotificationManager) iWebview.getContext().getSystemService("notification");
        boolean z = false;
        Notification notificationBuild = null;
        try {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    m1363a(iWebview.getContext());
                    h4$$ExternalSyntheticApiModelOutline0.m$2();
                    builder = h4$$ExternalSyntheticApiModelOutline0.m2088m(iWebview.getContext(), "LOCAL_BADGE_NUM");
                } else {
                    builder = new Notification.Builder(iWebview.getContext());
                }
                builder.setContentText(PdrUtil.isEmpty(jSONObject.optString(UriUtil.LOCAL_CONTENT_SCHEME)) ? StringUtil.format(iWebview.getContext().getString(C1271R.string.dcloud_common_msg_unread_prompt), str) : jSONObject.optString(UriUtil.LOCAL_CONTENT_SCHEME));
                builder.setAutoCancel(true);
                int i = PdrR.getInt(iWebview.getContext(), "drawable", "push");
                if (i <= 0) {
                    builder.setSmallIcon(iWebview.getContext().getApplicationInfo().icon);
                } else {
                    builder.setSmallIcon(i);
                }
                builder.setDefaults(4);
                String packageName = iWebview.getActivity().getPackageName();
                PackageManager packageManager = iWebview.getActivity().getPackageManager();
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                builder.setContentTitle(PdrUtil.isEmpty(jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE)) ? AndroidResources.mApplicationInfo.applicationInfo.loadLabel(packageManager) : jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE));
                builder.setContentIntent(PendingIntent.getActivity(iWebview.getActivity(), 10019, launchIntentForPackage, 1073741824));
                builder.setAutoCancel(true);
                notificationBuild = builder.build();
                notificationBuild.flags = 16;
                Object obj = notificationBuild.getClass().getDeclaredField("extraNotification").get(notificationBuild);
                obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(Integer.parseInt(str)));
                notificationManager.notify(101010, notificationBuild);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    Intent intent = new Intent("android.intent.action.APPLICATION_MESSAGE_UPDATE");
                    intent.putExtra("android.intent.extra.update_application_component_name", this.f1092a);
                    intent.putExtra("android.intent.extra.update_application_message_text", str);
                    iWebview.getContext().sendBroadcast(intent);
                } catch (Throwable th) {
                    th = th;
                    if (notificationBuild != null) {
                        notificationManager.notify(101010, notificationBuild);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            z = true;
            if (notificationBuild != null && z) {
                notificationManager.notify(101010, notificationBuild);
            }
            throw th;
        }
    }

    /* renamed from: c */
    private void m1370c(IWebview iWebview, String str) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", Integer.parseInt(str));
        intent.putExtra("badge_count_package_name", iWebview.getContext().getPackageName());
        intent.putExtra("badge_count_class_name", this.f1092a);
        iWebview.getContext().sendBroadcast(intent);
    }

    /* renamed from: d */
    private void m1371d(IWebview iWebview, String str) {
        if (iWebview.getContext().getPackageManager().resolveContentProvider("com.sonymobile.home.resourceprovider", 0) == null) {
            Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
            intent.putExtra("badge_count", str);
            intent.putExtra("badge_count_package_name", iWebview.getContext().getPackageName());
            intent.putExtra("badge_count_class_name", this.f1092a);
            iWebview.getActivity().sendBroadcast(intent);
            return;
        }
        boolean z = Integer.parseInt(str) != 0;
        Intent intent2 = new Intent();
        intent2.setAction("com.sonyericsson.home.action.UPDATE_BADGE");
        intent2.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", z);
        intent2.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", this.f1092a);
        intent2.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", str);
        intent2.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", iWebview.getContext().getPackageName());
        iWebview.getContext().sendBroadcast(intent2);
    }

    /* renamed from: e */
    private void m1372e(IWebview iWebview, String str) {
        int i = !str.equals("") ? Integer.parseInt(str) : 0;
        int i2 = i >= 0 ? i : 0;
        Bundle bundle = new Bundle();
        bundle.putString("package", iWebview.getContext().getPackageName());
        bundle.putString("class", iWebview.getContext().getPackageManager().getLaunchIntentForPackage(iWebview.getContext().getPackageName()).getComponent().getClassName());
        bundle.putInt("badgenumber", i2);
        iWebview.getContext().getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
        ActionBus.getInstance().sendToBus(BadgeSyncAction.obtain(BadgeSyncAction.ENUM_ACTION_TYPE.SYNC_NUM).setSyncNum(i2));
    }

    /* renamed from: f */
    private void m1373f(IWebview iWebview, String str) throws NumberFormatException {
        int i = Integer.parseInt(str);
        if (i == 0) {
            i = -1;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i);
        iWebview.getContext().getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
    }

    /* renamed from: g */
    private void m1374g(IWebview iWebview, String str) {
        try {
            Intent intent = new Intent("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent.putExtra("packageName", iWebview.getContext().getPackageName());
            intent.putExtra("className", iWebview.getContext().getPackageManager().getLaunchIntentForPackage(iWebview.getContext().getPackageName()).getComponent().getClassName());
            intent.putExtra("notificationNum", Integer.parseInt(str));
            iWebview.getContext().sendBroadcast(intent);
        } catch (Exception unused) {
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015b  */
    @Override // io.dcloud.common.DHInterface.IFeature
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String execute(IWebview iWebview, String str, String[] strArr) throws JSONException, IOException {
        boolean z;
        String strSubstring;
        String str2;
        String str3;
        Object objValueOf;
        str.getClass();
        str.hashCode();
        z = false;
        switch (str) {
            case "getDCloudId":
                String bundleData = C1370SP.getBundleData(iWebview.getContext(), "pdr", C1370SP.STARTUP_DEVICE_ID);
                if (!PdrUtil.isEmpty(bundleData)) {
                    break;
                } else {
                    break;
                }
            case "isApplicationExist":
                String str4 = strArr[0];
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str4);
                        if (!jSONObject.has("pname")) {
                            break;
                        } else {
                            String string = jSONObject.getString("pname");
                            if (!TextUtils.isEmpty(string)) {
                                if (LoadAppUtils.isAppLoad(iWebview.getContext(), string)) {
                                }
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return AbsoluteConst.FALSE;
                    }
                }
                break;
            case "isCustomLaunchPath":
                if (iWebview.obtainFrameView().obtainApp().checkIsCustomPath()) {
                }
                break;
            case "processDirectPage":
                String directPage = iWebview.obtainApp().getDirectPage();
                iWebview.obtainApp().setDirectPage(null);
                if (TextUtils.isEmpty(directPage)) {
                    directPage = "";
                }
                break;
            case "isStreamValid":
                if (!BaseInfo.existsStreamEnv() || !BaseInfo.existsLibso()) {
                }
                break;
            case "isAgreePrivacy":
                String bundleData2 = C1370SP.getBundleData(iWebview.getContext(), "pdr", "scok");
                String metaValue = AndroidResources.getMetaValue("DCLOUD_PRIVACY_PROMPT");
                if (PdrUtil.isEmpty(metaValue) ? PdrUtil.isEmpty(bundleData2) || bundleData2.equals("1") : !metaValue.equalsIgnoreCase("template") ? !metaValue.equalsIgnoreCase("custom") ? PdrUtil.isEmpty(bundleData2) || bundleData2.equals("1") : !PdrUtil.isEmpty(bundleData2) && bundleData2.equals("1") : !PdrUtil.isEmpty(bundleData2) && bundleData2.equals("1")) {
                    z = true;
                }
                break;
            case "downloadBlob":
                try {
                    strSubstring = strArr[0];
                    try {
                        str2 = strArr[2];
                    } catch (Exception unused) {
                        str2 = null;
                    }
                    try {
                        str3 = str2;
                        objValueOf = strArr[1];
                    } catch (Exception unused2) {
                        str3 = str2;
                        objValueOf = null;
                        if (PdrUtil.isEmpty(strSubstring)) {
                        }
                        return null;
                    }
                } catch (Exception unused3) {
                    strSubstring = null;
                    str2 = null;
                }
                if (PdrUtil.isEmpty(strSubstring)) {
                    try {
                        strSubstring = strSubstring.substring(strSubstring.indexOf(",") + 1);
                    } catch (Exception unused4) {
                    }
                    String str5 = DeviceInfo.sDeviceRootDir + "/Download/";
                    StringBuilder sb = new StringBuilder();
                    sb.append(str5);
                    if (PdrUtil.isEmpty(objValueOf)) {
                        objValueOf = Long.valueOf(System.currentTimeMillis());
                    }
                    sb.append(objValueOf);
                    File file = new File(sb.toString());
                    byte[] bArrDecode = Base64.decode(strSubstring, 0);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
                        fileOutputStream.write(bArrDecode);
                        fileOutputStream.flush();
                        Deprecated_JSUtil.execCallback(iWebview, str3, "{'code':0,'message':'" + file.getPath() + "'}", JSUtil.ERROR, true, false);
                    } catch (Exception e2) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("code", -1);
                            jSONObject2.put("message", e2.toString());
                        } catch (JSONException unused5) {
                        }
                        JSUtil.execCallback(iWebview, str3, jSONObject2, JSUtil.ERROR, false);
                        return null;
                    }
                } else {
                    Deprecated_JSUtil.execCallback(iWebview, str3, DOMException.toJSON(-1, "blob error"), JSUtil.ERROR, true, false);
                }
            case "disagreePrivacy":
                C1370SP.setBundleData(iWebview.getContext(), "pdr", "scok", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
                break;
            case "agreePrivacy":
                C1370SP.setBundleData(iWebview.getContext(), "pdr", "scok", "1");
                break;
            default:
                MessageHandler.sendMessage(this, new Object[]{iWebview, str, strArr});
                break;
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1093b = absMgr;
    }

    /* renamed from: a */
    private void m1364a(IWebview iWebview, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent intent = new Intent();
            intent.setClass(iWebview.getActivity(), WebviewActivity.class);
            intent.putExtra("url", str);
            intent.setData(Uri.parse(str));
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(268435456);
            iWebview.getContext().startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m1366a(String str, IApp iApp) throws JSONException {
        if (TextUtils.isEmpty(str) || !BaseInfo.ISAMU) {
            return;
        }
        int length = str.length();
        String str2 = StringConst.POINT_APP_EN;
        if ((length - str.indexOf(str2)) - str2.length() == 0 || (length - str.indexOf(".wgt")) - 4 == 0 || (length - str.indexOf(".wgtu")) - 5 == 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "install");
                jSONObject.put("file", str);
                jSONObject.put("appid", iApp.obtainOriginalAppId());
                jSONObject.put("version", iApp.obtainAppVersionName());
                Log.i(AbsoluteConst.HBUILDER_TAG, jSONObject.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m1363a(Context context) {
        if (Build.VERSION.SDK_INT < 26 || !Build.MANUFACTURER.equalsIgnoreCase("Xiaomi")) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannelGroup(h4$$ExternalSyntheticApiModelOutline0.m2090m("LOCAL_BADGE_SETTING", "badge"));
        h4$$ExternalSyntheticApiModelOutline0.m3730m$1();
        NotificationChannel notificationChannelM2089m = h4$$ExternalSyntheticApiModelOutline0.m2089m("LOCAL_BADGE_NUM", context.getString(C1271R.string.dcloud_nf_desktop_icon_corner), 3);
        notificationChannelM2089m.enableLights(true);
        notificationChannelM2089m.setShowBadge(true);
        notificationManager.createNotificationChannel(notificationChannelM2089m);
    }

    /* renamed from: b */
    private void m1367b(IWebview iWebview, String str) {
        int i = !str.equals("") ? Integer.parseInt(str) : 0;
        int i2 = i >= 0 ? i : 0;
        Bundle bundle = new Bundle();
        bundle.putString("package", iWebview.getContext().getPackageName());
        bundle.putString("class", iWebview.getContext().getPackageManager().getLaunchIntentForPackage(iWebview.getContext().getPackageName()).getComponent().getClassName());
        bundle.putInt("badgenumber", i2);
        iWebview.getContext().getContentResolver().call(Uri.parse("content://com.hihonor.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
        ActionBus.getInstance().sendToBus(BadgeSyncAction.obtain(BadgeSyncAction.ENUM_ACTION_TYPE.SYNC_NUM).setSyncNum(i2));
    }

    /* renamed from: b */
    private void m1369b(String str, IApp iApp) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "openurl");
            jSONObject.put("url", str);
            jSONObject.put("appid", iApp.obtainOriginalAppId());
            jSONObject.put("version", iApp.obtainAppVersionName());
            Log.i(AbsoluteConst.HBUILDER_TAG, jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
    public void execute(Object obj) throws Throwable {
        char c;
        String strOptString;
        String str;
        String strOptString2;
        JSONObject jSONObject;
        Object[] objArr = (Object[]) obj;
        IWebview iWebview = (IWebview) objArr[0];
        String strValueOf = String.valueOf(objArr[1]);
        String[] strArr = (String[]) objArr[2];
        IApp iAppObtainApp = iWebview.obtainFrameView().obtainApp();
        strValueOf.hashCode();
        char c2 = 65535;
        switch (strValueOf.hashCode()) {
            case -1263204667:
                if (strValueOf.equals("openURL")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1263202134:
                if (strValueOf.equals("openWeb")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1150858339:
                if (strValueOf.equals("launchApplication")) {
                    c2 = 2;
                    break;
                }
                break;
            case -944934523:
                if (strValueOf.equals("openDocument")) {
                    c2 = 3;
                    break;
                }
                break;
            case -505062682:
                if (strValueOf.equals("openFile")) {
                    c2 = 4;
                    break;
                }
                break;
            case 3482191:
                if (strValueOf.equals("quit")) {
                    c2 = 5;
                    break;
                }
                break;
            case 545494794:
                if (strValueOf.equals("setBadgeNumber")) {
                    c2 = 6;
                    break;
                }
                break;
            case 1084758859:
                if (strValueOf.equals("getProperty")) {
                    c2 = 7;
                    break;
                }
                break;
            case 1097506319:
                if (strValueOf.equals("restart")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 1247092467:
                if (strValueOf.equals("showPrivacyDialog")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1957569947:
                if (strValueOf.equals("install")) {
                    c2 = '\n';
                    break;
                }
                break;
        }
        String string = null;
        switch (c2) {
            case 0:
                try {
                    String str2 = strArr[0];
                    if (!PdrUtil.isDeviceRootDir(str2) && !PdrUtil.isNetPath(str2) && !str2.startsWith(DeviceInfo.FILE_PROTOCOL) && !iAppObtainApp.checkSchemeWhite(str2)) {
                        break;
                    } else {
                        m1369b(strArr[0], iAppObtainApp);
                        PlatformUtil.openURL(iWebview.getActivity(), strArr[0], String.valueOf(PdrUtil.getObject(strArr, 2)));
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Deprecated_JSUtil.excCallbackError(iWebview, strArr[1], e.getMessage());
                    return;
                }
                break;
            case 1:
                m1364a(iWebview, strArr[0]);
                break;
            case 2:
                try {
                    JSONObject jSONObject2 = new JSONObject(strArr[0]);
                    JSONArray jSONArrayNames = jSONObject2.names();
                    HashMap map = new HashMap();
                    String string2 = null;
                    boolean z = true;
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        String string3 = jSONArrayNames.getString(i);
                        if (string3.equals("pname")) {
                            string = jSONObject2.getString(string3);
                        } else if (string3.equals("action")) {
                            string2 = jSONObject2.getString(string3);
                        } else if (string3.equals("extra")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject(string3);
                            Iterator<String> itKeys = jSONObject3.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                c = 1;
                                try {
                                    map.put(next, jSONObject3.get(next));
                                } catch (Exception e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    Deprecated_JSUtil.execCallback(iWebview, strArr[c], DOMException.toJSON(-99, e.getMessage()), JSUtil.f931OK, true, false);
                                    return;
                                }
                            }
                        } else {
                            if (string3.equals("newTask")) {
                                z = jSONObject2.getBoolean("newTask");
                            }
                        }
                    }
                    c = 1;
                    PlatformUtil.launchApplication(iWebview.getActivity(), string, string2, map, z);
                    break;
                } catch (Exception e3) {
                    e = e3;
                    c = 1;
                }
            case 3:
                String strCheckPrivateDirAndCopy2Temp = iAppObtainApp.checkPrivateDirAndCopy2Temp(strArr[0]);
                String str3 = strArr[2];
                try {
                    JSONObject jSONObject4 = new JSONObject(strArr[1]);
                    strOptString = jSONObject4.optString("pname");
                    try {
                        String lowerCase = jSONObject4.optString("fileType").toLowerCase(Locale.ENGLISH);
                        switch (lowerCase.hashCode()) {
                            case 99640:
                                if (lowerCase.equals(CustomPath.CUSTOM_PATH_DOC)) {
                                    str = "application/msword";
                                    string = str;
                                    break;
                                }
                                break;
                            case 110834:
                                if (lowerCase.equals("pdf")) {
                                    str = "application/pdf";
                                    string = str;
                                    break;
                                }
                                break;
                            case 111220:
                                if (lowerCase.equals("ppt")) {
                                    str = "application/vnd.ms-powerpoint";
                                    string = str;
                                    break;
                                }
                                break;
                            case 118783:
                                if (lowerCase.equals("xls")) {
                                    str = "application/vnd.ms-excel";
                                    string = str;
                                    break;
                                }
                                break;
                            case 3088960:
                                if (lowerCase.equals("docx")) {
                                    str = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
                                    string = str;
                                    break;
                                }
                                break;
                            case 3447940:
                                if (lowerCase.equals("pptx")) {
                                    str = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
                                    string = str;
                                    break;
                                }
                                break;
                            case 3682393:
                                if (lowerCase.equals("xlsx")) {
                                    str = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                                    string = str;
                                    break;
                                }
                                break;
                        }
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    strOptString = null;
                }
                String strConvert2AbsFullPath = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strCheckPrivateDirAndCopy2Temp);
                if (!new File(strConvert2AbsFullPath).isFile()) {
                    Deprecated_JSUtil.execCallback(iWebview, str3, DOMException.toJSON(-4, DOMException.MSG_FILE_NOT_EXIST), JSUtil.ERROR, true, false);
                    break;
                } else {
                    PlatformUtil.openFileBySystem(iAppObtainApp.getActivity(), strConvert2AbsFullPath, strOptString, string, new C1596d(iWebview, str3));
                    break;
                }
            case 4:
                String strCheckPrivateDirAndCopy2Temp2 = iAppObtainApp.checkPrivateDirAndCopy2Temp(strArr[0]);
                String str4 = strArr[2];
                try {
                    strOptString2 = new JSONObject(strArr[1]).optString("pname");
                } catch (Exception e4) {
                    e4.printStackTrace();
                    strOptString2 = null;
                }
                String strConvert2AbsFullPath2 = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strCheckPrivateDirAndCopy2Temp2);
                if (!new File(strConvert2AbsFullPath2).isFile()) {
                    Deprecated_JSUtil.execCallback(iWebview, str4, DOMException.toJSON(-4, DOMException.MSG_FILE_NOT_EXIST), JSUtil.ERROR, true, false);
                    break;
                } else {
                    PlatformUtil.openFileBySystem(iAppObtainApp.getActivity(), strConvert2AbsFullPath2, strOptString2, null, new C1595c(iWebview, str4));
                    break;
                }
            case 5:
                this.f1093b.processEvent(IMgr.MgrType.WindowMgr, 20, iAppObtainApp);
                break;
            case 6:
                m1365a(iWebview, strArr[0], (strArr.length <= 1 || PdrUtil.isEmpty(strArr[1])) ? "{}" : strArr[1]);
                break;
            case 7:
                String strObtainAppId = strArr[0];
                if (PdrUtil.isEmpty(strObtainAppId)) {
                    strObtainAppId = iWebview.obtainFrameView().obtainApp().obtainAppId();
                }
                String str5 = strArr[1];
                String strValueOf2 = String.valueOf(this.f1093b.processEvent(IMgr.MgrType.AppMgr, 5, strObtainAppId));
                if (PdrUtil.isEmpty(strValueOf2)) {
                    Deprecated_JSUtil.excCallbackError(iWebview, str5, null);
                    break;
                } else {
                    Deprecated_JSUtil.excCallbackSuccess(iWebview, str5, strValueOf2, true);
                    break;
                }
            case '\b':
                String strObtainAppId2 = iAppObtainApp.obtainAppId();
                iAppObtainApp.clearRuntimeArgs();
                this.f1093b.processEvent(IMgr.MgrType.AppMgr, 3, strObtainAppId2);
                break;
            case '\t':
                String str6 = strArr[0];
                try {
                    jSONObject = new JSONObject(strArr[1]);
                } catch (JSONException e5) {
                    e5.printStackTrace();
                    jSONObject = null;
                }
                PrivacyManager.getInstance().resetPrivacyLocalConfig(iWebview.getContext());
                if (jSONObject == null || jSONObject.optJSONObject(BindingXConstants.KEY_CONFIG) == null) {
                    PrivacyManager.getInstance().reInit(iWebview.getContext(), null);
                } else {
                    PrivacyManager.getInstance().reInit(iWebview.getContext(), JSON.parseObject(jSONObject.toString()));
                }
                WebAppActivity webAppActivity = (WebAppActivity) iWebview.getContext();
                PrivacyManager.getInstance().showPrivacyDialog(webAppActivity, new C1594b(iWebview, str6, webAppActivity), false, true);
                break;
            case '\n':
                AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Runtime-install");
                String strConvert2AbsFullPath3 = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strArr[0]);
                m1366a(strConvert2AbsFullPath3, iAppObtainApp);
                new C1593a(strArr, strConvert2AbsFullPath3, iWebview).start();
                break;
        }
    }
}
