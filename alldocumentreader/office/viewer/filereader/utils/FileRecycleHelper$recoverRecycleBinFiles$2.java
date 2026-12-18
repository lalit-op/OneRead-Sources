package alldocumentreader.office.viewer.filereader.utils;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import android.content.Context;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.utils.FileRecycleHelper$recoverRecycleBinFiles$2", f = "FileRecycleHelper.kt", l = {ShapeTypes.FLOW_CHART_MERGE}, m = "invokeSuspend")
final class FileRecycleHelper$recoverRecycleBinFiles$2 extends SuspendLambda implements lh.p<kotlinx.coroutines.t, kotlin.coroutines.c<? super ArrayList<e0.d>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<e0.d> $fileModels;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileRecycleHelper$recoverRecycleBinFiles$2(List<e0.d> list, Context context, kotlin.coroutines.c<? super FileRecycleHelper$recoverRecycleBinFiles$2> cVar) {
        super(2, cVar);
        this.$fileModels = list;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileRecycleHelper$recoverRecycleBinFiles$2(this.$fileModels, this.$context, cVar);
    }

    @Override // lh.p
    public final Object invoke(kotlinx.coroutines.t tVar, kotlin.coroutines.c<? super ArrayList<e0.d>> cVar) {
        return ((FileRecycleHelper$recoverRecycleBinFiles$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            ArrayList arrayList2 = new ArrayList(this.$fileModels.size());
            try {
                Context context = this.$context;
                kotlin.jvm.internal.f.f(context, "context");
                ArrayList arrayList3 = new ArrayList(this.$fileModels.size());
                List<e0.d> list = this.$fileModels;
                Context context2 = this.$context;
                for (e0.d dVar : list) {
                    try {
                        File file = new File(dVar.f10476g);
                        String strT = a.m.T(context);
                        if (strT == null) {
                            strT = "";
                        }
                        boolean z10 = false;
                        if (f0.a.c(dVar.f10476g, strT) && !f0.a.e(strT)) {
                            f.a.d().getClass();
                            File file2 = new File(f.a.c(), fd.b.t("PGRSYQNkOHJVYyV2NnI=", "h2O1qgHK"));
                            if (!file2.exists()) {
                                file2.mkdirs();
                            }
                            file = new File(file2, dVar.f10475f);
                        }
                        if (file.exists()) {
                            file = e.b(file);
                        }
                        File file3 = file;
                        File file4 = new File(dVar.f10480k);
                        try {
                            kh.b.Y(file4, file3);
                            if (file3.exists() && file3.length() == file4.length()) {
                                z10 = true;
                            }
                        } catch (Throwable th2) {
                            if (file3.exists()) {
                                a0.a.t(context2, file3);
                            }
                            fd.b.P(fd.b.t("P3I5Y2Y=", "2sYQHXcN"), th2);
                        }
                        if (z10) {
                            long j10 = dVar.f10474e;
                            if (j10 > 31536000000L) {
                                try {
                                    if (file3.exists()) {
                                        file3.setLastModified(j10);
                                    }
                                } catch (Throwable th3) {
                                    fd.b.P(fd.b.t("AnIlcwhtdA==", "yiZj6e3T"), th3);
                                }
                            }
                            a0.a.t(context2, file4);
                            DBDataRepo.f1654l.a(context2).p(fd.b.M(dVar));
                            String absolutePath = file3.getAbsolutePath();
                            kotlin.jvm.internal.f.e(absolutePath, fd.b.t("FmUdRgxsPy4xYgtvP3UcZWNhRmg=", "75x8VtKZ"));
                            dVar.f10476g = absolutePath;
                            dVar.f10474e = file3.lastModified();
                            e0.d dVarB = dVar.b();
                            String name = file3.getName();
                            kotlin.jvm.internal.f.e(name, fd.b.t("FmUdRgxsPy4+YRVl", "3h892SO6"));
                            dVarB.f10475f = name;
                            arrayList3.add(dVarB);
                            arrayList2.add(dVar);
                        }
                    } catch (Throwable th4) {
                        fd.b.P(fd.b.t("AnIlZBZiK2Zl", "upJFozx8"), th4);
                    }
                }
                if (arrayList3.size() <= 0) {
                    return arrayList2;
                }
                LoadFileRepo loadFileRepoA = LoadFileRepo.f404m.a(this.$context);
                this.L$0 = arrayList2;
                this.label = 1;
                if (loadFileRepoA.y(arrayList3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                arrayList = arrayList2;
            } catch (Throwable th5) {
                th = th5;
                arrayList = arrayList2;
                fd.b.P(fd.b.t("AnIlZBZiZg==", "IOdbjGA3"), th);
                return arrayList;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("C2EvbG50ViAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdIdyp0JiBab0JvP3Q6bmU=", "KIhCN9KN"));
            }
            arrayList = (ArrayList) this.L$0;
            try {
                rb.a.n0(obj);
            } catch (Throwable th6) {
                th = th6;
                fd.b.P(fd.b.t("AnIlZBZiZg==", "IOdbjGA3"), th);
            }
        }
        return arrayList;
    }
}
