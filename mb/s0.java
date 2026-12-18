package mb;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends p0<Boolean> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g.a<?> f14544c;

    public s0(g.a<?> aVar, zb.h<Boolean> hVar) {
        super(4, hVar);
        this.f14544c = aVar;
    }

    @Override // mb.t0
    public final /* bridge */ /* synthetic */ void d(r rVar, boolean z10) {
    }

    @Override // mb.g0
    public final boolean f(a0<?> a0Var) {
        if (((l0) a0Var.f14459f.get(this.f14544c)) == null) {
            return false;
        }
        throw null;
    }

    @Override // mb.g0
    public final lb.d[] g(a0<?> a0Var) {
        if (((l0) a0Var.f14459f.get(this.f14544c)) == null) {
            return null;
        }
        throw null;
    }

    @Override // mb.p0
    public final void h(a0<?> a0Var) {
        if (((l0) a0Var.f14459f.remove(this.f14544c)) != null) {
            throw null;
        }
        this.f14535b.d(Boolean.FALSE);
    }
}
