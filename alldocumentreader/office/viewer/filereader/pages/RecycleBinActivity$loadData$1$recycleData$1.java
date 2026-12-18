package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$loadData$1$recycleData$1", f = "RecycleBinActivity.kt", l = {199}, m = "invokeSuspend")
public final class RecycleBinActivity$loadData$1$recycleData$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super List<? extends e0.d>>, Object> {
    int label;
    final /* synthetic */ RecycleBinActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecycleBinActivity$loadData$1$recycleData$1(RecycleBinActivity recycleBinActivity, kotlin.coroutines.c<? super RecycleBinActivity$loadData$1$recycleData$1> cVar) {
        super(2, cVar);
        this.this$0 = recycleBinActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RecycleBinActivity$loadData$1$recycleData$1(this.this$0, cVar);
    }

    @Override // lh.p
    public /* bridge */ /* synthetic */ Object invoke(t tVar, kotlin.coroutines.c<? super List<? extends e0.d>> cVar) {
        return invoke2(tVar, (kotlin.coroutines.c<? super List<e0.d>>) cVar);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(t tVar, kotlin.coroutines.c<? super List<e0.d>> cVar) {
        return ((RecycleBinActivity$loadData$1$recycleData$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
            RecycleBinActivity recycleBinActivity = this.this$0;
            this.label = 1;
            obj = loadFileDataUtil.d(recycleBinActivity, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggRmkXdhVrFidSdwd0DSA5byJvDXQ6bmU=", "ayzs1osO"));
            }
            rb.a.n0(obj);
        }
        return obj;
    }
}
