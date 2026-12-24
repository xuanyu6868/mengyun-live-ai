package io.dcloud.p038p;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.m2 */
/* loaded from: classes2.dex */
public class C1859m2 {

    /* renamed from: a */
    protected Path f2180a;

    /* renamed from: b */
    private int f2181b;

    /* renamed from: c */
    private float f2182c;

    /* renamed from: d */
    private EnumC1853l2 f2183d;

    public C1859m2() {
        this(new Path());
    }

    /* renamed from: a */
    public int m2444a() {
        return this.f2181b;
    }

    /* renamed from: b */
    public EnumC1853l2 m2450b() {
        return this.f2183d;
    }

    /* renamed from: c */
    public Path m2452c() {
        return this.f2180a;
    }

    /* renamed from: d */
    public float m2453d() {
        return this.f2182c;
    }

    public C1859m2(Path path) {
        this(path, EnumC1853l2.DOODLE);
    }

    /* renamed from: a */
    public void m2446a(int i) {
        this.f2181b = i;
    }

    /* renamed from: b */
    public void m2451b(Canvas canvas, Paint paint) {
        if (this.f2183d == EnumC1853l2.MOSAIC) {
            paint.setStrokeWidth(this.f2182c);
            canvas.drawPath(this.f2180a, paint);
        }
    }

    public C1859m2(Path path, EnumC1853l2 enumC1853l2) {
        this(path, enumC1853l2, -65536);
    }

    /* renamed from: a */
    public void m2449a(EnumC1853l2 enumC1853l2) {
        this.f2183d = enumC1853l2;
    }

    public C1859m2(Path path, EnumC1853l2 enumC1853l2, int i) {
        this(path, enumC1853l2, i, 72.0f);
    }

    /* renamed from: a */
    public void m2445a(float f) {
        this.f2182c = f;
    }

    public C1859m2(Path path, EnumC1853l2 enumC1853l2, int i, float f) {
        this.f2181b = -65536;
        this.f2182c = 72.0f;
        EnumC1853l2 enumC1853l22 = EnumC1853l2.NONE;
        this.f2180a = path;
        this.f2183d = enumC1853l2;
        this.f2181b = i;
        this.f2182c = f;
        if (enumC1853l2 == EnumC1853l2.MOSAIC) {
            path.setFillType(Path.FillType.EVEN_ODD);
        }
    }

    /* renamed from: a */
    public void m2447a(Canvas canvas, Paint paint) {
        if (this.f2183d == EnumC1853l2.DOODLE) {
            paint.setColor(this.f2181b);
            paint.setStrokeWidth(this.f2182c);
            canvas.drawPath(this.f2180a, paint);
        }
    }

    /* renamed from: a */
    public void m2448a(Matrix matrix) {
        this.f2180a.transform(matrix);
    }
}
