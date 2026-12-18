package f3;

/* JADX INFO: loaded from: classes.dex */
public final class s extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10965c;
    public final o0 d;

    public s() {
        super(39);
    }

    public s(int i10, o0 o0Var) {
        this();
        this.f10965c = i10;
        this.d = o0Var;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        dVar.f10542h[this.f10965c] = this.d;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new s((int) cVar.m(), new o0(cVar));
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  index: 0x" + Integer.toHexString(this.f10965c) + "\n" + this.d.toString();
    }
}
