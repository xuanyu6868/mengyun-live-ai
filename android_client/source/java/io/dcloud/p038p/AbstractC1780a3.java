package io.dcloud.p038p;

import android.util.Log;
import io.dcloud.common.adapter.util.Logger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.a3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1780a3 extends Logger {

    /* renamed from: a */
    private static String f1607a;

    /* renamed from: b */
    private static File f1608b;

    /* renamed from: c */
    private static Boolean f1609c = Boolean.TRUE;

    private static void WriteLogToSDcard(String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        String strGenerateLog = Logger.generateLog(str, str2, str3);
        if (f1608b == null || strGenerateLog == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(f1608b, true);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            fileOutputStream.write(strGenerateLog.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static void m1675a(String str) throws IOException, ParseException {
        if (f1609c.booleanValue()) {
            f1607a = str;
            storeLogToSDcard();
            f1609c = Boolean.FALSE;
        }
    }

    /* renamed from: d */
    public static void m1677d(String str, String str2) throws Throwable {
        Log.d(str, str2);
        WriteLogToSDcard(Logger.f529D, str, str2);
    }

    /* renamed from: e */
    public static void m1678e(String str, String str2) throws Throwable {
        Log.e(str, str2);
        WriteLogToSDcard(Logger.f530E, str, str2);
    }

    /* renamed from: i */
    public static void m1679i(String str, String str2) throws Throwable {
        Log.i(str, str2);
        WriteLogToSDcard(Logger.f531I, str, str2);
    }

    public static void storeLogToSDcard() throws IOException, ParseException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(f1607a).append(File.separatorChar).append(Logger.generateTimeStamp(Boolean.FALSE)).append(".log");
        File file = new File(f1607a);
        f1608b = new File(stringBuffer.toString());
        if (file.exists()) {
            Logger.deleteOldLog(file);
        } else {
            file.mkdirs();
        }
        if (f1608b.exists()) {
            return;
        }
        try {
            f1608b.createNewFile();
        } catch (IOException e) {
            f1608b = null;
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m1676a(String str, String str2) throws Throwable {
        Log.i(str, str2);
        WriteLogToSDcard(Logger.f532W, str, str2);
    }
}
