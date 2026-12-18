package androidx.appcompat.app.b;

import e0.d;
import gh.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;
import org.json.JSONObject;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$saveCacheFileList$2", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
final class DBDataRepo$saveCacheFileList$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super List<? extends Long>>, Object> {
    final /* synthetic */ List<d> $fileModelList;
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$saveCacheFileList$2(List<d> list, DBDataRepo dBDataRepo, kotlin.coroutines.c<? super DBDataRepo$saveCacheFileList$2> cVar) {
        super(2, cVar);
        this.$fileModelList = list;
        this.this$0 = dBDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$saveCacheFileList$2(this.$fileModelList, this.this$0, cVar);
    }

    @Override // lh.p
    public /* bridge */ /* synthetic */ Object invoke(t tVar, kotlin.coroutines.c<? super List<? extends Long>> cVar) {
        return invoke2(tVar, (kotlin.coroutines.c<? super List<Long>>) cVar);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(t tVar, kotlin.coroutines.c<? super List<Long>> cVar) {
        return ((DBDataRepo$saveCacheFileList$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        ArrayList arrayList = new ArrayList(this.$fileModelList.size());
        for (d dVar : this.$fileModelList) {
            f.f(dVar, "<this>");
            e0.a aVar = new e0.a(0);
            aVar.f10448b = dVar.f10474e;
            String str = dVar.f10475f;
            f.f(str, "<set-?>");
            aVar.f10449c = str;
            String str2 = dVar.f10476g;
            f.f(str2, "<set-?>");
            aVar.d = str2;
            aVar.f10450e = dVar.f10477h;
            try {
                if (!dVar.f()) {
                    JSONObject jSONObject = aVar.f10453h.length() == 0 ? new JSONObject() : new JSONObject(aVar.f10453h);
                    jSONObject.put("pwd", dVar.f10478i);
                    String string = jSONObject.toString();
                    f.e(string, "json.toString()");
                    aVar.f10453h = string;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            arrayList.add(aVar);
        }
        this.this$0.f1658c.b();
        return this.this$0.f1658c.c(arrayList);
    }
}
