package io.dcloud.common.util;

import android.webkit.JavascriptInterface;
import io.dcloud.common.DHInterface.IJsInterface;
import io.dcloud.common.adapter.util.MessageHandler;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class Birdge implements IJsInterface, MessageHandler.IMessages {
    IJsInterface mJsInterface;

    public Birdge(IJsInterface iJsInterface) {
        this.mJsInterface = iJsInterface;
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    @Deprecated
    public String exec(String str, String str2, String str3) {
        return this.mJsInterface.exec(str, str2, str3);
    }

    @Override // io.dcloud.common.adapter.util.MessageHandler.IMessages
    public void execute(Object obj) {
        this.mJsInterface.forceStop((String) obj);
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    @JavascriptInterface
    public void forceStop(String str) {
        MessageHandler.sendMessage(this, str);
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    @JavascriptInterface
    public String prompt(String str, String str2) {
        return this.mJsInterface.prompt(str, str2);
    }

    @Override // io.dcloud.common.DHInterface.IJsInterface
    public String exec(String str, String str2, JSONArray jSONArray) {
        return this.mJsInterface.exec(str, str2, jSONArray);
    }
}
