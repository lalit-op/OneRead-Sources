package zb;

import com.google.android.gms.ads.nonagon.signalgeneration.c0;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public static <TResult> TResult a(g<TResult> gVar) throws InterruptedException {
        com.google.android.gms.common.internal.l.g("Must not be called on the main application thread");
        if (gVar == null) {
            throw new NullPointerException("Task must not be null");
        }
        if (gVar.n()) {
            return (TResult) h(gVar);
        }
        l lVar = new l();
        v vVar = i.f19912b;
        gVar.f(vVar, lVar);
        gVar.d(vVar, lVar);
        gVar.a(vVar, lVar);
        lVar.f19914a.await();
        return (TResult) h(gVar);
    }

    public static Object b(g gVar, TimeUnit timeUnit) throws TimeoutException {
        com.google.android.gms.common.internal.l.g("Must not be called on the main application thread");
        if (gVar == null) {
            throw new NullPointerException("Task must not be null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("TimeUnit must not be null");
        }
        if (gVar.n()) {
            return h(gVar);
        }
        l lVar = new l();
        Executor executor = i.f19912b;
        gVar.f(executor, lVar);
        gVar.d(executor, lVar);
        gVar.a(executor, lVar);
        if (lVar.f19914a.await(30000L, timeUnit)) {
            return h(gVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @Deprecated
    public static x c(Callable callable, Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor must not be null");
        }
        if (callable == null) {
            throw new NullPointerException("Callback must not be null");
        }
        x xVar = new x();
        executor.execute(new c0(6, xVar, callable));
        return xVar;
    }

    public static x d(Exception exc) {
        x xVar = new x();
        xVar.r(exc);
        return xVar;
    }

    public static x e(Object obj) {
        x xVar = new x();
        xVar.s(obj);
        return xVar;
    }

    public static x f(List list) {
        if (list == null || list.isEmpty()) {
            return e(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((g) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        x xVar = new x();
        m mVar = new m(list.size(), xVar);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            g gVar = (g) it2.next();
            v vVar = i.f19912b;
            gVar.f(vVar, mVar);
            gVar.d(vVar, mVar);
            gVar.a(vVar, mVar);
        }
        return xVar;
    }

    public static g<List<g<?>>> g(g<?>... gVarArr) {
        if (gVarArr.length == 0) {
            return e(Collections.emptyList());
        }
        List listAsList = Arrays.asList(gVarArr);
        if (listAsList == null || listAsList.isEmpty()) {
            return e(Collections.emptyList());
        }
        return f(listAsList).j(i.f19911a, new c2.a(listAsList));
    }

    public static Object h(g gVar) throws ExecutionException {
        if (gVar.o()) {
            return gVar.l();
        }
        if (gVar.m()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(gVar.k());
    }
}
