package wb;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class k4 extends w4 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLong f18092k = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j4 f18093c;
    public j4 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PriorityBlockingQueue f18094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedBlockingQueue f18095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h4 f18096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h4 f18097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f18098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Semaphore f18099j;

    public k4(l4 l4Var) {
        super(l4Var);
        this.f18098i = new Object();
        this.f18099j = new Semaphore(2);
        this.f18094e = new PriorityBlockingQueue();
        this.f18095f = new LinkedBlockingQueue();
        this.f18096g = new h4(this, "Thread death: Uncaught exception on worker thread");
        this.f18097h = new h4(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // wb.v4
    public final void b() {
        if (Thread.currentThread() != this.f18093c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // wb.w4
    public final boolean c() {
        return false;
    }

    public final void g() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final Object h(AtomicReference atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            k4 k4Var = this.f18367a.f18132j;
            l4.g(k4Var);
            k4Var.k(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                i3 i3Var = this.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.a("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            i3 i3Var2 = this.f18367a.f18131i;
            l4.g(i3Var2);
            i3Var2.f18038i.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final i4 i(Callable callable) {
        e();
        i4 i4Var = new i4(this, callable, false);
        if (Thread.currentThread() == this.f18093c) {
            if (!this.f18094e.isEmpty()) {
                i3 i3Var = this.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.a("Callable skipped the worker queue.");
            }
            i4Var.run();
        } else {
            n(i4Var);
        }
        return i4Var;
    }

    public final void j(Runnable runnable) {
        e();
        i4 i4Var = new i4(this, runnable, false, "Task exception on network thread");
        synchronized (this.f18098i) {
            this.f18095f.add(i4Var);
            j4 j4Var = this.d;
            if (j4Var == null) {
                j4 j4Var2 = new j4(this, "Measurement Network", this.f18095f);
                this.d = j4Var2;
                j4Var2.setUncaughtExceptionHandler(this.f18097h);
                this.d.start();
            } else {
                j4Var.a();
            }
        }
    }

    public final void k(Runnable runnable) {
        e();
        com.google.android.gms.common.internal.l.h(runnable);
        n(new i4(this, runnable, false, "Task exception on worker thread"));
    }

    public final void l(Runnable runnable) {
        e();
        n(new i4(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean m() {
        return Thread.currentThread() == this.f18093c;
    }

    public final void n(i4 i4Var) {
        synchronized (this.f18098i) {
            this.f18094e.add(i4Var);
            j4 j4Var = this.f18093c;
            if (j4Var == null) {
                j4 j4Var2 = new j4(this, "Measurement Worker", this.f18094e);
                this.f18093c = j4Var2;
                j4Var2.setUncaughtExceptionHandler(this.f18096g);
                this.f18093c.start();
            } else {
                j4Var.a();
            }
        }
    }
}
