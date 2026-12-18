package alldocumentreader.office.viewer.filereader.data.loadfile;

import android.content.Context;
import eh.d;
import fd.b;
import gh.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo$onBackLoadAllData$4", f = "LoadFileRepo.kt", l = {}, m = "invokeSuspend")
public final class LoadFileRepo$onBackLoadAllData$4 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    int label;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$onBackLoadAllData$4(LoadFileRepo loadFileRepo, kotlin.coroutines.c<? super LoadFileRepo$onBackLoadAllData$4> cVar) {
        super(2, cVar);
        this.this$0 = loadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LoadFileRepo$onBackLoadAllData$4(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((LoadFileRepo$onBackLoadAllData$4) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggYGkDdjprFidSdwd0DSA5byJvDXQ6bmU=", "GmUsiIla"));
        }
        rb.a.n0(obj);
        Context context = this.this$0.f406h;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        f.f(context, "context");
        com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(context), "pl_llft", jCurrentTimeMillis);
        return d.f10775a;
    }
}
