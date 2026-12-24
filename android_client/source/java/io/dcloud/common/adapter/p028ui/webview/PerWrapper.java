package io.dcloud.common.adapter.p028ui.webview;

import io.dcloud.common.adapter.p028ui.AdaWebview;
import io.dcloud.common.adapter.util.PlatformUtil;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class PerWrapper {
    public String action;
    public JSONArray args;
    public boolean async;
    private Object result;
    public String service;
    public AdaWebview webview;

    public PerWrapper(Object obj, AdaWebview adaWebview, String str, String str2, JSONArray jSONArray, boolean z) {
        this.result = obj;
        this.webview = adaWebview;
        this.service = str;
        this.action = str2;
        this.args = jSONArray;
        this.async = z;
    }

    public void confirm(String str) {
        Object obj = this.result;
        if (obj != null) {
            PlatformUtil.invokeMethod(obj, "confirm", new Class[]{String.class}, str);
        }
    }
}
