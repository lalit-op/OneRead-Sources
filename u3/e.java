package u3;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f16446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double[][] f16447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[][] f16448c;

    public e(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        int i10 = length - 1;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i10, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
        for (int i11 = 0; i11 < length2; i11++) {
            int i12 = 0;
            while (i12 < i10) {
                int i13 = i12 + 1;
                double d = dArr[i13] - dArr[i12];
                double[] dArr5 = dArr3[i12];
                double d10 = (dArr2[i13][i11] - dArr2[i12][i11]) / d;
                dArr5[i11] = d10;
                if (i12 == 0) {
                    dArr4[i12][i11] = d10;
                } else {
                    dArr4[i12][i11] = (dArr3[i12 - 1][i11] + d10) * 0.5d;
                }
                i12 = i13;
            }
            dArr4[i10][i11] = dArr3[length - 2][i11];
        }
        for (int i14 = 0; i14 < i10; i14++) {
            for (int i15 = 0; i15 < length2; i15++) {
                double d11 = dArr3[i14][i15];
                if (d11 == 0.0d) {
                    dArr4[i14][i15] = 0.0d;
                    dArr4[i14 + 1][i15] = 0.0d;
                } else {
                    double d12 = dArr4[i14][i15] / d11;
                    int i16 = i14 + 1;
                    double d13 = dArr4[i16][i15] / d11;
                    double dHypot = Math.hypot(d12, d13);
                    if (dHypot > 9.0d) {
                        double d14 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i14];
                        double[] dArr7 = dArr3[i14];
                        dArr6[i15] = d12 * d14 * dArr7[i15];
                        dArr4[i16][i15] = d14 * d13 * dArr7[i15];
                    }
                }
            }
        }
        this.f16446a = dArr;
        this.f16447b = dArr2;
        this.f16448c = dArr4;
    }

    public static double h(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d10 * d10;
        double d16 = d10 * 6.0d;
        double d17 = 6.0d * d15 * d11;
        double d18 = 3.0d * d;
        return (d * d13) + (((((d18 * d13) * d15) + (((d18 * d14) * d15) + ((d17 + ((d16 * d12) + (((-6.0d) * d15) * d12))) - (d16 * d11)))) - (((2.0d * d) * d14) * d10)) - (((4.0d * d) * d13) * d10));
    }

    public static double i(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d10 * d10;
        double d16 = d15 * d10;
        double d17 = 3.0d * d15;
        double d18 = d16 * 2.0d * d11;
        double d19 = ((d18 + ((d17 * d12) + (((-2.0d) * d16) * d12))) - (d17 * d11)) + d11;
        double d20 = d * d14;
        double d21 = (d20 * d16) + d19;
        double d22 = d * d13;
        return (d22 * d10) + ((((d16 * d22) + d21) - (d20 * d15)) - (((2.0d * d) * d13) * d15));
    }

    @Override // u3.b
    public final double b(double d) {
        double[] dArr = this.f16446a;
        int length = dArr.length;
        double d10 = dArr[0];
        double[][] dArr2 = this.f16447b;
        if (d <= d10) {
            return dArr2[0][0];
        }
        int i10 = length - 1;
        if (d >= dArr[i10]) {
            return dArr2[i10][0];
        }
        int i11 = 0;
        while (i11 < i10) {
            double d11 = dArr[i11];
            if (d == d11) {
                return dArr2[i11][0];
            }
            int i12 = i11 + 1;
            double d12 = dArr[i12];
            if (d < d12) {
                double d13 = d12 - d11;
                double d14 = (d - d11) / d13;
                double d15 = dArr2[i11][0];
                double d16 = dArr2[i12][0];
                double[][] dArr3 = this.f16448c;
                return i(d13, d14, d15, d16, dArr3[i11][0], dArr3[i12][0]);
            }
            i11 = i12;
        }
        return 0.0d;
    }

    @Override // u3.b
    public final void c(double d, double[] dArr) {
        double[] dArr2 = this.f16446a;
        int length = dArr2.length;
        double[][] dArr3 = this.f16447b;
        int i10 = 0;
        int length2 = dArr3[0].length;
        if (d <= dArr2[0]) {
            for (int i11 = 0; i11 < length2; i11++) {
                dArr[i11] = dArr3[0][i11];
            }
            return;
        }
        int i12 = length - 1;
        if (d >= dArr2[i12]) {
            while (i10 < length2) {
                dArr[i10] = dArr3[i12][i10];
                i10++;
            }
            return;
        }
        int i13 = 0;
        while (i13 < i12) {
            if (d == dArr2[i13]) {
                for (int i14 = 0; i14 < length2; i14++) {
                    dArr[i14] = dArr3[i13][i14];
                }
            }
            int i15 = i13 + 1;
            double d10 = dArr2[i15];
            if (d < d10) {
                double d11 = dArr2[i13];
                double d12 = d10 - d11;
                double d13 = (d - d11) / d12;
                while (i10 < length2) {
                    double d14 = dArr3[i13][i10];
                    double d15 = dArr3[i15][i10];
                    double[][] dArr4 = this.f16448c;
                    dArr[i10] = i(d12, d13, d14, d15, dArr4[i13][i10], dArr4[i15][i10]);
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    @Override // u3.b
    public final void d(double d, float[] fArr) {
        double[] dArr = this.f16446a;
        int length = dArr.length;
        double[][] dArr2 = this.f16447b;
        int i10 = 0;
        int length2 = dArr2[0].length;
        if (d <= dArr[0]) {
            for (int i11 = 0; i11 < length2; i11++) {
                fArr[i11] = (float) dArr2[0][i11];
            }
            return;
        }
        int i12 = length - 1;
        if (d >= dArr[i12]) {
            while (i10 < length2) {
                fArr[i10] = (float) dArr2[i12][i10];
                i10++;
            }
            return;
        }
        int i13 = 0;
        while (i13 < i12) {
            if (d == dArr[i13]) {
                for (int i14 = 0; i14 < length2; i14++) {
                    fArr[i14] = (float) dArr2[i13][i14];
                }
            }
            int i15 = i13 + 1;
            double d10 = dArr[i15];
            if (d < d10) {
                double d11 = dArr[i13];
                double d12 = d10 - d11;
                double d13 = (d - d11) / d12;
                while (i10 < length2) {
                    double d14 = dArr2[i13][i10];
                    double d15 = dArr2[i15][i10];
                    double[][] dArr3 = this.f16448c;
                    fArr[i10] = (float) i(d12, d13, d14, d15, dArr3[i13][i10], dArr3[i15][i10]);
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    @Override // u3.b
    public final double e(double d) {
        double[] dArr = this.f16446a;
        int length = dArr.length;
        double d10 = dArr[0];
        if (d >= d10) {
            d10 = dArr[length - 1];
            if (d < d10) {
                d10 = d;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d11 = dArr[i11];
            if (d10 <= d11) {
                double d12 = dArr[i10];
                double d13 = d11 - d12;
                double[][] dArr2 = this.f16447b;
                double d14 = dArr2[i10][0];
                double d15 = dArr2[i11][0];
                double[][] dArr3 = this.f16448c;
                return h(d13, (d10 - d12) / d13, d14, d15, dArr3[i10][0], dArr3[i11][0]) / d13;
            }
            i10 = i11;
        }
        return 0.0d;
    }

    @Override // u3.b
    public final void f(double d, double[] dArr) {
        double[] dArr2 = this.f16446a;
        int length = dArr2.length;
        double[][] dArr3 = this.f16447b;
        int length2 = dArr3[0].length;
        double d10 = dArr2[0];
        if (d > d10) {
            d10 = dArr2[length - 1];
            if (d < d10) {
                d10 = d;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d11 = dArr2[i11];
            if (d10 <= d11) {
                double d12 = dArr2[i10];
                double d13 = d11 - d12;
                double d14 = (d10 - d12) / d13;
                for (int i12 = 0; i12 < length2; i12++) {
                    double d15 = dArr3[i10][i12];
                    double d16 = dArr3[i11][i12];
                    double[][] dArr4 = this.f16448c;
                    dArr[i12] = h(d13, d14, d15, d16, dArr4[i10][i12], dArr4[i11][i12]) / d13;
                }
                return;
            }
            i10 = i11;
        }
    }

    @Override // u3.b
    public final double[] g() {
        return this.f16446a;
    }
}
