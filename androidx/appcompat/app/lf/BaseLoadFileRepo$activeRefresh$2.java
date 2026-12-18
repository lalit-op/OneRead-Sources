package androidx.appcompat.app.lf;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.z0;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$activeRefresh$2", f = "BaseLoadFileRepo.kt", l = {129, ShapeTypes.DOUBLE_WAVE, ShapeTypes.PLUS, ShapeTypes.FLOW_CHART_PROCESS, ShapeTypes.FLOW_CHART_DECISION}, m = "invokeSuspend")
public final class BaseLoadFileRepo$activeRefresh$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ m0.d $listener;
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$activeRefresh$2(BaseLoadFileRepo baseLoadFileRepo, n0 n0Var, m0.d dVar, kotlin.coroutines.c<? super BaseLoadFileRepo$activeRefresh$2> cVar) {
        super(2, cVar);
        this.this$0 = baseLoadFileRepo;
        this.$tempJob = n0Var;
        this.$listener = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$activeRefresh$2(this.this$0, this.$tempJob, this.$listener, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$activeRefresh$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BaseLoadFileRepo baseLoadFileRepo;
        m0.d dVar;
        BaseLoadFileRepo baseLoadFileRepo2;
        m0.d dVar2;
        BaseLoadFileRepo baseLoadFileRepo3;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else if (i10 == 2) {
                rb.a.n0(obj);
                baseLoadFileRepo = this.this$0;
                dVar = this.$listener;
                this.label = 3;
                if (BaseLoadFileRepo.f(dVar, baseLoadFileRepo, this) == obj2) {
                    return obj2;
                }
                baseLoadFileRepo2 = this.this$0;
                dVar2 = this.$listener;
                this.label = 4;
                if (baseLoadFileRepo2.j(dVar2, this) == obj2) {
                    return obj2;
                }
                baseLoadFileRepo3 = this.this$0;
                this.label = 5;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
            } else if (i10 == 3) {
                rb.a.n0(obj);
                baseLoadFileRepo2 = this.this$0;
                dVar2 = this.$listener;
                this.label = 4;
                if (baseLoadFileRepo2.j(dVar2, this) == obj2) {
                    return obj2;
                }
                baseLoadFileRepo3 = this.this$0;
                this.label = 5;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
            } else if (i10 == 4) {
                rb.a.n0(obj);
                baseLoadFileRepo3 = this.this$0;
                this.label = 5;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rb.a.n0(obj);
            }
            return d.f10775a;
        }
        rb.a.n0(obj);
        z0 z0Var = this.this$0.f1699c;
        if (z0Var != null) {
            z0Var.N(null);
        }
        BaseLoadFileRepo.h(this.this$0);
        n0 n0Var = this.$tempJob;
        if (n0Var != null) {
            this.label = 1;
            if (n0Var.m(this) == obj2) {
                return obj2;
            }
        }
        BaseLoadFileRepo baseLoadFileRepo4 = this.this$0;
        m0.d dVar3 = this.$listener;
        this.label = 2;
        baseLoadFileRepo4.getClass();
        Object objW = b.W(a0.f13540b, new BaseLoadFileRepo$backLoadMediaStore$2(dVar3, baseLoadFileRepo4, null), this);
        if (objW != obj2) {
            objW = d.f10775a;
        }
        if (objW == obj2) {
            return obj2;
        }
        baseLoadFileRepo = this.this$0;
        dVar = this.$listener;
        this.label = 3;
        if (BaseLoadFileRepo.f(dVar, baseLoadFileRepo, this) == obj2) {
            return obj2;
        }
        baseLoadFileRepo2 = this.this$0;
        dVar2 = this.$listener;
        this.label = 4;
        if (baseLoadFileRepo2.j(dVar2, this) == obj2) {
            return obj2;
        }
        baseLoadFileRepo3 = this.this$0;
        this.label = 5;
        if (baseLoadFileRepo3.k(this) == obj2) {
            return obj2;
        }
        return d.f10775a;
    }
}
