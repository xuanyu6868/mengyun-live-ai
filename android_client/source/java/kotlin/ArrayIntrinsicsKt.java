package kotlin;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ArrayIntrinsics.kt */
@Metadata(m3275d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m3276d2 = {"emptyArray", "", "T", "()[Ljava/lang/Object;", "kotlin-stdlib"}, m3277k = 2, m3278mv = {2, 2, 0}, m3280xi = 48)
/* loaded from: classes2.dex */
public final class ArrayIntrinsicsKt {
    public static final /* synthetic */ <T> T[] emptyArray() {
        Intrinsics.reifiedOperationMarker(0, "T?");
        return (T[]) new Object[0];
    }
}
