package io.dcloud.common.core.p030ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.VelocityTrackerCompat;
import com.dcloud.android.p018v4.view.MotionEventCompat;
import com.dcloud.android.p018v4.widget.ScrollerCompat;
import com.dcloud.android.widget.AbsoluteLayout;
import com.taobao.weex.p022el.parse.Operators;
import java.util.Arrays;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.j */
/* loaded from: classes.dex */
public class C1396j {

    /* renamed from: A */
    private static final Interpolator f740A = new a();

    /* renamed from: a */
    private int f741a;

    /* renamed from: b */
    private int f742b;

    /* renamed from: c */
    private int f743c;

    /* renamed from: d */
    private float[] f744d;

    /* renamed from: e */
    private float[] f745e;

    /* renamed from: f */
    private float[] f746f;

    /* renamed from: g */
    private float[] f747g;

    /* renamed from: h */
    private int[] f748h;

    /* renamed from: i */
    private int[] f749i;

    /* renamed from: j */
    private int[] f750j;

    /* renamed from: k */
    private int f751k;

    /* renamed from: l */
    private VelocityTracker f752l;

    /* renamed from: m */
    private float f753m;

    /* renamed from: n */
    private float f754n;

    /* renamed from: o */
    private int f755o;

    /* renamed from: p */
    private int f756p;

    /* renamed from: q */
    private ScrollerCompat f757q;

    /* renamed from: r */
    private final c f758r;

    /* renamed from: s */
    private View f759s;

    /* renamed from: t */
    private boolean f760t;

    /* renamed from: u */
    private final ViewGroup f761u;

    /* renamed from: v */
    private int f762v;

    /* renamed from: w */
    private C1388b f763w;

    /* renamed from: x */
    private C1387a f764x;

    /* renamed from: y */
    private final Runnable f765y;

    /* renamed from: z */
    private int f766z;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.j$a */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.j$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1396j.this.m1111d(0);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.j$c */
    public static abstract class c {
        /* renamed from: a */
        public int m1116a(int i) {
            return i;
        }

        /* renamed from: a */
        public abstract int mo1117a(View view);

        /* renamed from: a */
        public abstract int mo1118a(View view, int i, int i2);

        /* renamed from: a */
        public void m1119a(int i, int i2) {
        }

        /* renamed from: a */
        public abstract void mo1120a(View view, float f, float f2);

        /* renamed from: a */
        public void m1121a(View view, int i) {
        }

        /* renamed from: a */
        public void mo1122a(View view, int i, int i2, int i3, int i4) {
        }

        /* renamed from: a */
        public abstract boolean mo1123a(C1388b c1388b);

        /* renamed from: b */
        public abstract int mo1124b(View view);

        /* renamed from: b */
        public void m1125b(int i, int i2) {
        }

        /* renamed from: b */
        public boolean m1126b(int i) {
            return false;
        }

        /* renamed from: b */
        public abstract boolean mo1127b(View view, int i);

        /* renamed from: c */
        public void mo1128c(int i) {
        }
    }

    public C1396j(ViewGroup viewGroup, c cVar, C1387a c1387a) {
        this(viewGroup.getContext(), viewGroup, cVar, c1387a);
    }

