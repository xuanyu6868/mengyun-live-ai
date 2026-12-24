package io.dcloud.p038p;

import android.graphics.Matrix;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import io.dcloud.common.util.StringUtil;
import io.dcloud.feature.gallery.imageedit.view.IMGStickerView;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.o2 */
/* loaded from: classes2.dex */
public class ViewOnTouchListenerC1871o2 implements View.OnTouchListener {

    /* renamed from: a */
    private View f2230a;

    /* renamed from: b */
    private IMGStickerView f2231b;

    /* renamed from: c */
    private float f2232c;

    /* renamed from: d */
    private float f2233d;

    /* renamed from: e */
    private double f2234e;

    /* renamed from: f */
    private double f2235f;

    /* renamed from: g */
    private Matrix f2236g = new Matrix();

    public ViewOnTouchListenerC1871o2(IMGStickerView iMGStickerView, View view) {
        this.f2230a = view;
        this.f2231b = iMGStickerView;
        view.setOnTouchListener(this);
    }

    /* renamed from: a */
    private static double m2540a(float f, float f2) {
        return Math.toDegrees(Math.atan2(f, f2));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f2233d = 0.0f;
            this.f2232c = 0.0f;
            float x2 = (this.f2230a.getX() + x) - this.f2231b.getPivotX();
            float y2 = (this.f2230a.getY() + y) - this.f2231b.getPivotY();
            Log.d("IMGStickerAdjustHelper", StringUtil.format("X=%f,Y=%f", Float.valueOf(x2), Float.valueOf(y2)));
            this.f2234e = m2541a(0.0f, 0.0f, x2, y2);
            this.f2235f = m2540a(y2, x2);
            this.f2236g.setTranslate(x2 - x, y2 - y);
            Log.d("IMGStickerAdjustHelper", StringUtil.format("degrees=%f", Double.valueOf(m2540a(y2, x2))));
            this.f2236g.postRotate((float) (-m2540a(y2, x2)), this.f2232c, this.f2233d);
            return true;
        }
        if (action != 2) {
            return false;
        }
        float[] fArr = {motionEvent.getX(), motionEvent.getY()};
        float x3 = (this.f2230a.getX() + fArr[0]) - this.f2231b.getPivotX();
        float y3 = (this.f2230a.getY() + fArr[1]) - this.f2231b.getPivotY();
        Log.d("IMGStickerAdjustHelper", StringUtil.format("X=%f,Y=%f", Float.valueOf(x3), Float.valueOf(y3)));
        double dM2541a = m2541a(0.0f, 0.0f, x3, y3);
        double dM2540a = m2540a(y3, x3);
        this.f2231b.mo1281a((float) (dM2541a / this.f2234e));
        Log.d("IMGStickerAdjustHelper", "    D   = " + (dM2540a - this.f2235f));
        IMGStickerView iMGStickerView = this.f2231b;
        iMGStickerView.setRotation((float) ((((double) iMGStickerView.getRotation()) + dM2540a) - this.f2235f));
        this.f2234e = dM2541a;
        return true;
    }

    /* renamed from: a */
    private static double m2541a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return Math.sqrt((f5 * f5) + (f6 * f6));
    }
}
