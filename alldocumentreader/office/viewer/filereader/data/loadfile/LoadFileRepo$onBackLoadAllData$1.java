package alldocumentreader.office.viewer.filereader.data.loadfile;

import gh.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo", f = "LoadFileRepo.kt", l = {226, 273, 275, 279, 280}, m = "onBackLoadAllData")
public final class LoadFileRepo$onBackLoadAllData$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$onBackLoadAllData$1(LoadFileRepo loadFileRepo, kotlin.coroutines.c<? super LoadFileRepo$onBackLoadAllData$1> cVar) {
        super(cVar);
        this.this$0 = loadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.o(this);
    }
}
