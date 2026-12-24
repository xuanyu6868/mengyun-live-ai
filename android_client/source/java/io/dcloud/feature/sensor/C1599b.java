package io.dcloud.feature.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.taobao.weex.common.Constants;
import io.dcloud.common.DHInterface.IEventCallback;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.PdrUtil;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.sensor.b */
/* loaded from: classes.dex */
public class C1599b implements IEventCallback {

    /* renamed from: a */
    private HashMap f1123a = new HashMap();

    /* renamed from: b */
    Context f1124b;

    /* renamed from: c */
    private SensorManager f1125c;

    /* renamed from: d */
    private Sensor f1126d;

    public C1599b(Context context) {
        this.f1124b = context;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.f1125c = sensorManager;
        this.f1126d = sensorManager.getDefaultSensor(1);
    }

    @Override // io.dcloud.common.DHInterface.IEventCallback
    public Object onCallBack(String str, Object obj) {
        if ((!PdrUtil.isEquals(str, AbsoluteConst.EVENTS_WINDOW_CLOSE) && !PdrUtil.isEquals(str, AbsoluteConst.EVENTS_CLOSE)) || !(obj instanceof IWebview)) {
            return null;
        }
        IWebview iWebview = (IWebview) obj;
        m1380a(iWebview);
        ((AdaFrameView) iWebview.obtainFrameView()).removeFrameViewListener(this);
        return null;
    }

    /* renamed from: a */
    public String m1379a(IWebview iWebview, String str, String[] strArr) {
        if (!str.equals("start")) {
            if (str.equals(Constants.Value.STOP)) {
                m1380a(iWebview);
            }
            return "";
        }
        AdaFrameView adaFrameView = (AdaFrameView) iWebview.obtainFrameView();
        Logger.m893d("AccelerometerManager.execute start listen frameView=" + adaFrameView);
        adaFrameView.addFrameViewListener(this);
        m1378a(iWebview, strArr[0], strArr[1]);
        return "";
    }

    /* renamed from: a */
    private void m1378a(IWebview iWebview, String str, String str2) {
        C1598a c1598a = (C1598a) this.f1123a.get(iWebview);
        if (c1598a == null) {
            c1598a = new C1598a(this, iWebview, str);
            this.f1123a.put(iWebview, c1598a);
        }
        int i = PdrUtil.parseInt(str2, 500);
        this.f1125c.registerListener(c1598a, this.f1126d, (i >= 0 ? i : 500) * 1000);
    }

    /* renamed from: a */
    void m1380a(IWebview iWebview) {
        C1598a c1598a = (C1598a) this.f1123a.remove(iWebview);
        if (c1598a != null) {
            Logger.m893d("AccelerometerManager stop pWebViewImpl=" + iWebview);
            this.f1125c.unregisterListener(c1598a);
        }
    }

    /* renamed from: a */
    void m1381a(String str) {
        Collection collectionValues = this.f1123a.values();
        if (!collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                this.f1125c.unregisterListener((C1598a) it.next());
            }
        }
        this.f1123a.clear();
    }
}
