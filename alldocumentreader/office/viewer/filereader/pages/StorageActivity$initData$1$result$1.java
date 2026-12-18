package alldocumentreader.office.viewer.filereader.pages;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.StorageActivity$initData$1$result$1", f = "StorageActivity.kt", l = {}, m = "invokeSuspend")
public final class StorageActivity$initData$1$result$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super StorageActivity.b>, Object> {
    int label;
    final /* synthetic */ StorageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageActivity$initData$1$result$1(StorageActivity storageActivity, kotlin.coroutines.c<? super StorageActivity$initData$1$result$1> cVar) {
        super(2, cVar);
        this.this$0 = storageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new StorageActivity$initData$1$result$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super StorageActivity.b> cVar) {
        return ((StorageActivity$initData$1$result$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggSWlbdjlrLydSdwd0DSA5byJvDXQ6bmU=", "n5VJZYpI"));
        }
        rb.a.n0(obj);
        return StorageActivity.M(this.this$0);
    }
}
