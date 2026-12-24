package io.dcloud.p038p;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import com.taobao.weex.common.WXConfig;
import com.taobao.weex.p023ui.component.WXComponent;
import com.taobao.weex.utils.tools.TimeCalculator;
import io.dcloud.sdk.poly.base.utils.PrivacyManager;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.o4 */
/* loaded from: classes2.dex */
public abstract class AbstractC1873o4 {

    /* renamed from: a */
    private static String f2248a = "0";

    /* renamed from: b */
    private static String f2249b = "1";

    /* renamed from: c */
    private static String f2250c = "3";

    /* renamed from: d */
    private static String f2251d = "4";

    /* renamed from: e */
    private static String f2252e = "5";

    /* renamed from: f */
    private static String f2253f = "6";

    /* renamed from: g */
    private static String f2254g = "7";

    /* renamed from: h */
    private static boolean f2255h = false;

    /* renamed from: i */
    private static String f2256i = "1";

    /* renamed from: a */
    public static JSONObject m2546a(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device", m2547b(context));
            jSONObject.put("net", m2548c(context));
            jSONObject.put("gps", AbstractC1794c3.m1809a(context));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static JSONObject m2547b(Context context) throws JSONException {
        String strM2588a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 1);
            jSONObject.put(WXConfig.f334os, TimeCalculator.PLATFORM_ANDROID);
            jSONObject.put("osv", Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put(WXComponent.PROP_FS_WRAP_CONTENT, context.getResources().getDisplayMetrics().widthPixels);
            jSONObject.put("h", context.getResources().getDisplayMetrics().heightPixels);
            try {
                jSONObject.put("ip", AbstractC1913v2.m2788a(context));
            } catch (Exception unused) {
            }
            String strM3009d = AbstractC1936z1.m3009d(context);
            String str = "";
            if (TextUtils.isEmpty(strM3009d)) {
                strM3009d = "";
            }
            jSONObject.put("mac", strM3009d);
            jSONObject.put("dpi", context.getResources().getDisplayMetrics().densityDpi);
            jSONObject.put("density", context.getResources().getDisplayMetrics().density);
            jSONObject.put("lan", Locale.getDefault().getLanguage());
            jSONObject.put("country", AbstractC1857m0.m2441b());
            jSONObject.put("_nl", Locale.getDefault().getCountry());
            jSONObject.put("tz", TimeZone.getDefault().getDisplayName(false, 0));
            String[] strArrM3010e = AbstractC1936z1.m3010e(context);
            jSONObject.put("imei", (strArrM3010e == null || strArrM3010e.length <= 0) ? "" : TextUtils.join(",", strArrM3010e));
            String strM2513c = PrivacyManager.getInstance().m3240d() ? C1866n3.m2509a().m2513c(context) : "";
            jSONObject.put("oaid", strM2513c);
            try {
                strM2588a = C1876p1.m2587a().m2588a(context);
            } catch (Exception unused2) {
                strM2588a = "";
            }
            jSONObject.put("gaid", strM2588a);
            String strM3004a = AbstractC1936z1.m3004a(context);
            if (TextUtils.isEmpty(strM3004a)) {
                strM3004a = "";
            }
            jSONObject.put("aid", strM3004a);
            String strM3008c = AbstractC1936z1.m3008c(context);
            if (!TextUtils.isEmpty(strM3008c)) {
                str = strM3008c;
            }
            jSONObject.put("imsi", str);
            jSONObject.put("ua", m2550e(context));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: d */
    public static String m2549d(Context context) {
        if (!C1791c0.m1780a().m1794a(context)) {
            return f2256i;
        }
        if (!PrivacyManager.getInstance().m3240d()) {
            return f2256i;
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return f2256i;
        }
        if (f2255h) {
            return f2256i;
        }
        String str = f2249b;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && connectivityManager.getActiveNetworkInfo() != null) {
            str = f2248a;
            if (connectivityManager.getActiveNetworkInfo().getType() != 1) {
                if (connectivityManager.getActiveNetworkInfo().getType() == 0) {
                    int subtype = connectivityManager.getActiveNetworkInfo().getSubtype();
                    switch (subtype) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                            str = f2251d;
                            break;
                        case 3:
                        case 8:
                            str = f2252e;
                            break;
                        case 5:
                        case 6:
                        case 12:
                        case 14:
                            str = f2252e;
                            break;
                        case 9:
                        case 10:
                        case 11:
                        case 13:
                        case 15:
                            str = f2253f;
                            break;
                        case 16:
                        case 19:
                        default:
                            str = "" + subtype;
                            break;
                        case 17:
                        case 18:
                            str = f2252e;
                            break;
                        case 20:
                            str = f2254g;
                            break;
                    }
                }
            } else {
                str = f2250c;
            }
        }
        f2256i = str;
        f2255h = true;
        return str;
    }

    /* renamed from: e */
    public static String m2550e(Context context) {
        String strM2000a = AbstractC1816f4.m2000a(context, "dcloud-ads", "u-a");
        if (!TextUtils.isEmpty(strM2000a) || !C1791c0.m1780a().m1794a(context) || !PrivacyManager.getInstance().m3240d()) {
            return strM2000a;
        }
        try {
            WebView webView = new WebView(context);
            WebSettings settings = webView.getSettings();
            settings.setSavePassword(false);
            strM2000a = settings.getUserAgentString();
            webView.destroy();
            AbstractC1816f4.m2001a(context, "dcloud-ads", "u-a", strM2000a);
            return strM2000a;
        } catch (Throwable unused) {
            return strM2000a;
        }
    }

    /* renamed from: c */
    public static JSONObject m2548c(Context context) throws JSONException {
        String strSubstring = "460";
        String strSubstring2 = "10";
        if (C1791c0.m1780a().m1794a(context) && PrivacyManager.getInstance().m3240d()) {
            try {
                String networkOperator = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
                if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() == 5) {
                    strSubstring = networkOperator.substring(0, 3);
                    strSubstring2 = networkOperator.substring(3);
                }
            } catch (Exception unused) {
            }
        }
        JSONObject jSONObject = new JSONObject(AbstractC1794c3.m1808a(context, strSubstring2));
        try {
            jSONObject.put("type", m2549d(context));
            jSONObject.put("mcc", strSubstring);
            jSONObject.put("mnc", strSubstring2);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }
}
