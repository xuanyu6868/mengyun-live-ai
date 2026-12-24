package io.dcloud.feature.internal.splash;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.internal.splash.a */
/* loaded from: classes.dex */
public class C1530a extends View {

    /* renamed from: E */
    private static float f1026E = 2.0f;

    /* renamed from: A */
    Paint f1027A;

    /* renamed from: B */
    Path f1028B;

    /* renamed from: C */
    int f1029C;

    /* renamed from: D */
    PaintFlagsDrawFilter f1030D;

    /* renamed from: a */
    private DisplayMetrics f1031a;

    /* renamed from: b */
    Bitmap f1032b;

    /* renamed from: c */
    int f1033c;

    /* renamed from: d */
    int f1034d;

    /* renamed from: e */
    int f1035e;

    /* renamed from: f */
    int f1036f;

    /* renamed from: g */
    int f1037g;

    /* renamed from: h */
    int f1038h;

    /* renamed from: i */
    int f1039i;

    /* renamed from: j */
    int f1040j;

    /* renamed from: k */
    int f1041k;

    /* renamed from: l */
    int f1042l;

    /* renamed from: m */
    int f1043m;

    /* renamed from: n */
    int f1044n;

    /* renamed from: o */
    int f1045o;

    /* renamed from: p */
    int f1046p;

    /* renamed from: q */
    int f1047q;

    /* renamed from: r */
    int f1048r;

    /* renamed from: s */
    int f1049s;

    /* renamed from: t */
    int f1050t;

    /* renamed from: u */
    int f1051u;

    /* renamed from: v */
    int f1052v;

    /* renamed from: w */
    int f1053w;

    /* renamed from: x */
    int f1054x;

    /* renamed from: y */
    RectF f1055y;

    /* renamed from: z */
    RectF f1056z;

    public C1530a(Context context, boolean z) {
        super(context);
        this.f1032b = null;
        this.f1027A = new Paint();
        this.f1028B = new Path();
        this.f1029C = 0;
        this.f1030D = null;
        if (z) {
            f1026E = 6.0f;
        }
        this.f1030D = new PaintFlagsDrawFilter(0, 3);
    }

    /* renamed from: b */
    private void m1341b(Canvas canvas) {
        this.f1027A.reset();
        this.f1027A.setAntiAlias(true);
        this.f1027A.setStyle(Paint.Style.STROKE);
        this.f1027A.setStrokeWidth(this.f1038h);
        this.f1027A.setColor(this.f1053w);
        canvas.drawArc(this.f1056z, this.f1050t, this.f1051u, false, this.f1027A);
        int i = (int) (this.f1051u + f1026E);
        this.f1051u = i;
        if (i > 360) {
            this.f1051u = i - 360;
        }
        invalidate();
    }

    /* renamed from: c */
    private void m1342c(Canvas canvas) {
        this.f1027A.reset();
        Bitmap bitmap = this.f1032b;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f1027A.setColor(-1118482);
            this.f1027A.setAntiAlias(true);
            this.f1027A.setStyle(Paint.Style.FILL);
            RectF rectF = this.f1055y;
            float fWidth = rectF.left + (rectF.width() / 2.0f);
            RectF rectF2 = this.f1055y;
            canvas.drawCircle(fWidth, rectF2.top + (rectF2.height() / 2.0f), this.f1055y.width() / 2.0f, this.f1027A);
            return;
        }
        canvas.save();
        try {
            canvas.clipPath(this.f1028B);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f1027A.setAntiAlias(true);
        canvas.setDrawFilter(this.f1030D);
        canvas.drawBitmap(this.f1032b, (Rect) null, this.f1055y, this.f1027A);
        canvas.restore();
        this.f1027A.setStrokeWidth((this.f1037g * 4) + 3);
        this.f1027A.setStyle(Paint.Style.STROKE);
        this.f1027A.setAntiAlias(true);
        this.f1027A.setColor(this.f1029C);
        RectF rectF3 = this.f1055y;
        float fWidth2 = rectF3.left + (rectF3.width() / 2.0f);
        RectF rectF4 = this.f1055y;
        canvas.drawCircle(fWidth2, rectF4.top + (rectF4.height() / 2.0f), ((this.f1055y.width() / 2.0f) + (r0 / 2)) - (3 / 8), this.f1027A);
    }

    /* renamed from: a */
    float m1343a(float f) {
        if (this.f1031a == null) {
            this.f1031a = getResources().getDisplayMetrics();
        }
        return TypedValue.applyDimension(1, f, this.f1031a);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        m1342c(canvas);
        m1340a(canvas);
        m1341b(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f1033c, this.f1034d);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        this.f1029C = i;
    }

    public void setBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = this.f1032b;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f1032b.recycle();
        }
        this.f1032b = bitmap;
    }

    /* renamed from: a */
    public void m1344a(Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        int left = getLeft();
        int top = getTop();
        this.f1032b = bitmap;
        this.f1033c = i;
        this.f1034d = i2;
        this.f1037g = i3;
        int i6 = i3 * 8;
        int i7 = i - i6;
        this.f1035e = i7;
        int i8 = i2 - i6;
        this.f1036f = i8;
        this.f1042l = ((i - i7) / 2) + left;
        this.f1043m = ((i2 - i8) / 2) + top;
        this.f1055y = new RectF(this.f1042l, this.f1043m, r6 + this.f1035e, r8 + this.f1036f);
        this.f1028B.reset();
        this.f1028B.addRoundRect(this.f1055y, this.f1042l + (this.f1035e / 2), this.f1043m + (this.f1036f / 2), Path.Direction.CCW);
        int i9 = this.f1033c;
        int i10 = i9 / 2;
        int i11 = this.f1037g;
        this.f1041k = i10 - i11;
        this.f1053w = i5;
        this.f1054x = i4;
        this.f1039i = i10 + left;
        int i12 = this.f1034d;
        this.f1040j = (i12 / 2) + top;
        this.f1050t = 270;
        this.f1052v = 270;
        this.f1038h = i11;
        int i13 = left + i11;
        this.f1044n = i13;
        int i14 = top + i11;
        this.f1045o = i14;
        int i15 = i11 * 2;
        int i16 = i9 - i15;
        this.f1048r = i16;
        int i17 = i12 - i15;
        this.f1049s = i17;
        this.f1046p = i13 + i16;
        this.f1047q = i14 + i17;
        this.f1056z = new RectF(this.f1044n, this.f1045o, this.f1046p, this.f1047q);
    }

    /* renamed from: a */
    private void m1340a(Canvas canvas) {
        this.f1027A.reset();
        this.f1027A.setStrokeWidth(this.f1037g);
        this.f1027A.setStyle(Paint.Style.STROKE);
        this.f1027A.setAntiAlias(true);
        this.f1027A.setColor(this.f1054x);
        canvas.drawCircle(this.f1039i, this.f1040j, this.f1041k, this.f1027A);
    }
}
