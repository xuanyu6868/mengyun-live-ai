package io.dcloud.feature.gallery.imageedit.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import io.dcloud.feature.gallery.imageedit.DialogC1492b;
import io.dcloud.p038p.C1895s2;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class IMGStickerTextView extends IMGStickerView implements DialogC1492b.a {

    /* renamed from: p */
    private static float f987p = -1.0f;

    /* renamed from: m */
    private TextView f988m;

    /* renamed from: n */
    private C1895s2 f989n;

    /* renamed from: o */
    private DialogC1492b f990o;

    public IMGStickerTextView(Context context) {
        this(context, null, 0);
    }

    private DialogC1492b getDialog() {
        if (this.f990o == null) {
            this.f990o = new DialogC1492b(getContext(), this);
        }
        return this.f990o;
    }

    @Override // io.dcloud.feature.gallery.imageedit.view.IMGStickerView
    /* renamed from: a */
    public View mo1278a(Context context) {
        TextView textView = new TextView(context);
        this.f988m = textView;
        textView.setTextSize(f987p);
        this.f988m.setPadding(26, 26, 26, 26);
        this.f988m.setTextColor(-1);
        return this.f988m;
    }

    @Override // io.dcloud.feature.gallery.imageedit.view.IMGStickerView
    /* renamed from: b */
    public void mo1279b(Context context) {
        if (f987p <= 0.0f) {
            f987p = TypedValue.applyDimension(2, 24.0f, context.getResources().getDisplayMetrics());
        }
        super.mo1279b(context);
    }

    @Override // io.dcloud.feature.gallery.imageedit.view.IMGStickerView
    /* renamed from: c */
    public void mo1280c() {
        DialogC1492b dialog = getDialog();
        dialog.m1274a(this.f989n);
        dialog.show();
    }

    public C1895s2 getText() {
        return this.f989n;
    }

    public void setText(C1895s2 c1895s2) {
        TextView textView;
        this.f989n = c1895s2;
        if (c1895s2 == null || (textView = this.f988m) == null) {
            return;
        }
        textView.setText(c1895s2.m2687c());
        this.f988m.setTextColor(this.f989n.m2686b());
        this.f988m.setBackgroundColor(this.f989n.m2685a());
    }

    public IMGStickerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IMGStickerTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // io.dcloud.feature.gallery.imageedit.DialogC1492b.a
    /* renamed from: a */
    public void mo1256a(C1895s2 c1895s2) {
        TextView textView;
        this.f989n = c1895s2;
        if (c1895s2 == null || (textView = this.f988m) == null) {
            return;
        }
        textView.setText(c1895s2.m2687c());
        this.f988m.setTextColor(this.f989n.m2686b());
        this.f988m.setBackgroundColor(this.f989n.m2685a());
    }
}
