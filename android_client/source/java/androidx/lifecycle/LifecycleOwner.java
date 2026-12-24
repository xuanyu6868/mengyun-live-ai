package androidx.lifecycle;

import com.taobao.weex.p023ui.component.list.template.VirtualComponentLifecycle;
import kotlin.Metadata;

/* compiled from: LifecycleOwner.kt */
@Metadata(m3275d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m3276d2 = {"Landroidx/lifecycle/LifecycleOwner;", "", VirtualComponentLifecycle.LIFECYCLE, "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "lifecycle-common"}, m3277k = 1, m3278mv = {1, 8, 0}, m3280xi = 48)
/* loaded from: classes.dex */
public interface LifecycleOwner {
    Lifecycle getLifecycle();
}
