package io.dcloud.p038p;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.URLUtil;
import io.dcloud.common.DHInterface.DCI;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IConfusionMgr;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.util.FileUtil;
import io.dcloud.common.util.IOUtil;
import io.dcloud.common.util.PdrUtil;
import java.io.File;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.j0 */
/* loaded from: classes2.dex */
public class C1839j0 implements IConfusionMgr {

    /* renamed from: e */
    private static String f2067e;

    /* renamed from: f */
    private static String f2068f;

    /* renamed from: g */
    private static String f2069g;

    /* renamed from: h */
    private static String f2070h;

    /* renamed from: i */
    private static String f2071i;

    /* renamed from: j */
    private static String f2072j;

    /* renamed from: k */
    private static IConfusionMgr f2073k;

    /* renamed from: b */
    private DCI f2075b;

    /* renamed from: a */
    private int f2074a = 3;

    /* renamed from: c */
    final String f2076c = "##";

    /* renamed from: d */
    private boolean f2077d = false;

    private C1839j0() {
        Object objInvokeMethod = PlatformUtil.invokeMethod(decodeString(m2208b(), true, this.f2074a), "getInstance", null);
        if (objInvokeMethod == null || !(objInvokeMethod instanceof DCI)) {
            return;
        }
        this.f2075b = (DCI) objInvokeMethod;
    }

