package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class u5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w5 f18349b;

    public u5(w5 w5Var, long j10) {
        this.f18349b = w5Var;
        this.f18348a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w5 w5Var = this.f18349b;
        w5Var.f18367a.i().f(this.f18348a);
        w5Var.f18441e = null;
    }
}
