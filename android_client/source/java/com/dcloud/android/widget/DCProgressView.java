package com.dcloud.android.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class DCProgressView extends View {
    int alpha;
    int curProgress;

    /* renamed from: h */
    float f246h;

    /* renamed from: p */
    Paint f247p;

    /* renamed from: w */
    int f248w;
    int webviewProgress;

    public DCProgressView(Context context) {
        super(context);
        this.f247p = new Paint();
        this.curProgress = 0;
        this.webviewProgress = 0;
        this.alpha = 255;
        this.f248w = context.getResources().getDisplayMetrics().widthPixels;
    }

    public void fadeDisappear() {
        postDelayed(new Runnable() { // from class: com.dcloud.android.widget.DCProgressView.1
            @Override // java.lang.Runnable
            public void run() {
                DCProgressView dCProgressView = DCProgressView.this;
                int i = dCProgressView.alpha - 5;
                dCProgressView.alpha = i;
                if (i > 0) {
                    dCProgressView.postDelayed(this, 5L);
                } else {
                    ViewGroup viewGroup = (ViewGroup) dCProgressView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(DCProgressView.this);
                    }
                }
                DCProgressView.this.invalidate();
            }
        }, 50L);
    }

    public void finishProgress() {
        updateProgress(100);
    }

    public float getHeightInt() {
        return this.f246h;
    }

    public boolean isFinish() {
        return this.curProgress >= this.f248w;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f247p.setAlpha(this.alpha);
        canvas.drawRect(0.0f, 0.0f, this.curProgress, this.f246h, this.f247p);
    }

    public void setAlphaInt(int i) {
        this.alpha = i;
    }

    public void setColorInt(int i) {
        this.f247p.setColor(Color.argb(this.alpha, Color.red(i), Color.green(i), Color.blue(i)));
    }

    public void setCurProgress(int i) {
        this.curProgress = i;
    }

    public void setHeightInt(int i) {
        this.f246h = i;
    }

    public void setMaxProgress(int i) {
        this.f248w = i;
    }

    public void setWebviewProgress(int i) {
        this.webviewProgress = i;
    }

    public void updateProgress(int i) {
        int i2 = (this.f248w * i) / 100;
        if (this.curProgress >= this.webviewProgress) {
            postDelayed(new Runnable() { // from class: com.dcloud.android.widget.DCProgressView.2
                @Override // java.lang.Runnable
                public void run() {
                    DCProgressView dCProgressView = DCProgressView.this;
                    int i3 = dCProgressView.webviewProgress;
                    int i4 = dCProgressView.curProgress;
                    int i5 = 10;
                    int i6 = (i3 - i4) / 10;
                    if (i6 <= 10) {
                        i5 = 1;
                        if (i6 >= 1) {
                            i5 = i6;
                        }
                    }
                    int i7 = i4 + i5;
                    dCProgressView.curProgress = i7;
                    if (i3 > i7) {
                        dCProgressView.postDelayed(this, 5L);
                    } else if (i3 >= dCProgressView.f248w) {
                        dCProgressView.fadeDisappear();
                    }
                    DCProgressView.this.invalidate();
                }
            }, 5L);
        }
        this.webviewProgress = i2;
    }
}
