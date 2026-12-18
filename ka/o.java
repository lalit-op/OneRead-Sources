package ka;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f13407a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f13408b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f13409c = new Object();
    public static int[] d = new int[10];

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f13411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13412c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f13413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f13414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f13415g;

        public a(int i10, boolean z10, int i11, int i12, int[] iArr, int i13, int i14, int i15, float f10) {
            this.f13410a = i10;
            this.f13411b = z10;
            this.f13412c = i11;
            this.d = i12;
            this.f13413e = iArr;
            this.f13414f = i13;
            this.f13415g = f10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f13417b;

        public b(int i10, int i11, boolean z10) {
            this.f13416a = i11;
            this.f13417b = z10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13420c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f13421e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f13422f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f13423g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f13424h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f13425i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f13426j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f13427k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f13428l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f13429m;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, float f10, boolean z10, boolean z11, int i16, int i17, int i18, boolean z12) {
            this.f13418a = i10;
            this.f13419b = i11;
            this.f13420c = i12;
            this.d = i13;
            this.f13421e = i14;
            this.f13422f = i15;
            this.f13423g = f10;
            this.f13424h = z10;
            this.f13425i = z11;
            this.f13426j = i16;
            this.f13427k = i17;
            this.f13428l = i18;
            this.f13429m = z12;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        ka.a.e(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            a(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            a(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            a(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    a(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    public static a c(int i10, int i11, byte[] bArr) {
        int iE;
        float f10;
        int i12 = 2;
        r rVar = new r(bArr, i10 + 2, i11);
        rVar.j(4);
        int iE2 = rVar.e(3);
        rVar.i();
        int iE3 = rVar.e(2);
        boolean zD = rVar.d();
        int iE4 = rVar.e(5);
        int i13 = 0;
        for (int i14 = 0; i14 < 32; i14++) {
            if (rVar.d()) {
                i13 |= 1 << i14;
            }
        }
        int i15 = 6;
        int[] iArr = new int[6];
        int i16 = 0;
        while (true) {
            iE = rVar.e(8);
            if (i16 >= 6) {
                break;
            }
            iArr[i16] = iE;
            i16++;
        }
        int i17 = 0;
        for (int i18 = 0; i18 < iE2; i18++) {
            if (rVar.d()) {
                i17 += 89;
            }
            if (rVar.d()) {
                i17 += 8;
            }
        }
        rVar.j(i17);
        if (iE2 > 0) {
            rVar.j((8 - iE2) * 2);
        }
        rVar.f();
        int iF = rVar.f();
        if (iF == 3) {
            rVar.i();
        }
        int iF2 = rVar.f();
        int iF3 = rVar.f();
        if (rVar.d()) {
            int iF4 = rVar.f();
            int iF5 = rVar.f();
            int iF6 = rVar.f();
            int iF7 = rVar.f();
            iF2 -= (iF4 + iF5) * ((iF == 1 || iF == 2) ? 2 : 1);
            iF3 -= (iF6 + iF7) * (iF == 1 ? 2 : 1);
        }
        rVar.f();
        rVar.f();
        int iF8 = rVar.f();
        for (int i19 = rVar.d() ? 0 : iE2; i19 <= iE2; i19++) {
            rVar.f();
            rVar.f();
            rVar.f();
        }
        rVar.f();
        rVar.f();
        rVar.f();
        rVar.f();
        rVar.f();
        rVar.f();
        if (rVar.d() && rVar.d()) {
            int i20 = 0;
            int i21 = 4;
            while (i20 < i21) {
                int i22 = 0;
                while (i22 < i15) {
                    if (rVar.d()) {
                        int iMin = Math.min(64, 1 << ((i20 << 1) + 4));
                        if (i20 > 1) {
                            rVar.g();
                        }
                        for (int i23 = 0; i23 < iMin; i23++) {
                            rVar.g();
                        }
                    } else {
                        rVar.f();
                    }
                    i22 += i20 == 3 ? 3 : 1;
                    i15 = 6;
                }
                i20++;
                i21 = 4;
                i15 = 6;
                i12 = 2;
            }
        }
        rVar.j(i12);
        if (rVar.d()) {
            rVar.j(8);
            rVar.f();
            rVar.f();
            rVar.i();
        }
        int iF9 = rVar.f();
        boolean zD2 = false;
        int i24 = 0;
        for (int i25 = 0; i25 < iF9; i25++) {
            if (i25 != 0) {
                zD2 = rVar.d();
            }
            if (zD2) {
                rVar.i();
                rVar.f();
                for (int i26 = 0; i26 <= i24; i26++) {
                    if (!rVar.d()) {
                        rVar.i();
                    }
                }
            } else {
                int iF10 = rVar.f();
                int iF11 = rVar.f();
                int i27 = iF10 + iF11;
                for (int i28 = 0; i28 < iF10; i28++) {
                    rVar.f();
                    rVar.i();
                }
                for (int i29 = 0; i29 < iF11; i29++) {
                    rVar.f();
                    rVar.i();
                }
                i24 = i27;
            }
        }
        if (rVar.d()) {
            for (int i30 = 0; i30 < rVar.f(); i30++) {
                rVar.j(iF8 + 4 + 1);
            }
        }
        rVar.j(2);
        float f11 = 1.0f;
        if (rVar.d()) {
            if (rVar.d()) {
                int iE5 = rVar.e(8);
                if (iE5 == 255) {
                    int iE6 = rVar.e(16);
                    int iE7 = rVar.e(16);
                    if (iE6 != 0 && iE7 != 0) {
                        f11 = iE6 / iE7;
                    }
                } else if (iE5 < 17) {
                    f11 = f13408b[iE5];
                } else {
                    a.a.m(46, "Unexpected aspect_ratio_idc value: ", iE5, "NalUnitUtil");
                }
            }
            if (rVar.d()) {
                rVar.i();
            }
            if (rVar.d()) {
                rVar.j(4);
                if (rVar.d()) {
                    rVar.j(24);
                }
            }
            if (rVar.d()) {
                rVar.f();
                rVar.f();
            }
            rVar.i();
            if (rVar.d()) {
                iF3 *= 2;
            }
            f10 = f11;
        } else {
            f10 = 1.0f;
        }
        return new a(iE3, zD, iE4, i13, iArr, iE, iF2, iF3, f10);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x011a  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x0127  */
    /* JADX WARN: Code duplicated, block: B:76:0x012d  */
    /* JADX WARN: Code duplicated, block: B:79:0x013c  */
    /* JADX WARN: Code duplicated, block: B:94:0x017e  */
    public static c d(int i10, int i11, byte[] bArr) {
        int iF;
        boolean z10;
        int iF2;
        boolean z11;
        int i12;
        boolean zD;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17;
        r rVar = new r(bArr, i10 + 1, i11);
        int iE = rVar.e(8);
        int iE2 = rVar.e(8);
        int iE3 = rVar.e(8);
        int iF3 = rVar.f();
        if (iE == 100 || iE == 110 || iE == 122 || iE == 244 || iE == 44 || iE == 83 || iE == 86 || iE == 118 || iE == 128 || iE == 138) {
            iF = rVar.f();
            boolean zD2 = iF == 3 ? rVar.d() : false;
            rVar.f();
            rVar.f();
            rVar.i();
            if (rVar.d()) {
                int i18 = iF != 3 ? 8 : 12;
                int i19 = 0;
                while (i19 < i18) {
                    if (rVar.d()) {
                        int i20 = i19 < 6 ? 16 : 64;
                        int iG = 8;
                        int i21 = 8;
                        for (int i22 = 0; i22 < i20; i22++) {
                            if (iG != 0) {
                                iG = ((rVar.g() + i21) + 256) % 256;
                            }
                            if (iG != 0) {
                                i21 = iG;
                            }
                        }
                    }
                    i19++;
                }
            }
            z10 = zD2;
        } else {
            iF = 1;
            z10 = false;
        }
        int iF4 = rVar.f() + 4;
        int iF5 = rVar.f();
        if (iF5 != 0) {
            if (iF5 == 1) {
                boolean zD3 = rVar.d();
                rVar.g();
                rVar.g();
                long jF = rVar.f();
                iF5 = iF5;
                for (int i23 = 0; i23 < jF; i23++) {
                    rVar.f();
                }
                z11 = zD3;
                i12 = 0;
            } else {
                iF2 = 0;
            }
            rVar.f();
            rVar.i();
            int iF6 = rVar.f() + 1;
            int iF7 = rVar.f() + 1;
            zD = rVar.d();
            i13 = 2 - (zD ? 1 : 0);
            int i24 = iF7 * i13;
            if (!zD) {
                rVar.i();
            }
            rVar.i();
            i14 = iF6 * 16;
            i15 = i24 * 16;
            if (rVar.d()) {
                int iF8 = rVar.f();
                int iF9 = rVar.f();
                int iF10 = rVar.f();
                int iF11 = rVar.f();
                if (iF == 0) {
                    i17 = 1;
                } else {
                    if (iF == 3) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                    i13 *= iF == 1 ? 2 : 1;
                    i17 = i16;
                }
                i14 -= (iF8 + iF9) * i17;
                i15 -= (iF10 + iF11) * i13;
            } else {
                i12 = i12;
            }
            int i25 = i14;
            int i26 = i15;
            if (rVar.d() || !rVar.d()) {
                f10 = 1.0f;
            } else {
                int iE4 = rVar.e(8);
                if (iE4 == 255) {
                    int iE5 = rVar.e(16);
                    int iE6 = rVar.e(16);
                    if (iE5 == 0 || iE6 == 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = iE5 / iE6;
                    }
                } else if (iE4 < 17) {
                    f10 = f13408b[iE4];
                } else {
                    a.a.m(46, "Unexpected aspect_ratio_idc value: ", iE4, "NalUnitUtil");
                    f10 = 1.0f;
                }
            }
            return new c(iE, iE2, iE3, iF3, i25, i26, f10, z10, zD, iF4, iF5, i12, z11);
        }
        iF2 = rVar.f() + 4;
        i12 = iF2;
        z11 = false;
        rVar.f();
        rVar.i();
        int iF12 = rVar.f() + 1;
        int iF13 = rVar.f() + 1;
        zD = rVar.d();
        i13 = 2 - (zD ? 1 : 0);
        int i27 = iF13 * i13;
        if (!zD) {
            rVar.i();
        }
        rVar.i();
        i14 = iF12 * 16;
        i15 = i27 * 16;
        if (rVar.d()) {
            int iF14 = rVar.f();
            int iF15 = rVar.f();
            int iF16 = rVar.f();
            int iF17 = rVar.f();
            if (iF == 0) {
                i17 = 1;
            } else {
                if (iF == 3) {
                    i16 = 1;
                } else {
                    i16 = 2;
                }
                i13 *= iF == 1 ? 2 : 1;
                i17 = i16;
            }
            i14 -= (iF14 + iF15) * i17;
            i15 -= (iF16 + iF17) * i13;
        } else {
            i12 = i12;
        }
        int i28 = i14;
        int i29 = i15;
        if (rVar.d()) {
            f10 = 1.0f;
        } else {
            f10 = 1.0f;
        }
        return new c(iE, iE2, iE3, iF3, i28, i29, f10, z10, zD, iF4, iF5, i12, z11);
    }

    public static int e(int i10, byte[] bArr) {
        int i11;
        synchronized (f13409c) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10) {
                while (true) {
                    if (i12 >= i10 - 2) {
                        i12 = i10;
                        break;
                    }
                    if (bArr[i12] == 0 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 3) {
                        break;
                    }
                    i12++;
                }
                if (i12 < i10) {
                    int[] iArr = d;
                    if (iArr.length <= i13) {
                        d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    d[i13] = i12;
                    i12 += 3;
                    i13++;
                }
            }
            i11 = i10 - i13;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = d[i16] - i15;
                System.arraycopy(bArr, i15, bArr, i14, i17);
                int i18 = i14 + i17;
                int i19 = i18 + 1;
                bArr[i18] = 0;
                i14 = i19 + 1;
                bArr[i19] = 0;
                i15 += i17 + 3;
            }
            System.arraycopy(bArr, i15, bArr, i14, i11 - i14);
        }
        return i11;
    }
}
