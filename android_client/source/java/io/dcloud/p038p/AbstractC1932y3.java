package io.dcloud.p038p;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.common.callercontext.ContextChain;
import com.taobao.weex.common.WXConfig;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.common.util.JSUtil;
import io.dcloud.sdk.poly.base.utils.PrivacyManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.y3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1932y3 {
    /* renamed from: a */
    static HashMap m2988a(Context context) {
        String str;
        HashMap map = new HashMap();
        map.put(ContextChain.TAG_PRODUCT, "a");
        map.put("appid", C1893s0.m2671d().m2676b().getAppId());
        try {
            map.put("pname", context.getApplicationInfo().loadLabel(context.getPackageManager()));
        } catch (Exception unused) {
        }
        map.put("pn", context.getPackageName());
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 1).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        map.put("pv", str);
        map.put("imei", AbstractC1915v4.m2795a(context, true, true));
        map.put("md", Build.MODEL);
        map.put("vd", Build.MANUFACTURER);
        map.put(WXConfig.f334os, Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("vb", AbstractC1857m0.m2439a());
        map.put("net", AbstractC1873o4.m2549d(context));
        map.put("mc", AbstractC1857m0.m2440a(context));
        map.put("paid", C1893s0.m2671d().m2676b().getAdId());
        map.put("dw", Integer.valueOf(context.getResources().getDisplayMetrics().widthPixels));
        map.put("dh", Integer.valueOf(context.getResources().getDisplayMetrics().heightPixels));
        map.put("psap", "dcloud,wanka,youdao,common");
        map.put("psas", "");
        map.put("ps", 0);
        map.put("psd", 0);
        map.put("data", m2990b(context));
        map.put("pap", "1");
        map.put("papi", "1");
        map.put("psp", TextUtils.join(",", C1804e.m1872b().m1878c()));
        map.put("psaf", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        map.put("psdk", Integer.valueOf(AbstractC1857m0.m2442c()));
        map.put("mpap", "1");
        map.put("dpsp", "1");
        map.put("bm", m2991c(context));
        map.put("um", m2992d(context));
        map.put("aws", m2989a() ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        map.put("root", AbstractC1880q.m2597a() ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        map.put("ud", AbstractC1880q.m2599b(context) ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        map.put("wp", AbstractC1880q.m2600c(context) ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        map.put("acc", AbstractC1880q.m2598a(context) ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        map.put("emu", C1806e1.m1897i().m1898a(context) ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        while (map.values().remove(null)) {
        }
        while (map.values().remove("null")) {
        }
        return map;
    }

    /* renamed from: b */
    private static String m2990b(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("net", AbstractC1873o4.m2548c(context));
            jSONObject.put("device", AbstractC1873o4.m2547b(context));
            jSONObject.put("gps", AbstractC1794c3.m1809a(context));
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: d */
    private static String m2992d(Context context) throws InterruptedException, IOException, NumberFormatException {
        if (!C1791c0.m1780a().m1794a(context) || !PrivacyManager.getInstance().m3240d()) {
            return "";
        }
        try {
            Process processExec = Runtime.getRuntime().exec("stat -c \"%x\" /data/data");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            char[] cArr = new char[256];
            while (true) {
                int i = bufferedReader.read(cArr);
                if (i <= 0) {
                    break;
                }
                stringBuffer.append(cArr, 0, i);
            }
            bufferedReader.close();
            processExec.waitFor();
            String[] strArrSplit = stringBuffer.toString().replace(JSUtil.QUOTE, "").split("\\.");
            long time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(strArrSplit[0]).getTime();
            String strSubstring = strArrSplit[1];
            if (strSubstring.contains(Operators.PLUS)) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf(Operators.PLUS));
            }
            return (time / 1000) + Operators.DOT_STR + Long.parseLong(strSubstring.trim());
        } catch (Exception unused) {
            return Operators.DOT_STR;
        }
    }

    /* renamed from: c */
    private static String m2991c(Context context) throws IOException {
        if (!C1791c0.m1780a().m1794a(context) || !PrivacyManager.getInstance().m3240d()) {
            return "";
        }
        try {
            File file = new File("/proc/sys/kernel/random/boot_id");
            if (!file.exists()) {
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[37];
            fileInputStream.read(bArr);
            String str = new String(bArr);
            try {
                fileInputStream.close();
                return str;
            } catch (Exception unused) {
                return str;
            }
        } catch (Exception unused2) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m2989a() throws ClassNotFoundException {
        try {
            Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
