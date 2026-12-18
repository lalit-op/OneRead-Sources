package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class p extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2647c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f2648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f2649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f2650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f2651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f2652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f2653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final double f2654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final double f2655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final double f2656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final double f2657n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final double f2658o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final double f2659p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final double f2660q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final double f2661r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final double f2662s;
    public double t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public double f2663u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public double f2664v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public double f2665w;
    public double x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public double f2666y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10) {
        super(i10);
        double d17 = d16;
        double d18 = d12 < d10 ? d10 : d12;
        d17 = d14 <= d17 ? d14 : d17;
        this.f2646b = d;
        this.f2647c = d10;
        this.d = d11;
        this.f2648e = d18;
        this.f2649f = d13;
        this.f2650g = d17;
        this.f2651h = d15;
        this.f2652i = d16;
        double d19 = d18;
        this.f2653j = Math.min(Math.min(d, d15), Math.min(d11, d13));
        this.f2654k = Math.max(Math.max(d, d15), Math.max(d11, d13));
        this.f2655l = d;
        this.f2656m = (d11 - d) * 3.0d;
        double d20 = d13 - d11;
        this.f2657n = ((d20 - d11) + d) * 3.0d;
        this.f2658o = (d15 - (d20 * 3.0d)) - d;
        this.f2659p = d10;
        this.f2660q = (d19 - d10) * 3.0d;
        double d21 = d17 - d19;
        this.f2661r = ((d21 - d19) + d10) * 3.0d;
        this.f2662s = (d16 - (d21 * 3.0d)) - d10;
        this.f2666y = d10;
        this.f2665w = d10;
        this.f2663u = d10;
    }

    public static void A(Vector vector, double[] dArr, double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10) {
        int i11;
        double[] dArr2 = dArr;
        if (d10 > d12 || d12 > d14 || d14 > d16) {
            double d17 = d14 - d12;
            double d18 = d12 - d10;
            dArr2[0] = d18;
            dArr2[1] = (d17 - d18) * 2.0d;
            dArr2[2] = (((d16 - d14) - d17) - d17) + d18;
            int iA = r.a(dArr2, dArr2);
            i11 = 0;
            for (int i12 = 0; i12 < iA; i12++) {
                double d19 = dArr2[i12];
                if (d19 > 0.0d && d19 < 1.0d) {
                    if (i11 < i12) {
                        dArr2[i11] = d19;
                    }
                    i11++;
                }
            }
        } else {
            i11 = 0;
        }
        if (i11 == 0) {
            z(vector, d, d10, d11, d12, d13, d14, d15, d16, i10);
            return;
        }
        dArr2[3] = d;
        dArr2[4] = d10;
        dArr2[5] = d11;
        dArr2[6] = d12;
        dArr2[7] = d13;
        dArr2[8] = d14;
        dArr2[9] = d15;
        dArr2[10] = d16;
        double d20 = dArr2[0];
        if (i11 > 1) {
            double d21 = dArr2[1];
            if (d20 > d21) {
                dArr2[0] = d21;
                dArr2[1] = d20;
                d20 = d21;
            }
        }
        C(dArr2, 3, d20);
        if (i11 > 1) {
            C(dArr2, 9, (dArr2[1] - d20) / (1.0d - d20));
        }
        int i13 = i10;
        int i14 = i13 == -1 ? 3 + (i11 * 6) : 3;
        while (i11 >= 0) {
            int i15 = i14 + 6;
            int i16 = i13;
            z(vector, dArr2[i14 + 0], dArr2[i14 + 1], dArr2[i14 + 2], dArr2[i14 + 3], dArr2[i14 + 4], dArr2[i14 + 5], dArr2[i15], dArr2[i14 + 7], i10);
            i11--;
            i14 = i16 == 1 ? i15 : i14 - 6;
            i13 = i16;
            dArr2 = dArr;
        }
    }

    public static void C(double[] dArr, int i10, double d) {
        int i11 = i10 + 6;
        double d10 = dArr[i11];
        dArr[i10 + 12] = d10;
        int i12 = i10 + 7;
        double d11 = dArr[i12];
        dArr[i10 + 13] = d11;
        int i13 = i10 + 4;
        double d12 = dArr[i13];
        int i14 = i10 + 5;
        double d13 = dArr[i14];
        double dA = a.i.a(d10, d12, d, d12);
        double dA2 = a.i.a(d11, d13, d, d13);
        double d14 = dArr[i10 + 0];
        double d15 = dArr[i10 + 1];
        int i15 = i10 + 2;
        double d16 = dArr[i15];
        int i16 = i10 + 3;
        double d17 = dArr[i16];
        double dA3 = a.i.a(d16, d14, d, d14);
        double dA4 = a.i.a(d17, d15, d, d15);
        double dA5 = a.i.a(d12, d16, d, d16);
        double dA6 = a.i.a(d13, d17, d, d17);
        double dA7 = a.i.a(dA, dA5, d, dA5);
        double dA8 = a.i.a(dA2, dA6, d, dA6);
        double dA9 = a.i.a(dA5, dA3, d, dA3);
        double dA10 = a.i.a(dA6, dA4, d, dA4);
        dArr[i15] = dA3;
        dArr[i16] = dA4;
        dArr[i13] = dA9;
        dArr[i14] = dA10;
        dArr[i11] = a.i.a(dA7, dA9, d, dA9);
        dArr[i12] = a.i.a(dA8, dA10, d, dA10);
        dArr[i10 + 8] = dA7;
        dArr[i10 + 9] = dA8;
        dArr[i10 + 10] = dA;
        dArr[i10 + 11] = dA2;
    }

    public static void z(Vector vector, double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10) {
        p pVar;
        if (d10 > d16) {
            pVar = new p(d15, d16, d13, d14, d11, d12, d, d10, -i10);
        } else if (d16 <= d10) {
            return;
        } else {
            pVar = new p(d, d10, d11, d12, d13, d14, d15, d16, i10);
        }
        vector.add(pVar);
    }

    public final double B(double d, double d10) {
        double d11;
        double d12;
        double d13 = d10;
        if (d13 < -0.1d || d13 > 1.1d) {
            return -1.0d;
        }
        double d14 = d(d13);
        if (d14 < d) {
            d12 = d13;
            d11 = 1.0d;
        } else {
            d11 = d13;
            d12 = 0.0d;
        }
        boolean z10 = true;
        while (d14 != d) {
            if (z10) {
                double d15 = (((this.f2661r * 2.0d) + (this.f2662s * 3.0d * d13)) * d13) + this.f2660q;
                if (d15 != 0.0d) {
                    double d16 = ((d - d14) / d15) + d13;
                    if (d16 != d13 && d16 > d12 && d16 < d11) {
                        d13 = d16;
                    }
                }
                z10 = false;
            } else {
                double d17 = (d12 + d11) / 2.0d;
                if (d17 == d12 || d17 == d11) {
                    break;
                }
                d13 = d17;
            }
            d14 = d(d13);
            if (d14 >= d) {
                if (d14 <= d) {
                    break;
                }
                d11 = d13;
            } else {
                d12 = d13;
            }
        }
        if (d13 > 1.0d) {
            return -1.0d;
        }
        return d13;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x0111  */
    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double a(double d) {
        double dCos;
        double dB;
        double d10;
        double d11;
        if (d <= this.f2647c) {
            return 0.0d;
        }
        double d12 = 1.0d;
        if (d >= this.f2652i) {
            return 1.0d;
        }
        if (d == this.f2663u) {
            return this.t;
        }
        if (d == this.f2665w) {
            return this.f2664v;
        }
        if (d == this.f2666y) {
            return this.x;
        }
        double d13 = this.f2662s;
        if (d13 == 0.0d) {
            return o.z(d, this.f2659p, this.f2660q, this.f2661r);
        }
        double d14 = this.f2661r / d13;
        double d15 = this.f2660q / d13;
        double d16 = (this.f2659p - d) / d13;
        double d17 = ((d14 * d14) - (d15 * 3.0d)) / 9.0d;
        double d18 = ((d16 * 27.0d) + ((((d14 * 2.0d) * d14) * d14) - ((9.0d * d14) * d15))) / 54.0d;
        double d19 = d18 * d18;
        double d20 = d17 * d17 * d17;
        double d21 = d14 / 3.0d;
        if (d19 < d20) {
            double dAcos = Math.acos(d18 / Math.sqrt(d20));
            double dSqrt = Math.sqrt(d17) * (-2.0d);
            dB = B(d, (Math.cos(dAcos / 3.0d) * dSqrt) - d21);
            if (dB < 0.0d) {
                dB = B(d, (Math.cos((dAcos + 6.283185307179586d) / 3.0d) * dSqrt) - d21);
            }
            if (dB < 0.0d) {
                dCos = Math.cos((dAcos - 6.283185307179586d) / 3.0d) * dSqrt;
            }
            if (dB < 0.0d) {
                d10 = 0.0d;
                while (true) {
                    d11 = (d10 + d12) / 2.0d;
                    if (d11 != d10 && d11 != d12) {
                        double d22 = d(d11);
                        if (d22 >= d) {
                            if (d22 <= d) {
                                break;
                            }
                            d12 = d11;
                        } else {
                            d10 = d11;
                        }
                    } else {
                        break;
                    }
                }
                dB = d11;
            }
            if (dB >= 0.0d) {
                this.x = this.f2664v;
                this.f2666y = this.f2665w;
                this.f2664v = this.t;
                this.f2665w = this.f2663u;
                this.t = dB;
                this.f2663u = d;
            }
            return dB;
        }
        boolean z10 = d18 < 0.0d;
        double dSqrt2 = Math.sqrt(d19 - d20);
        if (z10) {
            d18 = -d18;
        }
        double dPow = Math.pow(d18 + dSqrt2, 0.3333333333333333d);
        if (!z10) {
            dPow = -dPow;
        }
        dCos = dPow + (dPow == 0.0d ? 0.0d : d17 / dPow);
        dB = B(d, dCos - d21);
        if (dB < 0.0d) {
            d10 = 0.0d;
            while (true) {
                d11 = (d10 + d12) / 2.0d;
                if (d11 != d10) {
                    break;
                }
                break;
                break;
            }
            dB = d11;
        }
        if (dB >= 0.0d) {
            this.x = this.f2664v;
            this.f2666y = this.f2665w;
            this.f2664v = this.t;
            this.f2665w = this.f2663u;
            this.t = dB;
            this.f2663u = d;
        }
        return dB;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double b(double d) {
        return (((((this.f2658o * d) + this.f2657n) * d) + this.f2656m) * d) + this.f2655l;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double c(double d) {
        if (d <= this.f2647c) {
            return this.f2646b;
        }
        return d >= this.f2652i ? this.f2651h : b(a(d));
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double d(double d) {
        return (((((this.f2662s * d) + this.f2661r) * d) + this.f2660q) * d) + this.f2659p;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final String f() {
        StringBuilder sb2 = new StringBuilder("(");
        double d = this.d;
        double d10 = this.f2649f;
        int i10 = this.f2593a;
        sb2.append(i10 == 1 ? d : d10);
        sb2.append(", ");
        double d11 = this.f2648e;
        double d12 = this.f2650g;
        sb2.append(i10 == 1 ? d11 : d12);
        sb2.append("), (");
        if (i10 != -1) {
            d = d10;
        }
        sb2.append(d);
        sb2.append(", ");
        if (i10 != -1) {
            d11 = d12;
        }
        sb2.append(d11);
        sb2.append("), ");
        return sb2.toString();
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final void g(Rectangle2D.Double r10) {
        r10.add(this.f2646b, this.f2647c);
        double[] dArr = {this.f2656m, this.f2657n * 2.0d, this.f2658o * 3.0d};
        int iA = r.a(dArr, dArr);
        for (int i10 = 0; i10 < iA; i10++) {
            double d = dArr[i10];
            if (d > 0.0d && d < 1.0d) {
                r10.add(b(d), d(d));
            }
        }
        r10.add(this.f2651h, this.f2652i);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final int j() {
        return 3;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final f k() {
        return new p(this.f2646b, this.f2647c, this.d, this.f2648e, this.f2649f, this.f2650g, this.f2651h, this.f2652i, -this.f2593a);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final int l(double[] dArr) {
        double d = this.f2648e;
        double d10 = this.d;
        double d11 = this.f2650g;
        double d12 = this.f2649f;
        if (this.f2593a == 1) {
            dArr[0] = d10;
            dArr[1] = d;
            dArr[2] = d12;
            dArr[3] = d11;
            dArr[4] = this.f2651h;
            dArr[5] = this.f2652i;
        } else {
            dArr[0] = d12;
            dArr[1] = d11;
            dArr[2] = d10;
            dArr[3] = d;
            dArr[4] = this.f2646b;
            dArr[5] = this.f2647c;
        }
        return 3;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final f m(double d, double d10, int i10) {
        int i11;
        double d11 = this.f2652i;
        double d12 = this.f2647c;
        if (d <= d12 && d10 >= d11) {
            return this.f2593a == i10 ? this : k();
        }
        double dA = a(d);
        double dA2 = a(d10);
        double[] dArr = {this.f2646b, d12, this.d, this.f2648e, this.f2649f, this.f2650g, this.f2651h, d11, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
        if (dA <= dA2) {
            dA = dA2;
            dA2 = dA;
        }
        if (dA < 1.0d) {
            C(dArr, 0, dA);
        }
        if (dA2 <= 0.0d) {
            i11 = 0;
        } else {
            C(dArr, 0, dA2 / dA);
            i11 = 6;
        }
        return new p(dArr[i11 + 0], d, dArr[i11 + 2], dArr[i11 + 3], dArr[i11 + 4], dArr[i11 + 5], dArr[i11 + 6], d10, i10);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double n() {
        return this.f2593a == 1 ? this.f2646b : this.f2651h;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double o() {
        return this.f2593a == -1 ? this.f2646b : this.f2651h;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double p() {
        return this.f2654k;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double q() {
        return this.f2653j;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double r() {
        return this.f2646b;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double s() {
        return this.f2593a == 1 ? this.f2647c : this.f2652i;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double t() {
        return this.f2593a == -1 ? this.f2647c : this.f2652i;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double u() {
        return this.f2652i;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double v() {
        return this.f2647c;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.f
    public final double x(double d, double d10) {
        double[] dArr = {this.f2656m, this.f2657n * 2.0d, this.f2658o * 3.0d};
        int iA = r.a(dArr, dArr);
        for (int i10 = 0; i10 < iA; i10++) {
            double d11 = dArr[i10];
            if (d11 > d && d11 < d10) {
                d10 = d11;
            }
        }
        return d10;
    }
}
