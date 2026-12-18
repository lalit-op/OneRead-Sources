package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13610f = AtomicIntegerFieldUpdater.newUpdater(m0.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final lh.l<Throwable, eh.d> f13611e;

    public m0(q0 q0Var) {
        this.f13611e = q0Var;
    }

    @Override // lh.l
    public final /* bridge */ /* synthetic */ eh.d invoke(Throwable th2) {
        k(th2);
        return eh.d.f10775a;
    }

    @Override // kotlinx.coroutines.p
    public final void k(Throwable th2) {
        if (f13610f.compareAndSet(this, 0, 1)) {
            this.f13611e.invoke(th2);
        }
    }
}
