package alldocumentreader.office.viewer.filereader.pages.dialog;

import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleDeleteConfirmDialog$backDeleteRecycleBinFiles$1", f = "FileRecycleDeleteConfirmDialog.kt", l = {88}, m = "invokeSuspend")
final class FileRecycleDeleteConfirmDialog$backDeleteRecycleBinFiles$1 extends SuspendLambda implements lh.p<kotlinx.coroutines.t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileRecycleDeleteConfirmDialog$backDeleteRecycleBinFiles$1(k kVar, kotlin.coroutines.c<? super FileRecycleDeleteConfirmDialog$backDeleteRecycleBinFiles$1> cVar) {
        super(2, cVar);
        this.this$0 = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileRecycleDeleteConfirmDialog$backDeleteRecycleBinFiles$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(kotlinx.coroutines.t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileRecycleDeleteConfirmDialog$backDeleteRecycleBinFiles$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<e0.d> list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            k kVar = this.this$0;
            f8.a aVar = kVar.f673m0;
            if (aVar != null && (list = kVar.f672l0) != null) {
                a0.a.f45b0 = true;
                kotlin.jvm.internal.f.c(list);
                this.label = 1;
                if (alldocumentreader.office.viewer.filereader.utils.e.e(aVar, list, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return eh.d.f10775a;
        }
        if (i10 != 1) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgcmkldjtrESdEdyR0DCAub0JvOHQ9bmU=", "smBWUKTt"));
        }
        rb.a.n0(obj);
        l lVar = this.this$0.f676p0;
        if (lVar != null) {
            lVar.b(true);
        }
        return eh.d.f10775a;
    }
}
