package androidx.appcompat.app.b;

import e0.g;
import eh.d;
import fd.b;
import gh.c;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$removeSavePageFile$1", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
public final class DBDataRepo$removeSavePageFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ ArrayList<g> $needDeleteFileList;
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$removeSavePageFile$1(DBDataRepo dBDataRepo, ArrayList<g> arrayList, kotlin.coroutines.c<? super DBDataRepo$removeSavePageFile$1> cVar) {
        super(2, cVar);
        this.this$0 = dBDataRepo;
        this.$needDeleteFileList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$removeSavePageFile$1(this.this$0, this.$needDeleteFileList, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DBDataRepo$removeSavePageFile$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        try {
            this.this$0.f1660f.b(this.$needDeleteFileList);
        } catch (Throwable th2) {
            b.P("rspf", th2);
        }
        return d.f10775a;
    }
}
