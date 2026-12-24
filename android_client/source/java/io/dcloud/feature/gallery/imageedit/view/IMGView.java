package io.dcloud.feature.gallery.imageedit.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import io.dcloud.p038p.AbstractC1885q4;
import io.dcloud.p038p.C1828h2;
import io.dcloud.p038p.C1835i2;
import io.dcloud.p038p.C1847k2;
import io.dcloud.p038p.C1859m2;
import io.dcloud.p038p.C1895s2;
import io.dcloud.p038p.EnumC1853l2;
import io.dcloud.p038p.InterfaceC1865n2;
import io.dcloud.p038p.InterfaceC1889r2;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class IMGView extends FrameLayout implements Runnable, ScaleGestureDetector.OnScaleGestureListener, ValueAnimator.AnimatorUpdateListener, InterfaceC1889r2.a, Animator.AnimatorListener {

    /* renamed from: a */
    private EnumC1853l2 f1003a;

    /* renamed from: b */
    private C1847k2 f1004b;

    /* renamed from: c */
    private GestureDetector f1005c;

    /* renamed from: d */
    private ScaleGestureDetector f1006d;

    /* renamed from: e */
    private C1835i2 f1007e;

    /* renamed from: f */
    private C1495c f1008f;

    /* renamed from: g */
    private int f1009g;

    /* renamed from: h */
    private Paint f1010h;

    /* renamed from: i */
    private Paint f1011i;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.gallery.imageedit.view.IMGView$a */
    class C1493a implements C1847k2.c {
        C1493a() {
        }

        @Override // io.dcloud.p038p.C1847k2.c
        /* renamed from: a */
        public void mo1321a() {
            IMGView.this.m1299e();
            IMGView.this.f1004b.m2299b(this);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.gallery.imageedit.view.IMGView$b */
    private class C1494b extends GestureDetector.SimpleOnGestureListener {
        private C1494b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return super.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return IMGView.this.m1293a(f, f2);
        }

        /* synthetic */ C1494b(IMGView iMGView, C1493a c1493a) {
            this();
        }
    }

    public IMGView(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m1299e() {
        invalidate();
        m1303j();
        m1292a(this.f1004b.m2302c(getScrollX(), getScrollY()), this.f1004b.m2295b(getScrollX(), getScrollY()));
    }

    /* renamed from: f */
    private boolean m1302f(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return m1297b(motionEvent);
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                return m1298c(motionEvent);
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        return this.f1008f.m1324b(motionEvent.getPointerId(0)) && m1301f();
    }

    /* renamed from: j */
    private void m1303j() {
        C1835i2 c1835i2 = this.f1007e;
        if (c1835i2 != null) {
            c1835i2.cancel();
        }
    }

    /* renamed from: c */
    public void m1312c() {
        if (m1314d()) {
            return;
        }
        this.f1004b.m2281a(-90);
        m1299e();
    }

    /* renamed from: d */
    boolean m1314d() {
        C1835i2 c1835i2 = this.f1007e;
        return c1835i2 != null && c1835i2.isRunning();
    }

    /* renamed from: g */
    boolean m1316g() {
        Log.d("IMGView", "onSteady: isHoming=" + m1314d());
        if (m1314d()) {
            return false;
        }
        this.f1004b.m2311e(getScrollX(), getScrollY());
        m1299e();
        return true;
    }

    public EnumC1853l2 getMode() {
        return this.f1004b.m2303c();
    }

    /* renamed from: h */
    public void m1317h() {
        this.f1004b.m2328s();
        m1299e();
    }

    /* renamed from: i */
    public Bitmap m1318i() {
        this.f1004b.m2329t();
        float fM2309e = 1.0f / this.f1004b.m2309e();
        RectF rectF = new RectF(this.f1004b.m2294b());
        Matrix matrix = new Matrix();
        matrix.setRotate(this.f1004b.m2305d(), rectF.centerX(), rectF.centerY());
        matrix.mapRect(rectF);
        matrix.setScale(fM2309e, fM2309e, rectF.left, rectF.top);
        matrix.mapRect(rectF);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.round(rectF.width()), Math.round(rectF.height()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-rectF.left, -rectF.top);
        canvas.scale(fM2309e, fM2309e, rectF.left, rectF.top);
        m1289a(canvas);
        return bitmapCreateBitmap;
    }

    /* renamed from: k */
    public void m1319k() {
        this.f1004b.m2331w();
        invalidate();
    }

    /* renamed from: l */
    public void m1320l() {
        this.f1004b.m2332x();
        invalidate();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        Log.d("IMGView", "onAnimationCancel");
        this.f1004b.m2292a(this.f1007e.m2191a());
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Log.d("IMGView", "onAnimationEnd");
        if (this.f1004b.m2293a(getScrollX(), getScrollY(), this.f1007e.m2191a())) {
            m1291a(this.f1004b.m2277a(getScrollX(), getScrollY()));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Log.d("IMGView", "onAnimationStart");
        this.f1004b.m2300b(this.f1007e.m2191a());
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1004b.m2279a(valueAnimator.getAnimatedFraction());
        m1291a((C1828h2) valueAnimator.getAnimatedValue());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this);
        this.f1004b.m2327r();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m1289a(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getActionMasked() == 0 ? m1308a(motionEvent) || super.onInterceptTouchEvent(motionEvent) : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.f1004b.m2319h(i3 - i, i4 - i2);
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (this.f1009g <= 1) {
            return false;
        }
        this.f1004b.m2280a(scaleGestureDetector.getScaleFactor(), getScrollX() + scaleGestureDetector.getFocusX(), getScrollY() + scaleGestureDetector.getFocusY());
        invalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        if (this.f1009g <= 1) {
            return false;
        }
        this.f1004b.m2325p();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f1004b.m2326q();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            removeCallbacks(this);
        } else if (actionMasked == 1 || actionMasked == 3) {
            postDelayed(this, 1200L);
        }
        return m1315d(motionEvent);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (m1316g()) {
            return;
        }
        postDelayed(this, 500L);
    }

    public void setDoodleTouchListener(C1847k2.b bVar) {
        this.f1004b.m2287a(bVar);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f1004b.m2283a(bitmap);
        invalidate();
    }

    public void setMode(EnumC1853l2 enumC1853l2) {
        this.f1003a = this.f1004b.m2303c();
        this.f1004b.m2289a(enumC1853l2);
        this.f1008f.m2449a(enumC1853l2);
        if (this.f1004b.m2322j()) {
            m1299e();
        } else {
            this.f1004b.m2288a(new C1493a());
        }
    }

    public void setPenColor(int i) {
        this.f1008f.m2446a(i);
    }

    public IMGView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m1309b() {
        this.f1004b.m2277a(getScrollX(), getScrollY());
        setMode(this.f1003a);
        m1299e();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.gallery.imageedit.view.IMGView$c */
    private static class C1495c extends C1859m2 {

        /* renamed from: e */
        private int f1014e;

        private C1495c() {
            this.f1014e = Integer.MIN_VALUE;
        }

        /* renamed from: a */
        void m1322a(float f, float f2) {
            this.f2180a.lineTo(f, f2);
        }

        /* renamed from: b */
        void m1323b(float f, float f2) {
            this.f2180a.reset();
            this.f2180a.moveTo(f, f2);
            this.f1014e = Integer.MIN_VALUE;
        }

        /* renamed from: c */
        void m1325c(int i) {
            this.f1014e = i;
        }

        /* renamed from: e */
        boolean m1326e() {
            return this.f2180a.isEmpty();
        }

        /* renamed from: f */
        void m1327f() {
            this.f2180a.reset();
            this.f1014e = Integer.MIN_VALUE;
        }

        /* renamed from: g */
        C1859m2 m1328g() {
            if (m2450b() == EnumC1853l2.DOODLE) {
                m2445a(14.0f);
            } else {
                m2445a(72.0f);
            }
            return new C1859m2(new Path(this.f2180a), m2450b(), m2444a(), m2453d());
        }

        /* synthetic */ C1495c(C1493a c1493a) {
            this();
        }

        /* renamed from: b */
        boolean m1324b(int i) {
            return this.f1014e == i;
        }
    }

    public IMGView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1003a = EnumC1853l2.NONE;
        this.f1004b = new C1847k2();
        this.f1008f = new C1495c(null);
        this.f1009g = 0;
        this.f1010h = new Paint(1);
        this.f1011i = new Paint(1);
        Paint paint = this.f1010h;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f1010h.setStrokeWidth(14.0f);
        this.f1010h.setColor(-65536);
        this.f1010h.setPathEffect(new CornerPathEffect(14.0f));
        Paint paint2 = this.f1010h;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        Paint paint3 = this.f1010h;
        Paint.Join join = Paint.Join.ROUND;
        paint3.setStrokeJoin(join);
        this.f1011i.setStyle(style);
        this.f1011i.setStrokeWidth(72.0f);
        this.f1011i.setColor(-16777216);
        this.f1011i.setPathEffect(new CornerPathEffect(72.0f));
        this.f1011i.setStrokeCap(cap);
        this.f1011i.setStrokeJoin(join);
        m1288a(context);
        this.f1004b.m2297b(AbstractC1885q4.m2615a(getContext()));
    }

    /* renamed from: a */
    private void m1288a(Context context) {
        this.f1008f.m2449a(this.f1004b.m2303c());
        GestureDetector gestureDetector = new GestureDetector(context, new C1494b(this, null));
        this.f1005c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f1006d = new ScaleGestureDetector(context, this);
    }

    /* renamed from: d */
    boolean m1315d(MotionEvent motionEvent) {
        boolean zM1300e;
        if (m1314d()) {
            return false;
        }
        this.f1009g = motionEvent.getPointerCount();
        boolean zOnTouchEvent = this.f1006d.onTouchEvent(motionEvent);
        EnumC1853l2 enumC1853l2M2303c = this.f1004b.m2303c();
        if (enumC1853l2M2303c != EnumC1853l2.NONE && enumC1853l2M2303c != EnumC1853l2.CLIP) {
            if (this.f1009g > 1) {
                m1301f();
                zM1300e = m1300e(motionEvent);
            } else {
                zM1300e = m1302f(motionEvent);
            }
        } else {
            zM1300e = m1300e(motionEvent);
        }
        boolean z = zOnTouchEvent | zM1300e;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1004b.m2315f(motionEvent.getX(), motionEvent.getY());
            if (this.f1004b.m2303c() == EnumC1853l2.CLIP) {
                invalidate();
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1004b.m2318g(getScrollX(), getScrollY());
            m1299e();
            return z;
        }
        return z;
    }

    /* renamed from: c */
    private boolean m1298c(MotionEvent motionEvent) {
        if (!this.f1008f.m1324b(motionEvent.getPointerId(0))) {
            return false;
        }
        this.f1008f.m1322a(motionEvent.getX(), motionEvent.getY());
        invalidate();
        return true;
    }

    /* renamed from: b */
    public void m1310b(int i, int i2) {
        C1847k2 c1847k2 = this.f1004b;
        if (c1847k2 != null) {
            c1847k2.m2282a(i, i2);
        }
    }

    /* renamed from: e */
    private boolean m1300e(MotionEvent motionEvent) {
        return this.f1005c.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private void m1292a(C1828h2 c1828h2, C1828h2 c1828h22) {
        if (this.f1007e == null) {
            C1835i2 c1835i2 = new C1835i2();
            this.f1007e = c1835i2;
            c1835i2.addUpdateListener(this);
            this.f1007e.addListener(this);
        }
        this.f1007e.m2190a(c1828h2, c1828h22);
        this.f1007e.start();
    }

    /* renamed from: b */
    private boolean m1297b(MotionEvent motionEvent) {
        this.f1008f.m1323b(motionEvent.getX(), motionEvent.getY());
        this.f1008f.m1325c(motionEvent.getPointerId(0));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.dcloud.p038p.InterfaceC1889r2.a
    /* renamed from: c */
    public void mo1313c(View view) {
        this.f1004b.m2308d((InterfaceC1865n2) view);
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.dcloud.p038p.InterfaceC1889r2.a
    /* renamed from: b */
    public boolean mo1311b(View view) {
        C1847k2 c1847k2 = this.f1004b;
        if (c1847k2 != null) {
            c1847k2.m2313e((InterfaceC1865n2) view);
        }
        ((InterfaceC1889r2) view).mo1285b(this);
        ViewParent parent = view.getParent();
        if (parent == null) {
            return true;
        }
        ((ViewGroup) parent).removeView(view);
        return true;
    }

    /* renamed from: f */
    private boolean m1301f() {
        if (this.f1008f.m1326e()) {
            return false;
        }
        this.f1004b.m2290a(this.f1008f.m1328g(), getScrollX(), getScrollY());
        this.f1008f.m1327f();
        invalidate();
        return true;
    }

    /* renamed from: a */
    public void m1304a() {
        this.f1004b.m2330u();
        setMode(this.f1003a);
    }

    /* renamed from: a */
    private void m1289a(Canvas canvas) {
        canvas.save();
        RectF rectFM2294b = this.f1004b.m2294b();
        canvas.rotate(this.f1004b.m2305d(), rectFM2294b.centerX(), rectFM2294b.centerY());
        this.f1004b.m2298b(canvas);
        if (!this.f1004b.m2323k() || (this.f1004b.m2303c() == EnumC1853l2.MOSAIC && !this.f1008f.m1326e())) {
            int iM2301c = this.f1004b.m2301c(canvas);
            if (this.f1004b.m2303c() == EnumC1853l2.MOSAIC && !this.f1008f.m1326e()) {
                this.f1010h.setStrokeWidth(72.0f);
                canvas.save();
                RectF rectFM2294b2 = this.f1004b.m2294b();
                canvas.rotate(-this.f1004b.m2305d(), rectFM2294b2.centerX(), rectFM2294b2.centerY());
                canvas.translate(getScrollX(), getScrollY());
                canvas.drawPath(this.f1008f.m2452c(), this.f1010h);
                canvas.restore();
            }
            this.f1004b.m2286a(canvas, iM2301c);
        }
        this.f1004b.m2284a(canvas);
        if (this.f1004b.m2303c() == EnumC1853l2.DOODLE && !this.f1008f.m1326e()) {
            this.f1010h.setColor(this.f1008f.m2444a());
            this.f1010h.setStrokeWidth(14.0f);
            canvas.save();
            RectF rectFM2294b3 = this.f1004b.m2294b();
            canvas.rotate(-this.f1004b.m2305d(), rectFM2294b3.centerX(), rectFM2294b3.centerY());
            canvas.translate(getScrollX(), getScrollY());
            canvas.drawPath(this.f1008f.m2452c(), this.f1010h);
            canvas.restore();
        }
        if (this.f1004b.m2321i()) {
            this.f1004b.m2316f(canvas);
        }
        this.f1004b.m2307d(canvas);
        canvas.restore();
        if (!this.f1004b.m2321i()) {
            this.f1004b.m2312e(canvas);
            this.f1004b.m2316f(canvas);
        }
        if (this.f1004b.m2303c() == EnumC1853l2.CLIP) {
            canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.f1004b.m2285a(canvas, getScrollX(), getScrollY());
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m1306a(View view, FrameLayout.LayoutParams layoutParams) {
        if (view != 0) {
            addView(view, layoutParams);
            ((InterfaceC1889r2) view).mo1283a(this);
            this.f1004b.m2291a((InterfaceC1865n2) view);
        }
    }

    /* renamed from: a */
    public void m1307a(C1895s2 c1895s2) {
        IMGStickerTextView iMGStickerTextView = new IMGStickerTextView(getContext());
        iMGStickerTextView.setText(c1895s2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        iMGStickerTextView.setX(getScrollX());
        iMGStickerTextView.setY(getScrollY());
        m1306a(iMGStickerTextView, layoutParams);
    }

    /* renamed from: a */
    boolean m1308a(MotionEvent motionEvent) {
        if (!m1314d()) {
            return this.f1004b.m2303c() == EnumC1853l2.CLIP;
        }
        m1303j();
        return true;
    }

    /* renamed from: a */
    private void m1291a(C1828h2 c1828h2) {
        this.f1004b.m2306d(c1828h2.f1972c);
        this.f1004b.m2304c(c1828h2.f1973d);
        if (m1294a(Math.round(c1828h2.f1970a), Math.round(c1828h2.f1971b))) {
            return;
        }
        invalidate();
    }

    /* renamed from: a */
    private boolean m1294a(int i, int i2) {
        if (getScrollX() == i && getScrollY() == i2) {
            return false;
        }
        scrollTo(i, i2);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.dcloud.p038p.InterfaceC1889r2.a
    /* renamed from: a */
    public void mo1305a(View view) {
        this.f1004b.m2317f((InterfaceC1865n2) view);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m1293a(float f, float f2) {
        C1828h2 c1828h2M2278a = this.f1004b.m2278a(getScrollX(), getScrollY(), -f, -f2);
        if (c1828h2M2278a != null) {
            m1291a(c1828h2M2278a);
            return true;
        }
        return m1294a(getScrollX() + Math.round(f), getScrollY() + Math.round(f2));
    }
}
