package com.facebook.imagepipeline.core;

import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.cache.disk.FileCache;
import kotlin.Metadata;

/* compiled from: FileCacheFactory.kt */
@Metadata(m3275d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3276d2 = {"Lcom/facebook/imagepipeline/core/FileCacheFactory;", "", "get", "Lcom/facebook/cache/disk/FileCache;", "diskCacheConfig", "Lcom/facebook/cache/disk/DiskCacheConfig;", "imagepipeline_release"}, m3277k = 1, m3278mv = {2, 0, 0}, m3280xi = 48)
/* loaded from: classes.dex */
public interface FileCacheFactory {
    FileCache get(DiskCacheConfig diskCacheConfig);
}
