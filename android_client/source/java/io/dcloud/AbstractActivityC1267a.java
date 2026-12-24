package io.dcloud;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import com.hjq.permissions.Permission;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.application.DCLoudApplicationImpl;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.ICallBack;
import io.dcloud.common.DHInterface.ICore;
import io.dcloud.common.DHInterface.IKeyHandler;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IOnCreateSplashView;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebViewFactory;
import io.dcloud.common.DHInterface.IWebViewInstallListener;
import io.dcloud.common.adapter.p028ui.webview.WebViewFactory;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.MessageHandler;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.adapter.util.UEH;
import io.dcloud.common.constant.IntentConst;
import io.dcloud.common.core.permission.PermissionControler;
import io.dcloud.common.p032ui.Info.AndroidPrivacyResponse;
import io.dcloud.common.p032ui.PrivacyManager;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.DensityUtils;
import io.dcloud.common.util.DisplayManagerChangeListener;
import io.dcloud.common.util.ErrorDialogUtil;
import io.dcloud.common.util.ImageLoaderUtil;
import io.dcloud.common.util.NativeCrashManager;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.TestUtil;
import io.dcloud.common.util.net.http.CookieManager;
import io.dcloud.feature.internal.sdk.SDK;
import io.dcloud.p038p.AbstractC1832i;
import io.dcloud.p038p.AbstractC1850l;
import io.dcloud.p038p.C1822g3;
import io.dcloud.p038p.C1896s3;
import io.dcloud.p038p.C1902t3;
import io.dcloud.p038p.DialogC1823g4;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.a */
/* loaded from: classes.dex */
abstract class AbstractActivityC1267a extends AbstractActivityC1270b implements IOnCreateSplashView, IKeyHandler {

    /* renamed from: g */
    private String f455g;

    /* renamed from: h */
    private String f456h;

    /* renamed from: i */
    AlertDialog f457i;

    /* renamed from: m */
    private DisplayManagerChangeListener f461m;

    /* renamed from: n */
    Runnable f462n;

    /* renamed from: d */
    String f452d = null;

    /* renamed from: e */
    String f453e = "Main_App";

    /* renamed from: f */
    EntryProxy f454f = null;

    /* renamed from: j */
    int f458j = 20;

    /* renamed from: k */
    private int f459k = 9101;

