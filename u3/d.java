package u3;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f16444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double[][] f16445b;

    public d(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f16444a = dArr;
        this.f16445b = dArr2;
        if (length2 > 2) {
            double d = 0.0d;
            double d10 = 0.0d;
            int i10 = 0;
            while (i10 < dArr.length) {
                double d11 = dArr2[i10][0];
                if (i10 > 0) {
                    Math.hypot(d11 - d, d11 - d10);
                }
                i10++;
                d = d11;
                d10 = d;
            }
        }
    }

    @Override // u3.b
    public final double b(double d) {
        double[] dArr = this.f16444a;
        int length = dArr.length;
        double d10 = dArr[0];
        double[][] dArr2 = this.f16445b;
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
                double d13 = (d - d11) / (d12 - d11);
                return (dArr2[i12][0] * d13) + ((1.0d - d13) * dArr2[i11][0]);
            }
            i11 = i12;
        }
        return 0.0d;
    }

    @Override // u3.b
    public final void c(double d, double[] dArr) {
        double[] dArr2 = this.f16444a;
        int length = dArr2.length;
        double[][] dArr3 = this.f16445b;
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
                double d12 = (d - d11) / (d10 - d11);
                while (i10 < length2) {
                    dArr[i10] = (dArr3[i15][i10] * d12) + ((1.0d - d12) * dArr3[i13][i10]);
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    @Override // u3.b
    public final void d(double d, float[] fArr) {
        double[] dArr = this.f16444a;
        int length = dArr.length;
        double[][] dArr2 = this.f16445b;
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
                double d12 = (d - d11) / (d10 - d11);
                while (i10 < length2) {
                    fArr[i10] = (float) ((dArr2[i15][i10] * d12) + ((1.0d - d12) * dArr2[i13][i10]));
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v6 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // u3.b
    public final double e(double d) {
        double[] dArr = this.f16444a;
        int length = dArr.length;
        double d10 = dArr[0];
        if (d < d10) {
            d = d10;
        } else {
            d10 = dArr[length - 1];
            if (d >= d10) {
                d = d10;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d11 = dArr[i11];
            if (d <= d11) {
                double d12 = d11 - dArr[i10];
                double[][] dArr2 = this.f16445b;
                return (dArr2[i11][0] - dArr2[i10][0]) / d12;
            }
            i10 = i11;
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r5
  0x000f: PHI (r5v6 double) = (r5v0 double), (r5v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // u3.b
    public final void f(double d, double[] dArr) {
        double[] dArr2 = this.f16444a;
        int length = dArr2.length;
        double[][] dArr3 = this.f16445b;
        int length2 = dArr3[0].length;
        double d10 = dArr2[0];
        if (d <= d10) {
            d = d10;
        } else {
            d10 = dArr2[length - 1];
            if (d >= d10) {
                d = d10;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d11 = dArr2[i11];
            if (d <= d11) {
                double d12 = d11 - dArr2[i10];
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = (dArr3[i11][i12] - dArr3[i10][i12]) / d12;
                }
                return;
            }
            i10 = i11;
        }
    }

    @Override // u3.b
    public final double[] g() {
        return this.f16444a;
    }
}
