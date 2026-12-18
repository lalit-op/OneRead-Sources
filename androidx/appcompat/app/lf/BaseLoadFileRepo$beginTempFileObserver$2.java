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
@c(c = "androidx.appcompat.app.lf.BaseLoadFileRepo$beginTempFileObserver$2", f = "BaseLoadFileRepo.kt", l = {}, m = "invokeSuspend")
final class BaseLoadFileRepo$beginTempFileObserver$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    int label;
    final /* synthetic */ BaseLoadFileRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadFileRepo$beginTempFileObserver$2(BaseLoadFileRepo baseLoadFileRepo, kotlin.coroutines.c<? super BaseLoadFileRepo$beginTempFileObserver$2> cVar) {
        super(2, cVar);
        this.this$0 = baseLoadFileRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new BaseLoadFileRepo$beginTempFileObserver$2(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((BaseLoadFileRepo$beginTempFileObserver$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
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
        if (zB) {
            return d.f10775a;
        }
        try {
            BaseLoadFileRepo baseLoadFileRepo = this.this$0;
            if (baseLoadFileRepo.f1700e == null) {
                baseLoadFileRepo.f1700e = new n0.d(baseLoadFileRepo.f1697a, baseLoadFileRepo);
            }
            n0.d dVar = this.this$0.f1700e;
            if (dVar != null) {
                Iterator<FileObserver> it = dVar.f14654b.f14939b.iterator();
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
