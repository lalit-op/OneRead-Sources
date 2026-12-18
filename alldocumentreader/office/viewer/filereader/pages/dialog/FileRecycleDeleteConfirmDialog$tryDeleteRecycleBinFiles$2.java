package alldocumentreader.office.viewer.filereader.pages.dialog;

import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2", f = "FileRecycleDeleteConfirmDialog.kt", l = {71}, m = "invokeSuspend")
final class FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2 extends SuspendLambda implements lh.p<kotlinx.coroutines.t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2(k kVar, kotlin.coroutines.c<? super FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2> cVar) {
        super(2, cVar);
        this.this$0 = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(kotlinx.coroutines.t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final k kVar;
        lh.a<eh.d> aVar;
        List<e0.d> list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            kVar = this.this$0;
            f8.a aVar2 = kVar.f673m0;
            if (aVar2 == null || (list = kVar.f672l0) == null) {
                aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2.2
                    {
                        super(0);
                    }

                    @Override // lh.a
                    public /* bridge */ /* synthetic */ eh.d invoke() {
                        invoke2();
                        return eh.d.f10775a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        l lVar = kVar.f676p0;
                        if (lVar != null) {
                            lVar.b(false);
                        }
                    }
                };
            } else {
                a0.a.f45b0 = true;
                kotlin.jvm.internal.f.c(list);
                this.label = 1;
                if (alldocumentreader.office.viewer.filereader.utils.e.e(aVar2, list, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            kVar.z0(aVar);
            return eh.d.f10775a;
        }
        if (i10 != 1) {
            throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggSGledjtrLydSdwd0DSA5byJvDXQ6bmU=", "o0TJYONV"));
        }
        rb.a.n0(obj);
        kVar = this.this$0;
        aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2.1
            {
                super(0);
            }

            @Override // lh.a
            public /* bridge */ /* synthetic */ eh.d invoke() {
                invoke2();
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                l lVar = kVar.f676p0;
                if (lVar != null) {
                    lVar.b(true);
                }
            }
        };
        int i11 = k.r0;
        kVar.z0(aVar);
        return eh.d.f10775a;
    }
}
