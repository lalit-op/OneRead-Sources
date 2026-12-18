package v8;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f17076c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f17077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[] f17081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[] f17082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public short[] f17084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public short[] f17086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f17089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17091s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f17092u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f17093v;

    public o(int i10, int i11, float f10, float f11, int i12) {
        this.f17074a = i10;
        this.f17075b = i11;
        this.f17076c = f10;
        this.d = f11;
        this.f17077e = i10 / i12;
        this.f17078f = i10 / 400;
        int i13 = i10 / 65;
        this.f17079g = i13;
        int i14 = i13 * 2;
        this.f17080h = i14;
        this.f17081i = new short[i14];
        this.f17082j = new short[i14 * i11];
        this.f17084l = new short[i14 * i11];
        this.f17086n = new short[i14 * i11];
    }

    public static void e(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i12 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i13 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i16] = (short) (((sArr3[i17] * i19) + ((i10 - i19) * sArr2[i18])) / i10);
                i16 += i11;
                i18 += i11;
                i17 += i11;
            }
        }
    }

    public final void a(short[] sArr, int i10, int i11) {
        short[] sArrC = c(this.f17084l, this.f17085m, i11);
        this.f17084l = sArrC;
        int i12 = this.f17075b;
        System.arraycopy(sArr, i10 * i12, sArrC, this.f17085m * i12, i12 * i11);
        this.f17085m += i11;
    }

    public final void b(short[] sArr, int i10, int i11) {
        int i12 = this.f17080h / i11;
        int i13 = this.f17075b;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.f17081i[i16] = (short) (i17 / i14);
        }
    }

    public final short[] c(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.f17075b;
        int i13 = length / i12;
        return i10 + i11 <= i13 ? sArr : Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    public final int d(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.f17075b;
        int i14 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        int i15 = 1;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int iAbs = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                iAbs += Math.abs(sArr[i13 + i18] - sArr[(i13 + i11) + i18]);
            }
            if (iAbs * i16 < i15 * i11) {
                i16 = i11;
                i15 = iAbs;
            }
            if (iAbs * i14 > i17 * i11) {
                i14 = i11;
                i17 = iAbs;
            }
            i11++;
        }
        this.f17092u = i15 / i16;
        this.f17093v = i17 / i14;
        return i16;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:63:0x012e  */
    public final void f() {
        int i10;
        int i11;
        float f10;
        int iD;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = this.f17085m;
        float f11 = this.f17076c;
        float f12 = this.d;
        float f13 = f11 / f12;
        float f14 = this.f17077e * f12;
        double d = f13;
        int i22 = this.f17074a;
        int i23 = this.f17075b;
        int i24 = 1;
        if (d > 1.00001d || d < 0.99999d) {
            int i25 = this.f17083k;
            int i26 = this.f17080h;
            if (i25 >= i26) {
                int i27 = 0;
                while (true) {
                    int i28 = this.f17090r;
                    if (i28 > 0) {
                        int iMin = Math.min(i26, i28);
                        a(this.f17082j, i27, iMin);
                        this.f17090r -= iMin;
                        i27 += iMin;
                        i11 = i21;
                        f10 = f14;
                        i10 = i22;
                    } else {
                        short[] sArr = this.f17082j;
                        int i29 = i22 > 4000 ? i22 / 4000 : 1;
                        int i30 = this.f17079g;
                        int i31 = this.f17078f;
                        if (i23 == i24 && i29 == i24) {
                            i11 = i21;
                            f10 = f14;
                            i10 = i22;
                        } else {
                            b(sArr, i27, i29);
                            i10 = i22;
                            i11 = i21;
                            short[] sArr2 = this.f17081i;
                            f10 = f14;
                            iD = d(sArr2, 0, i31 / i29, i30 / i29);
                            if (i29 != 1) {
                                int i32 = iD * i29;
                                int i33 = i29 * 4;
                                int i34 = i32 - i33;
                                int i35 = i32 + i33;
                                if (i34 >= i31) {
                                    i31 = i34;
                                }
                                if (i35 <= i30) {
                                    i30 = i35;
                                }
                                if (i23 != 1) {
                                    b(sArr, i27, 1);
                                    iD = d(sArr2, 0, i31, i30);
                                }
                            }
                            i12 = this.f17092u;
                            int i36 = this.f17093v;
                            if (i12 != 0 || this.f17091s == 0 || i36 > i12 * 3 || i12 * 2 <= this.t * 3) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                i13 = this.f17091s;
                            } else {
                                i13 = iD;
                            }
                            this.t = i12;
                            this.f17091s = iD;
                            if (d > 1.0d) {
                                short[] sArr3 = this.f17082j;
                                if (f13 >= 2.0f) {
                                    i15 = (int) (i13 / (f13 - 1.0f));
                                } else {
                                    this.f17090r = (int) (((2.0f - f13) * i13) / (f13 - 1.0f));
                                    i15 = i13;
                                }
                                short[] sArrC = c(this.f17084l, this.f17085m, i15);
                                this.f17084l = sArrC;
                                int i37 = i27;
                                e(i15, this.f17075b, sArrC, this.f17085m, sArr3, i37, sArr3, i27 + i13);
                                this.f17085m += i15;
                                i27 = i13 + i15 + i37;
                            } else {
                                int i38 = i27;
                                short[] sArr4 = this.f17082j;
                                if (f13 < 0.5f) {
                                    i14 = (int) ((i13 * f13) / (1.0f - f13));
                                } else {
                                    this.f17090r = (int) ((((2.0f * f13) - 1.0f) * i13) / (1.0f - f13));
                                    i14 = i13;
                                }
                                int i39 = i13 + i14;
                                short[] sArrC2 = c(this.f17084l, this.f17085m, i39);
                                this.f17084l = sArrC2;
                                System.arraycopy(sArr4, i38 * i23, sArrC2, this.f17085m * i23, i23 * i13);
                                e(i14, this.f17075b, this.f17084l, this.f17085m + i13, sArr4, i38 + i13, sArr4, i38);
                                this.f17085m += i39;
                                i27 = i38 + i14;
                            }
                        }
                        iD = d(sArr, i27, i31, i30);
                        i12 = this.f17092u;
                        int i310 = this.f17093v;
                        if (i12 != 0) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            i13 = this.f17091s;
                        } else {
                            i13 = iD;
                        }
                        this.t = i12;
                        this.f17091s = iD;
                        if (d > 1.0d) {
                            short[] sArr5 = this.f17082j;
                            if (f13 >= 2.0f) {
                                i15 = (int) (i13 / (f13 - 1.0f));
                            } else {
                                this.f17090r = (int) (((2.0f - f13) * i13) / (f13 - 1.0f));
                                i15 = i13;
                            }
                            short[] sArrC3 = c(this.f17084l, this.f17085m, i15);
                            this.f17084l = sArrC3;
                            int i311 = i27;
                            e(i15, this.f17075b, sArrC3, this.f17085m, sArr5, i311, sArr5, i27 + i13);
                            this.f17085m += i15;
                            i27 = i13 + i15 + i311;
                        } else {
                            int i312 = i27;
                            short[] sArr6 = this.f17082j;
                            if (f13 < 0.5f) {
                                i14 = (int) ((i13 * f13) / (1.0f - f13));
                            } else {
                                this.f17090r = (int) ((((2.0f * f13) - 1.0f) * i13) / (1.0f - f13));
                                i14 = i13;
                            }
                            int i313 = i13 + i14;
                            short[] sArrC4 = c(this.f17084l, this.f17085m, i313);
                            this.f17084l = sArrC4;
                            System.arraycopy(sArr6, i312 * i23, sArrC4, this.f17085m * i23, i23 * i13);
                            e(i14, this.f17075b, this.f17084l, this.f17085m + i13, sArr6, i312 + i13, sArr6, i312);
                            this.f17085m += i313;
                            i27 = i312 + i14;
                        }
                    }
                    if (i27 + i26 > i25) {
                        break;
                    }
                    i22 = i10;
                    i21 = i11;
                    f14 = f10;
                    i24 = 1;
                }
                int i40 = this.f17083k - i27;
                short[] sArr7 = this.f17082j;
                System.arraycopy(sArr7, i27 * i23, sArr7, 0, i23 * i40);
                this.f17083k = i40;
            }
            if (f10 != 1.0f || this.f17085m == (i16 = i11)) {
            }
            int i41 = i10;
            int i42 = (int) (i41 / f10);
            int i43 = i41;
            while (true) {
                if (i42 <= 16384 && i43 <= 16384) {
                    break;
                }
                i42 /= 2;
                i43 /= 2;
            }
            int i44 = this.f17085m - i16;
            short[] sArrC5 = c(this.f17086n, this.f17087o, i44);
            this.f17086n = sArrC5;
            System.arraycopy(this.f17084l, i16 * i23, sArrC5, this.f17087o * i23, i23 * i44);
            this.f17085m = i16;
            this.f17087o += i44;
            int i45 = 0;
            while (true) {
                i17 = this.f17087o;
                i18 = i17 - 1;
                if (i45 >= i18) {
                    break;
                }
                while (true) {
                    i19 = this.f17088p + 1;
                    int i46 = i19 * i42;
                    i20 = this.f17089q;
                    if (i46 <= i20 * i43) {
                        break;
                    }
                    this.f17084l = c(this.f17084l, this.f17085m, 1);
                    for (int i47 = 0; i47 < i23; i47++) {
                        short[] sArr8 = this.f17084l;
                        int i48 = (this.f17085m * i23) + i47;
                        short[] sArr9 = this.f17086n;
                        int i49 = (i45 * i23) + i47;
                        short s10 = sArr9[i49];
                        short s11 = sArr9[i49 + i23];
                        int i50 = this.f17089q * i43;
                        int i51 = this.f17088p;
                        int i52 = i51 * i42;
                        int i53 = (i51 + 1) * i42;
                        int i54 = i53 - i50;
                        int i55 = i53 - i52;
                        sArr8[i48] = (short) ((((i55 - i54) * s11) + (s10 * i54)) / i55);
                    }
                    this.f17089q++;
                    this.f17085m++;
                }
                this.f17088p = i19;
                if (i19 == i43) {
                    this.f17088p = 0;
                    ka.a.e(i20 == i42);
                    this.f17089q = 0;
                }
                i45++;
            }
            if (i18 == 0) {
                return;
            }
            short[] sArr10 = this.f17086n;
            System.arraycopy(sArr10, i18 * i23, sArr10, 0, (i17 - i18) * i23);
            this.f17087o -= i18;
            return;
        }
        a(this.f17082j, 0, this.f17083k);
        this.f17083k = 0;
        i11 = i21;
        f10 = f14;
        i10 = i22;
        if (f10 != 1.0f) {
        }
    }
}
