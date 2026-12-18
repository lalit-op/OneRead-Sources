package zb;

import com.google.android.gms.ads.nonagon.signalgeneration.c0;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f19937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19938b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    @Nullable
    public final e f19939c;

    public s(Executor executor, e eVar) {
        this.f19937a = executor;
        this.f19939c = eVar;
    }

    @Override // zb.t
    public final void a(g gVar) {
        if (gVar.o()) {
            synchronized (this.f19938b) {
                if (this.f19939c == null) {
                    return;
                }
                this.f19937a.execute(new c0(this, gVar, 5));
            }
        }
    }
}
