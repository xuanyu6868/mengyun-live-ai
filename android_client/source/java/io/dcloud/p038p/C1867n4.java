package io.dcloud.p038p;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.n4 */
/* loaded from: classes2.dex */
public class C1867n4 extends Drawable {

    /* renamed from: a */
    Paint f2207a = new Paint();

    /* renamed from: b */
    RectF f2208b = null;

    /* renamed from: c */
    Bitmap f2209c = null;

    /* renamed from: d */
    RectF f2210d = null;

    /* renamed from: e */
    Bitmap f2211e;

    /* renamed from: f */
    Context f2212f;

    public C1867n4(Bitmap bitmap, Context context) {
        this.f2211e = bitmap;
        this.f2212f = context;
    }

    /* renamed from: a */
    private void m2514a() {
        Rect bounds = getBounds();
        float height = this.f2211e.getHeight();
        float width = this.f2211e.getWidth();
        float fHeight = bounds.height();
        float fWidth = bounds.width();
        float f = height / width;
        float f2 = (fHeight / fWidth) - f;
        if (f2 <= 0.15d) {
            this.f2208b = new RectF(0.0f, 0.0f, fWidth, fHeight);
            return;
        }
        float f3 = (fHeight - (f * fWidth)) / 2.0f;
        this.f2208b = new RectF(0.0f, f3, fWidth, fHeight - f3);
        if (this.f2210d == null) {
            this.f2209c = this.f2211e.copy(Bitmap.Config.ARGB_8888, true);
            Canvas canvas = new Canvas(this.f2209c);
            canvas.scale(0.25f, 0.25f, width / 2.0f, height / 2.0f);
            canvas.drawColor(1711276032);
            float f4 = (f2 * width) / 2.0f;
            this.f2210d = new RectF(-f4, 0.0f, fWidth + f4, fHeight);
            m2515a(this.f2209c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f2211e;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (this.f2209c == null) {
            m2514a();
        }
        Bitmap bitmap2 = this.f2209c;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, this.f2210d, this.f2207a);
        }
        canvas.drawBitmap(this.f2211e, (Rect) null, this.f2208b, this.f2207a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* renamed from: a */
    private void m2515a(Bitmap bitmap) {
        RenderScript renderScriptCreate = RenderScript.create(this.f2212f);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, allocationCreateFromBitmap.getElement());
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(20.0f);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap);
        allocationCreateFromBitmap.copyTo(bitmap);
        renderScriptCreate.destroy();
    }
}
