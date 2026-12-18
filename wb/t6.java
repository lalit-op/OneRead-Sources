package wb;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzos;
import com.google.android.gms.internal.measurement.zzqr;

/* JADX INFO: loaded from: classes2.dex */
public final class t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u6 f18335a;

    public t6(u6 u6Var) {
        this.f18335a = u6Var;
    }

    public final void a() {
        u6 u6Var = this.f18335a;
        u6Var.b();
        l4 l4Var = u6Var.f18367a;
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        l4Var.f18136n.getClass();
        if (w3Var.m(System.currentTimeMillis())) {
            w3 w3Var2 = l4Var.f18130h;
            l4.e(w3Var2);
            w3Var2.f18427k.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18043n.a("Detected application was in foreground");
                l4Var.f18136n.getClass();
                c(System.currentTimeMillis(), false);
            }
        }
    }

    public final void b(long j10, boolean z10) {
        u6 u6Var = this.f18335a;
        u6Var.b();
        u6Var.g();
        l4 l4Var = u6Var.f18367a;
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        if (w3Var.m(j10)) {
            w3 w3Var2 = l4Var.f18130h;
            l4.e(w3Var2);
            w3Var2.f18427k.a(true);
            zzqr.zzc();
            if (l4Var.f18129g.k(null, w2.f18395k0)) {
                l4Var.l().j();
            }
        }
        w3 w3Var3 = l4Var.f18130h;
        l4.e(w3Var3);
        w3Var3.f18430n.b(j10);
        w3 w3Var4 = l4Var.f18130h;
        l4.e(w3Var4);
        if (w3Var4.f18427k.b()) {
            c(j10, z10);
        }
    }

    public final void c(long j10, boolean z10) {
        u6 u6Var = this.f18335a;
        u6Var.b();
        l4 l4Var = u6Var.f18367a;
        if (l4Var.c()) {
            w3 w3Var = l4Var.f18130h;
            l4.e(w3Var);
            w3Var.f18430n.b(j10);
            l4Var.f18136n.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.b(Long.valueOf(jElapsedRealtime), "Session started, time");
            Long lValueOf = Long.valueOf(j10 / 1000);
            m5 m5Var = l4Var.f18138p;
            l4.f(m5Var);
            m5Var.s(j10, lValueOf, "auto", "_sid");
            w3 w3Var2 = l4Var.f18130h;
            l4.e(w3Var2);
            w3Var2.f18431o.b(lValueOf.longValue());
            w3 w3Var3 = l4Var.f18130h;
            l4.e(w3Var3);
            w3Var3.f18427k.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            if (l4Var.f18129g.k(null, w2.f18379b0) && z10) {
                bundle.putLong("_aib", 1L);
            }
            m5 m5Var2 = l4Var.f18138p;
            l4.f(m5Var2);
            m5Var2.k("auto", "_s", bundle, j10);
            zzos.zzc();
            if (l4Var.f18129g.k(null, w2.f18383e0)) {
                w3 w3Var4 = l4Var.f18130h;
                l4.e(w3Var4);
                String strA = w3Var4.t.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                m5 m5Var3 = l4Var.f18138p;
                l4.f(m5Var3);
                m5Var3.k("auto", "_ssr", bundle2, j10);
            }
        }
    }
}
