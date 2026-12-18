package androidx.appcompat.app.b;

import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$removeFavoriteFile$1", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
public final class DBDataRepo$removeFavoriteFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ e0.c $model;
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$removeFavoriteFile$1(DBDataRepo dBDataRepo, e0.c cVar, kotlin.coroutines.c<? super DBDataRepo$removeFavoriteFile$1> cVar2) {
        super(2, cVar2);
        this.this$0 = dBDataRepo;
        this.$model = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$removeFavoriteFile$1(this.this$0, this.$model, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DBDataRepo$removeFavoriteFile$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        try {
            this.this$0.f1656a.c(this.$model);
        } catch (Throwable th2) {
            b.P("dbrrff", th2);
        }
        return d.f10775a;
    }
}
