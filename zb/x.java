package zb;

import com.google.android.gms.internal.appset.zzq;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class x<TResult> extends g<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19944a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f19945b = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    public boolean f19946c;
    public volatile boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("mLock")
    public Object f19947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("mLock")
    public Exception f19948f;

    @Override // zb.g
    public final void a(Executor executor, b bVar) {
        this.f19945b.a(new p(executor, bVar));
        u();
    }

    @Override // zb.g
    public final void b(b bVar) {
        a(i.f19911a, bVar);
    }

    @Override // zb.g
    public final void c(Executor executor, c cVar) {
        this.f19945b.a(new q(executor, cVar));
        u();
    }

    @Override // zb.g
    public final g<TResult> d(Executor executor, d dVar) {
        this.f19945b.a(new r(executor, dVar));
        u();
        return this;
    }

    @Override // zb.g
    public final g<TResult> e(d dVar) {
        d(i.f19911a, dVar);
        return this;
    }

    @Override // zb.g
    public final g<TResult> f(Executor executor, e<? super TResult> eVar) {
        this.f19945b.a(new s(executor, eVar));
        u();
        return this;
    }

    @Override // zb.g
    public final g<TResult> g(e<? super TResult> eVar) {
        f(i.f19911a, eVar);
        return this;
    }

    @Override // zb.g
    public final <TContinuationResult> g<TContinuationResult> h(Executor executor, a<TResult, TContinuationResult> aVar) {
        x xVar = new x();
        this.f19945b.a(new n(executor, aVar, xVar));
        u();
        return xVar;
    }

    @Override // zb.g
    public final g i(zzq zzqVar) {
        return j(i.f19911a, zzqVar);
    }

    @Override // zb.g
    public final <TContinuationResult> g<TContinuationResult> j(Executor executor, a<TResult, g<TContinuationResult>> aVar) {
        x xVar = new x();
        this.f19945b.a(new o(executor, aVar, xVar, 0));
        u();
        return xVar;
    }

    @Override // zb.g
    public final Exception k() {
        Exception exc;
        synchronized (this.f19944a) {
            exc = this.f19948f;
        }
        return exc;
    }

    @Override // zb.g
    public final TResult l() {
        TResult tresult;
        synchronized (this.f19944a) {
            com.google.android.gms.common.internal.l.j("Task is not yet complete", this.f19946c);
            if (this.d) {
                throw new CancellationException("Task is already canceled.");
            }
            Exception exc = this.f19948f;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            tresult = (TResult) this.f19947e;
        }
        return tresult;
    }

    @Override // zb.g
    public final boolean m() {
        return this.d;
    }

    @Override // zb.g
    public final boolean n() {
        boolean z10;
        synchronized (this.f19944a) {
            z10 = this.f19946c;
        }
        return z10;
    }

    @Override // zb.g
    public final boolean o() {
        boolean z10;
        synchronized (this.f19944a) {
            z10 = false;
            if (this.f19946c && !this.d && this.f19948f == null) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // zb.g
    public final <TContinuationResult> g<TContinuationResult> p(Executor executor, f<TResult, TContinuationResult> fVar) {
        x xVar = new x();
        this.f19945b.a(new o(executor, fVar, xVar, 1));
        u();
        return xVar;
    }

    public final void q(s6.b bVar) {
        h(i.f19911a, bVar);
    }

    public final void r(Exception exc) {
        if (exc == null) {
            throw new NullPointerException("Exception must not be null");
        }
        synchronized (this.f19944a) {
            if (this.f19946c) {
                throw DuplicateTaskCompletionException.of(this);
            }
            this.f19946c = true;
            this.f19948f = exc;
        }
        this.f19945b.b(this);
    }

    public final void s(Object obj) {
        synchronized (this.f19944a) {
            if (this.f19946c) {
                throw DuplicateTaskCompletionException.of(this);
            }
            this.f19946c = true;
            this.f19947e = obj;
        }
        this.f19945b.b(this);
    }

    public final void t() {
        synchronized (this.f19944a) {
            if (this.f19946c) {
                return;
            }
            this.f19946c = true;
            this.d = true;
            this.f19945b.b(this);
        }
    }

    public final void u() {
        synchronized (this.f19944a) {
            if (this.f19946c) {
                this.f19945b.b(this);
            }
        }
    }
}
