package com.taobao.weex.bridge;

import com.taobao.weex.common.WXModule;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes.dex */
public interface ModuleFactory<T extends WXModule> extends JavascriptInvokable {
    T buildInstance();
}
