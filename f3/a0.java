package f3;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10839c;
    public final d0 d;

    public a0() {
        super(82);
    }

    public a0(int i10, d0 d0Var) {
        this();
        this.f10839c = i10;
        this.d = d0Var;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        dVar.f10542h[this.f10839c] = this.d;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new a0((int) cVar.m(), new d0(cVar));
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  index: 0x" + Integer.toHexString(this.f10839c) + "\n" + this.d.toString();
    }
}
