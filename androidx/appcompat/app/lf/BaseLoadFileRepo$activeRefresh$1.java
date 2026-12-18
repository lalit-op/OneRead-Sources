package androidx.appcompat.app.lf;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import eh.d;
import gh.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$activeRefresh$1", f = "BaseLoadFileRepo.kt", l = {ShapeTypes.CLOUD, ShapeTypes.RIBBON}, m = "invokeSuspend")
public final class BaseLoadFileRepo$activeRefresh$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ m0.d $listener;
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$activeRefresh$1(n0 n0Var, BaseLoadFileRepo baseLoadFileRepo, m0.d dVar, kotlin.coroutines.c<? super BaseLoadFileRepo$activeRefresh$1> cVar) {
        super(2, cVar);
        this.$tempJob = n0Var;
        this.this$0 = baseLoadFileRepo;
        this.$listener = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$activeRefresh$1(this.$tempJob, this.this$0, this.$listener, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$activeRefresh$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rb.a.n0(obj);
            }
            return d.f10775a;
        }
        rb.a.n0(obj);
        n0 n0Var = this.$tempJob;
        if (n0Var != null) {
            n0Var.N(null);
        }
        BaseLoadFileRepo baseLoadFileRepo = this.this$0;
        m0.d dVar = this.$listener;
        this.label = 1;
        if (BaseLoadFileRepo.e(dVar, baseLoadFileRepo, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        BaseLoadFileRepo baseLoadFileRepo2 = this.this$0;
        this.label = 2;
        if (BaseLoadFileRepo.g(baseLoadFileRepo2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return d.f10775a;
    }
}
