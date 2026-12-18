package h9;

import androidx.appcompat.widget.wps.fc.hssf.record.BOFRecord;
import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i9.b f11862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.q f11863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11864c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y8.w f11865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j0 f11870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11872l;

    public b(String str) {
        i9.b bVar = new i9.b(new byte[128], 1, 0);
        this.f11862a = bVar;
        this.f11863b = new ka.q(bVar.f12455b);
        this.f11866f = 0;
        this.f11872l = -9223372036854775807L;
        this.f11864c = str;
    }

    @Override // h9.j
    public final void a() {
        this.f11866f = 0;
        this.f11867g = 0;
        this.f11868h = false;
        this.f11872l = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:130:0x0206  */
    /* JADX WARN: Code duplicated, block: B:132:0x020e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0222  */
    /* JADX WARN: Code duplicated, block: B:141:0x0226  */
    /* JADX WARN: Code duplicated, block: B:142:0x022a  */
    /* JADX WARN: Code duplicated, block: B:144:0x022d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0233  */
    /* JADX WARN: Code duplicated, block: B:148:0x0239  */
    /* JADX WARN: Code duplicated, block: B:228:0x0367  */
    /* JADX WARN: Code duplicated, block: B:229:0x0369  */
    /* JADX WARN: Code duplicated, block: B:258:0x0236 A[SYNTHETIC] */
    @Override // h9.j
    public final void c(ka.q qVar) {
        int iA;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        byte b10;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z10;
        boolean z11;
        ka.a.f(this.f11865e);
        while (true) {
            int i25 = qVar.f13438c - qVar.f13437b;
            if (i25 <= 0) {
                return;
            }
            int i26 = this.f11866f;
            ka.q qVar2 = this.f11863b;
            if (i26 == 0) {
                while (true) {
                    if (qVar.f13438c - qVar.f13437b <= 0) {
                        z10 = false;
                        break;
                    }
                    if (this.f11868h) {
                        int iR = qVar.r();
                        if (iR == 119) {
                            this.f11868h = false;
                            z10 = true;
                            break;
                        } else if (iR == 11) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else if (qVar.r() == 11) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    this.f11868h = z11;
                }
                if (z10) {
                    this.f11866f = 1;
                    byte[] bArr = qVar2.f13436a;
                    bArr[0] = 11;
                    bArr[1] = 119;
                    this.f11867g = 2;
                }
            } else if (i26 == 1) {
                byte[] bArr2 = qVar2.f13436a;
                int iMin = Math.min(i25, 128 - this.f11867g);
                qVar.b(this.f11867g, iMin, bArr2);
                int i27 = this.f11867g + iMin;
                this.f11867g = i27;
                if (i27 == 128) {
                    i9.b bVar = this.f11862a;
                    bVar.k(0);
                    int iE = bVar.e();
                    bVar.m(40);
                    boolean z12 = bVar.g(5) > 10;
                    bVar.k(iE);
                    int[] iArr = v8.b.d;
                    int[] iArr2 = v8.b.f17019b;
                    if (z12) {
                        bVar.m(16);
                        int iG = bVar.g(2);
                        if (iG == 0) {
                            b10 = 0;
                        } else if (iG != 1) {
                            b10 = iG != 2 ? (byte) -1 : (byte) 2;
                        } else {
                            b10 = 1;
                        }
                        bVar.m(3);
                        iA = (bVar.g(11) + 1) * 2;
                        int iG2 = bVar.g(2);
                        if (iG2 == 3) {
                            i13 = v8.b.f17020c[bVar.g(2)];
                            i15 = 6;
                            i14 = 3;
                        } else {
                            int iG3 = bVar.g(2);
                            int i28 = v8.b.f17018a[iG3];
                            i13 = iArr2[iG2];
                            i14 = iG3;
                            i15 = i28;
                        }
                        i12 = i15 * 256;
                        int iG4 = bVar.g(3);
                        boolean zF = bVar.f();
                        i11 = iArr[iG4] + (zF ? 1 : 0);
                        bVar.m(10);
                        if (bVar.f()) {
                            bVar.m(8);
                        }
                        if (iG4 == 0) {
                            bVar.m(5);
                            if (bVar.f()) {
                                bVar.m(8);
                            }
                        }
                        if (b10 == 1 && bVar.f()) {
                            bVar.m(16);
                        }
                        if (bVar.f()) {
                            if (iG4 > 2) {
                                bVar.m(2);
                            }
                            if ((iG4 & 1) == 0 || iG4 <= 2) {
                                i20 = 6;
                            } else {
                                i20 = 6;
                                bVar.m(6);
                            }
                            if ((iG4 & 4) != 0) {
                                bVar.m(i20);
                            }
                            if (zF && bVar.f()) {
                                bVar.m(5);
                            }
                            if (b10 != 0) {
                                i16 = i14;
                            } else {
                                if (bVar.f()) {
                                    i21 = 6;
                                    bVar.m(6);
                                } else {
                                    i21 = 6;
                                }
                                if (iG4 == 0 && bVar.f()) {
                                    bVar.m(i21);
                                }
                                if (bVar.f()) {
                                    bVar.m(i21);
                                }
                                int iG5 = bVar.g(2);
                                if (iG5 == 1) {
                                    bVar.m(5);
                                } else if (iG5 == 2) {
                                    bVar.m(12);
                                } else {
                                    if (iG5 == 3) {
                                        int iG6 = bVar.g(5);
                                        if (bVar.f()) {
                                            bVar.m(5);
                                            if (bVar.f()) {
                                                i23 = 4;
                                                bVar.m(4);
                                            } else {
                                                i23 = 4;
                                            }
                                            if (bVar.f()) {
                                                bVar.m(i23);
                                            }
                                            if (bVar.f()) {
                                                bVar.m(i23);
                                            }
                                            if (bVar.f()) {
                                                bVar.m(i23);
                                            }
                                            if (bVar.f()) {
                                                bVar.m(i23);
                                            }
                                            if (bVar.f()) {
                                                bVar.m(i23);
                                            }
                                            if (bVar.f()) {
                                                bVar.m(i23);
                                            }
                                            if (bVar.f()) {
                                                if (bVar.f()) {
                                                    bVar.m(i23);
                                                }
                                                if (bVar.f()) {
                                                    bVar.m(i23);
                                                }
                                            }
                                        }
                                        if (bVar.f()) {
                                            bVar.m(5);
                                            if (bVar.f()) {
                                                bVar.m(7);
                                                if (bVar.f()) {
                                                    bVar.m(8);
                                                }
                                            }
                                        }
                                        i22 = 2;
                                        bVar.m((iG6 + 2) * 8);
                                        bVar.c();
                                    }
                                    if (iG4 < i22) {
                                        if (bVar.f()) {
                                            bVar.m(14);
                                        }
                                        if (iG4 == 0 && bVar.f()) {
                                            bVar.m(14);
                                        }
                                    }
                                    if (bVar.f()) {
                                        i16 = i14;
                                        if (i16 == 0) {
                                            bVar.m(5);
                                        } else {
                                            for (i24 = 0; i24 < i15; i24++) {
                                                if (bVar.f()) {
                                                    bVar.m(5);
                                                }
                                            }
                                        }
                                    } else {
                                        i16 = i14;
                                    }
                                }
                                i22 = 2;
                                if (iG4 < i22) {
                                    if (bVar.f()) {
                                        bVar.m(14);
                                    }
                                    if (iG4 == 0) {
                                        bVar.m(14);
                                    }
                                }
                                if (bVar.f()) {
                                    i16 = i14;
                                    if (i16 == 0) {
                                        bVar.m(5);
                                    } else {
                                        while (i24 < i15) {
                                            if (bVar.f()) {
                                                bVar.m(5);
                                            }
                                        }
                                    }
                                } else {
                                    i16 = i14;
                                }
                            }
                        } else {
                            i16 = i14;
                        }
                        if (bVar.f()) {
                            bVar.m(5);
                            if (iG4 == 2) {
                                bVar.m(4);
                            }
                            if (iG4 >= 6) {
                                bVar.m(2);
                            }
                            if (bVar.f()) {
                                i19 = 8;
                                bVar.m(8);
                            } else {
                                i19 = 8;
                            }
                            if (iG4 == 0 && bVar.f()) {
                                bVar.m(i19);
                            }
                            i17 = 3;
                            if (iG2 < 3) {
                                bVar.l();
                            }
                        } else {
                            i17 = 3;
                        }
                        if (b10 == 0 && i16 != i17) {
                            bVar.l();
                        }
                        if (b10 == 2 && (i16 == i17 || bVar.f())) {
                            i18 = 6;
                            bVar.m(6);
                        } else {
                            i18 = 6;
                        }
                        str = (bVar.f() && bVar.g(i18) == 1 && bVar.g(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                    } else {
                        bVar.m(32);
                        int iG7 = bVar.g(2);
                        String str2 = iG7 == 3 ? null : "audio/ac3";
                        iA = v8.b.a(iG7, bVar.g(6));
                        bVar.m(8);
                        int iG8 = bVar.g(3);
                        if ((iG8 & 1) == 0 || iG8 == 1) {
                            i10 = 2;
                        } else {
                            i10 = 2;
                            bVar.m(2);
                        }
                        if ((iG8 & 4) != 0) {
                            bVar.m(i10);
                        }
                        if (iG8 == i10) {
                            bVar.m(i10);
                        }
                        int i29 = iG7 < 3 ? iArr2[iG7] : -1;
                        i11 = iArr[iG8] + (bVar.f() ? 1 : 0);
                        i12 = BOFRecord.VERSION;
                        str = str2;
                        i13 = i29;
                    }
                    j0 j0Var = this.f11870j;
                    if (j0Var == null || i11 != j0Var.f6194y || i13 != j0Var.f6195z || !ka.z.a(str, j0Var.f6183l)) {
                        j0.a aVar = new j0.a();
                        aVar.f6196a = this.d;
                        aVar.f6205k = str;
                        aVar.x = i11;
                        aVar.f6217y = i13;
                        aVar.f6198c = this.f11864c;
                        j0 j0Var2 = new j0(aVar);
                        this.f11870j = j0Var2;
                        this.f11865e.d(j0Var2);
                    }
                    this.f11871k = iA;
                    this.f11869i = (((long) i12) * 1000000) / ((long) this.f11870j.f6195z);
                    qVar2.B(0);
                    this.f11865e.b(128, qVar2);
                    this.f11866f = 2;
                }
            } else if (i26 == 2) {
                int iMin2 = Math.min(i25, this.f11871k - this.f11867g);
                this.f11865e.b(iMin2, qVar);
                int i30 = this.f11867g + iMin2;
                this.f11867g = i30;
                int i31 = this.f11871k;
                if (i30 == i31) {
                    long j10 = this.f11872l;
                    if (j10 != -9223372036854775807L) {
                        this.f11865e.c(j10, 1, i31, 0, null);
                        this.f11872l += this.f11869i;
                    }
                    this.f11866f = 0;
                }
            }
        }
    }

    @Override // h9.j
    public final void d() {
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11872l = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.d = dVar.f11927e;
        dVar.b();
        this.f11865e = jVar.r(dVar.d, 1);
    }
}
