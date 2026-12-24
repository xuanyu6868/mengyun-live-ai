package io.dcloud.p038p;

import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.PermissionChecker;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IEventCallback;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.DHInterface.message.action.PermissionRequestAction;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.p028ui.AdaUniWebView;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.core.permission.PermissionControler;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.feature.internal.sdk.SDK;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.y2 */
/* loaded from: classes2.dex */
public class C1931y2 implements IEventCallback {

    /* renamed from: b */
    static HashMap f2551b = new HashMap(2);

    /* renamed from: c */
    static C1931y2 f2552c = null;

    /* renamed from: a */
    ArrayList f2553a = new ArrayList();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y2$a */
    class a extends PermissionUtil.Request {

        /* renamed from: a */
        final /* synthetic */ JSONArray f2554a;

        /* renamed from: b */
        final /* synthetic */ IWebview f2555b;

        /* renamed from: c */
        final /* synthetic */ String[] f2556c;

        /* renamed from: d */
        final /* synthetic */ JSONArray f2557d;

        /* renamed from: e */
        final /* synthetic */ JSONArray f2558e;

        /* renamed from: f */
        final /* synthetic */ JSONArray f2559f;

        a(JSONArray jSONArray, IWebview iWebview, String[] strArr, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4) {
            this.f2554a = jSONArray;
            this.f2555b = iWebview;
            this.f2556c = strArr;
            this.f2557d = jSONArray2;
            this.f2558e = jSONArray3;
            this.f2559f = jSONArray4;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) throws JSONException {
            String strConvertNativePermission = PermissionUtil.convertNativePermission(str);
            try {
                if (ActivityCompat.shouldShowRequestPermissionRationale(this.f2555b.getActivity(), strConvertNativePermission)) {
                    this.f2558e.put(strConvertNativePermission);
                } else {
                    this.f2559f.put(strConvertNativePermission);
                }
            } catch (RuntimeException unused) {
            }
            C1931y2.this.m2978a(this.f2555b, this.f2556c, this.f2557d, this.f2554a, this.f2558e, this.f2559f);
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) throws JSONException {
            this.f2554a.put(PermissionUtil.convertNativePermission(str));
            C1931y2.this.m2978a(this.f2555b, this.f2556c, this.f2557d, this.f2554a, this.f2558e, this.f2559f);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y2$b */
    class b implements ISysEventListener {

        /* renamed from: a */
        final /* synthetic */ IWebview f2561a;

        /* renamed from: b */
        final /* synthetic */ String f2562b;

        b(IWebview iWebview, String str) {
            this.f2561a = iWebview;
            this.f2562b = str;
        }

        @Override // io.dcloud.common.DHInterface.ISysEventListener
        public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
            if (sysEventType != ISysEventListener.SysEventType.onActivityResult) {
                return false;
            }
            Object[] objArr = (Object[]) obj;
            int iIntValue = ((Integer) objArr[0]).intValue();
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            Intent intent = (Intent) objArr[2];
            StringBuffer stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
            stringBuffer.append(iIntValue);
            stringBuffer.append(",").append(iIntValue2);
            if (intent != null) {
                stringBuffer.append(",").append(C1931y2.m2970a(this.f2561a, intent));
            }
            stringBuffer.append(Operators.ARRAY_END_STR);
            Deprecated_JSUtil.execCallback(this.f2561a, this.f2562b, stringBuffer.toString(), JSUtil.f931OK, true, true);
            return true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y2$c */
    class c implements IEventCallback {

        /* renamed from: a */
        final /* synthetic */ IWebview f2564a;

        /* renamed from: b */
        final /* synthetic */ ISysEventListener f2565b;

        c(IWebview iWebview, ISysEventListener iSysEventListener) {
            this.f2564a = iWebview;
            this.f2565b = iSysEventListener;
        }

        @Override // io.dcloud.common.DHInterface.IEventCallback
        public Object onCallBack(String str, Object obj) {
            if (!PdrUtil.isEquals(str, AbsoluteConst.EVENTS_WINDOW_CLOSE) && !PdrUtil.isEquals(str, AbsoluteConst.EVENTS_CLOSE)) {
                return null;
            }
            this.f2564a.obtainApp().unregisterSysEventListener(this.f2565b, ISysEventListener.SysEventType.onActivityResult);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y2$d */
    static /* synthetic */ class d {

        /* renamed from: a */
        static final /* synthetic */ int[] f2567a;

        static {
            int[] iArr = new int[ISysEventListener.SysEventType.values().length];
            f2567a = iArr;
            try {
                iArr[ISysEventListener.SysEventType.onActivityResult.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public C1931y2(AbsMgr absMgr) {
        f2552c = this;
    }

    /* renamed from: b */
    static void m2983b(Class cls, JSONStringer jSONStringer, ArrayList arrayList) throws JSONException {
        for (Class superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            String name = superclass.getName();
            if (!arrayList.contains(name)) {
                jSONStringer.value(name);
                arrayList.add(name);
                m2980a(superclass, jSONStringer, arrayList);
            }
            if (superclass == Object.class) {
                return;
            }
        }
    }

    @Override // io.dcloud.common.DHInterface.IEventCallback
    public Object onCallBack(String str, Object obj) {
        if (!PdrUtil.isEquals(str, AbsoluteConst.EVENTS_CLOSE) || !(obj instanceof IWebview)) {
            return null;
        }
        try {
            ((AdaFrameView) ((IWebview) obj).obtainFrameView()).removeFrameViewListener(this);
            this.f2553a.remove(Integer.valueOf(((IWebview) obj).hashCode()));
            HashMap map = (HashMap) f2551b.remove(Integer.valueOf(((IWebview) obj).hashCode()));
            if (map == null) {
                return null;
            }
            for (Map.Entry entry : map.entrySet()) {
                f2551b.remove(entry.getKey());
                ((C1848k3) entry.getValue()).m2359a();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public String m2986a(IWebview iWebview, String str, String[] strArr) throws JSONException, IOException {
        C1848k3 c1848k3;
        JSONArray jSONArray;
        IWebview iWebview2;
        Class cls;
        String str2;
        Class cls2;
        Object objM2336a;
        JSONArray jSONArray2;
        C1931y2 c1931y2 = this;
        String[] strArr2 = strArr;
        if (!c1931y2.f2553a.contains(Integer.valueOf(iWebview.hashCode()))) {
            c1931y2.f2553a.add(Integer.valueOf(iWebview.hashCode()));
            ((AdaFrameView) iWebview.obtainFrameView()).addFrameViewListener(c1931y2);
        }
        int i = 0;
        if ("__Instance".equals(str)) {
            String str3 = strArr2[0];
            String str4 = strArr2[1];
            if (strArr2.length <= 2 || PdrUtil.isEmpty(strArr2[2])) {
                jSONArray2 = null;
            } else {
                JSONArray jSONArrayCreateJSONArray = JSONUtil.createJSONArray(strArr2[2]);
                JSONObject jSONObject = JSONUtil.getJSONObject(jSONArrayCreateJSONArray, 0);
                zOptBoolean = jSONObject != null ? "boolean".equals(jSONObject.optString("type")) ? jSONObject.optBoolean("value") : true ^ PdrUtil.isEquals("__super__constructor__", JSONUtil.getString(jSONObject, "value")) : true;
                jSONArray2 = jSONArrayCreateJSONArray;
            }
            if (zOptBoolean) {
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    m2976a(iWebview, str3, new C1848k3(iWebview, c1931y2, AbstractC1854l3.m2396a(str4), str3, jSONArray2));
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    String strM2972a = m2972a(e, "new " + str4);
                    Log.e("InvProxy", "NativeObject.execMethod __Instance " + str4 + " method ; params=" + jSONArray2 + e);
                    return strM2972a;
                }
            }
        } else {
            IWebview iWebview3 = iWebview;
            if ("release".equals(str) || "__autoCollection".equals(str)) {
                String str5 = strArr[0];
                HashMap mapM2974a = m2974a(iWebview);
                if (mapM2974a != null && (c1848k3 = (C1848k3) mapM2974a.remove(str5)) != null) {
                    c1848k3.m2359a();
                }
            } else {
                if ("getWebviewById".equals(str)) {
                    return m2982b(iWebview3, SDK.obtainWebview(iWebview3.obtainFrameView().obtainApp().obtainAppId(), strArr2[0]).obtainWebview());
                }
                if ("currentWebview".equals(str)) {
                    return iWebview3 instanceof AdaUniWebView ? "" : m2982b(iWebview3, iWebview3.obtainWebview());
                }
                if ("getContext".equals(str)) {
                    String str6 = strArr2[0];
                    String strM2982b = m2982b(iWebview3, iWebview3.getActivity());
                    c1931y2.m2977a(iWebview3, "onActivityResult", str6);
                    return strM2982b;
                }
                if ("importFields".equals(str)) {
                    C1848k3 c1848k3M2984a = c1931y2.m2984a(iWebview3, strArr2[0]);
                    if (c1848k3M2984a != null) {
                        return JSUtil.wrapJsVar(c1848k3M2984a.m2358a(iWebview3, c1848k3M2984a.f2134a));
                    }
                } else {
                    if ("import".equals(str)) {
                        return Deprecated_JSUtil.wrapJsVar(AbstractC1854l3.m2398a(iWebview3, c1931y2, strArr2[0]), false);
                    }
                    if ("__plusGetAttribute".equals(str)) {
                        String str7 = strArr2[0];
                        String str8 = strArr2[1];
                        C1848k3 c1848k3M2984a2 = c1931y2.m2984a(iWebview3, str7);
                        if (c1848k3M2984a2 != null && (objM2336a = C1848k3.m2336a(c1848k3M2984a2.f2135b, c1848k3M2984a2.f2136c, str8)) != null) {
                            return m2982b(iWebview3, objM2336a);
                        }
                    } else if ("__plusSetAttribute".equals(str)) {
                        String str9 = strArr2[0];
                        String str10 = strArr2[1];
                        JSONArray jSONArrayCreateJSONArray2 = JSONUtil.createJSONArray(strArr2[2]);
                        C1848k3 c1848k3M2984a3 = c1931y2.m2984a(iWebview3, str9);
                        if (c1848k3M2984a3 != null) {
                            C1848k3.m2348b(iWebview, c1931y2, c1848k3M2984a3.f2135b, c1848k3M2984a3.f2136c, str10, jSONArrayCreateJSONArray2);
                            return null;
                        }
                    } else {
                        if ("implements".equals(str)) {
                            String str11 = strArr2[0];
                            C1937z2 c1937z2 = new C1937z2(iWebview3, strArr2[1], JSONUtil.createJSONArray(strArr2[2]), strArr2[3]);
                            c1937z2.f2582a = str11;
                            return m2982b(iWebview3, c1937z2.m3011a(null));
                        }
                        if (!"__loadDylib".equals(str) && !"__release".equals(str)) {
                            if ("__inheritList".equals(str)) {
                                String str12 = strArr2[0];
                                try {
                                    String str13 = strArr2[1];
                                    if (TextUtils.isEmpty(str13)) {
                                        return AbstractC1854l3.m2407b(str12);
                                    }
                                    C1848k3 c1848k3M2984a4 = c1931y2.m2984a(iWebview3, str13);
                                    return c1848k3M2984a4 != null ? AbstractC1854l3.m2408c(c1848k3M2984a4.f2135b) : AbstractC1854l3.m2407b(str12);
                                } catch (Exception e3) {
                                    return m2972a(e3, "importClass " + str12);
                                }
                            }
                            if (!"__execCFunction".equals(str)) {
                                if ("__newObject".equals(str)) {
                                    String str14 = strArr2[0];
                                    JSONArray jSONArrayCreateJSONArray3 = JSONUtil.createJSONArray(strArr2[1]);
                                    try {
                                        return m2982b(iWebview3, C1848k3.m2335a(iWebview3, c1931y2, AbstractC1854l3.m2396a(str14), jSONArrayCreateJSONArray3));
                                    } catch (Exception e4) {
                                        String strM2972a2 = m2972a(e4, "newObject " + str14);
                                        Log.e("InvProxy", "NativeObject.execMethod __newObject " + str14 + " method ; params=" + jSONArrayCreateJSONArray3 + e4);
                                        return strM2972a2;
                                    }
                                }
                                if ("__execStatic".equals(str)) {
                                    String str15 = strArr2[0];
                                    String str16 = strArr2[1];
                                    if (!c1931y2.m2981a(str15, str16, iWebview3)) {
                                        JSONArray jSONArrayCreateJSONArray4 = (strArr2.length <= 2 || PdrUtil.isEmpty(strArr2[2])) ? null : JSONUtil.createJSONArray(strArr2[2]);
                                        Class clsM2396a = AbstractC1854l3.m2396a(str15);
                                        if (clsM2396a == null) {
                                            str2 = str15;
                                            iWebview2 = iWebview3;
                                            cls = String.class;
                                        } else {
                                            iWebview2 = iWebview3;
                                            cls = clsM2396a;
                                            str2 = null;
                                        }
                                        try {
                                            Object objM2334a = C1848k3.m2334a(iWebview2, c1931y2, cls, str2, str16, jSONArrayCreateJSONArray4);
                                            cls2 = cls;
                                            IWebview iWebview4 = iWebview2;
                                            if (objM2334a != null) {
                                                try {
                                                    return m2982b(iWebview4, objM2334a);
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    String strM2972a3 = m2972a(e, "static " + cls2.getName() + Operators.DOT_STR + str16);
                                                    Log.e("InvProxy", "NativeObject.execMethod " + str16 + " method ; params=" + cls2 + e);
                                                    return strM2972a3;
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            cls2 = cls;
                                        }
                                    }
                                } else if ("__exec".equals(str)) {
                                    String str17 = strArr2[0];
                                    String str18 = strArr2[1];
                                    if (!c1931y2.m2981a("", str18, iWebview3)) {
                                        JSONArray jSONArrayCreateJSONArray5 = JSONUtil.createJSONArray(strArr2[2]);
                                        C1848k3 c1848k3M2984a5 = c1931y2.m2984a(iWebview3, str17);
                                        if (c1848k3M2984a5 != null) {
                                            try {
                                                Object objM2357a = c1848k3M2984a5.m2357a(iWebview3, str18, jSONArrayCreateJSONArray5);
                                                if (objM2357a != null) {
                                                    return m2982b(iWebview3, objM2357a);
                                                }
                                            } catch (Exception e7) {
                                                String strM2972a4 = m2972a(e7, c1848k3M2984a5.f2135b.getName() + Operators.DOT_STR + str18);
                                                Log.e("InvProxy", "NativeObject.execMethod " + str18 + " method ; params=" + jSONArrayCreateJSONArray5 + e7);
                                                return strM2972a4;
                                            }
                                        }
                                    }
                                } else {
                                    if ("__saveContent".equals(str)) {
                                        DHFile.writeFile(strArr2[1].toString().getBytes(), 0, iWebview3.obtainFrameView().obtainApp().convert2AbsFullPath(iWebview3.obtainFullUrl(), strArr2[0]));
                                        return null;
                                    }
                                    if ("requestPermissions".equals(str)) {
                                        JSONArray jSONArrayCreateJSONArray6 = JSONUtil.createJSONArray(strArr2[1]);
                                        ArrayList arrayList = new ArrayList();
                                        JSONArray jSONArray3 = new JSONArray();
                                        JSONArray jSONArray4 = new JSONArray();
                                        JSONArray jSONArray5 = new JSONArray();
                                        ArrayList arrayList2 = new ArrayList();
                                        int i2 = 0;
                                        while (i2 < jSONArrayCreateJSONArray6.length()) {
                                            String strOptString = jSONArrayCreateJSONArray6.optString(i2);
                                            int iCheckSelfPermission = PermissionChecker.checkSelfPermission(iWebview3.getActivity(), strOptString);
                                            arrayList2.add(strOptString);
                                            if (iCheckSelfPermission != 0) {
                                                if (iWebview3.getActivity().getApplicationInfo().targetSdkVersion < 23 || Build.VERSION.SDK_INT < 23) {
                                                    jSONArray5.put(strOptString);
                                                    c1931y2.m2978a(iWebview3, strArr2, jSONArrayCreateJSONArray6, jSONArray3, jSONArray4, jSONArray4);
                                                } else {
                                                    arrayList.add(strOptString);
                                                }
                                                jSONArray = jSONArray5;
                                            } else {
                                                jSONArray3.put(strOptString);
                                                jSONArray = jSONArray5;
                                                m2978a(iWebview, strArr, jSONArrayCreateJSONArray6, jSONArray3, jSONArray4, jSONArray);
                                            }
                                            i2++;
                                            c1931y2 = this;
                                            iWebview3 = iWebview;
                                            strArr2 = strArr;
                                            jSONArray5 = jSONArray;
                                        }
                                        JSONArray jSONArray6 = jSONArray5;
                                        PermissionControler.invokeUTSAndroidPermissionRequest(PermissionRequestAction.TYPE_REQUEST, (String[]) arrayList2.toArray(new String[0]));
                                        if (arrayList.size() == 0) {
                                            PermissionControler.invokeUTSAndroidPermissionRequest(PermissionRequestAction.TYPE_COMPLETE, (String[]) arrayList2.toArray(new String[0]));
                                            return null;
                                        }
                                        if (jSONArray3.length() > 0 || jSONArray6.length() > 0) {
                                            ArrayList arrayList3 = new ArrayList();
                                            for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                                                arrayList3.add(jSONArray3.optString(i3));
                                            }
                                            for (int i4 = 0; i4 < jSONArray6.length(); i4++) {
                                                arrayList3.add(jSONArray6.optString(i4));
                                            }
                                            PermissionControler.invokeUTSAndroidPermissionRequest(PermissionRequestAction.TYPE_COMPLETE, (String[]) arrayList3.toArray(new String[0]));
                                        }
                                        String[] strArr3 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                                        a aVar = new a(jSONArray3, iWebview, strArr, jSONArrayCreateJSONArray6, jSONArray4, jSONArray6);
                                        aVar.setTriggerRequestEvent(true);
                                        PermissionUtil.requestSystemPermissions(iWebview.getActivity(), strArr3, PermissionUtil.getRequestCode(), aVar, false);
                                        return null;
                                    }
                                    if ("checkPermission".equals(str)) {
                                        String str19 = strArr[0];
                                        int iCheckSelfPermission2 = PermissionChecker.checkSelfPermission(iWebview.getActivity(), strArr[1]);
                                        if (iCheckSelfPermission2 == -2) {
                                            i = -2;
                                        } else if (iCheckSelfPermission2 == -1) {
                                            i = -1;
                                        } else if (iCheckSelfPermission2 != 0) {
                                            i = iCheckSelfPermission2;
                                        }
                                        Deprecated_JSUtil.execCallback(iWebview, str19, "{checkResult:+" + i + Operators.BLOCK_END_STR, JSUtil.f931OK, true, false);
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    static String m2982b(IWebview iWebview, Object obj) {
        String str;
        Class<?> cls = obj.getClass();
        String strM2406b = AbstractC1854l3.m2406b(cls);
        if (!AbstractC1854l3.m2405a((Class) cls) && cls != String.class && cls != CharSequence.class && !cls.isArray()) {
            str = "object";
        } else {
            str = "basic";
        }
        StringBuffer stringBuffer = new StringBuffer();
        m2975a(iWebview, obj, cls, stringBuffer);
        return Deprecated_JSUtil.wrapJsVar(StringUtil.format("{\"type\":\"%s\", \"value\":%s, \"className\":\"%s\",\"superClassNames\":%s}", str, stringBuffer.toString(), strM2406b, m2971a((Class) cls)), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2978a(IWebview iWebview, String[] strArr, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4) throws JSONException {
        if (jSONArray.length() == jSONArray2.length() + jSONArray3.length() + jSONArray4.length()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("granted", jSONArray2);
                jSONObject.put("deniedPresent", jSONArray3);
                jSONObject.put("deniedAlways", jSONArray4);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Deprecated_JSUtil.execCallback(iWebview, strArr[0], jSONObject.toString(), JSUtil.f931OK, true, false);
        }
    }

    /* renamed from: a */
    private static String m2972a(Exception exc, String str) {
        String message;
        StringBuilder sb = new StringBuilder();
        if (exc.getCause() != null) {
            message = exc.getCause();
        } else {
            boolean zIsEmpty = TextUtils.isEmpty(exc.getMessage());
            message = exc;
            if (!zIsEmpty) {
                message = exc.getMessage();
            }
        }
        sb.append((Object) message);
        sb.append(";at ");
        sb.append(str);
        return StringUtil.format("throw '%s';", sb.toString());
    }

    /* renamed from: a */
    private void m2977a(IWebview iWebview, String str, String str2) {
        if (d.f2567a[ISysEventListener.SysEventType.valueOf(str).ordinal()] != 1) {
            return;
        }
        b bVar = new b(iWebview, str2);
        iWebview.obtainApp().registerSysEventListener(bVar, ISysEventListener.SysEventType.onActivityResult);
        iWebview.obtainFrameView().addFrameViewListener(new c(iWebview, bVar));
    }

    /* renamed from: a */
    static String m2970a(IWebview iWebview, Object obj) {
        String strValueOf;
        Class<?> cls = obj.getClass();
        String strM2406b = AbstractC1854l3.m2406b(cls);
        if (cls != String.class && cls != CharSequence.class) {
            if (AbstractC1854l3.m2405a((Class) cls)) {
                strValueOf = String.valueOf(obj);
            } else {
                String strM2973a = m2973a(obj);
                m2969a(iWebview, strM2973a, obj);
                return StringUtil.format("plus.ios.__Tool.New(%s, true)", Deprecated_JSUtil.wrapJsVar(StringUtil.format("{\"type\":\"%s\", \"value\":%s, \"className\":\"%s\",\"superClassNames\":%s}", "object", JSUtil.QUOTE + strM2973a + JSUtil.QUOTE, strM2406b, m2971a((Class) cls)), false));
            }
        } else {
            strValueOf = JSUtil.QUOTE + String.valueOf(obj) + JSUtil.QUOTE;
        }
        return Deprecated_JSUtil.wrapJsVar(StringUtil.format("{\"type\":\"%s\", \"value\":%s, \"className\":\"%s\",\"superClassNames\":%s}", "basic", strValueOf, strM2406b, m2971a((Class) cls)), false);
    }

    /* renamed from: a */
    static String m2971a(Class cls) throws JSONException {
        JSONStringer jSONStringer = new JSONStringer();
        ArrayList arrayList = new ArrayList();
        try {
            jSONStringer.array();
            m2983b(cls, jSONStringer, arrayList);
            jSONStringer.endArray();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        String string = jSONStringer.toString();
        return string == null ? "[]" : string;
    }

    /* renamed from: a */
    static void m2980a(Class cls, JSONStringer jSONStringer, ArrayList arrayList) throws JSONException {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces != null) {
            for (Class<?> cls2 : interfaces) {
                String name = cls2.getName();
                if (!arrayList.contains(name)) {
                    jSONStringer.value(name);
                    arrayList.add(name);
                    m2980a(cls2, jSONStringer, arrayList);
                }
            }
        }
    }

    /* renamed from: a */
    static void m2975a(IWebview iWebview, Object obj, Class cls, StringBuffer stringBuffer) {
        if (cls != String.class && cls != CharSequence.class) {
            if (AbstractC1854l3.m2405a(cls)) {
                stringBuffer.append(String.valueOf(obj));
                return;
            }
            if (cls.isArray()) {
                int length = Array.getLength(obj);
                stringBuffer.append(Operators.ARRAY_START_STR);
                for (int i = 0; i < length; i++) {
                    stringBuffer.append(m2982b(iWebview, AbstractC1854l3.m2397a(Array.get(obj, i), cls)));
                    if (i != length - 1) {
                        stringBuffer.append(",");
                    }
                }
                stringBuffer.append(Operators.ARRAY_END_STR);
                return;
            }
            String strM2973a = m2973a(obj);
            m2969a(iWebview, strM2973a, obj);
            stringBuffer.append(JSUtil.QUOTE).append(strM2973a).append(JSUtil.QUOTE);
            return;
        }
        stringBuffer.append(JSONObject.quote(String.valueOf(obj)));
    }

    /* renamed from: a */
    private static HashMap m2974a(IWebview iWebview) {
        HashMap map = (HashMap) f2551b.get(Integer.valueOf(iWebview.hashCode()));
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(2);
        f2551b.put(Integer.valueOf(iWebview.hashCode()), map2);
        return map2;
    }

    /* renamed from: a */
    C1848k3 m2985a(HashMap map, String str) {
        return (C1848k3) map.get(str);
    }

    /* renamed from: a */
    C1848k3 m2984a(IWebview iWebview, String str) {
        return m2985a(m2974a(iWebview), str);
    }

    /* renamed from: a */
    private static void m2976a(IWebview iWebview, String str, C1848k3 c1848k3) {
        m2974a(iWebview).put(str, c1848k3);
    }

    /* renamed from: a */
    private static C1848k3 m2969a(IWebview iWebview, String str, Object obj) {
        C1848k3 c1848k3 = new C1848k3(f2552c, obj.getClass(), str, obj);
        m2976a(iWebview, str, c1848k3);
        return c1848k3;
    }

    /* renamed from: a */
    static String m2973a(Object obj) {
        return IFeature.F_INVOCATION + obj.hashCode();
    }

    /* renamed from: a */
    private boolean m2981a(String str, String str2, IWebview iWebview) {
        return iWebview != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && Boolean.parseBoolean(iWebview.obtainApp().obtainConfigProperty(IApp.ConfigProperty.CONFIG_USE_ENCRYPTION)) && "setWebContentsDebuggingEnabled".equalsIgnoreCase(str2) && (TextUtils.isEmpty(str) || "WebView".equalsIgnoreCase(str) || "android.webkit.WebView".equalsIgnoreCase(str));
    }

    /* renamed from: a */
    public void m2987a(String str) {
        TextUtils.isEmpty(str);
    }
}
