package io.dcloud.p038p;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.sdk.poly.base.utils.PrivacyManager;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.v2 */
/* loaded from: classes2.dex */
public abstract class AbstractC1913v2 {

    /* renamed from: a */
    private static String f2423a = "";

    /* renamed from: b */
    private static boolean f2424b = false;

    /* renamed from: a */
    public static String m2788a(Context context) {
        if (context == null) {
            return f2423a;
        }
        if (!PrivacyManager.getInstance().m3240d()) {
            return f2423a;
        }
        if (!C1791c0.m1780a().m1794a(context)) {
            return f2423a;
        }
        if (f2424b) {
            return f2423a;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        String strM2786a = connectivityManager.getNetworkInfo(0).isConnected() ? m2786a() : connectivityManager.getNetworkInfo(1).isConnected() ? m2787a(((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress()) : null;
        f2423a = strM2786a;
        f2424b = true;
        return strM2786a;
    }

    /* renamed from: a */
    public static String m2786a() {
        try {
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            int i = 0;
            while (i < size) {
                Object obj = list.get(i);
                i++;
                ArrayList list2 = Collections.list(((NetworkInterface) obj).getInetAddresses());
                int size2 = list2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = list2.get(i2);
                    i2++;
                    InetAddress inetAddress = (InetAddress) obj2;
                    if (!inetAddress.isLoopbackAddress()) {
                        return inetAddress.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m2787a(int i) {
        return (i & 255) + Operators.DOT_STR + ((i >> 8) & 255) + Operators.DOT_STR + ((i >> 16) & 255) + Operators.DOT_STR + ((i >> 24) & 255);
    }
}
