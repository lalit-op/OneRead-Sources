package z5;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f19723b;
    public volatile Runnable d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<a> f19722a = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19724c = new Object();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f19725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f19726b;

        public a(j jVar, Runnable runnable) {
            this.f19725a = jVar;
            this.f19726b = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = this.f19725a;
            try {
                this.f19726b.run();
            } finally {
                jVar.b();
            }
        }
    }

    public j(ExecutorService executorService) {
        this.f19723b = executorService;
    }

    public final boolean a() {
        boolean z10;
        synchronized (this.f19724c) {
            z10 = !this.f19722a.isEmpty();
        }
        return z10;
    }

    public final void b() {
        synchronized (this.f19724c) {
            a aVarPoll = this.f19722a.poll();
            this.d = aVarPoll;
            if (aVarPoll != null) {
                this.f19723b.execute(this.d);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f19724c) {
            this.f19722a.add(new a(this, runnable));
            if (this.d == null) {
                b();
            }
        }
    }
}
