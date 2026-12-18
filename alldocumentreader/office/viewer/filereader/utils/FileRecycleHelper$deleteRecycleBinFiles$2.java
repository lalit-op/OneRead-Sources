package alldocumentreader.office.viewer.filereader.utils;

import android.content.Context;
import androidx.appcompat.app.b.DBDataRepo;
import java.io.File;
import java.util.List;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.utils.FileRecycleHelper$deleteRecycleBinFiles$2", f = "FileRecycleHelper.kt", l = {}, m = "invokeSuspend")
final class FileRecycleHelper$deleteRecycleBinFiles$2 extends SuspendLambda implements lh.p<kotlinx.coroutines.t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<e0.d> $fileModels;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileRecycleHelper$deleteRecycleBinFiles$2(Context context, List<e0.d> list, kotlin.coroutines.c<? super FileRecycleHelper$deleteRecycleBinFiles$2> cVar) {
        super(2, cVar);
        this.$context = context;
        this.$fileModels = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileRecycleHelper$deleteRecycleBinFiles$2(this.$context, this.$fileModels, cVar);
    }

    @Override // lh.p
    public final Object invoke(kotlinx.coroutines.t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileRecycleHelper$deleteRecycleBinFiles$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgQGk/dixrKSdEdyR0DCAub0JvOHQ9bmU=", "Yy3mgQCL"));
        }
        rb.a.n0(obj);
        try {
            DBDataRepo.f1654l.a(this.$context).p(this.$fileModels);
            List<e0.d> list = this.$fileModels;
            Context context = this.$context;
            for (e0.d dVar : list) {
                int iC = dVar.c();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fd.b.t("BmkjXwJpIWVDdCx5C3QjbQNf", "Zzn24rXE"));
                if (iC > 30) {
                    iC = 30;
                }
                sb2.append(iC);
                sb2.append('d');
                String string = sb2.toString();
                kotlin.jvm.internal.f.f(string, fd.b.t("DXQobS1k", "iF6WQeUe"));
                String strT = fd.b.t("AGUNeQZsPyAyaW4=", "b5xU59li");
                fd.b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                fd.b.t("G3QLbSxk", "LJW00fLs");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT, string);
                a0.a.t(context, new File(dVar.f10480k));
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("FHIGZBdiZg==", "lPDuVi0T"), th2);
        }
        return eh.d.f10775a;
    }
}
