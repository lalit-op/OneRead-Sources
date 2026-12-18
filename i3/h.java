package i3;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.widget.wps.system.b[] f12322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.widget.wps.system.b[] f12323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f12324c = new k();
    public final byte[] d = new byte[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f12325e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f12329i;

    public h() {
        this.f12322a = null;
        this.f12323b = null;
        this.f12322a = new androidx.appcompat.widget.wps.system.b[]{new j(2), new g(2), new i(0), new n(), new j(0), new f(2), new f(0), new f(1), new l(0), new g(1), new j(1), new i(1), new g(0), new l(1), new i(2)};
        this.f12323b = new androidx.appcompat.widget.wps.system.b[]{null, null, new b(), null, new c(), null, new a(), new d(), new e(), null, null, null, null, null, null};
        int length = this.f12322a.length;
        this.f12328h = true;
        this.f12327g = false;
        this.f12326f = length;
        for (int i10 = 0; i10 < this.f12326f; i10++) {
            this.d[i10] = 0;
            this.f12325e[i10] = i10;
        }
        this.f12324c.a();
        this.f12329i = null;
    }

    public final void a(String str) {
        m mVar = this.f12329i;
        if (mVar != null) {
            ((a0.b) mVar).getClass();
            a.m.f28k = true;
            a.m.f29l = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    public final void b(byte[] bArr, int i10, boolean z10) {
        int[] iArr;
        boolean z11;
        boolean z12;
        int i11;
        float[] fArr;
        float[] fArr2;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int i17 = this.f12326f;
            iArr = this.f12325e;
            if (i14 >= i17) {
                break;
            }
            androidx.appcompat.widget.wps.system.b[] bVarArr = this.f12323b;
            int i18 = iArr[i14];
            if (bVarArr[i18] != null) {
                i15++;
            }
            if (!this.f12322a[i18].v() && !this.f12322a[iArr[i14]].s().equals("GB18030")) {
                i16++;
            }
            i14++;
        }
        boolean z13 = i15 > 1;
        this.f12328h = z13;
        if (z13) {
            k kVar = this.f12324c;
            int i19 = kVar.f12355b;
            int[] iArr2 = kVar.d;
            int[] iArr3 = kVar.f12356c;
            if (i19 == 1) {
                z11 = false;
            } else {
                int i20 = 0;
                int i21 = 0;
                while (i20 < i10) {
                    int i22 = kVar.f12355b;
                    if (1 == i22) {
                        break;
                    }
                    if (i22 == 0) {
                        byte b10 = bArr[i21];
                        if ((b10 & 128) != 0) {
                            int i23 = b10 & 255;
                            if (255 == i23 || 161 > i23) {
                                kVar.f12355b = 1;
                            } else {
                                kVar.f12354a++;
                                int i24 = i23 - 161;
                                iArr3[i24] = iArr3[i24] + 1;
                                kVar.f12355b = 2;
                            }
                        }
                    } else if (i22 != 1) {
                        if (i22 != 2) {
                            kVar.f12355b = 1;
                        } else {
                            byte b11 = bArr[i21];
                            if ((b11 & 128) == 0 || 255 == (i12 = b11 & 255) || 161 > i12) {
                                kVar.f12355b = 1;
                            } else {
                                kVar.f12354a++;
                                int i25 = i12 - 161;
                                iArr2[i25] = iArr2[i25] + 1;
                                kVar.f12355b = i13;
                            }
                        }
                    }
                    i20++;
                    i21++;
                    i13 = 0;
                }
                if (1 != kVar.f12355b) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f12328h = z11;
            if (!z10) {
                if (kVar.f12354a > 200) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    return;
                }
            } else if (!(kVar.f12354a > 1)) {
                if (kVar.f12354a > 200) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    return;
                }
            }
            if (i15 == i16) {
                int i26 = 0;
                while (true) {
                    i11 = 94;
                    fArr = kVar.f12358f;
                    fArr2 = kVar.f12357e;
                    if (i26 >= 94) {
                        break;
                    }
                    float f10 = iArr3[i26];
                    float f11 = kVar.f12354a;
                    fArr2[i26] = f10 / f11;
                    fArr[i26] = iArr2[i26] / f11;
                    i26++;
                }
                int i27 = -1;
                int i28 = 0;
                int i29 = 0;
                float f12 = 0.0f;
                while (i28 < this.f12326f) {
                    androidx.appcompat.widget.wps.system.b[] bVarArr2 = this.f12323b;
                    int i30 = iArr[i28];
                    if (bVarArr2[i30] != null && !this.f12322a[i30].s().equals("Big5")) {
                        float[] fArrW = this.f12323b[iArr[i28]].w();
                        float fX = this.f12323b[iArr[i28]].x();
                        float[] fArrY = this.f12323b[iArr[i28]].y();
                        float fZ = this.f12323b[iArr[i28]].z();
                        float f13 = 0.0f;
                        for (int i31 = 0; i31 < i11; i31++) {
                            float f14 = fArrW[i31] - fArr2[i31];
                            f13 = (f14 * f14) + f13;
                        }
                        float fSqrt = (((float) Math.sqrt(f13)) / 94.0f) * fX;
                        float f15 = 0.0f;
                        for (int i32 = 0; i32 < 94; i32++) {
                            float f16 = fArrY[i32] - fArr[i32];
                            f15 = (f16 * f16) + f15;
                        }
                        float fSqrt2 = ((((float) Math.sqrt(f15)) / 94.0f) * fZ) + fSqrt;
                        int i33 = i29 + 1;
                        if (i29 == 0 || f12 > fSqrt2) {
                            i29 = i33;
                            f12 = fSqrt2;
                            i27 = i28;
                        } else {
                            i29 = i33;
                        }
                    }
                    i28++;
                    i11 = 94;
                }
                if (i27 >= 0) {
                    a(this.f12322a[iArr[i27]].s());
                    this.f12327g = true;
                }
            }
        }
    }
}
