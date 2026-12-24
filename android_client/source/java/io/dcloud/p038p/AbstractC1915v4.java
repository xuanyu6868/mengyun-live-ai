package io.dcloud.p038p;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.util.TelephonyUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.UUID;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.v4 */
/* loaded from: classes2.dex */
public abstract class AbstractC1915v4 {

    /* renamed from: a */
    private static String f2429a = "";

    /* renamed from: b */
    private static String f2430b;

    /* renamed from: c */
    private static String f2431c;

    /* renamed from: a */
    private static boolean m2798a(String str) {
        return TextUtils.isEmpty(str) || str.contains("Unknown") || str.contains("00000000");
    }

    /* renamed from: b */
    private static StringBuilder m2799b(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                inputStream.close();
                return sb;
            }
            sb.append(line);
            sb.append("\n");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0115 A[PHI: r1
  0x0115: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:84:0x0112, B:76:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m2795a(Context context, boolean z, boolean z2) throws NoSuchMethodException, SecurityException {
        String strReplace;
        String strM2793a = null;
        try {
            String str = TelephonyUtil.TAG;
            Class cls = Boolean.TYPE;
            Method method = TelephonyUtil.class.getMethod("getSBBS", Context.class, cls, cls, cls);
            Boolean boolValueOf = Boolean.valueOf(C1791c0.m1780a().m1794a(context));
            Boolean bool = Boolean.TRUE;
            return (String) method.invoke(null, context, bool, bool, boolValueOf);
        } catch (Exception e) {
            if (AbstractC1923x0.f2499a) {
                e.printStackTrace();
            }
            StringBuffer stringBuffer = new StringBuffer();
            if (z) {
                stringBuffer.append("|");
            }
            strReplace = "";
            if (context == null) {
                return z ? "|||||" : "";
            }
            if (z2) {
                if (z && !TextUtils.isEmpty(f2431c)) {
                    return f2431c;
                }
                if (!m2798a(f2429a) && !z) {
                    return f2429a;
                }
            } else {
                if (z && !TextUtils.isEmpty(f2430b)) {
                    return f2430b;
                }
                if (!m2798a(f2429a) && !z) {
                    return f2429a;
                }
            }
            String[] strArrM3010e = AbstractC1936z1.m3010e(context);
            if (!m2798a(f2429a) && !z) {
                return f2429a;
            }
            if (strArrM3010e != null) {
                f2429a = TextUtils.join(",", strArrM3010e);
            } else {
                f2429a = "";
            }
            if (z) {
                stringBuffer.append(f2429a).append("|");
            }
            if (z) {
                stringBuffer.append("|");
            }
            boolean zM2798a = m2798a(f2429a);
            if (!zM2798a && !z) {
                return f2429a;
            }
            String strM3004a = AbstractC1936z1.m3004a(context);
            if (zM2798a) {
                f2429a = strM3004a;
            }
            if (z) {
                if (TextUtils.isEmpty(strM3004a)) {
                    strM3004a = "";
                }
                stringBuffer.append(strM3004a).append("|");
            }
            boolean zM2798a2 = m2798a(f2429a);
            if (!zM2798a2 && !z) {
                return f2429a;
            }
            try {
                try {
                    strM2793a = m2793a(context);
                    if (zM2798a2) {
                        f2429a = strM2793a;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    if (z) {
                        if (!TextUtils.isEmpty(strM2793a)) {
                        }
                        stringBuffer.append(strReplace).append("|");
                    }
                }
                if (z) {
                    if (!TextUtils.isEmpty(strM2793a)) {
                        strReplace = strM2793a.replace("\n", "");
                    }
                    stringBuffer.append(strReplace).append("|");
                }
                f2430b = URLEncoder.encode(Base64.encodeToString(AbstractC1797d.m1843b(stringBuffer.toString().getBytes(), AbstractC1820g1.m2025b(), AbstractC1820g1.m2023a()), 2)) + "&ie=1";
                String string = stringBuffer.toString();
                f2431c = string;
                return z2 ? string : f2430b;
            } catch (Throwable th) {
                if (z) {
                    stringBuffer.append(TextUtils.isEmpty(strM2793a) ? "" : strM2793a.replace("\n", "")).append("|");
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8 A[Catch: Exception -> 0x00ed, all -> 0x00fe, TryCatch #1 {Exception -> 0x00ed, blocks: (B:24:0x00b1, B:28:0x00c1, B:30:0x00c7, B:32:0x00d1, B:33:0x00db, B:27:0x00b8), top: B:46:0x00b1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m2793a(Context context) {
        String str;
        File file;
        String strM2796a;
        String strM2797a = null;
        try {
            boolean zM2443a = AbstractC1858m1.m2443a(context);
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(".imei.txt");
            String string = sb.toString();
            File file2 = new File(string);
            if (!file2.exists()) {
                string = context.getFilesDir() + str2 + ".DC4278477faeb9.txt";
                file2 = new File(string);
            }
            if (!"mounted".equalsIgnoreCase(Environment.getExternalStorageState()) || zM2443a) {
                str = null;
                file = null;
            } else {
                str = Environment.getExternalStorageDirectory() + str2 + ".imei.txt";
                file = new File(str);
                if (!file.exists()) {
                    str = Environment.getExternalStorageDirectory() + str2 + ".DC4278477faeb9.txt";
                    file = new File(str);
                }
            }
            if (file2.isDirectory()) {
                file2.delete();
            }
            if (file == null || !file.exists() || file.length() <= 0) {
                strM2796a = m2796a(file2, file, string, str, context);
            } else if (zM2443a) {
                try {
                    if (Build.VERSION.SDK_INT < 29) {
                        strM2797a = m2797a(new FileInputStream(file));
                    }
                    if (!TextUtils.isEmpty(strM2797a)) {
                        if (!file2.getParentFile().exists()) {
                            file2.getParentFile().mkdirs();
                            file2.createNewFile();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(strM2797a.getBytes());
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                } catch (Exception unused) {
                }
                if (!TextUtils.isEmpty(strM2797a)) {
                    return strM2797a;
                }
                strM2796a = m2796a(file2, file, string, str, context);
            }
            return strM2796a;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m2796a(File file, File file2, String str, String str2, Context context) throws IOException {
        String strM2797a;
        if (file.exists() && file.length() > 0) {
            try {
                strM2797a = m2797a(new FileInputStream(file));
                if (file2 != null) {
                    try {
                        if (!AbstractC1858m1.m2443a(context)) {
                            if (!file2.getParentFile().exists()) {
                                file2.getParentFile().mkdirs();
                                file2.createNewFile();
                            }
                            AbstractC1917w0.m2807a(str, str2);
                            return strM2797a;
                        }
                    } catch (Exception unused) {
                        return strM2797a == null ? m2794a(context, file, file2, ".DC4278477faeb9.txt") : strM2797a;
                    }
                }
                return strM2797a;
            } catch (Exception unused2) {
                strM2797a = null;
            }
        } else {
            return m2794a(context, file, file2, ".DC4278477faeb9.txt");
        }
    }

    /* renamed from: a */
    private static String m2794a(Context context, File file, File file2, String str) throws IOException {
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        String strReplace = UUID.randomUUID().toString().replaceAll(Operators.SUB, "").replace("\n", "");
        byte[] bytes = strReplace.getBytes();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bytes);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (AbstractC1858m1.m2443a(context)) {
            return strReplace;
        }
        AbstractC1917w0.m2807a(file.getPath(), file2.getPath());
        return strReplace;
    }

    /* renamed from: a */
    public static String m2797a(InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        return m2799b(inputStream).toString();
    }
}
