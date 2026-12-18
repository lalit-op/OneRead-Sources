package zb;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f19931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19932b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    @Nullable
    public final c f19933c;

    public q(Executor executor, c cVar) {
        this.f19931a = executor;
        this.f19933c = cVar;
    }

    @Override // zb.t
    public final void a(g gVar) {
        synchronized (this.f19932b) {
            if (this.f19933c == null) {
                return;
            }
            this.f19931a.execute(new com.google.android.gms.ads.nonagon.signalgeneration.o(this, gVar, 6));
        }
    }
}
