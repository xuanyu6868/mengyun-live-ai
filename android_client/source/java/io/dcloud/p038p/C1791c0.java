package io.dcloud.p038p;

import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import com.facebook.common.callercontext.ContextChain;
import com.taobao.weex.p023ui.component.WXComponent;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.api.custom.UniAdCustomAdapter;
import io.dcloud.p038p.InterfaceC1906u1;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import io.dcloud.sdk.core.util.Const;
import io.dcloud.sdk.poly.api.Platform;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.c0 */
/* loaded from: classes2.dex */
public class C1791c0 implements InterfaceC1906u1.a {

    /* renamed from: l */
    private static volatile C1791c0 f1667l;

    /* renamed from: d */
    private JSONObject f1671d;

    /* renamed from: g */
    private Context f1674g;

    /* renamed from: a */
    private final AtomicBoolean f1668a = new AtomicBoolean(false);

    /* renamed from: b */
    private final Queue f1669b = new ConcurrentLinkedQueue();

    /* renamed from: c */
    private final Map f1670c = new HashMap();

    /* renamed from: e */
    private final Map f1672e = new HashMap();

    /* renamed from: f */
    private String f1673f = "";

    /* renamed from: h */
    private final String f1675h = "uniad_config";

    /* renamed from: i */
    private final String f1676i = "S_C";

    /* renamed from: j */
    private final String f1677j = "pap";

