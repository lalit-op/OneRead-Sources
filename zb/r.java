package zb;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import wa.p2;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f19934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19935b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    @Nullable
    public final d f19936c;

    public r(Executor executor, d dVar) {
        this.f19934a = executor;
        this.f19936c = dVar;
    }

    @Override // zb.t
    public final void a(g gVar) {
        if (gVar.o() || gVar.m()) {
            return;
        }
        synchronized (this.f19935b) {
            if (this.f19936c == null) {
                return;
            }
            this.f19934a.execute(new p2(this, gVar, 5));
        }
    }
}
