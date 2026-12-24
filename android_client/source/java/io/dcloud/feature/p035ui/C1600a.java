package io.dcloud.feature.p035ui;

import android.content.SharedPreferences;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.application.DCLoudApplicationImpl;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.util.AnimOptions;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.ui.a */
/* loaded from: classes2.dex */
public class C1600a implements ISysEventListener {

    /* renamed from: d */
    AbsMgr f1131d;

    /* renamed from: f */
    IApp f1133f;

    /* renamed from: g */
    IActivityHandler f1134g;

    /* renamed from: k */
    SharedPreferences f1138k;

    /* renamed from: l */
    private C1602c f1139l;

    /* renamed from: a */
    IWebview f1128a = null;

    /* renamed from: b */
    List f1129b = null;

    /* renamed from: c */
    List f1130c = new ArrayList(1);

    /* renamed from: e */
    HashMap f1132e = new HashMap();

    /* renamed from: h */
    boolean f1135h = false;

    /* renamed from: i */
    boolean f1136i = false;

    /* renamed from: j */
    boolean f1137j = false;

    /* renamed from: m */
    private List f1140m = new ArrayList();

    /* renamed from: n */
    boolean f1141n = false;

    /* renamed from: o */
    ArrayList f1142o = null;

    /* renamed from: p */
    private a f1143p = new a();

    /* renamed from: q */
    StringBuffer f1144q = new StringBuffer();

