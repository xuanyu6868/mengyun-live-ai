package io.dcloud.feature.weex.extend;

import com.taobao.weex.WXSDKInstance;
import com.taobao.weex.bridge.WXBridgeManager;
import com.taobao.weex.common.WXImageStrategy;
import com.taobao.weex.p023ui.action.BasicComponentData;
import com.taobao.weex.p023ui.component.WXImage;
import com.taobao.weex.p023ui.component.WXVContainer;
import com.taobao.weex.utils.WXUtils;
import io.dcloud.feature.uniapp.layout.UniContentBoxMeasurement;
import io.dcloud.feature.weex.adapter.GlideImageAdapter;
import java.util.Map;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes2.dex */
public class DCCoverImageComponent extends WXImage {
    private int mBitmapHeight;
    private int mBitmapWidth;

    public DCCoverImageComponent(WXSDKInstance wXSDKInstance, WXVContainer wXVContainer, BasicComponentData basicComponentData) {
        super(wXSDKInstance, wXVContainer, basicComponentData);
        this.mBitmapWidth = 0;
        this.mBitmapHeight = 0;
        setContentBoxMeasurement(new UniContentBoxMeasurement() { // from class: io.dcloud.feature.weex.extend.DCCoverImageComponent.1
            @Override // com.taobao.weex.layout.ContentBoxMeasurement
            public void layoutAfter(float f, float f2) {
            }

            @Override // com.taobao.weex.layout.ContentBoxMeasurement
            public void layoutBefore() {
            }

            @Override // com.taobao.weex.layout.ContentBoxMeasurement
            public void measureInternal(float f, float f2, int i, int i2) {
                if (i == 0 || !DCCoverImageComponent.this.getStyles().containsKey("width")) {
                    this.mMeasureWidth = DCCoverImageComponent.this.mBitmapWidth;
                }
                if (i2 == 0) {
                    this.mMeasureHeight = DCCoverImageComponent.this.mBitmapHeight;
                }
            }
        });
    }

    /* renamed from: lambda$onImageFinish$0$io-dcloud-feature-weex-extend-DCCoverImageComponent */
    /* synthetic */ void m1576x2d94e741() {
        WXBridgeManager.getInstance().setStyleWidth(getInstanceId(), getRef(), this.mBitmapWidth);
        WXBridgeManager.getInstance().setStyleHeight(getInstanceId(), getRef(), this.mBitmapHeight);
    }

    @Override // com.taobao.weex.p023ui.component.WXImage
    public void onImageFinish(boolean z, Map map) {
        super.onImageFinish(z, map);
        this.mBitmapWidth = WXUtils.getInt(map.get("width"));
        this.mBitmapHeight = WXUtils.getInt(map.get("height"));
        if (getStyles().containsKey("height")) {
            return;
        }
        WXBridgeManager.getInstance().post(new Runnable() { // from class: io.dcloud.feature.weex.extend.DCCoverImageComponent$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1576x2d94e741();
            }
        });
    }

    @Override // com.taobao.weex.p023ui.component.WXImage
    protected void setImage(String str, WXImageStrategy wXImageStrategy) {
        GlideImageAdapter.setImage(str, getHostView(), getImageQuality(), wXImageStrategy);
    }
}
