package io.dcloud.sdk.core.util;

import io.dcloud.p038p.C1804e;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class TidUtil {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getTid(String str, int i) {
        if (!C1804e.m1872b().m1875a(str)) {
            return str + i;
        }
        char c = 4;
        char c2 = 3;
        char c3 = 2;
        if (i == 1) {
            str.getClass();
            str.hashCode();
            switch (str) {
                case "bd":
                    return "131";
                case "gg":
                    return "1220";
                case "gm":
                    return "132";
                case "hw":
                    return "130";
                case "ks":
                    return "75";
                case "pg":
                    return "1221";
                case "csj":
                    return "68";
                case "gdt":
                    return "67";
                case "sgm":
                    return "110";
                default:
                    return "";
            }
        }
        if (i == 7) {
            str.getClass();
            str.hashCode();
            switch (str.hashCode()) {
                case 3302:
                    if (!str.equals(Const.TYPE_GM)) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case 3432:
                    if (str.equals(Const.TYPE_KS)) {
                        c = 1;
                        break;
                    }
                    break;
                case 98810:
                    if (str.equals(Const.TYPE_CSJ)) {
                        c = 2;
                        break;
                    }
                    break;
                case 102199:
                    if (str.equals(Const.TYPE_GDT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 113817:
                    if (!str.equals(Const.TYPE_SGM)) {
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return "96";
                case 1:
                    return "95";
                case 2:
                    return "94";
                case 3:
                    return "93";
                case 4:
                    return "97";
                default:
                    return "";
            }
        }
        if (i == 15) {
            str.getClass();
            str.hashCode();
            switch (str) {
                case "bd":
                    return "127";
                case "gg":
                    return "1230";
                case "gm":
                    return "128";
                case "hw":
                    return "126";
                case "ks":
                    return "125";
                case "pg":
                    return "1231";
                case "csj":
                    return "124";
                case "gdt":
                    return "123";
                case "sgm":
                    return "129";
                default:
                    return "";
            }
        }
        if (i == 4) {
            str.getClass();
            str.hashCode();
            switch (str) {
                case "bd":
                    return "78";
                case "gg":
                    return "1200";
                case "gm":
                    return "79";
                case "hw":
                    return "77";
                case "ks":
                    return "76";
                case "pg":
                    return "1201";
                case "csj":
                    return "73";
                case "gdt":
                    return "72";
                default:
                    return "";
            }
        }
        if (i == 5) {
            str.getClass();
            str.hashCode();
            switch (str.hashCode()) {
                case 3302:
                    if (!str.equals(Const.TYPE_GM)) {
                        c3 = 65535;
                        break;
                    } else {
                        c3 = 0;
                        break;
                    }
                case 3432:
                    if (str.equals(Const.TYPE_KS)) {
                        c3 = 1;
                        break;
                    }
                    break;
                case 102199:
                    if (!str.equals(Const.TYPE_GDT)) {
                    }
                    break;
            }
            switch (c3) {
                case 0:
                    return "1503";
                case 1:
                    return "1502";
                case 2:
                    return "1501";
            }
        }
        switch (i) {
            case 9:
                str.getClass();
                str.hashCode();
                switch (str) {
                    case "bd":
                        return "88";
                    case "gg":
                        return "1210";
                    case "gm":
                        return "89";
                    case "hw":
                        return "87";
                    case "ks":
                        return "85";
                    case "pg":
                        return "1211";
                    case "wm":
                        return "140";
                    case "csj":
                        return "84";
                    case "gdt":
                        return "83";
                    case "sgm":
                        return "86";
                    default:
                        return "";
                }
            case 10:
                str.getClass();
                str.hashCode();
                switch (str.hashCode()) {
                    case 3302:
                        if (!str.equals(Const.TYPE_GM)) {
                            c2 = 65535;
                            break;
                        } else {
                            c2 = 0;
                            break;
                        }
                    case 3432:
                        if (str.equals(Const.TYPE_KS)) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 98810:
                        if (str.equals(Const.TYPE_CSJ)) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 102199:
                        if (!str.equals(Const.TYPE_GDT)) {
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        return "106";
                    case 1:
                        return "105";
                    case 2:
                        return "104";
                    case 3:
                        return "103";
                    default:
                        return "";
                }
            case 11:
                break;
            default:
                return "";
        }
        str.getClass();
        return !str.equals(Const.TYPE_GM) ? "" : "1002111";
    }
}
