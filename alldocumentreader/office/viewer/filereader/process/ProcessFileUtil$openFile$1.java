package alldocumentreader.office.viewer.filereader.process;

import androidx.appcompat.app.b.DBDataRepo;
import eh.d;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$openFile$1", f = "ProcessFileUtil.kt", l = {}, m = "invokeSuspend")
public final class ProcessFileUtil$openFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ f8.a $activity;
    final /* synthetic */ e0.d $fileModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessFileUtil$openFile$1(e0.d dVar, f8.a aVar, kotlin.coroutines.c<? super ProcessFileUtil$openFile$1> cVar) {
        super(2, cVar);
        this.$fileModel = dVar;
        this.$activity = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ProcessFileUtil$openFile$1(this.$fileModel, this.$activity, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((ProcessFileUtil$openFile$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggUmk2dihrCCdSdwd0DSA5byJvDXQ6bmU=", "uXGmaopS"));
        }
        rb.a.n0(obj);
        e0.d dVar = this.$fileModel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        dVar.f10473c = jCurrentTimeMillis;
        DBDataRepo.f1654l.a(this.$activity).b(this.$fileModel);
        return d.f10775a;
    }
}
