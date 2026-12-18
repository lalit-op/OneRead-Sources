package wb;

import com.google.android.gms.measurement.internal.zzah;

/* JADX INFO: loaded from: classes2.dex */
public final class r4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m7 f18290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u4 f18291c;

    public /* synthetic */ r4(u4 u4Var, m7 m7Var, int i10) {
        this.f18289a = i10;
        this.f18291c = u4Var;
        this.f18290b = m7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f18289a;
        m7 m7Var = this.f18290b;
        u4 u4Var = this.f18291c;
        switch (i10) {
            case 0:
                u4Var.f18345a.b();
                d7 d7Var = u4Var.f18345a;
                d7Var.zzaB().b();
                d7Var.c();
                com.google.android.gms.common.internal.l.e(m7Var.f18187a);
                g gVarB = g.b(m7Var.f18206v);
                String str = m7Var.f18187a;
                g gVarG = d7Var.G(str);
                d7Var.zzaA().f18043n.c(str, "Setting consent, package, consent", gVarB);
                d7Var.n(str, gVarB);
                if (gVarB.g(gVarG, (zzah[]) gVarB.f17995a.keySet().toArray(new zzah[0]))) {
                    d7Var.l(m7Var);
                }
                break;
            default:
                u4Var.f18345a.b();
                u4Var.f18345a.i(m7Var);
                break;
        }
    }
}
