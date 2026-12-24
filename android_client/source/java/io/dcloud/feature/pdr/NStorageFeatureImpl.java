package io.dcloud.feature.pdr;

import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.p033db.DCStorage;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class NStorageFeatureImpl implements IFeature {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.NStorageFeatureImpl$a */
    class RunnableC1588a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ DCStorage f1068a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1069b;

        /* renamed from: c */
        final /* synthetic */ String f1070c;

        /* renamed from: d */
        final /* synthetic */ String f1071d;

        RunnableC1588a(DCStorage dCStorage, IWebview iWebview, String str, String str2) {
            this.f1068a = dCStorage;
            this.f1069b = iWebview;
            this.f1070c = str;
            this.f1071d = str2;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            Object obj;
            DCStorage.StorageInfo storageInfoPerformGetItem = this.f1068a.performGetItem(this.f1069b.obtainApp().obtainAppId(), this.f1070c);
            JSONObject jSONObject = new JSONObject();
            int i = storageInfoPerformGetItem.code;
            if (i == 1 && (obj = storageInfoPerformGetItem.f935v) != null) {
                try {
                    jSONObject.put("data", String.valueOf(obj));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                JSUtil.execCallback(this.f1069b, this.f1071d, jSONObject, JSUtil.f931OK, false);
                return;
            }
            try {
                jSONObject.put("code", i);
                jSONObject.put("message", storageInfoPerformGetItem.meg);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            JSUtil.execCallback(this.f1069b, this.f1071d, jSONObject, JSUtil.ERROR, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.NStorageFeatureImpl$b */
    class RunnableC1589b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ DCStorage f1073a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1074b;

        /* renamed from: c */
        final /* synthetic */ String f1075c;

        /* renamed from: d */
        final /* synthetic */ String f1076d;

        /* renamed from: e */
        final /* synthetic */ String f1077e;

        RunnableC1589b(DCStorage dCStorage, IWebview iWebview, String str, String str2, String str3) {
            this.f1073a = dCStorage;
            this.f1074b = iWebview;
            this.f1075c = str;
            this.f1076d = str2;
            this.f1077e = str3;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            DCStorage.StorageInfo storageInfoPerformSetItem = this.f1073a.performSetItem(this.f1074b.getActivity(), this.f1074b.obtainApp().obtainAppId(), this.f1075c, this.f1076d);
            int i = JSUtil.ERROR;
            JSONObject jSONObject = new JSONObject();
            int i2 = storageInfoPerformSetItem.code;
            if (i2 == 1) {
                i = JSUtil.f931OK;
            } else {
                try {
                    jSONObject.put("code", i2);
                    jSONObject.put("message", storageInfoPerformSetItem.meg);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            JSUtil.execCallback(this.f1074b, this.f1077e, jSONObject, i, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.NStorageFeatureImpl$c */
    class RunnableC1590c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ DCStorage f1079a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1080b;

        /* renamed from: c */
        final /* synthetic */ String f1081c;

        RunnableC1590c(DCStorage dCStorage, IWebview iWebview, String str) {
            this.f1079a = dCStorage;
            this.f1080b = iWebview;
            this.f1081c = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            DCStorage.StorageInfo storageInfoPerformClear = this.f1079a.performClear(this.f1080b.getContext(), this.f1080b.obtainApp().obtainAppId());
            JSONObject jSONObject = new JSONObject();
            int i = storageInfoPerformClear.code;
            if (i == 1) {
                JSUtil.execCallback(this.f1080b, this.f1081c, jSONObject, JSUtil.f931OK, false);
                return;
            }
            try {
                jSONObject.put("code", i);
                jSONObject.put("message", storageInfoPerformClear.meg);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            JSUtil.execCallback(this.f1080b, this.f1081c, jSONObject, JSUtil.ERROR, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.NStorageFeatureImpl$d */
    class RunnableC1591d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ DCStorage f1083a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1084b;

        /* renamed from: c */
        final /* synthetic */ String f1085c;

        /* renamed from: d */
        final /* synthetic */ String f1086d;

        RunnableC1591d(DCStorage dCStorage, IWebview iWebview, String str, String str2) {
            this.f1083a = dCStorage;
            this.f1084b = iWebview;
            this.f1085c = str;
            this.f1086d = str2;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            DCStorage.StorageInfo storageInfoPerformRemoveItem = this.f1083a.performRemoveItem(this.f1084b.getContext(), this.f1084b.obtainApp().obtainAppId(), this.f1085c);
            JSONObject jSONObject = new JSONObject();
            int i = storageInfoPerformRemoveItem.code;
            if (i == 1) {
                JSUtil.execCallback(this.f1084b, this.f1086d, jSONObject, JSUtil.f931OK, false);
                return;
            }
            if (i == -3) {
                JSUtil.execCallback(this.f1084b, this.f1086d, jSONObject, JSUtil.f931OK, false);
                return;
            }
            try {
                jSONObject.put("code", i);
                jSONObject.put("message", storageInfoPerformRemoveItem.meg);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            JSUtil.execCallback(this.f1084b, this.f1086d, jSONObject, JSUtil.ERROR, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.NStorageFeatureImpl$e */
    class RunnableC1592e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ DCStorage f1088a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1089b;

        /* renamed from: c */
        final /* synthetic */ String f1090c;

        RunnableC1592e(DCStorage dCStorage, IWebview iWebview, String str) {
            this.f1088a = dCStorage;
            this.f1089b = iWebview;
            this.f1090c = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            Object obj;
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            DCStorage.StorageInfo storageInfoPerformGetAllKeys = this.f1088a.performGetAllKeys(this.f1089b.obtainApp().obtainAppId());
            int i = storageInfoPerformGetAllKeys.code;
            if (i != 1 || (obj = storageInfoPerformGetAllKeys.f935v) == null) {
                try {
                    jSONObject.put("code", i);
                    jSONObject.put("message", storageInfoPerformGetAllKeys.meg);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                JSUtil.execCallback(this.f1089b, this.f1090c, jSONObject, JSUtil.ERROR, false);
                return;
            }
            List list = (List) obj;
            if (list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            try {
                jSONObject.put("keys", jSONArray);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            JSUtil.execCallback(this.f1089b, this.f1090c, jSONObject, JSUtil.f931OK, false);
        }
    }

    /* renamed from: a */
    void m1354a(IWebview iWebview, String str, String str2) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.execute(new RunnableC1588a(dCStorage, iWebview, str, str2));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    String m1357b(IWebview iWebview, String str) {
        DCStorage.StorageInfo storageInfoPerformGetItem;
        Object obj;
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage == null || (storageInfoPerformGetItem = dCStorage.performGetItem(iWebview.obtainApp().obtainAppId(), str)) == null || storageInfoPerformGetItem.code != 1 || (obj = storageInfoPerformGetItem.f935v) == null) {
                return null;
            }
            return (String) obj;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    void m1361c(IWebview iWebview, String str, String str2) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.performSetItem(iWebview.getActivity(), iWebview.obtainApp().obtainAppId(), str, str2);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    void m1362d(IWebview iWebview, String str) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.performRemoveItem(iWebview.getContext(), iWebview.obtainApp().obtainAppId(), str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
        DCStorage dCStorage = DCStorage.getDCStorage(null);
        if (dCStorage != null) {
            dCStorage.close();
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) {
        str.getClass();
        str.hashCode();
        switch (str) {
            case "clearAsync":
                m1353a(iWebview, strArr[0]);
                break;
            case "setItemAsync":
                m1355a(iWebview, strArr[1], strArr[2], strArr[0]);
                break;
            case "getItem":
                String strM1357b = m1357b(iWebview, strArr[0]);
                if (strM1357b != null) {
                    break;
                }
                break;
            case "removeItemAsync":
                m1358b(iWebview, strArr[1], strArr[0]);
                break;
            case "clear":
                m1352a(iWebview);
                break;
            case "removeItem":
                m1362d(iWebview, strArr[0]);
                break;
            case "getAllKeysAsync":
                m1360c(iWebview, strArr[0]);
                break;
            case "setItem":
                m1361c(iWebview, strArr[0], strArr[1]);
                break;
            case "getItemAsync":
                m1354a(iWebview, strArr[1], strArr[0]);
                break;
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
    }

    /* renamed from: a */
    void m1355a(IWebview iWebview, String str, String str2, String str3) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.execute(new RunnableC1589b(dCStorage, iWebview, str, str2, str3));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    void m1360c(IWebview iWebview, String str) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.execute(new RunnableC1592e(dCStorage, iWebview, str));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    void m1358b(IWebview iWebview, String str, String str2) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.execute(new RunnableC1591d(dCStorage, iWebview, str, str2));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    void m1352a(IWebview iWebview) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.performClear(iWebview.getContext(), iWebview.obtainApp().obtainAppId());
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    int m1359c(IWebview iWebview) {
        Object obj;
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage == null) {
                return 0;
            }
            DCStorage.StorageInfo storageInfoPerformGetAllKeys = dCStorage.performGetAllKeys(iWebview.obtainApp().obtainAppId());
            if (storageInfoPerformGetAllKeys.code != 1 || (obj = storageInfoPerformGetAllKeys.f935v) == null) {
                return 0;
            }
            return ((List) obj).size();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    String m1356b(IWebview iWebview) {
        Object obj;
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                DCStorage.StorageInfo storageInfoPerformGetAllKeys = dCStorage.performGetAllKeys(iWebview.obtainApp().obtainAppId());
                if (storageInfoPerformGetAllKeys.code == 1 && (obj = storageInfoPerformGetAllKeys.f935v) != null) {
                    List list = (List) obj;
                    StringBuffer stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
                    if (list.size() > 0) {
                        int size = list.size() - 1;
                        for (int i = 0; i < list.size(); i++) {
                            stringBuffer.append("'").append((String) list.get(i)).append("'");
                            if (i == size) {
                                stringBuffer.append(Operators.ARRAY_END_STR);
                            } else {
                                stringBuffer.append(",");
                            }
                        }
                    } else {
                        stringBuffer.append(Operators.ARRAY_END_STR);
                    }
                    return stringBuffer.toString();
                }
                return "";
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    void m1353a(IWebview iWebview, String str) {
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null) {
                dCStorage.execute(new RunnableC1590c(dCStorage, iWebview, str));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    String m1351a(IWebview iWebview, int i) {
        DCStorage.StorageInfo storageInfoPerformGetAllKeys;
        Object obj;
        List list;
        try {
            DCStorage dCStorage = DCStorage.getDCStorage(iWebview.getContext());
            if (dCStorage != null && (obj = (storageInfoPerformGetAllKeys = dCStorage.performGetAllKeys(iWebview.obtainApp().obtainAppId())).f935v) != null && (obj instanceof List) && storageInfoPerformGetAllKeys.code == 1 && (list = (List) obj) != null && i < list.size()) {
                return (String) list.get(i);
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }
}
