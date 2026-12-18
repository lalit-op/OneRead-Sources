package wb;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class g5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n3 f18004c;

    public /* synthetic */ g5(n3 n3Var, long j10, int i10) {
        this.f18002a = i10;
        this.f18004c = n3Var;
        this.f18003b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f18002a;
        n3 n3Var = this.f18004c;
        switch (i10) {
            case 0:
                m5 m5Var = (m5) n3Var;
                m5Var.m(this.f18003b, true);
                m5Var.f18367a.p().s(new AtomicReference());
                break;
            default:
                u6 u6Var = (u6) n3Var;
                long j10 = this.f18003b;
                u6Var.b();
                u6Var.g();
                l4 l4Var = u6Var.f18367a;
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18043n.b(Long.valueOf(j10), "Activity paused, time");
                a5.l lVar = u6Var.f18352f;
                ((u6) lVar.f129b).f18367a.f18136n.getClass();
                r6 r6Var = new r6(lVar, System.currentTimeMillis(), j10);
                lVar.f128a = r6Var;
                ((u6) lVar.f129b).f18350c.postDelayed(r6Var, 2000L);
                if (l4Var.f18129g.l()) {
                    u6Var.f18351e.f18314c.a();
                }
                break;
        }
    }
}
