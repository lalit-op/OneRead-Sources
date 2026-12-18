package androidx.appcompat.app.lf;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$backLoadMediaStore$2", f = "BaseLoadFileRepo.kt", l = {ShapeTypes.ACTION_BUTTON_HOME, ShapeTypes.ACTION_BUTTON_HELP}, m = "invokeSuspend")
final class BaseLoadFileRepo$backLoadMediaStore$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ m0.d $listener;
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$backLoadMediaStore$2(m0.d dVar, BaseLoadFileRepo baseLoadFileRepo, kotlin.coroutines.c<? super BaseLoadFileRepo$backLoadMediaStore$2> cVar) {
        super(2, cVar);
        this.$listener = dVar;
        this.this$0 = baseLoadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$backLoadMediaStore$2(this.$listener, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$backLoadMediaStore$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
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
            m0.d dVar = this.$listener;
            if (dVar != null && !this.this$0.f1702g.contains(dVar)) {
                this.this$0.f1702g.add(this.$listener);
            }
            BaseLoadFileRepo baseLoadFileRepo = this.this$0;
            this.label = 1;
            obj = baseLoadFileRepo.q(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (((Boolean) obj).booleanValue()) {
                BaseLoadFileRepo baseLoadFileRepo2 = this.this$0;
                this.label = 2;
                if (baseLoadFileRepo2.m(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } catch (Throwable th2) {
            b.P("lfrblms", th2);
        }
        return d.f10775a;
    }
}
