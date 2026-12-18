package ue;

import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f16748e = new Executor() { // from class: ue.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f16749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f16750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f16751c = null;

    public static class a<TResult> implements zb.e<TResult>, zb.d, zb.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f16752a = new CountDownLatch(1);

        @Override // zb.b
        public final void b() {
            this.f16752a.countDown();
        }

        @Override // zb.d
        public final void onFailure(Exception exc) {
            this.f16752a.countDown();
        }

        @Override // zb.e
        public final void onSuccess(TResult tresult) {
            this.f16752a.countDown();
        }
    }

    public e(ScheduledExecutorService scheduledExecutorService, j jVar) {
        this.f16749a = scheduledExecutorService;
        this.f16750b = jVar;
    }

    public static Object a(zb.g gVar, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        a aVar = new a();
        Executor executor = f16748e;
        gVar.f(executor, aVar);
        gVar.d(executor, aVar);
        gVar.a(executor, aVar);
        if (!aVar.f16752a.await(5L, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (gVar.o()) {
            return gVar.l();
        }
        throw new ExecutionException(gVar.k());
    }

    public static synchronized e c(ScheduledExecutorService scheduledExecutorService, j jVar) {
        String str;
        HashMap map;
        str = jVar.f16772b;
        map = d;
        if (!map.containsKey(str)) {
            map.put(str, new e(scheduledExecutorService, jVar));
        }
        return (e) map.get(str);
    }

    public final synchronized zb.g<f> b() {
        x xVar = this.f16751c;
        if (xVar == null || (xVar.n() && !this.f16751c.o())) {
            Executor executor = this.f16749a;
            j jVar = this.f16750b;
            Objects.requireNonNull(jVar);
            this.f16751c = zb.j.c(new xd.i(jVar, 1), executor);
        }
        return this.f16751c;
    }
}
