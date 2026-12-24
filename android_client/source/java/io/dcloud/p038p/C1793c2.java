package io.dcloud.p038p;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.c2 */
/* loaded from: classes2.dex */
public class C1793c2 extends AbstractC1814f2 {

    /* renamed from: b */
    private Context f1683b;

    public C1793c2(Context context, Uri uri) {
        super(uri);
        this.f1683b = context;
    }

    @Override // io.dcloud.p038p.AbstractC1814f2
    /* renamed from: a */
    public Bitmap mo1807a(BitmapFactory.Options options) throws IOException {
        Uri uriM1996a = m1996a();
        if (uriM1996a == null) {
            return null;
        }
        String path = uriM1996a.getPath();
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        try {
            InputStream inputStreamOpen = this.f1683b.getAssets().open(path.substring(1));
            return options.inJustDecodeBounds ? BitmapFactory.decodeStream(inputStreamOpen, null, options) : AbstractC1777a0.m1668a(inputStreamOpen, options);
        } catch (IOException unused) {
            return null;
        }
    }
}
