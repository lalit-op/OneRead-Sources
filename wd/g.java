package wd;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f18571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zb.g<Void> f18572b = zb.j.e(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18573c = new Object();
    public final ThreadLocal<Boolean> d = new ThreadLocal<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g.this.d.set(Boolean.TRUE);
        }
    }

    public g(Executor executor) {
        this.f18571a = executor;
        executor.execute(new a());
    }

    public final <T> zb.g<T> a(Callable<T> callable) {
        zb.g<T> gVar;
        synchronized (this.f18573c) {
            gVar = (zb.g<T>) this.f18572b.h(this.f18571a, new i(callable));
            this.f18572b = gVar.h(this.f18571a, new a0.b());
        }
        return gVar;
    }

    public final <T> zb.g<T> b(Callable<zb.g<T>> callable) {
        zb.g<T> gVar;
        synchronized (this.f18573c) {
            gVar = (zb.g<T>) this.f18572b.j(this.f18571a, new i(callable));
            this.f18572b = gVar.h(this.f18571a, new a0.b());
        }
        return gVar;
    }
}
