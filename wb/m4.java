package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class m4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m7 f18167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u4 f18168c;
    public final /* synthetic */ nb.a d;

    public /* synthetic */ m4(u4 u4Var, nb.a aVar, m7 m7Var, int i10) {
        this.f18166a = i10;
        this.f18168c = u4Var;
        this.d = aVar;
        this.f18167b = m7Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i10 = this.f18166a;
        m7 m7Var = this.f18167b;
        nb.a aVar = this.d;
        u4 u4Var = this.f18168c;
        switch (i10) {
            case 0:
                u4Var.f18345a.b();
                c cVar = (c) aVar;
                Object objS = cVar.f17893c.s();
                d7 d7Var = u4Var.f18345a;
                if (objS != null) {
                    d7Var.m(cVar, m7Var);
                } else {
                    d7Var.j(cVar, m7Var);
                }
                break;
            default:
                u4Var.f18345a.b();
                g7 g7Var = (g7) aVar;
                Object objS2 = g7Var.s();
                d7 d7Var2 = u4Var.f18345a;
                if (objS2 != null) {
                    d7Var2.o(g7Var, m7Var);
                } else {
                    d7Var2.k(g7Var.f18010b, m7Var);
                }
                break;
        }
    }
}
