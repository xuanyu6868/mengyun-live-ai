package io.dcloud.p038p;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.hjq.permissions.Permission;
import io.dcloud.sdk.poly.base.utils.PrivacyManager;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.c3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1794c3 {

    /* renamed from: a */
    private static JSONObject f1684a = new JSONObject();

    /* renamed from: b */
    private static boolean f1685b = false;

    /* renamed from: c */
    private static Map f1686c = new HashMap();

    /* renamed from: d */
    private static boolean f1687d = false;

    /* renamed from: a */
    public static JSONObject m1809a(Context context) throws JSONException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        if (context == null) {
            return f1684a;
        }
        if (ContextCompat.checkSelfPermission(context, Permission.ACCESS_FINE_LOCATION) != 0 && ContextCompat.checkSelfPermission(context, Permission.ACCESS_COARSE_LOCATION) != 0) {
            return f1684a;
        }
        if (!PrivacyManager.getInstance().m3240d()) {
            return f1684a;
        }
        if (!C1791c0.m1780a().m1794a(context)) {
            return f1684a;
        }
        if (f1685b) {
            return f1684a;
        }
        JSONObject jSONObject = new JSONObject();
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            try {
                Method declaredMethod = locationManager.getClass().getDeclaredMethod("getLastKnownLocation", String.class);
                declaredMethod.setAccessible(true);
                Location location = (Location) declaredMethod.invoke(locationManager, "gps");
                if (location == null && (location = (Location) declaredMethod.invoke(locationManager, "network")) == null) {
                    location = (Location) declaredMethod.invoke(locationManager, "passive");
                }
                if (location != null) {
                    Class<?> cls = Class.forName("android.location.Location");
                    Method method = cls.getMethod("getLongitude", null);
                    Method method2 = cls.getMethod("getLatitude", null);
                    Method method3 = cls.getMethod("getAccuracy", null);
                    Method method4 = cls.getMethod("getTime", null);
                    method.setAccessible(true);
                    jSONObject.put("lon", String.valueOf(method.invoke(location, null)));
                    method2.setAccessible(true);
                    jSONObject.put("lat", String.valueOf(method2.invoke(location, null)));
                    method3.setAccessible(true);
                    jSONObject.put("accuracy", String.valueOf(method3.invoke(location, null)));
                    method4.setAccessible(true);
                    jSONObject.put("ts", String.valueOf(method4.invoke(location, null)));
                }
            } catch (Exception unused) {
            }
        }
        f1684a = jSONObject;
        f1685b = true;
        return jSONObject;
    }

    /* renamed from: a */
    public static Map m1808a(Context context, String str) {
        int i;
        int baseStationId;
        int networkId;
        if (context == null) {
            return f1686c;
        }
        if (ContextCompat.checkSelfPermission(context, Permission.ACCESS_FINE_LOCATION) != 0) {
            return f1686c;
        }
        if (!PrivacyManager.getInstance().m3240d()) {
            return f1686c;
        }
        if (!C1791c0.m1780a().m1794a(context)) {
            return f1686c;
        }
        if (f1687d) {
            return f1686c;
        }
        if (TextUtils.isEmpty(str) || str.equals("10")) {
            i = 0;
            baseStationId = 0;
            networkId = 0;
        } else {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (!"03".equals(str) && !"05".equals(str)) {
                if ("01".equals(str) || "06".equals(str)) {
                    i = 3;
                } else {
                    i = ("00".equals(str) || "02".equals(str) || "07".equals(str)) ? 1 : 4;
                }
                GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
                networkId = gsmCellLocation.getLac();
                baseStationId = gsmCellLocation.getCid();
            } else {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) telephonyManager.getCellLocation();
                networkId = cdmaCellLocation.getNetworkId();
                baseStationId = cdmaCellLocation.getBaseStationId() / 16;
                i = 2;
            }
        }
        HashMap map = new HashMap();
        map.put("carrier", Integer.valueOf(i));
        map.put("cid", Integer.valueOf(baseStationId));
        map.put("lac", Integer.valueOf(networkId));
        f1686c = map;
        f1687d = true;
        return map;
    }
}
