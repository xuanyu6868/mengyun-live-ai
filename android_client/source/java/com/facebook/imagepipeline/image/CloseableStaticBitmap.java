package com.facebook.imagepipeline.image;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;

/* loaded from: classes.dex */
public interface CloseableStaticBitmap extends CloseableBitmap {
    CloseableReference<Bitmap> cloneUnderlyingBitmapReference();

    CloseableReference<Bitmap> convertToBitmapReference();

    int getExifOrientation();

    int getRotationAngle();

    /* renamed from: com.facebook.imagepipeline.image.CloseableStaticBitmap$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* renamed from: of */
        public static CloseableStaticBitmap m646of(Bitmap bitmap, ResourceReleaser<Bitmap> resourceReleaser, QualityInfo qualityInfo, int i) {
            return m647of(bitmap, resourceReleaser, qualityInfo, i, 0);
        }

        /* renamed from: of */
        public static CloseableStaticBitmap m648of(CloseableReference<Bitmap> closeableReference, QualityInfo qualityInfo, int i) {
            return m649of(closeableReference, qualityInfo, i, 0);
        }

        /* renamed from: of */
        public static CloseableStaticBitmap m647of(Bitmap bitmap, ResourceReleaser<Bitmap> resourceReleaser, QualityInfo qualityInfo, int i, int i2) {
            if (BaseCloseableStaticBitmap.shouldUseSimpleCloseableStaticBitmap()) {
                return new BaseCloseableStaticBitmap(bitmap, resourceReleaser, qualityInfo, i, i2);
            }
            return new DefaultCloseableStaticBitmap(bitmap, resourceReleaser, qualityInfo, i, i2);
        }

        /* renamed from: of */
        public static CloseableStaticBitmap m649of(CloseableReference<Bitmap> closeableReference, QualityInfo qualityInfo, int i, int i2) {
            if (BaseCloseableStaticBitmap.shouldUseSimpleCloseableStaticBitmap()) {
                return new BaseCloseableStaticBitmap(closeableReference, qualityInfo, i, i2);
            }
            return new DefaultCloseableStaticBitmap(closeableReference, qualityInfo, i, i2);
        }
    }
}
