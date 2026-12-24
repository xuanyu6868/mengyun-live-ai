package io.dcloud.p038p;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.e4 */
/* loaded from: classes2.dex */
class C1809e4 {

    /* renamed from: a */
    AbsMgr f1750a;

    /* renamed from: b */
    ConcurrentHashMap f1751b = new ConcurrentHashMap();

    /* renamed from: c */
    ArrayList f1752c = new ArrayList();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e4$a */
    class a implements MessageHandler.IMessages {

        /* renamed from: a */
        final /* synthetic */ c f1753a;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.e4$a$a, reason: collision with other inner class name */
        class C2707a implements ICallBack {
            C2707a() {
            }

            @Override // io.dcloud.common.DHInterface.ICallBack
            public Object onCallBack(int i, Object obj) {
                if (i == -1) {
                    Log.i("console", "nativeApp pull fail");
                } else if (i == 1) {
                    Log.i("console", "nativeApp pull success");
                }
                C1809e4.this.f1751b.clear();
                C1809e4.this.m1923a();
                return null;
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.e4$a$b */
        class b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f1756a;

            b(String str) {
                this.f1756a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (DHFile.delete(this.f1756a)) {
                    Log.i("console", "rm file success");
                } else {
                    Log.i("console", "rm file fail");
                }
                C1809e4.this.f1751b.clear();
                C1809e4.this.m1923a();
            }
        }

        a(c cVar) {
            this.f1753a = cVar;
        }

