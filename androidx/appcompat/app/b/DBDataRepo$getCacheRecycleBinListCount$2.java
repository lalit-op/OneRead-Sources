package androidx.appcompat.app.b;

import eh.d;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$getCacheRecycleBinListCount$2", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
public final class DBDataRepo$getCacheRecycleBinListCount$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super Integer>, Object> {
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$getCacheRecycleBinListCount$2(DBDataRepo dBDataRepo, kotlin.coroutines.c<? super DBDataRepo$getCacheRecycleBinListCount$2> cVar) {
        super(2, cVar);
        this.this$0 = dBDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$getCacheRecycleBinListCount$2(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super Integer> cVar) {
        return ((DBDataRepo$getCacheRecycleBinListCount$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        return new Integer(this.this$0.f1661g.getCount());
    }
}
