package f3;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10980c;
    public final q0 d;

    public u() {
        super(38);
    }

    public u(int i10, q0 q0Var) {
        this();
        this.f10980c = i10;
        this.d = q0Var;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        dVar.f10542h[this.f10980c] = this.d;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new u((int) cVar.m(), new q0(cVar));
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  index: 0x" + Integer.toHexString(this.f10980c) + "\n" + this.d.toString();
    }
}
