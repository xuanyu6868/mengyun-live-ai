package io.dcloud.feature.p035ui;

import io.dcloud.common.DHInterface.IEventCallback;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.PdrUtil;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.ui.d */
/* loaded from: classes2.dex */
public class C1603d extends AbstractC1601b implements IEventCallback {

    /* renamed from: u */
    ArrayList f1235u;

    /* renamed from: v */
    IFrameView f1236v;

    public C1603d(String str, ArrayList arrayList, JSONObject jSONObject) {
        super(str);
        this.f1235u = arrayList;
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: a */
    public void mo1417a(int i, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: d */
    public AdaFrameItem mo1426d() {
        return (AdaFrameItem) this.f1236v;
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: e */
    protected void mo1427e() {
    }

    /* renamed from: i */
    public void m1483i() {
        this.f1156c.m1402c(this.f1236v);
        ArrayList arrayList = this.f1235u;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IFrameView iFrameView = (IFrameView) obj;
            this.f1156c.m1402c(iFrameView);
            ((AdaFrameView) iFrameView).isChildOfFrameView = true;
        }
    }

    @Override // io.dcloud.common.DHInterface.IEventCallback
    public Object onCallBack(String str, Object obj) {
        if (PdrUtil.isEquals(str, AbsoluteConst.EVENTS_PAGER_SELECTED)) {
            m1422a(str, PdrUtil.isEmpty(obj) ? null : String.valueOf(obj), false);
        }
        return null;
    }

    /* renamed from: a */
    public void m1482a(boolean z) {
        this.f1236v.setVisible(z, true);
    }

    /* renamed from: a */
    public void m1481a(IFrameView iFrameView) {
        this.f1236v = iFrameView;
    }

    @Override // io.dcloud.feature.p035ui.AbstractC1601b
    /* renamed from: a */
    public String mo1416a(IWebview iWebview, String str, JSONArray jSONArray) throws JSONException {
        try {
            if ("addEventListener".equals(str) && iWebview != null) {
                m1419a(jSONArray.getString(1), jSONArray.getString(0), (String) this.f1155b.get(iWebview.getWebviewANID()));
                return null;
            }
            "setSelectIndex".equals(str);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
