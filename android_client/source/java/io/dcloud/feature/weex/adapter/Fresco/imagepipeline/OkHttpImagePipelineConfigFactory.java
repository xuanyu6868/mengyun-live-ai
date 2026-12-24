package io.dcloud.feature.weex.adapter.Fresco.imagepipeline;

import android.content.Context;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import p024dc.squareup.okhttp3.OkHttpClient;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes2.dex */
public class OkHttpImagePipelineConfigFactory {
    public static ImagePipelineConfig.Builder newBuilder(Context context, OkHttpClient okHttpClient) {
        return ImagePipelineConfig.newBuilder(context).setNetworkFetcher(new OkHttpNetworkFetcher(okHttpClient));
    }
}
