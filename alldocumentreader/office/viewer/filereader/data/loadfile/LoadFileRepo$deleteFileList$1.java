package alldocumentreader.office.viewer.filereader.data.loadfile;

import eh.d;
import fd.b;
import gh.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo$deleteFileList$1", f = "LoadFileRepo.kt", l = {357, 378}, m = "invokeSuspend")
public final class LoadFileRepo$deleteFileList$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ List<e0.d> $needDeleteFileModelList;
    final /* synthetic */ n0 $tempJob;
    int label;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$deleteFileList$1(n0 n0Var, LoadFileRepo loadFileRepo, List<e0.d> list, kotlin.coroutines.c<? super LoadFileRepo$deleteFileList$1> cVar) {
        super(2, cVar);
        this.$tempJob = n0Var;
        this.this$0 = loadFileRepo;
        this.$needDeleteFileModelList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LoadFileRepo$deleteFileList$1(this.$tempJob, this.this$0, this.$needDeleteFileModelList, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((LoadFileRepo$deleteFileList$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    rb.a.n0(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException(b.t("ImFVbG10ASAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdhd1B0JSANb0JvP3Q6bmU=", "RWA9Mnwx"));
                    }
                    rb.a.n0(obj);
                }
                return d.f10775a;
            }
            rb.a.n0(obj);
            n0 n0Var = this.$tempJob;
            if (n0Var != null) {
                this.label = 1;
                if (n0Var.m(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            ArrayList arrayList = new ArrayList();
            List<e0.d> list = this.this$0.f407i;
            f.e(list, b.t("FGkCZShvPmU8TBFzdA==", "Io5OyeN4"));
            LoadFileRepo loadFileRepo = this.this$0;
            List<e0.d> list2 = this.$needDeleteFileModelList;
            synchronized (list) {
                int size = loadFileRepo.f407i.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (i11 < loadFileRepo.f407i.size()) {
                        e0.d dVar = loadFileRepo.f407i.get(i11);
                        Iterator<e0.d> it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z10 = false;
                                break;
                            }
                            if (f.a(dVar.f10476g, it.next().f10476g)) {
                                z10 = true;
                                break;
                            }
                        }
                        if (!z10) {
                            arrayList.add(dVar);
                        }
                    }
                }
                loadFileRepo.f407i.clear();
                loadFileRepo.f407i.addAll(arrayList);
            }
            LoadFileRepo loadFileRepo2 = this.this$0;
            this.label = 2;
            if (loadFileRepo2.n(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } catch (Throwable th2) {
            b.P(b.t("HmYcZANsMg==", "Q5k8E4i3"), th2);
        }
        return d.f10775a;
    }
}
