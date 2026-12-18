package f3;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10887c;
    public final int d;

    public i1() {
        super(51);
    }

    public i1(int i10, int i11) {
        this();
        this.f10887c = i10;
        this.d = i11;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new i1((int) cVar.m(), (int) cVar.m());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  index: 0x" + Integer.toHexString(this.f10887c) + "\n  entries: " + this.d;
    }
}
