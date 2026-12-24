package io.dcloud.common.core.p029a;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.taobao.weex.p023ui.module.WXModalUIModule;
import io.dcloud.EntryProxy;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MobilePhoneModel;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.NetTool;
import io.dcloud.common.util.TestUtil;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* renamed from: io.dcloud.common.core.a.a */
/* loaded from: classes.dex */
public class C1375a {
    /* renamed from: a */
    private static IApp m906a() {
        return (IApp) EntryProxy.getInstnace().getCoreHandler().dispatchEvent(IMgr.MgrType.AppMgr, 28, BaseInfo.sDefaultBootApp);
    }

    /* renamed from: bc */
    public static void m907bc(String str) throws IOException {
        C1370SP.setBundleData("pdr", C1370SP.REPORT_UNI_VERIFY_GYUID, "");
        SharedPreferences orCreateBundle = C1370SP.getOrCreateBundle(AbsoluteConst.START_STATISTICS_DATA);
        if ((System.currentTimeMillis() - orCreateBundle.getLong(AbsoluteConst.COMMIT_APP_LIST_TIME, 0L)) / 100000 >= 26000 && !BaseInfo.isChannelGooglePlay() && ((!Build.MANUFACTURER.equalsIgnoreCase(MobilePhoneModel.HUAWEI) || Build.VERSION.SDK_INT < 23 || PlatformUtil.checkGTAndYoumeng()) && (TextUtils.isEmpty(BaseInfo.sChannel) || !BaseInfo.sChannel.endsWith("|xiaomi")))) {
            orCreateBundle.edit().putLong(AbsoluteConst.COMMIT_APP_LIST_TIME, System.currentTimeMillis()).commit();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull("ret") && jSONObject.optInt("ret") == 0 && WXModalUIModule.f351OK.equals(jSONObject.opt("desc")) && !jSONObject.isNull("did")) {
                C1370SP.setBundleData(C1370SP.getOrCreateBundle("pdr"), C1370SP.STARTUP_DEVICE_ID, jSONObject.optString("did"));
            }
            if (BaseInfo.ISDEBUG || !jSONObject.has("urd")) {
                return;
            }
            String strOptString = jSONObject.optString("urd");
            if (URLUtil.isNetworkUrl(strOptString)) {
                DHFile.writeFile(NetTool.httpGet(strOptString, false), 0, BaseInfo.sURDFilePath);
            }
        } catch (JSONException e) {
            Logger.m903p("IDBridge", e.getMessage());
        }
    }

    /* renamed from: gd */
    public static String m908gd() {
        IApp iAppM906a = m906a();
        if (iAppM906a == null) {
            return "";
        }
        HashMap map = new HashMap(TestUtil.PointTime.gsd(iAppM906a, C1370SP.getOrCreateBundle(iAppM906a.getActivity(), AbsoluteConst.START_STATISTICS_DATA)));
        try {
            map.put("ps", Integer.valueOf(BaseInfo.existsStreamEnv() ? 1 : 0));
            map.put("psd", Integer.valueOf(BaseInfo.ISDEBUG ? 1 : 0));
            map.put("paid", iAppM906a.obtainConfigProperty("adid"));
            JSONObject jSONObjectObtainThridInfo = iAppM906a.obtainThridInfo(IApp.ConfigProperty.ThridInfo.URDJsonData);
            map.put("urv", jSONObjectObtainThridInfo != null ? jSONObjectObtainThridInfo.optString("version") : "0.1");
            if (!TextUtils.isEmpty(AppRuntime.getUniStatistics())) {
                map.put("us", AppRuntime.getUniStatistics());
            }
        } catch (Exception unused) {
        }
        while (map.values().remove(null)) {
        }
        while (map.values().remove("null")) {
        }
        return new JSONObject(map).toString();
    }
}