        @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
        public void execute(Object obj) throws Throwable {
            String str = this.f1753a.f1763a;
            str.getClass();
            str.hashCode();
            switch (str) {
                case "delete":
                    String str2 = this.f1753a.f1764b;
                    if (!new File(str2).exists()) {
                        Log.i("console", "rm file fail");
                        C1809e4.this.f1751b.clear();
                        C1809e4.this.m1923a();
                        break;
                    } else {
                        ThreadPool.self().addSingleThreadTask(new b(str2));
                        break;
                    }
                case "script":
                    String str3 = this.f1753a.f1764b;
                    if ("restart".equals(str3)) {
                        C1809e4.this.f1750a.processEvent(IMgr.MgrType.AppMgr, 3, "snc:CID");
                    } else if (AbsoluteConst.JSON_KEY_DEBUG_REFRESH.equals(str3)) {
                        C1809e4.this.f1750a.processEvent(IMgr.MgrType.AppMgr, 27, null);
                    } else if ("restartAndRun".equals(str3)) {
                        C1809e4.this.f1750a.getContext().startActivity(Intent.makeRestartActivityTask(C1809e4.this.f1750a.getContext().getPackageManager().getLaunchIntentForPackage(C1809e4.this.f1750a.getContext().getPackageName()).getComponent()));
                        Runtime.getRuntime().exit(0);
                    }
                    C1809e4.this.f1751b.clear();
                    C1809e4.this.m1923a();
                    break;
                case "update":
                    String str4 = this.f1753a.f1764b;
                    if ("all".equals(str4)) {
                        C1809e4.this.f1750a.processEvent(IMgr.MgrType.WindowMgr, 13, null);
                    } else if ("current".equals(str4)) {
                        C1809e4.this.f1750a.processEvent(IMgr.MgrType.WindowMgr, 12, null);
                    } else {
                        C1809e4.this.f1750a.processEvent(IMgr.MgrType.WindowMgr, 14, str4);
                    }
                    C1809e4.this.f1751b.clear();
                    C1809e4.this.m1923a();
                    break;
                case "pull":
                    String str5 = this.f1753a.f1764b;
                    if (!TextUtils.isEmpty(str5)) {
                        C1809e4.this.m1926a(str5, new C2707a());
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e4$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f1758a;

        /* renamed from: b */
        final /* synthetic */ String f1759b;

        /* renamed from: c */
        final /* synthetic */ File f1760c;

        /* renamed from: d */
        final /* synthetic */ ICallBack f1761d;

        b(String str, String str2, File file, ICallBack iCallBack) {
            this.f1758a = str;
            this.f1759b = str2;
            this.f1760c = file;
            this.f1761d = iCallBack;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            int iCopyFile = DHFile.copyFile(this.f1758a, this.f1759b);
            DHFile.delete(this.f1760c.getParent());
            if (iCopyFile == 1) {
                ICallBack iCallBack = this.f1761d;
                if (iCallBack != null) {
                    iCallBack.onCallBack(1, null);
                    return;
                }
                return;
            }
            ICallBack iCallBack2 = this.f1761d;
            if (iCallBack2 != null) {
                iCallBack2.onCallBack(-1, null);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.e4$c */
    class c {

        /* renamed from: a */
        String f1763a;

        /* renamed from: b */
        String f1764b;

        c() {
        }
    }

    C1809e4(AbsMgr absMgr) {
        this.f1750a = null;
        this.f1750a = absMgr;
    }

    /* renamed from: b */
    private ArrayList m1922b(String str) {
        ArrayList arrayList = new ArrayList(1);
        if (str.startsWith(AbsoluteConst.SOCKET_NATIVE_COMMAND)) {
            str = str.substring(4);
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char cCharAt = strTrim.charAt(i2);
            i2++;
            if (i2 == length || ((m1928b(cCharAt) && arrayList2.size() % 2 == 0) || m1927a(cCharAt))) {
                String strTrim2 = strTrim.substring(i3, i2).trim();
                if (!"".equals(strTrim2)) {
                    arrayList2.add(strTrim2);
                    i3 = i2;
                }
            }
        }
        int size = arrayList2.size();
        while (i < size) {
            c cVar = new c();
            cVar.f1763a = (String) arrayList2.get(i);
            cVar.f1764b = (String) arrayList2.get(i + 1);
            i += 2;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    /* renamed from: a */
    synchronized void m1925a(String str) {
        ArrayList arrayListM1922b = m1922b(str);
        if (arrayListM1922b != null && !arrayListM1922b.isEmpty()) {
            this.f1752c.addAll(arrayListM1922b);
        }
        m1923a();
    }

    /* renamed from: a */
    boolean m1927a(char c2) {
        return c2 == '\r' || c2 == '\n';
    }

    /* renamed from: b */
    boolean m1928b(char c2) {
        return c2 == '\t' || c2 == 11 || c2 == '\f' || c2 == ' ' || c2 == 160 || c2 == 12288;
    }

    /* renamed from: a */
    public synchronized void m1923a() {
        ArrayList arrayList;
        c cVar;
        if (!this.f1751b.isEmpty() || (arrayList = this.f1752c) == null || arrayList.isEmpty() || (cVar = (c) this.f1752c.remove(0)) == null) {
            return;
        }
        this.f1751b.put("runing", cVar);
        m1924a(cVar);
    }

    /* renamed from: a */
    public void m1924a(c cVar) {
        MessageHandler.sendMessage(new a(cVar), null);
    }

    /* renamed from: a */
    public synchronized void m1926a(String str, ICallBack iCallBack) throws Throwable {
        Throwable th;
        JSONObject jSONObject;
        try {
            try {
                if (!PdrUtil.isEmpty(str)) {
                    try {
                        try {
                            jSONObject = new JSONObject(str);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            jSONObject = null;
                        }
                        if (jSONObject == null) {
                            Log.i("console", "nativeApp pull fail");
                            if (iCallBack != null) {
                                iCallBack.onCallBack(-1, null);
                            }
                        } else {
                            String strOptString = jSONObject.optString("appid");
                            String strOptString2 = jSONObject.optString("filePath");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                String str2 = BaseInfo.sBaseFsAppsPath + strOptString + "/www";
                                File file = new File(strOptString2);
                                if (file.exists()) {
                                    ThreadPool.self().addSingleThreadTask(new b(strOptString2, str2, file, iCallBack));
                                } else {
                                    Log.i("console", "nativeApp pull fail");
                                    if (iCallBack != null) {
                                        iCallBack.onCallBack(-1, null);
                                    }
                                }
                            } else {
                                Log.i("console", "nativeApp pull fail");
                                if (iCallBack != null) {
                                    iCallBack.onCallBack(-1, null);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
