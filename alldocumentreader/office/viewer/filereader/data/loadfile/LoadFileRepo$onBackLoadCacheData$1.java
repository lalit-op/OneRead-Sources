package alldocumentreader.office.viewer.filereader.data.loadfile;

import gh.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo", f = "LoadFileRepo.kt", l = {204}, m = "onBackLoadCacheData")
public final class LoadFileRepo$onBackLoadCacheData$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$onBackLoadCacheData$1(LoadFileRepo loadFileRepo, kotlin.coroutines.c<? super LoadFileRepo$onBackLoadCacheData$1> cVar) {
        super(cVar);
        this.this$0 = loadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(this);
    }
}
