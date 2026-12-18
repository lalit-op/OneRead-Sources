package r2;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f15693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short f15694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f15695c;
    public d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p1.b f15696e;

    public final void a() {
        if (this.f15695c == null) {
            this.f15695c = new a();
        }
    }

    public final void b() {
        if (this.d == null) {
            this.d = new d();
        }
    }

    public final void c() {
        if (this.f15696e == null) {
            p1.b bVar = new p1.b();
            this.f15696e = bVar;
            bVar.f15138c = (byte) -1;
        }
    }

    public final short d() {
        b();
        return this.d.d.f15687a;
    }

    public final short e() {
        b();
        return this.d.f15690a.f15687a;
    }

    public final short f() {
        b();
        return this.d.f15692c.f15687a;
    }

    public final short g() {
        b();
        return this.d.f15691b.f15687a;
    }

    public final byte h() {
        c();
        return this.f15696e.f15138c;
    }

    public final short i() {
        a();
        return this.f15695c.f15684a;
    }

    public final short j() {
        a();
        return this.f15695c.d;
    }

    public final short k() {
        a();
        return this.f15695c.f15685b;
    }

    public final boolean l() {
        a();
        a aVar = this.f15695c;
        return aVar.f15686c || aVar.f15684a == 5 || aVar.f15685b == 3;
    }

    public final void m(boolean z10) {
        a();
        this.f15695c.f15686c = z10;
    }
}
