package alldocumentreader.office.viewer.filereader.data;

import d0.k;
import e0.g;
import eh.d;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.DbHelper$updatePageFileModelClick$1$1", f = "DbHelper.kt", l = {}, m = "invokeSuspend")
public final class DbHelper$updatePageFileModelClick$1$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ g $savePageFileModel;
    int label;
    final /* synthetic */ DbHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbHelper$updatePageFileModelClick$1$1(DbHelper dbHelper, g gVar, kotlin.coroutines.c<? super DbHelper$updatePageFileModelClick$1$1> cVar) {
        super(2, cVar);
        this.this$0 = dbHelper;
        this.$savePageFileModel = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DbHelper$updatePageFileModelClick$1$1(this.this$0, this.$savePageFileModel, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DbHelper$updatePageFileModelClick$1$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgV2k4djtrPSdEdyR0DCAub0JvOHQ9bmU=", "UpcIpVTX"));
        }
        rb.a.n0(obj);
        try {
            ((k) this.this$0.f368b.getValue()).c(this.$savePageFileModel);
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("CW8YcwlmbQ==", "qohmylof"), th2);
        }
        return d.f10775a;
    }
}
