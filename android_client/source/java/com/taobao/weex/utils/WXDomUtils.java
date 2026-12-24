package com.taobao.weex.utils;

import com.taobao.weex.dom.CSSConstants;
import com.taobao.weex.dom.CSSShorthand;
import com.taobao.weex.p023ui.component.WXComponent;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes.dex */
public class WXDomUtils {
    public static float getContentHeight(WXComponent wXComponent) {
        float layoutHeight = wXComponent.getLayoutHeight();
        CSSShorthand padding = wXComponent.getPadding();
        CSSShorthand border = wXComponent.getBorder();
        CSSShorthand.EDGE edge = CSSShorthand.EDGE.TOP;
        float f = padding.get(edge);
        if (!CSSConstants.isUndefined(f)) {
            layoutHeight -= f;
        }
        CSSShorthand.EDGE edge2 = CSSShorthand.EDGE.BOTTOM;
        float f2 = padding.get(edge2);
        if (!CSSConstants.isUndefined(f2)) {
            layoutHeight -= f2;
        }
        float f3 = border.get(edge);
        if (!CSSConstants.isUndefined(f3)) {
            layoutHeight -= f3;
        }
        float f4 = border.get(edge2);
        return !CSSConstants.isUndefined(f4) ? layoutHeight - f4 : layoutHeight;
    }

    public static float getContentWidth(WXComponent wXComponent) {
        float layoutWidth = wXComponent.getLayoutWidth();
        CSSShorthand padding = wXComponent.getPadding();
        CSSShorthand border = wXComponent.getBorder();
        CSSShorthand.EDGE edge = CSSShorthand.EDGE.LEFT;
        float f = padding.get(edge);
        if (!CSSConstants.isUndefined(f)) {
            layoutWidth -= f;
        }
        CSSShorthand.EDGE edge2 = CSSShorthand.EDGE.RIGHT;
        float f2 = padding.get(edge2);
        if (!CSSConstants.isUndefined(f2)) {
            layoutWidth -= f2;
        }
        float f3 = border.get(edge);
        if (!CSSConstants.isUndefined(f3)) {
            layoutWidth -= f3;
        }
        float f4 = border.get(edge2);
        return !CSSConstants.isUndefined(f4) ? layoutWidth - f4 : layoutWidth;
    }

    public static float getContentWidth(CSSShorthand cSSShorthand, CSSShorthand cSSShorthand2, float f) {
        CSSShorthand.EDGE edge = CSSShorthand.EDGE.LEFT;
        float f2 = cSSShorthand.get(edge);
        if (!CSSConstants.isUndefined(f2)) {
            f -= f2;
        }
        CSSShorthand.EDGE edge2 = CSSShorthand.EDGE.RIGHT;
        float f3 = cSSShorthand.get(edge2);
        if (!CSSConstants.isUndefined(f3)) {
            f -= f3;
        }
        float f4 = cSSShorthand2.get(edge);
        if (!CSSConstants.isUndefined(f4)) {
            f -= f4;
        }
        float f5 = cSSShorthand2.get(edge2);
        return !CSSConstants.isUndefined(f5) ? f - f5 : f;
    }
}
