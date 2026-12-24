package io.dcloud.p038p;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.common.adapter.util.CanvasHelper;
import io.dcloud.common.util.AESUtil;
import io.dcloud.common.util.Base64;
import io.dcloud.common.util.CreateShortResultReceiver;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.language.LanguageUtil;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.sdk.core.util.Const;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.b */
/* loaded from: classes2.dex */
public class C1783b {

    /* renamed from: j */
    private static C1783b f1633j;

    /* renamed from: a */
    private volatile Context f1634a;

    /* renamed from: b */
    private boolean f1635b = false;

    /* renamed from: c */
    private JSONObject f1636c = new JSONObject();

    /* renamed from: d */
    private JSONObject f1637d = new JSONObject();

    /* renamed from: e */
    private JSONObject f1638e = new JSONObject();

    /* renamed from: f */
    private JSONObject f1639f = new JSONObject();

    /* renamed from: g */
    private JSONObject f1640g = new JSONObject();

    /* renamed from: h */
    private JSONObject f1641h = new JSONObject();

    /* renamed from: i */
    private Handler f1642i = new a();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.b$a */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                C1783b.this.m1718a();
            } catch (Exception unused) {
            }
            sendEmptyMessageDelayed(1, Double.valueOf((Math.random() + 1.0d) * 1000.0d * 60.0d).longValue());
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.b$b */
    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                C1783b.this.m1718a();
            } catch (Exception e) {
                e.printStackTrace();
            }
            sendEmptyMessageDelayed(1, Double.valueOf((Math.random() + 1.0d) * 1000.0d * 60.0d).longValue());
        }
    }

    private C1783b() {
        if (f1633j != null) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    private String m1722b(String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = this.f1634a.getPackageManager().getPackageInfo(this.f1634a.getPackageName(), 128).applicationInfo;
            return (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? "" : bundle.getString(str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    private void m1724c() throws JSONException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        if (this.f1637d.length() > 0) {
            return;
        }
        try {
            this.f1637d.put("r", "1");
            this.f1637d.put(CreateShortResultReceiver.KEY_VERSIONNAME, (String) Class.forName(AbstractC1813f1.m1991b("kge&jmara&n}{agf&JmaRa{")).getMethod(AbstractC1813f1.m1991b("om|[lc^mz{agf"), null).invoke(null, null));
        } catch (Exception unused) {
        }
        try {
            try {
                Class.forName(AbstractC1813f1.m1991b("ag&lkdg}l&{lc&xgdq&ilix|mz&k}{|ge&jr&K}{|geJRIlix|mz"));
                this.f1637d.put("ada", "1");
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            this.f1637d.put("ada", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #1 {Exception -> 0x007e, blocks: (B:3:0x000d, B:5:0x0018, B:7:0x001c, B:9:0x002a, B:13:0x0033, B:16:0x005e, B:18:0x0079), top: B:22:0x000d }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map m1725d() throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        HashMap map = new HashMap();
        map.put("app_id", "");
        try {
            byte[] bArrDecode2bytes = Base64.decode2bytes(AbstractC1897s4.m2694a(1));
            if (bArrDecode2bytes == null) {
                m1719a(4);
                return map;
            }
            String strDecrypt = AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), bArrDecode2bytes);
            if (strDecrypt == null) {
                m1719a(4);
                return map;
            }
            Class<?> cls = null;
            try {
                try {
                    Class<?> cls2 = Class.forName(strDecrypt);
                    return (Map) cls2.getMethod("NM_getCustomInfo", null).invoke(cls2.newInstance(), null);
                } catch (Exception unused) {
                    Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(8))));
                    if (cls == null) {
                        map.put("app_id", "unknow");
                    }
                    return map;
                }
            } catch (Exception unused2) {
                cls = Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(9))));
                Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(8))));
                if (cls == null) {
                }
                return map;
            }
        } catch (Exception unused3) {
        }
    }

    /* renamed from: e */
    private String m1726e() throws NoSuchFieldException, IOException, SecurityException {
        byte[] bArrDecode2bytes = Base64.decode2bytes(AbstractC1897s4.m2694a(12));
        if (bArrDecode2bytes == null) {
            m1719a(4);
            return "";
        }
        String strDecrypt = AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), bArrDecode2bytes);
        if (strDecrypt == null) {
            m1719a(4);
            return "";
        }
        try {
            Field declaredField = Class.forName(strDecrypt).getDeclaredField("appId");
            declaredField.setAccessible(true);
            return (String) declaredField.get(null);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: f */
    private String m1727f() throws IllegalAccessException, IOException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        byte[] bArrDecode2bytes = Base64.decode2bytes(AbstractC1897s4.m2694a(2));
        if (bArrDecode2bytes == null) {
            m1719a(4);
            return "";
        }
        String strDecrypt = AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), bArrDecode2bytes);
        if (strDecrypt == null) {
            m1719a(4);
            return "";
        }
        for (List list : AbstractC1897s4.m2696b()) {
            try {
                Class<?> cls = Class.forName(AbstractC1813f1.m1991b((String) list.get(0)));
                return (String) cls.getMethod(AbstractC1813f1.m1991b((String) list.get(2)), null).invoke(cls.getDeclaredMethod(AbstractC1813f1.m1991b((String) list.get(1)), null).invoke(null, null), null);
            } catch (Exception unused) {
            }
        }
        try {
            Class<?> cls2 = Class.forName(strDecrypt);
            Object objInvoke = cls2.getMethod("getAppStatus", null).invoke(cls2.getMethod("getInstance", null).invoke(null, null), null);
            if (objInvoke != null) {
                return (String) objInvoke.getClass().getMethod("getAPPID", null).invoke(objInvoke, null);
            }
        } catch (Exception unused2) {
        }
        return "";
    }

    /* renamed from: g */
    private void m1728g() throws JSONException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        if (this.f1639f.length() > 0) {
            return;
        }
        try {
            this.f1639f.put("r", "1");
            this.f1639f.put(CreateShortResultReceiver.KEY_VERSIONNAME, (String) Class.forName(AbstractC1813f1.m1991b("kge&iddaifkm&{{x&il&ixa&[IIddaifkmIl[lc")).getMethod(AbstractC1813f1.m1991b("om|Qg}\\}aILF[LC^mz{agf"), null).invoke(null, null));
        } catch (Exception unused) {
        }
        try {
            try {
                Class.forName(AbstractC1813f1.m1991b("ag&lkdg}l&{lc&xgdq&ilix|mz&k}{|ge&q|&K}{|geQ\\Ilix|mz"));
                this.f1639f.put("ada", "1");
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            this.f1639f.put("ada", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* renamed from: h */
    private void m1729h() throws JSONException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        if (this.f1638e.length() > 0) {
            return;
        }
        try {
            this.f1638e.put("r", "1");
            this.f1638e.put(CreateShortResultReceiver.KEY_VERSIONNAME, (String) Class.forName(AbstractC1813f1.m1991b("kge&baiil{&il~a{|i&{lc&Il~a{|i[lc")).getMethod(AbstractC1813f1.m1991b("om^mz{agf"), null).invoke(null, null));
        } catch (Exception unused) {
        }
        try {
            try {
                Class.forName(AbstractC1813f1.m1991b("kge&baiil{&}fail&Il~a{|iK}{|geIlix|mz"));
                this.f1638e.put("ada", "1");
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            this.f1638e.put("ada", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* renamed from: i */
    private String m1730i() throws IOException {
        byte[] bArrDecode2bytes = Base64.decode2bytes(AbstractC1897s4.m2694a(10));
        if (bArrDecode2bytes == null) {
            m1719a(4);
            return "";
        }
        String strDecrypt = AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), bArrDecode2bytes);
        if (strDecrypt == null) {
            m1719a(4);
            return "";
        }
        try {
            return (String) Class.forName(strDecrypt).getMethod("getAppId", null).invoke(null, null);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: j */
    private String m1731j() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            for (List list : AbstractC1897s4.m2697c()) {
                try {
                    Class<?> cls = Class.forName(AbstractC1813f1.m1991b((String) list.get(0)));
                    Method declaredMethod = cls.getDeclaredMethod(AbstractC1813f1.m1991b((String) list.get(1)), null);
                    declaredMethod.setAccessible(true);
                    return (String) cls.getMethod(AbstractC1813f1.m1991b((String) list.get(2)), null).invoke(declaredMethod.invoke(null, null), null);
                } catch (Exception unused) {
                }
            }
            return "";
        } catch (Exception unused2) {
            return "";
        }
    }

    /* renamed from: k */
    private String m1732k() throws IllegalAccessException, NoSuchMethodException, IOException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        byte[] bArrDecode2bytes = Base64.decode2bytes(AbstractC1897s4.m2694a(11));
        if (bArrDecode2bytes == null) {
            m1719a(4);
            return "";
        }
        String strDecrypt = AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), bArrDecode2bytes);
        if (strDecrypt == null) {
            m1719a(4);
            return "";
        }
        try {
            Class<?> cls = Class.forName(strDecrypt);
            Object objInvoke = cls.getMethod("sharedAds", null).invoke(null, null);
            Method method = cls.getMethod("getAppId", null);
            method.setAccessible(true);
            return (String) method.invoke(objInvoke, null);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: l */
    private void m1733l() throws JSONException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        if (this.f1641h.length() > 0) {
            return;
        }
        try {
            this.f1641h.put("r", "1");
            this.f1641h.put(CreateShortResultReceiver.KEY_VERSIONNAME, (String) Class.forName(AbstractC1813f1.m1991b("kge&\u007fifoeia&ixx{lclmp&_EIl[lc")).getMethod(AbstractC1813f1.m1991b("om|[lc^mz{agf"), null).invoke(null, null));
        } catch (Exception unused) {
        }
        try {
            try {
                Class.forName(AbstractC1813f1.m1991b("kge&\u007fe&\u007feilix|mz}fail&_E[lcAfa|"));
                this.f1641h.put("ada", "1");
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            this.f1641h.put("ada", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* renamed from: m */
    private void m1734m() throws JSONException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        if (this.f1640g.length() > 0) {
            return;
        }
        try {
            this.f1640g.put("r", "1");
            this.f1640g.put(CreateShortResultReceiver.KEY_VERSIONNAME, (String) Class.forName(AbstractC1813f1.m1991b("kge&gk|gx}{&il&Gk|gx}{")).getMethod(AbstractC1813f1.m1991b("om|[lc^mz{agf"), null).invoke(null, null));
        } catch (Exception unused) {
        }
        try {
            try {
                Class.forName(AbstractC1813f1.m1991b("ag&lkdg}l&{lc&xgdq&ilix|mz&rq&RQILIlix|mz"));
                this.f1640g.put("ada", "1");
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            this.f1640g.put("ada", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* renamed from: o */
    public static C1783b m1735o() {
        if (f1633j == null) {
            synchronized (C1783b.class) {
                if (f1633j == null) {
                    f1633j = new C1783b();
                }
            }
        }
        return f1633j;
    }

    /* renamed from: n */
    public List m1737n() {
        ArrayList arrayList = new ArrayList();
        try {
            ActivityInfo[] activityInfoArr = this.f1634a.getPackageManager().getPackageInfo(this.f1634a.getPackageName(), 1).activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    arrayList.add(activityInfo.name);
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* renamed from: p */
    public void m1738p() {
        Handler handler = this.f1642i;
        if (handler != null) {
            this.f1635b = false;
            handler.removeMessages(1);
            this.f1642i = null;
        }
    }

    /* renamed from: a */
    public void m1736a(Context context) {
        Handler handler;
        if (!PdrUtil.checkIntl() || LanguageUtil.getDeviceDefCountry().equalsIgnoreCase(AbstractC1813f1.m1991b("KF"))) {
            this.f1634a = context;
            try {
                if (SDK.isUniMPSDK()) {
                    return;
                }
                if (Math.abs(Math.random() * 5.0d) == 5.0d && (handler = this.f1642i) != null) {
                    handler.removeMessages(1);
                    this.f1642i = null;
                }
                if (this.f1642i == null) {
                    this.f1642i = new b();
                }
                if (this.f1642i.hasMessages(1)) {
                    return;
                }
                this.f1642i.sendEmptyMessage(1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    private void m1723b() throws JSONException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        if (this.f1636c.length() > 0) {
            return;
        }
        try {
            this.f1636c.put("r", "1");
            this.f1636c.put(CreateShortResultReceiver.KEY_VERSIONNAME, (String) Class.forName(AbstractC1813f1.m1991b("kge&jial}&egjil{&{lc&ixa&Il[m||afo{")).getMethod(AbstractC1813f1.m1991b("om|[LC^mz{agf"), null).invoke(null, null));
        } catch (Exception unused) {
        }
        try {
            try {
                Class.forName(AbstractC1813f1.m1991b("ag&lkdg}l&{lc&xgdq&ilix|mz&jl&JLIlIlix|mz"));
                this.f1636c.put("ada", "1");
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            this.f1636c.put("ada", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(47:0|2|(1:10)(1:9)|11|(1:17)(1:16)|18|(1:24)(1:23)|25|(28:(65:27|(0)(1:30)|33|(62:35|(0)(1:38)|49|50|(2:54|(1:67)(2:(2:276|57)(2:60|(2:62|(2:274|64)))|67))(0)|68|(1:72)|73|(1:77)|78|(1:82)|83|(1:87)|88|(1:92)|93|(1:97)|98|268|99|(3:101|(4:103|280|104|(5:(3:107|290|108)(1:110)|296|111|(1:113)|114)(1:115))(1:116)|117)(0)|262|118|(3:120|(4:122|272|123|(6:125|286|126|278|127|128)(1:129))(1:130)|131)(0)|258|132|(3:134|(4:136|266|137|(6:139|284|140|270|141|142)(1:143))(1:144)|145)(0)|260|146|(3:148|(4:150|288|151|(3:294|153|154))(1:156)|157)(0)|160|(7:300|162|163|298|164|(2:166|(3:302|168|169))|(27:264|198|(1:(2:200|(2:305|202)(1:203))(2:304|204))|205|(2:292|207)|(1:209)|(1:211)|(1:213)|(1:215)|216|(1:218)|219|(1:221)|222|(1:224)|225|(1:227)|228|(1:230)|231|(1:233)|234|(1:236)|237|(1:239)|240|241)(1:307))(1:173)|174|(0)|196|264|198|(2:(0)(0)|203)|205|(0)|(0)|(0)|(0)|(0)|216|(0)|219|(0)|222|(0)|225|(0)|228|(0)|231|(0)|234|(0)|237|(0)|240|241)(1:39)|40|(1:49)(2:44|(2:282|46))|50|(3:52|54|(0)(0))(0)|68|(2:70|72)(0)|73|(2:75|77)(0)|78|(2:80|82)(0)|83|(2:85|87)(0)|88|(2:90|92)(0)|93|(2:95|97)(0)|98|268|99|(0)(0)|262|118|(0)(0)|258|132|(0)(0)|260|146|(0)(0)|160|(0)(0)|174|(0)|196|264|198|(2:(0)(0)|203)|205|(0)|(0)|(0)|(0)|(0)|216|(0)|219|(0)|222|(0)|225|(0)|228|(0)|231|(0)|234|(0)|237|(0)|240|241)(1:31)|264|198|(2:(0)(0)|203)|205|(0)|(0)|(0)|(0)|(0)|216|(0)|219|(0)|222|(0)|225|(0)|228|(0)|231|(0)|234|(0)|237|(0)|240|241)|32|33|(0)(0)|40|(2:42|49)(0)|50|(0)(0)|68|(0)(0)|73|(0)(0)|78|(0)(0)|83|(0)(0)|88|(0)(0)|93|(0)(0)|98|268|99|(0)(0)|262|118|(0)(0)|258|132|(0)(0)|260|146|(0)(0)|160|(0)(0)|174|(0)|196|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(74:0|2|(1:10)(1:9)|11|(1:17)(1:16)|18|(1:24)(1:23)|25|(65:27|(0)(1:30)|33|(62:35|(0)(1:38)|49|50|(2:54|(1:67)(2:(2:276|57)(2:60|(2:62|(2:274|64)))|67))(0)|68|(1:72)|73|(1:77)|78|(1:82)|83|(1:87)|88|(1:92)|93|(1:97)|98|268|99|(3:101|(4:103|280|104|(5:(3:107|290|108)(1:110)|296|111|(1:113)|114)(1:115))(1:116)|117)(0)|262|118|(3:120|(4:122|272|123|(6:125|286|126|278|127|128)(1:129))(1:130)|131)(0)|258|132|(3:134|(4:136|266|137|(6:139|284|140|270|141|142)(1:143))(1:144)|145)(0)|260|146|(3:148|(4:150|288|151|(3:294|153|154))(1:156)|157)(0)|160|(7:300|162|163|298|164|(2:166|(3:302|168|169))|(27:264|198|(1:(2:200|(2:305|202)(1:203))(2:304|204))|205|(2:292|207)|(1:209)|(1:211)|(1:213)|(1:215)|216|(1:218)|219|(1:221)|222|(1:224)|225|(1:227)|228|(1:230)|231|(1:233)|234|(1:236)|237|(1:239)|240|241)(1:307))(1:173)|174|(0)|196|264|198|(2:(0)(0)|203)|205|(0)|(0)|(0)|(0)|(0)|216|(0)|219|(0)|222|(0)|225|(0)|228|(0)|231|(0)|234|(0)|237|(0)|240|241)(1:39)|40|(1:49)(2:44|(2:282|46))|50|(3:52|54|(0)(0))(0)|68|(2:70|72)(0)|73|(2:75|77)(0)|78|(2:80|82)(0)|83|(2:85|87)(0)|88|(2:90|92)(0)|93|(2:95|97)(0)|98|268|99|(0)(0)|262|118|(0)(0)|258|132|(0)(0)|260|146|(0)(0)|160|(0)(0)|174|(0)|196|264|198|(2:(0)(0)|203)|205|(0)|(0)|(0)|(0)|(0)|216|(0)|219|(0)|222|(0)|225|(0)|228|(0)|231|(0)|234|(0)|237|(0)|240|241)(1:31)|32|33|(0)(0)|40|(2:42|49)(0)|50|(0)(0)|68|(0)(0)|73|(0)(0)|78|(0)(0)|83|(0)(0)|88|(0)(0)|93|(0)(0)|98|268|99|(0)(0)|262|118|(0)(0)|258|132|(0)(0)|260|146|(0)(0)|160|(0)(0)|174|(0)|196|264|198|(2:(0)(0)|203)|205|(0)|(0)|(0)|(0)|(0)|216|(0)|219|(0)|222|(0)|225|(0)|228|(0)|231|(0)|234|(0)|237|(0)|240|241|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x036f, code lost:
    
        r19 = r5;
        r5 = io.dcloud.sdk.core.util.Const.TYPE_PG;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x026f A[Catch: Exception -> 0x02ac, TRY_LEAVE, TryCatch #5 {Exception -> 0x02ac, blocks: (B:99:0x0269, B:101:0x026f), top: B:268:0x0269 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b9 A[Catch: Exception -> 0x02ee, TRY_LEAVE, TryCatch #2 {Exception -> 0x02ee, blocks: (B:118:0x02b3, B:120:0x02b9), top: B:262:0x02b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02fb A[Catch: Exception -> 0x0330, TRY_LEAVE, TryCatch #0 {Exception -> 0x0330, blocks: (B:132:0x02f5, B:134:0x02fb), top: B:258:0x02f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x033b A[Catch: Exception -> 0x036f, TRY_LEAVE, TryCatch #1 {Exception -> 0x036f, blocks: (B:146:0x0335, B:148:0x033b), top: B:260:0x0335 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03cd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0435 A[Catch: Exception -> 0x050d, TryCatch #3 {Exception -> 0x050d, blocks: (B:198:0x0415, B:200:0x0435, B:205:0x0448, B:240:0x04f1, B:203:0x0444), top: B:264:0x0415 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0467 A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x046c A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0473 A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0478 A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0483 A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0490 A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x049f A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04ae A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04bd A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04cc A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04db A[Catch: Exception -> 0x04f1, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04ea A[Catch: Exception -> 0x04f1, TRY_LEAVE, TryCatch #17 {Exception -> 0x04f1, blocks: (B:207:0x045d, B:209:0x0467, B:211:0x046c, B:213:0x0473, B:215:0x0478, B:216:0x047d, B:218:0x0483, B:219:0x048a, B:221:0x0490, B:222:0x0497, B:224:0x049f, B:225:0x04a6, B:227:0x04ae, B:228:0x04b5, B:230:0x04bd, B:231:0x04c4, B:233:0x04cc, B:234:0x04d3, B:236:0x04db, B:237:0x04e2, B:239:0x04ea), top: B:292:0x045d }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x045d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x038b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0447 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0158 A[PHI: r24 r28
  0x0158: PHI (r24v9 java.lang.String) = (r24v2 java.lang.String), (r24v2 java.lang.String), (r24v10 java.lang.String) binds: [B:41:0x0135, B:43:0x013b, B:38:0x0124] A[DONT_GENERATE, DONT_INLINE]
  0x0158: PHI (r28v2 java.util.Map) = (r28v0 java.util.Map), (r28v0 java.util.Map), (r28v3 java.util.Map) binds: [B:41:0x0135, B:43:0x013b, B:38:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1718a() throws JSONException, IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, SecurityException, ClassNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
        Map mapM1725d;
        String str;
        boolean zEquals;
        String strM1716a;
        String strM1727f;
        String strM1716a2;
        String strM1730i;
        String strM1716a3;
        int i;
        String strM1716a4;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        String str6;
        String strM1732k;
        Map map;
        String str7;
        String strM1726e;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str8;
        String str9;
        boolean z2;
        boolean z3;
        String str10;
        String str11;
        boolean z4;
        boolean z5;
        String str12;
        boolean z6;
        boolean z7;
        String str13;
        boolean z8;
        boolean z9;
        String strM1722b;
        String str14;
        boolean z10;
        int length;
        int i2;
        Method method;
        JSONArray jSONArrayM1717a;
        JSONArray jSONArrayM1717a2;
        JSONArray jSONArrayM1717a3;
        List listM1737n = m1737n();
        List listM2695a = AbstractC1897s4.m2695a();
        if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(1))) || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(4)))) {
            mapM1725d = m1725d();
            str = (String) mapM1725d.remove("app_id");
            zEquals = "unknow".equals(str);
            strM1716a = m1716a("UNIAD_CSJ_APPID", Const.TYPE_CSJ);
        } else {
            mapM1725d = null;
            str = null;
            zEquals = true;
            strM1716a = null;
        }
        if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(0)))) {
            strM1727f = m1727f();
            strM1716a2 = m1716a("UNIAD_GDT_APPID", Const.TYPE_GDT);
        } else {
            strM1727f = null;
            strM1716a2 = null;
        }
        if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(2)))) {
            strM1730i = m1730i();
            strM1716a3 = m1716a("UNIAD_KS_APPID", Const.TYPE_KS);
        } else {
            strM1716a3 = null;
            strM1730i = null;
        }
        try {
            if (listM1737n.size() != 0) {
                i = 1;
                if (!listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(5)))) {
                    z = zEquals;
                    str2 = null;
                    strM1716a4 = null;
                }
                String strM1991b = AbstractC1813f1.m1991b("kWixxal");
                str3 = str2;
                String strM1991b2 = AbstractC1813f1.m1991b("{Wixxal");
                String str15 = strM1716a4;
                String strM1991b3 = AbstractC1813f1.m1991b("{WixxalW`");
                JSONObject jSONObject3 = new JSONObject();
                String str16 = strM1716a3;
                JSONObject jSONObject4 = new JSONObject();
                str4 = strM1730i;
                str5 = strM1727f;
                if (listM1737n.size() == 0) {
                    str6 = strM1716a2;
                    if (!listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(3)))) {
                        map = mapM1725d;
                    }
                    str7 = Const.TYPE_CSJ;
                    if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(8)))) {
                        strM1726e = m1726e();
                        String strM1716a5 = m1716a("", "10028");
                        if (strM1726e == null) {
                            jSONObject = jSONObject3;
                        } else {
                            if (strM1716a5 == null) {
                                try {
                                    jSONObject4.put("r", "1");
                                    jSONObject4.put(strM1991b, strM1726e);
                                } catch (Exception unused) {
                                }
                            } else if (!strM1726e.equals(strM1716a5)) {
                                jSONObject = jSONObject3;
                                JSONArray jSONArrayM1717a4 = m1717a("10028");
                                if (!m1721a(strM1726e, jSONArrayM1717a4)) {
                                    try {
                                        jSONObject4.put("r", "1");
                                        jSONObject4.put(strM1991b, strM1726e);
                                        jSONObject4.put(strM1991b2, strM1716a5);
                                        jSONObject4.put(strM1991b3, jSONArrayM1717a4);
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                            jSONObject = jSONObject3;
                        }
                    }
                    if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(6)))) {
                        m1724c();
                    }
                    if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(7)))) {
                        m1729h();
                    }
                    if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(9)))) {
                        m1728g();
                    }
                    if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(10)))) {
                        m1734m();
                    }
                    if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(11)))) {
                        m1723b();
                    }
                    if (listM1737n.size() == 0 || listM1737n.contains(AbstractC1813f1.m1991b((String) listM2695a.get(12)))) {
                        m1733l();
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    JSONObject jSONObject6 = new JSONObject();
                    JSONObject jSONObject7 = new JSONObject();
                    JSONObject jSONObject8 = new JSONObject();
                    HashMap map2 = new HashMap();
                    if (!TextUtils.isEmpty(str)) {
                        if (str.equals(strM1716a)) {
                            jSONObject2 = jSONObject4;
                            str8 = str7;
                            str9 = "10028";
                        } else {
                            String str17 = strM1716a;
                            str8 = str7;
                            str9 = "10028";
                            try {
                                jSONArrayM1717a3 = m1717a(str8);
                            } catch (Exception unused3) {
                            }
                            if (m1721a(str, jSONArrayM1717a3)) {
                                jSONObject2 = jSONObject4;
                            } else {
                                if (z) {
                                    jSONObject2 = jSONObject4;
                                    try {
                                        m1719a(6);
                                    } catch (Exception unused4) {
                                    }
                                } else {
                                    jSONObject2 = jSONObject4;
                                }
                                try {
                                    map2.put("r", "1");
                                    map2.put(strM1991b, str);
                                    map2.put(strM1991b2, String.valueOf(str17));
                                    map2.put(strM1991b3, jSONArrayM1717a3);
                                    if (map != null) {
                                        map2.putAll(map);
                                    }
                                } catch (Exception unused5) {
                                }
                                z2 = false;
                            }
                        }
                        z2 = true;
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        String str18 = str6;
                        if (str5.equals(str18)) {
                            z3 = z2;
                            str10 = Const.TYPE_SGM;
                            str11 = Const.TYPE_GDT;
                        } else {
                            z3 = z2;
                            str11 = Const.TYPE_GDT;
                            try {
                                jSONArrayM1717a2 = m1717a(str11);
                            } catch (Exception unused6) {
                            }
                            if (m1721a(str5, jSONArrayM1717a2)) {
                                str10 = Const.TYPE_SGM;
                            } else {
                                str10 = Const.TYPE_SGM;
                                try {
                                    m1719a(6);
                                    try {
                                        jSONObject5.put("r", "1");
                                        jSONObject5.put(strM1991b, str5);
                                        jSONObject5.put(strM1991b2, String.valueOf(str18));
                                        jSONObject5.put(strM1991b3, jSONArrayM1717a2);
                                    } catch (Exception unused7) {
                                    }
                                    z4 = false;
                                } catch (Exception unused8) {
                                }
                            }
                        }
                        z4 = true;
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        if (str4.equals(str16)) {
                            z5 = z4;
                            str12 = Const.TYPE_KS;
                        } else {
                            z5 = z4;
                            try {
                                jSONArrayM1717a = m1717a(Const.TYPE_KS);
                            } catch (Exception unused9) {
                            }
                            if (m1721a(str4, jSONArrayM1717a)) {
                                str12 = Const.TYPE_KS;
                            } else {
                                str12 = Const.TYPE_KS;
                                try {
                                    m1719a(6);
                                    try {
                                        jSONObject6.put("r", "1");
                                        jSONObject6.put(strM1991b, str4);
                                        jSONObject6.put(strM1991b2, String.valueOf(str16));
                                        jSONObject6.put(strM1991b3, jSONArrayM1717a);
                                    } catch (Exception unused10) {
                                    }
                                    z6 = false;
                                } catch (Exception unused11) {
                                }
                            }
                        }
                        z6 = true;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        if (str3.equals(str15)) {
                            z7 = z6;
                            str13 = Const.TYPE_PG;
                        } else {
                            z7 = z6;
                            str13 = Const.TYPE_PG;
                            try {
                                JSONArray jSONArrayM1717a5 = m1717a(str13);
                                if (!m1721a(str3, jSONArrayM1717a5)) {
                                    try {
                                        jSONObject8.put("r", "1");
                                        jSONObject8.put(strM1991b, str3);
                                        jSONObject8.put(strM1991b2, String.valueOf(str15));
                                        jSONObject8.put(strM1991b3, jSONArrayM1717a5);
                                    } catch (Exception unused12) {
                                    }
                                    z8 = false;
                                }
                            } catch (Exception unused13) {
                                z8 = true;
                                z9 = z8;
                                strM1722b = m1722b(AbstractC1813f1.m1991b("kge&oggodm&iflzgal&oe{&il{&IXXDAKI\\AGFWAL"));
                                if (TextUtils.isEmpty(strM1722b)) {
                                }
                                z10 = true;
                                if (z3) {
                                }
                                Method[] declaredMethods = Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(7)))).getDeclaredMethods();
                                length = declaredMethods.length;
                                i2 = 0;
                                while (true) {
                                    if (i2 < length) {
                                    }
                                    i2++;
                                }
                                HashMap map3 = new HashMap();
                                map3.put("t", Integer.valueOf(i));
                                JSONObject jSONObject9 = new JSONObject();
                                if (!z3) {
                                }
                                if (!z5) {
                                }
                                if (!z7) {
                                }
                                if (!z10) {
                                }
                                if (!z9) {
                                }
                                if (jSONObject.length() > 0) {
                                }
                                if (jSONObject2.length() > 0) {
                                }
                                if (this.f1636c.length() > 0) {
                                }
                                if (this.f1637d.length() > 0) {
                                }
                                if (this.f1638e.length() > 0) {
                                }
                                if (this.f1639f.length() > 0) {
                                }
                                if (this.f1640g.length() > 0) {
                                }
                                if (this.f1641h.length() > 0) {
                                }
                                map3.put("rad", jSONObject9.toString());
                                method.setAccessible(true);
                                method.invoke(null, this.f1634a, map3);
                                this.f1635b = true;
                                return;
                            }
                        }
                        z8 = true;
                    }
                    z9 = z8;
                    strM1722b = m1722b(AbstractC1813f1.m1991b("kge&oggodm&iflzgal&oe{&il{&IXXDAKI\\AGFWAL"));
                    if (TextUtils.isEmpty(strM1722b)) {
                        try {
                            Class.forName(AbstractC1813f1.m1991b("kge&oggodm&iflzgal&oe{&il{&EgjadmIl{"));
                            str14 = str13;
                            try {
                                String strM1716a6 = m1716a(AbstractC1813f1.m1991b("kge&oggodm&iflzgal&oe{&il{&IXXDAKI\\AGFWAL"), Const.TYPE_GG);
                                if (!strM1722b.equals(strM1716a6)) {
                                    JSONArray jSONArrayM1717a6 = m1717a(Const.TYPE_GG);
                                    if (!m1721a(strM1722b, jSONArrayM1717a6)) {
                                        try {
                                            jSONObject7.put("r", "1");
                                            jSONObject7.put(strM1991b, strM1722b);
                                            jSONObject7.put(strM1991b2, String.valueOf(strM1716a6));
                                            jSONObject7.put(strM1991b3, jSONArrayM1717a6);
                                        } catch (Exception unused14) {
                                        }
                                        z10 = false;
                                    }
                                }
                            } catch (Exception unused15) {
                                z10 = true;
                                if (z3) {
                                }
                                Method[] declaredMethods2 = Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(7)))).getDeclaredMethods();
                                length = declaredMethods2.length;
                                i2 = 0;
                                while (true) {
                                    if (i2 < length) {
                                    }
                                    i2++;
                                }
                                HashMap map32 = new HashMap();
                                map32.put("t", Integer.valueOf(i));
                                JSONObject jSONObject92 = new JSONObject();
                                if (!z3) {
                                }
                                if (!z5) {
                                }
                                if (!z7) {
                                }
                                if (!z10) {
                                }
                                if (!z9) {
                                }
                                if (jSONObject.length() > 0) {
                                }
                                if (jSONObject2.length() > 0) {
                                }
                                if (this.f1636c.length() > 0) {
                                }
                                if (this.f1637d.length() > 0) {
                                }
                                if (this.f1638e.length() > 0) {
                                }
                                if (this.f1639f.length() > 0) {
                                }
                                if (this.f1640g.length() > 0) {
                                }
                                if (this.f1641h.length() > 0) {
                                }
                                map32.put("rad", jSONObject92.toString());
                                method.setAccessible(true);
                                method.invoke(null, this.f1634a, map32);
                                this.f1635b = true;
                                return;
                            }
                        } catch (Exception unused16) {
                            str14 = str13;
                        }
                        if ((z3 || !z5 || !z7 || !z10 || !z9 || jSONObject.length() > 0 || jSONObject2.length() > 0 || this.f1636c.length() > 0 || this.f1640g.length() > 0 || this.f1638e.length() > 0 || this.f1637d.length() > 0 || this.f1639f.length() > 0 || this.f1641h.length() > 0) && !this.f1635b) {
                            Method[] declaredMethods22 = Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(7)))).getDeclaredMethods();
                            length = declaredMethods22.length;
                            i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    method = null;
                                    break;
                                }
                                method = declaredMethods22[i2];
                                if (method.getName().equals("pr")) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                            HashMap map322 = new HashMap();
                            map322.put("t", Integer.valueOf(i));
                            JSONObject jSONObject922 = new JSONObject();
                            if (!z3) {
                                try {
                                    jSONObject922.put(str8, new JSONObject(map2));
                                } catch (Exception unused17) {
                                }
                            }
                            if (!z5) {
                                jSONObject922.put(str11, jSONObject5);
                            }
                            if (!z7) {
                                jSONObject922.put(str12, jSONObject6);
                            }
                            if (!z10) {
                                jSONObject922.put(Const.TYPE_GG, jSONObject7);
                            }
                            if (!z9) {
                                jSONObject922.put(str14, jSONObject8);
                            }
                            if (jSONObject.length() > 0) {
                                jSONObject922.put(str10, jSONObject);
                            }
                            if (jSONObject2.length() > 0) {
                                jSONObject922.put(str9, jSONObject2);
                            }
                            if (this.f1636c.length() > 0) {
                                jSONObject922.put(Const.TYPE_BD, this.f1636c);
                            }
                            if (this.f1637d.length() > 0) {
                                jSONObject922.put("10025", this.f1637d);
                            }
                            if (this.f1638e.length() > 0) {
                                jSONObject922.put("10033", this.f1638e);
                            }
                            if (this.f1639f.length() > 0) {
                                jSONObject922.put("10031", this.f1639f);
                            }
                            if (this.f1640g.length() > 0) {
                                jSONObject922.put("10026", this.f1640g);
                            }
                            if (this.f1641h.length() > 0) {
                                jSONObject922.put("10034", this.f1641h);
                            }
                            map322.put("rad", jSONObject922.toString());
                            method.setAccessible(true);
                            method.invoke(null, this.f1634a, map322);
                            this.f1635b = true;
                            return;
                        }
                        return;
                    }
                    str14 = str13;
                    z10 = true;
                    if (z3) {
                    }
                    Method[] declaredMethods222 = Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(7)))).getDeclaredMethods();
                    length = declaredMethods222.length;
                    i2 = 0;
                    while (true) {
                        if (i2 < length) {
                        }
                        i2++;
                    }
                    HashMap map3222 = new HashMap();
                    map3222.put("t", Integer.valueOf(i));
                    JSONObject jSONObject9222 = new JSONObject();
                    if (!z3) {
                    }
                    if (!z5) {
                    }
                    if (!z7) {
                    }
                    if (!z10) {
                    }
                    if (!z9) {
                    }
                    if (jSONObject.length() > 0) {
                    }
                    if (jSONObject2.length() > 0) {
                    }
                    if (this.f1636c.length() > 0) {
                    }
                    if (this.f1637d.length() > 0) {
                    }
                    if (this.f1638e.length() > 0) {
                    }
                    if (this.f1639f.length() > 0) {
                    }
                    if (this.f1640g.length() > 0) {
                    }
                    if (this.f1641h.length() > 0) {
                    }
                    map3222.put("rad", jSONObject9222.toString());
                    method.setAccessible(true);
                    method.invoke(null, this.f1634a, map3222);
                    this.f1635b = true;
                    return;
                }
                str6 = strM1716a2;
                strM1732k = m1732k();
                map = mapM1725d;
                String strM1716a7 = m1716a("UNIAD_SGM_APPID", Const.TYPE_SGM);
                if (strM1732k != null || strM1732k.equals(strM1716a7)) {
                    str7 = Const.TYPE_CSJ;
                } else {
                    str7 = Const.TYPE_CSJ;
                    JSONArray jSONArrayM1717a7 = m1717a(Const.TYPE_SGM);
                    if (!m1721a(strM1732k, jSONArrayM1717a7)) {
                        try {
                            jSONObject3.put("r", "1");
                            jSONObject3.put(strM1991b, strM1732k);
                            jSONObject3.put(strM1991b2, strM1716a7);
                            jSONObject3.put(strM1991b3, jSONArrayM1717a7);
                        } catch (Exception unused18) {
                        }
                    }
                }
                if (listM1737n.size() == 0) {
                    strM1726e = m1726e();
                    String strM1716a52 = m1716a("", "10028");
                    if (strM1726e == null) {
                    }
                }
                if (listM1737n.size() == 0) {
                    m1724c();
                }
                if (listM1737n.size() == 0) {
                    m1729h();
                }
                if (listM1737n.size() == 0) {
                    m1728g();
                }
                if (listM1737n.size() == 0) {
                    m1734m();
                }
                if (listM1737n.size() == 0) {
                    m1723b();
                }
                if (listM1737n.size() == 0) {
                    m1733l();
                }
                JSONObject jSONObject52 = new JSONObject();
                JSONObject jSONObject62 = new JSONObject();
                JSONObject jSONObject72 = new JSONObject();
                JSONObject jSONObject82 = new JSONObject();
                HashMap map22 = new HashMap();
                if (!TextUtils.isEmpty(str)) {
                }
                if (!TextUtils.isEmpty(str5)) {
                }
                if (!TextUtils.isEmpty(str4)) {
                }
                if (!TextUtils.isEmpty(str3)) {
                }
                z9 = z8;
                strM1722b = m1722b(AbstractC1813f1.m1991b("kge&oggodm&iflzgal&oe{&il{&IXXDAKI\\AGFWAL"));
                if (TextUtils.isEmpty(strM1722b)) {
                }
                z10 = true;
                if (z3) {
                }
                Method[] declaredMethods2222 = Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(7)))).getDeclaredMethods();
                length = declaredMethods2222.length;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                    }
                    i2++;
                }
                HashMap map32222 = new HashMap();
                map32222.put("t", Integer.valueOf(i));
                JSONObject jSONObject92222 = new JSONObject();
                if (!z3) {
                }
                if (!z5) {
                }
                if (!z7) {
                }
                if (!z10) {
                }
                if (!z9) {
                }
                if (jSONObject.length() > 0) {
                }
                if (jSONObject2.length() > 0) {
                }
                if (this.f1636c.length() > 0) {
                }
                if (this.f1637d.length() > 0) {
                }
                if (this.f1638e.length() > 0) {
                }
                if (this.f1639f.length() > 0) {
                }
                if (this.f1640g.length() > 0) {
                }
                if (this.f1641h.length() > 0) {
                }
                map32222.put("rad", jSONObject92222.toString());
                method.setAccessible(true);
                method.invoke(null, this.f1634a, map32222);
                this.f1635b = true;
                return;
            }
            i = 1;
            Method[] declaredMethods22222 = Class.forName(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(7)))).getDeclaredMethods();
            length = declaredMethods22222.length;
            i2 = 0;
            while (true) {
                if (i2 < length) {
                }
                i2++;
            }
            HashMap map322222 = new HashMap();
            map322222.put("t", Integer.valueOf(i));
            JSONObject jSONObject922222 = new JSONObject();
            if (!z3) {
            }
            if (!z5) {
            }
            if (!z7) {
            }
            if (!z10) {
            }
            if (!z9) {
            }
            if (jSONObject.length() > 0) {
            }
            if (jSONObject2.length() > 0) {
            }
            if (this.f1636c.length() > 0) {
            }
            if (this.f1637d.length() > 0) {
            }
            if (this.f1638e.length() > 0) {
            }
            if (this.f1639f.length() > 0) {
            }
            if (this.f1640g.length() > 0) {
            }
            if (this.f1641h.length() > 0) {
            }
            map322222.put("rad", jSONObject922222.toString());
            method.setAccessible(true);
            method.invoke(null, this.f1634a, map322222);
            this.f1635b = true;
            return;
        } catch (Exception unused19) {
            return;
        }
        String strM1731j = m1731j();
        boolean z11 = zEquals;
        strM1716a4 = m1716a("UNIAD_PG_APPID", Const.TYPE_PG);
        str2 = strM1731j;
        z = z11;
        String strM1991b4 = AbstractC1813f1.m1991b("kWixxal");
        str3 = str2;
        String strM1991b22 = AbstractC1813f1.m1991b("{Wixxal");
        String str152 = strM1716a4;
        String strM1991b32 = AbstractC1813f1.m1991b("{WixxalW`");
        JSONObject jSONObject32 = new JSONObject();
        String str162 = strM1716a3;
        JSONObject jSONObject42 = new JSONObject();
        str4 = strM1730i;
        str5 = strM1727f;
        if (listM1737n.size() == 0) {
        }
        strM1732k = m1732k();
        map = mapM1725d;
        String strM1716a72 = m1716a("UNIAD_SGM_APPID", Const.TYPE_SGM);
        if (strM1732k != null) {
            str7 = Const.TYPE_CSJ;
        }
        if (listM1737n.size() == 0) {
        }
        if (listM1737n.size() == 0) {
        }
        if (listM1737n.size() == 0) {
        }
        if (listM1737n.size() == 0) {
        }
        if (listM1737n.size() == 0) {
        }
        if (listM1737n.size() == 0) {
        }
        if (listM1737n.size() == 0) {
        }
        JSONObject jSONObject522 = new JSONObject();
        JSONObject jSONObject622 = new JSONObject();
        JSONObject jSONObject722 = new JSONObject();
        JSONObject jSONObject822 = new JSONObject();
        HashMap map222 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
        }
        if (!TextUtils.isEmpty(str5)) {
        }
        if (!TextUtils.isEmpty(str4)) {
        }
        if (!TextUtils.isEmpty(str3)) {
        }
        z9 = z8;
        strM1722b = m1722b(AbstractC1813f1.m1991b("kge&oggodm&iflzgal&oe{&il{&IXXDAKI\\AGFWAL"));
        if (TextUtils.isEmpty(strM1722b)) {
        }
        z10 = true;
        if (z3) {
        }
    }

    /* renamed from: a */
    private boolean m1721a(String str, JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (str.equals(jSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private String m1716a(String str, String str2) throws IOException {
        byte[] bArrDecode2bytes = Base64.decode2bytes(AbstractC1897s4.m2694a(3));
        if (bArrDecode2bytes == null) {
            m1719a(4);
            return "";
        }
        String strDecrypt = AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), bArrDecode2bytes);
        if (strDecrypt == null) {
            m1719a(4);
            return "";
        }
        try {
            return (String) Class.forName(strDecrypt).getMethod("da", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    private JSONArray m1717a(String str) throws IOException {
        byte[] bArrDecode2bytes = Base64.decode2bytes(AbstractC1897s4.m2694a(3));
        if (bArrDecode2bytes == null) {
            m1719a(4);
            return null;
        }
        String strDecrypt = AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), bArrDecode2bytes);
        if (strDecrypt == null) {
            m1719a(4);
            return null;
        }
        try {
            return (JSONArray) Class.forName(strDecrypt).getMethod("dah", String.class).invoke(null, str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private void m1719a(int i) {
        if (this.f1634a == null) {
            return;
        }
        C1826h0 c1826h0 = new C1826h0((Activity) this.f1634a, "");
        TextView textView = new TextView(this.f1634a);
        textView.setAutoLinkMask(1);
        textView.setClickable(true);
        textView.setText(C1788b4.m1767a(this.f1634a).m1769a(AESUtil.decrypt(AbstractC1813f1.m1995e(), AbstractC1813f1.m1990b(), Base64.decode2bytes(AbstractC1897s4.m2694a(i)))));
        LinearLayout linearLayout = new LinearLayout(this.f1634a);
        linearLayout.addView(textView);
        c1826h0.m2042a(linearLayout, textView);
        c1826h0.setDuration(1);
        c1826h0.setGravity(80, c1826h0.getXOffset(), c1826h0.getYOffset());
        int iDip2px = CanvasHelper.dip2px(this.f1634a, 10.0f);
        int iDip2px2 = CanvasHelper.dip2px(this.f1634a, 8.0f);
        linearLayout.setPadding(iDip2px, iDip2px2, iDip2px, iDip2px2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(iDip2px2);
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-1308622848);
        linearLayout.setBackground(gradientDrawable);
        textView.setGravity(17);
        textView.setTextColor(Color.parseColor("#ffffffff"));
        c1826h0.show();
    }
}
