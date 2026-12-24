package io.dcloud.p037js.file;

import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.constant.AbsoluteConst;
import java.io.File;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.js.file.a */
/* loaded from: classes2.dex */
public abstract class AbstractC1739a {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.file.a$a */
    static class a {

        /* renamed from: a */
        long f1521a;

        /* renamed from: b */
        long f1522b;

        /* renamed from: c */
        int f1523c = 0;

        /* renamed from: d */
        int f1524d = 0;

        a() {
        }

        /* renamed from: a */
        public JSONObject m1623a() {
            try {
                return new JSONObject(String.format(Locale.ENGLISH, "{lastModifiedDate : %d,size : %d,directoryCount : %d,fileCount : %d}", Long.valueOf(this.f1521a), Long.valueOf(this.f1522b), Integer.valueOf(this.f1523c), Integer.valueOf(this.f1524d)));
            } catch (JSONException e) {
                e.printStackTrace();
                return new JSONObject();
            }
        }
    }

    /* renamed from: a */
    protected static JSONObject m1616a(String str, long j, long j2, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lastModifiedDate", j);
            jSONObject.put("type", str);
            jSONObject.put(AbsoluteConst.JSON_KEY_SIZE, j2);
            jSONObject.put("name", str2);
            jSONObject.put("fullPath", str3);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: b */
    protected static JSONArray m1622b(String str, String str2) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str3 = File.separator;
        sb.append(str.endsWith(str3) ? "" : str3);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        if (str2.endsWith(str3)) {
            str3 = "";
        }
        sb2.append(str3);
        String string2 = sb2.toString();
        String[] list = new File(string).list();
        if (list != null) {
            for (int i = 0; i < list.length; i++) {
                String str4 = string + list[i];
                File file = new File(str4);
                JSONObject jSONObject = new JSONObject();
                boolean zIsDirectory = file.isDirectory();
                String str5 = list[i];
                String str6 = string2 + str5;
                try {
                    jSONObject.put("isDirectory", zIsDirectory);
                    jSONObject.put("isFile", !zIsDirectory);
                    jSONObject.put("name", str5);
                    jSONObject.put("remoteURL", str6);
                    jSONObject.put("fullPath", str4);
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    protected static JSONObject m1615a(String str, int i, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("type", i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", str2);
            jSONObject2.put("fullPath", str3);
            jSONObject2.put("remoteURL", str4);
            jSONObject.put("root", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    protected static JSONObject m1618a(String str, String str2, String str3, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isDirectory", z);
            jSONObject.put("isFile", !z);
            jSONObject.put("name", str);
            jSONObject.put("remoteURL", str3);
            jSONObject.put("fullPath", str2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    protected static JSONObject m1619a(String str, String str2, boolean z, String str3, String str4, int i, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("isDirectory", z);
            jSONObject2.put("isFile", !z);
            jSONObject2.put("name", str);
            jSONObject2.put("remoteURL", str3);
            jSONObject2.put("fullPath", str2);
            jSONObject2.put("fsName", str4);
            jSONObject2.put("type", i);
            jSONObject2.put("fsRoot", jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject2;
        }
    }

    /* renamed from: a */
    public static JSONObject m1617a(String str, String str2) {
        File file = new File(str);
        return m1616a(str2, file.lastModified(), DHFile.getFileSize(file), file.getName(), str);
    }

    /* renamed from: a */
    public static JSONObject m1620a(String str, boolean z) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        a aVar = new a();
        aVar.f1521a = file.lastModified();
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    m1621a(file2, aVar, z);
                }
            }
        } else {
            aVar.f1522b = file.length();
        }
        return aVar.m1623a();
    }

    /* renamed from: a */
    public static void m1621a(File file, a aVar, boolean z) {
        File[] fileArrListFiles;
        if (file.isDirectory()) {
            if (z && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    m1621a(file2, aVar, z);
                }
            }
            aVar.f1523c++;
            return;
        }
        aVar.f1522b += file.length();
        aVar.f1524d++;
    }
}
