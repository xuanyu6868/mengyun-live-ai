package io.dcloud.p037js.gallery;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.dmcbig.mediapicker.PickerConfig;
import com.dmcbig.mediapicker.entity.Media;
import com.hjq.permissions.Permission;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.ContentUriUtil;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.PermissionUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.FileUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class GalleryFeatureImpl implements IFeature {

    /* renamed from: d */
    private static String f1525d = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";

    /* renamed from: e */
    private static int f1526e = 1001;

    /* renamed from: f */
    private static int f1527f = 1002;

    /* renamed from: g */
    private static int f1528g = 1003;

    /* renamed from: h */
    private static int f1529h = 1004;

    /* renamed from: i */
    private static IWebview f1530i;

    /* renamed from: b */
    private ArrayList f1532b;

    /* renamed from: a */
    AbsMgr f1531a = null;

    /* renamed from: c */
    private boolean f1533c = false;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.gallery.GalleryFeatureImpl$a */
    class C1740a extends PermissionUtil.Request {

        /* renamed from: a */
        final /* synthetic */ String[] f1534a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1535b;

        /* renamed from: c */
        final /* synthetic */ String f1536c;

        C1740a(String[] strArr, IWebview iWebview, String str) {
            this.f1534a = strArr;
            this.f1535b = iWebview;
            this.f1536c = str;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            if (Permission.READ_MEDIA_VIDEO.equals(str)) {
                return;
            }
            if (ActivityCompat.checkSelfPermission(this.f1535b.getContext(), Permission.READ_MEDIA_VISUAL_USER_SELECTED) != -1) {
                onGranted(Permission.READ_MEDIA_IMAGES);
                return;
            }
            String json = DOMException.toJSON(12, DOMException.MSG_NO_PERMISSION);
            Deprecated_JSUtil.execCallback(this.f1535b, this.f1534a[0], json, JSUtil.ERROR, true, false);
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onGranted(String str) {
            String[] strArr = this.f1534a;
            boolean zOptBoolean = false;
            if (strArr.length >= 2) {
                String str2 = strArr[1];
                if (!PdrUtil.isEmpty(str2)) {
                    try {
                        zOptBoolean = new JSONObject(str2).optBoolean("multiple", false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            if (GalleryFeatureImpl.this.f1533c) {
                return;
            }
            if (zOptBoolean) {
                GalleryFeatureImpl.this.m1627a(this.f1535b, this.f1536c, this.f1534a);
            } else {
                GalleryFeatureImpl.this.m1634b(this.f1535b, this.f1536c, this.f1534a);
            }
            GalleryFeatureImpl.this.f1533c = true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.gallery.GalleryFeatureImpl$b */
    class C1741b extends PermissionUtil.StreamPermissionRequest {

        /* renamed from: a */
        final /* synthetic */ String f1538a;

        /* renamed from: b */
        final /* synthetic */ IApp f1539b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1540c;

        /* renamed from: d */
        final /* synthetic */ String f1541d;

        /* renamed from: e */
        final /* synthetic */ String[] f1542e;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.js.gallery.GalleryFeatureImpl$b$a */
        class a extends CustomTarget {
            a() {
            }

            @Override // com.bumptech.glide.request.target.Target
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResourceReady(byte[] bArr, Transition transition) throws Throwable {
                String downloadFilename = PdrUtil.getDownloadFilename(null, "image/*", C1741b.this.f1538a);
                if (!downloadFilename.contains(Operators.DOT_STR) || FileUtil.getFileTypeForSuffix(downloadFilename.substring(downloadFilename.lastIndexOf(Operators.DOT_STR) + 1)) == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    String str = options.outMimeType;
                    if (!PdrUtil.isEmpty(str)) {
                        String[] strArrSplit = str.split("/");
                        if (strArrSplit.length > 1 && !PdrUtil.isEmpty(strArrSplit[1]) && !strArrSplit[1].contains("*")) {
                            downloadFilename = downloadFilename + "_" + System.currentTimeMillis() + Operators.DOT_STR + strArrSplit[1];
                        }
                    }
                }
                String pathFromUri = GalleryFeatureImpl.f1525d + downloadFilename;
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                if (FileUtil.needMediaStoreOpenFile(C1741b.this.f1539b.getActivity())) {
                    Uri uriCopyMediaFileToDCIM = FileUtil.copyMediaFileToDCIM(C1741b.this.f1540c.getContext(), byteArrayInputStream, downloadFilename);
                    if (uriCopyMediaFileToDCIM != null) {
                        pathFromUri = FileUtil.getPathFromUri(C1741b.this.f1540c.getContext(), uriCopyMediaFileToDCIM);
                    } else {
                        String json = DOMException.toJSON(12, "SAVE ERROR");
                        C1741b c1741b = C1741b.this;
                        Deprecated_JSUtil.execCallback(c1741b.f1540c, c1741b.f1541d, json, JSUtil.ERROR, true, false);
                    }
                } else {
                    FileUtil.writeStream2File(byteArrayInputStream, new File(pathFromUri));
                }
                String strConvert2WebviewFullPath = C1741b.this.f1539b.convert2WebviewFullPath(null, pathFromUri);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("file", strConvert2WebviewFullPath);
                    jSONObject.put(AbsoluteConst.XML_PATH, strConvert2WebviewFullPath);
                    C1741b c1741b2 = C1741b.this;
                    JSUtil.execCallback(c1741b2.f1540c, c1741b2.f1541d, jSONObject, JSUtil.f931OK, false);
                    C1741b.this.f1540c.getContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse(DeviceInfo.FILE_PROTOCOL + pathFromUri)));
                } catch (JSONException unused) {
                }
            }

            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable drawable) {
            }

            @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(Drawable drawable) {
                String json = DOMException.toJSON(12, "UNKOWN ERROR");
                C1741b c1741b = C1741b.this;
                Deprecated_JSUtil.execCallback(c1741b.f1540c, c1741b.f1541d, json, JSUtil.ERROR, true, false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1741b(IApp iApp, String str, IApp iApp2, IWebview iWebview, String str2, String[] strArr) {
            super(iApp);
            this.f1538a = str;
            this.f1539b = iApp2;
            this.f1540c = iWebview;
            this.f1541d = str2;
            this.f1542e = strArr;
        }

        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        public void onDenied(String str) {
            Deprecated_JSUtil.execCallback(this.f1540c, this.f1541d, DOMException.toJSON(12, DOMException.MSG_NO_PERMISSION), JSUtil.ERROR, true, false);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
        @Override // io.dcloud.common.adapter.util.PermissionUtil.Request
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onGranted(String str) throws JSONException, IOException {
            try {
                String str2 = this.f1538a;
                if (str2 == null) {
                    throw new IOException();
                }
                if (PdrUtil.isNetPath(str2)) {
                    Glide.with(this.f1539b.getActivity()).mo419as(byte[].class).load(this.f1538a).into((RequestBuilder) new a());
                    return;
                }
                String strConvert2AbsFullPath = this.f1539b.convert2AbsFullPath(this.f1540c.obtainFullUrl(), this.f1542e[0]);
                if (!FileUtil.checkPrivatePath(this.f1539b.getActivity(), strConvert2AbsFullPath) && !FileUtil.isFilePathForPublic(this.f1539b.getActivity(), strConvert2AbsFullPath)) {
                    Deprecated_JSUtil.execCallback(this.f1540c, this.f1541d, DOMException.toJSON(12, DOMException.MSG_PATH_NOT_PRIVATE_ERROR), JSUtil.ERROR, true, false);
                    return;
                }
                boolean z = true;
                String pathFromUri = GalleryFeatureImpl.f1525d + strConvert2AbsFullPath.substring(strConvert2AbsFullPath.lastIndexOf("/") + 1);
                if (Build.VERSION.SDK_INT >= 29) {
                    if (FileUtil.needMediaStoreOpenFile(this.f1539b.getActivity())) {
                        Uri uriCopyMediaFileToDCIM = FileUtil.copyMediaFileToDCIM(this.f1540c.getContext(), strConvert2AbsFullPath);
                        if (uriCopyMediaFileToDCIM != null) {
                            pathFromUri = FileUtil.getPathFromUri(this.f1540c.getContext(), uriCopyMediaFileToDCIM);
                        }
                    } else if (1 != DHFile.copyFile(strConvert2AbsFullPath, pathFromUri)) {
                        z = false;
                    }
                } else if (1 == DHFile.copyFile(strConvert2AbsFullPath, pathFromUri)) {
                }
                if (!z) {
                    Deprecated_JSUtil.execCallback(this.f1540c, this.f1541d, DOMException.toJSON(12, "UNKOWN ERROR3"), JSUtil.ERROR, true, false);
                    return;
                }
                String strConvert2WebviewFullPath = this.f1539b.convert2WebviewFullPath(null, pathFromUri);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("file", strConvert2WebviewFullPath);
                jSONObject.put(AbsoluteConst.XML_PATH, strConvert2WebviewFullPath);
                JSUtil.execCallback(this.f1540c, this.f1541d, jSONObject, JSUtil.f931OK, false);
                this.f1540c.getContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse(DeviceInfo.FILE_PROTOCOL + pathFromUri)));
            } catch (Exception e) {
                e.printStackTrace();
                Deprecated_JSUtil.execCallback(this.f1540c, this.f1541d, DOMException.toJSON(12, "UNKOWN ERROR4"), JSUtil.ERROR, true, false);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.gallery.GalleryFeatureImpl$c */
    class C1742c implements ISysEventListener {

        /* renamed from: a */
        final /* synthetic */ IApp f1545a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1546b;

        /* renamed from: c */
        final /* synthetic */ String f1547c;

        C1742c(IApp iApp, IWebview iWebview, String str) {
            this.f1545a = iApp;
            this.f1546b = iWebview;
            this.f1547c = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
        @Override // io.dcloud.common.DHInterface.ISysEventListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) throws JSONException {
            String[] strArr;
            String[] strArrMediasToJSONArray;
            Object[] objArr = (Object[]) obj;
            int iIntValue = ((Integer) objArr[0]).intValue();
            ((Integer) objArr[1]).getClass();
            Intent intent = (Intent) objArr[2];
            ISysEventListener.SysEventType sysEventType2 = ISysEventListener.SysEventType.onActivityResult;
            if (sysEventType == sysEventType2) {
                this.f1545a.unregisterSysEventListener(this, sysEventType2);
                if (iIntValue == GalleryFeatureImpl.f1527f) {
                    strArrMediasToJSONArray = intent.getStringArrayExtra("all_path");
                } else {
                    if (iIntValue == GalleryFeatureImpl.f1528g) {
                        if (intent != null) {
                            ClipData clipData = intent.getClipData();
                            if (clipData != null) {
                                int itemCount = clipData.getItemCount();
                                strArr = new String[itemCount];
                                for (int i = 0; i < itemCount; i++) {
                                    try {
                                        strArr[i] = ContentUriUtil.getImageAbsolutePath(this.f1546b.getActivity(), clipData.getItemAt(i).getUri());
                                    } catch (Exception unused) {
                                    }
                                }
                            } else if (intent.getData() != null) {
                                String path = PdrUtil.isDeviceRootDir(intent.getData().getPath()) ? intent.getData().getPath() : ContentUriUtil.getImageAbsolutePath(this.f1546b.getActivity(), intent.getData());
                                if (path != null) {
                                    strArr = new String[]{path};
                                }
                            }
                            GalleryFeatureImpl.this.m1626a(this.f1545a, this.f1546b, this.f1547c, intent != null ? strArr : null, true);
                        }
                    } else if (iIntValue == GalleryFeatureImpl.f1529h) {
                        strArrMediasToJSONArray = GalleryFeatureImpl.this.mediasToJSONArray(intent.getParcelableArrayListExtra(PickerConfig.EXTRA_RESULT));
                    }
                    strArr = null;
                    GalleryFeatureImpl.this.m1626a(this.f1545a, this.f1546b, this.f1547c, intent != null ? strArr : null, true);
                }
                strArr = strArrMediasToJSONArray;
                GalleryFeatureImpl.this.m1626a(this.f1545a, this.f1546b, this.f1547c, intent != null ? strArr : null, true);
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.gallery.GalleryFeatureImpl$d */
    class C1743d extends BroadcastReceiver {

        /* renamed from: a */
        final /* synthetic */ Activity f1549a;

        C1743d(Activity activity) {
            this.f1549a = activity;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra("_onMaxedId");
            if (!TextUtils.isEmpty(stringExtra)) {
                GalleryFeatureImpl.onMaxed(this.f1549a, stringExtra);
                return;
            }
            if (GalleryFeatureImpl.this.f1532b != null) {
                GalleryFeatureImpl.this.f1532b.remove(this);
            }
            LocalBroadcastManager.getInstance(this.f1549a).unregisterReceiver(this);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.gallery.GalleryFeatureImpl$e */
    class C1744e implements ISysEventListener {

        /* renamed from: a */
        final /* synthetic */ IApp f1551a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1552b;

        /* renamed from: c */
        final /* synthetic */ String f1553c;

        C1744e(IApp iApp, IWebview iWebview, String str) {
            this.f1551a = iApp;
            this.f1552b = iWebview;
            this.f1553c = str;
        }

        @Override // io.dcloud.common.DHInterface.ISysEventListener
        public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) throws JSONException {
            String[] strArrMediasToJSONArray;
            Uri data;
            Object[] objArr = (Object[]) obj;
            int iIntValue = ((Integer) objArr[0]).intValue();
            ((Integer) objArr[1]).getClass();
            Intent intent = (Intent) objArr[2];
            ISysEventListener.SysEventType sysEventType2 = ISysEventListener.SysEventType.onActivityResult;
            if (sysEventType == sysEventType2) {
                this.f1551a.unregisterSysEventListener(this, sysEventType2);
                if (iIntValue == GalleryFeatureImpl.f1526e) {
                    String path = (intent == null || (data = intent.getData()) == null) ? null : PdrUtil.isDeviceRootDir(data.getPath()) ? data.getPath() : data.toString();
                    GalleryFeatureImpl.this.m1626a(this.f1551a, this.f1552b, this.f1553c, path != null ? new String[]{path} : null, false);
                } else if (iIntValue == GalleryFeatureImpl.f1529h) {
                    String str = (intent == null || (strArrMediasToJSONArray = GalleryFeatureImpl.this.mediasToJSONArray(intent.getParcelableArrayListExtra(PickerConfig.EXTRA_RESULT))) == null || strArrMediasToJSONArray.length <= 0) ? null : strArrMediasToJSONArray[0];
                    GalleryFeatureImpl.this.m1626a(this.f1551a, this.f1552b, this.f1553c, str != null ? new String[]{str} : null, false);
                }
            }
            return false;
        }
    }

    public static void onMaxed(Context context, String str) {
        IWebview iWebview = f1530i;
        if (iWebview != null) {
            JSUtil.execCallback(iWebview, str, "", JSUtil.f931OK, true);
            return;
        }
        Intent intent = new Intent("io.dcloud.streamapp.Gallery.onMax." + str);
        intent.putExtra("_onMaxedId", str);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    public ArrayList<Media> JSONArrayToMedias(int i, JSONArray jSONArray) {
        ArrayList<Media> arrayList = null;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                File file = new File(URI.create(jSONArray.getString(i2)));
                if (file.exists()) {
                    arrayList.add(new Media(file.getPath(), file.getName(), 0L, i == 102 ? 3 : 1, file.length(), 0, ""));
                }
            } catch (Exception e) {
                e.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
        ArrayList arrayList = this.f1532b;
        if (arrayList != null && f1530i != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                LocalBroadcastManager.getInstance(f1530i.getActivity()).unregisterReceiver((BroadcastReceiver) obj);
            }
            this.f1532b.clear();
        }
        f1530i = null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public String execute(IWebview iWebview, String str, String[] strArr) {
        f1530i = iWebview;
        AppRuntime.checkPrivacyComplianceAndPrompt(iWebview.getContext(), "Gallery-" + str);
        if (!"pick".equals(str)) {
            if (!"save".equals(str)) {
                return null;
            }
            IApp iAppObtainApp = iWebview.obtainFrameView().obtainApp();
            PermissionUtil.usePermission(iAppObtainApp.getActivity(), "gallery", PermissionUtil.PMS_STORAGE, 2, new C1741b(iAppObtainApp, strArr[0], iAppObtainApp, iWebview, strArr[1], strArr));
            return null;
        }
        this.f1533c = false;
        C1740a c1740a = new C1740a(strArr, iWebview, str);
        if (Build.VERSION.SDK_INT < 34) {
            PermissionUtil.usePermission(iWebview.obtainApp().getActivity(), "gallery", PermissionUtil.PMS_STORAGE_IMAGE, 2, c1740a);
            return null;
        }
        if (ActivityCompat.checkSelfPermission(iWebview.getContext(), Permission.READ_MEDIA_VISUAL_USER_SELECTED) == -1) {
            PermissionUtil.usePermission(iWebview.obtainApp().getActivity(), "gallery", PermissionUtil.PMS_STORAGE_IMAGE, 2, c1740a);
            return null;
        }
        c1740a.onGranted(Permission.READ_MEDIA_IMAGES);
        return null;
    }

    public Intent getMediaPickerIntent(Context context, String str, int i, JSONArray jSONArray, String str2, boolean z, String str3, JSONObject jSONObject, String str4, String str5, boolean z2) throws JSONException, NumberFormatException {
        Intent intent = new Intent();
        int i2 = (str.contains("video") && str.contains("image")) ? PickerConfig.PICKER_IMAGE_VIDEO : str.contains("video") ? 102 : 100;
        boolean zContains = str.contains("__Single__");
        intent.setClassName(context, "com.dmcbig.mediapicker.PickerActivity");
        intent.putExtra(PickerConfig.SELECT_MODE, i2);
        intent.putExtra(PickerConfig.SINGLE_SELECT, zContains);
        intent.putExtra(PickerConfig.COMPRESSED, z2);
        if (i > 0) {
            intent.putExtra(PickerConfig.MAX_SELECT_COUNT, i);
        }
        if (jSONArray != null) {
            intent.putExtra(PickerConfig.DEFAULT_SELECTED_LIST, JSONArrayToMedias(i2, jSONArray));
        }
        if (!TextUtils.isEmpty(str3)) {
            intent.putExtra(PickerConfig.SELECTED_MAX_CALLBACK_ID, str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra(PickerConfig.DONE_BUTTON_TEXT, str2);
        }
        if (!TextUtils.isEmpty(str4)) {
            intent.putExtra(PickerConfig.SIZE_TYPE, str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            intent.putExtra(PickerConfig.DOC_PATH, str5);
        }
        if (jSONObject != null && jSONObject.has("width") && jSONObject.has("height")) {
            Pattern patternCompile = Pattern.compile("[^0-9]");
            try {
                int i3 = Integer.parseInt(patternCompile.matcher(jSONObject.optString("width")).replaceAll(""));
                int i4 = Integer.parseInt(patternCompile.matcher(jSONObject.optString("height")).replaceAll(""));
                if (i3 > 0 && i4 > 0) {
                    jSONObject.put("width", i3);
                    jSONObject.put("height", i4);
                    intent.putExtra(PickerConfig.IMAGE_CROP, jSONObject.toString());
                    intent.putExtra(PickerConfig.MAX_SELECT_COUNT, 1);
                }
            } catch (Exception unused) {
            }
        }
        intent.putExtra(PickerConfig.IMAGE_EDITABLE, z);
        return intent;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1531a = absMgr;
    }

    public String[] mediasToJSONArray(ArrayList<Parcelable> arrayList) {
        String[] strArr = null;
        for (int i = 0; i < arrayList.size(); i++) {
            Media media = (Media) arrayList.get(i);
            if (strArr == null) {
                strArr = new String[arrayList.size()];
            }
            strArr[i] = media.path;
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m1634b(IWebview iWebview, String str, String[] strArr) {
        IWebview iWebview2;
        String str2;
        String str3;
        IApp iAppObtainApp;
        String str4;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        boolean z;
        boolean zOptBoolean;
        String str5;
        try {
            str3 = strArr[0];
            try {
                iAppObtainApp = iWebview.obtainFrameView().obtainApp();
                iWebview2 = iWebview;
            } catch (Exception e) {
                e = e;
                iWebview2 = iWebview;
            }
        } catch (Exception e2) {
            e = e2;
            iWebview2 = iWebview;
            str2 = null;
        }
        try {
            iAppObtainApp.registerSysEventListener(new C1744e(iAppObtainApp, iWebview2, str3), ISysEventListener.SysEventType.onActivityResult);
            String str6 = "image/*";
            if (PdrUtil.isEmpty(strArr[1])) {
                str4 = null;
                jSONObjectOptJSONObject = null;
                strOptString = null;
                z = true;
                zOptBoolean = false;
            } else {
                JSONObject jSONObjectCreateJSONObject = JSONUtil.createJSONObject(strArr[1]);
                String string = JSONUtil.getString(jSONObjectCreateJSONObject, Constants.Name.FILTER);
                if ("video".equals(string)) {
                    str6 = "video/*";
                } else if ("none".equals(string)) {
                    str6 = "image/*|video/*";
                }
                String strOptString2 = jSONObjectCreateJSONObject.optString("confirmText");
                boolean zOptBoolean2 = jSONObjectCreateJSONObject.optBoolean("editable", true);
                jSONObjectOptJSONObject = jSONObjectCreateJSONObject.optJSONObject("crop");
                strOptString = jSONObjectCreateJSONObject.optString("sizeType");
                zOptBoolean = jSONObjectCreateJSONObject.optBoolean("videoCompress", false);
                z = zOptBoolean2;
                str4 = strOptString2;
            }
            new Intent("android.intent.action.PICK");
            String strConcat = str6.concat("__Single__");
            if (strArr.length > 2) {
                String str7 = strArr[2];
                m1625a(iWebview2.getActivity(), str7);
                str5 = str7;
            } else {
                str5 = null;
            }
            iWebview2.getActivity().startActivityForResult(getMediaPickerIntent(iWebview2.getContext(), strConcat, 1, null, str4, z, str5, jSONObjectOptJSONObject, strOptString, iWebview2.obtainApp().convert2LocalFullPath(null, BaseInfo.REL_PRIVATE_DOC_DIR), zOptBoolean), f1529h);
        } catch (Exception e3) {
            e = e3;
            str2 = str3;
            e.printStackTrace();
            Deprecated_JSUtil.execCallback(iWebview2, str2, DOMException.toJSON(12, e.getMessage()), JSUtil.ERROR, true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1627a(IWebview iWebview, String str, String[] strArr) {
        IWebview iWebview2;
        String str2;
        String str3;
        IApp iAppObtainApp;
        String str4;
        int i;
        String str5;
        boolean z;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject;
        String str6;
        boolean z2;
        String str7;
        try {
            str3 = strArr[0];
            try {
                iAppObtainApp = iWebview.obtainFrameView().obtainApp();
                iWebview2 = iWebview;
            } catch (Exception e) {
                e = e;
                iWebview2 = iWebview;
            }
        } catch (Exception e2) {
            e = e2;
            iWebview2 = iWebview;
            str2 = null;
        }
        try {
            iAppObtainApp.registerSysEventListener(new C1742c(iAppObtainApp, iWebview2, str3), ISysEventListener.SysEventType.onActivityResult);
            Intent intent = new Intent();
            String str8 = "image/*";
            if (PdrUtil.isEmpty(strArr[1])) {
                str4 = "image/*";
                i = -1;
                str5 = null;
                z = true;
                jSONArrayOptJSONArray = null;
                jSONObject = null;
                str6 = null;
                z2 = false;
            } else {
                JSONObject jSONObjectCreateJSONObject = JSONUtil.createJSONObject(strArr[1]);
                String string = JSONUtil.getString(jSONObjectCreateJSONObject, Constants.Name.FILTER);
                if ("video".equals(string)) {
                    str8 = "video/*";
                } else if ("none".equals(string)) {
                    str8 = "image/*|video/*";
                }
                int iOptInt = jSONObjectCreateJSONObject.optInt("maximum", -1);
                jSONArrayOptJSONArray = jSONObjectCreateJSONObject.optJSONArray("selected");
                String strOptString = jSONObjectCreateJSONObject.optString("confirmText");
                boolean zOptBoolean = jSONObjectCreateJSONObject.optBoolean("editable", true);
                JSONObject jSONObjectOptJSONObject = jSONObjectCreateJSONObject.optJSONObject("crop");
                String strOptString2 = jSONObjectCreateJSONObject.optString("sizeType");
                boolean zOptBoolean2 = jSONObjectCreateJSONObject.optBoolean("videoCompress", false);
                str4 = str8;
                i = iOptInt;
                str5 = strOptString;
                z = zOptBoolean;
                jSONObject = jSONObjectOptJSONObject;
                str6 = strOptString2;
                z2 = zOptBoolean2;
            }
            intent.setType(str4);
            intent.setAction("android.intent.action.OPEN_DOCUMENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.addCategory("android.intent.category.OPENABLE");
            int i2 = f1528g;
            try {
                if (strArr.length > 2) {
                    str7 = strArr[2];
                    m1625a(iWebview2.getActivity(), str7);
                } else {
                    str7 = null;
                }
                intent = getMediaPickerIntent(iWebview2.getContext(), str4, i, jSONArrayOptJSONArray, str5, z, str7, jSONObject, str6, iWebview2.obtainApp().convert2LocalFullPath(null, BaseInfo.REL_PRIVATE_DOC_DIR), z2);
                i2 = f1529h;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            iWebview2.getActivity().startActivityForResult(intent, i2);
        } catch (Exception e4) {
            e = e4;
            str2 = str3;
            e.printStackTrace();
            Deprecated_JSUtil.execCallback(iWebview2, str2, DOMException.toJSON(12, e.getMessage()), JSUtil.ERROR, true, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m1625a(Activity activity, String str) {
        if ((activity instanceof IActivityHandler) && ((IActivityHandler) activity).isMultiProcessMode()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("io.dcloud.streamapp.Gallery.onMax." + str);
            C1743d c1743d = new C1743d(activity);
            if (this.f1532b == null) {
                this.f1532b = new ArrayList();
            }
            this.f1532b.add(c1743d);
            LocalBroadcastManager.getInstance(activity).registerReceiver(c1743d, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1626a(IApp iApp, IWebview iWebview, String str, String[] strArr, boolean z) throws JSONException {
        String str2;
        boolean z2;
        String strConvert2WebviewFullPath;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("multiple", z);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JSONArray jSONArray = new JSONArray();
        if (strArr == null || strArr.length <= 0) {
            str2 = "User cancelled";
            z2 = false;
        } else {
            for (String str3 : strArr) {
                if (str3.startsWith("content://")) {
                    strConvert2WebviewFullPath = FileUtil.getPathFromUri(iApp.getActivity(), Uri.parse(str3));
                    if (!TextUtils.isEmpty(strConvert2WebviewFullPath) && !strConvert2WebviewFullPath.startsWith(DeviceInfo.FILE_PROTOCOL)) {
                        strConvert2WebviewFullPath = DeviceInfo.FILE_PROTOCOL + strConvert2WebviewFullPath;
                    }
                } else {
                    strConvert2WebviewFullPath = iApp.convert2WebviewFullPath(null, str3);
                }
                jSONArray.put(strConvert2WebviewFullPath);
            }
            try {
                jSONObject.put("files", jSONArray);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            z2 = true;
            str2 = "pickImage path wrong";
        }
        if (!z2) {
            Deprecated_JSUtil.execCallback(iWebview, str, DOMException.toJSON(12, str2), JSUtil.ERROR, true, false);
        } else {
            JSUtil.execCallback(iWebview, str, jSONObject, JSUtil.f931OK, false);
        }
    }
}
