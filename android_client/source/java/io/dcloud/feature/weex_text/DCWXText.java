package io.dcloud.feature.weex_text;

import com.taobao.weex.WXSDKInstance;
import com.taobao.weex.annotation.Component;
import com.taobao.weex.p023ui.ComponentCreator;
import com.taobao.weex.p023ui.action.BasicComponentData;
import com.taobao.weex.p023ui.component.WXComponent;
import com.taobao.weex.p023ui.component.WXComponentProp;
import com.taobao.weex.p023ui.component.WXText;
import com.taobao.weex.p023ui.component.WXVContainer;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
@Component(lazyload = false)
/* loaded from: classes2.dex */
public class DCWXText extends WXText {

    /* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
    public static class Creator implements ComponentCreator {
        @Override // com.taobao.weex.p023ui.ComponentCreator
        public WXComponent createInstance(WXSDKInstance wXSDKInstance, WXVContainer wXVContainer, BasicComponentData basicComponentData) {
            return new DCWXText(wXSDKInstance, wXVContainer, basicComponentData);
        }
    }

    public DCWXText(WXSDKInstance wXSDKInstance, WXVContainer wXVContainer, BasicComponentData basicComponentData) {
        super(wXSDKInstance, wXVContainer, basicComponentData);
        setContentBoxMeasurement(new DCTextContentBoxMeasurement(this));
    }

    @WXComponentProp(name = "selectable")
    public void setSelectable(boolean z) {
        getHostView().enableCopy(true);
    }
}
