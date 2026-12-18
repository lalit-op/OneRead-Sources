package androidx.appcompat.app.lf;

import eh.d;
import gh.c;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$loadFileFinished$2", f = "BaseLoadFileRepo.kt", l = {}, m = "invokeSuspend")
public final class BaseLoadFileRepo$loadFileFinished$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$loadFileFinished$2(BaseLoadFileRepo baseLoadFileRepo, kotlin.coroutines.c<? super BaseLoadFileRepo$loadFileFinished$2> cVar) {
        super(2, cVar);
        this.this$0 = baseLoadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$loadFileFinished$2(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$loadFileFinished$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        rb.a.n0(obj);
        Iterator<m0.d> it = this.this$0.f1702g.iterator();
        while (it.hasNext()) {
            it.next().H();
        }
        return d.f10775a;
    }
}
