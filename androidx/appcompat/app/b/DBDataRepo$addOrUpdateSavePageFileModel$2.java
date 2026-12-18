package androidx.appcompat.app.b;

import e0.g;
import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$addOrUpdateSavePageFileModel$2", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
final class DBDataRepo$addOrUpdateSavePageFileModel$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ Ref$ObjectRef<g> $savePageFileModel;
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$addOrUpdateSavePageFileModel$2(DBDataRepo dBDataRepo, Ref$ObjectRef<g> ref$ObjectRef, kotlin.coroutines.c<? super DBDataRepo$addOrUpdateSavePageFileModel$2> cVar) {
        super(2, cVar);
        this.this$0 = dBDataRepo;
        this.$savePageFileModel = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$addOrUpdateSavePageFileModel$2(this.this$0, this.$savePageFileModel, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DBDataRepo$addOrUpdateSavePageFileModel$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        try {
            this.$savePageFileModel.element.f10506a = this.this$0.f1660f.d(this.$savePageFileModel.element);
        } catch (Throwable th2) {
            b.P("aouspfm", th2);
        }
        return d.f10775a;
    }
}
