package z5;

import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q5.j f19727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkerParameters.a f19729c;

    public k(q5.j jVar, String str, WorkerParameters.a aVar) {
        this.f19727a = jVar;
        this.f19728b = str;
        this.f19729c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19727a.f15432f.h(this.f19728b, this.f19729c);
    }
}
