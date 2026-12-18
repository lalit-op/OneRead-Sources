package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class e6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m7 f17961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f17963c;
    public final /* synthetic */ j6 d;

    public e6(j6 j6Var, m7 m7Var, boolean z10, c cVar) {
        this.d = j6Var;
        this.f17961a = m7Var;
        this.f17962b = z10;
        this.f17963c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        j6 j6Var = this.d;
        z2 z2Var = j6Var.d;
        if (z2Var == null) {
            i3 i3Var = j6Var.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Discarding data. Failed to send conditional user property to service");
        } else {
            m7 m7Var = this.f17961a;
            com.google.android.gms.common.internal.l.h(m7Var);
            j6Var.g(z2Var, this.f17962b ? null : this.f17963c, m7Var);
            j6Var.n();
        }
    }
}
