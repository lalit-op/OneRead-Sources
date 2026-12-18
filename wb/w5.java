package wb;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class w5 extends n3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile s5 f18440c;
    public volatile s5 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s5 f18441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f18442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Activity f18443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f18444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile s5 f18445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s5 f18446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f18448l;

    public w5(l4 l4Var) {
        super(l4Var);
        this.f18448l = new Object();
        this.f18442f = new ConcurrentHashMap();
    }

    @Override // wb.n3
    public final boolean f() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    public final void g(s5 s5Var, s5 s5Var2, long j10, boolean z10, Bundle bundle) {
        boolean z11;
        b();
        boolean z12 = false;
        if (s5Var2 != null) {
            if (s5Var2.f18309c == s5Var.f18309c && a0.a.T(s5Var2.f18308b, s5Var.f18308b) && a0.a.T(s5Var2.f18307a, s5Var.f18307a)) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else {
            z11 = true;
        }
        if (z10 && this.f18441e != null) {
            z12 = true;
        }
        l4 l4Var = this.f18367a;
        if (z11) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            k7.p(s5Var, bundle2, true);
            if (s5Var2 != null) {
                String str = s5Var2.f18307a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = s5Var2.f18308b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", s5Var2.f18309c);
            }
            if (z12) {
                u6 u6Var = l4Var.f18133k;
                l4.f(u6Var);
                s6 s6Var = u6Var.f18351e;
                long j11 = j10 - s6Var.f18313b;
                s6Var.f18313b = j10;
                if (j11 > 0) {
                    k7 k7Var = l4Var.f18134l;
                    l4.e(k7Var);
                    k7Var.n(bundle2, j11);
                }
            }
            if (!l4Var.f18129g.l()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != s5Var.f18310e ? "auto" : "app";
            l4Var.f18136n.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (s5Var.f18310e) {
                long j12 = s5Var.f18311f;
                if (j12 != 0) {
                    jCurrentTimeMillis = j12;
                }
            }
            m5 m5Var = l4Var.f18138p;
            l4.f(m5Var);
            m5Var.k(str3, "_vs", bundle2, jCurrentTimeMillis);
        }
        if (z12) {
            h(this.f18441e, true, j10);
        }
        this.f18441e = s5Var;
        if (s5Var.f18310e) {
            this.f18446j = s5Var;
        }
        j6 j6VarP = l4Var.p();
        j6VarP.b();
        j6VarP.c();
        j6VarP.o(new mb.j0(4, j6VarP, s5Var));
    }

    public final void h(s5 s5Var, boolean z10, long j10) {
        l4 l4Var = this.f18367a;
        p1 p1VarI = l4Var.i();
        l4Var.f18136n.getClass();
        p1VarI.f(SystemClock.elapsedRealtime());
        boolean z11 = s5Var != null && s5Var.d;
        u6 u6Var = l4Var.f18133k;
        l4.f(u6Var);
        if (!u6Var.f18351e.a(j10, z11, z10) || s5Var == null) {
            return;
        }
        s5Var.d = false;
    }

    public final s5 i(boolean z10) {
        c();
        b();
        if (!z10) {
            return this.f18441e;
        }
        s5 s5Var = this.f18441e;
        return s5Var != null ? s5Var : this.f18446j;
    }

    public final String j(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str.length();
        this.f18367a.getClass();
        return length2 > 100 ? str.substring(0, 100) : str;
    }

    public final void k(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.f18367a.f18129g.l() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f18442f.put(activity, new s5(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong(FacebookMediationAdapter.KEY_ID)));
    }

    public final s5 l(Activity activity) {
        com.google.android.gms.common.internal.l.h(activity);
        s5 s5Var = (s5) this.f18442f.get(activity);
        if (s5Var == null) {
            String strJ = j(activity.getClass());
            k7 k7Var = this.f18367a.f18134l;
            l4.e(k7Var);
            s5 s5Var2 = new s5(null, strJ, k7Var.h0());
            this.f18442f.put(activity, s5Var2);
            s5Var = s5Var2;
        }
        return this.f18445i != null ? this.f18445i : s5Var;
    }

    public final void m(Activity activity, s5 s5Var, boolean z10) {
        s5 s5Var2;
        s5 s5Var3 = this.f18440c == null ? this.d : this.f18440c;
        if (s5Var.f18308b == null) {
            s5Var2 = new s5(s5Var.f18307a, activity != null ? j(activity.getClass()) : null, s5Var.f18309c, s5Var.f18310e, s5Var.f18311f);
        } else {
            s5Var2 = s5Var;
        }
        this.d = this.f18440c;
        this.f18440c = s5Var2;
        this.f18367a.f18136n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        k4 k4Var = this.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new t5(this, s5Var2, s5Var3, jElapsedRealtime, z10));
    }
}
