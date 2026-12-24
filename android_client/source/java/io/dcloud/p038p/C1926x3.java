package io.dcloud.p038p;

import com.taobao.weex.common.Constants;
import io.dcloud.common.DHInterface.IEventCallback;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.PdrUtil;
import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.x3 */
/* loaded from: classes2.dex */
public class C1926x3 implements IEventCallback {

    /* renamed from: a */
    HashMap f2500a = new HashMap();

    /* renamed from: a */
    public String m2900a(IWebview iWebview, String str, String[] strArr) {
        C1920w3 c1920w3;
        if (str.equals("getCurrentProximity")) {
            String str2 = strArr[0];
            C1920w3 c1920w32 = (C1920w3) this.f2500a.get(iWebview);
            if (c1920w32 == null) {
                c1920w32 = new C1920w3(iWebview);
                this.f2500a.put(iWebview, c1920w32);
            }
            c1920w32.f2443d = str2;
            c1920w32.m2817a();
            return null;
        }
        if (!str.equals("start")) {
            if (!str.equals(Constants.Value.STOP) || (c1920w3 = (C1920w3) this.f2500a.get(iWebview)) == null) {
                return null;
            }
            c1920w3.m2820b();
            return null;
        }
        String str3 = strArr[0];
        ((AdaFrameView) iWebview.obtainFrameView()).addFrameViewListener(this);
        C1920w3 c1920w33 = (C1920w3) this.f2500a.get(iWebview);
        if (c1920w33 == null) {
            c1920w33 = new C1920w3(iWebview);
            this.f2500a.put(iWebview, c1920w33);
        }
        c1920w33.f2444e = str3;
        c1920w33.m2817a();
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IEventCallback
    public Object onCallBack(String str, Object obj) {
        if ((!PdrUtil.isEquals(str, AbsoluteConst.EVENTS_WINDOW_CLOSE) && !PdrUtil.isEquals(str, AbsoluteConst.EVENTS_CLOSE)) || !(obj instanceof IWebview)) {
            return null;
        }
        IWebview iWebview = (IWebview) obj;
        C1920w3 c1920w3 = (C1920w3) this.f2500a.remove(iWebview);
        if (c1920w3 != null) {
            c1920w3.m2820b();
        }
        ((AdaFrameView) iWebview.obtainFrameView()).removeFrameViewListener(this);
        return null;
    }
}
