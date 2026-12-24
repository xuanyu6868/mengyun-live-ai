package io.dcloud.sdk.core;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.webkit.WebView;
import com.facebook.common.callercontext.ContextChain;
import io.dcloud.p038p.C1893s0;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
@Deprecated
/* loaded from: classes2.dex */
public class DCloudAOLManager {

    /* renamed from: a */
    private static String f2772a = "";

    /* renamed from: b */
    protected static AOLLoader f2773b;

    /* renamed from: c */
    protected static AtomicBoolean f2774c = new AtomicBoolean(false);

    /* renamed from: d */
    private static AtomicBoolean f2775d = new AtomicBoolean(false);

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static class InitConfig {

        /* renamed from: a */
        private String f2776a;

        /* renamed from: b */
        private String f2777b;

        /* renamed from: c */
        private String f2778c;

        /* renamed from: d */
        private String f2779d;

        /* renamed from: e */
        private boolean f2780e = false;

        public String getAdId() {
            return this.f2777b;
        }

        public String getAppId() {
            return this.f2776a;
        }

        public String getName() {
            return this.f2779d;
        }

        public String getVersion() {
            return this.f2778c;
        }

        public boolean isDebug() {
            return this.f2780e;
        }

        public InitConfig setAdId(String str) {
            this.f2777b = str;
            return this;
        }

        public InitConfig setAppId(String str) {
            this.f2776a = str;
            return this;
        }

        public void setDebug(boolean z) {
            this.f2780e = z;
        }

        public InitConfig setName(String str) {
            this.f2779d = str;
            return this;
        }

        public InitConfig setVersion(String str) {
            this.f2778c = str;
            return this;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static abstract class PrivacyConfig {
        public boolean isAdult() {
            return true;
        }

        public boolean isCanGetAndroidId() {
            return true;
        }

        public boolean isCanGetBootId() {
            return true;
        }

        public boolean isCanGetIP() {
            return true;
        }

        public boolean isCanGetInstallAppList() {
            return true;
        }

        public boolean isCanGetMacAddress() {
            return true;
        }

        public boolean isCanGetOAID() {
            return true;
        }

        public boolean isCanGetRunningApps() {
            return true;
        }

        public boolean isCanUseLocation() {
            return true;
        }

        public boolean isCanUsePhoneState() {
            return true;
        }

        public boolean isCanUseRecordPermission() {
            return true;
        }

        public boolean isCanUseSensor() {
            return true;
        }

        public boolean isCanUseSimOperator() {
            return true;
        }

        public boolean isCanUseStorage() {
            return true;
        }

        public boolean isCanUseWifiState() {
            return true;
        }

        public boolean isGDTAgreeStrategy() {
            return true;
        }

        public JSONObject userPrivacyConfig() {
            return new JSONObject();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.core.DCloudAOLManager$a */
    class C1971a extends HashMap {
        C1971a() {
            put(ContextChain.TAG_INFRA, Boolean.FALSE);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.core.DCloudAOLManager$b */
    class C1972b extends HashMap {
        C1972b() {
            put(ContextChain.TAG_INFRA, Boolean.FALSE);
        }
    }

    public static boolean getPersonalAd(Context context) {
        AOLLoader aOLLoader = f2773b;
        if (aOLLoader == null) {
            return false;
        }
        return aOLLoader.getPersonalAOL(context);
    }

    public static String getVersion() {
        return f2772a;
    }

    public static void init(Context context, InitConfig initConfig) {
        if (context == null || initConfig == null) {
            throw new NullPointerException("context or config is null");
        }
        if (((context instanceof Activity) || (context instanceof Application)) && !f2774c.get()) {
            f2774c.set(true);
            if (f2773b == null) {
                C1893s0 c1893s0M2671d = C1893s0.m2671d();
                c1893s0M2671d.m2677b(context);
                c1893s0M2671d.m2675a(initConfig);
                f2773b = c1893s0M2671d;
                c1893s0M2671d.m2679e();
                c1893s0M2671d.m2673a(context);
            }
        }
    }

    public static void initWebViewWithMultiProcess(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == Process.myPid()) {
                    if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                        WebView.setDataDirectorySuffix(runningAppProcessInfo.processName);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static boolean isInit() {
        return f2774c.get();
    }

    public static void setPersonalAd(Context context, boolean z) {
        AOLLoader aOLLoader = f2773b;
        if (aOLLoader != null) {
            aOLLoader.setPersonalAOL(context, z);
        }
    }

    public static void setPrivacyConfig(PrivacyConfig privacyConfig) {
        AOLLoader aOLLoader = f2773b;
        if (aOLLoader == null) {
            throw new RuntimeException("please init first");
        }
        if (privacyConfig == null) {
            throw new RuntimeException("config is null");
        }
        aOLLoader.setPrivacyConfig(privacyConfig);
    }

    @Deprecated
    public static void start(AOLLoader.AOLStartCallback aOLStartCallback) {
        if (!isInit()) {
            throw new RuntimeException("please init first");
        }
        AOLLoader aOLLoader = f2773b;
        if (aOLLoader == null) {
            throw new RuntimeException("please init first");
        }
        aOLLoader.start(aOLStartCallback);
    }

    public static void updatePrivacyConfig(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            throw new RuntimeException("config is null");
        }
        f2773b.updatePrivacyConfig(context, jSONObject);
    }

    public static Map<String, Object> verify(Map<String, Object> map) {
        if (!f2774c.get()) {
            return new C1971a();
        }
        AOLLoader aOLLoader = f2773b;
        return aOLLoader == null ? new C1972b() : aOLLoader.verify(map);
    }
}
