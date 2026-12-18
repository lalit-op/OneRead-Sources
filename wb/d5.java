package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class d5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m5 f17922b;

    public d5(m5 m5Var, long j10) {
        this.f17922b = m5Var;
        this.f17921a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m5 m5Var = this.f17922b;
        w3 w3Var = m5Var.f18367a.f18130h;
        l4.e(w3Var);
        t3 t3Var = w3Var.f18426j;
        long j10 = this.f17921a;
        t3Var.b(j10);
        i3 i3Var = m5Var.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18042m.b(Long.valueOf(j10), "Session timeout duration set");
    }
}
