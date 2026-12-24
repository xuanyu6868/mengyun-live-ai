package io.dcloud.sdk.poly.base.utils;

import io.dcloud.sdk.core.DCloudAOLManager;
import io.dcloud.sdk.core.util.Const;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class PrivacyManager {

    /* renamed from: c */
    private static volatile PrivacyManager f2927c;

    /* renamed from: a */
    private DCloudAOLManager.PrivacyConfig f2928a;

    /* renamed from: b */
    private final Map f2929b = new HashMap();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.poly.base.utils.PrivacyManager$a */
    public static class C2000a extends DCloudAOLManager.PrivacyConfig {
        private boolean isAllowPrivacy = true;

        public abstract String getAndroidId();

        public abstract String[] getImeis();

        public abstract String getImsi();

        public String getMacAddress() {
            return null;
        }

        public abstract boolean isAllowPrivacy();
    }

    private PrivacyManager() {
    }

    public static PrivacyManager getInstance() {
        if (f2927c == null) {
            synchronized (PrivacyManager.class) {
                if (f2927c == null) {
                    f2927c = new PrivacyManager();
                }
            }
        }
        return f2927c;
    }

    /* renamed from: a */
    public String[] m3237a() {
        DCloudAOLManager.PrivacyConfig privacyConfig = this.f2928a;
        if (privacyConfig instanceof C2000a) {
            return ((C2000a) privacyConfig).getImeis();
        }
        return null;
    }

    /* renamed from: b */
    public String m3238b() {
        DCloudAOLManager.PrivacyConfig privacyConfig = this.f2928a;
        return privacyConfig instanceof C2000a ? ((C2000a) privacyConfig).getImsi() : "";
    }

    /* renamed from: c */
    public String m3239c() {
        DCloudAOLManager.PrivacyConfig privacyConfig = this.f2928a;
        return privacyConfig instanceof C2000a ? ((C2000a) privacyConfig).getAndroidId() : "";
    }

    /* renamed from: d */
    public boolean m3240d() {
        DCloudAOLManager.PrivacyConfig privacyConfig = this.f2928a;
        if (privacyConfig instanceof C2000a) {
            return ((C2000a) privacyConfig).isAllowPrivacy();
        }
        return true;
    }

    /* renamed from: e */
    public boolean m3241e() {
        return this.f2928a != null;
    }

    public Map<String, Boolean> getPrivacyMap() {
        return this.f2929b;
    }

    public void updateConfig(DCloudAOLManager.PrivacyConfig privacyConfig) {
        this.f2928a = privacyConfig;
        this.f2929b.put(Const.PrivacyType.IS_ADULT, Boolean.valueOf(privacyConfig.isAdult()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_USE_PHONE_STATE, Boolean.valueOf(privacyConfig.isCanUsePhoneState()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_USE_STORAGE, Boolean.valueOf(privacyConfig.isCanUseStorage()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_USE_LOCATION, Boolean.valueOf(privacyConfig.isCanUseLocation()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_USE_WIFI_STATE, Boolean.valueOf(privacyConfig.isCanUseWifiState()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_GET_INSTALL_APP_LIST, Boolean.valueOf(privacyConfig.isCanGetInstallAppList()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_GET_RUNNING_APPS, Boolean.valueOf(privacyConfig.isCanGetRunningApps()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_GET_MAC, Boolean.valueOf(privacyConfig.isCanGetMacAddress()));
        this.f2929b.put(Const.PrivacyType.IS_CAN_GET_ANDROID_ID, Boolean.valueOf(privacyConfig.isCanGetAndroidId()));
    }
}
