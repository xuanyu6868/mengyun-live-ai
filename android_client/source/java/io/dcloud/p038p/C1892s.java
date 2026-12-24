package io.dcloud.p038p;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.widget.CheckBox;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.dcloud.android.widget.dialog.DCloudAlertDialog;
import io.dcloud.PdrR;
import io.dcloud.WebAppActivity;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.ICore;
import io.dcloud.common.DHInterface.IDCloudWebviewClientListener;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.DHInterface.IWebviewStateListener;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.p028ui.webview.WebResUtil;
import io.dcloud.common.adapter.p028ui.webview.WebViewFactory;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.constant.DataInterface;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.constant.StringConst;
import io.dcloud.common.p032ui.PrivacyManager;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.CheckSignatureUtil;
import io.dcloud.common.util.DataUtil;
import io.dcloud.common.util.DialogUtil;
import io.dcloud.common.util.ErrorDialogUtil;
import io.dcloud.common.util.IOUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.ThreadPool;
import io.dcloud.feature.internal.sdk.SDK;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.s */
/* loaded from: classes2.dex */
public final class C1892s extends AbsMgr implements IMgr.AppEvent {

    /* renamed from: j */
    private static String f2316j;

    /* renamed from: a */
    C1809e4 f2317a;

    /* renamed from: b */
    ArrayList f2318b;

    /* renamed from: c */
    ArrayList f2319c;

    /* renamed from: d */
    C1795c4 f2320d;

    /* renamed from: e */
    Class[] f2321e;

    /* renamed from: f */
    private AlertDialog f2322f;

    /* renamed from: g */
    JSONObject f2323g;

    /* renamed from: h */
    private AlertDialog f2324h;

