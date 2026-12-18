package androidx.appcompat.app.lf;

import eh.d;
import gh.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$resumeActivity$1", f = "BaseLoadFileRepo.kt", l = {85, 87, 88}, m = "invokeSuspend")
public final class BaseLoadFileRepo$resumeActivity$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$resumeActivity$1(n0 n0Var, BaseLoadFileRepo baseLoadFileRepo, kotlin.coroutines.c<? super BaseLoadFileRepo$resumeActivity$1> cVar) {
        super(2, cVar);
        this.$tempJob = n0Var;
        this.this$0 = baseLoadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$resumeActivity$1(this.$tempJob, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$resumeActivity$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BaseLoadFileRepo baseLoadFileRepo;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else if (i10 == 2) {
                rb.a.n0(obj);
                baseLoadFileRepo = this.this$0;
                this.label = 3;
                if (BaseLoadFileRepo.g(baseLoadFileRepo, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rb.a.n0(obj);
            }
            return d.f10775a;
        }
        rb.a.n0(obj);
        n0 n0Var = this.$tempJob;
        if (n0Var != null) {
            this.label = 1;
            if (n0Var.m(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        if (!this.this$0.l()) {
            BaseLoadFileRepo baseLoadFileRepo2 = this.this$0;
            this.label = 2;
            if (BaseLoadFileRepo.e(null, baseLoadFileRepo2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            baseLoadFileRepo = this.this$0;
            this.label = 3;
            if (BaseLoadFileRepo.g(baseLoadFileRepo, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return d.f10775a;
    }
}
