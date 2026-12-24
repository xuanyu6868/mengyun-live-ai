package io.dcloud.common.util;

import com.taobao.weex.p022el.parse.Operators;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class JsEventUtil {
    public static String broadcastEvents_format(String str, String str2, boolean z, String... strArr) {
        StringBuilder sb = new StringBuilder("{evt:'%s',args:");
        sb.append(z ? "'%s'" : "%s");
        sb.append(",callbackId:'%s'}");
        return StringUtil.format(sb.toString(), str, str2, strArr);
    }

    public static String eventListener_format(String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder("{evt:'%s',args:");
        sb.append(z ? "'%s'" : "%s");
        sb.append(Operators.BLOCK_END_STR);
        return StringUtil.format(sb.toString(), str, str2);
    }
}
