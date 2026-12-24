package io.dcloud.p038p;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import io.dcloud.p038p.InterfaceC1800d2;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.e2 */
/* loaded from: classes2.dex */
public class C1807e2 implements InterfaceC1800d2 {

    /* renamed from: e */
    RectF f1731e = new RectF();

    /* renamed from: f */
    RectF f1732f = new RectF();

    /* renamed from: g */
    RectF f1733g = new RectF();

    /* renamed from: h */
    RectF f1734h = new RectF();

    /* renamed from: i */
    RectF f1735i = new RectF();

    /* renamed from: j */
    float[] f1736j = new float[16];

    /* renamed from: k */
    float[] f1737k = new float[32];

    /* renamed from: l */
    float[][] f1738l = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2, 4);

    /* renamed from: m */
    private boolean f1739m = false;

    /* renamed from: n */
    private boolean f1740n = true;

    /* renamed from: o */
    boolean f1741o = false;

    /* renamed from: p */
    private boolean f1742p = false;

    /* renamed from: q */
    Matrix f1743q = new Matrix();

    /* renamed from: r */
    Path f1744r = new Path();

    /* renamed from: s */
    Paint f1745s;

    /* renamed from: t */
    public int f1746t;

    /* renamed from: u */
    private float[] f1747u;

    /* renamed from: v */
    private boolean f1748v;

    public C1807e2() {
        Paint paint = new Paint(1);
        this.f1745s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f1745s.setStrokeCap(Paint.Cap.SQUARE);
        this.f1746t = 0;
        this.f1747u = new float[]{1.0f, 1.0f};
        this.f1748v = false;
    }

    /* renamed from: a */
    public void m1905a(RectF rectF, float f) {
        RectF rectF2 = new RectF();
        this.f1743q.setRotate(f, rectF.centerX(), rectF.centerY());
        this.f1743q.mapRect(rectF2, rectF);
        m1911c(rectF2.width(), rectF2.height());
    }

    /* renamed from: b */
    public boolean m1910b() {
        this.f1732f.set(this.f1731e);
        this.f1733g.set(this.f1731e);
        AbstractC1901t2.m2714a(this.f1734h, this.f1733g, 60.0f);
        boolean z = !this.f1733g.equals(this.f1732f);
        this.f1742p = z;
        return z;
    }

    /* renamed from: c */
    void m1911c(float f, float f2) {
        m1912c(true);
        if (this.f1748v) {
            float[] fArr = this.f1747u;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = (f / f3) * f4;
            if (f5 > f2) {
                f = (f2 / f4) * f3;
            } else {
                f2 = f5;
            }
        }
        this.f1731e.set(0.0f, 0.0f, f, f2);
        AbstractC1901t2.m2714a(this.f1734h, this.f1731e, 60.0f);
        this.f1733g.set(this.f1731e);
    }

    /* renamed from: d */
    public void m1914d(float f, float f2) {
        this.f1735i.set(0.0f, 0.0f, f, f2);
        this.f1734h.set(0.0f, this.f1746t, f, f2 * 0.85f);
        if (this.f1731e.isEmpty()) {
            return;
        }
        AbstractC1901t2.m2713a(this.f1734h, this.f1731e);
        this.f1733g.set(this.f1731e);
    }

    /* renamed from: e */
    public void m1917e(float f, float f2) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        this.f1747u = new float[]{f, f2};
        this.f1748v = true;
    }

    /* renamed from: f */
    public boolean m1919f() {
        return this.f1740n;
    }

    /* renamed from: e */
    public boolean m1918e() {
        return this.f1748v;
    }

    /* renamed from: a */
    public void m1902a(float f) {
        if (this.f1742p) {
            RectF rectF = this.f1731e;
            RectF rectF2 = this.f1732f;
            float f2 = rectF2.left;
            RectF rectF3 = this.f1733g;
            float f3 = f2 + ((rectF3.left - f2) * f);
            float f4 = rectF2.top;
            float f5 = f4 + ((rectF3.top - f4) * f);
            float f6 = rectF2.right;
            float f7 = f6 + ((rectF3.right - f6) * f);
            float f8 = rectF2.bottom;
            rectF.set(f3, f5, f7, f8 + ((rectF3.bottom - f8) * f));
        }
    }

    /* renamed from: b */
    public void m1909b(boolean z) {
        this.f1742p = z;
    }

    /* renamed from: b */
    public RectF m1908b(float f, float f2) {
        RectF rectF = new RectF(this.f1731e);
        rectF.offset(f, f2);
        return rectF;
    }

    /* renamed from: a */
    public void m1907a(boolean z) {
        this.f1739m = z;
    }

    /* renamed from: d */
    public boolean m1916d() {
        return this.f1742p;
    }

    /* renamed from: a */
    public RectF m1900a() {
        return this.f1733g;
    }

    /* renamed from: d */
    public void m1915d(boolean z) {
        this.f1741o = z;
    }

    /* renamed from: a */
    public void m1904a(Canvas canvas) {
        if (this.f1740n) {
            return;
        }
        int i = 0;
        float[] fArr = {this.f1731e.width(), this.f1731e.height()};
        for (int i2 = 0; i2 < this.f1738l.length; i2++) {
            int i3 = 0;
            while (true) {
                float[] fArr2 = this.f1738l[i2];
                if (i3 < fArr2.length) {
                    fArr2[i3] = fArr[i2] * InterfaceC1800d2.f1702a[i3];
                    i3++;
                }
            }
        }
        int i4 = 0;
        while (true) {
            float[] fArr3 = this.f1736j;
            if (i4 >= fArr3.length) {
                break;
            }
            fArr3[i4] = this.f1738l[i4 & 1][(1935858840 >>> (i4 << 1)) & 3];
            i4++;
        }
        while (true) {
            float[] fArr4 = this.f1737k;
            if (i < fArr4.length) {
                float f = this.f1738l[i & 1][(179303760 >>> i) & 1];
                float[] fArr5 = InterfaceC1800d2.f1704c;
                byte b = InterfaceC1800d2.f1705d[i];
                fArr4[i] = f + fArr5[b & 3] + InterfaceC1800d2.f1703b[b >> 2];
                i++;
            } else {
                RectF rectF = this.f1731e;
                canvas.translate(rectF.left, rectF.top);
                this.f1745s.setStyle(Paint.Style.STROKE);
                this.f1745s.setColor(-2130706433);
                this.f1745s.setStrokeWidth(3.0f);
                canvas.drawLines(this.f1736j, this.f1745s);
                RectF rectF2 = this.f1731e;
                canvas.translate(-rectF2.left, -rectF2.top);
                this.f1745s.setColor(-1);
                this.f1745s.setStrokeWidth(4.0f);
                canvas.drawRect(this.f1731e, this.f1745s);
                RectF rectF3 = this.f1731e;
                canvas.translate(rectF3.left, rectF3.top);
                this.f1745s.setColor(-1);
                this.f1745s.setStrokeWidth(10.0f);
                canvas.drawLines(this.f1737k, this.f1745s);
                return;
            }
        }
    }

    /* renamed from: c */
    public boolean m1913c() {
        return this.f1739m;
    }

    /* renamed from: c */
    public void m1912c(boolean z) {
        this.f1740n = z;
    }

    /* renamed from: a */
    public InterfaceC1800d2.a m1901a(float f, float f2) {
        if (!InterfaceC1800d2.a.m1856a(this.f1731e, -48.0f, f, f2) || InterfaceC1800d2.a.m1856a(this.f1731e, 48.0f, f, f2)) {
            return null;
        }
        float[] fArrM1857a = InterfaceC1800d2.a.m1857a(this.f1731e, 0.0f, 0.0f);
        float[] fArr = {f, f2};
        int i = 0;
        for (int i2 = 0; i2 < fArrM1857a.length; i2++) {
            if (Math.abs(fArrM1857a[i2] - fArr[i2 >> 1]) < 48.0f) {
                i |= 1 << i2;
            }
        }
        InterfaceC1800d2.a aVarM1855a = InterfaceC1800d2.a.m1855a(i);
        if (aVarM1855a != null) {
            this.f1742p = false;
        }
        return aVarM1855a;
    }

    /* renamed from: a */
    public void m1906a(InterfaceC1800d2.a aVar, float f, float f2) {
        boolean z = this.f1748v;
        aVar.m1859a(z ? this.f1733g : this.f1734h, this.f1731e, f, f2, this.f1747u, z);
    }

    /* renamed from: a */
    public void m1903a(int i) {
        this.f1746t = i;
    }
}
