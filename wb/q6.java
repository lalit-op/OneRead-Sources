package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class q6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u6 f18278b;

    public q6(u6 u6Var, long j10) {
        this.f18278b = u6Var;
        this.f18277a = j10;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0031  */
    @Override // java.lang.Runnable
    public final void run() {
        u6 u6Var = this.f18278b;
        u6Var.b();
        u6Var.g();
        l4 l4Var = u6Var.f18367a;
        i3 i3Var = l4Var.f18131i;
        l4.g(i3Var);
        long j10 = this.f18277a;
        i3Var.f18043n.b(Long.valueOf(j10), "Activity resumed, time");
        if (l4Var.f18129g.l()) {
            s6 s6Var = u6Var.f18351e;
            s6Var.d.b();
            s6Var.f18314c.a();
            s6Var.f18312a = j10;
            s6Var.f18313b = j10;
        } else {
            w3 w3Var = l4Var.f18130h;
            l4.e(w3Var);
            if (w3Var.f18433q.b()) {
                s6 s6Var2 = u6Var.f18351e;
                s6Var2.d.b();
                s6Var2.f18314c.a();
                s6Var2.f18312a = j10;
                s6Var2.f18313b = j10;
            }
        }
        a5.l lVar = u6Var.f18352f;
        ((u6) lVar.f129b).b();
        r6 r6Var = (r6) lVar.f128a;
        if (r6Var != null) {
            ((u6) lVar.f129b).f18350c.removeCallbacks(r6Var);
        }
        w3 w3Var2 = ((u6) lVar.f129b).f18367a.f18130h;
        l4.e(w3Var2);
        w3Var2.f18433q.a(false);
        t6 t6Var = u6Var.d;
        t6Var.f18335a.b();
        u6 u6Var2 = t6Var.f18335a;
        if (u6Var2.f18367a.c()) {
            u6Var2.f18367a.f18136n.getClass();
            t6Var.b(System.currentTimeMillis(), false);
        }
    }
}
