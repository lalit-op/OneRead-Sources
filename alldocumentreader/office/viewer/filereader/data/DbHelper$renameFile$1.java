package alldocumentreader.office.viewer.filereader.data;

import d0.k;
import e0.g;
import eh.d;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.DbHelper$renameFile$1", f = "DbHelper.kt", l = {}, m = "invokeSuspend")
public final class DbHelper$renameFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ g $fileModel;
    int label;
    final /* synthetic */ DbHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbHelper$renameFile$1(DbHelper dbHelper, g gVar, kotlin.coroutines.c<? super DbHelper$renameFile$1> cVar) {
        super(2, cVar);
        this.this$0 = dbHelper;
        this.$fileModel = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DbHelper$renameFile$1(this.this$0, this.$fileModel, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DbHelper$renameFile$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("MmEPbFF0NyAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdxdwp0GSA7b0JvP3Q6bmU=", "igQcqXJZ"));
        }
        rb.a.n0(obj);
        try {
            ((k) this.this$0.f368b.getValue()).c(this.$fileModel);
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("E28bcxVmbQ==", "idaLv4eR"), th2);
        }
        return d.f10775a;
    }
}
