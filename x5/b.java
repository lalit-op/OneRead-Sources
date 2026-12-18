package x5;

import androidx.work.impl.WorkDatabase;
import y5.p;
import y5.r;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f18716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.foreground.a f18718c;

    public b(androidx.work.impl.foreground.a aVar, WorkDatabase workDatabase, String str) {
        this.f18718c = aVar;
        this.f18716a = workDatabase;
        this.f18717b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVarI = ((r) this.f18716a.q()).i(this.f18717b);
        if (pVarI == null || !pVarI.b()) {
            return;
        }
        synchronized (this.f18718c.f4468c) {
            this.f18718c.f4470f.put(this.f18717b, pVarI);
            this.f18718c.f4471g.add(pVarI);
            androidx.work.impl.foreground.a aVar = this.f18718c;
            aVar.f4472h.c(aVar.f4471g);
        }
    }
}