    /* renamed from: a */
    public void m1102a(View view, int i) {
        if (view.getParent() != this.f761u) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the SwipeBackHelper's tracked parent view (" + this.f761u + Operators.BRACKET_END_STR);
        }
        this.f759s = view;
        this.f743c = i;
        this.f758r.m1121a(view, i);
        m1111d(1);
    }

    /* renamed from: b */
    public void m1105b(float f) {
        this.f754n = f;
    }

    /* renamed from: c */
    public int m1107c() {
        return this.f741a;
    }

    /* renamed from: d */
    void m1111d(int i) {
        if (this.f741a != i) {
            this.f741a = i;
            this.f758r.mo1128c(i);
            if (i == 0) {
                this.f759s = null;
            }
        }
    }

    /* renamed from: e */
    public void m1113e(int i) {
        this.f755o = i;
    }

    /* renamed from: f */
    public void m1115f(int i) {
        this.f756p = i;
    }

    public C1396j(Context context, ViewGroup viewGroup, c cVar, C1387a c1387a) {
        this.f743c = -1;
        this.f762v = 170;
        this.f764x = null;
        this.f765y = new b();
        this.f766z = 0;
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f764x = c1387a;
        this.f761u = viewGroup;
        this.f758r = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f755o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f742b = viewConfiguration.getScaledTouchSlop();
        this.f753m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f754n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f757q = ScrollerCompat.create(context, f740A);
    }

    /* renamed from: b */
    private boolean m1097b(int i, int i2, int i3, int i4) {
        int left = this.f759s.getLeft();
        int top = this.f759s.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f757q.abortAnimation();
            m1111d(0);
            return false;
        }
        this.f757q.startScroll(left, top, i5, i6, m1084a(this.f759s, i5, i6, i3, i4));
        m1111d(2);
        return true;
    }

    /* renamed from: c */
    public boolean m1108c(int i) {
        return ((1 << i) & this.f751k) != 0;
    }

    /* renamed from: e */
    public boolean m1114e(int i, int i2) {
        if (this.f760t) {
            return m1097b(i, i2, (int) VelocityTrackerCompat.getXVelocity(this.f752l, this.f743c), (int) VelocityTrackerCompat.getYVelocity(this.f752l, this.f743c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m1110c(MotionEvent motionEvent) {
        C1388b c1388b;
        View viewM1099a;
        View viewM1099a2;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            m1100a();
        }
        if (this.f752l == null) {
            this.f752l = VelocityTracker.obtain();
        }
        this.f752l.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f766z = 0;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            m1094b(x, y, pointerId);
            View viewM1099a3 = m1099a((int) x, (int) y);
            if (viewM1099a3 == this.f759s && this.f741a == 2) {
                m1106b(viewM1099a3, pointerId);
            }
            int i = this.f748h[pointerId] & this.f756p;
            if (i != 0) {
                this.f758r.m1125b(i, pointerId);
            }
        } else if (actionMasked == 1) {
            this.f766z = 1;
            m1100a();
        } else if (actionMasked == 2) {
            if (motionEvent.getX() > this.f762v || (c1388b = this.f763w) == null || c1388b.obtainMainView() == null) {
                return false;
            }
            int i2 = this.f766z;
            if ((i2 == 0 || i2 == 6) && !this.f758r.mo1123a(this.f763w)) {
                return false;
            }
            this.f766z = 2;
            int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
            for (int i3 = 0; i3 < pointerCount; i3++) {
                int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i3);
                float x2 = MotionEventCompat.getX(motionEvent, i3);
                float y2 = MotionEventCompat.getY(motionEvent, i3);
                float f = x2 - this.f744d[pointerId2];
                float f2 = y2 - this.f745e[pointerId2];
                if (Math.abs(f) < Math.abs(f2) || f < 0.0f) {
                    return false;
                }
                m1086a(f, f2, pointerId2);
                if (this.f741a == 1 || ((viewM1099a = m1099a((int) x2, (int) y2)) != null && m1090a(viewM1099a, f, f2) && m1106b(viewM1099a, pointerId2))) {
                    break;
                }
            }
            m1096b(motionEvent);
        } else if (actionMasked != 3) {
            if (actionMasked == 5) {
                this.f766z = 0;
                int pointerId3 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                float x3 = MotionEventCompat.getX(motionEvent, actionIndex);
                float y3 = MotionEventCompat.getY(motionEvent, actionIndex);
                m1094b(x3, y3, pointerId3);
                int i4 = this.f741a;
                if (i4 == 0) {
                    int i5 = this.f748h[pointerId3] & this.f756p;
                    if (i5 != 0) {
                        this.f758r.m1125b(i5, pointerId3);
                    }
                } else if (i4 == 2 && (viewM1099a2 = m1099a((int) x3, (int) y3)) == this.f759s) {
                    m1106b(viewM1099a2, pointerId3);
                }
            } else if (actionMasked == 6) {
                this.f766z = 6;
                m1087a(MotionEventCompat.getPointerId(motionEvent, actionIndex));
            }
        }
        return this.f741a == 1;
    }

    /* renamed from: d */
    public boolean m1112d(int i, int i2) {
        return m1108c(i2) && (i & this.f748h[i2]) != 0;
    }

    /* renamed from: d */
    private void m1098d() {
        this.f752l.computeCurrentVelocity(1000, this.f753m);
        m1085a(m1082a(VelocityTrackerCompat.getXVelocity(this.f752l, this.f743c), this.f754n, this.f753m), m1082a(VelocityTrackerCompat.getYVelocity(this.f752l, this.f743c), this.f754n, this.f753m));
    }

    /* renamed from: a */
    public void m1100a() {
        this.f743c = -1;
        m1093b();
        VelocityTracker velocityTracker = this.f752l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f752l = null;
        }
    }

    /* renamed from: a */
    private int m1084a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iM1083a = m1083a(i3, (int) this.f754n, (int) this.f753m);
        int iM1083a2 = m1083a(i4, (int) this.f754n, (int) this.f753m);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iM1083a);
        int iAbs4 = Math.abs(iM1083a2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iM1083a != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iM1083a2 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((m1092b(i, iM1083a, this.f758r.mo1117a(view)) * f5) + (m1092b(i2, iM1083a2, this.f758r.mo1124b(view)) * (f3 / f4)));
    }

    /* renamed from: b */
    private int m1092b(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        int width = this.f761u.getWidth();
        float f = width / 2;
        float fM1081a = f + (m1081a(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM1081a / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, 600);
    }

    /* renamed from: a */
    private int m1083a(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        return iAbs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: a */
    private float m1082a(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        return fAbs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: b */
    private void m1093b() {
        float[] fArr = this.f744d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f745e, 0.0f);
        Arrays.fill(this.f746f, 0.0f);
        Arrays.fill(this.f747g, 0.0f);
        Arrays.fill(this.f748h, 0);
        Arrays.fill(this.f749i, 0);
        Arrays.fill(this.f750j, 0);
        this.f751k = 0;
    }

    /* renamed from: a */
    private float m1081a(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    /* renamed from: a */
    public boolean m1104a(boolean z) {
        if (this.f741a == 2) {
            boolean zComputeScrollOffset = this.f757q.computeScrollOffset();
            int currX = this.f757q.getCurrX();
            int currY = this.f757q.getCurrY();
            int left = currX - this.f759s.getLeft();
            int top = currY - this.f759s.getTop();
            if (left != 0) {
                this.f759s.offsetLeftAndRight(left);
            }
            if (left != 0 || top != 0) {
                this.f758r.mo1122a(this.f759s, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f757q.getFinalX() && currY == this.f757q.getFinalY()) {
                this.f757q.abortAnimation();
                zComputeScrollOffset = this.f757q.isFinished();
            }
            if (!zComputeScrollOffset) {
                if (z) {
                    this.f761u.post(this.f765y);
                } else {
                    m1111d(0);
                }
            }
        }
        return this.f741a == 2;
    }

    /* renamed from: b */
    private void m1095b(int i) {
        float[] fArr = this.f744d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f745e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f746f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f747g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f748h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f749i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f750j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f744d = fArr2;
            this.f745e = fArr3;
            this.f746f = fArr4;
            this.f747g = fArr5;
            this.f748h = iArr;
            this.f749i = iArr2;
            this.f750j = iArr3;
        }
    }

    /* renamed from: a */
    private void m1085a(float f, float f2) {
        this.f760t = true;
        this.f758r.mo1120a(this.f759s, f, f2);
        this.f760t = false;
        if (this.f741a == 1) {
            m1111d(0);
        }
    }

    /* renamed from: b */
    private void m1094b(float f, float f2, int i) {
        m1095b(i);
        float[] fArr = this.f744d;
        this.f746f[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f745e;
        this.f747g[i] = f2;
        fArr2[i] = f2;
        this.f748h[i] = m1091b((int) f, (int) f2);
        this.f751k |= 1 << i;
        this.f763w = this.f764x.m948h();
    }

    /* renamed from: a */
    private void m1087a(int i) {
        float[] fArr = this.f744d;
        if (fArr == null) {
            return;
        }
        fArr[i] = 0.0f;
        this.f745e[i] = 0.0f;
        this.f746f[i] = 0.0f;
        this.f747g[i] = 0.0f;
        this.f748h[i] = 0;
        this.f749i[i] = 0;
        this.f750j[i] = 0;
        this.f751k = (~(1 << i)) & this.f751k;
    }

    /* renamed from: b */
    private void m1096b(MotionEvent motionEvent) {
        int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, i);
            float x = MotionEventCompat.getX(motionEvent, i);
            float y = MotionEventCompat.getY(motionEvent, i);
            this.f746f[pointerId] = x;
            this.f747g[pointerId] = y;
        }
    }

    /* renamed from: b */
    boolean m1106b(View view, int i) {
        if (view == this.f759s && this.f743c == i) {
            return true;
        }
        if (view == null || !this.f758r.mo1127b(view, i)) {
            return false;
        }
        this.f743c = i;
        m1102a(view, i);
        return true;
    }

    /* renamed from: a */
    public void m1101a(MotionEvent motionEvent) {
        int i;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            m1100a();
        }
        if (this.f752l == null) {
            this.f752l = VelocityTracker.obtain();
        }
        this.f752l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            View viewM1099a = m1099a((int) x, (int) y);
            m1094b(x, y, pointerId);
            m1106b(viewM1099a, pointerId);
            int i3 = this.f748h[pointerId] & this.f756p;
            if (i3 != 0) {
                this.f758r.m1125b(i3, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f741a == 1) {
                m1098d();
            }
            m1100a();
            return;
        }
        if (actionMasked == 2) {
            C1388b c1388b = this.f763w;
            if (c1388b == null || c1388b.obtainMainView() == null) {
                return;
            }
            if (this.f741a == 1) {
                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.f743c);
                float x2 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                float y2 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                float[] fArr = this.f746f;
                int i4 = this.f743c;
                int i5 = (int) (x2 - fArr[i4]);
                int i6 = (int) (y2 - this.f747g[i4]);
                m1088a(this.f759s.getLeft() + i5, this.f759s.getTop() + i6, i5, i6);
                m1096b(motionEvent);
                return;
            }
            int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
            while (i2 < pointerCount) {
                int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i2);
                float x3 = MotionEventCompat.getX(motionEvent, i2);
                float y3 = MotionEventCompat.getY(motionEvent, i2);
                float f = x3 - this.f744d[pointerId2];
                float f2 = y3 - this.f745e[pointerId2];
                m1086a(f, f2, pointerId2);
                if (this.f741a != 1) {
                    View viewM1099a2 = m1099a((int) x3, (int) y3);
                    if (m1090a(viewM1099a2, f, f2) && m1106b(viewM1099a2, pointerId2)) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    break;
                }
            }
            m1096b(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f741a == 1) {
                m1085a(0.0f, 0.0f);
            }
            m1100a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            float x4 = MotionEventCompat.getX(motionEvent, actionIndex);
            float y4 = MotionEventCompat.getY(motionEvent, actionIndex);
            m1094b(x4, y4, pointerId3);
            if (this.f741a == 0) {
                m1106b(m1099a((int) x4, (int) y4), pointerId3);
                int i7 = this.f748h[pointerId3] & this.f756p;
                if (i7 != 0) {
                    this.f758r.m1125b(i7, pointerId3);
                    return;
                }
                return;
            }
            if (m1109c((int) x4, (int) y4)) {
                m1106b(this.f759s, pointerId3);
                return;
            }
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        if (this.f741a == 1 && pointerId4 == this.f743c) {
            int pointerCount2 = MotionEventCompat.getPointerCount(motionEvent);
            while (true) {
                if (i2 >= pointerCount2) {
                    i = -1;
                    break;
                }
                int pointerId5 = MotionEventCompat.getPointerId(motionEvent, i2);
                if (pointerId5 != this.f743c) {
                    View viewM1099a3 = m1099a((int) MotionEventCompat.getX(motionEvent, i2), (int) MotionEventCompat.getY(motionEvent, i2));
                    View view = this.f759s;
                    if (viewM1099a3 == view && m1106b(view, pointerId5)) {
                        i = this.f743c;
                        break;
                    }
                }
                i2++;
            }
            if (i == -1) {
                m1098d();
            }
        }
        m1087a(pointerId4);
    }

    /* renamed from: b */
    private int m1091b(int i, int i2) {
        int i3 = i < this.f761u.getLeft() + this.f755o ? 1 : 0;
        if (i2 < this.f761u.getTop() + this.f755o) {
            i3 |= 4;
        }
        if (i > this.f761u.getRight() - this.f755o) {
            i3 |= 2;
        }
        return i2 > this.f761u.getBottom() - this.f755o ? i3 | 8 : i3;
    }

    /* renamed from: c */
    public boolean m1109c(int i, int i2) {
        return m1103a(this.f759s, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [io.dcloud.common.core.ui.j$c] */
    /* renamed from: a */
    private void m1086a(float f, float f2, int i) {
        boolean zM1089a = m1089a(f, f2, i, 1);
        boolean z = zM1089a;
        if (m1089a(f2, f, i, 4)) {
            z = (zM1089a ? 1 : 0) | 4;
        }
        boolean z2 = z;
        if (m1089a(f, f2, i, 2)) {
            z2 = (z ? 1 : 0) | 2;
        }
        ?? r0 = z2;
        if (m1089a(f2, f, i, 8)) {
            r0 = (z2 ? 1 : 0) | 8;
        }
        if (r0 != 0) {
            int[] iArr = this.f749i;
            iArr[i] = iArr[i] | r0;
            this.f758r.m1119a(r0, i);
        }
    }

    /* renamed from: a */
    private boolean m1089a(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.f748h[i] & i2) == i2 && (this.f756p & i2) != 0 && (this.f750j[i] & i2) != i2 && (this.f749i[i] & i2) != i2) {
            float f3 = this.f742b;
            if (fAbs > f3 || fAbs2 > f3) {
                if (fAbs < fAbs2 * 0.5f && this.f758r.m1126b(i2)) {
                    int[] iArr = this.f750j;
                    iArr[i] = iArr[i] | i2;
                    return false;
                }
                if ((this.f749i[i] & i2) == 0 && fAbs > this.f742b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m1090a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f758r.mo1117a(view) > 0;
        boolean z2 = this.f758r.mo1124b(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f742b) : z2 && Math.abs(f2) > ((float) this.f742b);
        }
        float f3 = (f * f) + (f2 * f2);
        int i = this.f742b;
        return f3 > ((float) (i * i));
    }

    /* renamed from: a */
    private void m1088a(int i, int i2, int i3, int i4) {
        int left = this.f759s.getLeft();
        int top = this.f759s.getTop();
        if (i3 != 0) {
            i = this.f758r.mo1118a(this.f759s, i, i3);
            this.f759s.offsetLeftAndRight(i - left);
        }
        int i5 = i;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f758r.mo1122a(this.f759s, i5, i2, i5 - left, i2 - top);
    }

    /* renamed from: a */
    public boolean m1103a(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: a */
    public View m1099a(int i, int i2) {
        C1388b c1388b = this.f763w;
        if (c1388b != null && c1388b.obtainMainView() != null) {
            return this.f763w.obtainMainView();
        }
        for (int childCount = this.f761u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f761u.getChildAt(this.f758r.m1116a(childCount));
            if ((childAt instanceof AbsoluteLayout) && i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }
}
