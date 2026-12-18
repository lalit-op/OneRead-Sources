package z5;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {
    public static final String d = p5.h.e("StopWorkRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q5.j f19730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19732c;

    public l(q5.j jVar, String str, boolean z10) {
        this.f19730a = jVar;
        this.f19731b = str;
        this.f19732c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zContainsKey;
        boolean zK;
        q5.j jVar = this.f19730a;
        WorkDatabase workDatabase = jVar.f15430c;
        q5.c cVar = jVar.f15432f;
        y5.q qVarQ = workDatabase.q();
        workDatabase.c();
        try {
            String str = this.f19731b;
            synchronized (cVar.f15408k) {
                zContainsKey = cVar.f15403f.containsKey(str);
            }
            if (this.f19732c) {
                zK = this.f19730a.f15432f.j(this.f19731b);
            } else {
                if (!zContainsKey) {
                    y5.r rVar = (y5.r) qVarQ;
                    if (rVar.f(this.f19731b) == WorkInfo$State.RUNNING) {
                        rVar.n(WorkInfo$State.ENQUEUED, this.f19731b);
                    }
                }
                zK = this.f19730a.f15432f.k(this.f19731b);
            }
            p5.h.c().a(d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f19731b, Boolean.valueOf(zK)), new Throwable[0]);
            workDatabase.j();
            workDatabase.g();
        } catch (Throwable th2) {
            workDatabase.g();
            throw th2;
        }
    }
}
