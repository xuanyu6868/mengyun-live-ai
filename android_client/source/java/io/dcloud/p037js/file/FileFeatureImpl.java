package io.dcloud.p037js.file;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.alibaba.fastjson.asm.Opcodes;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.taobao.weex.common.Constants;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.p027io.UnicodeInputStream;
import io.dcloud.common.adapter.util.AsyncTaskHandler;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.FileUtil;
import io.dcloud.common.util.IOUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.Md5Utils;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.common.util.ThreadPool;
import io.dcloud.p038p.h4$$ExternalSyntheticApiModelOutline0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class FileFeatureImpl implements IFeature {

    /* renamed from: a */
    private static String f1477a;

    /* renamed from: b */
    private static String f1478b;

    /* renamed from: c */
    private static String f1479c;

    /* renamed from: d */
    private static String f1480d;

    /* renamed from: e */
    private static String f1481e;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.FileFeatureImpl$a */
    class C1732a implements AsyncTaskHandler.IAsyncTaskListener {

        /* renamed from: a */
        final /* synthetic */ String f1482a;

        /* renamed from: b */
        final /* synthetic */ int f1483b;

        /* renamed from: c */
        final /* synthetic */ int f1484c;

        /* renamed from: d */
        final /* synthetic */ String f1485d;

        /* renamed from: e */
        final /* synthetic */ IWebview f1486e;

        /* renamed from: f */
        final /* synthetic */ String f1487f;

        C1732a(String str, int i, int i2, String str2, IWebview iWebview, String str3) {
            this.f1482a = str;
            this.f1483b = i;
            this.f1484c = i2;
            this.f1485d = str2;
            this.f1486e = iWebview;
            this.f1487f = str3;
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onCancel() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteBegin() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteEnd(Object obj) {
            if (obj != null) {
                Deprecated_JSUtil.execCallback(this.f1486e, this.f1487f, String.valueOf(obj), JSUtil.f931OK, true, false);
            } else {
                FileFeatureImpl.this.m1601a(10, this.f1486e, this.f1487f);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x0098 A[Catch: IOException -> 0x0094, TRY_LEAVE, TryCatch #6 {IOException -> 0x0094, blocks: (B:43:0x0090, B:47:0x0098), top: B:71:0x0090 }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00ae A[Catch: IOException -> 0x00aa, TRY_LEAVE, TryCatch #2 {IOException -> 0x00aa, blocks: (B:55:0x00a6, B:59:0x00ae), top: B:67:0x00a6 }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object onExecuting() throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            Exception e;
            InputStream inputStream;
            Object obj;
            Throwable th;
            int iAvailable;
            InputStream inputStream2 = null;
            try {
                inputStream = DHFile.getInputStream(DHFile.createFileHandler(this.f1482a));
                try {
                    try {
                        iAvailable = inputStream.available();
                        try {
                            inputStream = new UnicodeInputStream(inputStream, Charset.defaultCharset().name());
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception e3) {
                        e = e3;
                        byteArrayOutputStream = null;
                        inputStream2 = inputStream;
                        obj = null;
                        try {
                            e.printStackTrace();
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    return obj;
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = inputStream2;
                            th = th;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                    throw th;
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                    inputStream2 = inputStream;
                    inputStream = inputStream2;
                    th = th;
                    if (inputStream != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
            }
            try {
                int i = this.f1483b;
                if (i > 0) {
                    if (i >= iAvailable) {
                        i = iAvailable - 1;
                    }
                    int i2 = this.f1484c;
                    int i3 = (i - i2) + 1;
                    byte[] bArr = new byte[i3];
                    inputStream.skip(i2);
                    inputStream.read(bArr, 0, i3);
                    byteArrayOutputStream.write(bArr, 0, i3);
                } else {
                    while (true) {
                        byte[] bArr2 = new byte[DHFile.BUF_SIZE];
                        int i4 = inputStream.read(bArr2);
                        if (i4 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i4);
                    }
                }
                String jSONableString = JSONUtil.toJSONableString(PdrUtil.isEmpty(this.f1485d) ? byteArrayOutputStream.toString() : byteArrayOutputStream.toString(this.f1485d));
                try {
                    inputStream.close();
                    byteArrayOutputStream.close();
                    return jSONableString;
                } catch (IOException e7) {
                    e7.printStackTrace();
                    return jSONableString;
                }
            } catch (Exception e8) {
                e = e8;
                InputStream inputStream3 = inputStream;
                obj = null;
                inputStream2 = inputStream3;
                e.printStackTrace();
                if (inputStream2 != null) {
                }
                if (byteArrayOutputStream != null) {
                }
                return obj;
            } catch (Throwable th5) {
                th = th5;
                if (inputStream != null) {
                }
                if (byteArrayOutputStream != null) {
                }
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.FileFeatureImpl$b */
    class C1733b implements AsyncTaskHandler.IAsyncTaskListener {

        /* renamed from: a */
        final /* synthetic */ String f1489a;

        /* renamed from: b */
        final /* synthetic */ int f1490b;

        /* renamed from: c */
        final /* synthetic */ int f1491c;

        /* renamed from: d */
        final /* synthetic */ IWebview f1492d;

        /* renamed from: e */
        final /* synthetic */ String f1493e;

        C1733b(String str, int i, int i2, IWebview iWebview, String str2) {
            this.f1489a = str;
            this.f1490b = i;
            this.f1491c = i2;
            this.f1492d = iWebview;
            this.f1493e = str2;
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onCancel() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteBegin() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteEnd(Object obj) {
            if (obj != null) {
                Deprecated_JSUtil.execCallback(this.f1492d, this.f1493e, String.valueOf(obj), JSUtil.f931OK, true, false);
            } else {
                FileFeatureImpl.this.m1601a(10, this.f1492d, this.f1493e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:52:0x009e A[Catch: IOException -> 0x009a, TRY_LEAVE, TryCatch #0 {IOException -> 0x009a, blocks: (B:48:0x0096, B:52:0x009e), top: B:67:0x0096 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00b2 A[Catch: IOException -> 0x00ae, TRY_LEAVE, TryCatch #8 {IOException -> 0x00ae, blocks: (B:59:0x00aa, B:63:0x00b2), top: B:78:0x00aa }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object onExecuting() throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            InputStream inputStream;
            String strEncodeToString;
            InputStream inputStream2;
            String mimeType = PdrUtil.getMimeType(this.f1489a);
            InputStream inputStream3 = null;
            try {
                InputStream inputStream4 = DHFile.getInputStream(DHFile.createFileHandler(this.f1489a));
                try {
                    int iAvailable = inputStream4.available();
                    int i = this.f1490b;
                    if (i > 0) {
                        if (i >= iAvailable) {
                            i = iAvailable - 1;
                        }
                        int i2 = this.f1491c;
                        int i3 = (i - i2) + 1;
                        byte[] bArr = new byte[i3];
                        inputStream4.skip(i2);
                        inputStream4.read(bArr, 0, i3);
                        strEncodeToString = Base64.encodeToString(bArr, 2);
                        byteArrayOutputStream = null;
                    } else {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            try {
                                try {
                                    byte[] bArr2 = new byte[DHFile.BUF_SIZE];
                                    int i4 = inputStream4.read(bArr2);
                                    if (i4 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i4);
                                } catch (Throwable th) {
                                    th = th;
                                    if (inputStream4 != null) {
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                    throw th;
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                if (inputStream4 != null) {
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                return inputStream3;
                            }
                        }
                        strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    }
                    try {
                        try {
                            String str = StringUtil.format("data:%s;base64,%s", mimeType, strEncodeToString);
                            try {
                                String jSONableString = JSONUtil.toJSONableString(str);
                                try {
                                    inputStream4.close();
                                    if (byteArrayOutputStream == null) {
                                        return jSONableString;
                                    }
                                    byteArrayOutputStream.close();
                                    return jSONableString;
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    return jSONableString;
                                }
                            } catch (Exception e3) {
                                inputStream2 = inputStream4;
                                inputStream = str;
                                e = e3;
                                inputStream3 = inputStream2;
                                InputStream inputStream5 = inputStream;
                                inputStream4 = inputStream3;
                                inputStream3 = inputStream5;
                                e.printStackTrace();
                                if (inputStream4 != null) {
                                    try {
                                        inputStream4.close();
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                        return inputStream3;
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                return inputStream3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            inputStream2 = inputStream4;
                            inputStream = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream3 = inputStream4;
                        inputStream4 = inputStream3;
                        if (inputStream4 != null) {
                            try {
                                inputStream4.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                                throw th;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                    byteArrayOutputStream = null;
                    inputStream3 = inputStream4;
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
            } catch (Exception e8) {
                e = e8;
                inputStream = null;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.FileFeatureImpl$c */
    class C1734c extends CustomTarget {

        /* renamed from: a */
        final /* synthetic */ String f1495a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1496b;

        /* renamed from: c */
        final /* synthetic */ String f1497c;

        C1734c(String str, IWebview iWebview, String str2) {
            this.f1495a = str;
            this.f1496b = iWebview;
            this.f1497c = str2;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(File file, Transition transition) throws JSONException, IOException {
            if (PdrUtil.isEmpty(this.f1495a)) {
                FileFeatureImpl.this.m1606a(file.getAbsolutePath(), this.f1496b, this.f1497c);
            } else if (DHFile.copyFile(file.getPath(), this.f1495a) != 1) {
                Deprecated_JSUtil.execCallback(this.f1496b, this.f1497c, DOMException.toJSON(13, "Failed to load resource"), JSUtil.ERROR, true, false);
            } else {
                FileFeatureImpl.this.m1606a(this.f1495a, this.f1496b, this.f1497c);
            }
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(Drawable drawable) {
            Deprecated_JSUtil.execCallback(this.f1496b, this.f1497c, DOMException.toJSON(13, "Failed to load resource"), JSUtil.ERROR, true, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.FileFeatureImpl$d */
    class RunnableC1735d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f1499a;

        /* renamed from: b */
        final /* synthetic */ String f1500b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1501c;

        /* renamed from: d */
        final /* synthetic */ String f1502d;

        RunnableC1735d(File file, String str, IWebview iWebview, String str2) {
            this.f1499a = file;
            this.f1500b = str;
            this.f1501c = iWebview;
            this.f1502d = str2;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String strMd5 = Md5Utils.md5(this.f1499a, this.f1500b);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AbsoluteConst.JSON_KEY_SIZE, this.f1499a.length());
                if (strMd5 != null) {
                    jSONObject.put(Constants.CodeCache.BANNER_DIGEST, strMd5.toUpperCase(Locale.US));
                }
            } catch (JSONException unused) {
            }
            Deprecated_JSUtil.execCallback(this.f1501c, this.f1502d, jSONObject.toString(), JSUtil.f931OK, true, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.FileFeatureImpl$e */
    class C1736e implements ISysEventListener {

        /* renamed from: a */
        final /* synthetic */ int f1504a;

        /* renamed from: b */
        final /* synthetic */ IApp f1505b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1506c;

        /* renamed from: d */
        final /* synthetic */ String f1507d;

        C1736e(int i, IApp iApp, IWebview iWebview, String str) {
            this.f1504a = i;
            this.f1505b = iApp;
            this.f1506c = iWebview;
            this.f1507d = str;
        }

        @Override // io.dcloud.common.DHInterface.ISysEventListener
        public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) throws JSONException {
            Object[] objArr = (Object[]) obj;
            int iIntValue = ((Integer) objArr[0]).intValue();
            Intent intent = (Intent) objArr[2];
            ISysEventListener.SysEventType sysEventType2 = ISysEventListener.SysEventType.onActivityResult;
            if (sysEventType == sysEventType2 && iIntValue == this.f1504a) {
                this.f1505b.unregisterSysEventListener(this, sysEventType2);
                if (intent == null || (intent.getData() == null && intent.getClipData() == null)) {
                    Deprecated_JSUtil.execCallback(this.f1506c, this.f1507d, StringUtil.format(DOMException.JSON_ERROR_INFO, -2, DOMException.MSG_USER_CANCEL), JSUtil.ERROR, true, false);
                } else {
                    JSONArray jSONArray = new JSONArray();
                    ClipData clipData = intent.getClipData();
                    if (clipData != null) {
                        int itemCount = clipData.getItemCount();
                        for (int i = 0; i < itemCount; i++) {
                            jSONArray.put(FileUtil.getPathFromUri(this.f1505b.getActivity(), clipData.getItemAt(i).getUri()));
                        }
                    } else {
                        Uri data = intent.getData();
                        String pathFromUri = FileUtil.getPathFromUri(this.f1505b.getActivity(), data);
                        if (PdrUtil.isEmpty(pathFromUri)) {
                            pathFromUri = data.toString();
                        }
                        jSONArray.put(pathFromUri);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("files", jSONArray);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    Deprecated_JSUtil.execCallback(this.f1506c, this.f1507d, jSONObject.toString(), JSUtil.f931OK, true, false);
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.FileFeatureImpl$f */
    class C1737f implements AsyncTaskHandler.IAsyncTaskListener {

        /* renamed from: a */
        final /* synthetic */ String[] f1509a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1510b;

        /* renamed from: c */
        final /* synthetic */ String f1511c;

        /* renamed from: d */
        final /* synthetic */ int f1512d;

        /* renamed from: e */
        final /* synthetic */ String f1513e;

        C1737f(String[] strArr, IWebview iWebview, String str, int i, String str2) {
            this.f1509a = strArr;
            this.f1510b = iWebview;
            this.f1511c = str;
            this.f1512d = i;
            this.f1513e = str2;
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onCancel() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteBegin() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteEnd(Object obj) {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public Object onExecuting() throws IOException {
            byte[] bArrDecode2bytes = io.dcloud.common.util.Base64.decode2bytes(this.f1509a[1]);
            if (bArrDecode2bytes == null) {
                Deprecated_JSUtil.execCallback(this.f1510b, this.f1511c, StringUtil.format(DOMException.JSON_ERROR_INFO, 16, this.f1510b.getContext().getString(C1271R.string.dcloud_io_write_non_base64)).toString(), JSUtil.ERROR, true, false);
                return null;
            }
            DHFile.writeFile(bArrDecode2bytes, this.f1512d, this.f1513e);
            JSUtil.execCallback(this.f1510b, this.f1511c, bArrDecode2bytes.length, JSUtil.f931OK, false);
            return null;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.FileFeatureImpl$g */
    class C1738g implements AsyncTaskHandler.IAsyncTaskListener {

        /* renamed from: a */
        final /* synthetic */ String f1515a;

        /* renamed from: b */
        final /* synthetic */ int f1516b;

        /* renamed from: c */
        final /* synthetic */ int f1517c;

        /* renamed from: d */
        final /* synthetic */ IWebview f1518d;

        /* renamed from: e */
        final /* synthetic */ String f1519e;

        C1738g(String str, int i, int i2, IWebview iWebview, String str2) {
            this.f1515a = str;
            this.f1516b = i;
            this.f1517c = i2;
            this.f1518d = iWebview;
            this.f1519e = str2;
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onCancel() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteBegin() {
        }

        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        public void onExecuteEnd(Object obj) {
            if (obj != null) {
                Deprecated_JSUtil.execCallback(this.f1518d, this.f1519e, String.valueOf(obj), JSUtil.f931OK, true, false);
            } else {
                FileFeatureImpl.this.m1601a(10, this.f1518d, this.f1519e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00ad A[Catch: IOException -> 0x00a9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00a9, blocks: (B:50:0x00a5, B:54:0x00ad), top: B:58:0x00a5 }] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.io.InputStream] */
        @Override // io.dcloud.common.adapter.util.AsyncTaskHandler.IAsyncTaskListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object onExecuting() throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            ?? inputStream;
            String strEncodeToString;
            String jSONableString = null;
            try {
                inputStream = DHFile.getInputStream(DHFile.createFileHandler(this.f1515a));
                try {
                    int iAvailable = inputStream.available();
                    int i = this.f1516b;
                    if (i > 0) {
                        if (i >= iAvailable) {
                            i = iAvailable - 1;
                        }
                        int i2 = this.f1517c;
                        int i3 = (i - i2) + 1;
                        byte[] bArr = new byte[i3];
                        inputStream.skip(i2);
                        inputStream.read(bArr, 0, i3);
                        strEncodeToString = Base64.encodeToString(bArr, 2);
                        byteArrayOutputStream = null;
                    } else {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            try {
                                try {
                                    byte[] bArr2 = new byte[DHFile.BUF_SIZE];
                                    int i4 = inputStream.read(bArr2);
                                    if (i4 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i4);
                                } catch (Exception e) {
                                    e = e;
                                    Deprecated_JSUtil.execCallback(this.f1518d, this.f1519e, StringUtil.format(DOMException.JSON_ERROR_INFO, 13, e.getMessage()), JSUtil.ERROR, true, false);
                                    if (inputStream != 0) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    return jSONableString;
                                }
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                if (inputStream != 0) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                        throw th2;
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    throw th2;
                                }
                                byteArrayOutputStream.close();
                                throw th2;
                            }
                        }
                        strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    }
                    try {
                        jSONableString = JSONUtil.toJSONableString(strEncodeToString);
                        try {
                            inputStream.close();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        jSONableString = inputStream;
                        inputStream = jSONableString;
                        Throwable th22 = th;
                        if (inputStream != 0) {
                        }
                        if (byteArrayOutputStream != null) {
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    byteArrayOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                    jSONableString = inputStream;
                    inputStream = jSONableString;
                    Throwable th222 = th;
                    if (inputStream != 0) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                }
            } catch (Exception e6) {
                e = e6;
                inputStream = 0;
                byteArrayOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = null;
                inputStream = jSONableString;
                Throwable th2222 = th;
                if (inputStream != 0) {
                }
                if (byteArrayOutputStream != null) {
                }
            }
            return jSONableString;
        }
    }

    /* renamed from: b */
    private void m1610b(IWebview iWebview, String[] strArr, String str) {
        try {
            String str2 = strArr[0];
            if (!FileUtil.checkPathAccord(iWebview.getContext(), str2)) {
                m1601a(15, iWebview, str);
                return;
            }
            boolean zCheckPrivateDir = iWebview.obtainApp().checkPrivateDir(str2);
            int iIntValue = Integer.valueOf(strArr[2]).intValue();
            try {
                if (strArr[1] != null && !zCheckPrivateDir) {
                    AsyncTaskHandler.executeThreadTask(new C1737f(strArr, iWebview, str, iIntValue, str2));
                    return;
                }
                m1601a(4, iWebview, str);
            } catch (Exception unused) {
                m1601a(10, iWebview, str);
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: c */
    private String m1611c(String str) {
        if (str.startsWith(f1477a)) {
            return AbsoluteConst.MINI_SERVER_APP_WWW + str.substring(f1477a.length(), str.length());
        }
        if (str.startsWith(f1479c)) {
            return AbsoluteConst.MINI_SERVER_APP_DOC + str.substring(f1479c.length(), str.length());
        }
        if (str.startsWith(f1480d)) {
            return "_documents/" + str.substring(f1480d.length(), str.length());
        }
        if (!str.startsWith(f1481e)) {
            return null;
        }
        return "_downloads/" + str.substring(f1481e.length(), str.length());
    }

    /* renamed from: d */
    private String m1612d(String str) {
        boolean z;
        String strM1609b = m1609b(str);
        if (PdrUtil.isEmpty(strM1609b)) {
            strM1609b = String.valueOf(-1);
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (str.startsWith(f1477a)) {
                return String.valueOf(1);
            }
            if (str.startsWith(f1479c)) {
                return String.valueOf(2);
            }
            if (str.startsWith(f1480d)) {
                return String.valueOf(3);
            }
            if (str.startsWith(f1481e)) {
                return String.valueOf(4);
            }
        }
        return strM1609b;
    }

    /* renamed from: e */
    private boolean m1613e(String str) {
        return str.endsWith(BaseInfo.REL_PRIVATE_WWW_DIR) || str.endsWith(BaseInfo.REL_PUBLIC_DOCUMENTS_DIR) || str.endsWith(BaseInfo.REL_PUBLIC_DOWNLOADS_DIR) || str.endsWith(BaseInfo.REL_PRIVATE_DOC_DIR) || str.endsWith(AbsoluteConst.MINI_SERVER_APP_WWW) || str.endsWith("_documents/") || str.endsWith("_downloads/") || str.endsWith(AbsoluteConst.MINI_SERVER_APP_DOC);
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x005b  */
    @Override // io.dcloud.common.DHInterface.IFeature
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String execute(final IWebview iWebview, String str, String[] strArr) throws Throwable {
        char c;
        String strOptString;
        JSONObject jSONObjectM1615a;
        boolean zRenameTo;
        String str2;
        String str3;
        JSONObject jSONObjectM1617a;
        boolean z;
        String name;
        boolean z2;
        String strOptString2;
        Throwable th;
        JSONObject jSONObjectM1620a;
        String str4;
        FileOutputStream fileOutputStream;
        String str5;
        IWebview iWebview2;
        FileInputStream fileInputStream;
        String str6;
        char c2;
        JSONArray jSONArrayM1622b;
        boolean zOptBoolean;
        String strOptString3 = Md5Utils.ALGORITHM;
        final String str7 = strArr[0];
        IApp iAppObtainApp = iWebview.obtainFrameView().obtainApp();
        AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Io-" + str);
        boolean zIsOnAppRunningMode = iAppObtainApp.isOnAppRunningMode();
        f1477a = iAppObtainApp.getPathByType((byte) 0);
        f1478b = iAppObtainApp.getPathByType((byte) -1);
        boolean z3 = true;
        f1479c = iAppObtainApp.getPathByType((byte) 1);
        f1480d = iAppObtainApp.getPathByType((byte) 2);
        f1481e = iAppObtainApp.getPathByType((byte) 3);
        str.getClass();
        str.hashCode();
        switch (str.hashCode()) {
            case -1354714928:
                if (!str.equals("copyTo")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case -1224446278:
                if (str.equals("requestFileSystem")) {
                    c = 1;
                    break;
                }
                break;
            case -1068263892:
                if (str.equals("moveTo")) {
                    c = 2;
                    break;
                }
                break;
            case -1017341515:
                if (str.equals("readAsText")) {
                    c = 3;
                    break;
                }
                break;
            case -972189769:
                if (str.equals("getDirectory")) {
                    c = 4;
                    break;
                }
                break;
            case -941263860:
                if (str.equals("convertLocalFileSystemURL")) {
                    c = 5;
                    break;
                }
                break;
            case -934610812:
                if (str.equals(AbsoluteConst.XML_REMOVE)) {
                    c = 6;
                    break;
                }
                break;
            case -888091149:
                if (str.equals("getImageInfo")) {
                    c = 7;
                    break;
                }
                break;
            case -91542719:
                if (str.equals("getFileMetadata")) {
                    c = '\b';
                    break;
                }
                break;
            case -75538958:
                if (str.equals("getFile")) {
                    c = '\t';
                    break;
                }
                break;
            case 113399775:
                if (str.equals("write")) {
                    c = '\n';
                    break;
                }
                break;
            case 178260718:
                if (str.equals("getAudioInfo")) {
                    c = 11;
                    break;
                }
                break;
            case 324074165:
                if (str.equals("convertAbsoluteFileSystem")) {
                    c = '\f';
                    break;
                }
                break;
            case 529285085:
                if (str.equals("readAsDataURL")) {
                    c = '\r';
                    break;
                }
                break;
            case 676070354:
                if (str.equals("writeAsBinary")) {
                    c = 14;
                    break;
                }
                break;
            case 700591008:
                if (str.equals("getParent")) {
                    c = 15;
                    break;
                }
                break;
            case 1068167127:
                if (str.equals("readAsBase64")) {
                    c = 16;
                    break;
                }
                break;
            case 1323018515:
                if (str.equals("getVideoInfo")) {
                    c = 17;
                    break;
                }
                break;
            case 1342041536:
                if (str.equals("getFileInfo")) {
                    c = 18;
                    break;
                }
                break;
            case 1352737307:
                if (str.equals("removeRecursively")) {
                    c = 19;
                    break;
                }
                break;
            case 1572117509:
                if (str.equals("resolveLocalFileSystemURL")) {
                    c = 20;
                    break;
                }
                break;
            case 1627895973:
                if (str.equals("getMetadata")) {
                    c = 21;
                    break;
                }
                break;
            case 1852984678:
                if (str.equals("truncate")) {
                    c = 22;
                    break;
                }
                break;
            case 1963978266:
                if (str.equals("readEntries")) {
                    c = 23;
                    break;
                }
                break;
            case 2023226419:
                if (str.equals("chooseFile")) {
                    c = 24;
                    break;
                }
                break;
        }
        strOptString = "";
        InputStream inputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        switch (c) {
            case 0:
                String[] strArrM1608a = m1608a(iWebview, strArr, str7);
                if (strArrM1608a != null) {
                    String string = strArrM1608a[1];
                    if (string != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(strArrM1608a[1]);
                        String str8 = strArrM1608a[1];
                        String str9 = File.separator;
                        sb.append(str8.endsWith(str9) ? "" : str9);
                        string = sb.toString();
                    }
                    String str10 = string + strArrM1608a[2];
                    String str11 = strArrM1608a[0];
                    if (!FileUtil.checkPathAccord(iWebview.getContext(), str10, str11) && !FileUtil.isFilePathForPublic(iWebview.getContext(), str11)) {
                        m1601a(15, iWebview, str7);
                    } else if (iAppObtainApp.checkPrivateDir(str10)) {
                        m1601a(10, iWebview, str7);
                    } else {
                        try {
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        if (DHFile.isExist(str10) || (!DHFile.isExist(str11) ? DHFile.copyAssetsFile(str11, str10) : DHFile.copyFile(str11, str10) == 1)) {
                            m1601a(10, iWebview, str7);
                        } else {
                            JSUtil.execCallback(iWebview, str7, AbstractC1739a.m1618a(strArrM1608a[2], str10, iAppObtainApp.convert2RelPath(str10), new File(str10).isDirectory()), JSUtil.f931OK, false);
                        }
                    }
                }
                return null;
            case 1:
                try {
                    String[] strArrM1608a2 = m1608a(iWebview, strArr, str7);
                    if (strArrM1608a2 != null) {
                        int i = Integer.parseInt(strArrM1608a2[0]);
                        if (i == 1) {
                            jSONObjectM1615a = AbstractC1739a.m1615a("PRIVATE_WWW", 1, BaseInfo.REAL_PRIVATE_WWW_DIR, f1477a, BaseInfo.REL_PRIVATE_WWW_DIR);
                        } else if (i == 2) {
                            jSONObjectM1615a = AbstractC1739a.m1615a("PRIVATE_DOCUMENTS", 2, BaseInfo.REAL_PRIVATE_DOC_DIR, f1479c, BaseInfo.REL_PRIVATE_DOC_DIR);
                        } else if (i == 3) {
                            jSONObjectM1615a = AbstractC1739a.m1615a("PUBLIC_DOCUMENTS", 3, BaseInfo.REAL_PUBLIC_DOCUMENTS_DIR, f1480d, BaseInfo.REL_PUBLIC_DOCUMENTS_DIR);
                        } else if (i != 4) {
                            String str12 = DeviceInfo.sDeviceRootDir;
                            jSONObjectM1615a = AbstractC1739a.m1615a("PUBLIC_DEVICE_ROOT", 5, str12, str12, str12);
                        } else {
                            jSONObjectM1615a = AbstractC1739a.m1615a("PUBLIC_DOWNLOADS", 4, BaseInfo.REAL_PUBLIC_DOWNLOADS_DIR, f1481e, BaseInfo.REL_PUBLIC_DOWNLOADS_DIR);
                        }
                        JSUtil.execCallback(iWebview, str7, jSONObjectM1615a, JSUtil.f931OK, false);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    m1601a(10, iWebview, str7);
                }
                return null;
            case 2:
                String[] strArrM1608a3 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a3 != null) {
                    String strConvert2AbsFullPath = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strArrM1608a3[1] + strArrM1608a3[2]);
                    if (iAppObtainApp.checkPrivateDir(strArrM1608a3[0]) || iAppObtainApp.checkPrivateDir(strConvert2AbsFullPath)) {
                        m1601a(10, iWebview, str7);
                    } else {
                        String strConvert2AbsFullPath2 = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strArrM1608a3[0]);
                        if (FileUtil.checkPathAccord(iWebview.getContext(), strConvert2AbsFullPath, strConvert2AbsFullPath2)) {
                            File file = new File(strConvert2AbsFullPath2);
                            boolean zIsDirectory = file.isDirectory();
                            File file2 = new File(strConvert2AbsFullPath);
                            if (file2.exists()) {
                                zRenameTo = false;
                            } else {
                                File parentFile = file2.getParentFile();
                                if (!parentFile.exists()) {
                                    parentFile.mkdirs();
                                }
                                zRenameTo = file.renameTo(file2);
                            }
                            if (zRenameTo) {
                                JSUtil.execCallback(iWebview, str7, AbstractC1739a.m1618a(strArrM1608a3[2], strConvert2AbsFullPath, iAppObtainApp.convert2RelPath(strConvert2AbsFullPath), zIsDirectory), JSUtil.f931OK, false);
                            } else {
                                m1601a(10, iWebview, str7);
                            }
                        } else {
                            m1601a(15, iWebview, str7);
                        }
                    }
                }
                return null;
            case 3:
                String[] strArrM1608a4 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a4 != null) {
                    String str13 = strArrM1608a4[0];
                    if (FileUtil.checkPathAccord(iWebview.getContext(), str13)) {
                        boolean zCheckPrivateDir = iAppObtainApp.checkPrivateDir(str13);
                        String str14 = strArrM1608a4[1];
                        int i2 = PdrUtil.parseInt(strArrM1608a4[2], 0);
                        int i3 = PdrUtil.parseInt(strArrM1608a4[3], -1);
                        if (zCheckPrivateDir && zIsOnAppRunningMode) {
                            m1601a(10, iWebview, str7);
                        } else {
                            AsyncTaskHandler.executeThreadTask(new C1732a(str13, i3, i2, str14, iWebview, str7));
                        }
                    } else {
                        m1601a(15, iWebview, str7);
                    }
                }
                return null;
            case 4:
                String[] strArrM1608a5 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a5 != null) {
                    String str15 = strArrM1608a5[0];
                    if (str15 != null && !str15.endsWith("/")) {
                        strArrM1608a5[0] = strArrM1608a5[0] + "/";
                    }
                    String strConvert2AbsFullPath3 = iAppObtainApp.convert2AbsFullPath(strArrM1608a5[0], strArrM1608a5[1]);
                    if (!FileUtil.checkPathAccord(iWebview.getContext(), strConvert2AbsFullPath3)) {
                        m1601a(15, iWebview, str7);
                    } else {
                        if (strArrM1608a5[0] != null && (str2 = strArrM1608a5[1]) != null && str2.indexOf("../") != -1 && m1613e(strArrM1608a5[0])) {
                            m1601a(4, iWebview, str7);
                            return null;
                        }
                        if (!strConvert2AbsFullPath3.endsWith("/")) {
                            strConvert2AbsFullPath3 = strConvert2AbsFullPath3 + "/";
                        }
                        File file3 = new File(strConvert2AbsFullPath3);
                        try {
                            JSONObject jSONObject = new JSONObject(strArrM1608a5[2]);
                            boolean zOptBoolean2 = jSONObject.optBoolean("create");
                            boolean zOptBoolean3 = jSONObject.optBoolean("exclusive");
                            if (file3.exists()) {
                                if (zOptBoolean3 && zOptBoolean3) {
                                    m1601a(12, iWebview, str7);
                                }
                            } else {
                                if (!zOptBoolean2) {
                                    m1601a(14, iWebview, str7);
                                    return null;
                                }
                                byte bCreateNewFile = DHFile.createNewFile(strConvert2AbsFullPath3);
                                if (bCreateNewFile == -1 || (bCreateNewFile == -2 && zOptBoolean3)) {
                                    throw new RuntimeException();
                                }
                            }
                            JSUtil.execCallback(iWebview, str7, AbstractC1739a.m1618a(strArrM1608a5[1], strConvert2AbsFullPath3, iAppObtainApp.convert2RelPath(strConvert2AbsFullPath3), true), JSUtil.f931OK, false);
                        } catch (Exception unused) {
                            Logger.m893d("Not Found " + strConvert2AbsFullPath3);
                            m1601a(10, iWebview, str7);
                        }
                    }
                }
                return null;
            case 5:
                return Deprecated_JSUtil.wrapJsVar(iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strArr[0]), true);
            case 6:
                String[] strArrM1608a6 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a6 != null) {
                    String str16 = strArrM1608a6[0];
                    if (!FileUtil.checkPathAccord(iWebview.getContext(), str16)) {
                        m1601a(15, iWebview, str7);
                    } else {
                        if (iAppObtainApp.checkPrivateDir(str16)) {
                            m1601a(4, iWebview, str7);
                            return null;
                        }
                        if (new File(str16).delete()) {
                            JSUtil.execCallback(iWebview, str7, "", JSUtil.f931OK, false);
                        } else {
                            m1601a(10, iWebview, str7);
                        }
                    }
                }
                return null;
            case 7:
                String str17 = strArr[0];
                String str18 = strArr[1];
                if (!PdrUtil.isEmpty(str18)) {
                    if (PdrUtil.isNetPath(str18)) {
                        try {
                            if (strArr.length <= 2 || PdrUtil.isEmpty(strArr[2])) {
                                str3 = null;
                            } else {
                                String str19 = strArr[2];
                                if (!str19.endsWith("/")) {
                                    str19 = str19 + "/";
                                }
                                String downloadFilename = PdrUtil.getDownloadFilename(str18, "image/*", str18);
                                if (TextUtils.isEmpty(downloadFilename)) {
                                    downloadFilename = System.currentTimeMillis() + "_" + Math.abs(str18.hashCode());
                                }
                                str3 = iWebview.obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), str19) + downloadFilename;
                            }
                            Glide.with(iWebview.getContext()).asFile().load(str18).into((RequestBuilder<File>) new C1734c(str3, iWebview, str17));
                        } catch (Exception unused2) {
                            Deprecated_JSUtil.execCallback(iWebview, str17, DOMException.toJSON(13, "Failed to load resource"), JSUtil.ERROR, true, false);
                        }
                    } else {
                        String strConvert2AbsFullPath4 = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), str18);
                        if (FileUtil.checkPathAccord(iWebview.getContext(), strConvert2AbsFullPath4) || FileUtil.isFilePathForPublic(iWebview.getContext(), strConvert2AbsFullPath4)) {
                            if (strConvert2AbsFullPath4.startsWith("apps/")) {
                                strConvert2AbsFullPath4 = "/" + strConvert2AbsFullPath4;
                            }
                            if (strConvert2AbsFullPath4.startsWith("/android_asset/")) {
                                strConvert2AbsFullPath4 = strConvert2AbsFullPath4.replace("/android_asset", "");
                            } else if (strConvert2AbsFullPath4.startsWith("android_asset/")) {
                                strConvert2AbsFullPath4 = strConvert2AbsFullPath4.replace("android_asset", "");
                            }
                            String strCheckPrivateDirAndCopy2Temp = iAppObtainApp.checkPrivateDirAndCopy2Temp(strConvert2AbsFullPath4);
                            if (new File(strCheckPrivateDirAndCopy2Temp).exists()) {
                                m1606a(strCheckPrivateDirAndCopy2Temp, iWebview, str17);
                            } else {
                                m1601a(14, iWebview, str7);
                            }
                        } else {
                            m1601a(15, iWebview, str7);
                        }
                    }
                }
                return null;
            case '\b':
                String[] strArrM1608a7 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a7 != null) {
                    String str20 = strArrM1608a7[0];
                    if (!FileUtil.checkPathAccord(iWebview.getContext(), str20) && !FileUtil.isFilePathForPublic(iWebview.getContext(), str20)) {
                        m1601a(15, iWebview, str7);
                    } else if (iAppObtainApp.checkPrivateDir(str20) && zIsOnAppRunningMode) {
                        jSONObjectM1617a = null;
                        z = false;
                        if (z) {
                        }
                    } else {
                        try {
                            jSONObjectM1617a = AbstractC1739a.m1617a(str20, m1612d(str20));
                            z = true;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        if (z) {
                            m1601a(10, iWebview, str7);
                        } else {
                            JSUtil.execCallback(iWebview, str7, jSONObjectM1617a, JSUtil.f931OK, false);
                        }
                    }
                }
                return null;
            case '\t':
                String[] strArrM1608a8 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a8 != null) {
                    String strConvert2AbsFullPath5 = iAppObtainApp.convert2AbsFullPath(strArrM1608a8[0], strArrM1608a8[1]);
                    if (FileUtil.checkPathAccord(iWebview.getContext(), strConvert2AbsFullPath5)) {
                        File file4 = new File(strConvert2AbsFullPath5);
                        try {
                            JSONObject jSONObject2 = new JSONObject(strArrM1608a8[2]);
                            String str21 = strArrM1608a8[1];
                            boolean zOptBoolean4 = jSONObject2.optBoolean("create");
                            boolean zOptBoolean5 = jSONObject2.optBoolean("exclusive");
                            if (file4.exists()) {
                                if (zOptBoolean4 && zOptBoolean5) {
                                    m1601a(12, iWebview, str7);
                                    return null;
                                }
                                name = file4.getName();
                            } else {
                                if (!zOptBoolean4) {
                                    m1601a(14, iWebview, str7);
                                    return null;
                                }
                                byte bCreateNewFile2 = DHFile.createNewFile(file4);
                                name = file4.getName();
                                if (bCreateNewFile2 == -1 || (bCreateNewFile2 == -2 && zOptBoolean5)) {
                                    throw new RuntimeException();
                                }
                            }
                            JSUtil.execCallback(iWebview, str7, AbstractC1739a.m1618a(name, strConvert2AbsFullPath5, iAppObtainApp.convert2RelPath(strConvert2AbsFullPath5), false), JSUtil.f931OK, false);
                        } catch (Exception unused3) {
                            m1601a(10, iWebview, str7);
                        }
                    } else {
                        m1601a(15, iWebview, str7);
                    }
                }
                return null;
            case '\n':
                IWebview iWebview3 = iWebview;
                try {
                    String[] strArrM1608a9 = m1608a(iWebview3, strArr, str7);
                    if (strArrM1608a9 != null) {
                        String str22 = strArrM1608a9[0];
                        if (FileUtil.checkPathAccord(iWebview3.getContext(), str22)) {
                            boolean zCheckPrivateDir2 = iAppObtainApp.checkPrivateDir(str22);
                            int iIntValue = Integer.valueOf(strArrM1608a9[2]).intValue();
                            String str23 = strArrM1608a9[1];
                            if (str23 != null && !zCheckPrivateDir2) {
                                DHFile.writeFile(str23.getBytes(), iIntValue, str22);
                                try {
                                    JSUtil.execCallback(iWebview3, str7, r0.length, JSUtil.f931OK, false);
                                } catch (Exception unused4) {
                                    str7 = str7;
                                    iWebview3 = iWebview3;
                                    m1601a(10, iWebview3, str7);
                                    return null;
                                }
                            }
                            m1601a(4, iWebview3, str7);
                            return null;
                        }
                        m1601a(15, iWebview3, str7);
                    }
                } catch (Exception unused5) {
                }
                return null;
            case 11:
            case 17:
                String str24 = strArr[0];
                try {
                    strOptString = new JSONObject(strArr[1]).optString("filePath");
                } catch (JSONException unused6) {
                }
                m1607a(strOptString, str24, iWebview, str);
                return null;
            case '\f':
                return Deprecated_JSUtil.wrapJsVar(iAppObtainApp.convert2RelPath(strArr[0]), true);
            case '\r':
                String[] strArrM1608a10 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a10 != null) {
                    String str25 = strArrM1608a10[0];
                    if (FileUtil.checkPathAccord(iWebview.getContext(), str25)) {
                        boolean zCheckPrivateDir3 = iAppObtainApp.checkPrivateDir(str25);
                        int i4 = PdrUtil.parseInt(strArrM1608a10[1], 0);
                        int i5 = PdrUtil.parseInt(strArrM1608a10[2], -1);
                        if (zCheckPrivateDir3 && zIsOnAppRunningMode) {
                            m1601a(10, iWebview, str7);
                        } else {
                            AsyncTaskHandler.executeThreadTask(new C1733b(str25, i5, i4, iWebview, str7));
                        }
                    } else {
                        m1601a(15, iWebview, str7);
                    }
                }
                return null;
            case 14:
                String[] strArrM1608a11 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a11 != null) {
                    m1610b(iWebview, strArrM1608a11, str7);
                }
                return null;
            case 15:
                String[] strArrM1608a12 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a12 != null) {
                    String str26 = strArrM1608a12[0];
                    if (!FileUtil.checkPathAccord(iWebview.getContext(), str26) && !FileUtil.isFilePathForPublic(iWebview.getContext(), str26)) {
                        m1601a(15, iWebview, str7);
                    } else {
                        if (str26 != null && m1613e(str26)) {
                            m1601a(4, iWebview, str7);
                            return null;
                        }
                        File file5 = new File(str26);
                        if (file5.exists()) {
                            String parent = file5.getParent();
                            JSUtil.execCallback(iWebview, str7, AbstractC1739a.m1618a(file5.getParentFile().getName(), parent, iAppObtainApp.convert2RelPath(parent), true), JSUtil.f931OK, false);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            m1601a(10, iWebview, str7);
                        }
                    }
                }
                return null;
            case 16:
                String[] strArrM1608a13 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a13 != null) {
                    m1602a(iWebview, iAppObtainApp, strArrM1608a13, str7);
                }
                return null;
            case 18:
                final String str27 = strArr[0];
                try {
                    JSONObject jSONObject3 = new JSONObject(strArr[1]);
                    strOptString2 = jSONObject3.optString("filePath");
                    try {
                        strOptString3 = jSONObject3.optString("digestAlgorithm", Md5Utils.ALGORITHM);
                    } catch (JSONException unused7) {
                    }
                } catch (JSONException unused8) {
                    strOptString2 = "";
                }
                if (!PdrUtil.isEmpty(strOptString2) && !PdrUtil.isNetPath(strOptString2)) {
                    final String strConvert2AbsFullPath6 = iWebview.obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), strOptString2);
                    try {
                        if (strConvert2AbsFullPath6.startsWith("content://")) {
                            try {
                                InputStream inputStreamOpenInputStream = iWebview.getActivity().getContentResolver().openInputStream(Uri.parse(strConvert2AbsFullPath6));
                                try {
                                    try {
                                        try {
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (IOException e4) {
                                        e4.printStackTrace();
                                    }
                                    if (inputStreamOpenInputStream == null) {
                                        m1601a(14, iWebview, str7);
                                        if (inputStreamOpenInputStream != null) {
                                            inputStreamOpenInputStream.close();
                                        }
                                    } else {
                                        final int iAvailable = inputStreamOpenInputStream.available();
                                        try {
                                            inputStreamOpenInputStream.close();
                                        } catch (Exception unused9) {
                                        }
                                        final String str28 = strOptString3;
                                        try {
                                            ThreadPool.self().addThreadTask(new Runnable() { // from class: io.dcloud.js.file.FileFeatureImpl$$ExternalSyntheticLambda2
                                                @Override // java.lang.Runnable
                                                public final void run() throws IOException {
                                                    this.f$0.m1603a(iWebview, strConvert2AbsFullPath6, str28, iAvailable, str27, str7);
                                                }
                                            });
                                            inputStreamOpenInputStream.close();
                                        } catch (IOException e5) {
                                            e = e5;
                                            throw new RuntimeException(e);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            th = th;
                                            inputStream = inputStreamOpenInputStream;
                                            if (inputStream == null) {
                                                throw th;
                                            }
                                            try {
                                                inputStream.close();
                                                throw th;
                                            } catch (IOException e6) {
                                                e6.printStackTrace();
                                                throw th;
                                            }
                                        }
                                    }
                                } catch (IOException e7) {
                                    e = e7;
                                }
                            } catch (IOException e8) {
                                e = e8;
                            }
                        } else {
                            String str29 = strOptString3;
                            if (FileUtil.checkPathAccord(iWebview.getContext(), strOptString2) || FileUtil.isFilePathForPublic(iWebview.getContext(), strOptString2)) {
                                if (strConvert2AbsFullPath6.startsWith("apps/")) {
                                    strConvert2AbsFullPath6 = "/" + strConvert2AbsFullPath6;
                                }
                                if (strConvert2AbsFullPath6.startsWith("/android_asset/")) {
                                    strConvert2AbsFullPath6 = strConvert2AbsFullPath6.replace("/android_asset", "");
                                } else if (strConvert2AbsFullPath6.startsWith("android_asset/")) {
                                    strConvert2AbsFullPath6 = strConvert2AbsFullPath6.replace("android_asset", "");
                                }
                                File file6 = new File(iAppObtainApp.checkPrivateDirAndCopy2Temp(strConvert2AbsFullPath6));
                                if (file6.exists()) {
                                    ThreadPool.self().addThreadTask(new RunnableC1735d(file6, str29, iWebview, str27));
                                } else {
                                    Deprecated_JSUtil.execCallback(iWebview, str27, StringUtil.format(DOMException.JSON_ERROR_INFO, -4, DOMException.MSG_FILE_NOT_EXIST), JSUtil.ERROR, true, false);
                                }
                            } else {
                                m1601a(15, iWebview, str7);
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return null;
            case 19:
                String[] strArrM1608a14 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a14 == null || JSUtil.checkOperateDirErrorAndCallback(iWebview, str7, strArrM1608a14[0])) {
                    return null;
                }
                String str30 = strArrM1608a14[0];
                if (FileUtil.checkPathAccord(iWebview.getContext(), str30)) {
                    File file7 = new File(str30);
                    if (file7.isDirectory()) {
                        try {
                            String strValueOf = String.valueOf(System.currentTimeMillis());
                            DHFile.rename(file7.getAbsolutePath() + "/", strValueOf);
                            file7 = new File(file7.getParent() + "/" + strValueOf);
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    if (DHFile.delete(file7)) {
                        JSUtil.execCallback(iWebview, str7, "", JSUtil.f931OK, false);
                    } else {
                        m1601a(10, iWebview, str7);
                    }
                } else {
                    m1601a(15, iWebview, str7);
                }
                return null;
            case 20:
                try {
                    String[] strArrM1608a15 = m1608a(iWebview, strArr, str7);
                    if (strArrM1608a15 != null) {
                        boolean zM1613e = m1613e(strArrM1608a15[0]);
                        boolean z4 = zM1613e && iAppObtainApp.isOnAppRunningMode() && iAppObtainApp.checkPrivateDir(strArrM1608a15[0]);
                        String strConvert2AbsFullPath7 = iAppObtainApp.convert2AbsFullPath(iWebview.obtainFullUrl(), strArrM1608a15[0]);
                        if (z4) {
                            JSONObject jSONObjectM1600a = m1600a(strConvert2AbsFullPath7);
                            JSUtil.execCallback(iWebview, str7, AbstractC1739a.m1619a(BaseInfo.REL_PRIVATE_WWW_DIR, strConvert2AbsFullPath7, true, BaseInfo.REL_PRIVATE_WWW_DIR, jSONObjectM1600a.optString("fsName"), jSONObjectM1600a.optInt("type"), jSONObjectM1600a.optJSONObject("fsRoot")), JSUtil.f931OK, false);
                        } else {
                            File file8 = new File(strConvert2AbsFullPath7);
                            boolean zExists = file8.exists();
                            if (!zExists && zM1613e) {
                                try {
                                    File parentFile2 = file8.getParentFile();
                                    if (!parentFile2.exists()) {
                                        parentFile2.mkdirs();
                                    }
                                    zExists = 1 == DHFile.createNewFile(DHFile.createFileHandler(strConvert2AbsFullPath7));
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                            }
                            if (zExists) {
                                JSONObject jSONObjectM1600a2 = m1600a(strConvert2AbsFullPath7);
                                JSUtil.execCallback(iWebview, str7, AbstractC1739a.m1619a(file8.getName(), strConvert2AbsFullPath7, file8.isDirectory(), strArrM1608a15[0], jSONObjectM1600a2.optString("fsName"), jSONObjectM1600a2.optInt("type"), jSONObjectM1600a2.optJSONObject("fsRoot")), JSUtil.f931OK, false);
                            } else {
                                m1601a(14, iWebview, str7);
                            }
                        }
                    }
                } catch (JSONException unused10) {
                    m1601a(10, iWebview, str7);
                }
                return null;
            case 21:
                boolean z5 = true;
                String[] strArrM1608a16 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a16 != null) {
                    String str31 = strArrM1608a16[0];
                    if (!FileUtil.checkPathAccord(iWebview.getContext(), str31) && !FileUtil.isFilePathForPublic(iWebview.getContext(), str31)) {
                        m1601a(15, iWebview, str7);
                    } else if (iAppObtainApp.checkPrivateDir(str31) && zIsOnAppRunningMode) {
                        jSONObjectM1620a = null;
                        z5 = false;
                        if (z5) {
                        }
                    } else {
                        try {
                            jSONObjectM1620a = AbstractC1739a.m1620a(str31, (strArrM1608a16.length == 2 && (str4 = strArrM1608a16[1]) != null && str4.equalsIgnoreCase(AbsoluteConst.TRUE)) ? Boolean.parseBoolean(strArrM1608a16[1]) : false);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        if (z5) {
                            m1601a(10, iWebview, str7);
                        } else {
                            JSUtil.execCallback(iWebview, str7, jSONObjectM1620a, JSUtil.f931OK, false);
                        }
                    }
                }
                return null;
            case 22:
                String[] strArrM1608a17 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a17 != null) {
                    try {
                        str6 = strArrM1608a17[0];
                    } catch (Exception e12) {
                        e = e12;
                        str5 = str7;
                        iWebview2 = iWebview;
                        fileInputStream = null;
                        fileOutputStream = null;
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = null;
                        fileInputStream = fileInputStream2;
                        fileOutputStream2 = fileOutputStream;
                        IOUtil.close(fileInputStream);
                        IOUtil.close(fileOutputStream2);
                        throw th;
                    }
                    if (FileUtil.checkPathAccord(iWebview.getContext(), str6)) {
                        File file9 = new File(str6);
                        fileInputStream = new FileInputStream(file9);
                        try {
                            File file10 = new File(file9.getParent() + "/" + (System.currentTimeMillis() + file9.getName()));
                            fileOutputStream = new FileOutputStream(file10);
                            try {
                                try {
                                    int i6 = Integer.parseInt(strArrM1608a17[1]);
                                    int i7 = Integer.parseInt(strArrM1608a17[2]);
                                    byte[] bArr = new byte[Math.min(i7 + i6, 10240)];
                                    int i8 = 0;
                                    while (true) {
                                        int i9 = fileInputStream.read(bArr);
                                        if (i9 != -1) {
                                            c2 = 1;
                                            int iMin = Math.min(i6 - i8, i9 - i7);
                                            if (iMin > 0) {
                                                fileOutputStream.write(bArr, i7, iMin);
                                                i8 += iMin;
                                            }
                                            if (i8 < i6) {
                                                i7 = i7 > 0 ? i7 - i9 : 0;
                                            }
                                        } else {
                                            c2 = 1;
                                        }
                                    }
                                    file9.delete();
                                    file10.renameTo(file9);
                                } catch (Throwable th6) {
                                    th = th6;
                                    fileOutputStream2 = fileOutputStream;
                                    IOUtil.close(fileInputStream);
                                    IOUtil.close(fileOutputStream2);
                                    throw th;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                str5 = str7;
                                iWebview2 = iWebview;
                            }
                            try {
                                Deprecated_JSUtil.execCallback(iWebview, str7, strArrM1608a17[c2], JSUtil.f931OK, true, false);
                            } catch (Exception e14) {
                                e = e14;
                                iWebview2 = iWebview;
                                str5 = str7;
                                try {
                                    e.printStackTrace();
                                    m1601a(10, iWebview2, str5);
                                    IOUtil.close(fileInputStream);
                                    IOUtil.close(fileOutputStream);
                                    return null;
                                } catch (Throwable th7) {
                                    th = th7;
                                    fileInputStream2 = fileInputStream;
                                    fileInputStream = fileInputStream2;
                                    fileOutputStream2 = fileOutputStream;
                                    IOUtil.close(fileInputStream);
                                    IOUtil.close(fileOutputStream2);
                                    throw th;
                                }
                            }
                        } catch (Exception e15) {
                            e = e15;
                            str5 = str7;
                            iWebview2 = iWebview;
                            fileOutputStream = null;
                        } catch (Throwable th8) {
                            th = th8;
                            IOUtil.close(fileInputStream);
                            IOUtil.close(fileOutputStream2);
                            throw th;
                        }
                        IOUtil.close(fileInputStream);
                        IOUtil.close(fileOutputStream);
                    } else {
                        m1601a(15, iWebview, str7);
                        IOUtil.close((InputStream) null);
                        IOUtil.close((OutputStream) null);
                    }
                }
                return null;
            case 23:
                String[] strArrM1608a18 = m1608a(iWebview, strArr, str7);
                if (strArrM1608a18 != null) {
                    String str32 = strArrM1608a18[0];
                    if (!FileUtil.checkPathAccord(iWebview.getContext(), str32) && FileUtil.getPathForPublicType(str32) == null) {
                        m1601a(15, iWebview, str7);
                    } else if (iAppObtainApp.checkPrivateDir(str32) && zIsOnAppRunningMode) {
                        jSONArrayM1622b = null;
                        z3 = false;
                        if (z3) {
                        }
                    } else {
                        try {
                            jSONArrayM1622b = AbstractC1739a.m1622b(str32, iAppObtainApp.convert2RelPath(str32));
                        } catch (Exception e16) {
                            e16.printStackTrace();
                        }
                        if (z3) {
                            m1601a(10, iWebview, str7);
                        } else {
                            JSUtil.execCallback(iWebview, str7, jSONArrayM1622b, JSUtil.f931OK, false);
                        }
                    }
                }
                return null;
            case 24:
                String str33 = strArr[0];
                if (strArr.length <= 1 || !PdrUtil.isEmpty(strArr[1])) {
                    zOptBoolean = false;
                    int requestCode = PermissionUtil.getRequestCode();
                    iAppObtainApp.registerSysEventListener(new C1736e(requestCode, iAppObtainApp, iWebview, str33), ISysEventListener.SysEventType.onActivityResult);
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    if (zOptBoolean) {
                        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                    } else {
                        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    }
                    intent.setType("*/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    iWebview.getActivity().startActivityForResult(intent, requestCode);
                } else {
                    try {
                        zOptBoolean = new JSONObject(strArr[1]).optBoolean("multiple", false);
                    } catch (Exception e17) {
                        e17.printStackTrace();
                    }
                    int requestCode2 = PermissionUtil.getRequestCode();
                    iAppObtainApp.registerSysEventListener(new C1736e(requestCode2, iAppObtainApp, iWebview, str33), ISysEventListener.SysEventType.onActivityResult);
                    Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                    if (zOptBoolean) {
                    }
                    intent2.setType("*/*");
                    intent2.addCategory("android.intent.category.OPENABLE");
                    iWebview.getActivity().startActivityForResult(intent2, requestCode2);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m1603a(IWebview iWebview, String str, String str2, int i, String str3, String str4) throws IOException {
        IWebview iWebview2;
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = iWebview.getActivity().getContentResolver().openInputStream(Uri.parse(str));
                String strMd5 = Md5Utils.md5(inputStreamOpenInputStream, str2);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(AbsoluteConst.JSON_KEY_SIZE, i);
                    if (strMd5 != null) {
                        jSONObject.put(Constants.CodeCache.BANNER_DIGEST, strMd5.toUpperCase(Locale.US));
                    }
                } catch (JSONException unused) {
                }
                iWebview2 = iWebview;
                try {
                    Deprecated_JSUtil.execCallback(iWebview2, str3, jSONObject.toString(), JSUtil.f931OK, true, false);
                    if (inputStreamOpenInputStream == null) {
                        return;
                    }
                } catch (FileNotFoundException unused2) {
                    m1601a(15, iWebview2, str4);
                    if (inputStreamOpenInputStream == null) {
                        return;
                    }
                    inputStreamOpenInputStream.close();
                }
            } catch (FileNotFoundException unused3) {
                iWebview2 = iWebview;
            }
            try {
                inputStreamOpenInputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                    throw th;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private void m1602a(IWebview iWebview, IApp iApp, String[] strArr, String str) {
        String str2 = strArr[0];
        if (!FileUtil.checkPathAccord(iWebview.getContext(), str2)) {
            m1601a(15, iWebview, str);
            return;
        }
        boolean zCheckPrivateDir = iApp.checkPrivateDir(str2);
        int i = PdrUtil.parseInt(strArr[1], 0);
        int i2 = PdrUtil.parseInt(strArr[2], -1);
        if (zCheckPrivateDir && iApp.isOnAppRunningMode()) {
            m1601a(10, iWebview, str);
        } else {
            AsyncTaskHandler.executeThreadTask(new C1738g(str2, i2, i, iWebview, str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025b A[Catch: Exception -> 0x02a4, TryCatch #9 {Exception -> 0x02a4, blocks: (B:29:0x00bb, B:31:0x00ca, B:38:0x00f1, B:40:0x0118, B:43:0x0120, B:48:0x012f, B:55:0x0165, B:58:0x016d, B:66:0x018d, B:72:0x01a8, B:75:0x01b6, B:77:0x01c5, B:81:0x01db, B:83:0x01e1, B:78:0x01c9, B:80:0x01d3, B:91:0x0218, B:108:0x024a, B:110:0x025b, B:111:0x0260, B:117:0x0294, B:98:0x022b, B:101:0x0234, B:104:0x023f, B:70:0x0196, B:68:0x0192, B:69:0x0195, B:71:0x019b, B:32:0x00ce, B:34:0x00d4, B:35:0x00e0, B:37:0x00ea, B:60:0x017f, B:65:0x018a), top: B:150:0x00bb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x026c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1607a(String str, String str2, IWebview iWebview, String str3) throws JSONException, IOException, SecurityException, IllegalArgumentException {
        float f;
        int i;
        String str4;
        String strExtractMetadata;
        String strExtractMetadata2;
        if (PdrUtil.isEmpty(str) || PdrUtil.isNetPath(str)) {
            return;
        }
        String strConvert2AbsFullPath = iWebview.obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), str);
        if (strConvert2AbsFullPath.startsWith("apps/")) {
            strConvert2AbsFullPath = "/" + strConvert2AbsFullPath;
        }
        if (strConvert2AbsFullPath.startsWith("/android_asset/")) {
            strConvert2AbsFullPath = strConvert2AbsFullPath.replace("/android_asset", "");
        } else if (strConvert2AbsFullPath.startsWith("android_asset/")) {
            strConvert2AbsFullPath = strConvert2AbsFullPath.replace("android_asset", "");
        }
        String strCheckPrivateDirAndCopy2Temp = iWebview.obtainApp().checkPrivateDirAndCopy2Temp(strConvert2AbsFullPath);
        if (!strCheckPrivateDirAndCopy2Temp.startsWith("content://")) {
            if (!FileUtil.checkPathAccord(iWebview.getContext(), strCheckPrivateDirAndCopy2Temp) && !FileUtil.isFilePathForPublic(iWebview.getContext(), strCheckPrivateDirAndCopy2Temp)) {
                m1601a(15, iWebview, str2);
                return;
            } else if (!new File(strCheckPrivateDirAndCopy2Temp).exists()) {
                Deprecated_JSUtil.execCallback(iWebview, str2, StringUtil.format(DOMException.JSON_ERROR_INFO, -4, DOMException.MSG_FILE_NOT_EXIST), JSUtil.ERROR, true, false);
                return;
            }
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            if (FileUtil.checkPrivatePath(iWebview.getContext(), strCheckPrivateDirAndCopy2Temp)) {
                mediaMetadataRetriever.setDataSource(strCheckPrivateDirAndCopy2Temp);
            } else if (strCheckPrivateDirAndCopy2Temp.startsWith("content://")) {
                mediaMetadataRetriever.setDataSource(iWebview.getContext(), Uri.parse(strCheckPrivateDirAndCopy2Temp));
            } else {
                Uri videoFileUri = FileUtil.getVideoFileUri(iWebview.getContext(), strCheckPrivateDirAndCopy2Temp);
                if (videoFileUri != null) {
                    mediaMetadataRetriever.setDataSource(iWebview.getContext(), videoFileUri);
                }
            }
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(18);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(19);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(24);
            JSONObject jSONObject = new JSONObject();
            if (str3.equals("getVideoInfo")) {
                if ("90".equals(strExtractMetadata6) || "270".equals(strExtractMetadata6)) {
                    strExtractMetadata5 = strExtractMetadata4;
                    strExtractMetadata4 = strExtractMetadata5;
                }
                if (strExtractMetadata4 == null || strExtractMetadata5 == null) {
                    f = 1000.0f;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(strExtractMetadata4);
                    f = 1000.0f;
                    sb.append("*");
                    sb.append(strExtractMetadata5);
                    jSONObject.put("resolution", sb.toString());
                }
                if (strExtractMetadata4 != null) {
                    try {
                        jSONObject.put("width", Float.parseFloat(strExtractMetadata4));
                    } catch (Exception unused) {
                    }
                }
                if (strExtractMetadata5 != null) {
                    jSONObject.put("height", Float.parseFloat(strExtractMetadata5));
                }
                if (strCheckPrivateDirAndCopy2Temp.startsWith("content://")) {
                    InputStream inputStreamOpenInputStream = iWebview.getContext().getContentResolver().openInputStream(Uri.parse(strCheckPrivateDirAndCopy2Temp));
                    if (inputStreamOpenInputStream != null) {
                        try {
                            try {
                                jSONObject.put(AbsoluteConst.JSON_KEY_SIZE, inputStreamOpenInputStream.available());
                            } catch (IOException unused2) {
                                jSONObject.put(AbsoluteConst.JSON_KEY_SIZE, 0);
                            }
                            i = 0;
                        } finally {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                    } else {
                        i = 0;
                        jSONObject.put(AbsoluteConst.JSON_KEY_SIZE, 0);
                    }
                } else {
                    i = 0;
                    jSONObject.put(AbsoluteConst.JSON_KEY_SIZE, new File(strCheckPrivateDirAndCopy2Temp).length());
                }
                if (TextUtils.isEmpty(mediaMetadataRetriever.extractMetadata(32))) {
                    MediaExtractor mediaExtractor = new MediaExtractor();
                    if (FileUtil.checkPrivatePath(iWebview.getContext(), strCheckPrivateDirAndCopy2Temp)) {
                        mediaExtractor.setDataSource(strCheckPrivateDirAndCopy2Temp);
                    } else {
                        Uri videoFileUri2 = FileUtil.getVideoFileUri(iWebview.getContext(), strCheckPrivateDirAndCopy2Temp);
                        if (videoFileUri2 != null) {
                            mediaExtractor.setDataSource(iWebview.getContext(), videoFileUri2, (Map<String, String>) null);
                        }
                    }
                    int trackCount = mediaExtractor.getTrackCount();
                    while (i < trackCount) {
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                        try {
                            String string = trackFormat.getString("mime");
                            if (!TextUtils.isEmpty(string) && string.startsWith("video/")) {
                                jSONObject.put("fps", trackFormat.getInteger("frame-rate"));
                            }
                        } catch (Exception unused4) {
                        }
                        i++;
                    }
                } else {
                    try {
                        jSONObject.put("fps", Math.ceil((Float.parseFloat(r2) / Float.parseFloat(strExtractMetadata3)) * f));
                    } catch (Exception unused5) {
                    }
                }
                int iHashCode = strExtractMetadata6.hashCode();
                if (iHashCode == 1815) {
                    if (strExtractMetadata6.equals("90")) {
                        str4 = "right";
                    }
                    jSONObject.put("orientation", str4);
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                    if (!TextUtils.isEmpty(strExtractMetadata)) {
                    }
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(20);
                    if (!TextUtils.isEmpty(strExtractMetadata2)) {
                    }
                } else if (iHashCode == 48873) {
                    if (strExtractMetadata6.equals("180")) {
                        str4 = "down";
                    }
                    jSONObject.put("orientation", str4);
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                    if (!TextUtils.isEmpty(strExtractMetadata)) {
                    }
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(20);
                    if (!TextUtils.isEmpty(strExtractMetadata2)) {
                    }
                } else {
                    if (iHashCode == 49803 && strExtractMetadata6.equals("270")) {
                        str4 = "left";
                    } else {
                        str4 = "up";
                    }
                    jSONObject.put("orientation", str4);
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                    if (!TextUtils.isEmpty(strExtractMetadata)) {
                        jSONObject.put("type", strExtractMetadata);
                    }
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(20);
                    if (!TextUtils.isEmpty(strExtractMetadata2)) {
                        try {
                            jSONObject.put("bitrate", Integer.valueOf(Integer.parseInt(strExtractMetadata2) / 1000));
                        } catch (Exception unused6) {
                        }
                    }
                }
            } else {
                f = 1000.0f;
            }
            try {
                jSONObject.put("duration", BigDecimal.valueOf(Float.parseFloat(strExtractMetadata3) / f).setScale(2, 4));
            } catch (Exception unused7) {
            }
            Deprecated_JSUtil.execCallback(iWebview, str2, jSONObject.toString(), JSUtil.f931OK, true, false);
        } catch (Exception e) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("code", 13);
                jSONObject2.put("message", e.getMessage());
            } catch (JSONException unused8) {
            }
            Deprecated_JSUtil.execCallback(iWebview, str2, jSONObject2.toString(), JSUtil.ERROR, true, false);
        }
    }

    /* renamed from: b */
    public static String m1609b(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    /* renamed from: a */
    private JSONObject m1600a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str.startsWith(f1477a)) {
            jSONObject.put("type", 1);
            jSONObject.put("fsName", "PRIVATE_WWW");
            jSONObject.put("fsRoot", AbstractC1739a.m1618a("PRIVATE_WWW", f1477a, m1611c(str), true));
            return jSONObject;
        }
        if (str.startsWith(f1479c)) {
            jSONObject.put("type", 2);
            jSONObject.put("fsName", "PRIVATE_DOCUMENTS");
            jSONObject.put("fsRoot", AbstractC1739a.m1618a("PRIVATE_DOCUMENTS", f1479c, m1611c(str), true));
            return jSONObject;
        }
        if (str.startsWith(f1480d)) {
            jSONObject.put("type", 3);
            jSONObject.put("fsName", "PUBLIC_DOCUMENTS");
            jSONObject.put("fsRoot", AbstractC1739a.m1618a("PUBLIC_DOCUMENTS", f1480d, m1611c(str), true));
            return jSONObject;
        }
        if (str.startsWith(f1481e)) {
            jSONObject.put("type", 4);
            jSONObject.put("fsName", "PUBLIC_DOWNLOADS");
            jSONObject.put("fsRoot", AbstractC1739a.m1618a("PUBLIC_DOWNLOADS", f1481e, m1611c(str), true));
            return jSONObject;
        }
        if (str.startsWith(f1478b)) {
            jSONObject.put("type", 1);
            jSONObject.put("fsName", "PRIVATE_WWW");
            jSONObject.put("fsRoot", AbstractC1739a.m1618a("PRIVATE_WWW", f1478b, m1611c(str), true));
            return jSONObject;
        }
        if (PdrUtil.isDeviceRootDir(str)) {
            jSONObject.put("type", 5);
            jSONObject.put("fsName", "PUBLIC_DEVICE_ROOT");
            jSONObject.put("fsRoot", AbstractC1739a.m1618a("PUBLIC_DEVICE_ROOT", DeviceInfo.sDeviceRootDir, m1611c(str), true));
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1601a(int i, IWebview iWebview, String str) {
        Deprecated_JSUtil.execCallback(iWebview, str, m1599a(iWebview.getContext(), i), JSUtil.ERROR, true, false);
    }

    /* renamed from: a */
    private String m1599a(Context context, int i) {
        switch (i) {
            case 1:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_file_not_found));
            case 2:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_without_authorization));
            case 3:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_common_cancel));
            case 4:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_file_not_read));
            case 5:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_coding_error));
            case 6:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_no_modification_allowed));
            case 7:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_invalid_state));
            case 8:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_grammar_mistakes));
            case 9:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_invalid_modification));
            case 10:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_perform_error));
            case 11:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_type_mismatch));
            case 12:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_path_exists));
            case 13:
            default:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_unknown_error));
            case 14:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), context.getString(C1271R.string.dcloud_io_path_not_exist));
            case 15:
                return StringUtil.format(DOMException.JSON_ERROR_INFO, Integer.valueOf(i), DOMException.MSG_PATH_NOT_PRIVATE_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[Catch: IOException -> 0x0116, JSONException -> 0x011a, TRY_ENTER, TryCatch #3 {IOException -> 0x0116, blocks: (B:4:0x000d, B:17:0x0055, B:22:0x006f, B:53:0x00d5, B:57:0x0109, B:56:0x0103, B:16:0x0049), top: B:76:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1606a(String str, IWebview iWebview, String str2) throws JSONException, IOException {
        String str3;
        JSONException jSONException;
        String attribute;
        JSONObject jSONObject;
        String str4;
        String str5;
        try {
            try {
            } catch (IOException e) {
                e = e;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                String str6 = null;
                if (!FileUtil.checkPrivatePath(iWebview.getContext(), str)) {
                    try {
                        if (Build.VERSION.SDK_INT >= 24) {
                            InputStream fileInputStream = FileUtil.getFileInputStream(iWebview.getContext(), str);
                            if (fileInputStream != null) {
                                BitmapFactory.decodeStream(fileInputStream, null, options);
                                h4$$ExternalSyntheticApiModelOutline0.m$4();
                                attribute = h4$$ExternalSyntheticApiModelOutline0.m2094m(fileInputStream).getAttribute("Orientation");
                                fileInputStream.close();
                            } else {
                                attribute = null;
                            }
                        } else {
                            attribute = new ExifInterface(str).getAttribute("Orientation");
                            BitmapFactory.decodeFile(str, options);
                        }
                        int i = options.outWidth;
                        int i2 = options.outHeight;
                        String lowerCase = options.outMimeType;
                        if (!PdrUtil.isEmpty(lowerCase) && lowerCase.contains("/")) {
                            String[] strArrSplit = lowerCase.split("/");
                            lowerCase = strArrSplit[strArrSplit.length - 1];
                        }
                        if (!TextUtils.isEmpty(attribute)) {
                            switch (attribute.hashCode()) {
                                case 48:
                                    str4 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT;
                                    attribute.equals(str4);
                                    str5 = "up";
                                    break;
                                case 49:
                                    str4 = "1";
                                    attribute.equals(str4);
                                    str5 = "up";
                                    break;
                                case 50:
                                    if (attribute.equals("2")) {
                                        str5 = "up-mirrored";
                                        break;
                                    } else {
                                        str5 = "up";
                                        break;
                                    }
                                case 51:
                                    if (attribute.equals("3")) {
                                        str5 = "down";
                                        break;
                                    }
                                    break;
                                case 52:
                                    if (attribute.equals("4")) {
                                        str5 = "down-mirrored";
                                        break;
                                    }
                                    break;
                                case 53:
                                    if (attribute.equals("5")) {
                                        str5 = "left-mirrored";
                                        break;
                                    }
                                    break;
                                case 54:
                                    if (attribute.equals("6")) {
                                        str5 = "right";
                                        break;
                                    }
                                    break;
                                case Opcodes.LSTORE /* 55 */:
                                    if (attribute.equals("7")) {
                                        str5 = "right-mirrored";
                                        break;
                                    }
                                    break;
                                case 56:
                                    if (attribute.equals("8")) {
                                        str5 = "left";
                                        break;
                                    }
                                    break;
                                default:
                                    str5 = "up";
                                    break;
                            }
                            str6 = str5;
                        }
                        jSONObject = new JSONObject();
                        jSONObject.put(AbsoluteConst.XML_PATH, DeviceInfo.FILE_PROTOCOL + str);
                        jSONObject.put("width", i);
                        jSONObject.put("height", i2);
                        jSONObject.put("orientation", str6);
                        if (!PdrUtil.isEmpty(lowerCase)) {
                            lowerCase = lowerCase.toLowerCase(Locale.ENGLISH);
                        }
                        jSONObject.put("type", lowerCase);
                        str3 = str2;
                    } catch (JSONException e2) {
                        jSONException = e2;
                        str3 = str2;
                    }
                    try {
                        JSUtil.execCallback(iWebview, str3, jSONObject, JSUtil.f931OK, false);
                        return;
                    } catch (JSONException e3) {
                        e = e3;
                        jSONException = e;
                        Deprecated_JSUtil.execCallback(iWebview, str3, StringUtil.format(DOMException.JSON_ERROR_INFO, 13, jSONException.getMessage()), JSUtil.ERROR, true, false);
                    }
                }
            } catch (IOException e4) {
                e = e4;
                Deprecated_JSUtil.execCallback(iWebview, str2, StringUtil.format(DOMException.JSON_ERROR_INFO, 13, e.getMessage()), JSUtil.ERROR, true, false);
                return;
            }
        } catch (JSONException e5) {
            e = e5;
            str3 = str2;
        }
        Deprecated_JSUtil.execCallback(iWebview, str3, StringUtil.format(DOMException.JSON_ERROR_INFO, 13, jSONException.getMessage()), JSUtil.ERROR, true, false);
    }

    /* renamed from: a */
    private String[] m1608a(IWebview iWebview, String[] strArr, String str) {
        if (strArr.length > 1 && !PdrUtil.isEmpty(strArr[1])) {
            try {
                return JSUtil.jsonArrayToStringArr(new JSONArray(strArr[1]));
            } catch (JSONException e) {
                e.printStackTrace();
                m1601a(8, iWebview, str);
            }
        }
        return null;
    }
}
