package z5;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class p implements p5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a6.a f19749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x5.a f19750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y5.q f19751c;

    static {
        p5.h.e("WMFgUpdater");
    }

    public p(WorkDatabase workDatabase, x5.a aVar, a6.a aVar2) {
        this.f19750b = aVar;
        this.f19749a = aVar2;
        this.f19751c = workDatabase.q();
    }
}
