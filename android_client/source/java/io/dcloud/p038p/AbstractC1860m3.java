package io.dcloud.p038p;

import android.text.TextUtils;
import com.nostra13.dcloudimageloader.core.download.BaseImageDownloader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.m3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1860m3 {
    /* renamed from: a */
    public static byte[] m2463a(String str, HashMap map, boolean z) {
        return m2460a(str, null, map, "GET", BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT, z);
    }

    /* renamed from: a */
    public static byte[] m2464a(String str, HashMap map, boolean z, String[] strArr) {
        return m2461a(str, null, map, "GET", BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT, z, false, strArr);
    }

    /* renamed from: a */
    private static byte[] m2460a(String str, String str2, HashMap map, String str3, int i, boolean z) {
        return m2461a(str, str2, map, str3, i, z, false, null);
    }

    /* renamed from: a */
    private static byte[] m2461a(String str, String str2, HashMap map, String str3, int i, boolean z, boolean z2, String[] strArr) throws IOException {
        if (str != null && str.length() != 0) {
            if (map == null) {
                try {
                    map = new HashMap();
                } catch (Exception e) {
                    if (strArr != null) {
                        strArr[0] = e.getMessage();
                    }
                }
            }
            HttpURLConnection httpURLConnectionM2456a = m2456a(new URL(str), str3, i, z, z2);
            if (!map.isEmpty()) {
                for (String str4 : map.keySet()) {
                    httpURLConnectionM2456a.setRequestProperty(str4, (String) map.get(str4));
                }
            }
            if (!TextUtils.isEmpty(str3) && TextUtils.equals(str3.toLowerCase(Locale.ENGLISH), "post")) {
                m2457a(httpURLConnectionM2456a.getOutputStream(), str2);
            }
            int responseCode = httpURLConnectionM2456a.getResponseCode();
            if (responseCode == 200) {
                return m2458a(httpURLConnectionM2456a.getInputStream());
            }
            if (strArr != null) {
                strArr[0] = String.valueOf(responseCode);
            }
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public static InputStream m2454a(String str, int i, boolean z, String[] strArr) {
        return m2455a(str, null, "GET", i, z, false, strArr);
    }

    /* renamed from: a */
    private static InputStream m2455a(String str, String str2, String str3, int i, boolean z, boolean z2, String[] strArr) throws IOException {
        if (str != null && str.length() != 0) {
            try {
                HashMap map = new HashMap();
                HttpURLConnection httpURLConnectionM2456a = m2456a(new URL(str), str3, i, z, z2);
                if (!map.isEmpty()) {
                    for (String str4 : map.keySet()) {
                        httpURLConnectionM2456a.setRequestProperty(str4, (String) map.get(str4));
                    }
                }
                if (!TextUtils.isEmpty(str3) && TextUtils.equals(str3.toLowerCase(Locale.ENGLISH), "post")) {
                    m2457a(httpURLConnectionM2456a.getOutputStream(), str2);
                }
                int responseCode = httpURLConnectionM2456a.getResponseCode();
                if (responseCode == 200) {
                    return httpURLConnectionM2456a.getInputStream();
                }
                if (strArr != null) {
                    strArr[0] = String.valueOf(responseCode);
                }
                return null;
            } catch (Exception e) {
                if (strArr != null) {
                    strArr[0] = e.getMessage();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private static void m2457a(OutputStream outputStream, String str) throws IOException {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    outputStream.write(str.getBytes("UTF-8"));
                }
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    private static byte[] m2458a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int i = 10240;
            int iMin = Math.min(10240, inputStream.available());
            if (iMin > 0) {
                i = iMin;
            }
            byte[] bArr = new byte[i];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static HttpURLConnection m2456a(URL url, String str, int i, boolean z, boolean z2) throws ProtocolException {
        HttpURLConnection httpURLConnection;
        try {
            if (AbstractC1923x0.f2499a) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
            }
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setRequestMethod(str);
            httpURLConnection.setDoInput(true);
            return httpURLConnection;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m2459a(String str, String str2, HashMap map) {
        return m2460a(str, str2, map, "POST", BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT, true);
    }

    /* renamed from: a */
    public static byte[] m2462a(String str, String str2, HashMap map, String[] strArr) {
        return m2461a(str, str2, map, "POST", BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT, true, false, strArr);
    }
}
