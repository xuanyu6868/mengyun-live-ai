package io.dcloud.feature.gallery.imageedit.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RadioButton;
import io.dcloud.base.C1271R;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class IMGColorRadio extends RadioButton implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    private int f982a;

    /* renamed from: b */
    private int f983b;

    /* renamed from: c */
    private float f984c;

    /* renamed from: d */
    private ValueAnimator f985d;

    /* renamed from: e */
    private Paint f986e;

    public IMGColorRadio(Context context) {
        this(context, null, 0);
    }

    /* renamed from: a */
    private void m1276a(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1271R.styleable.IMGColorRadio);
        this.f982a = typedArrayObtainStyledAttributes.getColor(C1271R.styleable.IMGColorRadio_image_color, -1);
        this.f983b = typedArrayObtainStyledAttributes.getColor(C1271R.styleable.IMGColorRadio_image_stroke_color, -1);
        typedArrayObtainStyledAttributes.recycle();
        setButtonDrawable((Drawable) null);
        this.f986e.setColor(this.f982a);
        this.f986e.setStrokeWidth(5.0f);
    }

    /* renamed from: b */
    private float m1277b(float f) {
        return f * ((this.f984c * 0.29999995f) + 0.6f);
    }

    private ValueAnimator getAnimator() {
        if (this.f985d == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f985d = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(this);
            this.f985d.setDuration(200L);
            this.f985d.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        return this.f985d;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = Math.min(width, height);
        canvas.save();
        this.f986e.setColor(this.f982a);
        this.f986e.setStyle(Paint.Style.FILL);
        canvas.drawCircle(width, height, m1275a(fMin), this.f986e);
        this.f986e.setColor(this.f983b);
        this.f986e.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(width, height, m1277b(fMin), this.f986e);
        canvas.restore();
    }

    public int getColor() {
        return this.f982a;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f984c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        boolean z2 = z != isChecked();
        super.setChecked(z);
        if (z2) {
            ValueAnimator animator = getAnimator();
            if (z) {
                animator.start();
            } else {
                animator.reverse();
            }
        }
    }

    public void setColor(int i) {
        this.f982a = i;
        this.f986e.setColor(i);
    }

    public IMGColorRadio(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f982a = -1;
        this.f983b = -1;
        this.f984c = 0.0f;
        this.f986e = new Paint(1);
        m1276a(context, attributeSet, 0);
    }

    /* renamed from: a */
    private float m1275a(float f) {
        return f * ((this.f984c * 0.120000005f) + 0.6f);
    }

    public IMGColorRadio(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f982a = -1;
        this.f983b = -1;
        this.f984c = 0.0f;
        this.f986e = new Paint(1);
        m1276a(context, attributeSet, i);
    }
}
