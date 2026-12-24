package io.dcloud.p038p;

import android.content.Context;
import com.taobao.weex.common.Constants;
import io.dcloud.common.DHInterface.IEventCallback;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.PdrUtil;
import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.p3 */
/* loaded from: classes2.dex */
public class C1878p3 implements IEventCallback {

    /* renamed from: a */
    private HashMap f2271a = new HashMap();

    /* renamed from: b */
    Context f2272b;

    public C1878p3(Context context) {
        this.f2272b = context;
    }

    @Override // io.dcloud.common.DHInterface.IEventCallback
    public Object onCallBack(String str, Object obj) {
        if ((!PdrUtil.isEquals(str, AbsoluteConst.EVENTS_WINDOW_CLOSE) && !PdrUtil.isEquals(str, AbsoluteConst.EVENTS_CLOSE)) || !(obj instanceof IWebview)) {
            return null;
        }
        IWebview iWebview = (IWebview) obj;
        m2590a(iWebview);
        ((AdaFrameView) iWebview.obtainFrameView()).removeFrameViewListener(this);
        return null;
    }

    /* renamed from: a */
    public String m2592a(IWebview iWebview, String str, String[] strArr) {
        if (str.equals("start")) {
            m2591a(iWebview, strArr[0]);
            ((AdaFrameView) iWebview.obtainFrameView()).addFrameViewListener(this);
            return "";
        }
        if (str.equals(Constants.Value.STOP)) {
            m2590a(iWebview);
        }
        return "";
    }

    /* renamed from: a */
    private void m2591a(IWebview iWebview, String str) {
        C1872o3 c1872o3 = (C1872o3) this.f2271a.get(iWebview);
        if (c1872o3 == null) {
            c1872o3 = new C1872o3(iWebview, str);
            this.f2271a.put(iWebview, c1872o3);
        }
        c1872o3.m2542a();
    }

    /* renamed from: a */
    private void m2590a(IWebview iWebview) {
        C1872o3 c1872o3 = (C1872o3) this.f2271a.remove(iWebview);
        if (c1872o3 != null) {
            c1872o3.m2545b();
        }
    }
}
