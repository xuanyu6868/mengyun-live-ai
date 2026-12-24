package io.dcloud.sdk.base.dcloud;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.renderscript.Allocation;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import io.dcloud.sdk.base.dcloud.ADHandler;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.base.dcloud.f */
/* loaded from: classes2.dex */
public class C1958f extends View {

    /* renamed from: a */
    Bitmap f2701a;

    /* renamed from: b */
    int f2702b;

    /* renamed from: c */
    int f2703c;

    /* renamed from: d */
    ADHandler.C1949e f2704d;

    /* renamed from: e */
    Paint f2705e;

    /* renamed from: f */
    Rect f2706f;

    /* renamed from: g */
    RectF f2707g;

    /* renamed from: h */
    Bitmap f2708h;

    /* renamed from: i */
    RectF f2709i;

    public C1958f(Context context, Bitmap bitmap, ADHandler.C1949e c1949e) {
        super(context);
        this.f2701a = null;
        this.f2702b = 0;
        this.f2703c = 0;
        this.f2704d = null;
        this.f2705e = new Paint();
        this.f2706f = null;
        this.f2707g = null;
        this.f2708h = null;
        this.f2709i = null;
        this.f2701a = bitmap;
        this.f2704d = c1949e;
    }

    /* renamed from: a */
    private void m3118a(Canvas canvas) {
        float height = this.f2701a.getHeight();
        float width = this.f2701a.getWidth();
        float height2 = getHeight() > 0 ? getHeight() : canvas.getHeight();
        float width2 = getWidth() > 0 ? getWidth() : canvas.getWidth();
        float f = height / width;
        float f2 = (height2 / width2) - f;
        if (f2 <= 0.15d) {
            this.f2707g = new RectF(0.0f, 0.0f, width2, height2);
            return;
        }
        float f3 = (height2 - (f * width2)) / 2.0f;
        this.f2707g = new RectF(0.0f, f3, width2, height2 - f3);
        if (this.f2709i == null) {
            int i = (int) width;
            int i2 = (int) height;
            this.f2708h = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(this.f2708h);
            canvas2.drawBitmap(this.f2701a, new Rect(0, 0, i, i2), new Rect(0, 0, i, i2), new Paint());
            canvas2.drawColor(m3119b(this.f2701a) >= 128 ? 1711276032 : 1728053247);
            float f4 = (f2 * width) / 2.0f;
            this.f2709i = new RectF(-f4, 0.0f, width2 + f4, height2);
            m3117a(this.f2708h);
        }
    }

    /* renamed from: b */
    public int m3119b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < width; i3++) {
            for (int i4 = 0; i4 < height; i4++) {
                i2++;
                int pixel = bitmap.getPixel(i3, i4);
                i = (int) (i + (((((-16711681) | pixel) >> 16) & 255) * 0.299d) + (((((-65281) | pixel) >> 8) & 255) * 0.587d) + (((pixel | (-256)) & 255) * 0.114d));
            }
        }
        return i / i2;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2708h = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.f2701a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m3118a(canvas);
        Bitmap bitmap2 = this.f2708h;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, this.f2706f, this.f2709i, this.f2705e);
        }
        canvas.drawBitmap(this.f2701a, this.f2706f, this.f2707g, this.f2705e);
    }

    /* renamed from: a */
    private void m3117a(Bitmap bitmap) {
        RenderScript renderScriptCreate = RenderScript.create(getContext());
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, allocationCreateFromBitmap.getElement());
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(20.0f);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap);
        allocationCreateFromBitmap.copyTo(bitmap);
        renderScriptCreate.destroy();
    }
}
