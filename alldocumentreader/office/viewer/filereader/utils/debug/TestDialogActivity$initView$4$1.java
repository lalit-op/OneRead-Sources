package alldocumentreader.office.viewer.filereader.utils.debug;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.utils.debug.TestDialogActivity$initView$4$1", f = "TestDialogActivity.kt", l = {75}, m = "invokeSuspend")
final class TestDialogActivity$initView$4$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ TestDialogActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestDialogActivity$initView$4$1(TestDialogActivity testDialogActivity, kotlin.coroutines.c<? super TestDialogActivity$initView$4$1> cVar) {
        super(2, cVar);
        this.this$0 = testDialogActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new TestDialogActivity$initView$4$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((TestDialogActivity$initView$4$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            this.label = 1;
            if (rb.a.v(2000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgcmk+dhdrBidEdyR0DCAub0JvOHQ9bmU=", "2uDsUPxc"));
            }
            rb.a.n0(obj);
        }
        alldocumentreader.office.viewer.filereader.main.home.d dVar = this.this$0.f975f;
        if (dVar != null) {
            dVar.z0();
        }
        this.this$0.f975f = null;
        return eh.d.f10775a;
    }
}
