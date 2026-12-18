package androidx.appcompat.widget.wps.java.awt.geom;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f2594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f2595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f2596c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f2597e;

    public g(f fVar, double d, double d10, int i10) {
        this.f2594a = fVar;
        this.f2595b = d;
        this.f2596c = d10;
        this.d = i10;
        if (d < fVar.v() || this.f2596c > fVar.u()) {
            throw new InternalError("bad curvelink [" + this.f2595b + "=>" + this.f2596c + "] for " + fVar);
        }
    }

    public final f a() {
        double d = this.f2595b;
        f fVar = this.f2594a;
        if (d == fVar.v() && this.f2596c == fVar.u()) {
            return fVar.f2593a == this.d ? fVar : fVar.k();
        }
        return this.f2594a.m(this.f2595b, this.f2596c, this.d);
    }

    public final double b() {
        return this.f2594a.c(this.f2596c);
    }
}
