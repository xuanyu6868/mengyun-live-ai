package io.dcloud.p038p;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import io.dcloud.p038p.InterfaceC1800d2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.k2 */
/* loaded from: classes2.dex */
public class C1847k2 {

    /* renamed from: F */
    private static final Bitmap f2101F = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);

    /* renamed from: A */
    private Paint f2102A;

    /* renamed from: B */
    private Paint f2103B;

    /* renamed from: C */
    private Paint f2104C;

    /* renamed from: D */
    private Matrix f2105D;

    /* renamed from: E */
    private List f2106E;

    /* renamed from: a */
    private Bitmap f2107a;

    /* renamed from: b */
    private Bitmap f2108b;

    /* renamed from: c */
    private b f2109c;

    /* renamed from: m */
    private InterfaceC1800d2.a f2119m;

    /* renamed from: r */
    private EnumC1853l2 f2124r;

    /* renamed from: s */
    private boolean f2125s;

    /* renamed from: t */
    private RectF f2126t;

    /* renamed from: u */
    private boolean f2127u;

    /* renamed from: v */
    private boolean f2128v;

    /* renamed from: w */
    private InterfaceC1865n2 f2129w;

    /* renamed from: x */
    private List f2130x;

    /* renamed from: y */
    private List f2131y;

    /* renamed from: z */
    private List f2132z;

    /* renamed from: d */
    private RectF f2110d = new RectF();

    /* renamed from: e */
    private RectF f2111e = new RectF();

    /* renamed from: f */
    private RectF f2112f = new RectF();

    /* renamed from: g */
    private RectF f2113g = new RectF();

    /* renamed from: h */
    private float f2114h = 0.0f;

    /* renamed from: i */
    private float f2115i = 0.0f;

    /* renamed from: j */
    private float f2116j = 0.0f;

    /* renamed from: k */
    private boolean f2117k = false;

    /* renamed from: l */
    private boolean f2118l = false;

    /* renamed from: n */
    private boolean f2120n = true;

    /* renamed from: o */
    private Path f2121o = new Path();

    /* renamed from: p */
    private C1807e2 f2122p = new C1807e2();

    /* renamed from: q */
    private boolean f2123q = false;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.k2$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f2133a;

        static {
            int[] iArr = new int[EnumC1853l2.values().length];
            f2133a = iArr;
            try {
                iArr[EnumC1853l2.DOODLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2133a[EnumC1853l2.MOSAIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.k2$b */
    public interface b {
        /* renamed from: a */
        void mo1253a();

        /* renamed from: b */
        void mo1257b();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.k2$c */
    public interface c {
        /* renamed from: a */
        void mo1321a();
    }

    public C1847k2() {
        EnumC1853l2 enumC1853l2 = EnumC1853l2.NONE;
        this.f2124r = enumC1853l2;
        EnumC1853l2 enumC1853l22 = EnumC1853l2.CLIP;
        this.f2125s = enumC1853l2 == enumC1853l22;
        this.f2126t = new RectF();
        this.f2127u = false;
        this.f2128v = false;
        this.f2130x = new ArrayList();
        this.f2131y = new ArrayList();
        this.f2132z = new ArrayList();
        this.f2105D = new Matrix();
        this.f2121o.setFillType(Path.FillType.WINDING);
        Paint paint = new Paint(1);
        this.f2102A = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f2102A.setStrokeWidth(14.0f);
        this.f2102A.setColor(-65536);
        this.f2102A.setPathEffect(new CornerPathEffect(14.0f));
        this.f2102A.setStrokeCap(Paint.Cap.ROUND);
        this.f2102A.setStrokeJoin(Paint.Join.ROUND);
        this.f2106E = new ArrayList();
        this.f2107a = f2101F;
        if (this.f2124r == enumC1853l22) {
            m2272g();
        }
    }

    /* renamed from: b */
    private void m2267b(float f) {
        this.f2105D.setRotate(f, this.f2111e.centerX(), this.f2111e.centerY());
        for (InterfaceC1865n2 interfaceC1865n2 : this.f2130x) {
            this.f2105D.mapRect(interfaceC1865n2.getFrame());
            interfaceC1865n2.setRotation(interfaceC1865n2.getRotation() + f);
            interfaceC1865n2.setX(interfaceC1865n2.getFrame().centerX() - interfaceC1865n2.getPivotX());
            interfaceC1865n2.setY(interfaceC1865n2.getFrame().centerY() - interfaceC1865n2.getPivotY());
        }
    }

    /* renamed from: g */
    private void m2272g() {
        if (this.f2104C == null) {
            Paint paint = new Paint(1);
            this.f2104C = paint;
            paint.setColor(-872415232);
            this.f2104C.setStyle(Paint.Style.FILL);
        }
    }

    /* renamed from: l */
    private void m2273l() {
        Bitmap bitmap;
        if (this.f2108b == null && (bitmap = this.f2107a) != null && this.f2124r == EnumC1853l2.MOSAIC) {
            int iRound = Math.round(bitmap.getWidth() / 64.0f);
            int iRound2 = Math.round(this.f2107a.getHeight() / 64.0f);
            int iMax = Math.max(iRound, 8);
            int iMax2 = Math.max(iRound2, 8);
            if (this.f2103B == null) {
                Paint paint = new Paint(1);
                this.f2103B = paint;
                paint.setFilterBitmap(false);
                this.f2103B.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.f2108b = Bitmap.createScaledBitmap(this.f2107a, iMax, iMax2, false);
        }
    }

    /* renamed from: n */
    private void m2274n() {
        this.f2127u = false;
        m2319h(this.f2126t.width(), this.f2126t.height());
        if (this.f2124r == EnumC1853l2.CLIP) {
            this.f2122p.m1905a(this.f2111e, m2314f());
        }
    }

    /* renamed from: o */
    private void m2275o() {
        if (this.f2124r == EnumC1853l2.CLIP) {
            this.f2122p.m1905a(this.f2111e, m2314f());
        }
    }

    /* renamed from: v */
    private void m2276v() {
        if (this.f2111e.isEmpty()) {
            return;
        }
        float fMin = Math.min(this.f2126t.width() / this.f2111e.width(), this.f2126t.height() / this.f2111e.height());
        this.f2105D.setScale(fMin, fMin, this.f2111e.centerX(), this.f2111e.centerY());
        this.f2105D.postTranslate(this.f2126t.centerX() - this.f2111e.centerX(), this.f2126t.centerY() - this.f2111e.centerY());
        this.f2105D.mapRect(this.f2110d);
        this.f2105D.mapRect(this.f2111e);
    }

    /* renamed from: a */
    public void m2283a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f2107a = bitmap;
        Bitmap bitmap2 = this.f2108b;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f2108b = null;
        m2273l();
        m2274n();
    }

    /* renamed from: c */
    public EnumC1853l2 m2303c() {
        return this.f2124r;
    }

    /* renamed from: d */
    public void m2308d(InterfaceC1865n2 interfaceC1865n2) {
        m2268b(interfaceC1865n2);
    }

    /* renamed from: e */
    public void m2313e(InterfaceC1865n2 interfaceC1865n2) {
        if (this.f2129w == interfaceC1865n2) {
            this.f2129w = null;
        } else {
            this.f2130x.remove(interfaceC1865n2);
        }
    }

    /* renamed from: f */
    public void m2317f(InterfaceC1865n2 interfaceC1865n2) {
        if (this.f2129w != interfaceC1865n2) {
            m2269c(interfaceC1865n2);
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        Bitmap bitmap = f2101F;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    /* renamed from: h */
    public boolean m2320h() {
        return this.f2131y.isEmpty();
    }

    /* renamed from: i */
    public boolean m2321i() {
        return this.f2125s;
    }

    /* renamed from: j */
    public boolean m2322j() {
        return this.f2128v;
    }

    /* renamed from: k */
    public boolean m2323k() {
        return this.f2132z.isEmpty();
    }

    /* renamed from: m */
    public boolean m2324m() {
        return this.f2122p.m1910b();
    }

    /* renamed from: p */
    public void m2325p() {
    }

    /* renamed from: q */
    public void m2326q() {
    }

    /* renamed from: r */
    public void m2327r() {
        Bitmap bitmap = this.f2107a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f2107a.recycle();
    }

    /* renamed from: s */
    public void m2328s() {
        m2310e(m2305d() - (m2305d() % 360.0f));
        this.f2111e.set(this.f2110d);
        this.f2122p.m1905a(this.f2111e, m2314f());
    }

    /* renamed from: t */
    public void m2329t() {
        m2268b(this.f2129w);
    }

    /* renamed from: u */
    public void m2330u() {
        this.f2105D.setScale(m2309e(), m2309e());
        Matrix matrix = this.f2105D;
        RectF rectF = this.f2110d;
        matrix.postTranslate(rectF.left, rectF.top);
        this.f2105D.mapRect(this.f2111e, this.f2113g);
        float fM2305d = m2305d() % 360.0f;
        if (Math.abs(fM2305d) >= 180.0f) {
            fM2305d = 360.0f - Math.abs(fM2305d);
        }
        m2304c(fM2305d);
        m2310e(this.f2114h);
        this.f2117k = true;
    }

    /* renamed from: w */
    public void m2331w() {
        if (this.f2131y.isEmpty()) {
            return;
        }
        this.f2131y.remove(r0.size() - 1);
    }

    /* renamed from: x */
    public void m2332x() {
        if (this.f2132z.isEmpty()) {
            return;
        }
        this.f2132z.remove(r0.size() - 1);
    }

    /* renamed from: d */
    private void m2271d(float f, float f2) {
        this.f2110d.set(0.0f, 0.0f, this.f2107a.getWidth(), this.f2107a.getHeight());
        this.f2111e.set(this.f2110d);
        this.f2122p.m1914d(f, f2);
        if (this.f2111e.isEmpty()) {
            return;
        }
        m2276v();
        this.f2127u = true;
        m2275o();
    }

    /* renamed from: c */
    public C1828h2 m2302c(float f, float f2) {
        return new C1828h2(f, f2, m2309e(), m2305d());
    }

    /* renamed from: h */
    public void m2319h(float f, float f2) {
        if (f == 0.0f || f2 == 0.0f) {
            return;
        }
        this.f2126t.set(0.0f, 0.0f, f, f2);
        if (this.f2127u) {
            this.f2105D.setTranslate(this.f2126t.centerX() - this.f2111e.centerX(), this.f2126t.centerY() - this.f2111e.centerY());
            this.f2105D.mapRect(this.f2110d);
            this.f2105D.mapRect(this.f2111e);
        } else {
            m2271d(f, f2);
        }
        this.f2122p.m1914d(f, f2);
        this.f2128v = true;
        m2266a();
    }

    /* renamed from: c */
    private void m2269c(InterfaceC1865n2 interfaceC1865n2) {
        if (interfaceC1865n2 == null) {
            return;
        }
        m2268b(this.f2129w);
        if (interfaceC1865n2.mo1284a()) {
            this.f2129w = interfaceC1865n2;
            this.f2130x.remove(interfaceC1865n2);
        } else {
            interfaceC1865n2.mo1286b();
        }
    }

    /* renamed from: f */
    public void m2316f(Canvas canvas) {
        if (this.f2130x.isEmpty()) {
            return;
        }
        canvas.save();
        for (InterfaceC1865n2 interfaceC1865n2 : this.f2130x) {
            if (!interfaceC1865n2.mo1284a()) {
                float x = interfaceC1865n2.getX() + interfaceC1865n2.getPivotX();
                float y = interfaceC1865n2.getY() + interfaceC1865n2.getPivotY();
                canvas.save();
                this.f2105D.setTranslate(interfaceC1865n2.getX(), interfaceC1865n2.getY());
                this.f2105D.postScale(interfaceC1865n2.getScale(), interfaceC1865n2.getScale(), x, y);
                this.f2105D.postRotate(interfaceC1865n2.getRotation(), x, y);
                canvas.concat(this.f2105D);
                interfaceC1865n2.mo1282a(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* renamed from: e */
    public void m2312e(Canvas canvas) {
        this.f2105D.setRotate(m2305d(), this.f2111e.centerX(), this.f2111e.centerY());
        this.f2105D.mapRect(this.f2112f, this.f2122p.m1913c() ? this.f2110d : this.f2111e);
        canvas.clipRect(this.f2112f);
    }

    /* renamed from: g */
    public void m2318g(float f, float f2) {
        b bVar;
        EnumC1853l2 enumC1853l2 = this.f2124r;
        if ((enumC1853l2 == EnumC1853l2.DOODLE || enumC1853l2 == EnumC1853l2.MOSAIC) && (bVar = this.f2109c) != null) {
            bVar.mo1253a();
        }
        if (this.f2119m != null) {
            this.f2119m = null;
        }
    }

    /* renamed from: b */
    public RectF m2294b() {
        return this.f2111e;
    }

    /* renamed from: b */
    public C1828h2 m2295b(float f, float f2) {
        C1828h2 c1828h2 = new C1828h2(f, f2, m2309e(), m2314f());
        if (this.f2124r == EnumC1853l2.CLIP) {
            RectF rectF = new RectF(this.f2122p.m1900a());
            rectF.offset(f, f2);
            if (this.f2122p.m1919f()) {
                RectF rectF2 = new RectF();
                this.f2105D.setRotate(m2314f(), this.f2111e.centerX(), this.f2111e.centerY());
                this.f2105D.mapRect(rectF2, this.f2111e);
                c1828h2.m2047a(AbstractC1901t2.m2716b(rectF, rectF2));
                return c1828h2;
            }
            RectF rectF3 = new RectF();
            if (this.f2122p.m1916d()) {
                this.f2105D.setRotate(m2314f() - m2305d(), this.f2111e.centerX(), this.f2111e.centerY());
                this.f2105D.mapRect(rectF3, this.f2122p.m1908b(f, f2));
                c1828h2.m2047a(AbstractC1901t2.m2717b(rectF, rectF3, this.f2111e.centerX(), this.f2111e.centerY()));
                return c1828h2;
            }
            this.f2105D.setRotate(m2314f(), this.f2111e.centerX(), this.f2111e.centerY());
            this.f2105D.mapRect(rectF3, this.f2110d);
            c1828h2.m2047a(AbstractC1901t2.m2711a(rectF, rectF3, this.f2111e.centerX(), this.f2111e.centerY()));
            return c1828h2;
        }
        RectF rectF4 = new RectF();
        this.f2105D.setRotate(m2314f(), this.f2111e.centerX(), this.f2111e.centerY());
        this.f2105D.mapRect(rectF4, this.f2111e);
        RectF rectF5 = new RectF(this.f2126t);
        rectF5.offset(f, f2);
        c1828h2.m2047a(AbstractC1901t2.m2712a(rectF5, rectF4, this.f2117k));
        this.f2117k = false;
        return c1828h2;
    }

    /* renamed from: e */
    public void m2311e(float f, float f2) {
        this.f2120n = true;
        m2324m();
        this.f2122p.m1915d(true);
    }

    /* renamed from: c */
    public int m2301c(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(this.f2110d, null, 31);
        if (!m2323k()) {
            canvas.save();
            float fM2309e = m2309e();
            RectF rectF = this.f2110d;
            canvas.translate(rectF.left, rectF.top);
            canvas.scale(fM2309e, fM2309e);
            Iterator it = this.f2132z.iterator();
            while (it.hasNext()) {
                ((C1859m2) it.next()).m2451b(canvas, this.f2102A);
            }
            canvas.restore();
        }
        return iSaveLayer;
    }

    /* renamed from: e */
    public void m2310e(float f) {
        this.f2116j = f;
    }

    /* renamed from: e */
    public float m2309e() {
        return (this.f2110d.width() * 1.0f) / this.f2107a.getWidth();
    }

    /* renamed from: d */
    public void m2307d(Canvas canvas) {
        if (this.f2124r == EnumC1853l2.CLIP && this.f2120n) {
            this.f2121o.reset();
            Path path = this.f2121o;
            RectF rectF = this.f2110d;
            path.addRect(rectF.left - 2.0f, rectF.top - 2.0f, rectF.right + 2.0f, rectF.bottom + 2.0f, Path.Direction.CW);
            this.f2121o.addRect(this.f2111e, Path.Direction.CCW);
            canvas.drawPath(this.f2121o, this.f2104C);
        }
    }

    /* renamed from: a */
    public void m2289a(EnumC1853l2 enumC1853l2) {
        if (this.f2124r == enumC1853l2) {
            return;
        }
        m2268b(this.f2129w);
        EnumC1853l2 enumC1853l22 = EnumC1853l2.CLIP;
        if (enumC1853l2 == enumC1853l22) {
            m2270c(true);
        }
        this.f2124r = enumC1853l2;
        if (enumC1853l2 == enumC1853l22) {
            m2272g();
            this.f2114h = m2305d();
            this.f2113g.set(this.f2111e);
            float fM2309e = 1.0f / m2309e();
            Matrix matrix = this.f2105D;
            RectF rectF = this.f2110d;
            matrix.setTranslate(-rectF.left, -rectF.top);
            this.f2105D.postScale(fM2309e, fM2309e);
            this.f2105D.mapRect(this.f2113g);
            this.f2122p.m1905a(this.f2111e, m2314f());
            return;
        }
        if (enumC1853l2 == EnumC1853l2.MOSAIC) {
            m2273l();
        }
        this.f2122p.m1907a(false);
    }

    /* renamed from: c */
    public void m2304c(float f) {
        this.f2115i = f;
    }

    /* renamed from: d */
    public float m2305d() {
        return this.f2115i;
    }

    /* renamed from: f */
    public void m2315f(float f, float f2) {
        b bVar;
        this.f2120n = false;
        m2268b(this.f2129w);
        EnumC1853l2 enumC1853l2 = this.f2124r;
        if (enumC1853l2 == EnumC1853l2.CLIP) {
            this.f2119m = this.f2122p.m1901a(f, f2);
            this.f2122p.m1915d(false);
        } else if ((enumC1853l2 == EnumC1853l2.DOODLE || enumC1853l2 == EnumC1853l2.MOSAIC) && (bVar = this.f2109c) != null) {
            bVar.mo1257b();
        }
    }

    /* renamed from: c */
    private void m2270c(boolean z) {
        if (z != this.f2125s) {
            m2267b(z ? -m2305d() : m2314f());
            this.f2125s = z;
        }
    }

    /* renamed from: d */
    public void m2306d(float f) {
        m2296b(f, this.f2111e.centerX(), this.f2111e.centerY());
    }

    /* renamed from: f */
    public float m2314f() {
        return this.f2116j;
    }

    /* renamed from: a */
    public C1828h2 m2277a(float f, float f2) {
        RectF rectFM1908b = this.f2122p.m1908b(f, f2);
        this.f2105D.setRotate(-m2305d(), this.f2111e.centerX(), this.f2111e.centerY());
        this.f2105D.mapRect(this.f2111e, rectFM1908b);
        return new C1828h2(f + (this.f2111e.centerX() - rectFM1908b.centerX()), f2 + (this.f2111e.centerY() - rectFM1908b.centerY()), m2309e(), m2305d());
    }

    /* renamed from: b */
    private void m2268b(InterfaceC1865n2 interfaceC1865n2) {
        if (interfaceC1865n2 == null) {
            return;
        }
        if (!interfaceC1865n2.mo1284a()) {
            if (!this.f2130x.contains(interfaceC1865n2)) {
                this.f2130x.add(interfaceC1865n2);
            }
            if (this.f2129w == interfaceC1865n2) {
                this.f2129w = null;
                return;
            }
            return;
        }
        interfaceC1865n2.dismiss();
    }

    /* renamed from: a */
    public void m2291a(InterfaceC1865n2 interfaceC1865n2) {
        if (interfaceC1865n2 != null) {
            m2269c(interfaceC1865n2);
        }
    }

    /* renamed from: a */
    public void m2290a(C1859m2 c1859m2, float f, float f2) {
        if (c1859m2 == null) {
            return;
        }
        float fM2309e = 1.0f / m2309e();
        this.f2105D.setTranslate(f, f2);
        this.f2105D.postRotate(-m2305d(), this.f2111e.centerX(), this.f2111e.centerY());
        Matrix matrix = this.f2105D;
        RectF rectF = this.f2110d;
        matrix.postTranslate(-rectF.left, -rectF.top);
        this.f2105D.postScale(fM2309e, fM2309e);
        c1859m2.m2448a(this.f2105D);
        int i = a.f2133a[c1859m2.m2450b().ordinal()];
        if (i == 1) {
            c1859m2.m2445a(c1859m2.m2453d() * fM2309e);
            this.f2131y.add(c1859m2);
        } else {
            if (i != 2) {
                return;
            }
            c1859m2.m2445a(c1859m2.m2453d() * fM2309e);
            this.f2132z.add(c1859m2);
        }
    }

    /* renamed from: b */
    public void m2299b(c cVar) {
        List list = this.f2106E;
        if (list != null) {
            list.remove(cVar);
        }
    }

    /* renamed from: b */
    public void m2298b(Canvas canvas) {
        canvas.clipRect(this.f2122p.m1913c() ? this.f2110d : this.f2111e);
        canvas.drawBitmap(this.f2107a, (Rect) null, this.f2110d, (Paint) null);
    }

    /* renamed from: b */
    public void m2296b(float f, float f2, float f3) {
        m2280a(f / m2309e(), f2, f3);
    }

    /* renamed from: a */
    public void m2288a(c cVar) {
        if (this.f2106E == null) {
            this.f2106E = new ArrayList();
        }
        this.f2106E.add(cVar);
    }

    /* renamed from: b */
    public void m2300b(boolean z) {
        this.f2118l = false;
        this.f2123q = true;
    }

    /* renamed from: b */
    public void m2297b(int i) {
        this.f2122p.m1903a(i);
    }

    /* renamed from: a */
    private void m2266a() {
        List<c> list = this.f2106E;
        if (list != null) {
            for (c cVar : list) {
                if (cVar != null) {
                    cVar.mo1321a();
                }
            }
        }
    }

    /* renamed from: a */
    public void m2286a(Canvas canvas, int i) {
        canvas.drawBitmap(this.f2108b, (Rect) null, this.f2110d, this.f2103B);
        canvas.restoreToCount(i);
    }

    /* renamed from: a */
    public void m2284a(Canvas canvas) {
        if (m2320h()) {
            return;
        }
        canvas.save();
        float fM2309e = m2309e();
        RectF rectF = this.f2110d;
        canvas.translate(rectF.left, rectF.top);
        canvas.scale(fM2309e, fM2309e);
        Iterator it = this.f2131y.iterator();
        while (it.hasNext()) {
            ((C1859m2) it.next()).m2447a(canvas, this.f2102A);
        }
        canvas.restore();
    }

    /* renamed from: a */
    public void m2285a(Canvas canvas, float f, float f2) {
        if (this.f2124r == EnumC1853l2.CLIP) {
            this.f2122p.m1904a(canvas);
        }
    }

    /* renamed from: a */
    public C1828h2 m2278a(float f, float f2, float f3, float f4) {
        if (this.f2124r != EnumC1853l2.CLIP) {
            return null;
        }
        this.f2122p.m1915d(false);
        InterfaceC1800d2.a aVar = this.f2119m;
        if (aVar == null) {
            return null;
        }
        this.f2122p.m1906a(aVar, f3, f4);
        RectF rectF = new RectF();
        this.f2105D.setRotate(m2305d(), this.f2111e.centerX(), this.f2111e.centerY());
        this.f2105D.mapRect(rectF, this.f2110d);
        RectF rectFM1908b = this.f2122p.m1908b(f, f2);
        C1828h2 c1828h2 = new C1828h2(f, f2, m2309e(), m2314f());
        c1828h2.m2047a(AbstractC1901t2.m2711a(rectFM1908b, rectF, this.f2111e.centerX(), this.f2111e.centerY()));
        return c1828h2;
    }

    /* renamed from: a */
    public void m2281a(int i) {
        this.f2116j = Math.round((this.f2115i + i) / 90.0f) * 90;
        if (this.f2122p.m1918e()) {
            this.f2111e.set(this.f2110d);
        }
        this.f2122p.m1905a(this.f2111e, m2314f());
    }

    /* renamed from: a */
    public void m2280a(float f, float f2, float f3) {
        if (f == 1.0f) {
            return;
        }
        if (Math.max(this.f2111e.width(), this.f2111e.height()) >= 10000.0f || Math.min(this.f2111e.width(), this.f2111e.height()) <= 500.0f) {
            f += (1.0f - f) / 2.0f;
        }
        this.f2105D.setScale(f, f, f2, f3);
        this.f2105D.mapRect(this.f2110d);
        this.f2105D.mapRect(this.f2111e);
        this.f2110d.contains(this.f2111e);
        for (InterfaceC1865n2 interfaceC1865n2 : this.f2130x) {
            this.f2105D.mapRect(interfaceC1865n2.getFrame());
            float x = interfaceC1865n2.getX() + interfaceC1865n2.getPivotX();
            float y = interfaceC1865n2.getY() + interfaceC1865n2.getPivotY();
            interfaceC1865n2.mo1281a(f);
            interfaceC1865n2.setX((interfaceC1865n2.getX() + interfaceC1865n2.getFrame().centerX()) - x);
            interfaceC1865n2.setY((interfaceC1865n2.getY() + interfaceC1865n2.getFrame().centerY()) - y);
        }
    }

    /* renamed from: a */
    public void m2279a(float f) {
        this.f2122p.m1902a(f);
    }

    /* renamed from: a */
    public boolean m2293a(float f, float f2, boolean z) {
        this.f2123q = true;
        if (this.f2124r == EnumC1853l2.CLIP) {
            boolean z2 = !this.f2118l;
            this.f2122p.m1909b(false);
            this.f2122p.m1907a(true);
            this.f2122p.m1912c(false);
            return z2;
        }
        if (this.f2125s && !this.f2118l) {
            m2270c(false);
        }
        return false;
    }

    /* renamed from: a */
    public void m2292a(boolean z) {
        this.f2118l = true;
        Log.d("IMGImage", "Homing cancel");
    }

    /* renamed from: a */
    public void m2282a(int i, int i2) {
        C1807e2 c1807e2 = this.f2122p;
        if (c1807e2 != null) {
            c1807e2.m1917e(i, i2);
        }
    }

    /* renamed from: a */
    public void m2287a(b bVar) {
        this.f2109c = bVar;
    }
}
