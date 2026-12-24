package io.dcloud.feature.gallery.imageedit.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import io.dcloud.base.C1271R;
import io.dcloud.p038p.C1877p2;
import io.dcloud.p038p.C1883q2;
import io.dcloud.p038p.InterfaceC1865n2;
import io.dcloud.p038p.InterfaceC1889r2;
import io.dcloud.p038p.ViewOnTouchListenerC1871o2;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public abstract class IMGStickerView extends ViewGroup implements InterfaceC1865n2, View.OnClickListener {

    /* renamed from: a */
    private View f991a;

    /* renamed from: b */
    private float f992b;

    /* renamed from: c */
    private int f993c;

    /* renamed from: d */
    private C1883q2 f994d;

    /* renamed from: e */
    private C1877p2 f995e;

    /* renamed from: f */
    private ImageView f996f;

    /* renamed from: g */
    private ImageView f997g;

    /* renamed from: h */
    private float f998h;

    /* renamed from: i */
    private Paint f999i;

    /* renamed from: j */
    private Matrix f1000j;

    /* renamed from: k */
    private RectF f1001k;

    /* renamed from: l */
    private Rect f1002l;

    public IMGStickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ViewGroup.LayoutParams getAnchorLayoutParams() {
        return new ViewGroup.LayoutParams(48, 48);
    }

    private ViewGroup.LayoutParams getContentLayoutParams() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    /* renamed from: a */
    public abstract View mo1278a(Context context);

    @Override // io.dcloud.p038p.InterfaceC1907u2
    /* renamed from: a */
    public void mo1281a(float f) {
        setScale(getScale() * f);
    }

    /* renamed from: b */
    public void mo1279b(Context context) {
        setBackgroundColor(0);
        View viewMo1278a = mo1278a(context);
        this.f991a = viewMo1278a;
        addView(viewMo1278a, getContentLayoutParams());
        ImageView imageView = new ImageView(context);
        this.f996f = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        imageView.setScaleType(scaleType);
        this.f996f.setImageResource(C1271R.mipmap.image_ic_delete);
        addView(this.f996f, getAnchorLayoutParams());
        this.f996f.setOnClickListener(this);
        ImageView imageView2 = new ImageView(context);
        this.f997g = imageView2;
        imageView2.setScaleType(scaleType);
        this.f997g.setImageResource(C1271R.mipmap.image_ic_adjust);
        addView(this.f997g, getAnchorLayoutParams());
        new ViewOnTouchListenerC1871o2(this, this.f997g);
        this.f995e = new C1877p2(this);
        this.f994d = new C1883q2(this);
    }

    /* renamed from: c */
    public void mo1280c() {
    }

    /* renamed from: d */
    public void m1287d() {
        this.f995e.m2589c();
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    public boolean dismiss() {
        return this.f995e.dismiss();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Canvas canvas2;
        if (mo1284a()) {
            canvas2 = canvas;
            canvas2.drawRect(24.0f, 24.0f, getWidth() - 24, getHeight() - 24, this.f999i);
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        return mo1284a() && super.drawChild(canvas, view, j);
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    public RectF getFrame() {
        return this.f995e.getFrame();
    }

    @Override // io.dcloud.p038p.InterfaceC1907u2
    public float getScale() {
        return this.f992b;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f996f) {
            m1287d();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (mo1284a() || motionEvent.getAction() != 0) {
            return mo1284a() && super.onInterceptTouchEvent(motionEvent);
        }
        this.f993c = 0;
        mo1286b();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f1001k.set(i, i2, i3, i4);
        if (getChildCount() == 0) {
            return;
        }
        ImageView imageView = this.f996f;
        imageView.layout(0, 0, imageView.getMeasuredWidth(), this.f996f.getMeasuredHeight());
        ImageView imageView2 = this.f997g;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        imageView2.layout(i5 - imageView2.getMeasuredWidth(), i6 - this.f997g.getMeasuredHeight(), i5, i6);
        int i7 = i5 >> 1;
        int i8 = i6 >> 1;
        int measuredWidth = this.f991a.getMeasuredWidth() >> 1;
        int measuredHeight = this.f991a.getMeasuredHeight() >> 1;
        this.f991a.layout(i7 - measuredWidth, i8 - measuredHeight, i7 + measuredWidth, i8 + measuredHeight);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int iRound = 0;
        int iCombineMeasuredStates = 0;
        int iRound2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                childAt.measure(i, i2);
                iRound2 = Math.round(Math.max(iRound2, childAt.getMeasuredWidth() * childAt.getScaleX()));
                iRound = Math.round(Math.max(iRound, childAt.getMeasuredHeight() * childAt.getScaleY()));
                iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(iRound2, getSuggestedMinimumWidth()), i, iCombineMeasuredStates), ViewGroup.resolveSizeAndState(Math.max(iRound, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates << 16));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM2608a = this.f994d.m2608a(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f993c++;
        } else if (actionMasked == 1 && this.f993c > 1 && motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getTapTimeout()) {
            mo1280c();
            return true;
        }
        return super.onTouchEvent(motionEvent) | zM2608a;
    }

    public void setScale(float f) {
        this.f992b = f;
        this.f991a.setScaleX(f);
        this.f991a.setScaleY(this.f992b);
        float left = (getLeft() + getRight()) >> 1;
        float top = (getTop() + getBottom()) >> 1;
        this.f1001k.set(left, top, left, top);
        this.f1001k.inset(-(this.f991a.getMeasuredWidth() >> 1), -(this.f991a.getMeasuredHeight() >> 1));
        Matrix matrix = this.f1000j;
        float f2 = this.f992b;
        matrix.setScale(f2, f2, this.f1001k.centerX(), this.f1001k.centerY());
        this.f1000j.mapRect(this.f1001k);
        this.f1001k.round(this.f1002l);
        Rect rect = this.f1002l;
        layout(rect.left, rect.top, rect.right, rect.bottom);
    }

    public IMGStickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f992b = 1.0f;
        this.f993c = 0;
        this.f998h = 4.0f;
        this.f1000j = new Matrix();
        this.f1001k = new RectF();
        this.f1002l = new Rect();
        Paint paint = new Paint(1);
        this.f999i = paint;
        paint.setColor(-1);
        this.f999i.setStyle(Paint.Style.STROKE);
        this.f999i.setStrokeWidth(3.0f);
        mo1279b(context);
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: a */
    public boolean mo1284a() {
        return this.f995e.mo1284a();
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: a */
    public void mo1282a(Canvas canvas) {
        canvas.translate(this.f991a.getX(), this.f991a.getY());
        this.f991a.draw(canvas);
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: a */
    public void mo1283a(InterfaceC1889r2.a aVar) {
        this.f995e.mo1283a(aVar);
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: b */
    public boolean mo1286b() {
        return this.f995e.mo1286b();
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: b */
    public void mo1285b(InterfaceC1889r2.a aVar) {
        this.f995e.mo1285b(aVar);
    }
}
