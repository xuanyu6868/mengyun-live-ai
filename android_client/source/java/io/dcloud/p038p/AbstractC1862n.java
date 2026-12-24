package io.dcloud.p038p;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.feature.p034gg.AolSplashUtil;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.module.DCBaseAOL;
import java.io.File;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.n */
/* loaded from: classes2.dex */
public abstract class AbstractC1862n {

    /* renamed from: a */
    private static Boolean f2189a;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.n$a */
    public static class a {

        /* renamed from: a */
        public boolean f2190a = true;

        /* renamed from: b */
        public int f2191b;

        /* renamed from: c */
        public int f2192c;

        /* renamed from: d */
        public List f2193d;
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.n$b */
    static class b {

        /* renamed from: a */
        private double f2194a;

        /* renamed from: b */
        private double f2195b;

        /* renamed from: c */
        private String f2196c;

        /* renamed from: a */
        public String m2494a() {
            return this.f2196c;
        }

        /* renamed from: a */
        public void m2495a(double d, double d2, String str) {
            this.f2194a = d;
            this.f2195b = d2;
            this.f2196c = str;
        }

        /* renamed from: a */
        public boolean m2496a(double d) {
            return d >= this.f2194a && d < this.f2195b;
        }
    }

    /* renamed from: a */
    private static void m2480a(Context context, Boolean bool) {
        try {
            AbstractC1917w0.m2804a((bool.booleanValue() ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT).getBytes(), 0, m2491e(context).replaceAll("/ad/", "/") + "AdEnable.dat");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m2487b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m2480a(context, Boolean.valueOf(Integer.parseInt(str) == 1));
    }

    /* renamed from: c */
    public static void m2489c(Context context, String str) {
        f2189a = Boolean.valueOf("1".equals(str));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC1816f4.m2001a(context, AolSplashUtil.showCountADReward, "_is_gm_channel", str);
    }

    /* renamed from: d */
    public static boolean m2490d(Context context) {
        try {
            String strM2493g = m2493g(context);
            return strM2493g == null ? m2485b(context).booleanValue() : "1".equals(strM2493g.replaceAll("\n", ""));
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* renamed from: e */
    private static String m2491e(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return "/sdcard/Android/data/" + context.getPackageName() + "/cache/ad/";
        }
        return externalCacheDir.getAbsolutePath() + "/ad/";
    }

    /* renamed from: f */
    public static boolean m2492f(Context context) {
        if (f2189a == null) {
            f2189a = Boolean.valueOf("1".equals(AbstractC1816f4.m2000a(context, AolSplashUtil.showCountADReward, "_is_gm_channel")));
        }
        return f2189a.booleanValue();
    }

    /* renamed from: g */
    public static String m2493g(Context context) {
        String str = m2491e(context).replaceAll("/ad/", "/") + "AdEnable.dat";
        try {
            if (AbstractC1917w0.m2806a(str)) {
                return new String(AbstractC1917w0.m2812e(str));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static Boolean m2485b(Context context) {
        try {
            return Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("DCLOUD_AD_SPLASH", false));
        } catch (Exception e) {
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    /* renamed from: c */
    public static String m2488c(Context context) {
        return AbstractC1816f4.m2000a(context, AolSplashUtil.showCountADReward, "servertime");
    }

    /* renamed from: a */
    public static void m2482a(Context context, String str, String str2) throws JSONException {
        JSONObject jSONObject;
        String strM2000a = AbstractC1816f4.m2000a(context, AolSplashUtil.showCountADReward, str);
        try {
            if (TextUtils.isEmpty(strM2000a)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strM2000a);
            }
            if (jSONObject.has(str2)) {
                jSONObject.put(str2, jSONObject.optInt(str2) + 1);
            } else {
                jSONObject.put(str2, 1);
            }
            AbstractC1816f4.m2001a(context, AolSplashUtil.showCountADReward, str, jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    /* renamed from: b */
    public static String m2486b(DCBaseAOL dCBaseAOL) {
        IAdAdapter iAdAdapterM1876b;
        if (!dCBaseAOL.isCustom() || (iAdAdapterM1876b = C1804e.m1872b().m1876b(dCBaseAOL.getType())) == null) {
            return null;
        }
        return iAdAdapterM1876b.getSDKVersion();
    }

    /* renamed from: a */
    public static void m2479a(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(AolSplashUtil.showCountADReward, 0).edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    /* renamed from: a */
    public static void m2481a(Context context, String str) {
        AbstractC1816f4.m2001a(context, AolSplashUtil.showCountADReward, "servertime", str);
    }

    /* renamed from: a */
    public static boolean m2484a(long j, long j2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(j2);
        return gregorianCalendar.get(1) == gregorianCalendar2.get(1) && gregorianCalendar.get(2) == gregorianCalendar2.get(2) && gregorianCalendar.get(5) == gregorianCalendar2.get(5);
    }

    /* renamed from: a */
    public static List m2477a(Context context, List list, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        String strOptString;
        int iOptInt;
        AbstractC1801d3.m1860a(String.valueOf(str) + "---STA---" + list.toString());
        if (jSONObject != null && jSONObject.length() > 0 && list.size() > 1) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!list.contains(next)) {
                    itKeys.remove();
                } else if (jSONObject.optInt(next) <= 0) {
                    itKeys.remove();
                }
            }
            ArrayList arrayList = new ArrayList(m2478a(jSONObject));
            if (list.size() != arrayList.size()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (!arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            }
            list = arrayList;
        }
        AbstractC1801d3.m1860a(String.valueOf(str) + "---PRE---" + list.toString());
        if (jSONObject2 != null && jSONObject2.length() > 0 && list.size() > 1) {
            try {
                jSONObject3 = new JSONObject(AbstractC1816f4.m2000a(context, AolSplashUtil.showCountADReward, str));
            } catch (Exception unused) {
                jSONObject3 = null;
            }
            boolean z = true;
            int i = 0;
            while (jSONObject3 != null && z && i < list.size()) {
                i++;
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray((String) list.get(0));
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 1) {
                    strOptString = jSONArrayOptJSONArray.optString(0);
                    iOptInt = jSONArrayOptJSONArray.optInt(1);
                } else {
                    strOptString = "";
                    iOptInt = 0;
                }
                if (iOptInt > jSONObject3.optInt(strOptString) || iOptInt == 0) {
                    z = false;
                } else {
                    list.add((String) list.remove(0));
                }
            }
        }
        AbstractC1801d3.m1860a(String.valueOf(str) + "---AFT---" + list.toString());
        return list;
    }

    /* renamed from: a */
    private static List m2478a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && jSONObject.length() != 0) {
            if (jSONObject.length() == 1) {
                arrayList.add(jSONObject.keys().next());
                return arrayList;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < jSONObject.length(); i++) {
                arrayList2.add(new b());
            }
            while (arrayList2.size() > 1) {
                b bVarM2475a = m2475a(arrayList2, m2473a(jSONObject, arrayList2));
                if (bVarM2475a != null) {
                    jSONObject.remove(bVarM2475a.m2494a());
                    arrayList2.remove(bVarM2475a);
                    arrayList.add(bVarM2475a.m2494a());
                }
            }
            arrayList.add(((b) arrayList2.get(0)).m2494a());
        }
        return arrayList;
    }

    /* renamed from: a */
    private static int m2473a(JSONObject jSONObject, ArrayList arrayList) {
        Iterator<String> itKeys = jSONObject.keys();
        int iOptInt = 0;
        int i = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            double d = iOptInt;
            iOptInt += jSONObject.optInt(next);
            ((b) arrayList.get(i)).m2495a(d, iOptInt, next);
            i++;
        }
        return iOptInt;
    }

    /* renamed from: a */
    private static b m2475a(ArrayList arrayList, int i) {
        double dRandom = Math.random() * i;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b bVar = (b) obj;
            if (bVar.m2496a(dRandom)) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m2483a(List list) {
        if (list.size() > 1) {
            for (int i = 0; i < list.size() - 1; i++) {
                int i2 = 0;
                while (i2 < (list.size() - i) - 1) {
                    int i3 = i2 + 1;
                    if (((DCBaseAOL) list.get(i3)).getBiddingECPM() > ((DCBaseAOL) list.get(i2)).getBiddingECPM()) {
                        DCBaseAOL dCBaseAOL = (DCBaseAOL) list.get(i2);
                        list.set(i2, (DCBaseAOL) list.get(i3));
                        list.set(i3, dCBaseAOL);
                    }
                    i2 = i3;
                }
            }
        }
    }

    /* renamed from: a */
    public static a m2474a(int i, List... listArr) {
        int biddingECPM;
        int biddingECPM2;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (List list : listArr) {
            arrayList.addAll(list);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        m2483a(arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.size() > i) {
            arrayList2.addAll(arrayList.subList(0, i));
            List<DCBaseAOL> listSubList = arrayList.subList(i, arrayList.size());
            biddingECPM = ((DCBaseAOL) arrayList2.get(0)).getBiddingECPM();
            biddingECPM2 = ((DCBaseAOL) listSubList.get(0)).getBiddingECPM();
            for (DCBaseAOL dCBaseAOL : listSubList) {
                if (dCBaseAOL.isSlotSupportBidding()) {
                    dCBaseAOL.biddingFail(biddingECPM, biddingECPM2, 2);
                }
            }
        } else {
            arrayList2.addAll(arrayList);
            biddingECPM = ((DCBaseAOL) arrayList2.get(0)).getBiddingECPM();
            biddingECPM2 = 0;
        }
        int size = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = true;
                break;
            }
            Object obj = arrayList2.get(i2);
            i2++;
            if (!((DCBaseAOL) obj).isSlotSupportBidding()) {
                break;
            }
        }
        a aVar = new a();
        aVar.f2190a = z;
        aVar.f2191b = biddingECPM;
        aVar.f2192c = biddingECPM2;
        aVar.f2193d = arrayList2;
        return aVar;
    }

    /* renamed from: a */
    public static String m2476a(DCBaseAOL dCBaseAOL) {
        IAdAdapter iAdAdapterM1876b;
        if (!dCBaseAOL.isCustom() || (iAdAdapterM1876b = C1804e.m1872b().m1876b(dCBaseAOL.getType())) == null) {
            return null;
        }
        return iAdAdapterM1876b.getAdapterSDKVersion();
    }
}
