package alldocumentreader.office.viewer.filereader.pages;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.StorageActivity$initData$1", f = "StorageActivity.kt", l = {70}, m = "invokeSuspend")
public final class StorageActivity$initData$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ StorageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageActivity$initData$1(StorageActivity storageActivity, kotlin.coroutines.c<? super StorageActivity$initData$1> cVar) {
        super(2, cVar);
        this.this$0 = storageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new StorageActivity$initData$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((StorageActivity$initData$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            StorageActivity$initData$1$result$1 storageActivity$initData$1$result$1 = new StorageActivity$initData$1$result$1(this.this$0, null);
            this.label = 1;
            obj = fd.b.W(aVar, storageActivity$initData$1$result$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggFWkPdgNrJCdSdwd0DSA5byJvDXQ6bmU=", "2alADx9r"));
            }
            rb.a.n0(obj);
        }
        this.this$0.f622q = (StorageActivity.b) obj;
        return eh.d.f10775a;
    }
}
