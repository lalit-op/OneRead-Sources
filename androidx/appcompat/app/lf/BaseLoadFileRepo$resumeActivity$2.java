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
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$resumeActivity$2", f = "BaseLoadFileRepo.kt", l = {96, ShapeTypes.BENT_CONNECTOR_2, ShapeTypes.BENT_CONNECTOR_4, 100, 101, 103}, m = "invokeSuspend")
public final class BaseLoadFileRepo$resumeActivity$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$resumeActivity$2(BaseLoadFileRepo baseLoadFileRepo, n0 n0Var, kotlin.coroutines.c<? super BaseLoadFileRepo$resumeActivity$2> cVar) {
        super(2, cVar);
        this.this$0 = baseLoadFileRepo;
        this.$tempJob = n0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$resumeActivity$2(this.this$0, this.$tempJob, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$resumeActivity$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        n0 n0Var;
        Object objW;
        BaseLoadFileRepo baseLoadFileRepo;
        BaseLoadFileRepo baseLoadFileRepo2;
        BaseLoadFileRepo baseLoadFileRepo3;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (this.label) {
            case 0:
                rb.a.n0(obj);
                z0 z0Var = this.this$0.f1699c;
                if (z0Var != null) {
                    z0Var.N(null);
                }
                BaseLoadFileRepo.h(this.this$0);
                if (this.this$0.f1701f.get()) {
                    BaseLoadFileRepo baseLoadFileRepo4 = this.this$0;
                    this.label = 1;
                    if (BaseLoadFileRepo.f(null, baseLoadFileRepo4, this) == obj2) {
                        return obj2;
                    }
                }
                n0Var = this.$tempJob;
                if (n0Var != null) {
                    this.label = 2;
                    if (n0Var.m(this) == obj2) {
                        return obj2;
                    }
                }
                if (!this.this$0.f1701f.get()) {
                    BaseLoadFileRepo baseLoadFileRepo5 = this.this$0;
                    this.label = 3;
                    baseLoadFileRepo5.getClass();
                    objW = b.W(a0.f13540b, new BaseLoadFileRepo$backLoadCacheData$2(null, baseLoadFileRepo5, null), this);
                    if (objW != obj2) {
                        objW = d.f10775a;
                    }
                    if (objW == obj2) {
                        return obj2;
                    }
                    baseLoadFileRepo = this.this$0;
                    this.label = 4;
                    if (BaseLoadFileRepo.f(null, baseLoadFileRepo, this) == obj2) {
                        return obj2;
                    }
                    baseLoadFileRepo2 = this.this$0;
                    this.label = 5;
                    if (baseLoadFileRepo2.j(null, this) == obj2) {
                        return obj2;
                    }
                }
                baseLoadFileRepo3 = this.this$0;
                this.label = 6;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
                return d.f10775a;
            case 1:
                rb.a.n0(obj);
                n0Var = this.$tempJob;
                if (n0Var != null) {
                    this.label = 2;
                    if (n0Var.m(this) == obj2) {
                        return obj2;
                    }
                }
                if (!this.this$0.f1701f.get()) {
                    BaseLoadFileRepo baseLoadFileRepo6 = this.this$0;
                    this.label = 3;
                    baseLoadFileRepo6.getClass();
                    objW = b.W(a0.f13540b, new BaseLoadFileRepo$backLoadCacheData$2(null, baseLoadFileRepo6, null), this);
                    if (objW != obj2) {
                        objW = d.f10775a;
                    }
                    if (objW == obj2) {
                        return obj2;
                    }
                    baseLoadFileRepo = this.this$0;
                    this.label = 4;
                    if (BaseLoadFileRepo.f(null, baseLoadFileRepo, this) == obj2) {
                        return obj2;
                    }
                    baseLoadFileRepo2 = this.this$0;
                    this.label = 5;
                    if (baseLoadFileRepo2.j(null, this) == obj2) {
                        return obj2;
                    }
                }
                baseLoadFileRepo3 = this.this$0;
                this.label = 6;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
                return d.f10775a;
            case 2:
                rb.a.n0(obj);
                if (!this.this$0.f1701f.get()) {
                    BaseLoadFileRepo baseLoadFileRepo7 = this.this$0;
                    this.label = 3;
                    baseLoadFileRepo7.getClass();
                    objW = b.W(a0.f13540b, new BaseLoadFileRepo$backLoadCacheData$2(null, baseLoadFileRepo7, null), this);
                    if (objW != obj2) {
                        objW = d.f10775a;
                    }
                    if (objW == obj2) {
                        return obj2;
                    }
                    baseLoadFileRepo = this.this$0;
                    this.label = 4;
                    if (BaseLoadFileRepo.f(null, baseLoadFileRepo, this) == obj2) {
                        return obj2;
                    }
                    baseLoadFileRepo2 = this.this$0;
                    this.label = 5;
                    if (baseLoadFileRepo2.j(null, this) == obj2) {
                        return obj2;
                    }
                }
                baseLoadFileRepo3 = this.this$0;
                this.label = 6;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
                return d.f10775a;
            case 3:
                rb.a.n0(obj);
                baseLoadFileRepo = this.this$0;
                this.label = 4;
                if (BaseLoadFileRepo.f(null, baseLoadFileRepo, this) == obj2) {
                    return obj2;
                }
                baseLoadFileRepo2 = this.this$0;
                this.label = 5;
                if (baseLoadFileRepo2.j(null, this) == obj2) {
                    return obj2;
                }
                baseLoadFileRepo3 = this.this$0;
                this.label = 6;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
                return d.f10775a;
            case 4:
                rb.a.n0(obj);
                baseLoadFileRepo2 = this.this$0;
                this.label = 5;
                if (baseLoadFileRepo2.j(null, this) == obj2) {
                    return obj2;
                }
                baseLoadFileRepo3 = this.this$0;
                this.label = 6;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
                return d.f10775a;
            case 5:
                rb.a.n0(obj);
                baseLoadFileRepo3 = this.this$0;
                this.label = 6;
                if (baseLoadFileRepo3.k(this) == obj2) {
                    return obj2;
                }
                return d.f10775a;
            case 6:
                rb.a.n0(obj);
                return d.f10775a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
