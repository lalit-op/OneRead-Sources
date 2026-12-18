package androidx.appcompat.app.b;

import e0.e;
import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$addOrUpdateRecentFile$1", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
public final class DBDataRepo$addOrUpdateRecentFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ Ref$ObjectRef<e> $recentFileModel;
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$addOrUpdateRecentFile$1(DBDataRepo dBDataRepo, Ref$ObjectRef<e> ref$ObjectRef, kotlin.coroutines.c<? super DBDataRepo$addOrUpdateRecentFile$1> cVar) {
        super(2, cVar);
        this.this$0 = dBDataRepo;
        this.$recentFileModel = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$addOrUpdateRecentFile$1(this.this$0, this.$recentFileModel, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DBDataRepo$addOrUpdateRecentFile$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        try {
            this.$recentFileModel.element.f10481a = this.this$0.f1657b.c(this.$recentFileModel.element);
        } catch (Throwable th2) {
            b.P("ffmrarf", th2);
        }
        return d.f10775a;
    }
}
