package io.dcloud.p038p;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.q2 */
/* loaded from: classes2.dex */
public class C1883q2 {

    /* renamed from: d */
    private static final Matrix f2290d = new Matrix();

    /* renamed from: a */
    private View f2291a;

    /* renamed from: b */
    private float f2292b;

    /* renamed from: c */
    private float f2293c;

    public C1883q2(View view) {
        this.f2291a = view;
    }

    /* renamed from: a */
    public boolean m2608a(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2292b = motionEvent.getX();
            this.f2293c = motionEvent.getY();
            Matrix matrix = f2290d;
            matrix.reset();
            matrix.setRotate(view.getRotation());
            return true;
        }
        if (actionMasked != 2) {
            return false;
        }
        float[] fArr = {motionEvent.getX() - this.f2292b, motionEvent.getY() - this.f2293c};
        f2290d.mapPoints(fArr);
        view.setTranslationX(this.f2291a.getTranslationX() + fArr[0]);
        view.setTranslationY(this.f2291a.getTranslationY() + fArr[1]);
        return true;
    }
}
