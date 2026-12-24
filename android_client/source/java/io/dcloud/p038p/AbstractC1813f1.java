package io.dcloud.p038p;

import android.content.Context;
import io.dcloud.common.DHInterface.IConfusionMgr;
import io.dcloud.common.DHInterface.INativeAppInfo;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.f1 */
/* loaded from: classes2.dex */
public abstract class AbstractC1813f1 {

    /* renamed from: a */
    private static IConfusionMgr f1897a;

    /* renamed from: a */
    public static void m1989a(INativeAppInfo iNativeAppInfo) {
        if (iNativeAppInfo != null) {
            f1897a = iNativeAppInfo.getCofusionMgr();
        }
    }

    /* renamed from: b */
    public static String m1992b(String str, boolean z, int i) {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.encodeString(str, z, i);
        }
        return null;
    }

    /* renamed from: c */
    public static String m1993c() {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.getSK();
        }
        return null;
    }

    /* renamed from: d */
    public static String m1994d() {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.getSPK();
        }
        return null;
    }

    /* renamed from: e */
    public static String m1995e() {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.getSQK();
        }
        return null;
    }

    /* renamed from: a */
    public static String m1988a(String str, boolean z, int i) {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.decodeString(str, z, i);
        }
        return null;
    }

    /* renamed from: b */
    public static String m1991b(String str) {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.decryptStr(str);
        }
        return null;
    }

    /* renamed from: a */
    public static String m1986a(Context context, byte[] bArr) {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.handleEncryption(context, bArr);
        }
        return null;
    }

    /* renamed from: b */
    public static String m1990b() {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.getSIV();
        }
        return null;
    }

    /* renamed from: a */
    public static String m1987a(String str) {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.decodeString(str);
        }
        return null;
    }

    /* renamed from: a */
    public static String m1985a() {
        IConfusionMgr iConfusionMgr = f1897a;
        if (iConfusionMgr != null) {
            return iConfusionMgr.getS5DS();
        }
        return null;
    }
}
