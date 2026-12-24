package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BufferedChannel.kt */
@Metadata(m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
@DebugMetadata(m3296c = "kotlinx.coroutines.channels.BufferedChannel", m3297f = "BufferedChannel.kt", m3298i = {0, 0, 0, 0}, m3299l = {3087}, m3300m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", m3301n = {"this", "segment", "index", "r"}, m3302s = {"L$0", "L$1", "I$0", "J$0"})
/* loaded from: classes2.dex */
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatchingOnNoWaiterSuspend$1> continuation) {
        super(continuation);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM5307receiveCatchingOnNoWaiterSuspendGKJJFZk = this.this$0.m5307receiveCatchingOnNoWaiterSuspendGKJJFZk(null, 0, 0L, this);
        return objM5307receiveCatchingOnNoWaiterSuspendGKJJFZk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM5307receiveCatchingOnNoWaiterSuspendGKJJFZk : ChannelResult.m5315boximpl(objM5307receiveCatchingOnNoWaiterSuspendGKJJFZk);
    }
}
