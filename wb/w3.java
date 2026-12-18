package wb;

import android.content.SharedPreferences;
import android.util.Pair;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class w3 extends w4 {
    public static final Pair x = new Pair("", 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f18420c;
    public u3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t3 f18421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v3 f18422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f18423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t3 f18426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r3 f18427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v3 f18428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r3 f18429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t3 f18430n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t3 f18431o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f18432p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final r3 f18433q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final r3 f18434r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final t3 f18435s;
    public final v3 t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final v3 f18436u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final t3 f18437v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final s3 f18438w;

    public w3(l4 l4Var) {
        super(l4Var);
        this.f18426j = new t3(this, "session_timeout", 1800000L);
        this.f18427k = new r3(this, "start_new_session", true);
        this.f18430n = new t3(this, "last_pause_time", 0L);
        this.f18431o = new t3(this, "session_id", 0L);
        this.f18428l = new v3(this, "non_personalized_ads");
        this.f18429m = new r3(this, "allow_remote_dynamite", false);
        this.f18421e = new t3(this, "first_open_time", 0L);
        com.google.android.gms.common.internal.l.e("app_install_time");
        this.f18422f = new v3(this, "app_instance_id");
        this.f18433q = new r3(this, "app_backgrounded", false);
        this.f18434r = new r3(this, "deep_link_retrieval_complete", false);
        this.f18435s = new t3(this, "deep_link_retrieval_attempts", 0L);
        this.t = new v3(this, "firebase_feature_rollouts");
        this.f18436u = new v3(this, "deferred_attribution_cache");
        this.f18437v = new t3(this, "deferred_attribution_cache_timestamp", 0L);
        this.f18438w = new s3(this);
    }

    @Override // wb.w4
    public final boolean c() {
        return true;
    }

    public final SharedPreferences g() {
        b();
        e();
        com.google.android.gms.common.internal.l.h(this.f18420c);
        return this.f18420c;
    }

    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    public final void h() {
        SharedPreferences sharedPreferences = this.f18367a.f18124a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f18420c = sharedPreferences;
        boolean z10 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f18432p = z10;
        if (!z10) {
            SharedPreferences.Editor editorEdit = this.f18420c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.d = new u3(this, Math.max(0L, ((Long) w2.d.a(null)).longValue()));
    }

    public final g i() {
        b();
        return g.b(g().getString("consent_settings", "G1"));
    }

    public final Boolean j() {
        b();
        if (g().contains("measurement_enabled")) {
            return Boolean.valueOf(g().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    public final void k(Boolean bool) {
        b();
        SharedPreferences.Editor editorEdit = g().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    public final void l(boolean z10) {
        b();
        i3 i3Var = this.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18043n.b(Boolean.valueOf(z10), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = g().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    public final boolean m(long j10) {
        return j10 - this.f18426j.a() > this.f18430n.a();
    }

    public final boolean n(int i10) {
        int i11 = g().getInt("consent_source", 100);
        g gVar = g.f17994b;
        return i10 <= i11;
    }
}
