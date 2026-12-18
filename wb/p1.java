package wb;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t3.b f18248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t3.b f18249c;
    public long d;

    public p1(l4 l4Var) {
        super(l4Var);
        this.f18249c = new t3.b();
        this.f18248b = new t3.b();
    }

    public final void c(String str, long j10) {
        l4 l4Var = this.f18367a;
        if (str == null || str.length() == 0) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Ad unit id must be a non-empty string");
        } else {
            k4 k4Var = l4Var.f18132j;
            l4.g(k4Var);
            k4Var.k(new a(this, str, j10));
        }
    }

    public final void e(String str, long j10) {
        l4 l4Var = this.f18367a;
        if (str == null || str.length() == 0) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Ad unit id must be a non-empty string");
        } else {
            k4 k4Var = l4Var.f18132j;
            l4.g(k4Var);
            k4Var.k(new v(this, str, j10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(long j10) {
        w5 w5Var = this.f18367a.f18137o;
        l4.f(w5Var);
        s5 s5VarI = w5Var.i(false);
        t3.b bVar = this.f18248b;
        for (String str : (t3.g.c) bVar.keySet()) {
            h(str, j10 - ((Long) bVar.getOrDefault(str, null)).longValue(), s5VarI);
        }
        if (!bVar.isEmpty()) {
            g(j10 - this.d, s5VarI);
        }
        i(j10);
    }

    public final void g(long j10, s5 s5Var) {
        l4 l4Var = this.f18367a;
        if (s5Var == null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.a("Not logging ad exposure. No active activity");
        } else {
            if (j10 < 1000) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18043n.b(Long.valueOf(j10), "Not logging ad exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j10);
            k7.p(s5Var, bundle, true);
            m5 m5Var = l4Var.f18138p;
            l4.f(m5Var);
            m5Var.j(bundle, "am", "_xa");
        }
    }

    public final void h(String str, long j10, s5 s5Var) {
        l4 l4Var = this.f18367a;
        if (s5Var == null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.a("Not logging ad unit exposure. No active activity");
        } else {
            if (j10 < 1000) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18043n.b(Long.valueOf(j10), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j10);
            k7.p(s5Var, bundle, true);
            m5 m5Var = l4Var.f18138p;
            l4.f(m5Var);
            m5Var.j(bundle, "am", "_xu");
        }
    }

    public final void i(long j10) {
        t3.b bVar = this.f18248b;
        Iterator it = ((t3.g.c) bVar.keySet()).iterator();
        while (it.hasNext()) {
            bVar.put((String) it.next(), Long.valueOf(j10));
        }
        if (bVar.isEmpty()) {
            return;
        }
        this.d = j10;
    }
}
