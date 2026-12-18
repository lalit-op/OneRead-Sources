package zb;

import java.util.ArrayDeque;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19940a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("mLock")
    public ArrayDeque f19941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    public boolean f19942c;

    public final void a(t tVar) {
        synchronized (this.f19940a) {
            if (this.f19941b == null) {
                this.f19941b = new ArrayDeque();
            }
            this.f19941b.add(tVar);
        }
    }

    public final void b(g gVar) {
        t tVar;
        synchronized (this.f19940a) {
            if (this.f19941b != null && !this.f19942c) {
                this.f19942c = true;
                while (true) {
                    synchronized (this.f19940a) {
                        tVar = (t) this.f19941b.poll();
                        if (tVar == null) {
                            this.f19942c = false;
                            return;
                        }
                    }
                    tVar.a(gVar);
                }
            }
        }
    }
}
