package androidx.appcompat.app.lf;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.FileObserver;
import eh.d;
import fd.b;
import gh.c;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$beginFileObserver$2", f = "BaseLoadFileRepo.kt", l = {}, m = "invokeSuspend")
public final class BaseLoadFileRepo$beginFileObserver$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$beginFileObserver$2(BaseLoadFileRepo baseLoadFileRepo, kotlin.coroutines.c<? super BaseLoadFileRepo$beginFileObserver$2> cVar) {
        super(2, cVar);
        this.this$0 = baseLoadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$beginFileObserver$2(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$beginFileObserver$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zB;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        rb.a.n0(obj);
        Context context = this.this$0.f1697a;
        f.f(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(context);
        }
        if (!zB) {
            return d.f10775a;
        }
        BaseLoadFileRepo.h(this.this$0);
        try {
            BaseLoadFileRepo baseLoadFileRepo = this.this$0;
            if (baseLoadFileRepo.d == null) {
                baseLoadFileRepo.d = new n0.a(baseLoadFileRepo.f1697a, baseLoadFileRepo);
            }
            n0.a aVar = this.this$0.d;
            if (aVar != null) {
                Iterator<FileObserver> it = aVar.f14649b.f14939b.iterator();
                while (it.hasNext()) {
                    it.next().startWatching();
                }
            }
        } catch (Throwable th2) {
            b.P("lfrbfo", th2);
        }
        return d.f10775a;
    }
}
