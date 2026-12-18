package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.w;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends CoroutineDispatcher implements Runnable, x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineDispatcher f13583c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f13584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f<Runnable> f13585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f13586g;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public d(kotlinx.coroutines.scheduling.k kVar, int i10) {
        this.f13583c = kVar;
        this.d = i10;
        x xVar = kVar instanceof x ? (x) kVar : null;
        this.f13584e = xVar == null ? w.f13668a : xVar;
        this.f13585f = new f<>();
        this.f13586g = new Object();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void W(CoroutineContext coroutineContext, Runnable runnable) {
        this.f13585f.a(runnable);
        boolean z10 = true;
        if (this.runningWorkers >= this.d) {
            return;
        }
        synchronized (this.f13586g) {
            if (this.runningWorkers >= this.d) {
                z10 = false;
            } else {
                this.runningWorkers++;
            }
        }
        if (z10) {
            this.f13583c.W(this, this);
        }
    }

    @Override // kotlinx.coroutines.x
    public final void r(long j10, kotlinx.coroutines.g gVar) {
        this.f13584e.r(j10, gVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            int i10 = 0;
            while (true) {
                Runnable runnableD = this.f13585f.d();
                if (runnableD != null) {
                    try {
                        runnableD.run();
                    } catch (Throwable th2) {
                        fd.b.I(EmptyCoroutineContext.INSTANCE, th2);
                    }
                    i10++;
                    if (i10 >= 16 && this.f13583c.X()) {
                        this.f13583c.W(this, this);
                        return;
                    }
                }
            }
            synchronized (this.f13586g) {
                this.runningWorkers--;
                if (this.f13585f.c() == 0) {
                    return;
                }
                this.runningWorkers++;
                eh.d dVar = eh.d.f10775a;
            }
        }
    }
}
