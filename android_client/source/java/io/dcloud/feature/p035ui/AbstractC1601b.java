package io.dcloud.feature.p035ui;

import android.content.Context;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.ViewRect;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.JsEventUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.ui.b */
/* loaded from: classes2.dex */
public abstract class AbstractC1601b {

    /* renamed from: n */
    public static byte f1147n = ViewRect.POSITION_STATIC;

    /* renamed from: o */
    public static byte f1148o = ViewRect.POSITION_ABSOLUTE;

    /* renamed from: p */
    public static byte f1149p = ViewRect.POSITION_DOCK;

    /* renamed from: q */
    public static byte f1150q = ViewRect.DOCK_LEFT;

    /* renamed from: r */
    public static byte f1151r = ViewRect.DOCK_RIGHT;

    /* renamed from: s */
    public static byte f1152s = ViewRect.DOCK_TOP;

    /* renamed from: t */
    public static byte f1153t = ViewRect.DOCK_BOTTOM;

    /* renamed from: b */
    protected HashMap f1155b;

    /* renamed from: d */
    protected String f1157d;

    /* renamed from: l */
    private Context f1165l;

    /* renamed from: a */
    protected C1602c f1154a = null;

    /* renamed from: c */
    protected C1600a f1156c = null;

    /* renamed from: e */
    protected String f1158e = null;

    /* renamed from: f */
    protected String f1159f = null;

    /* renamed from: g */
    protected String f1160g = null;

    /* renamed from: h */
    protected JSONObject f1161h = null;

    /* renamed from: i */
    protected IWebview f1162i = null;

    /* renamed from: j */
    private byte f1163j = f1148o;

    /* renamed from: k */
    private byte f1164k = f1152s;

    /* renamed from: m */
    protected HashMap f1166m = null;

    public AbstractC1601b(String str) {
        this.f1155b = null;
        this.f1157d = str;
        this.f1155b = new HashMap();
    }

    /* renamed from: a */
    public abstract String mo1416a(IWebview iWebview, String str, JSONArray jSONArray);

    /* renamed from: a */
    public abstract void mo1417a(int i, int i2, int i3, int i4, int i5, int i6);

    /* renamed from: a */
    protected void m1418a(Context context, C1600a c1600a, IWebview iWebview, String str, JSONObject jSONObject) {
        this.f1156c = c1600a;
        this.f1165l = context;
        this.f1162i = iWebview;
        this.f1158e = str;
        if (jSONObject == null) {
            jSONObject = JSONUtil.createJSONObject("{}");
        }
        this.f1161h = jSONObject;
        m1428f();
    }

    /* renamed from: b */
    public final byte m1423b() {
        return this.f1164k;
    }

    /* renamed from: c */
    public final byte m1425c() {
        return this.f1163j;
    }

    /* renamed from: d */
    public abstract AdaFrameItem mo1426d();

    /* renamed from: e */
    protected abstract void mo1427e();

    /* renamed from: f */
    protected void m1428f() {
        JSONObject jSONObject = this.f1161h;
        if (!JSONUtil.isNull(jSONObject, "id") && PdrUtil.isEmpty(this.f1159f)) {
            this.f1159f = JSONUtil.getString(jSONObject, "id");
        }
        this.f1160g = jSONObject.optString("tid");
        String string = JSONUtil.getString(jSONObject, "position");
        if (!PdrUtil.isEmpty(string)) {
            if (AbsoluteConst.JSON_VALUE_POSITION_ABSOLUTE.equals(string)) {
                this.f1163j = f1148o;
            } else if ("dock".equals(string)) {
                this.f1163j = f1149p;
            } else if ("static".equals(string)) {
                this.f1163j = f1147n;
            }
        }
        String string2 = JSONUtil.getString(jSONObject, "dock");
        if (PdrUtil.isEmpty(string2)) {
            return;
        }
        if ("bottom".equals(string2)) {
            this.f1164k = f1153t;
            return;
        }
        if ("top".equals(string2)) {
            this.f1164k = f1152s;
        } else if ("left".equals(string2)) {
            this.f1164k = f1150q;
        } else if ("right".equals(string2)) {
            this.f1164k = f1151r;
        }
    }

    /* renamed from: g */
    protected void m1429g() {
        Iterator it = this.f1156c.f1130c.iterator();
        while (it.hasNext()) {
            m1414a(this, ((C1602c) it.next()).f1166m);
        }
    }

    /* renamed from: h */
    public String mo1430h() {
        return StringUtil.format("(function(){return {uuid:'%s',identity:'%s',option:%s}})()", this.f1158e, this.f1157d, this.f1161h);
    }

    /* renamed from: b */
    protected void m1424b(String str, String str2) {
        ArrayList arrayList;
        HashMap map = this.f1166m;
        if (map == null || (arrayList = (ArrayList) map.get(str2)) == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String[] strArr = (String[]) obj;
            if (strArr[0].equals(str)) {
                arrayList.remove(strArr);
            }
        }
        if (arrayList.size() == 0) {
            this.f1166m.remove(str2);
        }
    }

    /* renamed from: a */
    public final Context m1415a() {
        return this.f1165l;
    }

    /* renamed from: a */
    protected void m1419a(String str, String str2, String str3) {
        if (this.f1166m == null) {
            this.f1166m = new HashMap(2);
        }
        ArrayList arrayList = (ArrayList) this.f1166m.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            this.f1166m.put(str2, arrayList);
        }
        arrayList.add(new String[]{str, str3});
    }

    /* renamed from: a */
    private static void m1414a(AbstractC1601b abstractC1601b, HashMap map) {
        if (map != null) {
            for (ArrayList arrayList : map.values()) {
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = ((String[]) arrayList.get(size))[0];
                        if (abstractC1601b.f1156c.m1388a(str, str, (String) null) == abstractC1601b) {
                            arrayList.remove(size);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    protected boolean m1420a(String str) {
        ArrayList arrayList;
        HashMap map = this.f1166m;
        if (map == null || (arrayList = (ArrayList) map.get(str)) == null) {
            return false;
        }
        return !arrayList.isEmpty();
    }

    /* renamed from: a */
    public final boolean m1421a(String str, String str2) {
        return m1422a(str, str2, true);
    }

    /* renamed from: a */
    public boolean m1422a(String str, String str2, boolean z) {
        ArrayList arrayList;
        IWebview iWebviewObtainWebView;
        Logger.m893d("execCallback pEventType=" + str + ";");
        HashMap map = this.f1166m;
        if (map == null || (arrayList = (ArrayList) map.get(str)) == null) {
            return false;
        }
        int size = arrayList.size();
        String strEventListener_format = JsEventUtil.eventListener_format(str, str2, z);
        boolean z2 = false;
        for (int i = size - 1; i >= 0; i--) {
            String[] strArr = (String[]) arrayList.get(i);
            String str3 = strArr[0];
            String str4 = strArr[1];
            C1602c c1602cM1388a = this.f1156c.m1388a(str3, str3, (String) null);
            if (c1602cM1388a != null && !c1602cM1388a.f1177J && (iWebviewObtainWebView = c1602cM1388a.f1201y.obtainWebView()) != null) {
                Deprecated_JSUtil.execCallback(iWebviewObtainWebView, str4, strEventListener_format, JSUtil.f931OK, true, true);
                z2 = true;
            }
        }
        return z2;
    }
}
