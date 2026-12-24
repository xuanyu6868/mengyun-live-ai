package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: Combine.kt */
@Metadata(m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
@DebugMetadata(m3296c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m3297f = "Combine.kt", m3298i = {}, m3299l = {29, 30}, m3300m = "emit", m3301n = {}, m3302s = {})
/* loaded from: classes2.dex */
final class CombineKt$combineInternal$2$1$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CombineKt.C26072.AnonymousClass1.C27121<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CombineKt$combineInternal$2$1$1$emit$1(CombineKt.C26072.AnonymousClass1.C27121<? super T> c27121, Continuation<? super CombineKt$combineInternal$2$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c27121;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
