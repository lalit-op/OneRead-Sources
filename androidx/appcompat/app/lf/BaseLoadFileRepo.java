package androidx.appcompat.app.lf;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.FileObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z0;
import n0.b;
import n0.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseLoadFileRepo implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f1698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f1699c;
    public n0.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f1700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f1701f = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<m0.d> f1702g = new ArrayList<>();

    public BaseLoadFileRepo(Context context) {
        this.f1697a = context;
    }

    public static final Object e(m0.d dVar, BaseLoadFileRepo baseLoadFileRepo, c cVar) {
        baseLoadFileRepo.getClass();
        Object objW = fd.b.W(a0.f13540b, new BaseLoadFileRepo$backLoadTempData$2(dVar, baseLoadFileRepo, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public static final Object f(m0.d dVar, BaseLoadFileRepo baseLoadFileRepo, c cVar) {
        baseLoadFileRepo.getClass();
        Object objW = fd.b.W(a0.f13540b, new BaseLoadFileRepo$backPartRefresh$2(dVar, baseLoadFileRepo, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public static final Object g(BaseLoadFileRepo baseLoadFileRepo, c cVar) {
        baseLoadFileRepo.getClass();
        Object objW = fd.b.W(a0.f13540b, new BaseLoadFileRepo$beginTempFileObserver$2(baseLoadFileRepo, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public static final void h(BaseLoadFileRepo baseLoadFileRepo) {
        baseLoadFileRepo.getClass();
        try {
            d dVar = baseLoadFileRepo.f1700e;
            if (dVar != null) {
                Iterator<FileObserver> it = dVar.f14654b.f14939b.iterator();
                while (it.hasNext()) {
                    it.next().stopWatching();
                }
            }
            baseLoadFileRepo.f1700e = null;
        } catch (Throwable th2) {
            fd.b.P("lfrstfo", th2);
        }
    }

    public final void i(m0.d dVar) {
        boolean zB;
        try {
            Context context = this.f1697a;
            f.f(context, "context");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(context);
            }
            kotlin.coroutines.d.a aVar = kotlin.coroutines.d.a.f13502a;
            if (zB) {
                z0 z0Var = this.f1698b;
                kotlinx.coroutines.scheduling.a aVar2 = a0.f13540b;
                BaseLoadFileRepo$activeRefresh$2 baseLoadFileRepo$activeRefresh$2 = new BaseLoadFileRepo$activeRefresh$2(this, z0Var, dVar, null);
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar2, true);
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                if (coroutineContextA != bVar && coroutineContextA.get(aVar) == null) {
                    coroutineContextA = coroutineContextA.plus(bVar);
                }
                z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, baseLoadFileRepo$activeRefresh$2) : new z0(coroutineContextA, true);
                coroutineStart.invoke(baseLoadFileRepo$activeRefresh$2, s0Var, s0Var);
                this.f1698b = s0Var;
                return;
            }
            z0 z0Var2 = this.f1699c;
            kotlinx.coroutines.scheduling.a aVar3 = a0.f13540b;
            BaseLoadFileRepo$activeRefresh$1 baseLoadFileRepo$activeRefresh$1 = new BaseLoadFileRepo$activeRefresh$1(z0Var2, this, dVar, null);
            CoroutineStart coroutineStart2 = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA2 = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar3, true);
            kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
            if (coroutineContextA2 != bVar2 && coroutineContextA2.get(aVar) == null) {
                coroutineContextA2 = coroutineContextA2.plus(bVar2);
            }
            z0 s0Var2 = coroutineStart2.isLazy() ? new s0(coroutineContextA2, baseLoadFileRepo$activeRefresh$1) : new z0(coroutineContextA2, true);
            coroutineStart2.invoke(baseLoadFileRepo$activeRefresh$1, s0Var2, s0Var2);
            this.f1699c = s0Var2;
        } catch (Throwable th2) {
            fd.b.P("lfrarf", th2);
        }
    }

    public final Object j(m0.d dVar, c<? super eh.d> cVar) {
        Object objW = fd.b.W(a0.f13540b, new BaseLoadFileRepo$backLoadAllData$2(dVar, this, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public final Object k(c<? super eh.d> cVar) {
        Object objW = fd.b.W(a0.f13540b, new BaseLoadFileRepo$beginFileObserver$2(this, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public abstract boolean l();

    public final Object m(c<? super eh.d> cVar) {
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        Object objW = fd.b.W(i.f13595a, new BaseLoadFileRepo$loadFileFinished$2(this, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public final Object n(c<? super eh.d> cVar) {
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        Object objW = fd.b.W(i.f13595a, new BaseLoadFileRepo$loadFileUpdate$2(this, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public abstract Object o(c<? super eh.d> cVar);

    public abstract Object p(c<? super Boolean> cVar);

    public abstract Object q(c<? super Boolean> cVar);

    public abstract Object r();

    public abstract Object s(c<? super eh.d> cVar);

    public final void t() {
        boolean zB;
        try {
            Context context = this.f1697a;
            f.f(context, "context");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(context);
            }
            kotlin.coroutines.d.a aVar = kotlin.coroutines.d.a.f13502a;
            if (zB) {
                z0 z0Var = this.f1698b;
                kotlinx.coroutines.scheduling.a aVar2 = a0.f13540b;
                BaseLoadFileRepo$reOpenApp$2 baseLoadFileRepo$reOpenApp$2 = new BaseLoadFileRepo$reOpenApp$2(this, z0Var, null);
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar2, true);
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                if (coroutineContextA != bVar && coroutineContextA.get(aVar) == null) {
                    coroutineContextA = coroutineContextA.plus(bVar);
                }
                z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, baseLoadFileRepo$reOpenApp$2) : new z0(coroutineContextA, true);
                coroutineStart.invoke(baseLoadFileRepo$reOpenApp$2, s0Var, s0Var);
                this.f1698b = s0Var;
                return;
            }
            z0 z0Var2 = this.f1699c;
            kotlinx.coroutines.scheduling.a aVar3 = a0.f13540b;
            BaseLoadFileRepo$reOpenApp$1 baseLoadFileRepo$reOpenApp$1 = new BaseLoadFileRepo$reOpenApp$1(z0Var2, this, null);
            CoroutineStart coroutineStart2 = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA2 = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar3, true);
            kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
            if (coroutineContextA2 != bVar2 && coroutineContextA2.get(aVar) == null) {
                coroutineContextA2 = coroutineContextA2.plus(bVar2);
            }
            z0 s0Var2 = coroutineStart2.isLazy() ? new s0(coroutineContextA2, baseLoadFileRepo$reOpenApp$1) : new z0(coroutineContextA2, true);
            coroutineStart2.invoke(baseLoadFileRepo$reOpenApp$1, s0Var2, s0Var2);
            this.f1699c = s0Var2;
        } catch (Throwable th2) {
            fd.b.P("lfrroa", th2);
        }
    }

    public final void u() {
        boolean zB;
        try {
            Context context = this.f1697a;
            f.f(context, "context");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(context);
            }
            kotlin.coroutines.d.a aVar = kotlin.coroutines.d.a.f13502a;
            if (zB) {
                z0 z0Var = this.f1698b;
                kotlinx.coroutines.scheduling.a aVar2 = a0.f13540b;
                BaseLoadFileRepo$resumeActivity$2 baseLoadFileRepo$resumeActivity$2 = new BaseLoadFileRepo$resumeActivity$2(this, z0Var, null);
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar2, true);
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                if (coroutineContextA != bVar && coroutineContextA.get(aVar) == null) {
                    coroutineContextA = coroutineContextA.plus(bVar);
                }
                z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, baseLoadFileRepo$resumeActivity$2) : new z0(coroutineContextA, true);
                coroutineStart.invoke(baseLoadFileRepo$resumeActivity$2, s0Var, s0Var);
                this.f1698b = s0Var;
                return;
            }
            z0 z0Var2 = this.f1699c;
            kotlinx.coroutines.scheduling.a aVar3 = a0.f13540b;
            BaseLoadFileRepo$resumeActivity$1 baseLoadFileRepo$resumeActivity$1 = new BaseLoadFileRepo$resumeActivity$1(z0Var2, this, null);
            CoroutineStart coroutineStart2 = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA2 = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar3, true);
            kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
            if (coroutineContextA2 != bVar2 && coroutineContextA2.get(aVar) == null) {
                coroutineContextA2 = coroutineContextA2.plus(bVar2);
            }
            z0 s0Var2 = coroutineStart2.isLazy() ? new s0(coroutineContextA2, baseLoadFileRepo$resumeActivity$1) : new z0(coroutineContextA2, true);
            coroutineStart2.invoke(baseLoadFileRepo$resumeActivity$1, s0Var2, s0Var2);
            this.f1699c = s0Var2;
        } catch (Throwable th2) {
            fd.b.P("lfrroa", th2);
        }
    }
}
