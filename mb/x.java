package mb;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f14555b;

    public x(a0 a0Var, int i10) {
        this.f14555b = a0Var;
        this.f14554a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f14555b.f(this.f14554a);
    }
}
