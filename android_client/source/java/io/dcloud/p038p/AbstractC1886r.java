package io.dcloud.p038p;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.dcloud.android.widget.dialog.DCloudAlertDialog;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.LoadAppUtils;
import io.dcloud.common.util.Md5Utils;
import io.dcloud.common.util.ReflectUtils;
import io.dcloud.feature.internal.sdk.SDK;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.r */
/* loaded from: classes2.dex */
public abstract class AbstractC1886r {

    /* renamed from: a */
    public static String f2296a = "appid";

    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m2617a(Activity activity, IApp iApp) {
        String str;
        String string;
        String metaValue = AndroidResources.getMetaValue("DCLOUD_STREAMAPP_CHANNEL");
        if (TextUtils.isEmpty(metaValue) || metaValue == null) {
            str = null;
        } else {
            String[] strArrSplit = metaValue.split("\\|");
            if (strArrSplit.length > 2) {
                str = strArrSplit[2] + "|" + iApp.getConfusionMgr().decodeString(iApp.getConfusionMgr().getODS(), true, 50);
            }
        }
        try {
            string = ReflectUtils.getStaticObjectField(activity.getPackageName() + iApp.getConfusionMgr().decryptStr("&J}adlKgfnao"), iApp.getConfusionMgr().decryptStr("GIC")).toString();
        } catch (Exception unused) {
            string = "";
        }
        if (BaseInfo.SyncDebug || SDK.isUniMP || TextUtils.isEmpty(string) || m2620a(activity, iApp.obtainAppId(), LoadAppUtils.getAppSignatureSHA1(activity), string, str)) {
            return;
        }
        iApp.setStatus((byte) 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m2621a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    /* renamed from: a */
    private static boolean m2620a(Context context, String str, String str2, String str3, String str4) {
        String packageName = context.getPackageName();
        Locale locale = Locale.ENGLISH;
        String lowerCase = packageName.toLowerCase(locale);
        try {
            StringBuilder sb = new StringBuilder("|");
            int iCharAt = str3.charAt(0) - '0';
            if ((iCharAt & 1) != 1) {
                str = "";
            }
            sb.append(str);
            sb.append("|");
            if ((iCharAt & 2) != 2) {
                lowerCase = "";
            }
            sb.append(lowerCase);
            sb.append("|");
            if ((iCharAt & 4) != 4) {
                str2 = "";
            }
            sb.append(str2);
            sb.append("|");
            sb.append(str4);
            boolean zEquals = str3.equals((iCharAt + Md5Utils.md5(sb.toString())).toLowerCase(locale));
            if (!zEquals) {
                m2616a(iCharAt, context);
            }
            return zEquals;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static void m2616a(int i, Context context) {
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        boolean z3 = (i & 4) == 4;
        String string = "";
        if (!z && !z2 && !z3) {
            Process.killProcess(Process.myPid());
        } else if (z && z2 && z3) {
            string = context.getString(C1271R.string.dcloud_onlone_fail_tips_all);
        } else {
            String string2 = context.getString(C1271R.string.dcloud_onlone_fail_tips);
            String string3 = context.getString(C1271R.string.dcloud_tips_package_name);
            String string4 = context.getString(C1271R.string.dcloud_tips_certificate);
            if (z) {
                string = "" + f2296a + "、";
            }
            if (z2) {
                string = string + string3 + "、";
            }
            if (z3) {
                string = string + string4 + "、";
            }
            string = String.format(string2, string.substring(0, string.length() - 1));
        }
        m2618a(context, string);
    }

    /* renamed from: a */
    public static void m2618a(Context context, String str) {
        try {
            DCloudAlertDialog dCloudAlertDialog = new DCloudAlertDialog(context, AppRuntime.getAppDarkMode(context) ? DCloudAlertDialog.DARK_THEME : DCloudAlertDialog.LIGHT_THEME, true);
            dCloudAlertDialog.setTitle(str);
            dCloudAlertDialog.setButton(-2, context.getString(R.string.ok), new DialogInterface.OnClickListener() { // from class: io.dcloud.p.r$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AbstractC1886r.m2619a(dialogInterface, i);
                }
            });
            dCloudAlertDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: io.dcloud.p.r$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return AbstractC1886r.m2621a(dialogInterface, i, keyEvent);
                }
            });
            dCloudAlertDialog.setCancelable(false);
            dCloudAlertDialog.setCanceledOnTouchOutside(false);
            dCloudAlertDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2619a(DialogInterface dialogInterface, int i) {
        Process.killProcess(Process.myPid());
    }
}
