package alldocumentreader.office.viewer.filereader.utils;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import android.content.Context;
import androidx.appcompat.app.b.DBDataRepo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.utils.FileRecycleHelper$recycleFiles$2", f = "FileRecycleHelper.kt", l = {48}, m = "invokeSuspend")
final class FileRecycleHelper$recycleFiles$2 extends SuspendLambda implements lh.p<kotlinx.coroutines.t, kotlin.coroutines.c<? super ArrayList<e0.d>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<e0.d> $fileModels;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileRecycleHelper$recycleFiles$2(Context context, List<e0.d> list, kotlin.coroutines.c<? super FileRecycleHelper$recycleFiles$2> cVar) {
        super(2, cVar);
        this.$context = context;
        this.$fileModels = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileRecycleHelper$recycleFiles$2(this.$context, this.$fileModels, cVar);
    }

    @Override // lh.p
    public final Object invoke(kotlinx.coroutines.t tVar, kotlin.coroutines.c<? super ArrayList<e0.d>> cVar) {
        return ((FileRecycleHelper$recycleFiles$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        DBDataRepo.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            ArrayList arrayList2 = new ArrayList();
            LoadFileDataUtil loadFileDataUtil = LoadFileDataUtil.f403a;
            Context context = this.$context;
            this.L$0 = arrayList2;
            this.label = 1;
            Object objD = loadFileDataUtil.d(context, this);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            arrayList = arrayList2;
            obj = objD;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgbmkkdjlrICdEdyR0DCAub0JvOHQ9bmU=", "kVb3IJVE"));
            }
            arrayList = (ArrayList) this.L$0;
            rb.a.n0(obj);
        }
        Collection collection = (Collection) obj;
        kotlin.jvm.internal.f.f(collection, "<this>");
        ArrayList arrayList3 = new ArrayList(collection);
        List<e0.d> list = this.$fileModels;
        Context context2 = this.$context;
        Iterator<T> it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aVar = DBDataRepo.f1654l;
            if (zHasNext) {
                e0.d dVar = (e0.d) it.next();
                try {
                    String strC = e.c(dVar.f10476g, arrayList3);
                    String strA = e.a(context2, dVar, strC);
                    if (strA != null) {
                        if (dVar.f10471a == 1 && dVar.f()) {
                            alldocumentreader.office.viewer.filereader.process.b.f926a.getClass();
                            alldocumentreader.office.viewer.filereader.process.b.a(context2, dVar);
                        }
                        e0.d.h(dVar, strA);
                        e0.d dVarB = dVar.b();
                        String name = new File(strC).getName();
                        kotlin.jvm.internal.f.e(name, fd.b.t("NGkCZU1uP3cAYQxoei4GYV5l", "XH05gwpa"));
                        dVarB.f10475f = name;
                        dVarB.f10476g = strC;
                        e0.d.h(dVarB, strA);
                        aVar.a(context2).v(dVarB);
                        arrayList3.add(dVarB);
                        a0.a.t(context2, dVar.i());
                        arrayList.add(dVar);
                    }
                } catch (Throwable th2) {
                    fd.b.P(fd.b.t("AnIlZQJlZg==", "A2k6ELTY"), th2);
                }
            } else {
                try {
                    break;
                } catch (Throwable th3) {
                    fd.b.P(fd.b.t("M3IcZRRlZA==", "FiUtriHL"), th3);
                }
            }
        }
        if (arrayList.size() > 0) {
            LoadFileRepo.f404m.a(this.$context).A(arrayList);
            aVar.a(this.$context).o(arrayList);
            aVar.a(this.$context).q(arrayList);
            aVar.a(this.$context).r(arrayList);
        }
        return arrayList;
    }
}
