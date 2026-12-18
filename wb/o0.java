package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f18236b;

    public o0(p1 p1Var, long j10) {
        this.f18236b = p1Var;
        this.f18235a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18236b.i(this.f18235a);
    }
}
