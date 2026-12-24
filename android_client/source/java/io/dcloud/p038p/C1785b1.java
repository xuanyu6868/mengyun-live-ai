package io.dcloud.p038p;

import android.app.Activity;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.module.DCDramaLoader;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.b1 */
/* loaded from: classes2.dex */
public class C1785b1 extends C1939z4 {
    public C1785b1(Activity activity, int i) {
        super(activity, i);
    }

    /* renamed from: s */
    private DCDramaLoader m1754s() {
        DCBaseAOL dCBaseAOL = this.f1693t;
        if (dCBaseAOL instanceof DCDramaLoader) {
            return (DCDramaLoader) dCBaseAOL;
        }
        return null;
    }

    @Override // io.dcloud.p038p.C1939z4, io.dcloud.p038p.C1796c5
    /* renamed from: a */
    public void mo1760a(DCloudAOLSlot dCloudAOLSlot, InterfaceC1925x2 interfaceC1925x2) throws ClassNotFoundException {
        try {
            Class.forName("com.bytedance.sdk.djx.DJXSdk");
            super.mo1760a(dCloudAOLSlot, interfaceC1925x2);
        } catch (ClassNotFoundException unused) {
            if (interfaceC1925x2 != null) {
                interfaceC1925x2.onError(-5051, "当前环境没有穿山甲内容联盟SDK", null);
            }
        }
    }

    /* renamed from: b */
    public void m1763b(int i, int i2, AOLLoader.DramaResultListener dramaResultListener) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            dCDramaLoaderM1754s.getDramaHistoryList(i, i2, dramaResultListener);
        } else {
            m1753a("getDramaHistoryList", dramaResultListener);
        }
    }

    /* renamed from: c */
    public void m1764c(int i, int i2, AOLLoader.DramaResultListener dramaResultListener) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            dCDramaLoaderM1754s.getDramaRecommendedList(i, i2, dramaResultListener);
        } else {
            m1753a("getDramaRecommendedList", dramaResultListener);
        }
    }

    /* renamed from: t */
    public DCDramaLoader.AOLDramaPage m1765t() {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            return dCDramaLoaderM1754s.getDramaHomePage();
        }
        return null;
    }

    /* renamed from: a */
    public DCDramaLoader.AOLDramaPage m1755a(int i, int i2, Map map) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            return dCDramaLoaderM1754s.getDramaHomePage(i, i2, map);
        }
        return null;
    }

    /* renamed from: a */
    public void m1758a(int i, int i2, String str, AOLLoader.DramaResultListener dramaResultListener) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            dCDramaLoaderM1754s.getDramaList(i, i2, str, dramaResultListener);
        } else {
            m1753a("getDramaList", dramaResultListener);
        }
    }

    /* renamed from: a */
    public void m1757a(int i, int i2, AOLLoader.DramaResultListener dramaResultListener) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            dCDramaLoaderM1754s.getDramaCollectionList(i, i2, dramaResultListener);
        } else {
            m1753a("getDramaCollectionList", dramaResultListener);
        }
    }

    /* renamed from: a */
    public void m1761a(String str, int i, int i2, boolean z, AOLLoader.DramaResultListener dramaResultListener) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            dCDramaLoaderM1754s.searchDrama(str, i, i2, z, dramaResultListener);
        } else {
            m1753a("searchDrama", dramaResultListener);
        }
    }

    /* renamed from: a */
    public void m1762a(List list, AOLLoader.DramaResultListener dramaResultListener) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            dCDramaLoaderM1754s.getDramaInfo(list, dramaResultListener);
        } else {
            m1753a("getDramaInfo", dramaResultListener);
        }
    }

    /* renamed from: a */
    public void m1759a(Activity activity, long j, int i, int i2, int i3, Map map, AOLLoader.DramaPageLoaderListener dramaPageLoaderListener) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            dCDramaLoaderM1754s.openDramaDetailPage(activity, j, i, i2, i3, map, dramaPageLoaderListener);
        } else if (dramaPageLoaderListener != null) {
            dramaPageLoaderListener.onError(-5051, "未知错误，请联系官方技术支持。openDramaDetailPage");
        }
    }

    /* renamed from: a */
    public DCDramaLoader.AOLDramaPage m1756a(long j, int i, int i2, int i3, Map map) {
        DCDramaLoader dCDramaLoaderM1754s = m1754s();
        if (dCDramaLoaderM1754s != null) {
            return dCDramaLoaderM1754s.getDramaDetailPage(j, i, i2, i3, map);
        }
        return null;
    }

    /* renamed from: a */
    private void m1753a(String str, AOLLoader.DramaResultListener dramaResultListener) {
        if (dramaResultListener != null) {
            dramaResultListener.onError(-5051, "未知错误，请联系官方技术支持。" + str);
        }
    }
}
