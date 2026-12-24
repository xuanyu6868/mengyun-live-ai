package io.dcloud.feature.pdr;

import androidtranscoder.VideoCompressor;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.FileUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.ZipUtils;
import io.dcloud.p038p.AbstractC1833i0;
import java.io.File;
import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class ZipFeature implements IFeature {

    /* renamed from: a */
    HashMap f1109a = null;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.pdr.ZipFeature$a */
    class RunnableC1597a implements Runnable {

        /* renamed from: a */
        boolean f1110a = false;

        /* renamed from: b */
        String f1111b = null;

        /* renamed from: c */
        String f1112c;

        /* renamed from: d */
        String f1113d;

        /* renamed from: e */
        String f1114e;

        /* renamed from: f */
        IWebview f1115f;

        RunnableC1597a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f1110a) {
                    Logger.m893d("compress mUnZipDirPath=" + this.f1113d + ";mZipFilePath" + this.f1112c);
                    File file = new File(this.f1113d);
                    if (!file.exists()) {
                        Deprecated_JSUtil.excCallbackError(this.f1115f, this.f1114e, StringUtil.format(DOMException.JSON_ERROR_INFO, 2, this.f1111b + " open failed:ENOENT (No such file or directory)"), true);
                    }
                    if (JSUtil.checkOperateDirErrorAndCallback(this.f1115f, this.f1114e, this.f1112c)) {
                        return;
                    }
                    File file2 = new File(this.f1112c);
                    File[] fileArrListFiles = file.isDirectory() ? file2.listFiles() : null;
                    if (file.isFile() || fileArrListFiles == null) {
                        fileArrListFiles = new File[]{file};
                    }
                    if (!FileUtil.checkPathAccord(this.f1115f.getContext(), file.getPath(), file2.getPath())) {
                        Deprecated_JSUtil.excCallbackError(this.f1115f, this.f1114e, StringUtil.format(DOMException.JSON_ERROR_INFO, 2, DOMException.MSG_PATH_NOT_PRIVATE_ERROR), true);
                        return;
                    }
                    ZipUtils.zipFiles(fileArrListFiles, file2);
                } else {
                    Logger.m893d("decompress mUnZipDirPath=" + this.f1113d + ";mZipFilePath" + this.f1112c);
                    if (JSUtil.checkOperateDirErrorAndCallback(this.f1115f, this.f1114e, this.f1113d)) {
                        return;
                    }
                    File file3 = new File(this.f1112c);
                    if (!file3.exists()) {
                        Deprecated_JSUtil.excCallbackError(this.f1115f, this.f1114e, StringUtil.format(DOMException.JSON_ERROR_INFO, 2, this.f1111b + " open failed:ENOENT (No such file or directory)"), true);
                        return;
                    }
                    if (!FileUtil.checkPathAccord(this.f1115f.getContext(), file3.getPath(), this.f1113d)) {
                        Deprecated_JSUtil.excCallbackError(this.f1115f, this.f1114e, StringUtil.format(DOMException.JSON_ERROR_INFO, 2, DOMException.MSG_PATH_NOT_PRIVATE_ERROR), true);
                        return;
                    }
                    ZipUtils.upZipFile(file3, this.f1113d);
                }
                Deprecated_JSUtil.excCallbackSuccess(this.f1115f, this.f1114e, "");
            } catch (Exception e) {
                Deprecated_JSUtil.excCallbackError(this.f1115f, this.f1114e, StringUtil.format(DOMException.JSON_ERROR_INFO, 2, e.getMessage()), true);
            }
        }
    }

    /* renamed from: a */
    private void m1375a(RunnableC1597a runnableC1597a) {
        new Thread(runnableC1597a).start();
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) {
        if (!PdrUtil.isEquals(str, "compress")) {
            if (!PdrUtil.isEquals(str, "decompress")) {
                if (PdrUtil.isEquals(str, "compressImage")) {
                    AbstractC1833i0.m2182b(iWebview, strArr);
                    return null;
                }
                if (!PdrUtil.isEquals(str, "compressVideo")) {
                    return null;
                }
                VideoCompressor.getInstance().compressVideo(iWebview, strArr);
                return null;
            }
            RunnableC1597a runnableC1597a = new RunnableC1597a();
            runnableC1597a.f1115f = iWebview;
            runnableC1597a.f1110a = false;
            IApp iAppObtainApp = iWebview.obtainFrameView().obtainApp();
            runnableC1597a.f1112c = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), iAppObtainApp.checkPrivateDirAndCopy2Temp(strArr[0]));
            runnableC1597a.f1113d = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strArr[1]);
            runnableC1597a.f1114e = strArr[2];
            m1375a(runnableC1597a);
            return null;
        }
        RunnableC1597a runnableC1597a2 = new RunnableC1597a();
        runnableC1597a2.f1115f = iWebview;
        runnableC1597a2.f1110a = true;
        IApp iAppObtainApp2 = iWebview.obtainFrameView().obtainApp();
        runnableC1597a2.f1111b = strArr[0];
        runnableC1597a2.f1113d = iAppObtainApp2.convert2AbsFullPath(iWebview.obtainFullUrl(), strArr[0]);
        String str2 = strArr[1];
        if (str2 == null) {
            str2 = AbsoluteConst.MINI_SERVER_APP_DOC + System.currentTimeMillis();
        }
        if (!str2.endsWith(".zip")) {
            str2 = str2 + ".zip";
        }
        runnableC1597a2.f1112c = iAppObtainApp2.convert2AbsFullPath(iWebview.obtainFullUrl(), str2);
        runnableC1597a2.f1114e = strArr[2];
        m1375a(runnableC1597a2);
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1109a = new HashMap(1);
    }
}