    /* renamed from: l */
    private int f460l = 9102;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle f463a;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.a$a$a, reason: collision with other inner class name */
        class RunnableC2699a implements Runnable {
            RunnableC2699a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                AbstractActivityC1267a.this.onRuntimeCreate(aVar.f463a);
            }
        }

        a(Bundle bundle) {
            this.f463a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() throws ClassNotFoundException {
            DeviceInfo.initPath(AbstractActivityC1267a.this.that);
            ImageLoaderUtil.initImageLoader(AbstractActivityC1267a.this.that);
            ImageLoaderUtil.initImageLoaderL(AbstractActivityC1267a.this.that);
            AbstractC1850l.m2366a(AbstractActivityC1267a.this, null, "ba_pull", null);
            AbstractActivityC1267a abstractActivityC1267a = AbstractActivityC1267a.this;
            abstractActivityC1267a.m862a(abstractActivityC1267a.getIntent());
            AbstractActivityC1267a.this.f452d = "Main_Path_" + AbstractActivityC1267a.this.f453e;
            AbstractC1832i.m2172a("Main_App");
            Logger.m894d(AbstractActivityC1267a.this.f452d, "onCreate appid=" + AbstractActivityC1267a.this.f453e);
            AbstractActivityC1267a.this.m868a(new RunnableC2699a());
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$b */
    class b implements ICallBack {

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.a$b$a */
        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Process.killProcess(Process.myPid());
            }
        }

        b() {
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            DialogC1823g4 dialogC1823g4 = new DialogC1823g4(AbstractActivityC1267a.this.that);
            dialogC1823g4.m2036b(AbstractActivityC1267a.this.getContext().getString(C1271R.string.dcloud_common_tips));
            dialogC1823g4.m2033a(AbstractActivityC1267a.this.getContext().getString(C1271R.string.dcloud_ua_version_verify_fail_tips));
            dialogC1823g4.m2037b(AbstractActivityC1267a.this.that.getString(R.string.ok), new a());
            dialogC1823g4.show();
            dialogC1823g4.m2035b((int) (AbstractActivityC1267a.this.getResources().getDisplayMetrics().widthPixels * 0.9d));
            dialogC1823g4.m2032a(17);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$c */
    class c implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ ICallBack f468a;

        /* renamed from: b */
        final /* synthetic */ ICallBack f469b;

        /* renamed from: c */
        final /* synthetic */ Runnable f470c;

        c(ICallBack iCallBack, ICallBack iCallBack2, Runnable runnable) {
            this.f468a = iCallBack;
            this.f469b = iCallBack2;
            this.f470c = runnable;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            int iIntValue = ((Integer) this.f468a.onCallBack(i, obj)).intValue();
            if (iIntValue == 1) {
                this.f469b.onCallBack(i, null);
                return Boolean.FALSE;
            }
            if (iIntValue == 2) {
                Runnable runnable = this.f470c;
                if (runnable != null) {
                    runnable.run();
                }
                return Boolean.FALSE;
            }
            if (iIntValue != 3) {
                return Boolean.FALSE;
            }
            Runnable runnable2 = this.f470c;
            if (runnable2 != null) {
                runnable2.run();
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$d */
    class d implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ ICallBack f472a;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.a$d$a */
        class a implements ICallBack {

            /* renamed from: a */
            final /* synthetic */ TextView[] f474a;

            a(TextView[] textViewArr) {
                this.f474a = textViewArr;
            }

            @Override // io.dcloud.common.DHInterface.ICallBack
            public Object onCallBack(int i, Object obj) {
                if (obj == null) {
                    return null;
                }
                this.f474a[0] = (TextView) obj;
                return null;
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.a$d$b */
        class b implements ICallBack {

            /* renamed from: a */
            final /* synthetic */ Dialog f476a;

            b(Dialog dialog) {
                this.f476a = dialog;
            }

            @Override // io.dcloud.common.DHInterface.ICallBack
            public Object onCallBack(int i, Object obj) {
                this.f476a.dismiss();
                return d.this.f472a.onCallBack(i, obj);
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.a$d$c */
        class c implements IWebViewInstallListener {

            /* renamed from: a */
            final /* synthetic */ TextView[] f478a;

            /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
            /* renamed from: io.dcloud.a$d$c$a */
            class a implements Runnable {

                /* renamed from: a */
                final /* synthetic */ int f480a;

                a(int i) {
                    this.f480a = i;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c cVar = c.this;
                    cVar.f478a[0].setText(String.format(AbstractActivityC1267a.this.getContext().getString(C1271R.string.dcloud_x5_download_progress), Integer.valueOf(this.f480a)));
                }
            }

            c(TextView[] textViewArr) {
                this.f478a = textViewArr;
            }

            @Override // io.dcloud.common.DHInterface.IWebViewInstallListener
            public void onDownloadFinish(int i) {
            }

            @Override // io.dcloud.common.DHInterface.IWebViewInstallListener
            public void onDownloadProgress(int i) {
                if (this.f478a[0] != null) {
                    new Handler(Looper.getMainLooper()).post(new a(i));
                }
            }

            @Override // io.dcloud.common.DHInterface.IWebViewInstallListener
            public void onInstallFinish(int i) {
            }
        }

        d(ICallBack iCallBack) {
            this.f472a = iCallBack;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            TextView[] textViewArr = {null};
            AbstractActivityC1267a abstractActivityC1267a = AbstractActivityC1267a.this;
            Dialog dialogM860a = abstractActivityC1267a.m860a(abstractActivityC1267a, new a(textViewArr));
            dialogM860a.show();
            WebViewFactory.setOtherCallBack(new b(dialogM860a));
            WebViewFactory.setWebViewInstallListener(new c(textViewArr));
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$e */
    class e implements ICallBack {

        /* renamed from: a */
        final /* synthetic */ ICallBack f482a;

        /* renamed from: b */
        final /* synthetic */ boolean f483b;

        /* renamed from: c */
        final /* synthetic */ ICallBack f484c;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.a$e$a */
        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppRuntime.initX5(AbstractActivityC1267a.this.getApplication(), true, null);
                e.this.f482a.onCallBack(1, null);
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.a$e$b */
        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.this.f484c.onCallBack(-1, null);
            }
        }

        e(ICallBack iCallBack, boolean z, ICallBack iCallBack2) {
            this.f482a = iCallBack;
            this.f483b = z;
            this.f484c = iCallBack2;
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            if (i == 0) {
                this.f482a.onCallBack(0, null);
            } else if (i == 1) {
                if (this.f483b) {
                    DialogC1823g4 dialogC1823g4 = new DialogC1823g4(AbstractActivityC1267a.this.that);
                    dialogC1823g4.m2036b(AbstractActivityC1267a.this.getContext().getString(C1271R.string.dcloud_common_tips));
                    dialogC1823g4.m2033a(AbstractActivityC1267a.this.getContext().getString(C1271R.string.dcloud_x5_download_without_wifi));
                    dialogC1823g4.m2037b(AbstractActivityC1267a.this.that.getString(C1271R.string.dcloud_common_allow), new a());
                    dialogC1823g4.m2034a(AbstractActivityC1267a.this.that.getString(C1271R.string.dcloud_common_no_allow), new b());
                    dialogC1823g4.show();
                } else {
                    this.f484c.onCallBack(-1, null);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$f */
    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Process.killProcess(Process.myPid());
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$h */
    class h implements C1822g3.b {
        h() {
        }

        @Override // io.dcloud.p038p.C1822g3.b
        /* renamed from: a */
        public void mo882a(String str, boolean z) {
            DeviceInfo.oaids = str;
            C1370SP.setBundleData(AbstractActivityC1267a.this.getContext(), BaseInfo.PDR, "android_ten_ids", str);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$j */
    class j extends PermissionUtil.Request {
        j() {
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            if (str.equals(Permission.READ_PHONE_STATE) && AbstractActivityC1267a.this.f455g != null && AbstractActivityC1267a.this.f455g.equalsIgnoreCase("ALWAYS")) {
                int i = PdrR.getInt(AbstractActivityC1267a.this, "string", "dcloud_permission_read_phone_state_message");
                AlertDialog alertDialog = AbstractActivityC1267a.this.f457i;
                if (alertDialog == null || !alertDialog.isShowing()) {
                    AbstractActivityC1267a.this.m869a(str, i);
                    return;
                }
                return;
            }
            if (str.equals(PermissionUtil.PMS_STORAGE)) {
                if (AbstractActivityC1267a.this.f456h != null && AbstractActivityC1267a.this.f456h.equals("once")) {
                    AbstractActivityC1267a.this.checkAndRequestPhoneState();
                    new Handler().postDelayed(AbstractActivityC1267a.this.f462n, r0.f458j);
                    return;
                }
                int i2 = PdrR.getInt(AbstractActivityC1267a.this, "string", "dcloud_permission_write_external_storage_message");
                AlertDialog alertDialog2 = AbstractActivityC1267a.this.f457i;
                if (alertDialog2 == null || !alertDialog2.isShowing()) {
                    AbstractActivityC1267a.this.m869a(PermissionUtil.convert2SystemPermission(str), i2);
                }
            }
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            if (str.equals(PermissionUtil.PMS_STORAGE)) {
                DeviceInfo.initPath(AbstractActivityC1267a.this.that);
                AbstractActivityC1267a.this.checkAndRequestPhoneState();
                new Handler().postDelayed(AbstractActivityC1267a.this.f462n, r0.f458j);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$k */
    class k implements DialogInterface.OnClickListener {
        k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AbstractActivityC1267a.this.finish();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$l */
    class l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ String f494a;

        l(String str) {
            this.f494a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(AbstractActivityC1267a.this, PermissionUtil.convert2SystemPermission(this.f494a))) {
                AbstractActivityC1267a.this.m870a(new String[]{this.f494a});
                return;
            }
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", AbstractActivityC1267a.this.getPackageName(), null));
                int i2 = AbstractActivityC1267a.this.f459k;
                if (!this.f494a.equalsIgnoreCase(Permission.READ_PHONE_STATE)) {
                    i2 = AbstractActivityC1267a.this.f460l;
                }
                AbstractActivityC1267a.this.startActivityForResult(intent, i2);
            } catch (Exception unused) {
                AbstractActivityC1267a.this.finish();
                Process.killProcess(Process.myPid());
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$m */
    class m implements ICallBack {
        m() {
        }

        @Override // io.dcloud.common.DHInterface.ICallBack
        public Object onCallBack(int i, Object obj) {
            String str = BaseInfo.minUserAgentVersion;
            if (PdrUtil.isEmpty(str)) {
                str = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT;
            }
            WebViewFactory.resetSysWebViewState();
            WebViewFactory.resetUA();
            int i2 = WebViewFactory.verifyVersion(WebViewFactory.getWebViewUserAgentVersion(AbstractActivityC1267a.this.getContext()), str) ? 2 : 1;
            if (i == 1 && obj != null && WebViewFactory.verifyVersion(WebViewFactory.getWebViewUserAgentVersion(AbstractActivityC1267a.this.getApplication(), ((IWebViewFactory) obj).getDefWebViewUA(AbstractActivityC1267a.this.getApplication())), str)) {
                i2 = 3;
            }
            return Integer.valueOf(i2);
        }
    }

    AbstractActivityC1267a() {
    }

    /* renamed from: h */
    private void m875h() {
        String metaValue = AndroidResources.getMetaValue("DClOUD_SECURITY_POLICY");
        if (TextUtils.isEmpty(metaValue) || !metaValue.equals("safe")) {
            BaseInfo.isDefense = false;
        } else {
            BaseInfo.isDefense = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m876i() {
        if ((!SDK.isUniMPSDK() || TextUtils.isEmpty(SDK.customOAID)) && PdrUtil.isSupportOaid() && !AppRuntime.hasPrivacyForNotShown(this)) {
            if (PdrUtil.isEmpty(DeviceInfo.oaids) || DeviceInfo.oaids.equals(Operators.f340OR)) {
                DeviceInfo.oaids = C1370SP.getBundleData(getContext(), BaseInfo.PDR, "android_ten_ids");
                new C1822g3(new h()).m2028b(this);
            }
        }
    }

    /* renamed from: j */
    private void m877j() {
        C1896s3.m2689a().m2692a(new C1902t3().getPdrModuleMap());
    }

    public void checkAndRequestPhoneState() {
        String str = this.f455g;
        if (str != null) {
            if (!str.equalsIgnoreCase("once")) {
                if (this.f455g.equalsIgnoreCase("always")) {
                    m870a(new String[]{Permission.READ_PHONE_STATE});
                }
            } else {
                if (C1370SP.getBundleData(getContext(), "dcloud_phone_read_state", "isshow").equals("1")) {
                    return;
                }
                C1370SP.setBundleData(getContext(), "dcloud_phone_read_state", "isshow", "1");
                m870a(new String[]{Permission.READ_PHONE_STATE});
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void checkAndRequestStoragePermission() {
        String[] strArr;
        if (SDK.isUniMPSDK()) {
            new Handler().postDelayed(this.f462n, this.f458j);
            return;
        }
        String str = this.f456h;
        if (str == null) {
            strArr = new String[]{Permission.WRITE_EXTERNAL_STORAGE};
        } else if (str.equalsIgnoreCase("once")) {
            if (C1370SP.getBundleData(getContext(), "dcloud_phone_read_state", "isStorageRequest").equals("1")) {
                strArr = null;
            } else {
                strArr = new String[]{Permission.WRITE_EXTERNAL_STORAGE};
                C1370SP.setBundleData(getContext(), "dcloud_phone_read_state", "isStorageRequest", "1");
            }
        } else if (this.f456h.equalsIgnoreCase("always")) {
            strArr = new String[]{Permission.WRITE_EXTERNAL_STORAGE};
        }
        if (strArr != null) {
            m870a(strArr);
        } else {
            checkAndRequestPhoneState();
            new Handler().postDelayed(this.f462n, this.f458j);
        }
    }

    protected void displayBriefMemory() {
        ((ActivityManager) getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        Configuration configuration = resources.getConfiguration();
        try {
            if (!"none".equals(BaseInfo.sFontScale)) {
                float f2 = configuration.fontScale;
                float f3 = BaseInfo.sFontScaleFloat;
                if (f2 != f3) {
                    configuration.fontScale = f3;
                }
            } else if (configuration.fontScale != 1.0f) {
                configuration.fontScale = 1.0f;
                return resources;
            }
        } catch (Exception unused) {
        }
        return resources;
    }

    protected void handleNewIntent(Intent intent) {
        EntryProxy entryProxy;
        setIntent(intent);
        m862a(intent);
        StringBuilder sb = new StringBuilder("BaseActivity handleNewIntent =");
        sb.append(this.f453e);
        sb.append(";");
        sb.append(intent.getFlags() != 274726912);
        Logger.m894d("syncStartApp", sb.toString());
        if (intent.getFlags() != 274726912 && (entryProxy = this.f454f) != null) {
            entryProxy.onNewIntent(this.that, intent);
        }
        if (BaseInfo.SyncDebug && intent.getBooleanExtra("debug_restart", false)) {
            EntryProxy entryProxy2 = this.f454f;
            if (entryProxy2 == null || entryProxy2.getCoreHandler() == null) {
                intent.setFlags(335544320);
                startActivity(intent);
                Runtime.getRuntime().exit(0);
            } else {
                String stringExtra = intent.getStringExtra("appid");
                ICore coreHandler = this.f454f.getCoreHandler();
                IMgr.MgrType mgrType = IMgr.MgrType.AppMgr;
                if (PdrUtil.isEmpty(stringExtra)) {
                    stringExtra = "snc:CID";
                }
                coreHandler.dispatchEvent(mgrType, 3, stringExtra);
            }
        }
    }

    public boolean hasAdService() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        String str;
        AlertDialog alertDialog;
        Logger.m894d(this.f452d, "onActivityResult");
        PermissionUtil.onActivityResult(this.that, i2, i3, intent);
        EntryProxy entryProxy = this.f454f;
        if (entryProxy != null) {
            entryProxy.onActivityExecute(this.that, ISysEventListener.SysEventType.onActivityResult, new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), intent});
        }
        if (i2 == this.f459k && (str = this.f455g) != null && str.equalsIgnoreCase("always") && (alertDialog = this.f457i) != null && !alertDialog.isShowing()) {
            m870a(new String[]{Permission.READ_PHONE_STATE});
        }
        if (i2 == this.f460l) {
            String str2 = this.f456h;
            if (str2 == null || !(str2.equalsIgnoreCase("once") || this.f456h.equalsIgnoreCase("none"))) {
                m870a(new String[]{Permission.WRITE_EXTERNAL_STORAGE});
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        EntryProxy entryProxy;
        if (!BaseInfo.USE_ACTIVITY_HANDLE_KEYEVENT) {
            super.onBackPressed();
        } else {
            if (onKeyEventExecute(ISysEventListener.SysEventType.onKeyUp, 4, null) || (entryProxy = this.f454f) == null) {
                return;
            }
            entryProxy.destroy(this.that);
            super.onBackPressed();
        }
    }

    public void onCloseSplash() {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            Logger.m894d(this.f452d, "onConfigurationChanged");
            int i2 = getResources().getConfiguration().orientation;
            EntryProxy entryProxy = this.f454f;
            if (entryProxy != null) {
                entryProxy.onConfigurationChanged(this.that, i2);
            }
            super.onConfigurationChanged(configuration);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        PrivacyManager.getInstance().restartPrivacyDialogIfNeed(this);
    }

    @Override // io.dcloud.AbstractActivityC1270b, io.src.dcloud.adapter.DCloudBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        if (PrivacyManager.isDebugMode()) {
            PrivacyManager.getInstance().reInit(getContext(), null);
        }
        m877j();
        m875h();
        String metaValue = AndroidResources.getMetaValue("DCLOUD_READ_PHONE_STATE");
        this.f455g = metaValue;
        if (metaValue == null) {
            this.f455g = "none";
        }
        this.f462n = new a(bundle);
        String metaValue2 = AndroidResources.getMetaValue("DCLOUD_UNISTATISTICS");
        BaseInfo.isUniStatistics = false;
        if (!TextUtils.isEmpty(metaValue2) && Boolean.parseBoolean(metaValue2)) {
            BaseInfo.isUniStatistics = true;
        }
        if (!DCLoudApplicationImpl.self().isInit()) {
            String string = getString(C1271R.string.dcloud_Init_fail_tips);
            BaseInfo.USE_ACTIVITY_HANDLE_KEYEVENT = true;
            ErrorDialogUtil.showErrorTipsAlert(this, string, new f());
            return;
        }
        String metaValue3 = AndroidResources.getMetaValue("DCLOUD_WRITE_EXTERNAL_STORAGE");
        this.f456h = metaValue3;
        if (metaValue3 == null) {
            this.f456h = "none";
        }
        PrivacyManager.getInstance().showPrivacyDialog(this, new g(), false, false);
        UEH.catchUncaughtException(this.that.getApplicationContext());
        Log.d("download_manager", "BaseActivity onCreate");
        TestUtil.print(TestUtil.START_STREAM_APP, "BaseActivity onCreate");
        onRuntimePreCreate(bundle);
        onCreateSplash(this.that);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Logger.m894d(this.f452d, "onCreateOptionsMenu appid=" + this.f453e);
        EntryProxy entryProxy = this.f454f;
        return entryProxy != null ? entryProxy.onActivityExecute(this.that, ISysEventListener.SysEventType.onCreateOptionMenu, menu) : super.onCreateOptionsMenu(menu);
    }

    public abstract Object onCreateSplash(Context context);

    @Override // io.dcloud.AbstractActivityC1270b, io.src.dcloud.adapter.DCloudBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        DisplayManagerChangeListener displayManagerChangeListener = this.f461m;
        if (displayManagerChangeListener != null) {
            displayManagerChangeListener.unregister();
        }
        AbstractC1832i.m2173b("Main_App");
        Logger.m894d(this.f452d, "onDestroy appid=" + this.f453e);
        EntryProxy entryProxy = this.f454f;
        if (entryProxy != null) {
            entryProxy.onStop(this.that);
        }
        HashMap<String, BaseInfo.CmtInfo> map = BaseInfo.mLaunchers;
        if (map != null) {
            map.clear();
        }
        MessageHandler.removeCallbacksAndMessages();
        PermissionControler.clearCRequestPermissionsCache();
        C1896s3.m2689a().m2693b();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        Logger.m897e("back", "BaseActivity onKeyDown");
        if (!BaseInfo.USE_ACTIVITY_HANDLE_KEYEVENT) {
            return super.onKeyDown(i2, keyEvent);
        }
        boolean zOnKeyEventExecute = keyEvent.getRepeatCount() == 0 ? onKeyEventExecute(ISysEventListener.SysEventType.onKeyDown, i2, keyEvent) : onKeyEventExecute(ISysEventListener.SysEventType.onKeyLongPress, i2, keyEvent);
        if (zOnKeyEventExecute && i2 == 4) {
            onBackPressed();
        }
        return zOnKeyEventExecute ? zOnKeyEventExecute : super.onKeyDown(i2, keyEvent);
    }

    public boolean onKeyEventExecute(ISysEventListener.SysEventType sysEventType, int i2, KeyEvent keyEvent) {
        EntryProxy entryProxy = this.f454f;
        if (entryProxy != null) {
            return entryProxy.onActivityExecute(this.that, sysEventType, new Object[]{Integer.valueOf(i2), keyEvent});
        }
        return false;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i2, KeyEvent keyEvent) {
        if (!BaseInfo.USE_ACTIVITY_HANDLE_KEYEVENT) {
            return super.onKeyLongPress(i2, keyEvent);
        }
        EntryProxy entryProxy = this.f454f;
        boolean zOnActivityExecute = entryProxy != null ? entryProxy.onActivityExecute(this.that, ISysEventListener.SysEventType.onKeyLongPress, new Object[]{Integer.valueOf(i2), keyEvent}) : false;
        return zOnActivityExecute ? zOnActivityExecute : super.onKeyLongPress(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        EntryProxy entryProxy;
        if (!BaseInfo.USE_ACTIVITY_HANDLE_KEYEVENT) {
            return super.onKeyUp(i2, keyEvent);
        }
        Logger.m894d(this.f452d, "onKeyUp");
        boolean zOnActivityExecute = false;
        if (i2 != 4 && (entryProxy = this.f454f) != null) {
            zOnActivityExecute = entryProxy.onActivityExecute(this.that, ISysEventListener.SysEventType.onKeyUp, new Object[]{Integer.valueOf(i2), keyEvent});
        }
        return zOnActivityExecute ? zOnActivityExecute : super.onKeyUp(i2, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        Logger.m894d(this.f452d, "onLowMemory");
        displayBriefMemory();
    }

    @Override // io.src.dcloud.adapter.DCloudBaseActivity
    public void onNewIntentImpl(Intent intent) {
        super.onNewIntentImpl(intent);
        Logger.m894d("syncStartApp", "BaseActivity onNewIntent appid=" + this.f453e);
        handleNewIntent(intent);
    }

    @Override // io.dcloud.AbstractActivityC1270b, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Logger.m894d(this.f452d, "onPause appid=" + this.f453e);
        EntryProxy entryProxy = this.f454f;
        if (entryProxy != null) {
            entryProxy.onPause(this.that);
        }
    }

    public void onPrivacySureAction() {
        m876i();
        checkAndRequestStoragePermission();
        AppRuntime.initUniappPlugin(getApplication());
        AppRuntime.initUTS();
        CookieManager.initCookieConfig(getApplication());
        NativeCrashManager.initNativeCrash(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        PermissionUtil.onSystemPermissionsResult(this.that, i2, strArr, iArr);
        EntryProxy entryProxy = this.f454f;
        if (entryProxy != null) {
            entryProxy.onActivityExecute(this.that, ISysEventListener.SysEventType.onRequestPermissionsResult, new Object[]{Integer.valueOf(i2), strArr, iArr});
        }
        PermissionControler.runNextRequestPermission(this, i2);
    }

    @Override // io.dcloud.AbstractActivityC1270b, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m862a(getIntent());
        PermissionUtil.onRequestSysPermissionResume(this.that);
        Logger.m894d(this.f452d, "onResume appid=" + this.f453e);
        EntryProxy entryProxy = this.f454f;
        if (entryProxy != null) {
            entryProxy.onResume(this.that);
        }
        if (BaseInfo.mDeStatusBarBackground == -111111) {
            BaseInfo.mDeStatusBarBackground = getWindow().getStatusBarColor();
        }
    }

    protected void onRuntimeCreate(Bundle bundle) {
        Logger.m894d(this.f452d, "onRuntimeCreate appid=" + this.f453e);
        EntryProxy entryProxyInit = EntryProxy.init(this.that);
        this.f454f = entryProxyInit;
        entryProxyInit.onCreate(this.that, bundle, BaseInfo.sRuntimeMode, (IOnCreateSplashView) null);
        if (this.f461m == null) {
            this.f461m = new DisplayManagerChangeListener((DisplayManager) getSystemService("display"), this.that, this.f454f);
        }
        this.f461m.register();
    }

    protected void onRuntimePreCreate(Bundle bundle) {
        Log.d(this.f452d, "onRuntimePreCreate appid=" + this.f453e);
        this.that.getWindow().setFormat(-3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle != null && getIntent() != null && getIntent().getExtras() != null) {
            bundle.putAll(getIntent().getExtras());
        }
        Logger.m894d(this.f452d, "onSaveInstanceState");
        EntryProxy entryProxy = this.f454f;
        if (entryProxy != null) {
            entryProxy.onActivityExecute(this.that, ISysEventListener.SysEventType.onSaveInstanceState, new Object[]{bundle});
        }
        super.onSaveInstanceState(bundle);
    }

    public void setSecondPrivacyAlert() {
        PrivacyManager.getInstance().showPrivacyDialog(this, new i(), true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateParam(String str, Object obj) {
        if ("tab_change".equals(str)) {
            Logger.m893d("BaseActivity updateParam newintent value(appid)=" + obj);
            this.f454f.getCoreHandler().dispatchEvent(IMgr.MgrType.AppMgr, 21, obj);
            return;
        }
        if ("closewebapp".equals(str)) {
            Logger.m897e("IAN", "updateParam closewebapp");
            Activity activity = (Activity) obj;
            Bundle extras = activity.getIntent().getExtras();
            String string = (extras == null || !extras.containsKey("appid")) ? null : extras.getString("appid");
            if (TextUtils.isEmpty(string)) {
                string = BaseInfo.sDefaultBootApp;
            }
            if (activity instanceof IActivityHandler) {
                ((IActivityHandler) activity).closeAppStreamSplash(string);
            }
            this.f454f.getCoreHandler().dispatchEvent(null, 0, new Object[]{activity, activity.getIntent(), string});
            Logger.m897e("IAN", "updateParam closewebapp WEBAPP_QUIT");
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$i */
    class i implements PrivacyManager.InterfaceC1407b {
        i() {
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo880a(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            AbstractActivityC1267a.this.m876i();
            AppRuntime.initUTS();
            CookieManager.initCookieConfig(AbstractActivityC1267a.this.getApplication());
            NativeCrashManager.initNativeCrash(AbstractActivityC1267a.this);
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: b */
        public void mo881b(AndroidPrivacyResponse androidPrivacyResponse) {
            new Handler().postDelayed(AbstractActivityC1267a.this.f462n, r1.f458j);
            if (androidPrivacyResponse.disagreeMode.loadNativePlugins) {
                AppRuntime.initUniappPlugin(AbstractActivityC1267a.this.getApplication());
            }
            CookieManager.initCookieConfig(AbstractActivityC1267a.this.getApplication());
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo878a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            AbstractActivityC1267a.this.m876i();
            AbstractActivityC1267a.this.checkAndRequestStoragePermission();
            AppRuntime.initUniappPlugin(AbstractActivityC1267a.this.getApplication());
            AppRuntime.initUTS();
            CookieManager.initCookieConfig(AbstractActivityC1267a.this.getApplication());
            NativeCrashManager.initNativeCrash(AbstractActivityC1267a.this);
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo879a(AndroidPrivacyResponse androidPrivacyResponse) {
            if (!androidPrivacyResponse.disagreeMode.support) {
                AbstractActivityC1267a.this.finish();
                Process.killProcess(Process.myPid());
                return;
            }
            new Handler().postDelayed(AbstractActivityC1267a.this.f462n, r1.f458j);
            if (androidPrivacyResponse.disagreeMode.loadNativePlugins) {
                AppRuntime.initUniappPlugin(AbstractActivityC1267a.this.getApplication());
            }
            CookieManager.initCookieConfig(AbstractActivityC1267a.this.getApplication());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m870a(String[] strArr) {
        PermissionUtil.useSystemPermissions(this.that, strArr, new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m869a(String str, int i2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.that);
        if (i2 == 0) {
            i2 = PdrR.getInt(this, "string", IntentConst.WEBAPP_ACTIVITY_APPNAME);
        }
        AlertDialog alertDialogCreate = builder.setMessage(i2).setPositiveButton(R.string.ok, new l(str)).setNegativeButton(R.string.cancel, new k()).create();
        this.f457i = alertDialogCreate;
        alertDialogCreate.setCanceledOnTouchOutside(false);
        this.f457i.setCancelable(false);
        this.f457i.show();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.a$g */
    class g implements PrivacyManager.InterfaceC1407b {
        g() {
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo880a(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            AbstractActivityC1267a.this.m876i();
            if (str.equalsIgnoreCase("custom")) {
                new Handler().postDelayed(AbstractActivityC1267a.this.f462n, r0.f458j);
            } else {
                AbstractActivityC1267a.this.checkAndRequestStoragePermission();
            }
            CookieManager.initCookieConfig(AbstractActivityC1267a.this.getApplication());
            AppRuntime.initUTS();
            NativeCrashManager.initNativeCrash(AbstractActivityC1267a.this);
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: b */
        public void mo881b(AndroidPrivacyResponse androidPrivacyResponse) {
            new Handler().postDelayed(AbstractActivityC1267a.this.f462n, r1.f458j);
            if (androidPrivacyResponse.disagreeMode.loadNativePlugins) {
                AppRuntime.initUniappPlugin(AbstractActivityC1267a.this.getApplication());
            }
            CookieManager.initCookieConfig(AbstractActivityC1267a.this.getApplication());
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo878a() {
            AbstractActivityC1267a.this.onPrivacySureAction();
        }

        @Override // io.dcloud.common.p032ui.PrivacyManager.InterfaceC1407b
        /* renamed from: a */
        public void mo879a(AndroidPrivacyResponse androidPrivacyResponse) {
            if (TextUtils.isEmpty(androidPrivacyResponse.second.message)) {
                if (!androidPrivacyResponse.disagreeMode.support) {
                    AbstractActivityC1267a.this.finish();
                    Process.killProcess(Process.myPid());
                    return;
                }
                new Handler().postDelayed(AbstractActivityC1267a.this.f462n, r1.f458j);
                if (androidPrivacyResponse.disagreeMode.loadNativePlugins) {
                    AppRuntime.initUniappPlugin(AbstractActivityC1267a.this.getApplication());
                }
                CookieManager.initCookieConfig(AbstractActivityC1267a.this.getApplication());
                return;
            }
            AbstractActivityC1267a.this.setSecondPrivacyAlert();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m862a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey("appid")) {
            return;
        }
        this.f453e = extras.getString("appid");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m868a(Runnable runnable) throws ClassNotFoundException {
        if (PdrUtil.isEquals(BaseInfo.renderer.toLowerCase(), "native")) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        m mVar = new m();
        c cVar = new c(mVar, new b(), runnable);
        d dVar = new d(cVar);
        try {
            Class.forName("io.dcloud.feature.x5.X5InitImpl");
            AppRuntime.preInitX5(getApplication());
            if (!WebViewFactory.isOtherInitialised() && !WebViewFactory.isIsLoadOtherTimeOut()) {
                int iIntValue = ((Integer) mVar.onCallBack(-1, null)).intValue();
                if (iIntValue == 1) {
                    boolean z = BaseInfo.showTipsWithoutWifi;
                    boolean z2 = BaseInfo.allowDownloadWithoutWiFi;
                    if (!WebViewFactory.isOther()) {
                        AppRuntime.initX5(getApplication(), z2, new e(dVar, z, cVar));
                        return;
                    } else {
                        dVar.onCallBack(z ? 1 : 0, null);
                        return;
                    }
                }
                if (iIntValue == 2) {
                    AppRuntime.initX5(getApplication(), BaseInfo.allowDownloadWithoutWiFi, null);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            }
            cVar.onCallBack(-1, null);
        } catch (ClassNotFoundException unused) {
            cVar.onCallBack(-1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Dialog m860a(Context context, ICallBack iCallBack) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, C1271R.style.dialog_transparent);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C1271R.layout.dcloud_dialog_loading, (ViewGroup) null);
        viewGroup.findViewById(C1271R.id.loading_background).setBackgroundColor(0);
        viewGroup.findViewById(C1271R.id.f514bg).setLayoutParams(new LinearLayout.LayoutParams(DensityUtils.dp2px(context, 150.0f), -2));
        float fDp2px = DensityUtils.dp2px(context, 8.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fDp2px, fDp2px, fDp2px, fDp2px, fDp2px, fDp2px, fDp2px, fDp2px}, null, null));
        shapeDrawable.getPaint().setColor(-16777216);
        viewGroup.findViewById(C1271R.id.f514bg).setBackground(shapeDrawable);
        iCallBack.onCallBack(0, (TextView) viewGroup.findViewById(C1271R.id.title));
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setView(viewGroup, 0, 0, 0, 0);
        return alertDialogCreate;
    }
}