    /* renamed from: k */
    private final String f1678k = "dpap";

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.c0$a */
    class a extends HashMap {
        a() {
            put("r", Boolean.FALSE);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.c0$b */
    class b extends HashMap {
        b() {
            put(WXComponent.PROP_FS_MATCH_PARENT, Boolean.FALSE);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.c0$c */
    public static abstract class c {

        /* renamed from: a */
        String f1681a;

        public c(String str) {
            this.f1681a = str;
        }

        /* renamed from: a */
        public abstract void mo1796a(int i, String str);

        /* renamed from: a */
        public abstract void mo1797a(JSONObject jSONObject);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.c0$d */
    public static abstract class d extends c {

        /* renamed from: b */
        private boolean f1682b;

        public d(String str) {
            super(str);
            this.f1682b = false;
        }

        /* renamed from: a */
        public abstract void mo1799a(JSONArray jSONArray);

        /* renamed from: a */
        public abstract void mo1800a(JSONArray jSONArray, boolean z);

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1797a(JSONObject jSONObject) {
            this.f1682b = true;
        }

        @Override // io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1796a(int i, String str) {
            this.f1682b = true;
        }

        /* renamed from: a */
        public boolean m1801a() {
            return this.f1682b;
        }
    }

    private C1791c0() {
    }

    /* renamed from: a */
    public static C1791c0 m1780a() {
        if (f1667l == null) {
            synchronized (C1791c0.class) {
                if (f1667l == null) {
                    f1667l = new C1791c0();
                    return f1667l;
                }
            }
        }
        return f1667l;
    }

    /* renamed from: b */
    private JSONObject m1786b(Context context) throws JSONException {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            Set<String> setKeySet = bundle.keySet();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            for (String str : setKeySet) {
                if (str.startsWith("UNIAD")) {
                    if (str.endsWith("APPID")) {
                        m1782a(bundle, str, jSONObject);
                    } else if (str.endsWith("SPLASH")) {
                        m1782a(bundle, str, jSONObject3);
                    } else if (str.endsWith("APPKEY")) {
                        m1782a(bundle, str, jSONObject2);
                    } else if (str.endsWith("ADPID")) {
                        m1782a(bundle, str, jSONObject3);
                    }
                }
            }
            if (bundle.containsKey("com.google.android.gms.ads.APPLICATION_ID")) {
                jSONObject.put(Const.TYPE_GG, bundle.getString("com.google.android.gms.ads.APPLICATION_ID"));
            }
            if (m1788d(context)) {
                jSONObject3 = new JSONObject();
            }
            if (jSONObject3.length() > 0) {
                Iterator<String> itKeys = jSONObject3.keys();
                StringBuilder sb = new StringBuilder();
                sb.append(itKeys.next());
                while (itKeys.hasNext()) {
                    sb.append(",");
                    sb.append(itKeys.next());
                }
                jSONObject3.put("_psp_", sb.toString());
                jSONObject3.put("_adpid_", jSONObject3.optString("adpid"));
                jSONObject3.put("_fs_", bundle.getString("UNIAD_FULL_SPLASH", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT));
            }
            C1881q0 c1881q0 = new C1881q0();
            c1881q0.put("697878616C", jSONObject);
            c1881q0.put("697878436D71", jSONObject2);
            c1881q0.put("7B7864697B60", jSONObject3);
            return m1787b(c1881q0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    private boolean m1788d(Context context) {
        String str = C1893s0.m2671d().m2676b().getAppId() + "/www/androidPrivacy.json";
        if (m1785a(context, "apps/" + str)) {
            return true;
        }
        context.getFilesDir();
        String str2 = Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context.getPackageName() + File.separatorChar;
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(str);
        return new File(sb.toString()).exists() || new File(context.getFilesDir(), str).exists() || new File(context.getFilesDir().getParentFile(), str).exists();
    }

    /* renamed from: c */
    public void m1795c(Context context) {
        IAdAdapter iAdAdapterM1876b;
        Object objNewInstance;
        for (Map.Entry entry : this.f1672e.entrySet()) {
            C1784b0 c1784b0 = (C1784b0) entry.getValue();
            String str = (String) entry.getKey();
            if (c1784b0.m1752h()) {
                try {
                    objNewInstance = Class.forName(c1784b0.m1747d()).newInstance();
                } catch (Exception unused) {
                }
                if (objNewInstance instanceof UniAdCustomAdapter) {
                    C1804e.m1872b().m1874a(str, (UniAdCustomAdapter) objNewInstance);
                    iAdAdapterM1876b = (UniAdCustomAdapter) objNewInstance;
                } else {
                    iAdAdapterM1876b = null;
                }
            } else {
                iAdAdapterM1876b = C1804e.m1872b().m1876b(str);
            }
            if (iAdAdapterM1876b != null) {
                try {
                    iAdAdapterM1876b.init(context, c1784b0.m1749e());
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* renamed from: a */
    public void m1792a(Context context, int i, c cVar) {
        JSONObject jSONObject;
        C1881q0 c1881q0;
        if (TextUtils.isEmpty(cVar.f1681a) && i != 1 && i != 3) {
            cVar.mo1796a(-5001, AOLErrorUtil.getErrorMsg(-5001));
            return;
        }
        if (i == 3) {
            JSONObject jSONObject2 = this.f1671d;
            if (jSONObject2 != null && jSONObject2.has("frsplash")) {
                cVar.mo1797a(this.f1671d.optJSONObject("frsplash"));
                return;
            } else {
                cVar.mo1796a(-5015, AOLErrorUtil.getErrorMsg(-5015));
                return;
            }
        }
        if (i == 1) {
            JSONObject jSONObject3 = this.f1671d;
            if (jSONObject3 != null) {
                if (!jSONObject3.has("splash")) {
                    cVar.mo1796a(-5019, AOLErrorUtil.getErrorMsg(-5019));
                    return;
                } else if (AbstractC1862n.m2490d(context)) {
                    cVar.mo1797a(this.f1671d.optJSONObject("splash"));
                    this.f1669b.add(cVar);
                    return;
                } else {
                    cVar.mo1797a(this.f1671d.optJSONObject("splash"));
                    this.f1669b.add(cVar);
                    return;
                }
            }
            String strM2000a = AbstractC1816f4.m2000a(context, "uniad_config", "S_C");
            if (TextUtils.isEmpty(strM2000a)) {
                JSONObject jSONObjectM1786b = m1786b(context);
                if (jSONObjectM1786b == null) {
                    cVar.mo1796a(-5000, "");
                } else {
                    cVar.mo1797a(jSONObjectM1786b);
                }
            } else {
                try {
                    c1881q0 = new C1881q0(AbstractC1903t4.m2721c(strM2000a));
                } catch (JSONException unused) {
                    c1881q0 = null;
                }
                if (c1881q0 != null && c1881q0.length() > 0) {
                    if (!c1881q0.has("7B78") && !c1881q0.has("697878436D71")) {
                        m1784a(c1881q0.m2603b("697878616C"));
                        if (AbstractC1862n.m2490d(context)) {
                            JSONObject jSONObjectM2603b = c1881q0.m2603b("7B7864697B60");
                            if (jSONObjectM2603b != null) {
                                cVar.mo1797a(jSONObjectM2603b);
                            }
                        } else {
                            JSONObject jSONObjectM2603b2 = c1881q0.m2603b("7B7864697B60");
                            if (jSONObjectM2603b2 != null) {
                                cVar.mo1797a(jSONObjectM2603b2);
                            }
                        }
                    } else {
                        JSONObject jSONObjectM1787b = m1787b(c1881q0);
                        if (jSONObjectM1787b != null) {
                            cVar.mo1797a(jSONObjectM1787b);
                        }
                    }
                }
            }
            this.f1669b.add(cVar);
            if (this.f1668a.get()) {
                return;
            }
            m1781a(context, i);
            return;
        }
        if (this.f1672e.size() > 0 && (jSONObject = this.f1671d) != null && jSONObject.length() > 0) {
            if (!TextUtils.isEmpty(cVar.f1681a)) {
                if (this.f1671d.has(cVar.f1681a)) {
                    cVar.mo1797a(this.f1671d.optJSONObject(cVar.f1681a));
                    return;
                }
                cVar.mo1796a(-5002, AOLErrorUtil.getErrorMsg(-5002) + cVar.f1681a);
                return;
            }
            cVar.mo1796a(-5001, AOLErrorUtil.getErrorMsg(-5001));
            return;
        }
        this.f1669b.add(cVar);
        if (this.f1668a.get()) {
            return;
        }
        m1781a(context, i);
    }

    /* renamed from: b */
    private JSONObject m1787b(C1881q0 c1881q0) throws JSONException {
        C1784b0 c1784b0;
        JSONObject jSONObjectM2602a = c1881q0.m2602a("appid");
        JSONObject jSONObjectM2602a2 = c1881q0.m2602a("appKey");
        JSONObject jSONObjectM2602a3 = c1881q0.m2602a("splash");
        JSONObject jSONObjectM2602a4 = c1881q0.m2602a("sp");
        HashMap map = new HashMap();
        if (jSONObjectM2602a != null) {
            Iterator<String> itKeys = jSONObjectM2602a.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C1784b0 c1784b02 = new C1784b0();
                c1784b02.m1746c(next);
                c1784b02.m1741a(jSONObjectM2602a.optString(next));
                if (jSONObjectM2602a2 != null && jSONObjectM2602a2.has(next)) {
                    c1784b02.m1744b(jSONObjectM2602a.optString(next));
                }
                map.put(next, c1784b02);
            }
        }
        if (jSONObjectM2602a4 != null) {
            Iterator<String> itKeys2 = jSONObjectM2602a4.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                JSONObject jSONObjectOptJSONObject = jSONObjectM2602a4.optJSONObject(next2);
                if (jSONObjectOptJSONObject != null) {
                    if (map.containsKey(next2)) {
                        c1784b0 = (C1784b0) map.get(next2);
                    } else {
                        c1784b0 = new C1784b0();
                        c1784b0.m1746c(next2);
                    }
                    Platform platform = new Platform();
                    platform.setType(next2);
                    platform.setPlatJson(jSONObjectOptJSONObject);
                    c1784b0.m1740a(platform);
                    map.put(next2, c1784b0);
                }
            }
        }
        this.f1672e.putAll(map);
        JSONObject jSONObject = null;
        if (jSONObjectM2602a3 != null) {
            String strOptString = jSONObjectM2602a3.optString("_psp_");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("adpid", jSONObjectM2602a3.optString("_adpid_"));
                jSONObject2.put("type", 1);
                jSONObject2.put("cpadpid", jSONObjectM2602a3.optString("cp_adp_id"));
                jSONObject2.put("fs", jSONObjectM2602a3.optString("_fs_"));
                jSONObject2.put("fwt", jSONObjectM2602a3.optString("_fwt_"));
                jSONObject2.put("ord", jSONObjectM2602a3.optString("_ord_"));
                jSONObject2.put("sr", jSONObjectM2602a3.optString("_sr_"));
                JSONObject jSONObjectOptJSONObject2 = jSONObjectM2602a3.optJSONObject("_w_");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectM2602a3.optJSONObject("_m_");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                }
                String[] strArrSplit = TextUtils.split(strOptString, ",");
                JSONArray jSONArray = new JSONArray();
                for (String str : strArrSplit) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(ContextChain.TAG_PRODUCT, str);
                    jSONObject3.put("sid", jSONObjectM2602a3.optString(str));
                    if (jSONObjectOptJSONObject2.has(str)) {
                        jSONObject3.put(WXComponent.PROP_FS_WRAP_CONTENT, jSONObjectOptJSONObject2.optString(str));
                    }
                    if (jSONObjectOptJSONObject3.has(str)) {
                        jSONObject3.put(WXComponent.PROP_FS_MATCH_PARENT, jSONObjectOptJSONObject3.optString(str));
                    }
                    jSONArray.put(jSONObject3);
                }
                jSONObject2.put("cfgs", jSONArray);
                return jSONObject2;
            } catch (JSONException e) {
                e.printStackTrace();
                jSONObject = jSONObject2;
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    private void m1781a(Context context, int i) {
        this.f1674g = context.getApplicationContext();
        this.f1668a.set(true);
        C1893s0.m2671d().m2672a().mo2193a(context, i, this);
    }

    @Override // io.dcloud.p038p.InterfaceC1906u1.a
    /* renamed from: a */
    public void mo1793a(C1881q0 c1881q0) {
        int i = 0;
        this.f1668a.set(false);
        if (c1881q0.has("786978")) {
            AbstractC1862n.m2487b(this.f1674g, c1881q0.optString("786978", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT));
        }
        if (c1881q0.has("6F65")) {
            AbstractC1862n.m2489c(this.f1674g, c1881q0.optString("6F65", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT));
        }
        if (c1881q0.has("6C786978")) {
            String strOptString = c1881q0.optString("6C786978", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
            this.f1673f = strOptString;
            AbstractC1816f4.m2001a(this.f1674g, "uniad_config", "dpap", strOptString);
        }
        C1881q0 c1881q0OptJSONObject = c1881q0.optJSONObject("6C697C69");
        if (c1881q0OptJSONObject != null && c1881q0OptJSONObject.has("7D6661696C")) {
            C1881q0 c1881q0OptJSONObject2 = c1881q0OptJSONObject.optJSONObject("7D6661696C");
            if (c1881q0OptJSONObject2 != null && c1881q0OptJSONObject2.length() > 0) {
                JSONObject jSONObjectM2603b = c1881q0OptJSONObject2.has("6B606966666D64") ? c1881q0OptJSONObject2.m2603b("6B606966666D64") : new JSONObject();
                this.f1672e.clear();
                m1784a(jSONObjectM2603b);
                JSONArray jSONArrayOptJSONArray = c1881q0OptJSONObject2.has("787A") ? c1881q0OptJSONObject2.optJSONArray("787A") : null;
                JSONObject jSONObjectM2603b2 = c1881q0OptJSONObject2.m2603b("696C78616C7B");
                this.f1671d = jSONObjectM2603b2;
                JSONObject jSONObjectOptJSONObject = jSONObjectM2603b2 != null ? jSONObjectM2603b2.optJSONObject("splash") : null;
                C1881q0 c1881q02 = new C1881q0();
                try {
                    c1881q02.put("697878616C", jSONObjectM2603b);
                    c1881q02.put("7B7864697B60", jSONObjectOptJSONObject);
                } catch (JSONException unused) {
                }
                m1783a(c1881q02.toString(), this.f1674g);
                JSONArray jSONArrayOptJSONArray2 = c1881q0.optJSONArray("787B697B");
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObject = this.f1671d;
                if (jSONObject != null && jSONObject.length() > 0) {
                    Iterator it = this.f1669b.iterator();
                    while (it.hasNext()) {
                        c cVar = (c) it.next();
                        if (cVar instanceof d) {
                            arrayList.add((d) cVar);
                        } else if (this.f1671d.has(cVar.f1681a)) {
                            cVar.mo1797a(this.f1671d.optJSONObject(cVar.f1681a));
                        } else {
                            cVar.mo1796a(-5002, AOLErrorUtil.getErrorMsg(-5002) + cVar.f1681a);
                        }
                        it.remove();
                    }
                } else {
                    Iterator it2 = this.f1669b.iterator();
                    while (it2.hasNext()) {
                        c cVar2 = (c) it2.next();
                        if (cVar2 instanceof d) {
                            arrayList.add((d) cVar2);
                        } else {
                            cVar2.mo1796a(-5007, AOLErrorUtil.getErrorMsg(-5007));
                        }
                        it2.remove();
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    d dVar = (d) obj;
                    if (!dVar.f1682b) {
                        if (AbstractC1862n.m2490d(this.f1674g)) {
                            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                                dVar.mo1797a(jSONObjectOptJSONObject);
                            } else {
                                dVar.mo1796a(-5007, AOLErrorUtil.getErrorMsg(-5007));
                            }
                        } else {
                            dVar.mo1797a(jSONObjectOptJSONObject);
                        }
                    }
                    dVar.mo1800a(jSONArrayOptJSONArray2, true);
                    dVar.mo1799a(jSONArrayOptJSONArray);
                }
                return;
            }
            Iterator it3 = this.f1669b.iterator();
            while (it3.hasNext()) {
                c cVar3 = (c) it3.next();
                if (cVar3 instanceof d) {
                    d dVar2 = (d) cVar3;
                    if (!dVar2.m1801a()) {
                        cVar3.mo1796a(-5007, AOLErrorUtil.getErrorMsg(-5007));
                    }
                    dVar2.mo1800a((JSONArray) null, false);
                } else {
                    cVar3.mo1796a(-5007, AOLErrorUtil.getErrorMsg(-5007));
                }
                it3.remove();
            }
            return;
        }
        Iterator it4 = this.f1669b.iterator();
        while (it4.hasNext()) {
            c cVar4 = (c) it4.next();
            if (cVar4 instanceof d) {
                d dVar3 = (d) cVar4;
                if (!dVar3.m1801a()) {
                    cVar4.mo1796a(-5007, AOLErrorUtil.getErrorMsg(-5007));
                }
                dVar3.mo1800a((JSONArray) null, false);
            } else {
                cVar4.mo1796a(-5007, AOLErrorUtil.getErrorMsg(-5007));
            }
            it4.remove();
        }
    }

    /* renamed from: a */
    private void m1784a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            C1784b0 c1784b0 = new C1784b0();
            c1784b0.m1746c(next);
            if (c1784b0.m1742a(jSONObjectOptJSONObject)) {
                this.f1672e.put(next, c1784b0);
            } else {
                this.f1672e.remove(next);
            }
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1906u1.a
    /* renamed from: a */
    public void mo1791a(int i, String str) throws NumberFormatException {
        int i2;
        String str2;
        String str3;
        this.f1671d = new JSONObject();
        AbstractC1816f4.m2001a(this.f1674g, "uniad_config", "S_C", "");
        this.f1668a.set(false);
        try {
            i2 = Integer.parseInt(str);
        } catch (Exception unused) {
            i2 = -1;
        }
        Iterator it = this.f1669b.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar instanceof d) {
                d dVar = (d) cVar;
                if (!dVar.m1801a()) {
                    if (i2 != -1) {
                        str3 = "http:" + str;
                    } else {
                        str3 = str;
                    }
                    cVar.mo1796a(-5007, str3);
                }
                dVar.mo1800a((JSONArray) null, false);
            } else {
                if (i2 != -1) {
                    str2 = "http:" + str;
                } else {
                    str2 = str;
                }
                cVar.mo1796a(-5007, str2);
            }
            it.remove();
        }
    }

    /* renamed from: a */
    private void m1783a(String str, Context context) {
        if (context != null) {
            AbstractC1816f4.m2001a(context, "uniad_config", "S_C", AbstractC1903t4.m2723e(str));
        }
    }

    /* renamed from: a */
    private boolean m1785a(Context context, String str) throws IOException {
        try {
            context.getAssets().open(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    private void m1782a(Bundle bundle, String str, JSONObject jSONObject) throws JSONException {
        String string = bundle.getString(str);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        String[] strArrSplit = string.split("_");
        if (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[1])) {
            return;
        }
        try {
            jSONObject.put(strArrSplit[0], strArrSplit[1]);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    public C1784b0 m1789a(String str) {
        if (Const.TYPE_GM.equalsIgnoreCase(str) && !this.f1672e.containsKey(str)) {
            str = Const.TYPE_CSJ;
        }
        if (this.f1672e.size() == 0 || TextUtils.isEmpty(str) || !this.f1672e.containsKey(str)) {
            return null;
        }
        return (C1784b0) this.f1672e.get(str);
    }

    /* renamed from: a */
    public boolean m1794a(Context context) {
        if (TextUtils.isEmpty(this.f1673f)) {
            this.f1673f = AbstractC1816f4.m2000a(context, "uniad_config", "dpap");
        }
        return "1".equals(this.f1673f);
    }

    /* renamed from: a */
    public Map m1790a(Map map) {
        C1784b0 c1784b0;
        if (this.f1672e.isEmpty()) {
            return new a();
        }
        String str = (String) map.get(ContextChain.TAG_PRODUCT);
        if (!this.f1672e.containsKey(str)) {
            return new b();
        }
        HashMap map2 = new HashMap();
        String str2 = (String) map.get("a");
        if (TextUtils.isEmpty(str2)) {
            map2.put(WXComponent.PROP_FS_MATCH_PARENT, Boolean.FALSE);
            return map2;
        }
        C1784b0 c1784b02 = (C1784b0) this.f1672e.get(str);
        boolean zM1748d = c1784b02.m1748d(str2);
        if (str != null && str.equalsIgnoreCase(Const.TYPE_CSJ) && !zM1748d && (c1784b0 = (C1784b0) this.f1672e.get(Const.TYPE_GM)) != null) {
            zM1748d = c1784b0.m1748d(str2);
        }
        map2.put(WXComponent.PROP_FS_MATCH_PARENT, Boolean.valueOf(zM1748d));
        map2.put("s", c1784b02.m1739a());
        map2.put("sh", c1784b02.m1750f());
        return map2;
    }
}
