package io.dcloud.p038p;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import io.dcloud.p038p.InterfaceC1889r2;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.p2 */
/* loaded from: classes2.dex */
public class C1877p2 implements InterfaceC1889r2, InterfaceC1889r2.a {

    /* renamed from: a */
    private RectF f2267a;

    /* renamed from: b */
    private View f2268b;

    /* renamed from: c */
    private InterfaceC1889r2.a f2269c;

    /* renamed from: d */
    private boolean f2270d = false;

    public C1877p2(View view) {
        this.f2268b = view;
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: a */
    public boolean mo1284a() {
        return this.f2270d;
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: b */
    public boolean mo1286b() {
        if (mo1284a()) {
            return false;
        }
        this.f2270d = true;
        mo1305a(this.f2268b);
        return true;
    }

    /* renamed from: c */
    public boolean m2589c() {
        return mo1311b(this.f2268b);
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    public boolean dismiss() {
        if (!mo1284a()) {
            return false;
        }
        this.f2270d = false;
        mo1313c(this.f2268b);
        return true;
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    public RectF getFrame() {
        if (this.f2267a == null) {
            this.f2267a = new RectF(0.0f, 0.0f, this.f2268b.getWidth(), this.f2268b.getHeight());
            float x = this.f2268b.getX() + this.f2268b.getPivotX();
            float y = this.f2268b.getY() + this.f2268b.getPivotY();
            Matrix matrix = new Matrix();
            matrix.setTranslate(this.f2268b.getX(), this.f2268b.getY());
            matrix.postScale(this.f2268b.getScaleX(), this.f2268b.getScaleY(), x, y);
            matrix.mapRect(this.f2267a);
        }
        return this.f2267a;
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: a */
    public void mo1283a(InterfaceC1889r2.a aVar) {
        this.f2269c = aVar;
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2.a
    /* renamed from: c */
    public void mo1313c(View view) {
        this.f2267a = null;
        view.invalidate();
        InterfaceC1889r2.a aVar = this.f2269c;
        if (aVar != null) {
            aVar.mo1313c(view);
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2.a
    /* renamed from: a */
    public void mo1305a(View view) {
        view.invalidate();
        InterfaceC1889r2.a aVar = this.f2269c;
        if (aVar != null) {
            aVar.mo1305a(view);
        }
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2
    /* renamed from: b */
    public void mo1285b(InterfaceC1889r2.a aVar) {
        this.f2269c = null;
    }

    @Override // io.dcloud.p038p.InterfaceC1889r2.a
    /* renamed from: b */
    public boolean mo1311b(View view) {
        InterfaceC1889r2.a aVar = this.f2269c;
        return aVar != null && aVar.mo1311b(view);
    }
}
