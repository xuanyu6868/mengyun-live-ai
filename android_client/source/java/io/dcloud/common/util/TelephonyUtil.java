package io.dcloud.common.util;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.hjq.permissions.Permission;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.adapter.p027io.DHFile;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.p038p.AbstractC1813f1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class TelephonyUtil {
    private static String AIDKEY = "aid";
    private static String AId = "";
    private static String IMEI1_KEY = "II1";
    private static String IMEI2_KEY = "II2";
    private static String[] MultiIMEITemp = null;
    private static String MultiIMEI_KEY = "mmikey";
    private static final String OLD_UUID_FILE_NAME = ".imei.txt";
    public static final String TAG = "TelephonyUtil";
    private static final String UUID_FILE_NAME = ".DC4278477faeb9.txt";
    private static boolean isGetAId = false;
    private static boolean isGetMultiIMEI = false;
    private static String randomId = null;
    private static String sImei = "";
    private static String sOriginalImeiAndBakInfo;
    private static Boolean isGetRdId = Boolean.FALSE;
    private static String sIMSI = null;
    private static boolean isGetIMSI = false;
    private static String IMSI_KEY = "isi";
    private static String sMac = null;
    private static boolean isGetMac = false;
    private static String MAC_KEY = "mc";
    private static String mImei = "";

    private static boolean checkPseudoData(String str) {
        if (PdrUtil.isEmpty(str) || str.contains("000000")) {
            return true;
        }
        str.hashCode();
        switch (str) {
        }
        return true;
    }

    private static String createRandomBSFile(Context context, File file, File file2, String str) throws IOException {
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        String strReplaceAll = UUID.randomUUID().toString().replaceAll(Operators.SUB, "").replaceAll("\n", "");
        byte[] bytes = strReplaceAll.getBytes();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bytes);
            fileOutputStream.flush();
            fileOutputStream.close();
            if (!FileUtil.needMediaStoreOpenFile(context) && file2 != null) {
                DHFile.copyFile(file.getPath(), file2.getPath());
                return strReplaceAll;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return strReplaceAll;
    }

    public static String getAId(Context context) {
        if (!isGetAId) {
            if (ContextCompat.checkSelfPermission(context, Permission.READ_PHONE_STATE) != 0) {
                return AId;
            }
            SharedPreferences orCreateBundle = C1370SP.getOrCreateBundle(context, C1370SP.N_DEVICE_INFO);
            if (orCreateBundle.contains(AIDKEY)) {
                String string = orCreateBundle.getString(AIDKEY, null);
                if (!PdrUtil.isEmpty(string)) {
                    AId = Base64.decodeString(string, true, 10);
                }
            } else {
                String string2 = Settings.Secure.getString(context.getContentResolver(), AbstractC1813f1.m1987a("aWZsemdhbFdhbA=="));
                AId = string2;
                C1370SP.setBundleData(orCreateBundle, AIDKEY, PdrUtil.isEmpty(string2) ? AId : Base64.encodeString(AId, true, 10));
            }
            isGetAId = true;
        }
        return AId;
    }

    private static String getAPSubId(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        if (!AppRuntime.hasPrivacyForNotShown(context)) {
            return "";
        }
        try {
            Object objInvokeMethod = ReflectUtils.invokeMethod(context.getSystemService("phone"), AbstractC1813f1.m1987a("b218W31qe2t6YWptekFs"), new Class[0], new Object[0]);
            if (objInvokeMethod != null) {
                return (String) objInvokeMethod;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getDCloudDeviceID(Context context) throws NoSuchAlgorithmException {
        String strJoin;
        String bundleData = C1370SP.getBundleData(context, BaseInfo.PDR, "android_device_dcloud_id");
        if (!checkPseudoData(bundleData)) {
            return bundleData;
        }
        if (Build.VERSION.SDK_INT <= 28 || PdrUtil.isEmpty(DeviceInfo.oaids)) {
            strJoin = "";
        } else {
            String[] strArrSplit = DeviceInfo.oaids.split("\\|");
            if (strArrSplit.length > 0) {
                strJoin = strArrSplit[0];
            }
        }
        if (checkPseudoData(strJoin)) {
            String[] strArr = MultiIMEITemp;
            strJoin = strArr != null ? TextUtils.join(",", strArr) : "";
            if (checkPseudoData(strJoin)) {
                strJoin = getRandomId(context);
                if (checkPseudoData(strJoin)) {
                    strJoin = "";
                }
            }
        }
        if (PdrUtil.isEmpty(strJoin)) {
            return "";
        }
        String strMd5LowerCase32Bit = Md5Utils.md5LowerCase32Bit(strJoin);
        C1370SP.setBundleData(context, BaseInfo.PDR, "android_device_dcloud_id", strMd5LowerCase32Bit);
        return strMd5LowerCase32Bit;
    }

    public static String getIMEI(Context context) {
        return getIMEI(context, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] getMultiIMEI(Context context) throws JSONException {
        String strOptString;
        String strOptString2;
        JSONObject jSONObject;
        if (ContextCompat.checkSelfPermission(context, Permission.READ_PHONE_STATE) != 0) {
            return null;
        }
        if (AppRuntime.hasPrivacyForNotShown(context)) {
            return MultiIMEITemp;
        }
        if (isGetMultiIMEI) {
            return MultiIMEITemp;
        }
        SharedPreferences orCreateBundle = C1370SP.getOrCreateBundle(context, C1370SP.N_DEVICE_INFO);
        if (orCreateBundle.contains(MultiIMEI_KEY)) {
            String string = orCreateBundle.getString(MultiIMEI_KEY, null);
            if (PdrUtil.isEmpty(string)) {
                strOptString = null;
                strOptString2 = null;
            } else {
                try {
                    jSONObject = new JSONObject(Base64.decodeString(string, true, 10));
                    strOptString = jSONObject.optString(IMEI1_KEY);
                } catch (JSONException unused) {
                    strOptString = null;
                }
                try {
                    strOptString2 = jSONObject.optString(IMEI2_KEY);
                } catch (JSONException unused2) {
                    strOptString2 = null;
                    isGetMultiIMEI = true;
                    if (isUnValid(strOptString)) {
                        if (isUnValid(strOptString)) {
                        }
                    }
                    isGetMultiIMEI = true;
                    return MultiIMEITemp;
                }
            }
            isGetMultiIMEI = true;
        } else {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            try {
                strOptString = (String) PlatformUtil.invokeMethod(telephonyManager.getClass().getName(), "getDeviceId", telephonyManager);
                if (isUnValid(strOptString)) {
                    strOptString = null;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(IMEI1_KEY, strOptString);
                    jSONObject2.put(IMEI2_KEY, (Object) null);
                    C1370SP.setBundleData(orCreateBundle, MultiIMEI_KEY, Base64.encodeString(jSONObject2.toString(), true, 10));
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                strOptString = null;
            }
            strOptString2 = null;
        }
        if (isUnValid(strOptString) && !isUnValid(strOptString2)) {
            MultiIMEITemp = new String[]{strOptString, strOptString2};
        } else if (isUnValid(strOptString)) {
            MultiIMEITemp = new String[]{strOptString};
        } else if (isUnValid(strOptString2)) {
            MultiIMEITemp = null;
        } else {
            MultiIMEITemp = new String[]{strOptString2};
        }
        isGetMultiIMEI = true;
        return MultiIMEITemp;
    }

    private static Object getPhoneInfo(int i, Context context) {
        try {
            Object systemService = context.getSystemService("phone");
            String strM1987a = AbstractC1813f1.m1987a("b218W31qe2t6YWptekFs");
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 21) {
                return ReflectUtils.invokeMethod(systemService, strM1987a, new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i)});
            }
            if (i2 == 21) {
                return ReflectUtils.invokeMethod(systemService, strM1987a, new Class[]{Long.TYPE}, new Object[]{Integer.valueOf(i)});
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb A[Catch: Exception -> 0x010e, all -> 0x011f, TryCatch #0 {Exception -> 0x010e, blocks: (B:30:0x00c4, B:36:0x00e2, B:38:0x00e8, B:40:0x00f2, B:41:0x00fc, B:33:0x00cb, B:35:0x00da), top: B:54:0x00c4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getRandomId(Context context) {
        boolean zNeedMediaStoreOpenFile;
        String string;
        File file;
        String str;
        File file2;
        String strSavePublicFile;
        if (isGetRdId.booleanValue()) {
            return randomId;
        }
        String string2 = null;
        try {
            zNeedMediaStoreOpenFile = FileUtil.needMediaStoreOpenFile(context);
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(OLD_UUID_FILE_NAME);
            string = sb.toString();
            file = new File(string);
            if (!file.exists()) {
                string = context.getFilesDir() + str2 + UUID_FILE_NAME;
                file = new File(string);
            }
            if ("mounted".equalsIgnoreCase(Environment.getExternalStorageState()) && !zNeedMediaStoreOpenFile && ContextCompat.checkSelfPermission(context, Permission.WRITE_EXTERNAL_STORAGE) == 0) {
                str = Environment.getExternalStorageDirectory() + str2 + OLD_UUID_FILE_NAME;
                file2 = new File(str);
                if (!file2.exists()) {
                    str = Environment.getExternalStorageDirectory() + str2 + UUID_FILE_NAME;
                    file2 = new File(str);
                }
            } else {
                str = null;
                file2 = null;
            }
            if (file.isDirectory()) {
                file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (file2 != null && file2.exists() && file2.length() > 0) {
            if (zNeedMediaStoreOpenFile) {
                try {
                    if (Build.VERSION.SDK_INT < 29) {
                        string2 = IOUtil.toString(new FileInputStream(file2));
                        if (!PdrUtil.isEmpty(string2)) {
                            string2 = string2.replace("\n", "");
                        }
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        if (!file.getParentFile().exists()) {
                            file.getParentFile().mkdirs();
                            file.createNewFile();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        fileOutputStream.write(string2.getBytes());
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                } catch (Exception unused) {
                }
                if (TextUtils.isEmpty(string2)) {
                    strSavePublicFile = savePublicFile(file, file2, string, str, context);
                }
            }
            randomId = string2;
            isGetRdId = Boolean.TRUE;
            return string2;
        }
        strSavePublicFile = savePublicFile(file, file2, string, str, context);
        string2 = strSavePublicFile;
        randomId = string2;
        isGetRdId = Boolean.TRUE;
        return string2;
    }

    public static String getSBBS(Context context, boolean z, boolean z2) {
        return getSBBS(context, z, z2, true);
    }

    private static int getSubId(int i, Context context) {
        Uri uri = Uri.parse("content://telephony/siminfo");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{"_id", "sim_id"}, "sim_id = ?", new String[]{String.valueOf(i)}, null);
        } catch (Exception unused) {
            if (cursorQuery == null) {
                return -1;
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            cursorQuery.close();
            return i2;
        }
        if (cursorQuery == null) {
            return -1;
        }
        cursorQuery.close();
        return -1;
    }

    @Deprecated
    public static String getWifiData(Context context) {
        Object objInvokeMethod;
        String strReplace = null;
        if (AppRuntime.hasPrivacyForNotShown(context)) {
            return null;
        }
        if (isGetMac) {
            return sMac;
        }
        SharedPreferences orCreateBundle = C1370SP.getOrCreateBundle(context, C1370SP.N_DEVICE_INFO);
        if (orCreateBundle.contains(MAC_KEY)) {
            String string = orCreateBundle.getString(MAC_KEY, null);
            if (!PdrUtil.isEmpty(string)) {
                sMac = Base64.decodeString(string, true, 10);
            }
        } else {
            Object systemService = context.getSystemService(AbstractC1813f1.m1987a("f2FuYQ=="));
            if (systemService != null && (objInvokeMethod = ReflectUtils.invokeMethod(systemService, AbstractC1813f1.m1987a("b218S2dmZm1rfGFnZkFmbmc"), new Class[0], new Object[0])) != null) {
                Object objInvokeMethod2 = ReflectUtils.invokeMethod(objInvokeMethod, AbstractC1813f1.m1987a("b218RWlrSWxsem17ew"), new Class[0], new Object[0]);
                String str = objInvokeMethod2 != null ? (String) objInvokeMethod2 : null;
                if (!TextUtils.isEmpty(str)) {
                    strReplace = str.replace(":", "");
                }
            }
            sMac = strReplace;
            C1370SP.setBundleData(orCreateBundle, MAC_KEY, PdrUtil.isEmpty(strReplace) ? sMac : Base64.encodeString(sMac, true, 10));
        }
        isGetMac = true;
        return sMac;
    }

    private static boolean isUnValid(String str) {
        return TextUtils.isEmpty(str) || str.contains("Unknown") || str.contains("00000000");
    }

    private static String savePublicFile(File file, File file2, String str, String str2, Context context) throws IOException {
        String string;
        if (!file.exists() || file.length() <= 0) {
            return createRandomBSFile(context, file, file2, UUID_FILE_NAME);
        }
        try {
            string = IOUtil.toString(new FileInputStream(file));
        } catch (Exception unused) {
            string = null;
        }
        try {
            if (!PdrUtil.isEmpty(string)) {
                string = string.replaceAll("\n", "");
            }
            if (file2 != null && !FileUtil.needMediaStoreOpenFile(context)) {
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                    file2.createNewFile();
                }
                DHFile.copyFile(str, str2);
                return string;
            }
            return string;
        } catch (Exception unused2) {
            return string == null ? createRandomBSFile(context, file, file2, UUID_FILE_NAME) : string;
        }
    }

    public static String updateIMEI(Context context) {
        if (!PdrUtil.isEmpty(mImei)) {
            return mImei;
        }
        String[] multiIMEI = getMultiIMEI(context);
        if (multiIMEI == null) {
            mImei = "";
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : multiIMEI) {
            sb.append(str);
            sb.append(",");
        }
        if (sb.lastIndexOf(",") >= sb.length() - 1) {
            String string = sb.deleteCharAt(sb.length() - 1).toString();
            mImei = string;
            return string;
        }
        String string2 = sb.toString();
        mImei = string2;
        return string2;
    }

    public static String getIMEI(Context context, boolean z) {
        return getIMEI(context, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097 A[PHI: r5
  0x0097: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v7 java.lang.String) binds: [B:49:0x0095, B:38:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114 A[Catch: all -> 0x011f, Exception -> 0x0121, TRY_LEAVE, TryCatch #8 {Exception -> 0x0121, blocks: (B:95:0x010e, B:97:0x0114), top: B:130:0x010e, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getSBBS(Context context, boolean z, boolean z2, boolean z3) throws Throwable {
        String strReplace;
        String str;
        String randomId2;
        boolean zIsUnValid;
        String aId;
        StringBuffer stringBuffer = new StringBuffer();
        if (z) {
            stringBuffer.append("|");
        }
        strReplace = "";
        if (context == null) {
            return z ? "|||||" : "";
        }
        if (AppRuntime.hasPrivacyForNotShown(context)) {
            z3 = false;
        }
        if (z && !TextUtils.isEmpty(sOriginalImeiAndBakInfo)) {
            return sOriginalImeiAndBakInfo;
        }
        if (!isUnValid(sImei) && !z) {
            return sImei;
        }
        if (isUnValid(sImei) || z) {
            if (z3) {
                try {
                    String[] multiIMEI = getMultiIMEI(context);
                    if (multiIMEI == null || multiIMEI.length <= 0) {
                        str = "";
                    } else {
                        str = multiIMEI[0];
                        try {
                            try {
                                if (multiIMEI.length > 1) {
                                    str = str + "," + multiIMEI[1];
                                }
                            } catch (Exception e) {
                                e = e;
                                Logger.m897e(TAG, "getsbbs exception==" + e.getMessage());
                                if (z) {
                                }
                                if (z) {
                                }
                                boolean zIsUnValid2 = isUnValid(sImei);
                                randomId2 = null;
                                if (z) {
                                }
                                zIsUnValid = isUnValid(sImei);
                                if (zIsUnValid) {
                                    try {
                                        try {
                                            randomId2 = getRandomId(context);
                                            if (zIsUnValid) {
                                            }
                                            if (z) {
                                            }
                                        } catch (Exception e2) {
                                            e2.printStackTrace();
                                            if (z) {
                                                if (!TextUtils.isEmpty(randomId2)) {
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        if (z) {
                                            stringBuffer.append(TextUtils.isEmpty(randomId2) ? "" : randomId2.replace("\n", "")).append("|");
                                        }
                                        throw th;
                                    }
                                }
                                if (!z) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            strReplace = str;
                            if (z) {
                                stringBuffer.append(strReplace).append("|");
                            }
                            throw th;
                        }
                    }
                    sImei = str;
                } catch (Exception e3) {
                    e = e3;
                    str = "";
                } catch (Throwable th3) {
                    th = th3;
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    stringBuffer.append(str).append("|");
                }
            } else if (z) {
                stringBuffer.append("|");
            }
        }
        if (z) {
            stringBuffer.append("|");
        }
        boolean zIsUnValid22 = isUnValid(sImei);
        randomId2 = null;
        if (z) {
            if (z3) {
                try {
                    aId = getAId(context);
                    if (zIsUnValid22) {
                        try {
                            try {
                                sImei = aId;
                            } catch (Exception e4) {
                                e = e4;
                                e.printStackTrace();
                                if (z) {
                                    if (TextUtils.isEmpty(aId)) {
                                    }
                                    stringBuffer.append(aId).append("|");
                                }
                                zIsUnValid = isUnValid(sImei);
                                if (zIsUnValid) {
                                }
                                if (!z) {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            randomId2 = aId;
                            if (z) {
                                stringBuffer.append(TextUtils.isEmpty(randomId2) ? "" : randomId2).append("|");
                            }
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    aId = null;
                } catch (Throwable th5) {
                    th = th5;
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    if (TextUtils.isEmpty(aId)) {
                        aId = "";
                    }
                    stringBuffer.append(aId).append("|");
                }
            } else if (z) {
                stringBuffer.append("|");
            }
        }
        zIsUnValid = isUnValid(sImei);
        if (zIsUnValid || z) {
            randomId2 = getRandomId(context);
            if (zIsUnValid) {
                sImei = randomId2;
            }
            if (z) {
                if (!TextUtils.isEmpty(randomId2)) {
                    strReplace = randomId2.replace("\n", "");
                }
                stringBuffer.append(strReplace).append("|");
            }
        }
        if (!z) {
            return sImei;
        }
        String string = stringBuffer.toString();
        sOriginalImeiAndBakInfo = string;
        return string;
    }

    public static String getSimOperator(Context context) {
        if (AppRuntime.hasPrivacyForNotShown(context)) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return telephonyManager.getSimState() == 5 ? telephonyManager.getSimOperator() : "";
    }

    public static String getIMEI(Context context, boolean z, boolean z2) {
        return getSBBS(context, z, z2);
    }

    public static String getIMEIS(Context context) {
        try {
            String[] multiIMEI = getMultiIMEI(context);
            return multiIMEI != null ? TextUtils.join(",", multiIMEI) : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getIMSI(Context context) {
        if (context == null) {
            return "";
        }
        if (ContextCompat.checkSelfPermission(context, Permission.READ_PHONE_STATE) != 0) {
            return "";
        }
        boolean zHasPrivacyForNotShown = AppRuntime.hasPrivacyForNotShown(context);
        if (!isGetIMSI && !zHasPrivacyForNotShown) {
            String str = sIMSI;
            if (str != null) {
                return str;
            }
            SharedPreferences orCreateBundle = C1370SP.getOrCreateBundle(context, C1370SP.N_DEVICE_INFO);
            if (orCreateBundle.contains(IMSI_KEY)) {
                String string = orCreateBundle.getString(IMSI_KEY, null);
                if (!PdrUtil.isEmpty(string)) {
                    sIMSI = Base64.decodeString(string, true, 10);
                }
            } else {
                int subId = getSubId(0, context);
                int subId2 = getSubId(1, context);
                if (subId == -1 && subId2 == -1) {
                    sIMSI = getAPSubId(context);
                } else {
                    String str2 = (String) getPhoneInfo(subId, context);
                    String str3 = (String) getPhoneInfo(subId2, context);
                    if (!PdrUtil.isEmpty(str2)) {
                        sIMSI = str2;
                        if (!PdrUtil.isEmpty(str3) && !str2.equals(str3)) {
                            sIMSI += "," + str3;
                        }
                    } else if (!PdrUtil.isEmpty(str3)) {
                        sIMSI = str3;
                    } else {
                        sIMSI = getAPSubId(context);
                    }
                }
                C1370SP.setBundleData(orCreateBundle, IMSI_KEY, PdrUtil.isEmpty(sIMSI) ? sIMSI : Base64.encodeString(sIMSI, true, 10));
            }
            isGetIMSI = true;
            return sIMSI;
        }
        return sIMSI;
    }
}
