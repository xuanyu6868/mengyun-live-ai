package io.dcloud.p038p;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import io.dcloud.common.util.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.a0 */
/* loaded from: classes2.dex */
public abstract class AbstractC1777a0 {
    /* renamed from: a */
    private static int m1665a(int i) {
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    /* renamed from: a */
    public static Bitmap m1666a(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        int iM1665a = m1665a(i);
        if (iM1665a <= 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(iM1665a);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: a */
    public static Bitmap m1667a(File file, BitmapFactory.Options options) {
        try {
            int i = Integer.parseInt(new ExifInterface(file).getAttribute("Orientation"));
            byte[] bArrM1669a = m1669a(file);
            if (i > 1) {
                return m1666a(BitmapFactory.decodeByteArray(bArrM1669a, 0, bArrM1669a.length, options), i);
            }
            return BitmapFactory.decodeByteArray(bArrM1669a, 0, bArrM1669a.length, options);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Bitmap m1668a(InputStream inputStream, BitmapFactory.Options options) {
        try {
            byte[] bArrM1670a = m1670a(inputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM1670a);
            ExifInterface exifInterface = new ExifInterface(byteArrayInputStream);
            try {
                byteArrayInputStream.close();
            } catch (Exception unused) {
            }
            int i = Integer.parseInt(exifInterface.getAttribute("Orientation"));
            if (i > 1) {
                return m1666a(BitmapFactory.decodeByteArray(bArrM1670a, 0, bArrM1670a.length), i);
            }
            return BitmapFactory.decodeByteArray(bArrM1670a, 0, bArrM1670a.length, options);
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m1670a(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[10240];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    inputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m1669a(File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            return m1670a(new FileInputStream(file));
        } catch (Exception unused) {
            return null;
        }
    }
}
