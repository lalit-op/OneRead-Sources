package f3;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10981c;

    public u1() {
        super(22);
    }

    public u1(int i10) {
        this();
        this.f10981c = i10;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        dVar.f10546l = this.f10981c;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new u1((int) cVar.m());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  mode: " + this.f10981c;
    }
}
