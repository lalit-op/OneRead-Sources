package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.u;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f13653c;

    public i(Runnable runnable, long j10, g gVar) {
        super(j10, gVar);
        this.f13653c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f13653c.run();
        } finally {
            this.f13651b.a();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f13653c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(u.c(runnable));
        sb2.append(", ");
        sb2.append(this.f13650a);
        sb2.append(", ");
        sb2.append(this.f13651b);
        sb2.append(']');
        return sb2.toString();
    }
}
