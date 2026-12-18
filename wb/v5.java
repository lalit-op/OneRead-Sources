package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class v5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s5 f18368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w5 f18370c;

    public v5(w5 w5Var, s5 s5Var, long j10) {
        this.f18370c = w5Var;
        this.f18368a = s5Var;
        this.f18369b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s5 s5Var = this.f18368a;
        long j10 = this.f18369b;
        w5 w5Var = this.f18370c;
        w5Var.h(s5Var, false, j10);
        w5Var.f18441e = null;
        j6 j6VarP = w5Var.f18367a.p();
        j6VarP.b();
        j6VarP.c();
        j6VarP.o(new mb.j0(4, j6VarP, null));
    }
}
