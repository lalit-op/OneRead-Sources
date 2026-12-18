package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f2611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f2613c = new double[14];
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f2614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f2615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f2616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f2620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2621l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2622m;

    public k(q qVar, double d) {
        if (d < 0.0d) {
            throw new IllegalArgumentException("flatness must be >= 0");
        }
        this.f2611a = qVar;
        this.f2612b = d * d;
        this.f2620k = new int[11];
        e(false);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int a(double[] dArr) {
        if (this.f2622m) {
            throw new NoSuchElementException("flattening iterator out of bounds");
        }
        int i10 = this.f2617h;
        if (i10 == 4) {
            return i10;
        }
        double[] dArr2 = this.f2613c;
        int i11 = this.f2619j;
        dArr[0] = dArr2[i11 + 0];
        dArr[1] = dArr2[i11 + 1];
        if (i10 != 0) {
            return 1;
        }
        return i10;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int b(float[] fArr) {
        if (this.f2622m) {
            throw new NoSuchElementException("flattening iterator out of bounds");
        }
        int i10 = this.f2617h;
        if (i10 == 4) {
            return i10;
        }
        double[] dArr = this.f2613c;
        int i11 = this.f2619j;
        fArr[0] = (float) dArr[i11 + 0];
        fArr[1] = (float) dArr[i11 + 1];
        if (i10 != 0) {
            return 1;
        }
        return i10;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int c() {
        return this.f2611a.c();
    }

    public final void d(int i10) {
        int i11 = this.f2619j;
        if (i11 - i10 < 0) {
            double[] dArr = this.f2613c;
            int length = dArr.length - i11;
            double[] dArr2 = new double[dArr.length + 24];
            System.arraycopy(dArr, i11, dArr2, i11 + 24, length);
            this.f2613c = dArr2;
            this.f2619j += 24;
            this.f2618i += 24;
        }
    }

    public final void e(boolean z10) {
        int i10;
        int i11 = this.f2619j;
        int i12 = this.f2618i;
        int[] iArr = this.f2620k;
        if (i11 >= i12) {
            q qVar = this.f2611a;
            if (z10) {
                qVar.next();
            }
            if (qVar.isDone()) {
                this.f2622m = true;
                return;
            } else {
                this.f2617h = qVar.a(this.f2613c);
                this.f2621l = 0;
                iArr[0] = 0;
            }
        }
        int i13 = this.f2617h;
        if (i13 != 0 && i13 != 1) {
            double d = this.f2612b;
            if (i13 == 2) {
                if (this.f2619j >= this.f2618i) {
                    double[] dArr = this.f2613c;
                    int length = dArr.length - 6;
                    this.f2619j = length;
                    this.f2618i = dArr.length - 2;
                    dArr[length + 0] = this.d;
                    dArr[length + 1] = this.f2614e;
                    dArr[length + 2] = dArr[0];
                    dArr[length + 3] = dArr[1];
                    double d10 = dArr[2];
                    this.d = d10;
                    dArr[length + 4] = d10;
                    double d11 = dArr[3];
                    this.f2614e = d11;
                    dArr[length + 5] = d11;
                }
                int i14 = iArr[this.f2621l];
                while (i14 < 10) {
                    double[] dArr2 = this.f2613c;
                    int i15 = this.f2619j;
                    if (Line2D.ptSegDistSq(dArr2[i15 + 0], dArr2[i15 + 1], dArr2[i15 + 4], dArr2[i15 + 5], dArr2[i15 + 2], dArr2[i15 + 3]) < d) {
                        break;
                    }
                    d(4);
                    double[] dArr3 = this.f2613c;
                    int i16 = this.f2619j;
                    int i17 = i16 - 4;
                    int i18 = i16 + 0;
                    double d12 = dArr3[i18];
                    int i19 = i16 + 1;
                    double d13 = dArr3[i19];
                    int i20 = i16 + 2;
                    double d14 = dArr3[i20];
                    int i21 = i16 + 3;
                    double d15 = dArr3[i21];
                    int i22 = i16 + 4;
                    double d16 = dArr3[i22];
                    int i23 = i16 + 5;
                    double d17 = dArr3[i23];
                    dArr3[i17 + 0] = d12;
                    dArr3[i17 + 1] = d13;
                    dArr3[i22] = d16;
                    dArr3[i23] = d17;
                    double d18 = (d12 + d14) / 2.0d;
                    double d19 = (d13 + d15) / 2.0d;
                    double d20 = (d16 + d14) / 2.0d;
                    double d21 = (d17 + d15) / 2.0d;
                    double d22 = (d18 + d20) / 2.0d;
                    double d23 = (d19 + d21) / 2.0d;
                    dArr3[i17 + 2] = d18;
                    dArr3[i17 + 3] = d19;
                    dArr3[i17 + 4] = d22;
                    dArr3[i17 + 5] = d23;
                    dArr3[i18] = d22;
                    dArr3[i19] = d23;
                    dArr3[i20] = d20;
                    dArr3[i21] = d21;
                    this.f2619j = i17;
                    i14++;
                    int i24 = this.f2621l;
                    iArr[i24] = i14;
                    int i25 = i24 + 1;
                    this.f2621l = i25;
                    iArr[i25] = i14;
                }
                i10 = this.f2619j + 4;
            } else if (i13 == 3) {
                if (this.f2619j >= this.f2618i) {
                    double[] dArr4 = this.f2613c;
                    int length2 = dArr4.length - 8;
                    this.f2619j = length2;
                    this.f2618i = dArr4.length - 2;
                    dArr4[length2 + 0] = this.d;
                    dArr4[length2 + 1] = this.f2614e;
                    dArr4[length2 + 2] = dArr4[0];
                    dArr4[length2 + 3] = dArr4[1];
                    dArr4[length2 + 4] = dArr4[2];
                    dArr4[length2 + 5] = dArr4[3];
                    double d24 = dArr4[4];
                    this.d = d24;
                    dArr4[length2 + 6] = d24;
                    double d25 = dArr4[5];
                    this.f2614e = d25;
                    dArr4[length2 + 7] = d25;
                }
                int i26 = iArr[this.f2621l];
                for (int i27 = 10; i26 < i27; i27 = 10) {
                    double[] dArr5 = this.f2613c;
                    int i28 = this.f2619j;
                    double d26 = dArr5[i28 + 0];
                    double d27 = dArr5[i28 + 1];
                    double d28 = dArr5[i28 + 2];
                    double d29 = dArr5[i28 + 3];
                    double d30 = dArr5[i28 + 4];
                    double d31 = dArr5[i28 + 5];
                    double d32 = dArr5[i28 + 6];
                    double d33 = dArr5[i28 + 7];
                    if (Math.max(Line2D.ptSegDistSq(d26, d27, d32, d33, d28, d29), Line2D.ptSegDistSq(d26, d27, d32, d33, d30, d31)) < d) {
                        break;
                    }
                    d(6);
                    double[] dArr6 = this.f2613c;
                    int i29 = this.f2619j;
                    int i30 = i29 - 6;
                    int i31 = i29 + 0;
                    double d34 = dArr6[i31];
                    int i32 = i29 + 1;
                    double d35 = dArr6[i32];
                    int i33 = i29 + 2;
                    double d36 = dArr6[i33];
                    int i34 = i29 + 3;
                    double d37 = dArr6[i34];
                    int i35 = i29 + 4;
                    double d38 = dArr6[i35];
                    int i36 = i29 + 5;
                    double d39 = dArr6[i36];
                    int i37 = i29 + 6;
                    double d40 = dArr6[i37];
                    int i38 = i29 + 7;
                    double d41 = dArr6[i38];
                    dArr6[i30 + 0] = d34;
                    dArr6[i30 + 1] = d35;
                    dArr6[i37] = d40;
                    dArr6[i38] = d41;
                    double d42 = (d34 + d36) / 2.0d;
                    double d43 = (d35 + d37) / 2.0d;
                    double d44 = (d40 + d38) / 2.0d;
                    double d45 = (d41 + d39) / 2.0d;
                    double d46 = (d36 + d38) / 2.0d;
                    double d47 = (d37 + d39) / 2.0d;
                    double d48 = (d42 + d46) / 2.0d;
                    double d49 = (d43 + d47) / 2.0d;
                    double d50 = (d46 + d44) / 2.0d;
                    double d51 = (d47 + d45) / 2.0d;
                    double d52 = (d48 + d50) / 2.0d;
                    double d53 = (d49 + d51) / 2.0d;
                    dArr6[i30 + 2] = d42;
                    dArr6[i30 + 3] = d43;
                    dArr6[i30 + 4] = d48;
                    dArr6[i30 + 5] = d49;
                    dArr6[i30 + 6] = d52;
                    dArr6[i30 + 7] = d53;
                    dArr6[i31] = d52;
                    dArr6[i32] = d53;
                    dArr6[i33] = d50;
                    dArr6[i34] = d51;
                    dArr6[i35] = d44;
                    dArr6[i36] = d45;
                    this.f2619j = i30;
                    i26++;
                    int i39 = this.f2621l;
                    iArr[i39] = i26;
                    int i40 = i39 + 1;
                    this.f2621l = i40;
                    iArr[i40] = i26;
                }
                i10 = this.f2619j + 6;
            } else {
                if (i13 != 4) {
                    return;
                }
                this.d = this.f2615f;
                this.f2614e = this.f2616g;
            }
            this.f2619j = i10;
            this.f2621l--;
            return;
        }
        double[] dArr7 = this.f2613c;
        double d54 = dArr7[0];
        this.d = d54;
        double d55 = dArr7[1];
        this.f2614e = d55;
        if (i13 == 0) {
            this.f2615f = d54;
            this.f2616g = d55;
        }
        this.f2619j = 0;
        this.f2618i = 0;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final boolean isDone() {
        return this.f2622m;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final void next() {
        e(true);
    }
}
