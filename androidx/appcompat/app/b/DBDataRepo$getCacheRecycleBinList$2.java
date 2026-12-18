package androidx.appcompat.app.b;

import e0.d;
import e0.f;
import gh.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$getCacheRecycleBinList$2", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
public final class DBDataRepo$getCacheRecycleBinList$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super List<? extends d>>, Object> {
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$getCacheRecycleBinList$2(DBDataRepo dBDataRepo, kotlin.coroutines.c<? super DBDataRepo$getCacheRecycleBinList$2> cVar) {
        super(2, cVar);
        this.this$0 = dBDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$getCacheRecycleBinList$2(this.this$0, cVar);
    }

    @Override // lh.p
    public /* bridge */ /* synthetic */ Object invoke(t tVar, kotlin.coroutines.c<? super List<? extends d>> cVar) {
        return invoke2(tVar, (kotlin.coroutines.c<? super List<d>>) cVar);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(t tVar, kotlin.coroutines.c<? super List<d>> cVar) {
        return ((DBDataRepo$getCacheRecycleBinList$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        ArrayList<f> arrayListA = this.this$0.f1661g.a();
        ArrayList arrayList = new ArrayList(fh.c.Y(arrayListA));
        for (f fVar : arrayListA) {
            kotlin.jvm.internal.f.f(fVar, "<this>");
            d dVar = new d();
            dVar.f10471a = d.a.c(fVar.f10493c);
            dVar.f10474e = fVar.f10492b;
            String str = fVar.f10493c;
            kotlin.jvm.internal.f.f(str, "<set-?>");
            dVar.f10475f = str;
            String str2 = fVar.d;
            kotlin.jvm.internal.f.f(str2, "<set-?>");
            dVar.f10476g = str2;
            dVar.f10477h = fVar.f10494e;
            long j10 = fVar.f10498i;
            dVar.f10472b = fVar.f10496g;
            dVar.f10478i = fVar.f10497h;
            dVar.f10479j = j10;
            String str3 = fVar.f10499j;
            kotlin.jvm.internal.f.f(str3, "<set-?>");
            dVar.f10480k = str3;
            arrayList.add(dVar);
        }
        return arrayList;
    }
}
