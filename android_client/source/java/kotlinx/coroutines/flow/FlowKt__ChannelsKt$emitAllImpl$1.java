package kotlinx.coroutines.flow;

import io.dcloud.common.constant.AbsoluteConst;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: Channels.kt */
@Metadata(m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
@DebugMetadata(m3296c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m3297f = "Channels.kt", m3298i = {0, 0, 0, 1, 1, 1}, m3299l = {32, 33}, m3300m = "emitAllImpl$FlowKt__ChannelsKt", m3301n = {"$this$emitAllImpl", AbsoluteConst.XML_CHANNEL, "consume", "$this$emitAllImpl", AbsoluteConst.XML_CHANNEL, "consume"}, m3302s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes2.dex */
final class FlowKt__ChannelsKt$emitAllImpl$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    FlowKt__ChannelsKt$emitAllImpl$1(Continuation<? super FlowKt__ChannelsKt$emitAllImpl$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt(null, null, false, this);
    }
}
