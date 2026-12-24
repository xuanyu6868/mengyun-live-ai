package io.dcloud.p038p;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.hjq.permissions.Permission;
import io.dcloud.sdk.poly.base.utils.PrivacyManager;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.z1 */
/* loaded from: classes2.dex */
public abstract class AbstractC1936z1 {

    /* renamed from: a */
    private static boolean f2574a = false;

    /* renamed from: b */
    private static String[] f2575b = null;

    /* renamed from: c */
    private static boolean f2576c = false;

    /* renamed from: d */
    private static String f2577d = null;

    /* renamed from: e */
    private static boolean f2578e = false;

    /* renamed from: f */
    private static String f2579f = null;

    /* renamed from: g */
    private static boolean f2580g = false;

    /* renamed from: h */
    private static String f2581h;

    /* renamed from: a */
    public static String m3004a(Context context) {
        if (!PrivacyManager.getInstance().m3240d()) {
            return f2579f;
        }
        if (!C1791c0.m1780a().m1794a(context)) {
            return f2579f;
        }
        if (PrivacyManager.getInstance().m3241e()) {
            String strM3239c = PrivacyManager.getInstance().m3239c();
            f2579f = strM3239c;
            return strM3239c;
        }
        if (!f2578e) {
            f2579f = Settings.System.getString(context.getContentResolver(), "android_id");
            f2578e = true;
        }
        return f2579f;
    }

    /* renamed from: b */
    private static String m3007b(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m3008c(Context context) {
        String str;
        String strM3007b;
        if (context == null) {
            return "";
        }
        try {
        } catch (Exception unused) {
            str = null;
        }
        if (ContextCompat.checkSelfPermission(context, Permission.READ_PHONE_STATE) != 0) {
            return f2577d;
        }
        if (!PrivacyManager.getInstance().m3240d()) {
            return f2577d;
        }
        if (!C1791c0.m1780a().m1794a(context)) {
            return f2577d;
        }
        if (PrivacyManager.getInstance().m3241e()) {
            String strM3238b = PrivacyManager.getInstance().m3238b();
            f2577d = strM3238b;
            return strM3238b;
        }
        if (f2576c) {
            return f2577d;
        }
        int iM3006b = m3006b(0, context);
        int iM3006b2 = m3006b(1, context);
        if (iM3006b != -1 || iM3006b2 != -1) {
            str = (String) m3002a(iM3006b, context);
            String str2 = (String) m3002a(iM3006b2, context);
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (!TextUtils.isEmpty(str2) && !str.equals(str2)) {
                        strM3007b = str + "," + str2;
                    }
                } catch (Exception unused2) {
                }
            } else if (TextUtils.isEmpty(str2)) {
                strM3007b = m3007b(context);
            } else {
                str = str2;
            }
            f2576c = true;
            f2577d = str;
            return str;
        }
        strM3007b = m3007b(context);
        str = strM3007b;
        f2576c = true;
        f2577d = str;
        return str;
    }

    /* renamed from: d */
    public static String m3009d(Context context) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_WIFI_STATE") != 0) {
            return f2581h;
        }
        if (!PrivacyManager.getInstance().m3240d()) {
            return f2581h;
        }
        if (!C1791c0.m1780a().m1794a(context)) {
            return f2581h;
        }
        if (f2580g) {
            return f2581h;
        }
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        String macAddress = connectionInfo == null ? null : connectionInfo.getMacAddress();
        f2581h = macAddress;
        f2580g = true;
        return macAddress;
    }

    /* renamed from: e */
    public static String[] m3010e(Context context) {
        String deviceId;
        String deviceId2;
        if (context == null) {
            return null;
        }
        if (ContextCompat.checkSelfPermission(context, Permission.READ_PHONE_STATE) != 0) {
            return f2575b;
        }
        if (!PrivacyManager.getInstance().m3240d()) {
            return f2575b;
        }
        if (!C1791c0.m1780a().m1794a(context)) {
            return f2575b;
        }
        if (PrivacyManager.getInstance().m3241e()) {
            String[] strArrM3237a = PrivacyManager.getInstance().m3237a();
            f2575b = strArrM3237a;
            return strArrM3237a;
        }
        if (f2574a) {
            return f2575b;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            deviceId = telephonyManager.getDeviceId();
            deviceId2 = telephonyManager.getDeviceId(1);
            if (m3005a(deviceId)) {
                deviceId = null;
            }
        } catch (Exception unused) {
            deviceId = null;
        }
        if (m3005a(deviceId2)) {
            deviceId2 = null;
        }
        if (!m3005a(deviceId) && !m3005a(deviceId2)) {
            f2575b = new String[]{deviceId, deviceId2};
        } else if (!m3005a(deviceId)) {
            f2575b = new String[]{deviceId};
        } else if (m3005a(deviceId2)) {
            f2575b = null;
        } else {
            f2575b = new String[]{deviceId2};
        }
        f2574a = true;
        return f2575b;
    }

    /* renamed from: b */
    private static int m3006b(int i, Context context) {
        Uri uri = Uri.parse("content://telephony/siminfo");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{"_id", "sim_id"}, "sim_id = ?", new String[]{String.valueOf(i)}, null);
        } catch (Exception unused) {
            if (cursorQuery == null) {
                return -1;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
                throw th;
            }
            throw th;
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            cursorQuery.close();
            return i2;
        }
        if (cursorQuery == null) {
            return -1;
        }
        cursorQuery.close();
        return -1;
    }

    /* renamed from: a */
    private static Object m3002a(int i, Context context) {
        try {
            Object systemService = context.getSystemService("phone");
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 21) {
                return m3003a(systemService.getClass().getName(), "getSubscriberId", systemService, new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i)});
            }
            if (i2 == 21) {
                return m3003a(systemService.getClass().getName(), "getSubscriberId", systemService, new Class[]{Long.TYPE}, new Object[]{Integer.valueOf(i)});
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static Object m3003a(String str, String str2, Object obj, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        try {
            Method method = Class.forName(str).getMethod(str2, clsArr);
            if (method == null) {
                return null;
            }
            method.setAccessible(true);
            return method.invoke(obj, objArr);
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m3005a(String str) {
        return TextUtils.isEmpty(str) || str.contains("Unknown") || str.contains("00000000");
    }
}
