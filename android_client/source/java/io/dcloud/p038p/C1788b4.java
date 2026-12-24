package io.dcloud.p038p;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import io.dcloud.WebviewActivity;
import io.dcloud.base.C1271R;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.b4 */
/* loaded from: classes2.dex */
public class C1788b4 {

    /* renamed from: g */
    private static C1788b4 f1654g;

    /* renamed from: e */
    Context f1659e;

    /* renamed from: a */
    int f1655a = -16777216;

    /* renamed from: b */
    int f1656b = -16777216;

    /* renamed from: c */
    int f1657c = -16777216;

    /* renamed from: d */
    int f1658d = 17;

    /* renamed from: f */
    String f1660f = "isSelected";

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.b4$a */
    class a extends ClickableSpan {

        /* renamed from: a */
        final /* synthetic */ URLSpan f1661a;

        a(URLSpan uRLSpan) {
            this.f1661a = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            try {
                String url = this.f1661a.getURL();
                Intent intent = new Intent();
                intent.setClass(C1788b4.this.f1659e, WebviewActivity.class);
                intent.putExtra("url", url);
                intent.setData(Uri.parse(url));
                intent.setAction("android.intent.action.VIEW");
                intent.setFlags(268435456);
                intent.putExtra("ANIM", "POP");
                C1788b4.this.f1659e.startActivity(intent, ActivityOptionsCompat.makeCustomAnimation(C1788b4.this.f1659e, C1271R.anim.dcloud_pop_in, C1271R.anim.dcloud_pop_in_out).toBundle());
            } catch (Exception unused) {
            }
        }
    }

    public C1788b4(Context context) {
        this.f1659e = context;
    }

    /* renamed from: a */
    public static C1788b4 m1767a(Context context) {
        if (f1654g == null) {
            f1654g = new C1788b4(context);
        }
        return f1654g;
    }

    /* renamed from: a */
    public CharSequence m1769a(String str) {
        Spanned spannedFromHtml = Html.fromHtml(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class)) {
            m1768a(spannableStringBuilder, uRLSpan);
        }
        return spannableStringBuilder;
    }

    /* renamed from: a */
    private void m1768a(SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan) {
        int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
        int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
        spannableStringBuilder.setSpan(new a(uRLSpan), spanStart, spanEnd, spannableStringBuilder.getSpanFlags(uRLSpan));
        spannableStringBuilder.setSpan(new TextAppearanceSpan(this.f1659e, C1271R.style.textAppearance), spanStart, spanEnd, 33);
    }
}
