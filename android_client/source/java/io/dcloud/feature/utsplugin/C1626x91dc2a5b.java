package io.dcloud.feature.utsplugin;

import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(m3275d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, m3276d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"}, m3277k = 1, m3278mv = {2, 2, 0}, m3280xi = 48)
/* renamed from: io.dcloud.feature.utsplugin.ProxyModule$invokeSync$3$invokeSuspend$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes2.dex */
public final class C1626x91dc2a5b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ Ref.ObjectRef $errRet$inlined;
    final /* synthetic */ Ref.ObjectRef $executeRet$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1626x91dc2a5b(CoroutineExceptionHandler.Companion companion, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        super(companion);
        this.$executeRet$inlined = objectRef;
        this.$errRet$inlined = objectRef2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        this.$executeRet$inlined.element = null;
        if (exception.getCause() != null) {
            ((ReturnResult) this.$errRet$inlined.element).updateError("uts method error::" + exception.getCause());
            return;
        }
        ((ReturnResult) this.$errRet$inlined.element).updateError("uts method error::" + exception);
    }
}