    /* renamed from: r */
    HashMap f1145r = new HashMap();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.a$a */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1602c c1602c, C1602c c1602c2) {
            int i = c1602c.f1172E - c1602c2.f1172E;
            return i == 0 ? c1602c.f1197u > c1602c2.f1197u ? 1 : -1 : i;
        }
    }

    C1600a(AbsMgr absMgr, IApp iApp) {
        this.f1133f = null;
        this.f1134g = null;
        Logger.m897e("IAN", "new AppWidgetMgr   " + System.currentTimeMillis() + "appid==" + iApp.obtainAppId());
        this.f1131d = absMgr;
        this.f1133f = iApp;
        this.f1138k = DCLoudApplicationImpl.self().getContext().getApplicationContext().getSharedPreferences("pdr", 0);
        IActivityHandler iActivityHandler = DCloudAdapterUtil.getIActivityHandler(iApp.getActivity());
        if (iActivityHandler != null) {
            this.f1134g = iActivityHandler;
        }
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onKeyUp);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onKeyDown);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onKeyLongPress);
        iApp.registerSysEventListener(this, ISysEventListener.SysEventType.onWebAppSrcUpZip);
    }

    /* renamed from: h */
    private void m1384h() {
        for (C1602c c1602c : this.f1130c) {
            if (c1602c.f1171D) {
                c1602c.f1201y.obtainWebView().loadUrl(c1602c.f1202z);
                c1602c.f1171D = false;
            }
        }
    }

    /* renamed from: a */
    void m1391a(String str, AbstractC1601b abstractC1601b) {
        this.f1132e.put(str, abstractC1601b);
    }

    /* renamed from: b */
    public void m1396b(IFrameView iFrameView) {
        this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 8, iFrameView);
    }

    /* renamed from: c */
    boolean m1404c(String str) {
        return false;
    }

    /* renamed from: d */
    C1602c m1405d() {
        return m1386a(3);
    }

    /* renamed from: e */
    void m1408e(C1602c c1602c) {
        if (this.f1130c.contains(c1602c)) {
            return;
        }
        this.f1130c.add(c1602c);
    }

    /* renamed from: f */
    void m1409f(C1602c c1602c) {
        if (c1602c.f1170C) {
            return;
        }
        Logger.m893d("AppWidgetMgr.showMaskLayer " + c1602c.f1202z);
        if (this.f1142o == null) {
            this.f1142o = new ArrayList();
        }
        c1602c.f1170C = true;
        this.f1142o.add(c1602c);
        this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 29, c1602c.f1201y);
    }

    /* renamed from: g */
    void m1411g(C1602c c1602c) {
        Logger.m894d(Logger.MAP_TAG, "sortNWindowByZIndex beign");
        Collections.sort(this.f1130c, this.f1143p);
        Collections.sort(this.f1129b, this.f1143p);
        this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 26, c1602c.f1201y.obtainWebAppRootView());
    }

    /* renamed from: i */
    void m1412i() throws JSONException, NumberFormatException {
        IFrameView iFrameView = (IFrameView) this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 44, this.f1133f);
        int frameType = iFrameView.getFrameType();
        if (frameType != 2 && frameType != 4 && frameType != 5) {
            iFrameView.obtainApp().setNeedRefreshApp(true);
            return;
        }
        iFrameView.obtainApp().setNeedRefreshApp(false);
        int size = this.f1130c.size();
        JSONArray jSONArray = new JSONArray();
        for (int i = size - 1; i >= 0; i--) {
            C1602c c1602c = (C1602c) this.f1130c.get(i);
            int frameType2 = c1602c.f1201y.getFrameType();
            if (frameType2 == 2) {
                m1390a(c1602c.f1201y.obtainApp(), c1602c.f1201y.obtainWebView());
            } else if (frameType2 == 4 || frameType2 == 5) {
                c1602c.m1456a(c1602c, true);
            } else {
                c1602c.m1460b(c1602c.f1201y.obtainWebView(), jSONArray, c1602c);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0116 A[PHI: r2
  0x0116: PHI (r2v1 boolean) = (r2v0 boolean), (r2v8 boolean) binds: [B:24:0x0053, B:52:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // io.dcloud.common.DHInterface.ISysEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
        ISysEventListener.SysEventType sysEventType2;
        IFrameView iFrameView;
        boolean z = true;
        if (BaseInfo.sDoingAnimation) {
            return true;
        }
        ISysEventListener.SysEventType sysEventType3 = ISysEventListener.SysEventType.onKeyUp;
        boolean zM1382a = false;
        if (sysEventType != sysEventType3 && sysEventType != ISysEventListener.SysEventType.onKeyDown && sysEventType != ISysEventListener.SysEventType.onKeyLongPress) {
            if (sysEventType != ISysEventListener.SysEventType.onStop) {
                if (sysEventType == ISysEventListener.SysEventType.onWebAppSrcUpZip) {
                    m1383f();
                    m1384h();
                }
                return false;
            }
            for (C1602c c1602c : this.f1130c) {
                c1602c.mo1426d().onDispose();
                c1602c.mo1426d().dispose();
            }
            return true;
        }
        Integer num = (Integer) ((Object[]) obj)[0];
        int iIntValue = num.intValue();
        if (sysEventType != sysEventType3) {
            sysEventType2 = sysEventType;
        } else if (iIntValue == 4) {
            C1602c c1602cM1405d = m1405d();
            if (c1602cM1405d != null) {
                iFrameView = c1602cM1405d.f1201y;
                boolean zM1465b = c1602cM1405d.m1465b("back", StringUtil.format("{keyType:'%s',keyCode:%d}", "back", num), false);
                if (zM1465b || this.f1130c.size() != 1) {
                    zM1382a = zM1465b;
                } else {
                    this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 20, this.f1133f);
                    zM1382a = true;
                }
            } else {
                iFrameView = (IFrameView) this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 43, this.f1133f);
            }
            if (!zM1382a && iFrameView != null) {
                IWebview iWebviewObtainWebView = iFrameView.obtainWebView();
                if (iWebviewObtainWebView.canGoBack()) {
                    iWebviewObtainWebView.goBackOrForward(-1);
                    zM1382a = true;
                } else if (c1602cM1405d != null) {
                    m1397b(c1602cM1405d);
                    c1602cM1405d.mo1427e();
                }
                if (!zM1382a) {
                    Collections.sort(this.f1130c, this.f1143p);
                    Collections.sort(this.f1129b, this.f1143p);
                    AbsMgr absMgr = this.f1131d;
                    IMgr.MgrType mgrType = IMgr.MgrType.WindowMgr;
                    absMgr.processEvent(mgrType, 26, this.f1133f.obtainWebAppRootView());
                    AnimOptions animOptions = ((AdaFrameItem) iFrameView).getAnimOptions();
                    if (PdrUtil.isEmpty(WXInstanceApm.VALUE_ERROR_CODE_DEFAULT)) {
                        animOptions.duration_close = animOptions.duration_show;
                    } else {
                        animOptions.duration_close = PdrUtil.parseInt(WXInstanceApm.VALUE_ERROR_CODE_DEFAULT, animOptions.duration_close);
                    }
                    animOptions.mOption = (byte) 1;
                    animOptions.setCloseAnimType(PdrUtil.isEmpty("none") ? "auto" : "none");
                    this.f1131d.processEvent(mgrType, 2, iFrameView);
                    zM1382a = true;
                }
            }
            if (!zM1382a) {
                sysEventType2 = sysEventType;
                zM1382a = m1382a("back", sysEventType2, "back", iIntValue, false);
            }
        } else {
            sysEventType2 = sysEventType;
            if (iIntValue == 82) {
                zM1382a = m1382a(AbsoluteConst.EVENTS_MENU, sysEventType2, AbsoluteConst.EVENTS_MENU, iIntValue, false);
            } else if (iIntValue == 24) {
                zM1382a = m1382a(AbsoluteConst.EVENTS_VOLUME_UP, sysEventType2, AbsoluteConst.EVENTS_VOLUME_UP, iIntValue, false);
            } else if (iIntValue == 25) {
                zM1382a = m1382a(AbsoluteConst.EVENTS_VOLUME_DOWN, sysEventType2, AbsoluteConst.EVENTS_VOLUME_DOWN, iIntValue, false);
            } else if (iIntValue == 84) {
                zM1382a = m1382a("search", sysEventType2, "search", iIntValue, false);
            }
        }
        String str = sysEventType2 == sysEventType3 ? AbsoluteConst.EVENTS_KEY_UP : sysEventType2 == ISysEventListener.SysEventType.onKeyDown ? AbsoluteConst.EVENTS_KEY_DOWN : sysEventType2 == ISysEventListener.SysEventType.onKeyLongPress ? AbsoluteConst.EVENTS_LONG_PRESSED : null;
        if (DeviceInfo.isVolumeButtonEnabled || (iIntValue != 24 && iIntValue != 25)) {
            z = zM1382a;
        }
        return m1382a(str, sysEventType2, str, iIntValue, false) | z;
    }

    /* renamed from: a */
    AbstractC1601b m1385a(String str) {
        return (AbstractC1601b) this.f1132e.get(str);
    }

    /* renamed from: b */
    boolean m1398b(IWebview iWebview) {
        return this.f1128a == iWebview;
    }

    /* renamed from: c */
    public void m1402c(IFrameView iFrameView) {
        this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 22, iFrameView);
    }

    /* renamed from: d */
    void m1406d(C1602c c1602c) {
        if (c1602c == null) {
            return;
        }
        Logger.m893d("AppWidgetMgr.hideMaskLayer " + c1602c.f1202z);
        this.f1131d.processEvent(IMgr.MgrType.WindowMgr, 30, c1602c.f1201y);
        c1602c.f1170C = false;
        ArrayList arrayList = this.f1142o;
        if (arrayList != null) {
            arrayList.remove(c1602c);
        }
    }

    /* renamed from: a */
    void m1389a() {
        this.f1130c.clear();
    }

    /* renamed from: b */
    synchronized String m1395b() {
        StringBuffer stringBuffer;
        stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
        boolean z = false;
        for (C1602c c1602c : this.f1130c) {
            if (!m1393a(c1602c.m1480r()) && !c1602c.m1478p()) {
                stringBuffer.append(c1602c.mo1430h()).append(",");
                z = true;
            }
        }
        if (z) {
            stringBuffer.delete(stringBuffer.length() - 1, stringBuffer.length());
        }
        stringBuffer.append(Operators.ARRAY_END_STR);
        return stringBuffer.toString();
    }

    /* renamed from: c */
    int m1400c(C1602c c1602c) {
        int size = this.f1129b.size();
        for (int i = size - 1; i >= 0; i--) {
            if (((C1602c) this.f1129b.get(i)).f1172E <= c1602c.f1172E) {
                return i + 1;
            }
        }
        return size;
    }

    /* renamed from: e */
    synchronized String m1407e() {
        StringBuffer stringBuffer;
        stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
        boolean z = false;
        for (C1602c c1602c : this.f1130c) {
            if (c1602c.m1477o() && !c1602c.m1478p()) {
                stringBuffer.append(c1602c.mo1430h()).append(",");
                z = true;
            }
        }
        if (z) {
            stringBuffer.delete(stringBuffer.length() - 1, stringBuffer.length());
        }
        stringBuffer.append(Operators.ARRAY_END_STR);
        return stringBuffer.toString();
    }

    /* renamed from: a */
    void m1392a(String str, C1602c c1602c, int i) {
        if (this.f1129b == null) {
            this.f1129b = Collections.synchronizedList(new ArrayList(1));
        }
        if (!this.f1129b.contains(c1602c)) {
            this.f1129b.add(i, c1602c);
        }
        Collections.sort(this.f1130c, this.f1143p);
        Collections.sort(this.f1129b, this.f1143p);
    }

    /* renamed from: g */
    void m1410g() {
        this.f1128a = null;
    }

    /* renamed from: f */
    private void m1383f() {
        m1406d(this.f1139l);
    }

    /* renamed from: c */
    void m1403c(IWebview iWebview) {
        this.f1128a = iWebview;
    }

    /* renamed from: c */
    C1602c m1401c() {
        return m1386a(2);
    }

    /* renamed from: a */
    boolean m1393a(IWebview iWebview) {
        return iWebview.obtainFrameView().getFrameType() == 6 && !m1398b(iWebview);
    }

    /* renamed from: a */
    C1602c m1386a(int i) {
        int size = this.f1130c.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1602c c1602c = (C1602c) this.f1130c.get(i2);
            if (c1602c.f1201y.getFrameType() == i) {
                return c1602c;
            }
        }
        return null;
    }

    /* renamed from: b */
    void m1397b(C1602c c1602c) {
        this.f1129b.remove(c1602c);
        this.f1130c.remove(c1602c);
    }

    /* renamed from: b */
    public boolean m1399b(String str) {
        boolean z = true;
        if (this.f1134g != null && str != null) {
            if (!PdrUtil.isNetPath(str.toLowerCase(Locale.getDefault())) && m1404c(this.f1133f.obtainAppId()) && BaseInfo.isWap2AppAppid(this.f1133f.obtainAppId())) {
                if (str.startsWith(DeviceInfo.FILE_PROTOCOL)) {
                    str = str.substring(7);
                }
                str = PdrUtil.stripQuery(PdrUtil.stripAnchor(str));
                String strConvert2RelPath = this.f1133f.convert2RelPath(str);
                if (strConvert2RelPath.startsWith(BaseInfo.REL_PRIVATE_WWW_DIR)) {
                    strConvert2RelPath = strConvert2RelPath.substring(5);
                }
                if (!BaseInfo.containsInTemplate(this.f1133f, strConvert2RelPath) && !new File(str).exists()) {
                    z = false;
                }
            }
            Logger.m893d("hasFile = " + z + ";filePath=" + str);
        }
        return z;
    }

    /* renamed from: a */
    C1602c m1387a(IFrameView iFrameView) {
        int size = this.f1130c.size();
        for (int i = 0; i < size; i++) {
            C1602c c1602c = (C1602c) this.f1130c.get(i);
            if (c1602c.f1201y.equals(iFrameView)) {
                return c1602c;
            }
        }
        return null;
    }

    /* renamed from: a */
    synchronized C1602c m1388a(String str, String str2, String str3) {
        int size = this.f1130c.size();
        for (int i = 0; i < size; i++) {
            C1602c c1602c = (C1602c) this.f1130c.get(i);
            String strValueOf = String.valueOf(c1602c.f1201y.hashCode());
            String strM1475m = c1602c.m1475m();
            if ((PdrUtil.isEquals(str, strValueOf) || PdrUtil.isEquals(str2, c1602c.f1158e) || PdrUtil.isEquals(str3, strM1475m)) && !m1393a(c1602c.m1480r())) {
                return c1602c;
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m1382a(String str, ISysEventListener.SysEventType sysEventType, String str2, int i, boolean z) {
        String str3 = StringUtil.format("{keyType:'%s',keyCode:%d}", str2, Integer.valueOf(i));
        List list = this.f1129b;
        if (list != null) {
            int size = list.size();
            Logger.m894d("AppWidgetMgr", "syncExecBaseEvent windowCount = " + size);
            int i2 = size - 1;
            for (int i3 = i2; i3 >= 0; i3--) {
                C1602c c1602c = (C1602c) this.f1129b.get(i3);
                if (c1602c != null && c1602c.f1154a == null && ((c1602c.m1478p() || c1602c.f1173F) && c1602c.f1201y.getFrameType() != 6)) {
                    if ((i2 == i3 && "back".equals(str) && c1602c.m1469c(str, str3, z)) || c1602c.m1465b(str, str3, z)) {
                        return true;
                    }
                    if (!BaseInfo.USE_ACTIVITY_HANDLE_KEYEVENT && str2 != null && (c1602c.m1464b(str2) || (sysEventType == ISysEventListener.SysEventType.onKeyDown && ((c1602c.m1464b("back") && i == 4) || ((c1602c.m1464b(AbsoluteConst.EVENTS_MENU) && i == 82) || ((c1602c.m1464b(AbsoluteConst.EVENTS_VOLUME_DOWN) && i == 25) || ((c1602c.m1464b(AbsoluteConst.EVENTS_VOLUME_UP) && i == 24) || (c1602c.m1464b("search") && i == 84)))))))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    boolean m1394a(C1602c c1602c) {
        if (!m1404c(this.f1133f.obtainAppId())) {
            c1602c.f1171D = false;
        }
        if (c1602c.f1171D && m1399b(c1602c.f1202z)) {
            c1602c.m1480r().loadUrl(c1602c.f1202z);
            c1602c.f1171D = false;
        }
        return c1602c.f1171D;
    }

    /* renamed from: a */
    void m1390a(IApp iApp, IWebview iWebview) {
        if (!iWebview.getWebviewProperty("plusrequire").equals("none")) {
            iWebview.appendPreloadJsFile(iApp.convert2AbsFullPath(null, "_www/__wap2app.js"));
            iWebview.appendPreloadJsFile(iApp.convert2AbsFullPath(null, "_www/__wap2appconfig.js"));
        }
        iWebview.setPreloadJsFile(iApp.convert2AbsFullPath(iWebview.obtainFullUrl(), "_www/server_index_append.js"), true);
        String strConvert2AbsFullPath = iApp.convert2AbsFullPath(null, "_www/server_index_append.css");
        if (new File(strConvert2AbsFullPath).exists()) {
            iWebview.setCssFile(strConvert2AbsFullPath, null);
            return;
        }
        String strConvert2AbsFullPath2 = iApp.convert2AbsFullPath(null, "_www/__wap2app.css");
        if (new File(strConvert2AbsFullPath2).exists()) {
            iWebview.setCssFile(strConvert2AbsFullPath2, null);
        }
    }
}
