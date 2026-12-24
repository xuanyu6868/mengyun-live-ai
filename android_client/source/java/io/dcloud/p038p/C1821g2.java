package io.dcloud.p038p;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.g2 */
/* loaded from: classes2.dex */
public class C1821g2 extends AbstractC1814f2 {
    public C1821g2(Uri uri) {
        super(uri);
    }

    @Override // io.dcloud.p038p.AbstractC1814f2
    /* renamed from: a */
    public Bitmap mo1807a(BitmapFactory.Options options) {
        Uri uriM1996a = m1996a();
        if (uriM1996a == null) {
            return null;
        }
        String path = uriM1996a.getPath();
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        File file = new File(path);
        if (file.exists()) {
            return options.inJustDecodeBounds ? BitmapFactory.decodeFile(path, options) : AbstractC1777a0.m1667a(file, options);
        }
        return null;
    }
}
