package io.dcloud.p038p;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.common.callercontext.ContextChain;
import com.taobao.weex.common.WXConfig;
import com.taobao.weex.p023ui.component.WXBasicComponentType;
import io.dcloud.common.util.CreateShortResultReceiver;
import io.dcloud.common.util.net.NetWork;
import io.dcloud.p038p.C1888r1;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.d0 */
/* loaded from: classes2.dex */
public abstract class AbstractC1798d0 {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.d0$a */
    class a extends ArrayList {
        a() {
            addAll(AbstractC1894s1.f2367a);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.d0$b */
    class b implements C1888r1.b {

        /* renamed from: a */
        final /* synthetic */ String f1697a;

        /* renamed from: b */
        final /* synthetic */ HashMap f1698b;

        /* renamed from: c */
        final /* synthetic */ String[] f1699c;

        b(String str, HashMap map, String[] strArr) {
            this.f1697a = str;
            this.f1698b = map;
            this.f1699c = strArr;
        }

        @Override // io.dcloud.p038p.C1888r1.b
        /* renamed from: a */
        public void mo1851a(C1888r1.a aVar) {
        }

        @Override // io.dcloud.p038p.C1888r1.b
        /* renamed from: b */
        public boolean mo1852b(C1888r1.a aVar) {
            byte[] bArrM2462a = AbstractC1860m3.m2462a(aVar.m2626a(), this.f1697a, this.f1698b, this.f1699c);
            if (bArrM2462a == null) {
                return false;
            }
            String str = new String(bArrM2462a, StandardCharsets.UTF_8);
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            AbstractC1801d3.m1865c("uniAD-Commit_A", str);
            return true;
        }

        @Override // io.dcloud.p038p.C1888r1.b
        public void onNoOnePicked() {
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.d0$c */
    class c extends ArrayList {
        c() {
            addAll(AbstractC1894s1.f2372f);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.d0$d */
    class d implements C1888r1.b {

        /* renamed from: a */
        final /* synthetic */ String f1700a;

        /* renamed from: b */
        final /* synthetic */ HashMap f1701b;

        d(String str, HashMap map) {
            this.f1700a = str;
            this.f1701b = map;
        }

        @Override // io.dcloud.p038p.C1888r1.b
        /* renamed from: a */
        public void mo1851a(C1888r1.a aVar) {
        }

        @Override // io.dcloud.p038p.C1888r1.b
        /* renamed from: b */
        public boolean mo1852b(C1888r1.a aVar) {
            byte[] bArrM2459a = AbstractC1860m3.m2459a(aVar.m2626a(), this.f1700a, this.f1701b);
            if (bArrM2459a == null) {
                return false;
            }
            String str = new String(bArrM2459a, StandardCharsets.UTF_8);
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            AbstractC1801d3.m1865c("uniAD-Commit_F", str);
            return true;
        }

        @Override // io.dcloud.p038p.C1888r1.b
        public void onNoOnePicked() {
        }
    }

    /* renamed from: a */
    public static void m1845a(Context context, String str, String str2, String str3, int i, String str4) {
        m1847a(context, null, null, str2, str, str3, i, str4, null, null, null);
    }

    /* renamed from: b */
    private static Map m1850b(Context context, String str, String str2, int i, String str3, HashMap map) throws NoSuchMethodException, SecurityException, UnsupportedEncodingException {
        String strEncode;
        String str4;
        try {
            strEncode = URLEncoder.encode(Build.MODEL, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            strEncode = "";
        }
        try {
            str4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused2) {
            str4 = "";
        }
        String strM2795a = AbstractC1915v4.m2795a(context, true, true);
        HashMap map2 = new HashMap();
        map2.put(ContextChain.TAG_PRODUCT, "a");
        map2.put("appid", str);
        map2.put(CreateShortResultReceiver.KEY_VERSIONNAME, str4);
        map2.put("at", Integer.valueOf(i));
        map2.put("psdk", Integer.valueOf(AbstractC1857m0.m2442c()));
        map2.put(WXConfig.f334os, Integer.valueOf(Build.VERSION.SDK_INT));
        map2.put("adpid", str3);
        if (strM2795a.endsWith("&ie=1")) {
            strM2795a = strM2795a.replace("&ie=1", "");
            map2.put("ie", 1);
        } else if (strM2795a.endsWith("&ie=0")) {
            strM2795a = strM2795a.replace("&ie=0", "");
            map2.put("ie", 0);
        }
        map2.put("imei", strM2795a);
        map2.put("md", strEncode);
        map2.put("vd", Build.MANUFACTURER);
        map2.put("net", AbstractC1873o4.m2549d(context));
        map2.put("vb", AbstractC1857m0.m2439a());
        map2.put("t", Long.valueOf(System.currentTimeMillis()));
        map2.put("mc", AbstractC1857m0.m2440a(context));
        map2.put("paid", str2);
        map2.put("oaid", C1866n3.m2509a().m2513c(context));
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    /* renamed from: a */
    public static void m1847a(Context context, String str, String str2, String str3, String str4, String str5, int i, String str6, HashMap map, String str7, String str8) {
        m1846a(context, str4, str3, str5, i, null, null, null, str, str2, str6, null, map, str7, str8, null, null);
    }

    /* renamed from: a */
    public static void m1848a(Context context, String str, String str2, String str3, String str4, String str5, int i, String str6, HashMap map, String str7, String str8, String str9, String str10) throws NoSuchMethodException, SecurityException, UnsupportedEncodingException {
        m1846a(context, str4, str3, str5, i, null, null, null, str, str2, str6, null, map, str7, str8, str9, str10);
    }

    /* renamed from: a */
    public static void m1846a(Context context, String str, String str2, String str3, int i, String str4, String str5, JSONObject jSONObject, String str6, String str7, String str8, String str9, HashMap map, String str10, String str11, String str12, String str13) throws NoSuchMethodException, SecurityException, UnsupportedEncodingException {
        String strEncode;
        JSONObject jSONObjectOptJSONObject;
        Map mapM1850b = m1850b(context, str, str3, i, str8, map);
        if (str10 != null) {
            mapM1850b.put("rid", str10);
        }
        if (str11 != null) {
            mapM1850b.put("cpm", str11);
        }
        if (str6 != null) {
            mapM1850b.put("mediaId", str6);
        }
        if (str12 != null) {
            mapM1850b.put("csv", str12);
        }
        if (str13 != null) {
            mapM1850b.put("cav", str13);
        }
        if (str7 != null) {
            mapM1850b.put("slotId", str7);
        }
        if (i == 32) {
            mapM1850b.put("dec", str4);
            mapM1850b.put("dem", str5);
        }
        if (i == 41 && jSONObject != null && str6 == null) {
            if (jSONObject.has(WXBasicComponentType.IMG)) {
                mapM1850b.put(WXBasicComponentType.IMG, AbstractC1808e3.m1920a(jSONObject.optString(WXBasicComponentType.IMG)).toLowerCase(Locale.ENGLISH));
            }
            if (jSONObject.has("dw")) {
                mapM1850b.put("dw", jSONObject.optString("dw"));
            }
            if (jSONObject.has("dh")) {
                mapM1850b.put("dh", jSONObject.optString("dh"));
            }
            if (jSONObject.has("click_coord") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("click_coord")) != null) {
                mapM1850b.put("click_coord", jSONObjectOptJSONObject.toString());
            }
        }
        mapM1850b.put("tid", str2);
        HashMap map2 = new HashMap();
        map2.put(NetWork.CONTENT_TYPE, "application/x-www-form-urlencoded;charset=utf-8");
        try {
            strEncode = URLEncoder.encode(Base64.encodeToString(AbstractC1797d.m1843b(AbstractC1831h5.m2171a(new JSONObject(mapM1850b).toString()), AbstractC1820g1.m2025b(), AbstractC1820g1.m2023a()), 2), "utf-8");
        } catch (UnsupportedEncodingException unused) {
            strEncode = null;
        }
        C1888r1.m2622a().m2624a(context, new a(), "CAA_" + i, new b("edata=" + strEncode, map2, new String[1]));
    }

    /* renamed from: a */
    public static void m1844a(Context context, String str, String str2, int i, String str3, HashMap map) throws UnsupportedEncodingException {
        String strEncode;
        try {
            strEncode = URLEncoder.encode(Base64.encodeToString(AbstractC1797d.m1843b(AbstractC1831h5.m2171a(new JSONObject(m1850b(context, str, str2, i, str3, map)).toString()), AbstractC1820g1.m2025b(), AbstractC1820g1.m2023a()), 2), "utf-8");
        } catch (UnsupportedEncodingException unused) {
            strEncode = null;
        }
        HashMap map2 = new HashMap();
        map2.put(NetWork.CONTENT_TYPE, "application/x-www-form-urlencoded;charset=utf-8");
        C1888r1.m2622a().m2624a(context, new c(), "RSP", new d("edata=" + strEncode, map2));
    }

    /* renamed from: a */
    public static void m1849a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8) throws UnsupportedEncodingException {
        String strEncode;
        String strEncode2;
        String str9 = "";
        try {
            strEncode = URLEncoder.encode(Build.MODEL, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            strEncode = "";
        }
        try {
            str9 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused2) {
        }
        HashMap map = new HashMap();
        map.put(ContextChain.TAG_PRODUCT, "a");
        map.put("appid", str);
        map.put(CreateShortResultReceiver.KEY_VERSIONNAME, str9);
        map.put("psdk", Integer.valueOf(AbstractC1857m0.m2442c()));
        map.put(WXConfig.f334os, Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("adpid", str2);
        map.put("md", strEncode);
        map.put("vd", Build.MANUFACTURER);
        map.put("vb", AbstractC1857m0.m2439a());
        map.put("t", Long.valueOf(System.currentTimeMillis()));
        map.put("mc", AbstractC1857m0.m2440a(context));
        map.put("paid", str3);
        if (str4 != null) {
            map.put("mediaId", str4);
        }
        if (str5 != null) {
            map.put("slotId", str5);
        }
        if (str8 != null) {
            map.put("rid", str8);
            AbstractC1801d3.m1863b("uniad", str8);
        }
        map.put("gcpm", str6);
        map.put("currency", str7);
        map.put("pt", Integer.valueOf(i));
        try {
            strEncode2 = URLEncoder.encode(Base64.encodeToString(AbstractC1797d.m1843b(AbstractC1831h5.m2171a(new JSONObject(map).toString()), AbstractC1820g1.m2025b(), AbstractC1820g1.m2023a()), 2), "utf-8");
        } catch (UnsupportedEncodingException unused3) {
            strEncode2 = null;
        }
        HashMap map2 = new HashMap();
        map2.put(NetWork.CONTENT_TYPE, "application/x-www-form-urlencoded;charset=utf-8");
        byte[] bArrM2459a = AbstractC1860m3.m2459a(AbstractC1894s1.f2373g.m2626a(), "edata=" + strEncode2, map2);
        if (bArrM2459a != null) {
            String str10 = new String(bArrM2459a, StandardCharsets.UTF_8);
            if (TextUtils.isEmpty(str10)) {
                return;
            }
            AbstractC1801d3.m1865c("uniAD-Commit_P", str10);
        }
    }
}
