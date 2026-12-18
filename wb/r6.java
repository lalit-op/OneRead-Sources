package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class r6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a5.l f18294c;

    public r6(a5.l lVar, long j10, long j11) {
        this.f18294c = lVar;
        this.f18292a = j10;
        this.f18293b = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k4 k4Var = ((u6) this.f18294c.f129b).f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new wa.d3(this, 7));
    }
}
