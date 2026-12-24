package io.dcloud.feature.weex_switch;

import android.content.Context;
import android.graphics.Color;
import com.taobao.weex.WXSDKInstance;
import com.taobao.weex.common.Constants;
import com.taobao.weex.dom.CSSConstants;
import com.taobao.weex.layout.ContentBoxMeasurement;
import com.taobao.weex.p023ui.action.BasicComponentData;
import com.taobao.weex.p023ui.component.WXComponent;
import com.taobao.weex.p023ui.component.WXComponentProp;
import com.taobao.weex.p023ui.component.WXVContainer;
import com.taobao.weex.utils.WXViewUtils;
import io.dcloud.feature.weex_switch.SwitchButton;
import java.util.HashMap;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes2.dex */
public class DCWXSwitchGroup extends WXComponent<SwitchGroup> {
    public DCWXSwitchGroup(WXSDKInstance wXSDKInstance, WXVContainer wXVContainer, BasicComponentData basicComponentData) {
        super(wXSDKInstance, wXVContainer, basicComponentData);
        setContentBoxMeasurement(new ContentBoxMeasurement() { // from class: io.dcloud.feature.weex_switch.DCWXSwitchGroup.1
            @Override // com.taobao.weex.layout.ContentBoxMeasurement
            public void layoutAfter(float f, float f2) {
            }

            @Override // com.taobao.weex.layout.ContentBoxMeasurement
            public void layoutBefore() {
            }

            @Override // com.taobao.weex.layout.ContentBoxMeasurement
            public void measureInternal(float f, float f2, int i, int i2) {
                int realPxByWidth = (int) WXViewUtils.getRealPxByWidth(31.0f, DCWXSwitchGroup.this.getInstance().getInstanceViewPortWidthWithFloat());
                int realPxByWidth2 = (int) WXViewUtils.getRealPxByWidth(51.0f, DCWXSwitchGroup.this.getInstance().getInstanceViewPortWidthWithFloat());
                if (CSSConstants.isUndefined(f2)) {
                    f = realPxByWidth2;
                    f2 = realPxByWidth;
                }
                this.mMeasureWidth = f;
                this.mMeasureHeight = f2;
            }
        });
    }

    @Override // com.taobao.weex.p023ui.component.WXComponent
    public void addEvent(String str) {
        super.addEvent(str);
        if (str == null || !str.equals(Constants.Event.CHANGE) || getHostView() == null) {
            return;
        }
        ((SwitchButton) getHostView().getChildAt(0)).setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: io.dcloud.feature.weex_switch.DCWXSwitchGroup.2
            @Override // io.dcloud.feature.weex_switch.SwitchButton.OnCheckedChangeListener
            public void onCheckedChanged(SwitchButton switchButton, boolean z) {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                map2.put("value", z + "");
                map.put("detail", map2);
                DCWXSwitchGroup.this.fireEvent(Constants.Event.CHANGE, map);
            }
        });
    }

    @Override // com.taobao.weex.p023ui.component.WXComponent
    protected void removeEventFromView(String str) {
        super.removeEventFromView(str);
        if (getHostView() == null || !Constants.Event.CHANGE.equals(str)) {
            return;
        }
        ((SwitchButton) getHostView().getChildAt(0)).setOnCheckedChangeListener(null);
    }

    @WXComponentProp(name = Constants.Name.CHECKED)
    public void setChecked(boolean z) {
        ((SwitchButton) getHostView().getChildAt(0)).setChecked(z);
    }

    @WXComponentProp(name = "color")
    public void setColor(String str) {
        ((SwitchButton) getHostView().getChildAt(0)).setCheckedColor(Color.parseColor(str));
    }

    @Override // com.taobao.weex.p023ui.component.WXComponent
    @WXComponentProp(name = Constants.Name.DISABLED)
    public void setDisabled(boolean z) {
        ((SwitchButton) getHostView().getChildAt(0)).setEnabled(!z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.taobao.weex.p023ui.component.WXComponent
    public SwitchGroup initComponentHostView(Context context) {
        return new SwitchGroup(context);
    }
}
