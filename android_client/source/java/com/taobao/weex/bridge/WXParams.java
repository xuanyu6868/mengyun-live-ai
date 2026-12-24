package com.taobao.weex.bridge;

import com.taobao.weex.WXEnvironment;
import com.taobao.weex.WXSDKManager;
import com.taobao.weex.adapter.IWXConfigAdapter;
import com.taobao.weex.common.RenderTypes;
import com.taobao.weex.common.WXConfig;
import com.taobao.weex.performance.WXInstanceApm;
import com.taobao.weex.utils.WXLogUtils;
import io.dcloud.common.constant.AbsoluteConst;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes.dex */
public class WXParams implements Serializable {
    private String appName;
    private String appVersion;
    private String cacheDir;
    private String crashFilePath;
    private String deviceHeight;
    private String deviceModel;
    private String deviceWidth;
    private String layoutDirection;
    private String libIcuPath;
    private String libJsbPath;
    private String libJscPath;
    private String libJssPath;
    private String libLdPath;
    private String logLevel;
    private String needInitV8;
    private Map<String, String> options;
    private String osVersion;
    private String platform;
    private String shouldInfoCollect;
    private String useSingleProcess;
    private String weexVersion;

    public String getAppName() {
        return this.appName;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getCacheDir() {
        return this.cacheDir;
    }

    public String getCrashFilePath() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m783d("WXParams", "getCrashFilePath:" + this.crashFilePath);
        return this.crashFilePath;
    }

    public String getDeviceHeight() {
        return this.deviceHeight;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceWidth() {
        return this.deviceWidth;
    }

    public String getLayoutDirection() {
        return this.layoutDirection;
    }

    public String getLibIcuPath() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m782d("getLibIcuPath is running " + this.libIcuPath);
        return this.libIcuPath;
    }

    public String getLibJsbPath() {
        WXLogUtils.m786e("getLibJsbPath is running " + this.libJsbPath);
        return this.libJsbPath;
    }

    public String getLibJscPath() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m782d("getLibJscPath is running " + this.libJscPath);
        return this.libJscPath;
    }

    public String getLibJssPath() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WXLogUtils.m782d("getLibJssPath is running " + this.libJssPath);
        return this.libJssPath;
    }

    public String getLibLdPath() {
        WXLogUtils.m786e("getLibLdPath is running " + this.libLdPath);
        return this.libLdPath;
    }

    public String getLogLevel() {
        String str = this.logLevel;
        return str == null ? "" : str;
    }

    public String getNeedInitV8() {
        String str = this.needInitV8;
        return str == null ? "" : str;
    }

    public Object getOptions() {
        return this.options;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getPlatform() {
        return this.platform;
    }

    public boolean getReleaseMap() {
        IWXConfigAdapter wxConfigAdapter = WXSDKManager.getInstance().getWxConfigAdapter();
        if (wxConfigAdapter == null) {
            return false;
        }
        String configWhenInit = wxConfigAdapter.getConfigWhenInit("wxapm", "release_map", AbsoluteConst.TRUE);
        WXLogUtils.m786e("getReleaseMap:" + configWhenInit);
        return AbsoluteConst.TRUE.equalsIgnoreCase(configWhenInit);
    }

    public String getShouldInfoCollect() {
        return this.shouldInfoCollect;
    }

    public String getUseRunTimeApi() {
        return String.valueOf(WXEnvironment.sUseRunTimeApi);
    }

    public String getUseSingleProcess() {
        WXLogUtils.m786e("getUseSingleProcess is running " + this.useSingleProcess);
        return this.useSingleProcess;
    }

    public String getWeexVersion() {
        return this.weexVersion;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setCacheDir(String str) {
        this.cacheDir = str;
    }

    public void setCrashFilePath(String str) {
        WXLogUtils.m787e("WXParams", "setCrashFilePath: " + str);
        this.crashFilePath = str;
    }

    public void setDeviceHeight(String str) {
        this.deviceHeight = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    @Deprecated
    public void setDeviceWidth(String str) {
        this.deviceWidth = str;
    }

    public void setLayoutDirection(String str) {
        this.layoutDirection = str;
    }

    public void setLibIcuPath(String str) {
        this.libIcuPath = str;
    }

    public void setLibJsbPath(String str) {
        this.libJsbPath = str;
    }

    public void setLibJscPath(String str) {
        this.libJscPath = str;
    }

    public void setLibJssPath(String str) {
        this.libJssPath = str;
    }

    public void setLibLdPath(String str) {
        this.libLdPath = str;
    }

    public void setLogLevel(String str) {
        this.logLevel = str;
    }

    public void setNeedInitV8(boolean z) {
        if (z) {
            this.needInitV8 = "1";
        } else {
            this.needInitV8 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT;
        }
    }

    public void setOptions(Map<String, String> map) {
        this.options = map;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setShouldInfoCollect(String str) {
        this.shouldInfoCollect = str;
    }

    public void setUseSingleProcess(String str) {
        this.useSingleProcess = str;
    }

    public void setWeexVersion(String str) {
        this.weexVersion = str;
    }

    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(WXConfig.appName, this.appName);
        map.put(WXConfig.appVersion, this.appVersion);
        map.put(WXConfig.cacheDir, this.cacheDir);
        map.put(WXConfig.deviceHeight, this.deviceHeight);
        map.put("deviceModel", this.deviceModel);
        map.put(WXConfig.deviceWidth, this.deviceWidth);
        map.put(WXConfig.layoutDirection, this.layoutDirection);
        map.put("libJssPath", this.libJssPath);
        map.put(WXConfig.logLevel, this.logLevel);
        map.put("needInitV8", this.needInitV8);
        map.put("osVersion", this.osVersion);
        map.put(RenderTypes.RENDER_TYPE_NATIVE, this.platform);
        map.put("useSingleProcess", this.useSingleProcess);
        map.put("shouldInfoCollect", this.shouldInfoCollect);
        map.put(WXConfig.weexVersion, this.weexVersion);
        map.put("crashFilePath", this.crashFilePath);
        map.put("libJscPath", this.libJscPath);
        map.put("libIcuPath", this.libIcuPath);
        map.put("libLdPath", this.libLdPath);
        map.put("options", this.options);
        map.put("useRunTimeApi", Boolean.valueOf(WXEnvironment.sUseRunTimeApi));
        map.put("__enable_native_promise__", Boolean.valueOf(!WXEnvironment.sUseRunTimeApi));
        return map;
    }
}
