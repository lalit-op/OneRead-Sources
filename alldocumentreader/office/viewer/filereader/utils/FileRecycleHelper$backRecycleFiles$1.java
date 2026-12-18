package alldocumentreader.office.viewer.filereader.utils;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.utils.FileRecycleHelper$backRecycleFiles$1", f = "FileRecycleHelper.kt", l = {34, 35}, m = "invokeSuspend")
final class FileRecycleHelper$backRecycleFiles$1 extends SuspendLambda implements lh.p<kotlinx.coroutines.t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ PdfSdPermissionActivity $activity;
    final /* synthetic */ List<e0.d> $fileModels;
    final /* synthetic */ lh.l<List<e0.d>, eh.d> $onResult;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FileRecycleHelper$backRecycleFiles$1(PdfSdPermissionActivity pdfSdPermissionActivity, List<e0.d> list, lh.l<? super List<e0.d>, eh.d> lVar, kotlin.coroutines.c<? super FileRecycleHelper$backRecycleFiles$1> cVar) {
        super(2, cVar);
        this.$activity = pdfSdPermissionActivity;
        this.$fileModels = list;
        this.$onResult = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileRecycleHelper$backRecycleFiles$1(this.$activity, this.$fileModels, this.$onResult, cVar);
    }

    @Override // lh.p
    public final Object invoke(kotlinx.coroutines.t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileRecycleHelper$backRecycleFiles$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<e0.d> list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                rb.a.n0(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgd2kadiNrKidEdyR0DCAub0JvOHQ9bmU=", "vrncPtLO"));
                }
                list = (List) this.L$0;
                rb.a.n0(obj);
            }
            alldocumentreader.office.viewer.filereader.data.b.x.a(this.$activity).n(((Number) obj).intValue());
            fd.b.f11340n = false;
            this.$onResult.invoke(list);
            return eh.d.f10775a;
        }
        rb.a.n0(obj);
        fd.b.f11340n = true;
        a0.a.f45b0 = true;
        a0.a.f51f0 = true;
        a0.a.f47d0 = true;
        a0.a.f53g0 = true;
        a0.a.f55h0 = true;
        PdfSdPermissionActivity pdfSdPermissionActivity = this.$activity;
        List<e0.d> list2 = this.$fileModels;
        this.label = 1;
        obj = fd.b.W(a0.f13540b, new FileRecycleHelper$recycleFiles$2(pdfSdPermissionActivity, list2, null), this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        List<e0.d> list3 = (List) obj;
        LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
        PdfSdPermissionActivity pdfSdPermissionActivity2 = this.$activity;
        this.L$0 = list3;
        this.label = 2;
        Object objE = loadFileDataUtil.e(pdfSdPermissionActivity2, this);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        list = list3;
        obj = objE;
        alldocumentreader.office.viewer.filereader.data.b.x.a(this.$activity).n(((Number) obj).intValue());
        fd.b.f11340n = false;
        this.$onResult.invoke(list);
        return eh.d.f10775a;
    }
}
