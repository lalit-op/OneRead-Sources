package androidx.appcompat.widget.wps.java.awt.geom;

import java.io.PrintStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2593a;

    public f(int i10) {
        this.f2593a = i10;
    }

    public static boolean h(double d, double d10) {
        return Math.abs(d - d10) < Math.max(Math.abs(d), Math.abs(d10)) * 1.0E-10d;
    }

    public static void w(Vector vector, double d, double d10, double d11, double d12) {
        n nVar;
        if (d10 < d12) {
            nVar = new n(d, d10, d11, d12, 1);
        } else if (d10 <= d12) {
            return;
        } else {
            nVar = new n(d11, d12, d, d10, -1);
        }
        vector.add(nVar);
    }

    public abstract double a(double d);

    public abstract double b(double d);

    public abstract double c(double d);

    public abstract double d(double d);

    public int e(f fVar, double[] dArr) {
        double d;
        double d10;
        double d11;
        f fVar2 = this;
        double d12 = dArr[0];
        double dMin = Math.min(Math.min(dArr[1], u()), fVar.u());
        String str = "=>";
        if (dMin <= dArr[0]) {
            System.err.println("this == " + fVar2);
            System.err.println("that == " + fVar);
            System.out.println("target range = " + dArr[0] + "=>" + dArr[1]);
            throw new InternalError("backstepping from " + dArr[0] + " to " + dMin);
        }
        dArr[1] = dMin;
        double dP = p();
        double dQ = fVar.q();
        double dQ2 = q();
        double dP2 = fVar.p();
        if (dP <= dQ) {
            return dQ2 == dP2 ? 0 : -1;
        }
        if (dQ2 >= dP2) {
            return 1;
        }
        double dA = fVar2.a(d12);
        double d13 = fVar2.d(dA);
        if (d13 < d12) {
            dA = fVar2.y(dA, d12);
            d13 = fVar2.d(dA);
        }
        double dA2 = fVar2.a(dMin);
        if (fVar2.d(dA2) < d12) {
            fVar2.d(dA2);
            dA2 = fVar2.y(dA2, d12);
        }
        double d14 = dA2;
        double dA3 = fVar.a(d12);
        double d15 = fVar.d(dA3);
        if (d15 < d12) {
            dA3 = fVar.y(dA3, d12);
            d15 = fVar.d(dA3);
        }
        double d16 = d13;
        double dA4 = fVar.a(dMin);
        if (fVar.d(dA4) < d12) {
            fVar.d(dA4);
            dA4 = fVar.y(dA4, d12);
        }
        double d17 = dA4;
        double dB = fVar2.b(dA);
        double d18 = dA;
        double dB2 = fVar.b(dA3);
        double d19 = dA3;
        double d20 = d14;
        double dMax = Math.max(Math.max(Math.abs(d12), Math.abs(dMin)) * 1.0E-14d, 1.0E-300d);
        if (h(dB, dB2)) {
            double dMin2 = Math.min(1.0E13d * dMax, (dMin - d12) * 0.1d);
            double d21 = d12 + dMax;
            double d22 = dMax;
            while (true) {
                d = dB;
                if (d21 > dMin) {
                    d10 = dMax;
                    break;
                }
                d10 = dMax;
                if (h(fVar2.c(d21), fVar.c(d21))) {
                    d22 *= 2.0d;
                    if (d22 > dMin2) {
                        d22 = dMin2;
                    }
                    d21 += d22;
                    dB = d;
                    dMax = d10;
                } else {
                    d21 -= d22;
                    while (true) {
                        d22 /= 2.0d;
                        double d23 = d21 + d22;
                        if (d23 <= d21) {
                            break;
                        }
                        if (h(fVar2.c(d23), fVar.c(d23))) {
                            d21 = d23;
                        }
                    }
                }
            }
            if (d21 > d12) {
                if (d21 < dMin) {
                    dArr[1] = d21;
                }
                return 0;
            }
        } else {
            d = dB;
            d10 = dMax;
        }
        if (d10 <= 0.0d) {
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder("ymin = ");
            d11 = d10;
            sb2.append(d11);
            printStream.println(sb2.toString());
        } else {
            d11 = d10;
        }
        double d24 = d15;
        double d25 = d16;
        double d26 = d18;
        double d27 = d19;
        double d28 = d;
        while (d26 < d20 && d27 < d17) {
            double d29 = d25;
            double d30 = d20;
            double dX = fVar2.x(d26, d30);
            double dB3 = fVar2.b(dX);
            double d31 = d26;
            double d32 = fVar2.d(dX);
            double d33 = d17;
            String str2 = str;
            double dX2 = fVar.x(d27, d33);
            double dB4 = fVar.b(dX2);
            double d34 = d27;
            double d35 = fVar.d(dX2);
            double d36 = d24;
            double d37 = d11;
            try {
                if (i(fVar, dArr, d11, 0, 0, d31, d28, d29, dX, dB3, d32, d34, dB2, d36, dX2, dB4, d35)) {
                    break;
                }
                if (d32 < d35) {
                    if (d32 > dArr[0]) {
                        if (d32 >= dArr[1]) {
                            break;
                        }
                        dArr[1] = d32;
                        break;
                    }
                    d25 = d32;
                    d28 = dB3;
                    d24 = d36;
                    d27 = d34;
                    d26 = dX;
                    fVar2 = this;
                    d17 = d33;
                    d20 = d30;
                    d11 = d37;
                    str = str2;
                } else {
                    if (d35 > dArr[0]) {
                        if (d35 >= dArr[1]) {
                            break;
                        }
                        dArr[1] = d35;
                        break;
                    }
                    d24 = d35;
                    dB2 = dB4;
                    d25 = d29;
                    d26 = d31;
                    d27 = dX2;
                    fVar2 = this;
                    d17 = d33;
                    d20 = d30;
                    d11 = d37;
                    str = str2;
                }
            } catch (Throwable th2) {
                System.err.println("Error: " + th2);
                System.err.println("y range was " + dArr[0] + str2 + dArr[1]);
                System.err.println("s y range is " + d29 + str2 + d32);
                System.err.println("t y range is " + d36 + str2 + d35);
                PrintStream printStream2 = System.err;
                StringBuilder sb3 = new StringBuilder("ymin is ");
                sb3.append(d37);
                printStream2.println(sb3.toString());
                return 0;
            }
        }
        double d38 = (dArr[0] + dArr[1]) / 2.0d;
        double dC = c(d38);
        double dC2 = fVar.c(d38);
        if (dC < dC2) {
            return -1;
        }
        return dC > dC2 ? 1 : 0;
    }

    public String f() {
        return "";
    }

    public abstract void g(Rectangle2D.Double r3);

    public final boolean i(f fVar, double[] dArr, double d, int i10, int i11, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, double d20, double d21) {
        double d22;
        double d23;
        double d24;
        if (d12 > d21 || d18 > d15) {
            return false;
        }
        if (Math.min(d11, d14) > Math.max(d17, d20) || Math.max(d11, d14) < Math.min(d17, d20)) {
            return false;
        }
        double d25 = d13 - d10;
        if (d25 > 0.001d) {
            double d26 = (d10 + d13) / 2.0d;
            double dB = b(d26);
            double d27 = d(d26);
            if (d26 == d10 || d26 == d13) {
                System.out.println("s0 = " + d10);
                System.out.println("s1 = " + d13);
                throw new InternalError("no s progress!");
            }
            if (d19 - d16 > 0.001d) {
                double d28 = (d16 + d19) / 2.0d;
                double dB2 = fVar.b(d28);
                double d29 = fVar.d(d28);
                if (d28 == d16 || d28 == d19) {
                    System.out.println("t0 = " + d16);
                    System.out.println("t1 = " + d19);
                    throw new InternalError("no t progress!");
                }
                if (d27 < d18 || d29 < d12) {
                    d23 = d26;
                    d24 = d28;
                } else {
                    d23 = d26;
                    d24 = d28;
                    if (i(fVar, dArr, d, i10 + 1, i11 + 1, d10, d11, d12, d23, dB, d27, d16, d17, d18, d24, dB2, d29)) {
                        return true;
                    }
                }
                if (d27 >= d29 && i(fVar, dArr, d, i10 + 1, i11 + 1, d10, d11, d12, d23, dB, d27, d24, dB2, d29, d19, d20, d21)) {
                    return true;
                }
                if (d29 >= d27 && i(fVar, dArr, d, i10 + 1, i11 + 1, d23, dB, d27, d13, d14, d15, d16, d17, d18, d24, dB2, d29)) {
                    return true;
                }
                if (d15 >= d29 && d21 >= d27 && i(fVar, dArr, d, i10 + 1, i11 + 1, d23, dB, d27, d13, d14, d15, d24, dB2, d29, d19, d20, d21)) {
                    return true;
                }
            } else {
                if (d27 >= d18 && i(fVar, dArr, d, i10 + 1, i11, d10, d11, d12, d26, dB, d27, d16, d17, d18, d19, d20, d21)) {
                    return true;
                }
                if (d21 >= d27 && i(fVar, dArr, d, i10 + 1, i11, d26, dB, d27, d13, d14, d15, d16, d17, d18, d19, d20, d21)) {
                    return true;
                }
            }
        } else {
            double d30 = d19 - d16;
            if (d30 <= 0.001d) {
                double d31 = d14 - d11;
                double d32 = d15 - d12;
                double d33 = d20 - d17;
                double d34 = d21 - d18;
                double d35 = d17 - d11;
                double d36 = d18 - d12;
                double d37 = (d33 * d32) - (d34 * d31);
                if (d37 != 0.0d) {
                    double d38 = 1.0d / d37;
                    double d39 = ((d33 * d36) - (d34 * d35)) * d38;
                    double d40 = ((d31 * d36) - (d32 * d35)) * d38;
                    if (d39 >= 0.0d && d39 <= 1.0d && d40 >= 0.0d && d40 <= 1.0d) {
                        double d41 = (d39 * d25) + d10;
                        double d42 = (d40 * d30) + d16;
                        if (d41 < 0.0d || d41 > 1.0d || d42 < 0.0d || d42 > 1.0d) {
                            System.out.println("Uh oh!");
                        }
                        double d43 = (fVar.d(d42) + d(d41)) / 2.0d;
                        if (d43 <= dArr[1] && d43 > dArr[0]) {
                            dArr[1] = d43;
                            return true;
                        }
                    }
                }
                return false;
            }
            double d44 = (d16 + d19) / 2.0d;
            double dB3 = fVar.b(d44);
            double d45 = fVar.d(d44);
            if (d44 == d16 || d44 == d19) {
                System.out.println("t0 = " + d16);
                System.out.println("t1 = " + d19);
                throw new InternalError("no t progress!");
            }
            if (d45 >= d12) {
                d22 = d44;
                if (i(fVar, dArr, d, i10, i11 + 1, d10, d11, d12, d13, d14, d15, d16, d17, d18, d22, dB3, d45)) {
                    return true;
                }
            } else {
                d22 = d44;
            }
            if (d15 >= d45) {
                if (i(fVar, dArr, d, i10, i11 + 1, d10, d11, d12, d13, d14, d15, d22, dB3, d45, d19, d20, d21)) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract int j();

    public abstract f k();

    public abstract int l(double[] dArr);

    public abstract f m(double d, double d10, int i10);

    public abstract double n();

    public abstract double o();

    public abstract double p();

    public abstract double q();

    public abstract double r();

    public abstract double s();

    public abstract double t();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Curve[");
        sb2.append(j());
        sb2.append(", (");
        sb2.append(n());
        sb2.append(", ");
        sb2.append(s());
        sb2.append("), ");
        sb2.append(f());
        sb2.append("(");
        sb2.append(o());
        sb2.append(", ");
        sb2.append(t());
        sb2.append("), ");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f2593a == 1 ? "D" : "U", "]");
    }

    public abstract double u();

    public abstract double v();

    public abstract double x(double d, double d10);

    public final double y(double d, double d10) {
        double d11 = 1.0d;
        while (true) {
            double d12 = (d + d11) / 2.0d;
            if (d12 != d && d12 != d11) {
                double d13 = d(d12);
                if (d13 >= d10) {
                    if (d13 <= d10) {
                        break;
                    }
                    d11 = d12;
                } else {
                    d = d12;
                }
            } else {
                break;
            }
        }
        return d11;
    }
}
