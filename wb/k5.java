package wb;

import com.google.android.gms.internal.measurement.zzqr;

/* JADX INFO: loaded from: classes2.dex */
public final class k5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f18100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f18102c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f18103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m5 f18104f;

    public k5(m5 m5Var, g gVar, int i10, long j10, boolean z10, g gVar2) {
        this.f18104f = m5Var;
        this.f18100a = gVar;
        this.f18101b = i10;
        this.f18102c = j10;
        this.d = z10;
        this.f18103e = gVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m5 m5Var = this.f18104f;
        g gVar = this.f18100a;
        m5Var.q(gVar);
        m5.x(this.f18104f, this.f18100a, this.f18101b, this.f18102c, false, this.d);
        zzqr.zzc();
        if (m5Var.f18367a.f18129g.k(null, w2.f18395k0)) {
            m5.w(m5Var, gVar, this.f18103e);
        }
    }
}
