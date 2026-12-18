package u3;

import a.i;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f16416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0202a[] f16417b;

    /* JADX INFO: renamed from: u3.a$a, reason: collision with other inner class name */
    public static class C0202a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final double[] f16418s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final double[] f16419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f16420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final double f16421c;
        public final double d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final double f16422e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final double f16423f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final double f16424g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final double f16425h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final double f16426i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final double f16427j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final double f16428k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final double f16429l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final double f16430m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final double f16431n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public double f16432o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public double f16433p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final boolean f16434q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final boolean f16435r;

        public C0202a(double d, double d10, double d11, double d12, double d13, double d14, int i10) {
            double[] dArr;
            double dHypot;
            double d15 = d11;
            this.f16435r = false;
            boolean z10 = i10 == 1;
            this.f16434q = z10;
            this.f16421c = d;
            this.d = d10;
            double d16 = 1.0d / (d10 - d);
            this.f16426i = d16;
            if (3 == i10) {
                this.f16435r = true;
            }
            double d17 = d13 - d15;
            double d18 = d14 - d12;
            if (this.f16435r || Math.abs(d17) < 0.001d || Math.abs(d18) < 0.001d) {
                this.f16435r = true;
                this.f16422e = d15;
                this.f16423f = d13;
                this.f16424g = d12;
                this.f16425h = d14;
                double dHypot2 = Math.hypot(d18, d17);
                this.f16420b = dHypot2;
                this.f16431n = dHypot2 * d16;
                this.f16429l = d17 / (d10 - d);
                this.f16430m = d18 / (d10 - d);
                return;
            }
            this.f16419a = new double[101];
            boolean z11 = z10;
            this.f16427j = ((double) (z10 ? -1 : 1)) * d17;
            this.f16428k = d18 * ((double) (z11 ? 1 : -1));
            this.f16429l = z11 ? d13 : d15;
            this.f16430m = z11 ? d12 : d14;
            double d19 = d12 - d14;
            int i11 = 0;
            double d20 = 0.0d;
            double d21 = 0.0d;
            double d22 = 0.0d;
            while (true) {
                dArr = f16418s;
                if (i11 >= 91) {
                    break;
                }
                double d23 = d20;
                double radians = Math.toRadians((((double) i11) * 90.0d) / ((double) 90));
                double dSin = Math.sin(radians) * d17;
                double dCos = Math.cos(radians) * d19;
                if (i11 > 0) {
                    dHypot = Math.hypot(dSin - d21, dCos - d22) + d23;
                    dArr[i11] = dHypot;
                } else {
                    dHypot = d23;
                }
                i11++;
                d22 = dCos;
                d20 = dHypot;
                d21 = dSin;
            }
            double d24 = d20;
            this.f16420b = d24;
            for (int i12 = 0; i12 < 91; i12++) {
                dArr[i12] = dArr[i12] / d24;
            }
            int i13 = 0;
            while (true) {
                double[] dArr2 = this.f16419a;
                if (i13 >= dArr2.length) {
                    this.f16431n = this.f16420b * this.f16426i;
                    return;
                }
                double length = ((double) i13) / ((double) (dArr2.length - 1));
                int iBinarySearch = Arrays.binarySearch(dArr, length);
                if (iBinarySearch >= 0) {
                    dArr2[i13] = iBinarySearch / 90;
                } else if (iBinarySearch == -1) {
                    dArr2[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double d25 = dArr[i15];
                    dArr2[i13] = (((length - d25) / (dArr[i14 - 1] - d25)) + ((double) i15)) / ((double) 90);
                }
                i13++;
            }
        }

        public final double a() {
            double d = this.f16427j * this.f16433p;
            double d10 = (-this.f16428k) * this.f16432o;
            double dHypot = this.f16431n / Math.hypot(d, d10);
            return this.f16434q ? (-d10) * dHypot : d10 * dHypot;
        }

        public final void b(double d) {
            double d10 = (this.f16434q ? this.d - d : d - this.f16421c) * this.f16426i;
            double dA = 0.0d;
            if (d10 > 0.0d) {
                dA = 1.0d;
                if (d10 < 1.0d) {
                    double[] dArr = this.f16419a;
                    double length = d10 * ((double) (dArr.length - 1));
                    int i10 = (int) length;
                    double d11 = dArr[i10];
                    dA = i.a(dArr[i10 + 1], d11, length - ((double) i10), d11);
                }
            }
            double d12 = dA * 1.5707963267948966d;
            this.f16432o = Math.sin(d12);
            this.f16433p = Math.cos(d12);
        }
    }

    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f16416a = dArr;
        this.f16417b = new C0202a[dArr.length - 1];
        int i10 = 0;
        int i11 = 1;
        int i12 = 1;
        while (true) {
            C0202a[] c0202aArr = this.f16417b;
            if (i10 >= c0202aArr.length) {
                return;
            }
            int i13 = iArr[i10];
            if (i13 == 0) {
                i12 = 3;
            } else if (i13 == 1) {
                i11 = 1;
                i12 = 1;
            } else if (i13 == 2) {
                i11 = 2;
                i12 = 2;
            } else if (i13 == 3) {
                i11 = i11 == 1 ? 2 : 1;
                i12 = i11;
            }
            double d = dArr[i10];
            int i14 = i10 + 1;
            double d10 = dArr[i14];
            double[] dArr3 = dArr2[i10];
            double d11 = dArr3[0];
            double d12 = dArr3[1];
            double[] dArr4 = dArr2[i14];
            c0202aArr[i10] = new C0202a(d, d10, d11, d12, dArr4[0], dArr4[1], i12);
            i10 = i14;
        }
    }

    @Override // u3.b
    public final double b(double d) {
        C0202a[] c0202aArr = this.f16417b;
        double d10 = c0202aArr[0].f16421c;
        if (d < d10) {
            d = d10;
        } else if (d > c0202aArr[c0202aArr.length - 1].d) {
            d = c0202aArr[c0202aArr.length - 1].d;
        }
        for (int i10 = 0; i10 < c0202aArr.length; i10++) {
            C0202a c0202a = c0202aArr[i10];
            if (d <= c0202a.d) {
                if (!c0202a.f16435r) {
                    c0202a.b(d);
                    C0202a c0202a2 = c0202aArr[i10];
                    return (c0202a2.f16427j * c0202a2.f16432o) + c0202a2.f16429l;
                }
                double d11 = (d - c0202a.f16421c) * c0202a.f16426i;
                double d12 = c0202a.f16423f;
                double d13 = c0202a.f16422e;
                return i.a(d12, d13, d11, d13);
            }
        }
        return Double.NaN;
    }

    @Override // u3.b
    public final void c(double d, double[] dArr) {
        C0202a[] c0202aArr = this.f16417b;
        double d10 = c0202aArr[0].f16421c;
        if (d >= d10) {
            d10 = d;
        }
        if (d10 > c0202aArr[c0202aArr.length - 1].d) {
            d10 = c0202aArr[c0202aArr.length - 1].d;
        }
        for (int i10 = 0; i10 < c0202aArr.length; i10++) {
            C0202a c0202a = c0202aArr[i10];
            if (d10 <= c0202a.d) {
                if (!c0202a.f16435r) {
                    c0202a.b(d10);
                    C0202a c0202a2 = c0202aArr[i10];
                    dArr[0] = (c0202a2.f16427j * c0202a2.f16432o) + c0202a2.f16429l;
                    dArr[1] = (c0202a2.f16428k * c0202a2.f16433p) + c0202a2.f16430m;
                    return;
                }
                double d11 = c0202a.f16421c;
                double d12 = c0202a.f16426i;
                double d13 = c0202a.f16423f;
                double d14 = c0202a.f16422e;
                dArr[0] = i.a(d13, d14, (d10 - d11) * d12, d14);
                double d15 = c0202a.f16425h;
                double d16 = c0202a.f16424g;
                dArr[1] = i.a(d15, d16, (d10 - d11) * d12, d16);
                return;
            }
        }
    }

    @Override // u3.b
    public final void d(double d, float[] fArr) {
        C0202a[] c0202aArr = this.f16417b;
        double d10 = c0202aArr[0].f16421c;
        if (d >= d10) {
            d10 = d > c0202aArr[c0202aArr.length + (-1)].d ? c0202aArr[c0202aArr.length - 1].d : d;
        }
        for (int i10 = 0; i10 < c0202aArr.length; i10++) {
            C0202a c0202a = c0202aArr[i10];
            if (d10 <= c0202a.d) {
                if (!c0202a.f16435r) {
                    c0202a.b(d10);
                    C0202a c0202a2 = c0202aArr[i10];
                    fArr[0] = (float) ((c0202a2.f16427j * c0202a2.f16432o) + c0202a2.f16429l);
                    fArr[1] = (float) ((c0202a2.f16428k * c0202a2.f16433p) + c0202a2.f16430m);
                    return;
                }
                double d11 = c0202a.f16421c;
                double d12 = c0202a.f16426i;
                double d13 = c0202a.f16423f;
                double d14 = c0202a.f16422e;
                fArr[0] = (float) i.a(d13, d14, (d10 - d11) * d12, d14);
                double d15 = c0202a.f16425h;
                double d16 = c0202a.f16424g;
                fArr[1] = (float) i.a(d15, d16, (d10 - d11) * d12, d16);
                return;
            }
        }
    }

    @Override // u3.b
    public final double e(double d) {
        C0202a[] c0202aArr = this.f16417b;
        double d10 = c0202aArr[0].f16421c;
        if (d < d10) {
            d = d10;
        }
        if (d > c0202aArr[c0202aArr.length - 1].d) {
            d = c0202aArr[c0202aArr.length - 1].d;
        }
        for (int i10 = 0; i10 < c0202aArr.length; i10++) {
            C0202a c0202a = c0202aArr[i10];
            if (d <= c0202a.d) {
                if (c0202a.f16435r) {
                    return c0202a.f16429l;
                }
                c0202a.b(d);
                C0202a c0202a2 = c0202aArr[i10];
                double d11 = c0202a2.f16427j * c0202a2.f16433p;
                double dHypot = c0202a2.f16431n / Math.hypot(d11, (-c0202a2.f16428k) * c0202a2.f16432o);
                if (c0202a2.f16434q) {
                    d11 = -d11;
                }
                return d11 * dHypot;
            }
        }
        return Double.NaN;
    }

    @Override // u3.b
    public final void f(double d, double[] dArr) {
        C0202a[] c0202aArr = this.f16417b;
        double d10 = c0202aArr[0].f16421c;
        if (d < d10) {
            d = d10;
        } else if (d > c0202aArr[c0202aArr.length - 1].d) {
            d = c0202aArr[c0202aArr.length - 1].d;
        }
        for (int i10 = 0; i10 < c0202aArr.length; i10++) {
            C0202a c0202a = c0202aArr[i10];
            if (d <= c0202a.d) {
                if (c0202a.f16435r) {
                    dArr[0] = c0202a.f16429l;
                    dArr[1] = c0202a.f16430m;
                    return;
                }
                c0202a.b(d);
                C0202a c0202a2 = c0202aArr[i10];
                double d11 = c0202a2.f16427j * c0202a2.f16433p;
                double dHypot = c0202a2.f16431n / Math.hypot(d11, (-c0202a2.f16428k) * c0202a2.f16432o);
                if (c0202a2.f16434q) {
                    d11 = -d11;
                }
                dArr[0] = d11 * dHypot;
                dArr[1] = c0202aArr[i10].a();
                return;
            }
        }
    }

    @Override // u3.b
    public final double[] g() {
        return this.f16416a;
    }
}
