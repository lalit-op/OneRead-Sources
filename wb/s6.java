package wb;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.zzpe;

/* JADX INFO: loaded from: classes2.dex */
public final class s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f18313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b6 f18314c;
    public final /* synthetic */ u6 d;

    public s6(u6 u6Var) {
        this.d = u6Var;
        this.f18314c = new b6(this, u6Var.f18367a, 1);
        u6Var.f18367a.f18136n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f18312a = jElapsedRealtime;
        this.f18313b = jElapsedRealtime;
    }

    public final boolean a(long j10, boolean z10, boolean z11) {
        u6 u6Var = this.d;
        u6Var.b();
        u6Var.c();
        zzpe.zzc();
        l4 l4Var = u6Var.f18367a;
        if (!l4Var.f18129g.k(null, w2.f18385f0) || l4Var.c()) {
            w3 w3Var = l4Var.f18130h;
            l4.e(w3Var);
            l4Var.f18136n.getClass();
            w3Var.f18430n.b(System.currentTimeMillis());
        }
        long j11 = j10 - this.f18312a;
        if (!z10 && j11 < 1000) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.b(Long.valueOf(j11), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z11) {
            j11 = j10 - this.f18313b;
            this.f18313b = j10;
        }
        i3 i3Var2 = l4Var.f18131i;
        l4.g(i3Var2);
        i3Var2.f18043n.b(Long.valueOf(j11), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        boolean z12 = !l4Var.f18129g.l();
        w5 w5Var = l4Var.f18137o;
        l4.f(w5Var);
        k7.p(w5Var.i(z12), bundle, true);
        if (!z11) {
            m5 m5Var = l4Var.f18138p;
            l4.f(m5Var);
            m5Var.j(bundle, "auto", "_e");
        }
        this.f18312a = j10;
        b6 b6Var = this.f18314c;
        b6Var.a();
        b6Var.c(3600000L);
        return true;
    }
}
