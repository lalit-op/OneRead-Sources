package alldocumentreader.office.viewer.filereader.data;

import d0.k;
import e0.g;
import eh.d;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.DbHelper$saveOrUpdateFilePageCount$2", f = "DbHelper.kt", l = {}, m = "invokeSuspend")
final class DbHelper$saveOrUpdateFilePageCount$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ Ref$ObjectRef<g> $savePageFileModel;
    int label;
    final /* synthetic */ DbHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbHelper$saveOrUpdateFilePageCount$2(DbHelper dbHelper, Ref$ObjectRef<g> ref$ObjectRef, kotlin.coroutines.c<? super DbHelper$saveOrUpdateFilePageCount$2> cVar) {
        super(2, cVar);
        this.this$0 = dbHelper;
        this.$savePageFileModel = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DbHelper$saveOrUpdateFilePageCount$2(this.this$0, this.$savePageFileModel, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((DbHelper$saveOrUpdateFilePageCount$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggYmkqdgBrUSdSdwd0DSA5byJvDXQ6bmU=", "EDo4uSel"));
        }
        rb.a.n0(obj);
        try {
            this.$savePageFileModel.element.f10506a = ((k) this.this$0.f368b.getValue()).d(this.$savePageFileModel.element);
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("E28bcxVmbQ==", "ec5hnFUP"), th2);
        }
        return d.f10775a;
    }
}
