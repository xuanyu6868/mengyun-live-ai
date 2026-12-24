package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BufferedChannel.kt */
@Metadata(m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
@DebugMetadata(m3296c = "kotlinx.coroutines.channels.BufferedChannel", m3297f = "BufferedChannel.kt", m3298i = {}, m3299l = {762}, m3300m = "receiveCatching-JP2dKIU$suspendImpl", m3301n = {}, m3302s = {})
/* loaded from: classes2.dex */
final class BufferedChannel$receiveCatching$1<E> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatching$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatching$1> continuation) {
        super(continuation);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM5306receiveCatchingJP2dKIU$suspendImpl = BufferedChannel.m5306receiveCatchingJP2dKIU$suspendImpl(this.this$0, this);
        return objM5306receiveCatchingJP2dKIU$suspendImpl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM5306receiveCatchingJP2dKIU$suspendImpl : ChannelResult.m5315boximpl(objM5306receiveCatchingJP2dKIU$suspendImpl);
    }
}
