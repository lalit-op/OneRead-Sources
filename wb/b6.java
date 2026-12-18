package wb;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class b6 extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f17886f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b6(Object obj, x4 x4Var, int i10) {
        super(x4Var);
        this.f17885e = i10;
        this.f17886f = obj;
    }

    @Override // wb.l
    public final void b() {
        int i10 = this.f17885e;
        Object obj = this.f17886f;
        switch (i10) {
            case 0:
                j6 j6Var = (j6) obj;
                j6Var.b();
                if (j6Var.i()) {
                    i3 i3Var = j6Var.f18367a.f18131i;
                    l4.g(i3Var);
                    i3Var.f18043n.a("Inactivity, disconnecting from the service");
                    j6Var.r();
                    break;
                }
                break;
            default:
                s6 s6Var = (s6) obj;
                s6Var.d.b();
                u6 u6Var = s6Var.d;
                u6Var.f18367a.f18136n.getClass();
                s6Var.a(SystemClock.elapsedRealtime(), false, false);
                l4 l4Var = u6Var.f18367a;
                p1 p1VarI = l4Var.i();
                l4Var.f18136n.getClass();
                p1VarI.f(SystemClock.elapsedRealtime());
                break;
        }
    }
}
