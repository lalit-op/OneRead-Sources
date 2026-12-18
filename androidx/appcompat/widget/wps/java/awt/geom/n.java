package androidx.appcompat.widget.wps.java.awt.geom;

/* JADX INFO: loaded from: classes.dex */
public final class n extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2629c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f2630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f2631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f2632g;

    public n(double d, double d10, double d11, double d12, int i10) {
        super(i10);
        this.f2628b = d;
        this.f2629c = d10;
        this.d = d11;
        this.f2630e = d12;
        if (d < d11) {
            this.f2631f = d;
            this.f2632g = d11;
        } else {
            this.f2631f = d11;
            this.f2632g = d;
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double a(double d) {
        double d10 = this.f2629c;
        if (d <= d10) {
            return 0.0d;
        }
        double d11 = this.f2630e;
        if (d >= d11) {
            return 1.0d;
        }
        return (d - d10) / (d11 - d10);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double b(double d) {
        double d10 = this.d;
        double d11 = this.f2628b;
        return a.i.a(d10, d11, d, d11);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double c(double d) {
        double d10 = this.f2628b;
        double d11 = this.d;
        if (d10 != d11) {
            double d12 = this.f2629c;
            if (d > d12) {
                double d13 = this.f2630e;
                if (d >= d13) {
                    return d11;
                }
                return (((d11 - d10) * (d - d12)) / (d13 - d12)) + d10;
            }
        }
        return d10;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double d(double d) {
        double d10 = this.f2630e;
        double d11 = this.f2629c;
        return a.i.a(d10, d11, d, d11);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final int e(f fVar, double[] dArr) {
        double dMax;
        if (!(fVar instanceof n)) {
            return super.e(fVar, dArr);
        }
        n nVar = (n) fVar;
        double d = dArr[1];
        if (d <= dArr[0]) {
            throw new InternalError("yrange already screwed up...");
        }
        double d10 = this.f2630e;
        double dMin = Math.min(Math.min(d, d10), nVar.f2630e);
        dArr[1] = dMin;
        double d11 = dArr[0];
        if (dMin <= d11) {
            throw new InternalError("backstepping from " + dArr[0] + " to " + dArr[1]);
        }
        double d12 = this.f2632g;
        double d13 = nVar.f2631f;
        double d14 = this.f2631f;
        double d15 = nVar.f2632g;
        if (d12 <= d13) {
            return d14 == d15 ? 0 : -1;
        }
        if (d14 >= d15) {
            return 1;
        }
        double d16 = this.d;
        double d17 = this.f2628b;
        double d18 = d16 - d17;
        double d19 = this.f2629c;
        double d20 = d10 - d19;
        double d21 = nVar.d;
        double d22 = nVar.f2628b;
        double d23 = d21 - d22;
        double d24 = nVar.f2630e;
        double d25 = nVar.f2629c;
        double d26 = d24 - d25;
        double d27 = (d23 * d20) - (d18 * d26);
        if (d27 != 0.0d) {
            double d28 = (((d23 * d25) * d20) + ((((d17 - d22) * d20) * d26) - ((d18 * d19) * d26))) / d27;
            if (d28 <= d11) {
                dMax = Math.min(d10, d24);
            } else {
                if (d28 < dMin) {
                    dArr[1] = d28;
                }
                dMax = Math.max(d19, d25);
            }
        } else {
            dMax = Math.max(d19, d25);
        }
        double dC = c(dMax);
        double dC2 = nVar.c(dMax);
        if (dC < dC2) {
            return -1;
        }
        return dC > dC2 ? 1 : 0;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final void g(Rectangle2D.Double r10) {
        r10.add(this.f2628b, this.f2629c);
        r10.add(this.d, this.f2630e);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final int j() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final f k() {
        return new n(this.f2628b, this.f2629c, this.d, this.f2630e, -this.f2593a);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final int l(double[] dArr) {
        if (this.f2593a == 1) {
            dArr[0] = this.d;
            dArr[1] = this.f2630e;
        } else {
            dArr[0] = this.f2628b;
            dArr[1] = this.f2629c;
        }
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final f m(double d, double d10, int i10) {
        double d11 = this.f2630e;
        double d12 = this.f2629c;
        if (d == d12 && d10 == d11) {
            return this.f2593a == i10 ? this : k();
        }
        double d13 = this.f2628b;
        double d14 = this.d;
        if (d13 == d14) {
            return new n(d13, d, d14, d10, i10);
        }
        double d15 = d13 - d14;
        double d16 = d12 - d11;
        return new n((((d - d12) * d15) / d16) + d13, d, (((d10 - d12) * d15) / d16) + d13, d10, i10);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double n() {
        return this.f2593a == 1 ? this.f2628b : this.d;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double o() {
        return this.f2593a == -1 ? this.f2628b : this.d;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double p() {
        return this.f2632g;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double q() {
        return this.f2631f;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double r() {
        return this.f2628b;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double s() {
        return this.f2593a == 1 ? this.f2629c : this.f2630e;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double t() {
        return this.f2593a == -1 ? this.f2629c : this.f2630e;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double u() {
        return this.f2630e;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double v() {
        return this.f2629c;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double x(double d, double d10) {
        return d10;
    }
}
