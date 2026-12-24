package io.dcloud.p037js.camera;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import androidtranscoder.MediaTranscoder;
import androidtranscoder.format.MediaFormatStrategyPresets;
import androidx.core.content.FileProvider;
import com.dmcbig.mediapicker.entity.Media;
import com.hjq.permissions.Permission;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.ContentUriUtil;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.CompressUtil;
import io.dcloud.common.util.DCFileUriData;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.FileUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.ThreadPool;
import io.dcloud.feature.gallery.imageedit.IMGEditActivity;
import io.dcloud.p037js.camera.C1730a;
import io.dcloud.p037js.camera.CameraFeatureImpl;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class CameraFeatureImpl implements IFeature {

    /* renamed from: a */
    AbsMgr f1429a = null;

    /* renamed from: b */
    private boolean f1430b = false;

    /* renamed from: c */
    private final List f1431c = new ArrayList();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$b */
    class C1728b extends PermissionUtil.StreamPermissionRequest {

        /* renamed from: a */
        final /* synthetic */ String[] f1447a;

        /* renamed from: b */
        final /* synthetic */ IApp f1448b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1449c;

        /* renamed from: d */
        final /* synthetic */ String f1450d;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$b$a */
        class a implements ISysEventListener {

            /* renamed from: a */
            final /* synthetic */ String f1452a;

            /* renamed from: b */
            final /* synthetic */ C1730a.a f1453b;

            /* renamed from: c */
            final /* synthetic */ String f1454c;

            /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
            /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$b$a$a, reason: collision with other inner class name */
            class C2706a implements MediaTranscoder.Listener {

                /* renamed from: a */
                final /* synthetic */ Dialog f1456a;

                C2706a(Dialog dialog) {
                    this.f1456a = dialog;
                }

                @Override // androidtranscoder.MediaTranscoder.Listener
                public void onTranscodeCanceled() {
                    this.f1456a.dismiss();
                    a aVar = a.this;
                    CameraFeatureImpl.this.m1579a(aVar.f1453b.f1476h, aVar.f1452a);
                    String json = DOMException.toJSON(-2, DOMException.MSG_USER_CANCEL);
                    C1728b c1728b = C1728b.this;
                    Deprecated_JSUtil.execCallback(c1728b.f1449c, c1728b.f1450d, json, JSUtil.ERROR, true, false);
                }

                @Override // androidtranscoder.MediaTranscoder.Listener
                public void onTranscodeCompleted() {
                    this.f1456a.dismiss();
                    a aVar = a.this;
                    CameraFeatureImpl.this.m1579a(aVar.f1453b.f1476h, aVar.f1452a);
                    a aVar2 = a.this;
                    String strConvert2RelPath = C1728b.this.f1448b.convert2RelPath(aVar2.f1454c);
                    C1728b c1728b = C1728b.this;
                    Deprecated_JSUtil.execCallback(c1728b.f1449c, c1728b.f1450d, strConvert2RelPath, JSUtil.f931OK, false, false);
                }

                @Override // androidtranscoder.MediaTranscoder.Listener
                public void onTranscodeFailed(Exception exc) {
                    this.f1456a.dismiss();
                    a aVar = a.this;
                    CameraFeatureImpl.this.m1579a(aVar.f1453b.f1476h, aVar.f1452a);
                    String json = DOMException.toJSON(-99, exc.getMessage());
                    C1728b c1728b = C1728b.this;
                    Deprecated_JSUtil.execCallback(c1728b.f1449c, c1728b.f1450d, json, JSUtil.ERROR, true, false);
                }

                @Override // androidtranscoder.MediaTranscoder.Listener
                public void onTranscodeProgress(double d) {
                }
            }

            a(String str, C1730a.a aVar, String str2) {
                this.f1452a = str;
                this.f1453b = aVar;
                this.f1454c = str2;
            }

            @Override // io.dcloud.common.DHInterface.ISysEventListener
            public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
                Object[] objArr = (Object[]) obj;
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                if (sysEventType == ISysEventListener.SysEventType.onActivityResult && iIntValue == C1730a.f1463f) {
                    if (iIntValue2 != -1) {
                        C1728b c1728b = C1728b.this;
                        Deprecated_JSUtil.execCallback(c1728b.f1449c, c1728b.f1450d, null, JSUtil.ERROR, false, false);
                    } else {
                        if (!new File(this.f1452a).exists() && DHFile.copyFile(ContentUriUtil.getImageAbsolutePath(C1728b.this.f1448b.getActivity(), ((Intent) objArr[2]).getData()), this.f1452a) != 1) {
                            C1728b c1728b2 = C1728b.this;
                            Deprecated_JSUtil.execCallback(c1728b2.f1449c, c1728b2.f1450d, null, JSUtil.ERROR, false, false);
                            C1728b.this.f1448b.unregisterSysEventListener(this, sysEventType);
                            return false;
                        }
                        Dialog dialogM1593a = null;
                        try {
                            if (this.f1453b.f1476h) {
                                dialogM1593a = AbstractC1731b.m1593a(C1728b.this.f1449c.getContext());
                                dialogM1593a.show();
                                MediaTranscoder.getInstance().transcodeVideo(this.f1452a, this.f1454c, MediaFormatStrategyPresets.createAndroid720pStrategy(2, 1.0d), new C2706a(dialogM1593a));
                            } else {
                                String strConvert2RelPath = C1728b.this.f1448b.convert2RelPath(this.f1454c);
                                C1728b c1728b3 = C1728b.this;
                                Deprecated_JSUtil.execCallback(c1728b3.f1449c, c1728b3.f1450d, strConvert2RelPath, JSUtil.f931OK, false, false);
                            }
                        } catch (IOException e) {
                            if (dialogM1593a != null) {
                                dialogM1593a.dismiss();
                            }
                            CameraFeatureImpl.this.m1579a(this.f1453b.f1476h, this.f1452a);
                            String json = DOMException.toJSON(-99, e.getMessage());
                            C1728b c1728b4 = C1728b.this;
                            Deprecated_JSUtil.execCallback(c1728b4.f1449c, c1728b4.f1450d, json, JSUtil.ERROR, true, false);
                        }
                    }
                    C1728b.this.f1448b.unregisterSysEventListener(this, sysEventType);
                }
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1728b(IApp iApp, String[] strArr, IApp iApp2, IWebview iWebview, String str) {
            super(iApp);
            this.f1447a = strArr;
            this.f1448b = iApp2;
            this.f1449c = iWebview;
            this.f1450d = str;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            Deprecated_JSUtil.execCallback(this.f1449c, this.f1450d, DOMException.toJSON(11, DOMException.MSG_NO_PERMISSION), JSUtil.ERROR, true, false);
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            String str2;
            try {
                C1730a.a aVarM1583a = C1730a.m1583a(this.f1447a[1], false);
                String strConvert2AbsFullPath = this.f1448b.convert2AbsFullPath(this.f1449c.obtainFullUrl(), aVarM1583a.m1591a());
                if (JSUtil.checkOperateDirErrorAndCallback(this.f1449c, this.f1450d, strConvert2AbsFullPath)) {
                    Deprecated_JSUtil.execCallback(this.f1449c, this.f1450d, DOMException.toJSON(-5, DOMException.MSG_IO_ERROR), JSUtil.ERROR, true, false);
                    return;
                }
                if (aVarM1583a.f1476h) {
                    str2 = strConvert2AbsFullPath + ".temp";
                } else {
                    str2 = strConvert2AbsFullPath;
                }
                File file = new File(str2);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.f1448b.registerSysEventListener(new a(str2, aVarM1583a, strConvert2AbsFullPath), ISysEventListener.SysEventType.onActivityResult);
                Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                if (aVarM1583a.m1592b() != 0) {
                    intent.putExtra("android.intent.extra.durationLimit", aVarM1583a.m1592b());
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    intent.putExtra("output", FileProvider.getUriForFile(this.f1449c.getContext(), this.f1449c.getContext().getPackageName() + ".dc.fileprovider", file));
                }
                this.f1449c.getActivity().startActivityForResult(intent, C1730a.f1463f);
            } catch (Exception e) {
                Deprecated_JSUtil.execCallback(this.f1449c, this.f1450d, DOMException.toJSON(11, e.getMessage()), JSUtil.ERROR, true, false);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$c */
    class C1729c extends PermissionUtil.StreamPermissionRequest {

        /* renamed from: a */
        final /* synthetic */ C1730a f1458a;

        /* renamed from: b */
        final /* synthetic */ String[] f1459b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1460c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1729c(IApp iApp, C1730a c1730a, String[] strArr, IWebview iWebview) {
            super(iApp);
            this.f1458a = c1730a;
            this.f1459b = strArr;
            this.f1460c = iWebview;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            CameraFeatureImpl.this.f1430b = false;
            Iterator it = CameraFeatureImpl.this.f1431c.iterator();
            while (it.hasNext()) {
                ((PermissionUtil.Request) it.next()).onDenied(str);
            }
            CameraFeatureImpl.this.f1431c.clear();
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            this.f1458a.m1590b();
            CameraFeatureImpl.this.f1430b = false;
            Iterator it = CameraFeatureImpl.this.f1431c.iterator();
            while (it.hasNext()) {
                ((PermissionUtil.Request) it.next()).onGranted(str);
            }
            CameraFeatureImpl.this.f1431c.clear();
            String[] strArr = this.f1459b;
            if (strArr.length >= 3) {
                Deprecated_JSUtil.execCallback(this.f1460c, strArr[2], this.f1458a.m1589a(), JSUtil.f931OK, true, false);
            }
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) {
        IApp iAppObtainApp = iWebview.obtainFrameView().obtainApp();
        AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Camera-" + str);
        String str2 = strArr[0];
        if (Build.VERSION.SDK_INT >= 24) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());
        }
        if (str.equals("captureImage")) {
            C1730a.a aVarM1583a = C1730a.m1583a(strArr[1], true);
            String strConvert2AbsFullPath = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), aVarM1583a.m1591a());
            if (!FileUtil.checkPrivatePath(iWebview.getContext(), strConvert2AbsFullPath) && FileUtil.getPathForPublicType(strConvert2AbsFullPath) == null) {
                Deprecated_JSUtil.execCallback(iWebview, str2, DOMException.toJSON(-5, DOMException.MSG_PATH_NOT_PRIVATE_ERROR), JSUtil.ERROR, true, false);
                return null;
            }
            C1727a c1727a = new C1727a(iAppObtainApp, iWebview, str2, strConvert2AbsFullPath, aVarM1583a, iAppObtainApp);
            if (this.f1430b) {
                this.f1431c.add(c1727a);
                return null;
            }
            if (PermissionUtil.checkSelfPermission(iAppObtainApp.getActivity(), Permission.CAMERA) == 0) {
                c1727a.onGranted(PermissionUtil.PMS_CAMERA);
                return null;
            }
            PermissionUtil.usePermission(iAppObtainApp.getActivity(), "camera", PermissionUtil.PMS_CAMERA, 2, c1727a);
            return null;
        }
        if (str.equals("startVideoCapture")) {
            C1728b c1728b = new C1728b(iAppObtainApp, strArr, iAppObtainApp, iWebview, str2);
            if (this.f1430b) {
                this.f1431c.add(c1728b);
                return null;
            }
            if (PermissionUtil.checkSelfPermission(iAppObtainApp.getActivity(), Permission.CAMERA) == 0) {
                c1728b.onGranted(PermissionUtil.PMS_CAMERA);
                return null;
            }
            PermissionUtil.usePermission(iAppObtainApp.getActivity(), "camera", PermissionUtil.PMS_CAMERA, 2, c1728b);
            return null;
        }
        if (str.equals("getCamera")) {
            C1730a c1730a = new C1730a(PdrUtil.parseInt(strArr[1], 1));
            if (PermissionUtil.checkSelfPermission(iAppObtainApp.getActivity(), Permission.CAMERA) == 0) {
                c1730a.m1590b();
                return c1730a.m1589a();
            }
            if (!this.f1430b) {
                this.f1430b = true;
                PermissionUtil.usePermission(iAppObtainApp.getActivity(), "camera", PermissionUtil.PMS_CAMERA, 2, new C1729c(iAppObtainApp, c1730a, strArr, iWebview));
            }
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1429a = absMgr;
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a */
    class C1727a extends PermissionUtil.StreamPermissionRequest {

        /* renamed from: a */
        final /* synthetic */ IWebview f1432a;

        /* renamed from: b */
        final /* synthetic */ String f1433b;

        /* renamed from: c */
        final /* synthetic */ String f1434c;

        /* renamed from: d */
        final /* synthetic */ C1730a.a f1435d;

        /* renamed from: e */
        final /* synthetic */ IApp f1436e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1727a(IApp iApp, IWebview iWebview, String str, String str2, C1730a.a aVar, IApp iApp2) {
            super(iApp);
            this.f1432a = iWebview;
            this.f1433b = str;
            this.f1434c = str2;
            this.f1435d = aVar;
            this.f1436e = iApp2;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            Deprecated_JSUtil.execCallback(this.f1432a, this.f1433b, DOMException.toJSON(11, DOMException.MSG_NO_PERMISSION), JSUtil.ERROR, true, false);
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            try {
                if (JSUtil.checkOperateDirErrorAndCallback(this.f1432a, this.f1433b, this.f1434c)) {
                    Deprecated_JSUtil.execCallback(this.f1432a, this.f1433b, DOMException.toJSON(-5, DOMException.MSG_IO_ERROR), JSUtil.ERROR, true, false);
                    return;
                }
                File file = new File(this.f1434c);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                DCFileUriData shareImageUri = FileUtil.getShareImageUri(this.f1432a.getContext(), file, this.f1435d.m1591a(), intent);
                this.f1436e.registerSysEventListener(new a(shareImageUri), ISysEventListener.SysEventType.onActivityResult);
                intent.putExtra("output", shareImageUri.fileUri);
                this.f1432a.getActivity().startActivityForResult(intent, C1730a.f1462e);
            } catch (Exception e) {
                Deprecated_JSUtil.execCallback(this.f1432a, this.f1433b, DOMException.toJSON(11, e.getMessage()), JSUtil.ERROR, true, false);
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a$a */
        class a implements ISysEventListener {

            /* renamed from: a */
            final /* synthetic */ DCFileUriData f1438a;

            a(DCFileUriData dCFileUriData) {
                this.f1438a = dCFileUriData;
            }

            @Override // io.dcloud.common.DHInterface.ISysEventListener
            public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
                Object[] objArr = (Object[]) obj;
                int iIntValue = ((Integer) objArr[0]).intValue();
                int iIntValue2 = ((Integer) objArr[1]).intValue();
                if (sysEventType == ISysEventListener.SysEventType.onActivityResult && iIntValue == C1730a.f1462e) {
                    if (iIntValue2 == -1) {
                        ThreadPool.self().addThreadTask(new RunnableC2702a());
                    } else {
                        String json = DOMException.toJSON(11, "resultCode is wrong");
                        C1727a c1727a = C1727a.this;
                        Deprecated_JSUtil.execCallback(c1727a.f1432a, c1727a.f1433b, json, JSUtil.ERROR, true, false);
                    }
                    C1727a.this.f1436e.unregisterSysEventListener(this, sysEventType);
                }
                return false;
            }

            /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
            /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a$a$a, reason: collision with other inner class name */
            class RunnableC2702a implements Runnable {

                /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
                /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a$a$a$a, reason: collision with other inner class name */
                class RunnableC2703a implements Runnable {
                    RunnableC2703a() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String json = DOMException.toJSON(-5, DOMException.MSG_IO_ERROR);
                        C1727a c1727a = C1727a.this;
                        Deprecated_JSUtil.execCallback(c1727a.f1432a, c1727a.f1433b, json, JSUtil.ERROR, true, false);
                    }
                }

                /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
                /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a$a$a$b */
                class b implements Runnable {
                    b() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String json = DOMException.toJSON(-5, DOMException.MSG_IO_ERROR);
                        C1727a c1727a = C1727a.this;
                        Deprecated_JSUtil.execCallback(c1727a.f1432a, c1727a.f1433b, json, JSUtil.ERROR, true, false);
                    }
                }

                /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
                /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a$a$a$c */
                class c implements ISysEventListener {

                    /* renamed from: a */
                    final /* synthetic */ String f1443a;

                    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
                    /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a$a$a$c$a, reason: collision with other inner class name */
                    class RunnableC2704a implements Runnable {

                        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
                        /* renamed from: io.dcloud.js.camera.CameraFeatureImpl$a$a$a$c$a$a, reason: collision with other inner class name */
                        class RunnableC2705a implements Runnable {
                            RunnableC2705a() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                c cVar = c.this;
                                C1727a c1727a = C1727a.this;
                                Deprecated_JSUtil.execCallback(c1727a.f1432a, c1727a.f1433b, cVar.f1443a, JSUtil.f931OK, false, false);
                            }
                        }

                        RunnableC2704a() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            C1727a.this.f1436e.getActivity().runOnUiThread(new RunnableC2705a());
                        }
                    }

                    c(String str) {
                        this.f1443a = str;
                    }

                    @Override // io.dcloud.common.DHInterface.ISysEventListener
                    public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
                        Object[] objArr = (Object[]) obj;
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        int iIntValue2 = ((Integer) objArr[1]).intValue();
                        if (sysEventType == ISysEventListener.SysEventType.onActivityResult && iIntValue == C1730a.f1464g) {
                            if (iIntValue2 == -1) {
                                ThreadPool.self().addThreadTask(new RunnableC2704a());
                            } else {
                                String json = DOMException.toJSON(11, "resultCode is wrong");
                                C1727a c1727a = C1727a.this;
                                Deprecated_JSUtil.execCallback(c1727a.f1432a, c1727a.f1433b, json, JSUtil.ERROR, true, false);
                            }
                            C1727a.this.f1436e.unregisterSysEventListener(this, sysEventType);
                        }
                        return false;
                    }
                }

                RunnableC2702a() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* renamed from: a */
                public static /* synthetic */ void m1582a(C1730a.a aVar, String str, IApp iApp, final IWebview iWebview, final String str2, final String str3) throws IOException {
                    if (aVar.f1476h) {
                        CompressUtil.compressImage(str, str, false, iApp.getActivity());
                    }
                    iApp.getActivity().runOnUiThread(new Runnable() { // from class: io.dcloud.js.camera.CameraFeatureImpl$a$a$a$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CameraFeatureImpl.C1727a.a.RunnableC2702a.m1581a(iWebview, str2, str3);
                        }
                    });
                }

                @Override // java.lang.Runnable
                public void run() {
                    String strConvert2RelPath;
                    String strM1596a;
                    DCFileUriData dCFileUriData = a.this.f1438a;
                    if (dCFileUriData.isReplace) {
                        if (DHFile.copyFile(dCFileUriData.fileReplacePath, dCFileUriData.filePath, true, false) != 1) {
                            C1727a.this.f1436e.getActivity().runOnUiThread(new RunnableC2703a());
                            return;
                        } else {
                            try {
                                DHFile.deleteFile(a.this.f1438a.fileReplacePath);
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    a aVar = a.this;
                    C1727a c1727a = C1727a.this;
                    if (c1727a.f1435d.f1473e) {
                        strM1596a = AbstractC1731b.m1596a(aVar.f1438a.filePath);
                        if (TextUtils.isEmpty(strM1596a)) {
                            C1727a.this.f1436e.getActivity().runOnUiThread(new b());
                            return;
                        }
                        strConvert2RelPath = C1727a.this.f1436e.convert2RelPath(strM1596a);
                    } else {
                        strConvert2RelPath = c1727a.f1436e.convert2RelPath(aVar.f1438a.filePath);
                        strM1596a = a.this.f1438a.filePath;
                    }
                    final String str = strM1596a;
                    final String str2 = strConvert2RelPath;
                    JSONObject jSONObject = C1727a.this.f1435d.f1475g;
                    if (jSONObject == null || !jSONObject.has("width") || !C1727a.this.f1435d.f1475g.has("height")) {
                        a.this.f1438a.clear();
                        ThreadPool threadPoolSelf = ThreadPool.self();
                        C1727a c1727a2 = C1727a.this;
                        final C1730a.a aVar2 = c1727a2.f1435d;
                        final IApp iApp = c1727a2.f1436e;
                        final IWebview iWebview = c1727a2.f1432a;
                        final String str3 = c1727a2.f1433b;
                        threadPoolSelf.addThreadTask(new Runnable() { // from class: io.dcloud.js.camera.CameraFeatureImpl$a$a$a$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() throws IOException {
                                CameraFeatureImpl.C1727a.a.RunnableC2702a.m1582a(aVar2, str, iApp, iWebview, str3, str2);
                            }
                        });
                        return;
                    }
                    Media media = new Media(a.this.f1438a.filePath, "", System.currentTimeMillis(), 1, 1L, -1001, new File(a.this.f1438a.filePath).getParent());
                    Intent intent = new Intent(C1727a.this.f1436e.getActivity(), (Class<?>) IMGEditActivity.class);
                    intent.putExtra("IMAGE_URI", Uri.parse(DeviceInfo.FILE_PROTOCOL + media.path));
                    intent.putExtra("IMAGE_MEDIA_ID", media.f278id);
                    intent.putExtra("IMAGE_INDEX", 0);
                    intent.putExtra("IMAGE_CROP", C1727a.this.f1435d.f1475g.toString());
                    intent.putExtra("IMAGE_SAVE_PATH", media.path);
                    C1727a.this.f1436e.registerSysEventListener(new c(str2), ISysEventListener.SysEventType.onActivityResult);
                    a.this.f1438a.clear();
                    C1727a.this.f1436e.getActivity().startActivityForResult(intent, C1730a.f1464g);
                    C1727a.this.f1436e.getActivity().overridePendingTransition(0, 0);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* renamed from: a */
                public static /* synthetic */ void m1581a(IWebview iWebview, String str, String str2) {
                    Deprecated_JSUtil.execCallback(iWebview, str, str2, JSUtil.f931OK, false, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1579a(boolean z, String str) {
        if (z) {
            try {
                if (str.endsWith(".temp")) {
                    new File(str).delete();
                }
            } catch (Exception unused) {
            }
        }
    }
}
