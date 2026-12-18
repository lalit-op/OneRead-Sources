package wb;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class h5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f18026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m5 f18027c;

    public /* synthetic */ h5(m5 m5Var, AtomicReference atomicReference, int i10) {
        this.f18025a = i10;
        this.f18027c = m5Var;
        this.f18026b = atomicReference;
    }

    private final void a() {
        synchronized (this.f18026b) {
            try {
                AtomicReference atomicReference = this.f18026b;
                l4 l4Var = this.f18027c.f18367a;
                atomicReference.set(Long.valueOf(l4Var.f18129g.h(l4Var.l().h(), w2.N)));
                this.f18026b.notify();
            } catch (Throwable th2) {
                this.f18026b.notify();
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18025a) {
            case 0:
                synchronized (this.f18026b) {
                    try {
                        AtomicReference atomicReference = this.f18026b;
                        l4 l4Var = this.f18027c.f18367a;
                        atomicReference.set(Boolean.valueOf(l4Var.f18129g.k(l4Var.l().h(), w2.L)));
                        this.f18026b.notify();
                    } catch (Throwable th2) {
                        this.f18026b.notify();
                        throw th2;
                    }
                }
                return;
            default:
                a();
                return;
        }
    }
}
