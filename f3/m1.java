package f3;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10909c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10911f;

    public m1() {
        super(32);
    }

    public m1(int i10, int i11, int i12, int i13) {
        this();
        this.f10909c = i10;
        this.d = i11;
        this.f10910e = i12;
        this.f10911f = i13;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new m1(cVar.readInt(), cVar.readInt(), cVar.readInt(), cVar.readInt());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  xNum: " + this.f10909c + "\n  xDenom: " + this.d + "\n  yNum: " + this.f10910e + "\n  yDenom: " + this.f10911f;
    }
}
