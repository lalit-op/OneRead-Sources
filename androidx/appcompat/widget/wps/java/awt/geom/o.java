package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class o extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2634c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f2635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f2636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f2637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f2638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f2639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f2640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final double f2641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final double f2642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final double f2643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final double f2644n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final double f2645o;

    public o(double d, double d10, double d11, double d12, double d13, double d14, int i10) {
        super(i10);
        if (d12 < d10) {
            d12 = d10;
        } else if (d12 > d14) {
            d12 = d14;
        }
        this.f2633b = d;
        this.f2634c = d10;
        this.d = d11;
        this.f2635e = d12;
        this.f2636f = d13;
        this.f2637g = d14;
        this.f2638h = Math.min(Math.min(d, d13), d11);
        this.f2639i = Math.max(Math.max(d, d13), d11);
        this.f2640j = d;
        this.f2641k = ((d11 + d11) - d) - d;
        this.f2642l = ((d - d11) - d11) + d13;
        this.f2643m = d10;
        this.f2644n = ((d12 + d12) - d10) - d10;
        this.f2645o = ((d10 - d12) - d12) + d14;
    }

    public static void A(Vector vector, double d, double d10, double d11, double d12, double d13, double d14, int i10) {
        o oVar;
        if (d10 > d14) {
            oVar = new o(d13, d14, d11, d12, d, d10, -i10);
        } else if (d14 <= d10) {
            return;
        } else {
            oVar = new o(d, d10, d11, d12, d13, d14, i10);
        }
        vector.add(oVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    public static void B(Vector vector, double[] dArr, double d, double d10, double d11, double d12, double d13, double d14, int i10) {
        boolean z10;
        if (d10 > d12 || d12 > d14) {
            double d15 = d10 - d12;
            double d16 = (d14 - d12) + d15;
            if (d16 == 0.0d) {
                z10 = false;
            } else {
                double d17 = d15 / d16;
                if (d17 <= 0.0d || d17 >= 1.0d) {
                    z10 = false;
                } else {
                    dArr[0] = d17;
                    z10 = true;
                }
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            A(vector, d, d10, d11, d12, d13, d14, i10);
            return;
        }
        double d18 = dArr[0];
        dArr[0] = d;
        dArr[1] = d10;
        dArr[2] = d11;
        dArr[3] = d12;
        dArr[4] = d13;
        dArr[5] = d14;
        C(dArr, d18);
        int i11 = i10 != 1 ? 4 : 0;
        int i12 = 4 - i11;
        A(vector, dArr[i11], dArr[i11 + 1], dArr[i11 + 2], dArr[i11 + 3], dArr[i11 + 4], dArr[i11 + 5], i10);
        A(vector, dArr[i12], dArr[i12 + 1], dArr[i12 + 2], dArr[i12 + 3], dArr[i12 + 4], dArr[i12 + 5], i10);
    }

    public static void C(double[] dArr, double d) {
        double d10 = dArr[4];
        dArr[8] = d10;
        double d11 = dArr[5];
        dArr[9] = d11;
        double d12 = dArr[2];
        double d13 = dArr[3];
        double dA = a.i.a(d10, d12, d, d12);
        double dA2 = a.i.a(d11, d13, d, d13);
        double d14 = dArr[0];
        double d15 = dArr[1];
        double dA3 = a.i.a(d12, d14, d, d14);
        double dA4 = a.i.a(d13, d15, d, d15);
        double dA5 = a.i.a(dA, dA3, d, dA3);
        double dA6 = a.i.a(dA2, dA4, d, dA4);
        dArr[2] = dA3;
        dArr[3] = dA4;
        dArr[4] = dA5;
        dArr[5] = dA6;
        dArr[6] = dA;
        dArr[7] = dA2;
    }

    public static double z(double d, double d10, double d11, double d12) {
        double d13 = d10 - d;
        if (d12 == 0.0d) {
            double d14 = (-d13) / d11;
            if (d14 >= 0.0d && d14 <= 1.0d) {
                return d14;
            }
        } else {
            double d15 = (d11 * d11) - ((4.0d * d12) * d13);
            if (d15 >= 0.0d) {
                double dSqrt = Math.sqrt(d15);
                if (d11 < 0.0d) {
                    dSqrt = -dSqrt;
                }
                double d16 = (dSqrt + d11) / (-2.0d);
                double d17 = d16 / d12;
                if (d17 >= 0.0d && d17 <= 1.0d) {
                    return d17;
                }
                if (d16 != 0.0d) {
                    double d18 = d13 / d16;
                    if (d18 >= 0.0d && d18 <= 1.0d) {
                        return d18;
                    }
                }
            }
        }
        return 0.0d < (((d11 + d13) + d12) + d13) / 2.0d ? 0.0d : 1.0d;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double a(double d) {
        if (d <= this.f2634c) {
            return 0.0d;
        }
        if (d >= this.f2637g) {
            return 1.0d;
        }
        return z(d, this.f2643m, this.f2644n, this.f2645o);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double b(double d) {
        return (((this.f2642l * d) + this.f2641k) * d) + this.f2640j;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double c(double d) {
        if (d <= this.f2634c) {
            return this.f2633b;
        }
        return d >= this.f2637g ? this.f2636f : b(a(d));
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double d(double d) {
        return (((this.f2645o * d) + this.f2644n) * d) + this.f2643m;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final String f() {
        return "(" + this.d + ", " + this.f2635e + "), ";
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final void g(Rectangle2D.Double r10) {
        r10.add(this.f2633b, this.f2634c);
        double d = (-this.f2641k) / (this.f2642l * 2.0d);
        if (d > 0.0d && d < 1.0d) {
            r10.add(b(d), d(d));
        }
        r10.add(this.f2636f, this.f2637g);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final int j() {
        return 2;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final f k() {
        return new o(this.f2633b, this.f2634c, this.d, this.f2635e, this.f2636f, this.f2637g, -this.f2593a);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final int l(double[] dArr) {
        dArr[0] = this.d;
        dArr[1] = this.f2635e;
        if (this.f2593a == 1) {
            dArr[2] = this.f2636f;
            dArr[3] = this.f2637g;
        } else {
            dArr[2] = this.f2633b;
            dArr[3] = this.f2634c;
        }
        return 2;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final f m(double d, double d10, int i10) {
        double dZ;
        double d11 = this.f2637g;
        double d12 = this.f2634c;
        if (d > d12) {
            dZ = z(d, this.f2643m, this.f2644n, this.f2645o);
        } else {
            if (d10 >= d11) {
                return this.f2593a == i10 ? this : k();
            }
            dZ = 0.0d;
        }
        double dZ2 = d10 >= d11 ? 1.0d : z(d10, this.f2643m, this.f2644n, this.f2645o);
        int i11 = 0;
        double[] dArr = {this.f2633b, d12, this.d, this.f2635e, this.f2636f, d11, 0.0d, 0.0d, 0.0d, 0.0d};
        if (dZ2 < 1.0d) {
            C(dArr, dZ2);
        }
        if (dZ > 0.0d) {
            C(dArr, dZ / dZ2);
            i11 = 4;
        }
        return new o(dArr[i11 + 0], d, dArr[i11 + 2], dArr[i11 + 3], dArr[i11 + 4], d10, i10);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double n() {
        return this.f2593a == 1 ? this.f2633b : this.f2636f;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double o() {
        return this.f2593a == -1 ? this.f2633b : this.f2636f;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double p() {
        return this.f2639i;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double q() {
        return this.f2638h;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double r() {
        return this.f2633b;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double s() {
        return this.f2593a == 1 ? this.f2634c : this.f2637g;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double t() {
        return this.f2593a == -1 ? this.f2634c : this.f2637g;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double u() {
        return this.f2637g;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double v() {
        return this.f2634c;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double x(double d, double d10) {
        double d11 = (-this.f2641k) / (this.f2642l * 2.0d);
        return (d11 <= d || d11 >= d10) ? d10 : d11;
    }
}
