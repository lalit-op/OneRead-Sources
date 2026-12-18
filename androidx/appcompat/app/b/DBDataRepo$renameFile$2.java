package androidx.appcompat.app.b;

import d0.g;
import e0.e;
import eh.d;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$renameFile$2", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
public final class DBDataRepo$renameFile$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ e $fileModel;
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$renameFile$2(DBDataRepo dBDataRepo, e eVar, kotlin.coroutines.c<? super DBDataRepo$renameFile$2> cVar) {
        super(2, cVar);
        this.this$0 = dBDataRepo;
        this.$fileModel = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$renameFile$2(this.this$0, this.$fileModel, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DBDataRepo$renameFile$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        g gVar = this.this$0.f1657b;
        e fileModel = this.$fileModel;
        f.e(fileModel, "fileModel");
        gVar.c(fileModel);
        return d.f10775a;
    }
}