    /* renamed from: a */
    private String m2206a(String str) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes("GBK");
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] ^ 8);
        }
        return new String(bytes, "GBK");
    }

    /* renamed from: b */
    private String m2208b() {
        return "amwtZ2BvbHZnLWBsbm5sbS1gcC1HTyo2YTNkODhmYS00YmEwLTQ3OWYtOTQyMi1lNWFhYmUxNTg5N2I2Nw==";
    }

    /* renamed from: c */
    public static IConfusionMgr m2209c() {
        if (f2073k == null) {
            f2073k = new C1839j0();
        }
        return f2073k;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String decodeString(String str) {
        try {
            return m2206a(new String(Base64.decode(str, 2)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String decryptStr(String str) {
        try {
            return m2206a(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String encodeString(String str, boolean z, int i) throws UnsupportedEncodingException {
        if (!z) {
            return str;
        }
        try {
            if (PdrUtil.isEmpty(str)) {
                return str;
            }
            byte[] bytes = str.getBytes("utf-8");
            for (int i2 = 0; i2 < bytes.length; i2++) {
                bytes[i2] = (byte) (bytes[i2] ^ i);
            }
            return "##" + Base64.encodeToString((Base64.encodeToString(bytes, 2) + "*6a3d88fa-4ba0-479f-9422-e5aabe15897b" + (i + 64)).getBytes(), 2);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getCSJClassName() {
        if (TextUtils.isEmpty(f2071i)) {
            try {
                f2071i = m2206a("kge&jq|mlifkm&{lc&gxmfil{lc&\\\\Il[lc");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f2071i;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public Map getData(String str) {
        Object objInvokeMethod = PlatformUtil.invokeMethod(decodeString(m2205a(), true, this.f2074a), "getData", null, new Class[]{String.class}, new Object[]{str});
        if (objInvokeMethod == null || !(objInvokeMethod instanceof Map)) {
            return null;
        }
        return (Map) objInvokeMethod;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public InputStream getEncryptionInputStream(String str, IApp iApp) {
        byte[] bArrM892lf;
        Object objInvokeMethod;
        File file = null;
        if (TextUtils.isEmpty(str) || iApp == null || URLUtil.isNetworkUrl(str)) {
            return null;
        }
        InputStream fileInputStream = (Boolean.parseBoolean(iApp.obtainConfigProperty(IApp.ConfigProperty.CONFIG_USE_V3_ENCRYPTION)) || (objInvokeMethod = PlatformUtil.invokeMethod(decodeString(m2205a(), true, this.f2074a), decodeString("b218TWZrenF4fGFnZkFmeH18W3x6bWll"), null, new Class[]{String.class, IApp.class}, new Object[]{str, iApp})) == null || !(objInvokeMethod instanceof InputStream)) ? null : (InputStream) objInvokeMethod;
        if (fileInputStream != null) {
            return fileInputStream;
        }
        boolean z = iApp.obtainRunningAppMode() == 1;
        if (str.startsWith(DeviceInfo.FILE_PROTOCOL)) {
            try {
                Uri uri = Uri.parse(str);
                if (uri != null) {
                    file = new File(uri.getPath());
                }
            } catch (Exception unused) {
            }
        } else {
            file = new File(str);
        }
        if (file == null && !z) {
            return fileInputStream;
        }
        try {
            if (z) {
                fileInputStream = PlatformUtil.getInputStream(str, 0);
            } else if (file != null && file.exists()) {
                fileInputStream = FileUtil.getFileInputStream(iApp.getActivity(), file);
            }
            return (fileInputStream == null || !isV3Encryption() || !this.f2075b.m890cf(iApp.obtainAppId(), str) || (bArrM892lf = this.f2075b.m892lf(iApp.obtainAppId(), str, IOUtil.getBytes(fileInputStream))) == null) ? fileInputStream : IOUtil.byte2InputStream(bArrM892lf);
        } catch (Exception e) {
            e.printStackTrace();
            return fileInputStream;
        }
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getGDTClassName() {
        if (TextUtils.isEmpty(f2070h)) {
            try {
                f2070h = m2206a("kge&yy&m&il{&{xdi{`&[xdi{`IL");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f2070h;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getKSClassName() {
        if (TextUtils.isEmpty(f2072j)) {
            try {
                f2072j = m2206a("kge&c\u007fil&{lc&ixa&C{Il[LC");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f2072j;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getODS() {
        return "##V2hOMGMzNUZaM0pYU25kQ1p4Ri9VMTRUZFdkZlFsaGRGR1ZVV0d4d1UwSjhmM1ZCUUVwallYUllVV0p6ZFhaQmR4aGdVWGgyZjF0SGZHc1JVV2hBVXc9PSo2YTNkODhmYS00YmEwLTQ3OWYtOTQyMi1lNWFhYmUxNTg5N2IxMTQ=";
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getS5DS() {
        return "UWV/BnpHVVhMahB0EU1XA15hAEFOAWlGVHBkcgluSF0HFhlQZx15Yhhjb3xCHgRfWxV+cQhPS1ICFxRzdkUfeyo2YTNkODhmYS00YmEwLTQ3OWYtOTQyMi1lNWFhYmUxNTg5N2IxMjQ=";
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getSIV() {
        if (TextUtils.isEmpty(f2068f)) {
            try {
                f2068f = m2206a("@\\ED=XD][Z]F\\AEM");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f2068f;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getSK() {
        if (TextUtils.isEmpty(f2067e)) {
            try {
                f2067e = m2206a("LKdg}l.:\"8V9+>88");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f2067e;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getSPK() {
        return "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAw4a5Rcq2ZWsKUogf5rc6Q+RqEZiFS6hq6FmNd5q6ZVwIRedk7HV5B6c7WCvLcEYhEe+dnF4XqhCiZe31nvp4FpmEvIDJrzh20qEwHAGcEUijF+0iXOWOskLpDqtXuk/anskpyJ/KstPbreHKVSE4DHqxgGf0ZUn7Z4BZynIGfAK/zizsIcRQwFccBHIsgi0AT+HBdXnxGWBK9LbeSnCzotqLTPEBrV9LhZsUGcY4B+HB1qTOS1PF2sv+/UDvmgWtM9PX3FrzuB8uy8gR+vf0XYJadaL6x0NlRRcIpE5R84oWuaarSfoNr3prFbh+EkYctODHmoiVIvqdfUspqRdZaQIDAQAB";
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String getSQK() {
        if (TextUtils.isEmpty(f2069g)) {
            try {
                f2069g = m2206a("Y.:]\"8MV9[+>88\\?");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f2069g;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String handleEncryption(Context context, byte[] bArr) {
        Object objInvokeMethod = PlatformUtil.invokeMethod(decodeString(m2205a(), true, this.f2074a), decodeString("YGlmbGRtTWZrenF4fGFnZg=="), null, new Class[]{Context.class, byte[].class}, new Object[]{context, bArr});
        if (objInvokeMethod != null) {
            return String.valueOf(objInvokeMethod);
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public boolean isV3Encryption() {
        return this.f2077d;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public void recordEncryptionResources(String str, JSONObject jSONObject) {
        PlatformUtil.invokeMethod(decodeString(m2205a(), true, this.f2074a), decodeString("em1rZ3psTWZrenF4fGFnZlpte2d9emttew=="), null, new Class[]{String.class, JSONObject.class}, new Object[]{str, jSONObject});
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public boolean recordEncryptionV3Resources(String str, String str2) {
        if (this.f2075b != null && !PdrUtil.isEmpty(str2)) {
            this.f2077d = this.f2075b.m891dt(str, str2.getBytes());
        }
        return this.f2077d;
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public void removeData(String str) {
        PlatformUtil.invokeMethod(decodeString(m2205a(), true, this.f2074a), "removeData", null, new Class[]{String.class}, new Object[]{str});
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String decryptStr(String str, byte b) {
        try {
            return m2207a(str, b);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private String m2207a(String str, byte b) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes("GBK");
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] ^ b);
        }
        return new String(bytes, "GBK");
    }

    @Override // io.dcloud.common.DHInterface.IConfusionMgr
    public String decodeString(String str, boolean z, int i) throws UnsupportedEncodingException {
        boolean z2;
        if (PdrUtil.isEmpty(str)) {
            return str;
        }
        if (str.startsWith("##")) {
            str = str.substring(2);
            z2 = true;
        } else {
            z2 = false;
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        if (z) {
            try {
                String str2 = new String(bArrDecode);
                if (str2.contains("*6a3d88fa-4ba0-479f-9422-e5aabe15897b")) {
                    String strSubstring = str2.substring(0, str2.indexOf("*6a3d88fa-4ba0-479f-9422-e5aabe15897b"));
                    if (Integer.valueOf(str2.substring(r0 + 37)).intValue() - 64 == i) {
                        if (z2) {
                            bArrDecode = Base64.decode(strSubstring, 2);
                        } else {
                            bArrDecode = strSubstring.getBytes("utf-8");
                        }
                        for (int i2 = 0; i2 < bArrDecode.length; i2++) {
                            bArrDecode[i2] = (byte) (bArrDecode[i2] ^ i);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return new String(bArrDecode, "utf-8");
    }

    /* renamed from: a */
    private String m2205a() {
        return "amwtZ2BvbHZnLWVmYnd2cWYtYGUtYEVmYnd2cWZKbnNvKjZhM2Q4OGZhLTRiYTAtNDc5Zi05NDIyLWU1YWFiZTE1ODk3YjY3";
    }
}
