package io.dcloud.feature.device;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.net.Uri;
import android.os.PowerManager;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.hjq.permissions.Permission;
import com.taobao.weex.WXEnvironment;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.NetworkTypeUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.TelephonyUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.p038p.C1822g3;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class DeviceFeatureImpl implements IFeature, ISysEventListener {

    /* renamed from: e */
    static int f939e = 255;

    /* renamed from: c */
    private Context f942c;

    /* renamed from: a */
    private PowerManager.WakeLock f940a = null;

    /* renamed from: b */
    private boolean f941b = false;

    /* renamed from: d */
    int f943d = -1;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.device.DeviceFeatureImpl$a */
    class C1487a extends PermissionUtil.StreamPermissionRequest {

        /* renamed from: a */
        final /* synthetic */ IWebview f944a;

        /* renamed from: b */
        final /* synthetic */ String[] f945b;

        /* renamed from: c */
        final /* synthetic */ boolean f946c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1487a(IApp iApp, IWebview iWebview, String[] strArr, boolean z) {
            super(iApp);
            this.f944a = iWebview;
            this.f945b = strArr;
            this.f946c = z;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            DeviceFeatureImpl.this.m1250a(this.f944a, this.f945b[0], this.f946c);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.device.DeviceFeatureImpl$b */
    class C1488b extends PermissionUtil.Request {

        /* renamed from: a */
        final /* synthetic */ IWebview f948a;

        /* renamed from: b */
        final /* synthetic */ String f949b;

        C1488b(IWebview iWebview, String str) {
            this.f948a = iWebview;
            this.f949b = str;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            Deprecated_JSUtil.execCallback(this.f948a, this.f949b, "{'imei':'','imsi':[],'uuid':'" + TelephonyUtil.getIMEI(this.f948a.getContext(), false) + "'}", JSUtil.ERROR, true, false);
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            DeviceInfo.updateIMEI();
            DeviceInfo.getUpdateIMSI();
            Deprecated_JSUtil.execCallback(this.f948a, this.f949b, StringUtil.format("{'imei':'%s','imsi':['%s'],'uuid':'%s'}", DeviceInfo.sIMEI, DeviceInfo.sIMSI, TelephonyUtil.getIMEI(this.f948a.getContext(), false)), JSUtil.f931OK, true, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.device.DeviceFeatureImpl$c */
    class C1489c implements C1822g3.b {

        /* renamed from: a */
        final /* synthetic */ IWebview f951a;

        /* renamed from: b */
        final /* synthetic */ String f952b;

        /* renamed from: c */
        final /* synthetic */ String f953c;

        C1489c(IWebview iWebview, String str, String str2) {
            this.f951a = iWebview;
            this.f952b = str;
            this.f953c = str2;
        }

        @Override // io.dcloud.p038p.C1822g3.b
        /* renamed from: a */
        public void mo882a(String str, boolean z) {
            if (z) {
                DeviceFeatureImpl.this.m1246a(this.f951a, this.f952b, this.f953c, str);
            } else {
                Deprecated_JSUtil.execCallback(this.f951a, this.f953c, DOMException.toJSON(401, "not support"), JSUtil.ERROR, true, false);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.device.DeviceFeatureImpl$d */
    class RunnableC1490d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IWebview f955a;

        /* renamed from: b */
        final /* synthetic */ float f956b;

        RunnableC1490d(IWebview iWebview, float f) {
            this.f955a = iWebview;
            this.f956b = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceFeatureImpl.this.m1245a(this.f955a, this.f956b);
        }
    }

    static {
        try {
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("config_screenBrightnessSettingMaximum", "integer", WXEnvironment.f331OS);
            if (identifier != 0) {
                f939e = system.getInteger(identifier);
            }
        } catch (Exception unused) {
            f939e = 255;
        }
    }

    /* renamed from: b */
    private void m1249b(IWebview iWebview, float f) {
        iWebview.obtainWindowView().post(new RunnableC1490d(iWebview, f));
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) throws IllegalAccessException, InterruptedException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i;
        int i2;
        long j;
        str.getClass();
        str.hashCode();
        i = 1;
        switch (str) {
            case "setWakelock":
                if (PdrUtil.parseBoolean(strArr[0], false, false)) {
                    this.f940a.acquire();
                } else {
                    this.f940a.release();
                }
                return null;
            case "d.resolutionWidth":
                return Deprecated_JSUtil.wrapJsVar(String.valueOf(iWebview.obtainApp().getInt(0) / iWebview.getScale()), false);
            case "getDCloudID":
            case "getDeviceId":
                AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Device-" + str);
                return JSUtil.wrapJsVar(AppRuntime.getDCloudDeviceID(iWebview.getContext()));
            case "s.resolutionHeight":
                return Deprecated_JSUtil.wrapJsVar(String.valueOf(iWebview.obtainApp().getInt(2) / iWebview.getScale()), false);
            case "getCurrentAPN":
                String currentAPN = DeviceInfo.getCurrentAPN();
                if (TextUtils.isEmpty(currentAPN)) {
                    return null;
                }
                try {
                    return JSUtil.wrapJsVar(new JSONObject("{name:" + currentAPN + Operators.BLOCK_END_STR));
                } catch (JSONException e) {
                    e.printStackTrace();
                    return null;
                }
            case "isWakelock":
                return Deprecated_JSUtil.wrapJsVar(String.valueOf(this.f940a.isHeld()), false);
            case "getAAID":
            case "getOAID":
            case "getVAID":
                AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Device-" + str);
                String str2 = strArr[0];
                if (!SDK.isUniMPSDK() || TextUtils.isEmpty(SDK.customOAID)) {
                    String str3 = DeviceInfo.oaids;
                    if (str3 == null || str3.equalsIgnoreCase(Operators.f340OR)) {
                        try {
                            Method declaredMethod = Class.forName("com.bun.miitmdid.core.JLibrary").getDeclaredMethod("InitEntry", Context.class);
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(true);
                                declaredMethod.invoke(null, iWebview.getContext());
                            }
                        } catch (Exception unused) {
                        }
                        if (!new C1822g3(new C1489c(iWebview, str, str2)).m2028b(iWebview.getActivity())) {
                            Deprecated_JSUtil.execCallback(iWebview, str2, DOMException.toJSON(401, "not support"), JSUtil.ERROR, true, false);
                        }
                    } else {
                        m1246a(iWebview, str, str2, DeviceInfo.oaids);
                    }
                } else {
                    Deprecated_JSUtil.execCallback(iWebview, str2, DOMException.toJSON(401, "not support"), JSUtil.ERROR, true, false);
                }
                return null;
            case "getInfo":
                String str4 = strArr[0];
                AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Device-" + str);
                PermissionUtil.usePermission(iWebview.getActivity(), IFeature.F_DEVICE, Permission.READ_PHONE_STATE, 2, new C1488b(iWebview, str4));
                return null;
            case "getCurrentSize":
                return Deprecated_JSUtil.wrapJsVar(m1244a(iWebview.obtainApp(), iWebview.getScale()), false);
            case "getCurrentType":
                return DeviceInfo.getNetWorkType(iWebview.getContext());
            case "beep":
                ToneGenerator toneGenerator = new ToneGenerator(5, 100);
                try {
                    int i3 = Integer.parseInt(strArr[0]);
                    if (i3 > 0) {
                        i = i3;
                    }
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                }
                for (i2 = 0; i2 < i; i2++) {
                    toneGenerator.startTone(88);
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                    }
                }
                return null;
            case "dial":
                AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Device-" + str);
                PermissionUtil.usePermission(iWebview.getActivity(), IFeature.F_DEVICE, PermissionUtil.PMS_PHONE, 2, new C1487a(iWebview.obtainApp(), iWebview, strArr, PdrUtil.parseBoolean(strArr[1], true, false)));
                return null;
            case "getBrightness":
                return Deprecated_JSUtil.wrapJsVar(String.valueOf(m1243a(iWebview.getActivity()) / f939e), false);
            case "__isWakelockNative__":
                return this.f940a.isHeld() + "";
            case "vibrate":
                try {
                    j = Long.parseLong(strArr[0]);
                } catch (NumberFormatException e4) {
                    e4.printStackTrace();
                }
                if (j <= 0) {
                    j = 500;
                }
                ((Vibrator) this.f942c.getSystemService("vibrator")).vibrate(j);
                return null;
            case "d.resolutionHeight":
                return Deprecated_JSUtil.wrapJsVar(String.valueOf(iWebview.obtainApp().getInt(1) / iWebview.getScale()), false);
            case "unlockOrientation":
                iWebview.obtainApp().setRequestedOrientation((String) null);
                return null;
            case "isSetProxy":
                return JSUtil.wrapJsVar(NetworkTypeUtil.isWifiProxy(iWebview.getContext()));
            case "setVolume":
                float f = Float.parseFloat(strArr[0]);
                AudioManager audioManager = (AudioManager) iWebview.getContext().getSystemService("audio");
                int iM1242a = m1242a(f);
                audioManager.setStreamVolume(4, iM1242a, 8);
                audioManager.setStreamVolume(8, iM1242a, 8);
                audioManager.setStreamVolume(3, iM1242a, 8);
                audioManager.setStreamVolume(5, iM1242a, 8);
                audioManager.setStreamVolume(2, iM1242a, 8);
                audioManager.setStreamVolume(1, iM1242a, 8);
                audioManager.setStreamVolume(0, iM1242a, 8);
                return null;
            case "getVolume":
                return Deprecated_JSUtil.wrapJsVar(String.valueOf(((AudioManager) iWebview.getContext().getSystemService("audio")).getStreamVolume(3) / this.f943d), false);
            case "setBrightness":
                m1249b(iWebview, Float.parseFloat(strArr[0]));
                return null;
            case "s.resolutionWidth":
                return Deprecated_JSUtil.wrapJsVar(String.valueOf(iWebview.obtainApp().getInt(0) / iWebview.getScale()), false);
            case "lockOrientation":
                iWebview.obtainApp().setRequestedOrientation(strArr[0]);
                return null;
            default:
                return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        Context context = absMgr.getContext();
        this.f942c = context;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(10, "My Lock");
        this.f940a = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        this.f943d = ((AudioManager) absMgr.getContext().getSystemService("audio")).getStreamMaxVolume(3);
    }

    @Override // io.dcloud.common.DHInterface.ISysEventListener
    public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
        return false;
    }

    /* renamed from: a */
    private String m1244a(IApp iApp, float f) throws JSONException {
        int i = iApp.getInt(0);
        int i2 = iApp.getInt(2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            jSONObject.put("resolutionWidth", i / f);
            jSONObject.put("resolutionHeight", i2 / f);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1246a(IWebview iWebview, String str, String str2, String str3) {
        String[] strArrSplit = str3.split("\\|");
        try {
            int iHashCode = str.hashCode();
            if (iHashCode == -75727471) {
                if (str.equals("getAAID")) {
                    JSUtil.execCallback(iWebview, str2, new JSONObject("{'aaid':'" + (strArrSplit.length > 2 ? strArrSplit[2] : "") + "'}"), JSUtil.f931OK, false);
                    return;
                }
                return;
            }
            if (iHashCode == -75310397) {
                if (str.equals("getOAID")) {
                    JSUtil.execCallback(iWebview, str2, new JSONObject("{'oaid':'" + (strArrSplit.length > 0 ? strArrSplit[0] : "") + "'}"), JSUtil.f931OK, false);
                    return;
                }
                return;
            }
            if (iHashCode == -75101860 && str.equals("getVAID")) {
                JSUtil.execCallback(iWebview, str2, new JSONObject("{'vaid':'" + (strArrSplit.length > 1 ? strArrSplit[1] : "") + "'}"), JSUtil.f931OK, false);
            }
        } catch (Exception e) {
            Deprecated_JSUtil.execCallback(iWebview, str2, DOMException.toJSON(401, e.getMessage()), JSUtil.ERROR, true, false);
        }
    }

    /* renamed from: a */
    private int m1243a(Activity activity) throws Resources.NotFoundException {
        int i;
        float f = activity.getWindow().getAttributes().screenBrightness;
        if (f < 0.0f) {
            ContentResolver contentResolver = activity.getContentResolver();
            try {
                int integer = activity.getResources().getInteger(activity.getResources().getIdentifier("config_screenBrightnessSettingMaximum", "integer", WXEnvironment.f331OS));
                int i2 = Settings.System.getInt(contentResolver, "screen_brightness", 125);
                if (integer > 255) {
                    f = i2 / integer;
                    if (f > 0.0f) {
                        i = f939e;
                    }
                } else if (i2 >= 0) {
                    return i2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return 125;
        }
        i = f939e;
        return (int) (f * i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1245a(IWebview iWebview, float f) {
        Window window = iWebview.getActivity().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (f <= 1.0f && f > 0.0f) {
            attributes.screenBrightness = f;
        } else {
            attributes.screenBrightness = -1.0f;
        }
        if (f == -1.0f) {
            attributes.screenBrightness = -1.0f;
            window.setAttributes(attributes);
        } else {
            if (f > 1.0f || f <= 0.0f) {
                return;
            }
            attributes.screenBrightness = f;
            window.setAttributes(attributes);
        }
    }

    /* renamed from: a */
    private int m1242a(float f) {
        if (f > 1.0f || f < 0.0f) {
            return 0;
        }
        return (int) (f * this.f943d);
    }

    /* renamed from: a */
    protected void m1250a(IWebview iWebview, String str, boolean z) {
        String str2;
        Uri uri = Uri.parse("tel:" + str);
        if (z) {
            str2 = "android.intent.action.DIAL";
        } else {
            str2 = "android.intent.action.CALL";
        }
        iWebview.getActivity().startActivity(new Intent(str2, uri));
    }
}
