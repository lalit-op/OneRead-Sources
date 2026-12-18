package alldocumentreader.office.viewer.filereader.data.loadfile;

import eh.d;
import fd.b;
import gh.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo$createFilesList$2", f = "LoadFileRepo.kt", l = {404}, m = "invokeSuspend")
final class LoadFileRepo$createFilesList$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ List<e0.d> $newCreateFileModelList;
    int label;
    final /* synthetic */ LoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo$createFilesList$2(List<e0.d> list, LoadFileRepo loadFileRepo, kotlin.coroutines.c<? super LoadFileRepo$createFilesList$2> cVar) {
        super(2, cVar);
        this.$newCreateFileModelList = list;
        this.this$0 = loadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LoadFileRepo$createFilesList$2(this.$newCreateFileModelList, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((LoadFileRepo$createFilesList$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            if (i10 == 0) {
                rb.a.n0(obj);
                ArrayList arrayList = new ArrayList();
                for (e0.d dVar : this.$newCreateFileModelList) {
                    e0.d dVar2 = new e0.d();
                    String str = dVar.f10475f;
                    f.f(str, "<set-?>");
                    dVar2.f10475f = str;
                    String str2 = dVar.f10476g;
                    f.f(str2, "<set-?>");
                    dVar2.f10476g = str2;
                    dVar2.f10471a = dVar.f10471a;
                    dVar2.f10477h = dVar.f10477h;
                    dVar2.f10474e = dVar.f10474e;
                    arrayList.add(dVar2);
                }
                List<e0.d> list = this.this$0.f407i;
                f.e(list, b.t("MWkZZX5vUmVcTCNzdA==", "i2Wu36fH"));
                LoadFileRepo loadFileRepo = this.this$0;
                synchronized (list) {
                    loadFileRepo.f407i.addAll(arrayList);
                }
                LoadFileRepo loadFileRepo2 = this.this$0;
                this.label = 1;
                if (loadFileRepo2.n(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException(b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggQ2ktdidrNidSdwd0DSA5byJvDXQ6bmU=", "dCHSQWHn"));
                }
                rb.a.n0(obj);
            }
        } catch (Throwable th2) {
            b.P(b.t("CGYuZmw=", "ZynLs2OJ"), th2);
        }
        return d.f10775a;
    }
}
