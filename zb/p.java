package zb;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import wa.k3;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f19928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19929b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    @Nullable
    public final b f19930c;

    public p(Executor executor, b bVar) {
        this.f19928a = executor;
        this.f19930c = bVar;
    }

    @Override // zb.t
    public final void a(g gVar) {
        if (gVar.m()) {
            synchronized (this.f19929b) {
                if (this.f19930c == null) {
                    return;
                }
                this.f19928a.execute(new k3(this, 3));
            }
        }
    }
}
