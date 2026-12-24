package io.dcloud.p038p;

import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.DeviceInfo;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.w0 */
/* loaded from: classes2.dex */
public abstract class AbstractC1917w0 {
    /* renamed from: a */
    public static boolean m2805a(Object obj) throws InterruptedException {
        boolean zDelete;
        if (obj == null) {
            return false;
        }
        try {
            File fileM2810c = m2810c(obj);
            if (!fileM2810c.exists()) {
                return false;
            }
            if (fileM2810c.isFile()) {
                return fileM2810c.delete();
            }
            File[] fileArrListFiles = fileM2810c.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (int i = 0; i < fileArrListFiles.length; i++) {
                    AbstractC1801d3.m1860a("delete:" + fileArrListFiles[i].getPath());
                    if (fileArrListFiles[i].isDirectory()) {
                        zDelete = m2805a((Object) (fileM2810c.getPath() + "/" + fileArrListFiles[i].getName()));
                    } else {
                        zDelete = fileArrListFiles[i].delete();
                        Thread.sleep(2L);
                    }
                    if (!zDelete) {
                        return false;
                    }
                }
            }
            boolean zDelete2 = fileM2810c.delete();
            AbstractC1801d3.m1860a("delete " + obj + ":" + String.valueOf(zDelete2));
            return zDelete2;
        } catch (Exception e) {
            AbstractC1801d3.m1866d("DHFile.delete" + e);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m2809b(Object obj) {
        if (!(obj instanceof String)) {
            if (obj instanceof File) {
                return ((File) obj).exists();
            }
            return false;
        }
        String strSubstring = (String) obj;
        if (strSubstring.endsWith("/")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        return new File(strSubstring).exists();
    }

    /* renamed from: c */
    private static File m2810c(Object obj) {
        if (!(obj instanceof String)) {
            if (obj instanceof File) {
                return (File) obj;
            }
            return null;
        }
        String strSubstring = (String) obj;
        if (strSubstring.endsWith("/")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        return new File(strSubstring);
    }

    /* renamed from: d */
    public static InputStream m2811d(Object obj) {
        File file;
        if (obj instanceof String) {
            String strSubstring = (String) obj;
            if (strSubstring.startsWith(DeviceInfo.FILE_PROTOCOL)) {
                strSubstring = strSubstring.substring(7);
            }
            file = new File(strSubstring);
        } else {
            file = obj instanceof File ? (File) obj : null;
        }
        if (file == null || !file.exists() || file.isDirectory()) {
            return null;
        }
        try {
            return new FileInputStream(file);
        } catch (FileNotFoundException unused) {
            AbstractC1801d3.m1863b("uniAD", "DHFile getInputStream not found file: " + file.getPath());
            return null;
        } catch (SecurityException e) {
            AbstractC1801d3.m1866d("getInputStream2" + e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0067 A[EXC_TOP_SPLITTER, PHI: r4
  0x0067: PHI (r4v8 java.io.InputStream) = (r4v5 java.io.InputStream), (r4v6 java.io.InputStream), (r4v7 java.io.InputStream), (r4v10 java.io.InputStream) binds: [B:32:0x004f, B:27:0x003b, B:36:0x0065, B:19:0x0023] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m2812e(Object obj) throws Throwable {
        InputStream inputStreamM2811d;
        ?? r3 = 0;
        try {
            try {
                inputStreamM2811d = m2811d(obj);
            } catch (Throwable th) {
                th = th;
                r3 = obj;
                if (r3 != 0) {
                    try {
                        r3.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e2) {
            e = e2;
            inputStreamM2811d = null;
        } catch (IOException e3) {
            e = e3;
            inputStreamM2811d = null;
        } catch (SecurityException e4) {
            e = e4;
            inputStreamM2811d = null;
        } catch (Throwable th2) {
            th = th2;
            if (r3 != 0) {
            }
            throw th;
        }
        if (inputStreamM2811d == null) {
            if (inputStreamM2811d != null) {
                inputStreamM2811d.close();
            }
            return null;
        }
        try {
            byte[] bArrM2808a = m2808a(inputStreamM2811d);
            try {
                inputStreamM2811d.close();
                return bArrM2808a;
            } catch (IOException e5) {
                e5.printStackTrace();
                return bArrM2808a;
            }
        } catch (FileNotFoundException e6) {
            e = e6;
            AbstractC1801d3.m1860a("readAll 0:" + e.getLocalizedMessage());
            if (inputStreamM2811d != null) {
            }
            return null;
        } catch (IOException e7) {
            e = e7;
            AbstractC1801d3.m1866d("readAll 2:" + e);
            if (inputStreamM2811d != null) {
                try {
                    inputStreamM2811d.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            return null;
        } catch (SecurityException e9) {
            e = e9;
            AbstractC1801d3.m1866d("readAll 1:" + e);
            if (inputStreamM2811d != null) {
                inputStreamM2811d.close();
            }
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m2808a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[DHFile.BUF_SIZE];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                m2803a((OutputStream) byteArrayOutputStream);
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* renamed from: a */
    public static void m2803a(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static boolean m2806a(String str) {
        return m2809b(m2810c(str));
    }

    /* renamed from: a */
    public static void m2804a(byte[] bArr, int i, String str) throws IOException {
        FileOutputStream fileOutputStream;
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            AbstractC1801d3.m1860a(str + "cannot create!");
            return;
        }
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rws");
                randomAccessFile.setLength(bArr.length + i);
                randomAccessFile.seek(i);
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                return;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return;
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        try {
            file.createNewFile();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e4) {
            e4.printStackTrace();
            fileOutputStream = null;
        }
        if (fileOutputStream != null) {
            try {
                if (bArr != null) {
                    try {
                        fileOutputStream.write(bArr, 0, bArr.length);
                        fileOutputStream.flush();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static void m2802a(InputStream inputStream, String str) throws IOException {
        FileOutputStream fileOutputStream;
        byte[] bArr;
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            AbstractC1801d3.m1860a(str + "cannot create!");
            return;
        }
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rws");
                randomAccessFile.seek(file.length());
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int i = inputStream.read(bArr2, 0, 8192);
                    if (i != -1) {
                        randomAccessFile.write(bArr2, 0, i);
                    } else {
                        randomAccessFile.close();
                        return;
                    }
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            try {
                file.createNewFile();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (FileNotFoundException e4) {
                e4.printStackTrace();
                fileOutputStream = null;
            }
            if (fileOutputStream != null) {
                try {
                    try {
                        bArr = new byte[8192];
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    while (true) {
                        int i2 = inputStream.read(bArr, 0, 8192);
                        if (i2 != -1) {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                        try {
                            fileOutputStream.close();
                            return;
                        } catch (IOException e6) {
                            e6.printStackTrace();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m2807a(String str, String str2) throws IOException {
        try {
            File file = new File(str);
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                return false;
            }
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (-1 != i) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
