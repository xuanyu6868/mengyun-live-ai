package io.dcloud.common.util;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.weex.p022el.parse.Operators;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class AppConsoleLogUtil {
    private static int LOG_MAXLENGTH = 1000;
    private static String TAG = "console";
    private static DCAPPLogWatcher mWatcher;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface DCAPPLogWatcher {
        /* renamed from: i */
        void m1233i(String str, String str2);
    }

    public static synchronized void DCLog(String str, String str2) {
        if (BaseInfo.SyncDebug) {
            if (TextUtils.isEmpty(str)) {
                Log.i(TAG, str);
                return;
            }
            int length = str.length();
            String str3 = Operators.ARRAY_START_STR + str2 + Operators.ARRAY_END_STR;
            if (length <= LOG_MAXLENGTH) {
                Log.i(TAG, str3 + str);
                notifyLog(str3, str);
                return;
            }
            int iHashCode = str.hashCode();
            String str4 = "[___Connect_" + iHashCode + "___]";
            String str5 = "[___Connect_" + iHashCode + "___END]";
            int i = 0;
            while (i < length) {
                int i2 = length - i;
                int i3 = LOG_MAXLENGTH;
                int i4 = i2 >= i3 ? i3 + i : length;
                String strSubstring = str.substring(i, i4);
                if (i4 == length) {
                    Log.i(TAG, str3 + str4 + strSubstring + str5);
                    StringBuilder sb = new StringBuilder();
                    sb.append(str4);
                    sb.append(strSubstring);
                    sb.append(str5);
                    notifyLog(str3, sb.toString());
                } else {
                    Log.i(TAG, str3 + str4 + strSubstring);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str4);
                    sb2.append(strSubstring);
                    notifyLog(str3, sb2.toString());
                }
                i = i4;
            }
        }
    }

    public static void log(String str) {
        Log.i(TAG, str);
    }

    private static void notifyLog(String str, String str2) {
        DCAPPLogWatcher dCAPPLogWatcher = mWatcher;
        if (dCAPPLogWatcher == null) {
            return;
        }
        dCAPPLogWatcher.m1233i(str, str2);
    }

    public static void setWatcher(DCAPPLogWatcher dCAPPLogWatcher) {
        mWatcher = dCAPPLogWatcher;
    }
}
