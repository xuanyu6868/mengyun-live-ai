package kotlinx.coroutines.channels;

import androidx.core.location.LocationRequestCompat;
import io.dcloud.common.constant.AbsoluteConst;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractTimeSource;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.EventLoop_commonKt;
import kotlinx.coroutines.GlobalScope;

/* compiled from: TickerChannels.kt */
@Metadata(m3275d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@¢\u0006\u0002\u0010\u0007\u001a,\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@¢\u0006\u0002\u0010\u0007\u001a4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u000f"}, m3276d2 = {"fixedDelayTicker", "", "delayMillis", "", "initialDelayMillis", AbsoluteConst.XML_CHANNEL, "Lkotlinx/coroutines/channels/SendChannel;", "(JJLkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fixedPeriodTicker", "ticker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "context", "Lkotlin/coroutines/CoroutineContext;", "mode", "Lkotlinx/coroutines/channels/TickerMode;", "kotlinx-coroutines-core"}, m3277k = 2, m3278mv = {1, 9, 0}, m3280xi = 48)
/* loaded from: classes2.dex */
public final class TickerChannelsKt {

    /* compiled from: TickerChannels.kt */
    @Metadata(m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
    @DebugMetadata(m3296c = "kotlinx.coroutines.channels.TickerChannelsKt", m3297f = "TickerChannels.kt", m3298i = {0, 0, 1, 1, 2, 2}, m3299l = {102, LocationRequestCompat.QUALITY_LOW_POWER, 105}, m3300m = "fixedDelayTicker", m3301n = {AbsoluteConst.XML_CHANNEL, "delayMillis", AbsoluteConst.XML_CHANNEL, "delayMillis", AbsoluteConst.XML_CHANNEL, "delayMillis"}, m3302s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
    /* renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1 */
    static final class C24831 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C24831(Continuation<? super C24831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedDelayTicker(0L, 0L, null, this);
        }
    }

    /* compiled from: TickerChannels.kt */
    @Metadata(m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
    @DebugMetadata(m3296c = "kotlinx.coroutines.channels.TickerChannelsKt", m3297f = "TickerChannels.kt", m3298i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, m3299l = {80, 84, 90, 92}, m3300m = "fixedPeriodTicker", m3301n = {AbsoluteConst.XML_CHANNEL, "delayMillis", "deadline", AbsoluteConst.XML_CHANNEL, "deadline", "delayNs", AbsoluteConst.XML_CHANNEL, "deadline", "delayNs", AbsoluteConst.XML_CHANNEL, "deadline", "delayNs"}, m3302s = {"L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1", "L$0", "J$0", "J$1"})
    /* renamed from: kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1 */
    static final class C24841 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C24841(Continuation<? super C24841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TickerChannelsKt.fixedPeriodTicker(0L, 0L, null, this);
        }
    }

    public static /* synthetic */ ReceiveChannel ticker$default(long j, long j2, CoroutineContext coroutineContext, TickerMode tickerMode, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        if ((i & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 8) != 0) {
            tickerMode = TickerMode.FIXED_PERIOD;
        }
        return ticker(j, j2, coroutineContext, tickerMode);
    }

    public static final ReceiveChannel<Unit> ticker(long j, long j2, CoroutineContext coroutineContext, TickerMode tickerMode) {
        if (j < 0) {
            throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
        }
        return ProduceKt.produce(GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(coroutineContext), 0, new C24853(tickerMode, j, j2, null));
    }

    /* compiled from: TickerChannels.kt */
    @Metadata(m3275d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\u008a@"}, m3276d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;"}, m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
    @DebugMetadata(m3296c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", m3297f = "TickerChannels.kt", m3298i = {}, m3299l = {68, 69}, m3300m = "invokeSuspend", m3301n = {}, m3302s = {})
    /* renamed from: kotlinx.coroutines.channels.TickerChannelsKt$ticker$3 */
    static final class C24853 extends SuspendLambda implements Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMillis;
        final /* synthetic */ long $initialDelayMillis;
        final /* synthetic */ TickerMode $mode;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: TickerChannels.kt */
        @Metadata(m3277k = 3, m3278mv = {1, 9, 0}, m3280xi = 48)
        /* renamed from: kotlinx.coroutines.channels.TickerChannelsKt$ticker$3$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TickerMode.values().length];
                try {
                    iArr[TickerMode.FIXED_PERIOD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TickerMode.FIXED_DELAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C24853(TickerMode tickerMode, long j, long j2, Continuation<? super C24853> continuation) {
            super(2, continuation);
            this.$mode = tickerMode;
            this.$delayMillis = j;
            this.$initialDelayMillis = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24853 c24853 = new C24853(this.$mode, this.$delayMillis, this.$initialDelayMillis, continuation);
            c24853.L$0 = obj;
            return c24853;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Unit> producerScope, Continuation<? super Unit> continuation) {
            return ((C24853) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (kotlinx.coroutines.channels.TickerChannelsKt.fixedDelayTicker(r10.$delayMillis, r10.$initialDelayMillis, r11.getChannel(), r10) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        
            if (kotlinx.coroutines.channels.TickerChannelsKt.fixedPeriodTicker(r10.$delayMillis, r10.$initialDelayMillis, r11.getChannel(), r10) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = (ProducerScope) this.L$0;
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.$mode.ordinal()];
                if (i2 == 1) {
                    this.label = 1;
                } else if (i2 == 2) {
                    this.label = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f5, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r4, r1) == r2) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010e, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r4, r1) != r2) goto L18;
     */
    /* JADX WARN: Path cross not found for [B:40:0x00d9, B:46:0x00fc], limit reached: 46 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f5 -> B:18:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x010e -> B:18:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fixedPeriodTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        C24841 c24841;
        SendChannel sendChannel2;
        long j3;
        long j4;
        long jDelayToNanos;
        long j5;
        long j6;
        SendChannel sendChannel3;
        long jCoerceAtLeast;
        Unit unit;
        if (continuation instanceof C24841) {
            c24841 = (C24841) continuation;
            if ((c24841.label & Integer.MIN_VALUE) != 0) {
                c24841.label -= Integer.MIN_VALUE;
            } else {
                c24841 = new C24841(continuation);
            }
        }
        Object obj = c24841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c24841.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.timeSource;
            long jNanoTime = (abstractTimeSource != null ? abstractTimeSource.nanoTime() : System.nanoTime()) + EventLoop_commonKt.delayToNanos(j2);
            sendChannel2 = sendChannel;
            c24841.L$0 = sendChannel2;
            j3 = j;
            c24841.J$0 = j3;
            c24841.J$1 = jNanoTime;
            c24841.label = 1;
            if (DelayKt.delay(j2, c24841) != coroutine_suspended) {
                j4 = jNanoTime;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j4 = c24841.J$1;
            long j7 = c24841.J$0;
            SendChannel sendChannel4 = (SendChannel) c24841.L$0;
            ResultKt.throwOnFailure(obj);
            sendChannel2 = sendChannel4;
            j3 = j7;
        } else {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = c24841.J$1;
                j5 = c24841.J$0;
                sendChannel3 = (SendChannel) c24841.L$0;
                ResultKt.throwOnFailure(obj);
                long j8 = j5;
                jDelayToNanos = j6;
                j4 = j8;
                sendChannel2 = sendChannel3;
                long j9 = j4 + jDelayToNanos;
                unit = Unit.INSTANCE;
                c24841.L$0 = sendChannel2;
                c24841.J$0 = j9;
                c24841.J$1 = jDelayToNanos;
                c24841.label = 2;
                if (sendChannel2.send(unit, c24841) != coroutine_suspended) {
                    long j10 = jDelayToNanos;
                    j5 = j9;
                    j6 = j10;
                    sendChannel3 = sendChannel2;
                    AbstractTimeSource abstractTimeSource2 = AbstractTimeSourceKt.timeSource;
                    long jNanoTime2 = abstractTimeSource2 == null ? abstractTimeSource2.nanoTime() : System.nanoTime();
                    jCoerceAtLeast = RangesKt.coerceAtLeast(j5 - jNanoTime2, 0L);
                    if (jCoerceAtLeast != 0 && j6 != 0) {
                        long j11 = j6 - ((jNanoTime2 - j5) % j6);
                        j5 = jNanoTime2 + j11;
                        long jDelayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(j11);
                        c24841.L$0 = sendChannel3;
                        c24841.J$0 = j5;
                        c24841.J$1 = j6;
                        c24841.label = 3;
                    } else {
                        long jDelayNanosToMillis2 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
                        c24841.L$0 = sendChannel3;
                        c24841.J$0 = j5;
                        c24841.J$1 = j6;
                        c24841.label = 4;
                    }
                    long j92 = j4 + jDelayToNanos;
                    unit = Unit.INSTANCE;
                    c24841.L$0 = sendChannel2;
                    c24841.J$0 = j92;
                    c24841.J$1 = jDelayToNanos;
                    c24841.label = 2;
                    if (sendChannel2.send(unit, c24841) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            j6 = c24841.J$1;
            j5 = c24841.J$0;
            sendChannel3 = (SendChannel) c24841.L$0;
            ResultKt.throwOnFailure(obj);
            AbstractTimeSource abstractTimeSource22 = AbstractTimeSourceKt.timeSource;
            if (abstractTimeSource22 == null) {
            }
            jCoerceAtLeast = RangesKt.coerceAtLeast(j5 - jNanoTime2, 0L);
            if (jCoerceAtLeast != 0) {
            }
            long jDelayNanosToMillis22 = EventLoop_commonKt.delayNanosToMillis(jCoerceAtLeast);
            c24841.L$0 = sendChannel3;
            c24841.J$0 = j5;
            c24841.J$1 = j6;
            c24841.label = 4;
        }
        jDelayToNanos = EventLoop_commonKt.delayToNanos(j3);
        long j922 = j4 + jDelayToNanos;
        unit = Unit.INSTANCE;
        c24841.L$0 = sendChannel2;
        c24841.J$0 = j922;
        c24841.J$1 = jDelayToNanos;
        c24841.label = 2;
        if (sendChannel2.send(unit, c24841) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r6, r0) != r1) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007e -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object fixedDelayTicker(long j, long j2, SendChannel<? super Unit> sendChannel, Continuation<? super Unit> continuation) {
        C24831 c24831;
        SendChannel<? super Unit> sendChannel2;
        if (continuation instanceof C24831) {
            c24831 = (C24831) continuation;
            if ((c24831.label & Integer.MIN_VALUE) != 0) {
                c24831.label -= Integer.MIN_VALUE;
            } else {
                c24831 = new C24831(continuation);
            }
        }
        Object obj = c24831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c24831.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c24831.L$0 = sendChannel;
            c24831.J$0 = j;
            c24831.label = 1;
            if (DelayKt.delay(j2, c24831) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j = c24831.J$0;
            sendChannel = (SendChannel) c24831.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            j = c24831.J$0;
            sendChannel2 = (SendChannel) c24831.L$0;
            ResultKt.throwOnFailure(obj);
            c24831.L$0 = sendChannel2;
            c24831.J$0 = j;
            c24831.label = 3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c24831.J$0;
            sendChannel2 = (SendChannel) c24831.L$0;
            ResultKt.throwOnFailure(obj);
            sendChannel = sendChannel2;
        }
        Unit unit = Unit.INSTANCE;
        c24831.L$0 = sendChannel;
        c24831.J$0 = j;
        c24831.label = 2;
        if (sendChannel.send(unit, c24831) != coroutine_suspended) {
            sendChannel2 = sendChannel;
            c24831.L$0 = sendChannel2;
            c24831.J$0 = j;
            c24831.label = 3;
        }
        return coroutine_suspended;
    }
}
