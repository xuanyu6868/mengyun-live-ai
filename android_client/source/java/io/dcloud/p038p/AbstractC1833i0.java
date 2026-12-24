package io.dcloud.p038p;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.text.TextUtils;
import com.taobao.weex.common.Constants;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.FileUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.ThreadPool;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.i0 */
/* loaded from: classes2.dex */
public abstract class AbstractC1833i0 {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.i0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IWebview f2032a;

        /* renamed from: b */
        final /* synthetic */ String[] f2033b;

        a(IWebview iWebview, String[] strArr) {
            this.f2032a = iWebview;
            this.f2033b = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1833i0.m2179a(this.f2032a, this.f2033b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.i0$b */
    static class b {

        /* renamed from: a */
        float f2034a;

        /* renamed from: b */
        float f2035b;

        /* renamed from: c */
        float f2036c;

        /* renamed from: d */
        float f2037d;

        /* renamed from: e */
        float f2038e;

        /* renamed from: f */
        float f2039f;

        public b(String str, String str2, String str3, String str4, float f, float f2) {
            this.f2038e = f;
            this.f2039f = f2;
            this.f2034a = AbstractC1833i0.m2174a(str, f2, 0.0f);
            float fM2174a = AbstractC1833i0.m2174a(str2, this.f2038e, 0.0f);
            this.f2035b = fM2174a;
            float f3 = this.f2038e;
            this.f2036c = AbstractC1833i0.m2174a(str3, f3, f3 - fM2174a);
            float f4 = this.f2039f;
            float fM2174a2 = AbstractC1833i0.m2174a(str4, f4, f4 - this.f2034a);
            this.f2037d = fM2174a2;
            float f5 = this.f2036c;
            float f6 = this.f2035b;
            float f7 = f5 + f6;
            float f8 = this.f2038e;
            if (f7 > f8) {
                this.f2036c = f8 - f6;
            }
            float f9 = this.f2034a;
            float f10 = fM2174a2 + f9;
            float f11 = this.f2039f;
            if (f10 > f11) {
                this.f2037d = f11 - f9;
            }
        }

        /* renamed from: a */
        public boolean m2185a() {
            return this.f2034a <= this.f2039f && this.f2035b <= this.f2038e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01ab A[Catch: all -> 0x021b, TryCatch #0 {, blocks: (B:5:0x0014, B:6:0x0019, B:7:0x001e, B:10:0x002b, B:12:0x0036, B:13:0x003a, B:15:0x0048, B:17:0x004e, B:19:0x0063, B:27:0x00ad, B:31:0x00b9, B:33:0x00bd, B:35:0x00c4, B:37:0x00ca, B:39:0x00fb, B:41:0x0112, B:42:0x011d, B:44:0x0136, B:46:0x015b, B:53:0x0180, B:55:0x01ab, B:60:0x0203, B:62:0x0209, B:56:0x01ec, B:58:0x01f2, B:59:0x01f5, B:49:0x0163, B:51:0x0179, B:22:0x0070, B:23:0x009c, B:16:0x004b, B:67:0x0210), top: B:73:0x0014, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ec A[Catch: all -> 0x021b, TryCatch #0 {, blocks: (B:5:0x0014, B:6:0x0019, B:7:0x001e, B:10:0x002b, B:12:0x0036, B:13:0x003a, B:15:0x0048, B:17:0x004e, B:19:0x0063, B:27:0x00ad, B:31:0x00b9, B:33:0x00bd, B:35:0x00c4, B:37:0x00ca, B:39:0x00fb, B:41:0x0112, B:42:0x011d, B:44:0x0136, B:46:0x015b, B:53:0x0180, B:55:0x01ab, B:60:0x0203, B:62:0x0209, B:56:0x01ec, B:58:0x01f2, B:59:0x01f5, B:49:0x0163, B:51:0x0179, B:22:0x0070, B:23:0x009c, B:16:0x004b, B:67:0x0210), top: B:73:0x0014, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0209 A[Catch: all -> 0x021b, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0014, B:6:0x0019, B:7:0x001e, B:10:0x002b, B:12:0x0036, B:13:0x003a, B:15:0x0048, B:17:0x004e, B:19:0x0063, B:27:0x00ad, B:31:0x00b9, B:33:0x00bd, B:35:0x00c4, B:37:0x00ca, B:39:0x00fb, B:41:0x0112, B:42:0x011d, B:44:0x0136, B:46:0x015b, B:53:0x0180, B:55:0x01ab, B:60:0x0203, B:62:0x0209, B:56:0x01ec, B:58:0x01f2, B:59:0x01f5, B:49:0x0163, B:51:0x0179, B:22:0x0070, B:23:0x009c, B:16:0x004b, B:67:0x0210), top: B:73:0x0014, inners: #1, #3 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void m2179a(IWebview iWebview, String[] strArr) {
        Bitmap bitmap;
        Bitmap bitmapM2176a;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap2;
        Bitmap bitmapCreateBitmap2;
        long jM2175a;
        String str = strArr[0];
        String str2 = strArr[1];
        try {
            JSONObject jSONObject = new JSONObject(str);
            c cVar = new c();
            if (cVar.m2188a(jSONObject, iWebview, str2)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                if (cVar.f2044e < 0) {
                    cVar.f2044e = 50;
                }
                if (cVar.f2052m > 1500000) {
                    options.inSampleSize = 2;
                } else {
                    options.inSampleSize = 1;
                }
                Logger.m894d("CompressImage", "文件获取完毕 初始化bitmap 获取文件大小" + cVar.f2052m);
                Matrix matrix = null;
                try {
                    try {
                        bitmapM2176a = m2176a(iWebview.getContext(), cVar.f2040a, options);
                    } catch (OutOfMemoryError unused) {
                        Logger.m894d("CompressImage", "获取bitmap 内存溢出第一次  bitmap路径" + cVar.f2040a);
                        options.inSampleSize = options.inSampleSize * 2;
                        Logger.m894d("CompressImage", "获取bitmap 内存溢出第一次 第二次获取bitmmap  bitmap路径" + cVar.f2040a);
                        bitmapM2176a = m2176a(iWebview.getContext(), cVar.f2040a, options);
                    }
                    bitmap = bitmapM2176a;
                } catch (IOException unused2) {
                    bitmap = null;
                }
                if (bitmap == null) {
                    m2178a(iWebview, str2, DOMException.MSG_PARAMETER_ERROR, -1);
                    return;
                }
                if (!cVar.f2051l || cVar.f2045f <= 0.0f || cVar.f2046g <= 0.0f) {
                    bitmapCreateBitmap = bitmap;
                } else {
                    Matrix matrix2 = new Matrix();
                    matrix2.setScale(cVar.f2045f / bitmap.getWidth(), cVar.f2046g / bitmap.getHeight());
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, false);
                }
                Logger.m894d("CompressImage", "缩放完毕" + cVar.f2040a);
                if (cVar.f2047h > 0) {
                    matrix = new Matrix();
                    matrix.postRotate(cVar.f2047h);
                }
                Matrix matrix3 = matrix;
                Logger.m894d("CompressImage", "旋转完毕" + cVar.f2040a);
                b bVar = cVar.f2050k;
                if (bVar != null) {
                    float f = bVar.f2034a;
                    float f2 = options.inSampleSize;
                    bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, (int) (bVar.f2035b / f2), (int) (f / f2), (int) (bVar.f2036c / f2), (int) (bVar.f2037d / f2), matrix3, false);
                    Bitmap bitmap3 = bitmapCreateBitmap;
                    if (bitmapCreateBitmap2 != bitmap3) {
                        bitmap3.recycle();
                    }
                } else {
                    bitmap2 = bitmapCreateBitmap;
                    if (matrix3 != null) {
                        bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix3, false);
                        if (bitmapCreateBitmap2 != bitmap2) {
                            bitmap2.recycle();
                        }
                    }
                    Logger.m894d("CompressImage", "裁剪完毕" + cVar.f2040a);
                    int width = bitmap2.getWidth();
                    int height = bitmap2.getHeight();
                    jM2175a = m2175a(cVar.f2041b, bitmap2, cVar.f2043d, cVar.f2044e);
                    if (jM2175a <= 0) {
                        m2180a(cVar.f2040a, cVar.f2041b);
                        Logger.m894d("CompressImage", "开始保存图片" + cVar.f2040a);
                        m2177a(iWebview, str2, String.format(Locale.ENGLISH, "{path:'file://%s', w:%d, h:%d, size:%d}", cVar.f2041b, Integer.valueOf(width), Integer.valueOf(height), Long.valueOf(jM2175a)));
                    } else {
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        m2178a(iWebview, str2, iWebview.getContext().getString(C1271R.string.dcloud_common_zip_image_output_failed), -5);
                    }
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                bitmap2 = bitmapCreateBitmap2;
                Logger.m894d("CompressImage", "裁剪完毕" + cVar.f2040a);
                int width2 = bitmap2.getWidth();
                int height2 = bitmap2.getHeight();
                jM2175a = m2175a(cVar.f2041b, bitmap2, cVar.f2043d, cVar.f2044e);
                if (jM2175a <= 0) {
                }
                if (!bitmap.isRecycled()) {
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            m2178a(iWebview, str2, DOMException.MSG_PARAMETER_ERROR, -1);
        }
    }

    /* renamed from: b */
    public static void m2182b(IWebview iWebview, String[] strArr) {
        ThreadPool.self().addThreadTask(new a(iWebview, strArr));
    }

    /* renamed from: c */
    public static Bitmap.CompressFormat m2184c(String str) {
        return (str.contains(".jpg") || str.contains(".jpeg")) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
    }

    /* renamed from: b */
    public static boolean m2183b(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                if (file.length() >= 5) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.i0$c */
    static class c {

        /* renamed from: a */
        String f2040a;

        /* renamed from: b */
        String f2041b;

        /* renamed from: c */
        String f2042c;

        /* renamed from: d */
        boolean f2043d;

        /* renamed from: e */
        int f2044e;

        /* renamed from: f */
        float f2045f;

        /* renamed from: g */
        float f2046g;

        /* renamed from: h */
        int f2047h;

        /* renamed from: i */
        int f2048i;

        /* renamed from: j */
        int f2049j;

        /* renamed from: k */
        b f2050k;

        /* renamed from: l */
        boolean f2051l = false;

        /* renamed from: m */
        long f2052m;

        c() {
        }

        /* renamed from: a */
        public boolean m2188a(JSONObject jSONObject, IWebview iWebview, String str) {
            this.f2040a = jSONObject.optString("src");
            this.f2041b = jSONObject.optString("dst");
            if (!m2187a(iWebview, str)) {
                return false;
            }
            this.f2043d = jSONObject.optBoolean("overwrite", false);
            this.f2042c = jSONObject.optString(AbsoluteConst.JSON_KEY_FORMAT);
            this.f2044e = jSONObject.optInt(Constants.Name.QUALITY, -1);
            m2186a(iWebview.getContext(), jSONObject.optString("width", "auto"), jSONObject.optString("height", "auto"));
            this.f2047h = jSONObject.optInt("rotate", -1);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clip");
            if (jSONObjectOptJSONObject == null) {
                return true;
            }
            b bVar = new b(jSONObjectOptJSONObject.optString("top"), jSONObjectOptJSONObject.optString("left"), jSONObjectOptJSONObject.optString("width"), jSONObjectOptJSONObject.optString("height"), this.f2045f, this.f2046g);
            this.f2050k = bVar;
            if (bVar.m2185a()) {
                return true;
            }
            AbstractC1833i0.m2178a(iWebview, str, DOMException.MSG_PARAMETER_ERROR, -1);
            return false;
        }

        /* renamed from: a */
        public boolean m2187a(IWebview iWebview, String str) {
            if (!TextUtils.isEmpty(this.f2040a) && !TextUtils.isEmpty(this.f2041b)) {
                String strConvert2AbsFullPath = iWebview.obtainFrameView().obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), this.f2040a);
                this.f2040a = strConvert2AbsFullPath;
                if (!AbstractC1833i0.m2183b(strConvert2AbsFullPath)) {
                    AbstractC1833i0.m2178a(iWebview, str, DOMException.MSG_FILE_NOT_EXIST, -4);
                    return false;
                }
                this.f2041b = iWebview.obtainFrameView().obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), this.f2041b);
                return true;
            }
            AbstractC1833i0.m2178a(iWebview, str, DOMException.MSG_PARAMETER_ERROR, -1);
            return false;
        }

        /* renamed from: a */
        public void m2186a(Context context, String str, String str2) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                AbstractC1833i0.m2176a(context, this.f2040a, options);
            } catch (IOException e) {
                e.printStackTrace();
            }
            int i = options.outWidth;
            this.f2048i = i;
            int i2 = options.outHeight;
            this.f2049j = i2;
            if (i2 <= 0 || i <= 0) {
                return;
            }
            this.f2052m = new File(this.f2040a).length();
            if (str.equals("auto") && str2.endsWith("auto")) {
                this.f2051l = false;
                this.f2045f = this.f2048i;
                this.f2046g = this.f2049j;
                return;
            }
            if (str.equals("auto")) {
                this.f2051l = true;
                float f = this.f2049j;
                float f2 = PdrUtil.parseFloat(str2, f, f);
                this.f2046g = f2;
                this.f2045f = (this.f2048i * f2) / this.f2049j;
                return;
            }
            if (str2.equals("auto")) {
                this.f2051l = true;
                float f3 = this.f2048i;
                float f4 = PdrUtil.parseFloat(str, f3, f3);
                this.f2045f = f4;
                this.f2046g = (this.f2049j * f4) / this.f2048i;
                return;
            }
            this.f2051l = true;
            float f5 = this.f2048i;
            this.f2045f = PdrUtil.parseFloat(str, f5, f5);
            float f6 = this.f2049j;
            this.f2046g = PdrUtil.parseFloat(str2, f6, f6);
        }
    }

    /* renamed from: a */
    private static void m2180a(String str, String str2) {
        Object obj;
        String string;
        String attribute;
        try {
            ExifInterface exifInterface = new ExifInterface(str);
            ExifInterface exifInterface2 = new ExifInterface(str2);
            for (Field field : ExifInterface.class.getFields()) {
                String name = field.getName();
                if (!TextUtils.isEmpty(name) && name.startsWith("TAG") && (obj = field.get(ExifInterface.class)) != null && (attribute = exifInterface.getAttribute((string = obj.toString()))) != null) {
                    exifInterface2.setAttribute(string, attribute);
                }
            }
            exifInterface2.saveAttributes();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static Bitmap m2176a(Context context, String str, BitmapFactory.Options options) throws IOException {
        if (!FileUtil.checkPrivatePath(context, str)) {
            InputStream fileInputStream = FileUtil.getFileInputStream(context, str);
            if (fileInputStream == null) {
                return null;
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream, null, options);
            fileInputStream.close();
            return bitmapDecodeStream;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    /* renamed from: a */
    public static void m2178a(IWebview iWebview, String str, String str2, int i) {
        Deprecated_JSUtil.execCallback(iWebview, str, DOMException.toJSON(i, str2), JSUtil.ERROR, true, false);
    }

    /* renamed from: a */
    public static void m2177a(IWebview iWebview, String str, String str2) {
        Deprecated_JSUtil.execCallback(iWebview, str, str2, JSUtil.f931OK, true, false);
    }

    /* renamed from: a */
    public static long m2175a(String str, Bitmap bitmap, boolean z, int i) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            if (file.length() >= 1 && !z) {
                return -1L;
            }
            file.delete();
        } else if (m2181a(str)) {
            file = new File(str);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(m2184c(str), i, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return file.length();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return -1L;
        } catch (IOException e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: a */
    public static boolean m2181a(String str) {
        int iLastIndexOf;
        if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf("/")) != -1 && iLastIndexOf != 0) {
            try {
                File file = new File(str.substring(0, iLastIndexOf));
                if (file.exists()) {
                    return true;
                }
                file.mkdirs();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static float m2174a(String str, float f, float f2) {
        return str.equals("auto") ? f2 : PdrUtil.parseFloat(str, f, f2);
    }
}
