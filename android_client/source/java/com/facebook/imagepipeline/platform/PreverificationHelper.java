package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import com.alibaba.android.bindingx.core.internal.BindingXConstants;
import kotlin.Metadata;

/* compiled from: PreverificationHelper.kt */
@Metadata(m3275d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, m3276d2 = {"Lcom/facebook/imagepipeline/platform/PreverificationHelper;", "", "<init>", "()V", "shouldUseHardwareBitmapConfig", "", BindingXConstants.KEY_CONFIG, "Landroid/graphics/Bitmap$Config;", "imagepipeline_release"}, m3277k = 1, m3278mv = {2, 0, 0}, m3280xi = 48)
/* loaded from: classes.dex */
public final class PreverificationHelper {
    public final boolean shouldUseHardwareBitmapConfig(Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }
}
