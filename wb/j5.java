package wb;

import com.google.android.gms.internal.measurement.zzqr;

/* JADX INFO: loaded from: classes2.dex */
public final class j5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f18077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18079c;
    public final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f18080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f18081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m5 f18082g;

    public j5(m5 m5Var, g gVar, long j10, int i10, long j11, boolean z10, g gVar2) {
        this.f18082g = m5Var;
        this.f18077a = gVar;
        this.f18078b = j10;
        this.f18079c = i10;
        this.d = j11;
        this.f18080e = z10;
        this.f18081f = gVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m5 m5Var = this.f18082g;
        g gVar = this.f18077a;
        m5Var.q(gVar);
        m5Var.m(this.f18078b, false);
        m5.x(this.f18082g, this.f18077a, this.f18079c, this.d, true, this.f18080e);
        zzqr.zzc();
        if (m5Var.f18367a.f18129g.k(null, w2.f18395k0)) {
            m5.w(m5Var, gVar, this.f18081f);
        }
    }
}
