package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class y5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m7 f18492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f18493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g7 f18494c;
    public final /* synthetic */ j6 d;

    public y5(j6 j6Var, m7 m7Var, boolean z10, g7 g7Var) {
        this.d = j6Var;
        this.f18492a = m7Var;
        this.f18493b = z10;
        this.f18494c = g7Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        j6 j6Var = this.d;
        z2 z2Var = j6Var.d;
        if (z2Var == null) {
            i3 i3Var = j6Var.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Discarding data. Failed to set user property");
        } else {
            m7 m7Var = this.f18492a;
            com.google.android.gms.common.internal.l.h(m7Var);
            j6Var.g(z2Var, this.f18493b ? null : this.f18494c, m7Var);
            j6Var.n();
        }
    }
}
