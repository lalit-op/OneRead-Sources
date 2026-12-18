package androidx.appcompat.app.b;

import e0.d;
import gh.c;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;
import org.json.JSONObject;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.b.DBDataRepo$getCacheFileList$2", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
final class DBDataRepo$getCacheFileList$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super ArrayList<d>>, Object> {
    int label;
    final /* synthetic */ DBDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBDataRepo$getCacheFileList$2(DBDataRepo dBDataRepo, kotlin.coroutines.c<? super DBDataRepo$getCacheFileList$2> cVar) {
        super(2, cVar);
        this.this$0 = dBDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DBDataRepo$getCacheFileList$2(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super ArrayList<d>> cVar) {
        return ((DBDataRepo$getCacheFileList$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        ArrayList<e0.a> arrayListA = this.this$0.f1658c.a();
        ArrayList arrayList = new ArrayList(arrayListA.size());
        for (e0.a cacheFileModel : arrayListA) {
            f.f(cacheFileModel, "cacheFileModel");
            d dVar = new d();
            dVar.f10471a = d.a.c(cacheFileModel.f10449c);
            dVar.f10474e = cacheFileModel.f10448b;
            String str = cacheFileModel.f10449c;
            f.f(str, "<set-?>");
            dVar.f10475f = str;
            String str2 = cacheFileModel.d;
            f.f(str2, "<set-?>");
            dVar.f10476g = str2;
            dVar.f10477h = cacheFileModel.f10450e;
            String str3 = cacheFileModel.f10453h;
            try {
                if (str3.length() > 0) {
                    dVar.f10478i = new JSONObject(str3).optInt("pwd");
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            arrayList.add(dVar);
        }
        return arrayList;
    }
}
