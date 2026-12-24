package com.taobao.weex.p023ui.flat.widget;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import com.taobao.weex.common.Destroyable;
import com.taobao.weex.p023ui.flat.FlatGUIContext;
import com.taobao.weex.p023ui.view.border.BorderDrawable;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes.dex */
public class AndroidViewWidget extends BaseWidget implements Destroyable {
    private View mView;

    public AndroidViewWidget(FlatGUIContext flatGUIContext) {
        super(flatGUIContext);
    }

    @Override // com.taobao.weex.common.Destroyable
    public void destroy() {
        if (this.mView != null) {
            this.mView = null;
        }
    }

    public View getView() {
        return this.mView;
    }

    @Override // com.taobao.weex.p023ui.flat.widget.BaseWidget
    public void invalidate() {
        super.invalidate();
        View view = this.mView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // com.taobao.weex.p023ui.flat.widget.Widget
    public void onDraw(Canvas canvas) {
        View view = this.mView;
        if (view != null) {
            view.draw(canvas);
        }
    }

    @Override // com.taobao.weex.p023ui.flat.widget.BaseWidget, com.taobao.weex.p023ui.flat.widget.Widget
    public /* bridge */ /* synthetic */ void setBackgroundAndBorder(BorderDrawable borderDrawable) {
        super.setBackgroundAndBorder(borderDrawable);
    }

    @Override // com.taobao.weex.p023ui.flat.widget.BaseWidget, com.taobao.weex.p023ui.flat.widget.Widget
    public void setContentBox(int i, int i2, int i3, int i4) {
        View view = this.mView;
        if (view != null) {
            view.setPadding(i, i2, i3, i4);
            invalidate();
        }
    }

    public void setContentView(View view) {
        this.mView = view;
    }

    @Override // com.taobao.weex.p023ui.flat.widget.BaseWidget, com.taobao.weex.p023ui.flat.widget.Widget
    public /* bridge */ /* synthetic */ void setLayout(int i, int i2, int i3, int i4, int i5, int i6, Point point) {
        super.setLayout(i, i2, i3, i4, i5, i6, point);
    }
}