    /* renamed from: i */
    private AlertDialog f2325i;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$a */
    class a implements ICallBack {
        a() {
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            String unused = C1892s.f2316j = String.valueOf(obj);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$c */
    class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Activity f2329a;

        /* renamed from: b */
        final /* synthetic */ String f2330b;

        /* renamed from: c */
        final /* synthetic */ C1810e5 f2331c;

        /* renamed from: d */
        final /* synthetic */ CheckBox f2332d;

        /* renamed from: e */
        final /* synthetic */ String f2333e;

        /* renamed from: f */
        final /* synthetic */ C1810e5 f2334f;

        /* renamed from: g */
        final /* synthetic */ C1810e5 f2335g;

        /* renamed from: h */
        final /* synthetic */ boolean f2336h;

        c(Activity activity, String str, C1810e5 c1810e5, CheckBox checkBox, String str2, C1810e5 c1810e52, C1810e5 c1810e53, boolean z) {
            this.f2329a = activity;
            this.f2330b = str;
            this.f2331c = c1810e5;
            this.f2332d = checkBox;
            this.f2333e = str2;
            this.f2334f = c1810e52;
            this.f2335g = c1810e53;
            this.f2336h = z;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i != -2) {
                if (i != -3 && i == -1) {
                    if (this.f2332d.isChecked()) {
                        C1370SP.setBundleData(this.f2329a, "pdr", AbsoluteConst.TEST_RUN + this.f2330b, "__am=t");
                    }
                    C1892s.this.m2661a(this.f2329a, this.f2330b, this.f2333e, this.f2331c, this.f2334f, this.f2335g, this.f2336h);
                    C1892s.this.f2322f.dismiss();
                    return;
                }
                return;
            }
            C1892s.this.f2322f.dismiss();
            IActivityHandler iActivityHandler = DCloudAdapterUtil.getIActivityHandler(this.f2329a);
            if (iActivityHandler != null) {
                iActivityHandler.closeAppStreamSplash(this.f2330b);
                BaseInfo.setLoadingLaunchePage(false, "closeSplashScreen0");
                if (C1892s.this.f2320d.m1819e() == 0) {
                    this.f2329a.finish();
                    return;
                }
                C1810e5 c1810e5 = this.f2331c;
                if (c1810e5 != null) {
                    c1810e5.m1984w();
                }
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                this.f2329a.startActivity(intent);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$d */
    class d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Activity f2338a;

        d(Activity activity) {
            this.f2338a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse("https://ask.dcloud.net.cn/article/35627"));
            this.f2338a.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$e */
    class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Activity f2340a;

        e(Activity activity) {
            this.f2340a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse("https://ask.dcloud.net.cn/article/35877"));
            this.f2340a.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$f */
    class f implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1810e5 f2342a;

        f(C1810e5 c1810e5) {
            this.f2342a = c1810e5;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            if (AppRuntime.hasPrivacyForNotShown(this.f2342a.getActivity())) {
                return null;
            }
            ((AbsMgr) C1892s.this).mCore.onRestart(this.f2342a.getActivity());
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$g */
    class g implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1810e5 f2344a;

        /* renamed from: b */
        final /* synthetic */ boolean f2345b;

        /* renamed from: c */
        final /* synthetic */ String f2346c;

        /* renamed from: d */
        final /* synthetic */ ICallBack f2347d;

        g(C1810e5 c1810e5, boolean z, String str, ICallBack iCallBack) {
            this.f2344a = c1810e5;
            this.f2345b = z;
            this.f2346c = str;
            this.f2347d = iCallBack;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            if (this.f2344a.m1961a(this.f2345b)) {
                this.f2347d.onCallBack(0, null);
            } else {
                Logger.m897e(Logger.AppMgr_TAG, "reboot " + this.f2346c + " app failed !!!");
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$h */
    class h implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ C1810e5 f2349a;

        /* renamed from: b */
        final /* synthetic */ String f2350b;

        /* renamed from: c */
        final /* synthetic */ String f2351c;

        /* renamed from: d */
        final /* synthetic */ boolean f2352d;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.s$h$a */
        class a implements ICallBack {
            a() {
            }

            @Override // io.dcloud.common.DHInterface.ICallBack
            public Object onCallBack(int i, Object obj) {
                h hVar = h.this;
                C1892s.this.m2650a(hVar.f2349a, hVar.f2350b, hVar.f2351c, hVar.f2352d);
                return null;
            }
        }

        h(C1810e5 c1810e5, String str, String str2, boolean z) {
            this.f2349a = c1810e5;
            this.f2350b = str;
            this.f2351c = str2;
            this.f2352d = z;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            if (!WebViewFactory.isOther() || WebViewFactory.isOtherInitialised() || WebViewFactory.isIsLoadOtherTimeOut()) {
                C1892s.this.m2650a(this.f2349a, this.f2350b, this.f2351c, this.f2352d);
                return null;
            }
            WebViewFactory.setOtherCallBack(new a());
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$i */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DHFile.deleteFile(StringConst.STREAMAPP_KEY_ROOTPATH + "splash_temp/");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C1892s(ICore iCore) throws IOException {
        super(iCore, Logger.AppMgr_TAG, IMgr.MgrType.AppMgr);
        this.f2317a = null;
        this.f2318b = new ArrayList(1);
        this.f2319c = new ArrayList(1);
        this.f2320d = null;
        this.f2321e = new Class[0];
        this.f2323g = null;
        if (iCore != null) {
            m2648a(iCore.obtainContext());
        }
        m2665c();
        m2662b();
        m2667d();
        m2647a();
        this.f2320d = new C1795c4(this);
    }

    /* renamed from: d */
    private void m2656d(C1810e5 c1810e5) {
        Object objNewInstance = PlatformUtil.newInstance("android.app.ActivityManager$TaskDescription", new Class[]{String.class, Bitmap.class}, new Object[]{c1810e5.obtainAppName(), BitmapFactory.decodeResource(getContext().getResources(), getContext().getApplicationInfo().icon)});
        PlatformUtil.invokeMethod(c1810e5.getActivity(), "setTaskDescription", new Class[]{objNewInstance.getClass()}, objNewInstance);
    }

    /* renamed from: c */
    C1810e5 m2664c(String str) {
        return m2657a((Activity) null, str);
    }

    @Override // io.dcloud.common.DHInterface.AbsMgr
    public void dispose() {
        ArrayList arrayList = this.f2319c;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((C1810e5) obj).m1970g();
            }
        }
        this.f2319c.clear();
        this.f2318b.clear();
        C1795c4 c1795c4 = this.f2320d;
        if (c1795c4 != null) {
            c1795c4.m1812a();
        }
        this.f2320d = null;
        ThreadPool.self().addThreadTask(new i());
    }

    /* renamed from: e */
    void m2668e(C1810e5 c1810e5) {
        this.f2320d.m1816b(c1810e5.f1917o);
        m2663b(c1810e5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0429  */
    @Override // io.dcloud.common.DHInterface.IMgr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object processEvent(IMgr.MgrType mgrType, int i2, Object obj) {
        C1810e5 c1810e5M2664c;
        String strSubstring;
        Intent intentObtainWebAppIntent;
        String str;
        try {
            if (!checkMgrId(mgrType)) {
                return this.mCore.dispatchEvent(mgrType, i2, obj);
            }
            boolean z = true;
            switch (i2) {
                case 0:
                    Object[] objArr = (Object[]) obj;
                    Activity activity = (Activity) objArr[0];
                    String strValueOf = String.valueOf(objArr[1]);
                    String strValueOf2 = String.valueOf(objArr[2]);
                    Log.i("ylyl", " AppMGr START_APP " + strValueOf);
                    Logger.m897e("appMgr", "START_APP" + strValueOf);
                    C1810e5 c1810e5M2657a = m2657a(activity, strValueOf);
                    boolean zIsEmpty = TextUtils.isEmpty(c1810e5M2657a.f1860r0);
                    C1810e5 c1810e5M1815b = this.f2320d.m1815b();
                    C1810e5 c1810e5M1810a = this.f2320d.m1810a(activity, c1810e5M2657a);
                    if (c1810e5M1810a != null && c1810e5M1810a == c1810e5M2657a && !c1810e5M2657a.f1871v) {
                        return c1810e5M2657a;
                    }
                    if (!c1810e5M2657a.m1978q()) {
                        m2661a(activity, strValueOf, strValueOf2, c1810e5M1815b, c1810e5M2657a, c1810e5M1810a, zIsEmpty);
                        if (c1810e5M2657a.m1976o()) {
                            AlertDialog alertDialog = this.f2324h;
                            if (alertDialog != null && alertDialog.isShowing()) {
                                this.f2324h.dismiss();
                            }
                            AlertDialog alertDialogCreate = new AlertDialog.Builder(activity, PdrR.FEATURE_LOSS_STYLE).setTitle("HTML5+ Runtime").setIcon(R.drawable.ic_dialog_info).setMessage(StringUtil.format(activity.getString(C1271R.string.dcloud_common_app_tips1), c1810e5M2657a.obtainConfigProperty(AbsoluteConst.APP_UNIAPP_VERSION), BaseInfo.uniVersionV3)).setPositiveButton(activity.getString(C1271R.string.dcloud_common_view_details), new d(activity)).setNegativeButton(activity.getString(C1271R.string.dcloud_common_ignore), (DialogInterface.OnClickListener) null).create();
                            this.f2324h = alertDialogCreate;
                            alertDialogCreate.setCanceledOnTouchOutside(false);
                            this.f2324h.show();
                        }
                        if (PlatformUtil.checkClass("io.dcloud.feature.weex.WeexFeature") || !BaseInfo.isUniAppAppid(c1810e5M2657a) || !BaseInfo.isWeexUniJs(c1810e5M2657a)) {
                            return c1810e5M2657a;
                        }
                        AlertDialog alertDialog2 = this.f2325i;
                        if (alertDialog2 != null && alertDialog2.isShowing()) {
                            this.f2325i.dismiss();
                        }
                        AlertDialog alertDialogCreate2 = new AlertDialog.Builder(activity, PdrR.FEATURE_LOSS_STYLE).setTitle("HTML5+ Runtime").setIcon(R.drawable.ic_dialog_info).setMessage(activity.getString(C1271R.string.dcloud_common_app_tips2)).setPositiveButton(activity.getString(C1271R.string.dcloud_common_view_details), new e(activity)).setNegativeButton(activity.getString(C1271R.string.dcloud_common_ignore), (DialogInterface.OnClickListener) null).create();
                        this.f2325i = alertDialogCreate2;
                        alertDialogCreate2.setCanceledOnTouchOutside(false);
                        this.f2325i.show();
                        return c1810e5M2657a;
                    }
                    boolean z2 = c1810e5M1810a == null;
                    try {
                        String bundleData = C1370SP.getBundleData(activity, "pdr", AbsoluteConst.TEST_RUN + strValueOf);
                        if (!TextUtils.isEmpty(bundleData)) {
                            if (bundleData.equals("popped")) {
                                C1370SP.removeBundleData(activity, "pdr", AbsoluteConst.TEST_RUN + strValueOf);
                            }
                            z2 = false;
                        }
                        boolean booleanExtra = !c1810e5M2657a.f1871v ? activity.getIntent().getBooleanExtra(IntentConst.IS_START_FIRST_WEB, false) : false;
                        if (c1810e5M2657a.m1975n() || !z2 || booleanExtra || c1810e5M2657a.f1868u != 1) {
                            m2661a(activity, strValueOf, strValueOf2, c1810e5M1815b, c1810e5M2657a, c1810e5M1810a, zIsEmpty);
                            return c1810e5M2657a;
                        }
                        AlertDialog alertDialog3 = this.f2322f;
                        if (alertDialog3 != null && alertDialog3.isShowing()) {
                            this.f2322f.dismiss();
                        }
                        DCloudAlertDialog dCloudAlertDialogInitDialogTheme = DialogUtil.initDialogTheme(activity, true);
                        this.f2322f = dCloudAlertDialogInitDialogTheme;
                        dCloudAlertDialogInitDialogTheme.setCanceledOnTouchOutside(false);
                        String string = activity.getString(C1271R.string.dcloud_common_app_test_tips);
                        CheckBox checkBox = new CheckBox(activity);
                        checkBox.setText(C1271R.string.dcloud_common_app_trust_tips);
                        checkBox.setTextColor(-65536);
                        this.f2322f.setMessage(string);
                        this.f2322f.setView(checkBox, DeviceInfo.getDeivceSuitablePixel(activity, 20), 0, 0, 0);
                        c cVar = new c(activity, strValueOf, c1810e5M1815b, checkBox, strValueOf2, c1810e5M2657a, c1810e5M1810a, zIsEmpty);
                        this.f2322f.setButton(-2, activity.getResources().getString(R.string.cancel), cVar);
                        this.f2322f.setButton(-1, activity.getResources().getString(R.string.ok), cVar);
                        Logger.m897e("yl", "test show ");
                        this.f2322f.show();
                        return c1810e5M2657a;
                    } catch (Throwable th) {
                        th = th;
                        c1810e5M2664c = null;
                        Logger.m904w("AppMgr.processEvent", th);
                        return c1810e5M2664c;
                    }
                case 1:
                    Object[] objArr2 = (Object[]) obj;
                    Object obj2 = objArr2[2];
                    C1810e5 c1810e5M2645a = obj2 instanceof IApp ? (C1810e5) obj2 : m2645a(String.valueOf(obj2), false);
                    boolean zM1814a = (BaseInfo.sRuntimeMode == null && c1810e5M2645a == null && !C1810e5.m1936a((ISysEventListener.SysEventType) objArr2[0])) ? false : this.f2320d.m1814a(c1810e5M2645a, (ISysEventListener.SysEventType) objArr2[0], objArr2[1]);
                    if (zM1814a || c1810e5M2645a == null || !((ISysEventListener.SysEventType) objArr2[0]).equals(ISysEventListener.SysEventType.onKeyUp)) {
                        z = zM1814a;
                    } else {
                        int iIntValue = ((Integer) ((Object[]) objArr2[1])[0]).intValue();
                        if (iIntValue == 4) {
                            processEvent(IMgr.MgrType.WindowMgr, 20, c1810e5M2645a);
                        }
                    }
                    return Boolean.valueOf(z);
                case 2:
                    String strValueOf3 = String.valueOf(obj);
                    if (PdrUtil.isDeviceRootDir(strValueOf3)) {
                        int iIndexOf = strValueOf3.indexOf(BaseInfo.sBaseFsAppsPath);
                        if (iIndexOf >= 0) {
                            String strSubstring2 = strValueOf3.substring(iIndexOf + BaseInfo.sBaseFsAppsPath.length());
                            strSubstring = strSubstring2.substring(0, strSubstring2.indexOf("/"));
                        } else {
                            strSubstring = null;
                        }
                        InputStream encryptionInputStream = TextUtils.isEmpty(strSubstring) ? null : WebResUtil.getEncryptionInputStream(strValueOf3, m2664c(strSubstring));
                        return encryptionInputStream == null ? DHFile.getInputStream(DHFile.createFileHandler(strValueOf3)) : encryptionInputStream;
                    }
                    C1810e5 c1810e5M2664c2 = m2664c(this.f2320d.m1815b().f1917o);
                    if (strValueOf3.startsWith(AbsoluteConst.MINI_SERVER_APP_WWW)) {
                        if (c1810e5M2664c2 != null) {
                            return c1810e5M2664c2.obtainResInStream(strValueOf3);
                        }
                    } else if (strValueOf3.startsWith(AbsoluteConst.MINI_SERVER_APP_DOC)) {
                        return DHFile.getInputStream(DHFile.createFileHandler(c1810e5M2664c2.obtainAppDocPath() + strValueOf3.substring(5)));
                    }
                    return null;
                case 3:
                    String strValueOf4 = String.valueOf(obj);
                    C1810e5 c1810e5M1815b2 = "snc:CID".equals(strValueOf4) ? this.f2320d.m1815b() : m2645a(strValueOf4, true);
                    if (!(c1810e5M1815b2.getActivity() instanceof WebAppActivity)) {
                        m2651a(c1810e5M1815b2, strValueOf4, false);
                        return null;
                    }
                    WebAppActivity webAppActivity = (WebAppActivity) c1810e5M1815b2.getActivity();
                    if (webAppActivity == null || webAppActivity.isFinishing()) {
                        m2651a(c1810e5M1815b2, strValueOf4, false);
                        return null;
                    }
                    if (!PrivacyManager.getInstance().isPrivacyVersionChange(webAppActivity.getContext())) {
                        m2651a(c1810e5M1815b2, strValueOf4, false);
                        return null;
                    }
                    Intent launchIntentForPackage = webAppActivity.getApplication().getPackageManager().getLaunchIntentForPackage(webAppActivity.getApplication().getPackageName());
                    launchIntentForPackage.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
                    webAppActivity.getApplication().startActivity(launchIntentForPackage);
                    Process.killProcess(Process.myPid());
                    return null;
                case 4:
                    Object[] objArr3 = (Object[]) obj;
                    String strValueOf5 = String.valueOf(objArr3[0]);
                    JSONObject jSONObject = (JSONObject) objArr3[1];
                    IWebview iWebview = (IWebview) objArr3[2];
                    String string2 = JSONUtil.getString(jSONObject, "appid");
                    if (Boolean.parseBoolean(JSONUtil.getString(jSONObject, AbsoluteConst.INSTALL_OPTIONS_RECOGNISE)) && !TextUtils.isEmpty(strValueOf5)) {
                        Locale locale = Locale.ENGLISH;
                        if (!strValueOf5.toLowerCase(locale).endsWith(".wgtu") && !strValueOf5.toLowerCase(locale).endsWith(".wgt") && !CheckSignatureUtil.check(strValueOf5)) {
                            return new Object[]{Boolean.TRUE, StringUtil.format(DOMException.JSON_ERROR_INFO, 10, iWebview.getContext().getString(C1271R.string.dcloud_common_app_check_failed))};
                        }
                    }
                    if (PdrUtil.isEmpty(string2)) {
                        string2 = iWebview.obtainFrameView().obtainApp().obtainAppId();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Logger.m894d(Logger.AppMgr_TAG, "install begin _filePath = " + strValueOf5 + ";_mayBeAppid = " + string2);
                    C1810e5 c1810e5M2660a = m2660a(strValueOf5, string2, jSONObject);
                    StringBuilder sb = new StringBuilder("install end useTime=");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    Logger.m894d(Logger.AppMgr_TAG, sb.toString());
                    return new Object[]{Boolean.valueOf(c1810e5M2660a.f1862s.f1957a), c1810e5M2660a.f1862s.f1958b};
                case 5:
                    C1810e5 c1810e5M2664c3 = m2664c(String.valueOf(obj));
                    if (c1810e5M2664c3 != null) {
                        return c1810e5M2664c3.m1983v();
                    }
                    return null;
                case 6:
                    return m2664c(String.valueOf(obj));
                case 7:
                    String str2 = (String) obj;
                    if (this.f2317a == null) {
                        this.f2317a = new C1809e4(this);
                    }
                    this.f2317a.m1925a(str2);
                    Logger.m894d(Logger.AppMgr_TAG, "data=" + str2);
                    return null;
                case 8:
                    String[] strArr = (String[]) obj;
                    return m2659a(strArr[0], strArr[1], strArr[2], Byte.parseByte(strArr[3]));
                case 9:
                    Object[] objArr4 = (Object[]) obj;
                    IApp iApp = (IApp) objArr4[0];
                    IWebviewStateListener iWebviewStateListener = (IWebviewStateListener) objArr4[1];
                    if (objArr4.length <= 2) {
                        return ((C1810e5) iApp).m1953a(iWebviewStateListener);
                    }
                    IDCloudWebviewClientListener iDCloudWebviewClientListener = (IDCloudWebviewClientListener) objArr4[2];
                    if (!PdrUtil.isEmpty(iDCloudWebviewClientListener)) {
                        return ((C1810e5) iApp).m1954a(iWebviewStateListener, iDCloudWebviewClientListener);
                    }
                    return null;
                case 10:
                    C1810e5 c1810e5M2645a2 = obj instanceof String ? m2645a(String.valueOf(obj), false) : obj instanceof C1810e5 ? (C1810e5) obj : obj instanceof Map ? m2645a((String) ((Map) obj).get("appid"), false) : null;
                    if (c1810e5M2645a2 != null) {
                        c1810e5M2645a2.m1982u();
                        return null;
                    }
                    return null;
                case 11:
                    if (this.f2320d.m1815b() != null) {
                        return this.f2320d.m1815b().f1917o;
                    }
                    return null;
                case 12:
                    C1810e5 c1810e5M2645a3 = m2645a((String) obj, false);
                    if (c1810e5M2645a3 == null) {
                        return (byte) 1;
                    }
                    byte b2 = c1810e5M2645a3.f1868u;
                    if (b2 != 3) {
                        return Byte.valueOf(b2);
                    }
                    byte b3 = c1810e5M2645a3.m1977p() ? c1810e5M2645a3.f1868u : (byte) 2;
                    c1810e5M2645a3.f1868u = b3;
                    return Byte.valueOf(b3);
                case 13:
                    C1810e5 c1810e5 = (C1810e5) obj;
                    return c1810e5 != null ? Boolean.valueOf(c1810e5.m1979r()) : AbsoluteConst.FALSE;
                case 14:
                    String strValueOf6 = String.valueOf(obj);
                    if (strValueOf6.endsWith("/")) {
                        strValueOf6 = strValueOf6.substring(0, strValueOf6.length() - 1);
                    }
                    String strSubstring3 = strValueOf6.substring(strValueOf6.lastIndexOf("/") + 1);
                    c1810e5M2664c = m2655b(strSubstring3) ? m2664c(strSubstring3) : m2654b(strValueOf6, strSubstring3);
                    if (!c1810e5M2664c.f1862s.f1957a) {
                        try {
                            m2666c(c1810e5M2664c);
                            return c1810e5M2664c;
                        } catch (Throwable th2) {
                            th = th2;
                            Logger.m904w("AppMgr.processEvent", th);
                            return c1810e5M2664c;
                        }
                    }
                    return null;
                case 15:
                case 17:
                case 18:
                case 22:
                case 23:
                case 25:
                case 26:
                default:
                    return null;
                case 16:
                    Object[] objArr5 = (Object[]) obj;
                    ((C1810e5) ((IApp) objArr5[0])).m1958a((String) objArr5[1], 1);
                    return null;
                case 19:
                    return this.f2320d.m1817c();
                case 20:
                case 21:
                    if (obj instanceof String) {
                        str = (String) obj;
                        intentObtainWebAppIntent = null;
                    } else {
                        Object[] objArr6 = (Object[]) obj;
                        intentObtainWebAppIntent = (Intent) objArr6[1];
                        str = (String) objArr6[2];
                    }
                    C1810e5 c1810e5M1811a = this.f2320d.m1811a(str);
                    Boolean bool = Boolean.TRUE;
                    if (c1810e5M1811a == null) {
                        return Boolean.FALSE;
                    }
                    C1810e5 c1810e5M1815b3 = this.f2320d.m1815b();
                    if (c1810e5M1815b3 != c1810e5M1811a) {
                        if (c1810e5M1815b3 != null) {
                            c1810e5M1815b3.m1984w();
                        }
                        if (intentObtainWebAppIntent != null) {
                            c1810e5M1811a.setWebAppIntent(intentObtainWebAppIntent);
                        } else {
                            intentObtainWebAppIntent = c1810e5M1811a.obtainWebAppIntent();
                        }
                        if (21 == i2) {
                            intentObtainWebAppIntent.putExtra(IntentConst.IS_WEBAPP_REPLY, true);
                        }
                        c1810e5M1811a.getActivity().setIntent(intentObtainWebAppIntent);
                        Logger.m894d(Logger.AppMgr_TAG, str + " will unactive change to active STREAM_START_APP");
                        if (c1810e5M1811a.f1868u == 2) {
                            c1810e5M1811a.m1966c();
                        }
                    }
                    return bool;
                case 24:
                    return f2316j;
                case 27:
                    C1810e5 c1810e5M1815b4 = this.f2320d.m1815b();
                    if (c1810e5M1815b4 != null) {
                        m2651a(c1810e5M1815b4, (String) null, true);
                        return null;
                    }
                    Logger.m897e(Logger.AppMgr_TAG, "not app!!!");
                    return null;
                case 28:
                    return this.f2320d.m1815b() != null ? this.f2320d.m1815b() : m2645a((String) obj, false);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.s$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f2327a;

        b(Context context) {
            this.f2327a = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String str;
            if (BaseInfo.SyncDebug) {
                str = (PlatformUtil.getResInputStream("uni-jsframework-dev.js") == null || SDK.isUniMPSDK()) ? "uni-jsframework.js" : "uni-jsframework-dev.js";
            }
            try {
                BaseInfo.setUniVersionV3(new JSONObject(new BufferedReader(new InputStreamReader(this.f2327a.getAssets().open(str))).readLine().substring(2)).optString("version"), this.f2327a);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    void m2662b() {
        C1824g5 c1824g5;
        HashMap<String, BaseInfo.BaseAppInfo> map = BaseInfo.mBaseAppInfoSet;
        if (map == null || map.isEmpty()) {
            return;
        }
        Set<String> setKeySet = BaseInfo.mBaseAppInfoSet.keySet();
        int size = setKeySet.size();
        String[] strArr = new String[size];
        setKeySet.toArray(strArr);
        for (int i2 = 0; i2 < size; i2++) {
            String str = strArr[i2];
            BaseInfo.BaseAppInfo baseAppInfo = BaseInfo.mBaseAppInfoSet.get(str);
            if (!BaseInfo.mUnInstalledAppInfoSet.containsKey(str) && !m2655b(str)) {
                C1810e5 c1810e5M2654b = m2654b(BaseInfo.sBaseResAppsPath + str, str);
                if (c1810e5M2654b != null && (c1824g5 = c1810e5M2654b.f1862s) != null) {
                    if (c1824g5.f1957a) {
                        Logger.m897e("AppMgr", str + "  app error," + c1810e5M2654b.f1862s);
                    } else {
                        c1810e5M2654b.f1865t = baseAppInfo;
                        m2666c(c1810e5M2654b);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    void m2666c(C1810e5 c1810e5) {
        this.f2318b.add(c1810e5.obtainAppId());
        this.f2319c.add(c1810e5);
    }

    /* renamed from: a */
    private void m2647a() {
        if (PdrUtil.isEmpty(f2316j)) {
            DataUtil.datToJsString(BaseInfo.sUniNViewServiceJsPath, new a());
        }
    }

    /* renamed from: c */
    void m2665c() {
        C1824g5 c1824g5;
        HashMap<String, BaseInfo.BaseAppInfo> map = BaseInfo.mInstalledAppInfoSet;
        if (map == null || map.isEmpty()) {
            return;
        }
        Set<String> setKeySet = BaseInfo.mInstalledAppInfoSet.keySet();
        int size = setKeySet.size();
        String[] strArr = new String[size];
        setKeySet.toArray(strArr);
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            String str = strArr[i2];
            if (!BaseInfo.mUnInstalledAppInfoSet.containsKey(str) && !m2655b(str)) {
                C1810e5 c1810e5M2654b = m2654b(BaseInfo.sCacheFsAppsPath + str, str);
                if (c1810e5M2654b != null && (c1824g5 = c1810e5M2654b.f1862s) != null && !c1824g5.f1957a) {
                    c1810e5M2654b.deleteAppTemp();
                    if (SDK.isUniMPSDK()) {
                        c1810e5M2654b.f1844j0 = true;
                    } else {
                        c1810e5M2654b.f1844j0 = false;
                    }
                    m2666c(c1810e5M2654b);
                } else {
                    BaseInfo.mInstalledAppInfoSet.get(str).clearBundleData();
                    BaseInfo.mInstalledAppInfoSet.remove(str);
                    z = true;
                }
            }
        }
        if (z) {
            BaseInfo.saveInstalledAppInfo(getContext());
        }
    }

    /* renamed from: a */
    private void m2648a(Context context) {
        if (TextUtils.isEmpty(BaseInfo.uniVersionV3)) {
            ThreadPool.self().addThreadTask(new b(context), true);
        }
    }

    /* renamed from: d */
    void m2667d() throws IOException {
        File file = new File(BaseInfo.sURDFilePath);
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            DHFile.copyAssetsFile("data/dcloud_url.json", file.getAbsolutePath());
        }
        if (file.exists()) {
            try {
                this.f2323g = new JSONObject(new String(DHFile.readAll(file)));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m2651a(C1810e5 c1810e5, String str, boolean z) {
        if (c1810e5 != null) {
            String strObtainConfigProperty = c1810e5.obtainConfigProperty(IApp.ConfigProperty.CONFIG_UNIAPP_CONTROL);
            f fVar = new f(c1810e5);
            if (!TextUtils.isEmpty(strObtainConfigProperty) && strObtainConfigProperty.equals(AbsoluteConst.UNI_V3)) {
                if (c1810e5.getActivity() != null) {
                    BaseInfo.isFirstRun = false;
                    c1810e5.showSplash();
                    AppRuntime.restartWeex(c1810e5.getActivity().getApplication(), new g(c1810e5, z, str, fVar), c1810e5.f1917o);
                    return;
                }
                return;
            }
            if (!c1810e5.m1961a(z)) {
                Logger.m897e(Logger.AppMgr_TAG, "reboot " + str + " app failed !!!");
                return;
            }
            fVar.onCallBack(0, null);
            return;
        }
        Logger.m897e(Logger.AppMgr_TAG, "not found " + str + " app!!!");
    }

    /* renamed from: b */
    void m2663b(C1810e5 c1810e5) {
        this.f2318b.remove(c1810e5.f1917o);
        this.f2319c.remove(c1810e5);
    }

    /* renamed from: b */
    private boolean m2655b(String str) {
        return this.f2318b.contains(str);
    }

    /* renamed from: b */
    private C1810e5 m2654b(String str, String str2) {
        return m2658a(str, str2);
    }

    /* renamed from: a */
    private void m2649a(C1810e5 c1810e5) {
        if (SDK.isUniMPSDK() && SDK.isEnableBackground) {
            m2656d(c1810e5);
        }
    }

    /* renamed from: a */
    public void m2661a(Activity activity, String str, String str2, C1810e5 c1810e5, C1810e5 c1810e52, C1810e5 c1810e53, boolean z) {
        Log.i("ylyl", "startOneApp " + str);
        BaseInfo.sLastRunApp = str;
        BaseInfo.CmtInfo cmitInfo = BaseInfo.getCmitInfo(str);
        if (cmitInfo.needUpdate) {
            cmitInfo.templateVersion = c1810e52.f1776D;
            cmitInfo.rptCrs = c1810e52.f1798M;
            cmitInfo.rptJse = c1810e52.f1800N;
            cmitInfo.plusLauncher = BaseInfo.getLaunchType(c1810e52.obtainWebAppIntent());
            cmitInfo.sfd = DataInterface.getStreamappFrom(c1810e52.obtainWebAppIntent());
            cmitInfo.needUpdate = false;
        }
        if (!AbstractC1802d4.m1869c()) {
            if (c1810e52.f1868u == 4) {
                ErrorDialogUtil.checkAppKeyErrorTips(activity);
                return;
            }
        } else if (!PdrUtil.checkIntl()) {
            AbstractC1886r.m2617a(activity, c1810e52);
            if (c1810e52.f1868u == 4) {
                return;
            }
        }
        if (c1810e52.f1868u == 3) {
            c1810e52.f1868u = c1810e52.m1977p() ? c1810e52.f1868u : (byte) 2;
        }
        if (c1810e5 != null && c1810e5 != c1810e52 && c1810e5 != c1810e53) {
            c1810e5.m1984w();
        }
        byte b2 = c1810e52.f1868u;
        if (b2 == 1 || ((z && !c1810e52.f1874w) || ((c1810e52.f1877x && c1810e52.f1871v) || !z))) {
            Logger.m894d(Logger.AppMgr_TAG, str + " will unrunning change to active");
            c1810e52.mo1956a(activity);
            processEvent(IMgr.MgrType.WindowMgr, 4, new Object[]{c1810e52, str});
            c1810e52.m1957a(new h(c1810e52, str, str2, z));
        } else if (b2 == 2) {
            Logger.m894d(Logger.AppMgr_TAG, str + " will unactive change to active");
            c1810e52.m1966c();
        } else {
            Logger.m894d(Logger.AppMgr_TAG, str + " is active");
        }
        if (SDK.isUniMPSDK()) {
            m2649a(c1810e52);
        }
        if (c1810e53 == null || c1810e53 == c1810e52) {
            return;
        }
        c1810e53.m1982u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2650a(C1810e5 c1810e5, String str, String str2, boolean z) {
        if (this.f2320d == null) {
            return;
        }
        boolean zM1969f = z ? c1810e5.m1969f(str2) : c1810e5.m1971g(str2);
        if (!c1810e5.f1874w && c1810e5.f1871v) {
            c1810e5.m1969f(str2);
        }
        if (zM1969f) {
            this.f2320d.m1813a(str, c1810e5);
            return;
        }
        Logger.m897e(Logger.AppMgr_TAG, str + " run failed!!!");
    }

    /* renamed from: a */
    C1810e5 m2657a(Activity activity, String str) {
        return m2644a(activity, str, true);
    }

    /* renamed from: a */
    private C1810e5 m2645a(String str, boolean z) {
        return m2644a((Activity) null, str, z);
    }

    /* renamed from: a */
    private C1810e5 m2644a(Activity activity, String str, boolean z) {
        int iIndexOf;
        C1810e5 c1810e5 = (!this.f2318b.contains(str) || (iIndexOf = this.f2318b.indexOf(str)) < 0) ? null : (C1810e5) this.f2319c.get(iIndexOf);
        if (c1810e5 != null || !z) {
            if (c1810e5 != null && activity != null) {
                if (c1810e5.f1903a == null) {
                    c1810e5.f1903a = activity;
                }
                if (c1810e5.f1903a.getIntent() != null) {
                    if (c1810e5.manifestBeParsed()) {
                        c1810e5.setWebAppIntent(c1810e5.f1903a.getIntent());
                    }
                } else {
                    c1810e5.f1903a.setIntent(c1810e5.obtainWebAppIntent());
                }
                if (!c1810e5.f1871v) {
                    c1810e5.m1965b(str, null);
                }
            }
            return c1810e5;
        }
        C1810e5 c1810e52 = new C1810e5(this, str, (byte) 0);
        c1810e52.setAppDataPath(BaseInfo.sCacheFsAppsPath + str + DeviceInfo.sSeparatorChar + BaseInfo.REAL_PRIVATE_WWW_DIR);
        if (c1810e52.f1903a == null) {
            c1810e52.f1903a = activity;
        }
        if (activity != null) {
            c1810e52.setWebAppIntent(activity.getIntent());
        }
        c1810e52.m1965b(str, null);
        if (c1810e52.f1862s.f1957a) {
            c1810e52.f1917o = str;
        }
        m2666c(c1810e52);
        return c1810e52;
    }

    /* renamed from: a */
    C1810e5 m2659a(String str, String str2, String str3, byte b2) {
        C1810e5 c1810e5M2645a = m2645a(str, false);
        if (c1810e5M2645a == null) {
            c1810e5M2645a = new C1810e5(this, str, b2);
            c1810e5M2645a.f1868u = (byte) 3;
            c1810e5M2645a.f1917o = str;
            if (!PdrUtil.isEmpty(str2)) {
                c1810e5M2645a.setAppDataPath(str2);
            }
            c1810e5M2645a.f1848l0 = str3;
            m2666c(c1810e5M2645a);
            this.f2320d.m1813a(str, c1810e5M2645a);
        }
        return c1810e5M2645a;
    }

    /* renamed from: a */
    C1810e5 m2658a(String str, String str2) {
        return m2660a(str, str2, (JSONObject) null);
    }

    /* renamed from: a */
    C1810e5 m2660a(String str, String str2, JSONObject jSONObject) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Exception e2;
        C1810e5 c1810e5;
        PackageInfo apkInfo;
        Class<?> cls;
        C1810e5 c1810e5M2645a = m2645a(str2, false);
        if (c1810e5M2645a != null) {
            try {
                c1810e5M2645a.f1862s.m2038a();
            } catch (Exception e3) {
                e2 = e3;
                c1810e5 = c1810e5M2645a;
                e2.printStackTrace();
                Logger.m897e(Logger.AppMgr_TAG, "installWebApp " + str + " is Illegal path");
                return c1810e5;
            }
        }
        if (!DHFile.isExist(str) && !PdrUtil.isDeviceRootDir(str)) {
            boolean zContains = str.substring(str.lastIndexOf(47)).contains(".wgt");
            resInputStream = zContains ? PlatformUtil.getResInputStream(str) : null;
            if (c1810e5M2645a == null) {
                c1810e5M2645a = new C1810e5(this, str2, (byte) 1);
            }
            if (!zContains && resInputStream == null) {
                c1810e5M2645a.setAppDataPath(str + DeviceInfo.sSeparatorChar + BaseInfo.REAL_PRIVATE_WWW_DIR);
                c1810e5M2645a.m1965b(str2, jSONObject);
            } else {
                c1810e5M2645a.m1963b(resInputStream);
            }
        } else {
            boolean zIsFile = new File(str).isFile();
            if (zIsFile) {
                if (zIsFile && str.toLowerCase(Locale.ENGLISH).endsWith(".wgtu")) {
                    if (c1810e5M2645a == null) {
                        c1810e5M2645a = new C1810e5(this, str2, (byte) 0);
                    }
                    c1810e5M2645a.m1960a(str, jSONObject);
                    C1824g5 c1824g5 = c1810e5M2645a.f1862s;
                    c1824g5.f1959c = false;
                    c1824g5.f1960d = false;
                } else if (zIsFile && str.toLowerCase(Locale.ENGLISH).endsWith(".wgt")) {
                    boolean z = c1810e5M2645a == null;
                    c1810e5M2645a.f1862s.f1960d = true;
                    if (z) {
                        c1810e5 = new C1810e5(this, str2, (byte) 0);
                        try {
                            c1810e5.f1917o = str2;
                            c1810e5.setAppDataPath(BaseInfo.sCacheFsAppsPath + str2 + DeviceInfo.sSeparatorChar + BaseInfo.REAL_PRIVATE_WWW_DIR);
                            c1810e5M2645a = c1810e5;
                        } catch (Exception e4) {
                            e2 = e4;
                            e2.printStackTrace();
                            Logger.m897e(Logger.AppMgr_TAG, "installWebApp " + str + " is Illegal path");
                            return c1810e5;
                        }
                    }
                    boolean zM1967c = c1810e5M2645a.m1967c(str, jSONObject);
                    c1810e5M2645a.f1862s.f1960d = false;
                    if (zM1967c && z) {
                        m2666c(c1810e5M2645a);
                    }
                } else if (zIsFile && str.toLowerCase(Locale.ENGLISH).endsWith(StringConst.POINT_APP_EN)) {
                    try {
                        apkInfo = PlatformUtil.parseApkInfo(getContext(), str);
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        c1810e5M2645a.f1862s.f1958b = StringUtil.format(DOMException.JSON_ERROR_INFO, 10, e5.getMessage());
                        apkInfo = null;
                    }
                    try {
                        cls = Class.forName("io.dcloud.feature.pack.FileUtils");
                    } catch (Exception unused) {
                        cls = null;
                    }
                    if (apkInfo != null && cls != null) {
                        c1810e5M2645a.f1862s.f1957a = false;
                        String str3 = apkInfo.versionName;
                        String str4 = apkInfo.packageName;
                        String string = getContext().getPackageManager().getApplicationLabel(apkInfo.applicationInfo).toString();
                        if (string == null) {
                            string = "";
                        }
                        c1810e5M2645a.f1862s.f1958b = StringUtil.format("{pname:'%s',version:'%s',name:'%s'}", str4, str3, string);
                        try {
                            cls.getDeclaredMethod("addFileToSystem", Context.class, String.class, String.class).invoke(null, getContext(), getContext().getPackageName() + ".dc.fileprovider", str);
                        } catch (Exception unused2) {
                        }
                    } else {
                        c1810e5M2645a.f1862s.f1957a = true;
                    }
                } else {
                    C1824g5 c1824g52 = c1810e5M2645a.f1862s;
                    c1824g52.f1957a = true;
                    c1824g52.f1958b = StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(DOMException.CODE_RUNTIME_WGT_OR_WGTU_ERROR_MALFORMED), DOMException.MSG_RUNTIME_WGT_OR_WGTU_ERROR_MALFORMED);
                }
            } else {
                if (c1810e5M2645a != null) {
                    c1810e5M2645a.m1962b((byte) 0);
                } else {
                    c1810e5M2645a = new C1810e5(this, str2, (byte) 0);
                }
                c1810e5M2645a.setAppDataPath(str + DeviceInfo.sSeparatorChar + BaseInfo.REAL_PRIVATE_WWW_DIR);
                c1810e5M2645a.m1965b(str2, jSONObject);
            }
        }
        IOUtil.close(resInputStream);
        return c1810e5M2645a;
    }
}
