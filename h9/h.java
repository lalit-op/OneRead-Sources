package h9;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.google.android.exoplayer2.j0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11965c;
    public y8.w d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j0 f11970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11971j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.q f11963a = new ka.q(new byte[18]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11966e = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11972k = -9223372036854775807L;

    public h(String str) {
        this.f11964b = str;
    }

    @Override // h9.j
    public final void a() {
        this.f11966e = 0;
        this.f11967f = 0;
        this.f11968g = 0;
        this.f11972k = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0205  */
    /* JADX WARN: Code duplicated, block: B:73:0x020d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0210  */
    /* JADX WARN: Code duplicated, block: B:77:0x0214  */
    /* JADX WARN: Code duplicated, block: B:78:0x021e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0228  */
    /* JADX WARN: Code duplicated, block: B:81:0x0235  */
    @Override // h9.j
    public final void c(ka.q qVar) {
        int i10;
        int i11;
        byte b10;
        boolean z10;
        int i12;
        int i13;
        byte b11;
        int i14;
        byte b12;
        int i15;
        byte b13;
        i9.b bVar;
        int i16;
        int i17;
        boolean z11;
        ka.a.f(this.d);
        while (true) {
            int i18 = qVar.f13438c - qVar.f13437b;
            if (i18 <= 0) {
                return;
            }
            int i19 = this.f11966e;
            int i20 = 8;
            int i21 = 2;
            ka.q qVar2 = this.f11963a;
            if (i19 == 0) {
                while (true) {
                    if (qVar.f13438c - qVar.f13437b <= 0) {
                        z11 = false;
                        break;
                    }
                    int i22 = this.f11968g << 8;
                    this.f11968g = i22;
                    int iR = i22 | qVar.r();
                    this.f11968g = iR;
                    if (iR == 2147385345 || iR == -25230976 || iR == 536864768 || iR == -14745368) {
                        byte[] bArr = qVar2.f13436a;
                        bArr[0] = (byte) ((iR >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                        bArr[1] = (byte) ((iR >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                        bArr[2] = (byte) ((iR >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
                        bArr[3] = (byte) (iR & FunctionEval.FunctionID.EXTERNAL_FUNC);
                        this.f11967f = 4;
                        this.f11968g = 0;
                        z11 = true;
                        break;
                    }
                }
                if (z11) {
                    this.f11966e = 1;
                }
            } else if (i19 == 1) {
                byte[] bArr2 = qVar2.f13436a;
                int iMin = Math.min(i18, 18 - this.f11967f);
                qVar.b(this.f11967f, iMin, bArr2);
                int i23 = this.f11967f + iMin;
                this.f11967f = i23;
                if (i23 == 18) {
                    byte[] bArr3 = qVar2.f13436a;
                    if (this.f11970i == null) {
                        String str = this.f11965c;
                        if (bArr3[0] == 127) {
                            bVar = new i9.b(bArr3, 1, 0);
                        } else {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length);
                            byte b14 = bArrCopyOf[0];
                            if (b14 == -2 || b14 == -1) {
                                for (int i24 = 0; i24 < bArrCopyOf.length - 1; i24 += 2) {
                                    byte b15 = bArrCopyOf[i24];
                                    int i25 = i24 + 1;
                                    bArrCopyOf[i24] = bArrCopyOf[i25];
                                    bArrCopyOf[i25] = b15;
                                }
                            }
                            i9.b bVar2 = new i9.b(bArrCopyOf, 1, 0);
                            if (bArrCopyOf[0] == 31) {
                                i9.b bVar3 = new i9.b(bArrCopyOf, 1, 0);
                                while (bVar3.b() >= 16) {
                                    bVar3.m(i21);
                                    int iG = bVar3.g(14) & 16383;
                                    int iMin2 = Math.min(8 - bVar2.d, 14);
                                    int i26 = bVar2.d;
                                    int i27 = (8 - i26) - iMin2;
                                    byte[] bArr4 = bVar2.f12455b;
                                    int i28 = bVar2.f12456c;
                                    byte b16 = (byte) (((65280 >> i26) | ((1 << i27) - 1)) & bArr4[i28]);
                                    bArr4[i28] = b16;
                                    int i29 = 14 - iMin2;
                                    bArr4[i28] = (byte) (b16 | ((iG >>> i29) << i27));
                                    int i30 = i28 + 1;
                                    while (i29 > i20) {
                                        i29 -= 8;
                                        bVar2.f12455b[i30] = (byte) (iG >>> i29);
                                        i30++;
                                        i20 = 8;
                                    }
                                    int i31 = 8 - i29;
                                    byte[] bArr5 = bVar2.f12455b;
                                    byte b17 = (byte) (bArr5[i30] & ((1 << i31) - 1));
                                    bArr5[i30] = b17;
                                    bArr5[i30] = (byte) (((iG & ((1 << i29) - 1)) << i31) | b17);
                                    bVar2.m(14);
                                    bVar2.a();
                                    i20 = 8;
                                    i21 = 2;
                                }
                            }
                            bVar2.j(bArrCopyOf.length, bArrCopyOf);
                            bVar = bVar2;
                        }
                        bVar.m(60);
                        int i32 = v8.m.f17059a[bVar.g(6)];
                        int i33 = v8.m.f17060b[bVar.g(4)];
                        int iG2 = bVar.g(5);
                        if (iG2 >= 29) {
                            i17 = -1;
                            i16 = 2;
                        } else {
                            int i34 = v8.m.f17061c[iG2] * 1000;
                            i16 = 2;
                            i17 = i34 / 2;
                        }
                        bVar.m(10);
                        int i35 = i32 + (bVar.g(i16) > 0 ? 1 : 0);
                        j0.a aVar = new j0.a();
                        aVar.f6196a = str;
                        aVar.f6205k = "audio/vnd.dts";
                        aVar.f6200f = i17;
                        aVar.x = i35;
                        aVar.f6217y = i33;
                        aVar.f6208n = null;
                        aVar.f6198c = this.f11964b;
                        j0 j0Var = new j0(aVar);
                        this.f11970i = j0Var;
                        this.d.d(j0Var);
                    }
                    byte b18 = bArr3[0];
                    if (b18 != -2) {
                        if (b18 == -1) {
                            i15 = ((3 & bArr3[7]) << 12) | ((bArr3[6] & 255) << 4);
                            b13 = bArr3[9];
                        } else if (b18 != 31) {
                            i10 = 4;
                            i11 = ((3 & bArr3[5]) << 12) | ((bArr3[6] & 255) << 4);
                            b10 = bArr3[7];
                        } else {
                            i15 = ((3 & bArr3[6]) << 12) | ((bArr3[7] & 255) << 4);
                            b13 = bArr3[8];
                        }
                        i12 = (i15 | ((b13 & 60) >> 2)) + 1;
                        z10 = true;
                        if (z10) {
                            i12 = (i12 * 16) / 14;
                        }
                        this.f11971j = i12;
                        if (b18 != -2) {
                            if (b18 != -1) {
                                int i36 = (bArr3[4] & 7) << 4;
                                b12 = bArr3[7];
                                i13 = i36;
                            } else if (b18 != 31) {
                                i13 = (bArr3[4] & 1) << 6;
                                b11 = bArr3[5];
                            } else {
                                i13 = (7 & bArr3[5]) << 4;
                                b12 = bArr3[6];
                            }
                            i14 = b12 & 60;
                            this.f11969h = (int) ((((long) ((((i14 >> 2) | i13) + 1) * 32)) * 1000000) / ((long) this.f11970i.f6195z));
                            qVar2.B(0);
                            this.d.b(18, qVar2);
                            this.f11966e = 2;
                        } else {
                            i13 = (bArr3[5] & 1) << 6;
                            b11 = bArr3[4];
                        }
                        i14 = b11 & 252;
                        this.f11969h = (int) ((((long) ((((i14 >> 2) | i13) + 1) * 32)) * 1000000) / ((long) this.f11970i.f6195z));
                        qVar2.B(0);
                        this.d.b(18, qVar2);
                        this.f11966e = 2;
                    } else {
                        i10 = 4;
                        i11 = ((bArr3[4] & 3) << 12) | ((bArr3[7] & 255) << 4);
                        b10 = bArr3[6];
                    }
                    i12 = (i11 | ((b10 & 240) >> i10)) + 1;
                    z10 = false;
                    if (z10) {
                        i12 = (i12 * 16) / 14;
                    }
                    this.f11971j = i12;
                    if (b18 != -2) {
                        if (b18 != -1) {
                            int i37 = (bArr3[4] & 7) << 4;
                            b12 = bArr3[7];
                            i13 = i37;
                        } else if (b18 != 31) {
                            i13 = (bArr3[4] & 1) << 6;
                            b11 = bArr3[5];
                        } else {
                            i13 = (7 & bArr3[5]) << 4;
                            b12 = bArr3[6];
                        }
                        i14 = b12 & 60;
                        this.f11969h = (int) ((((long) ((((i14 >> 2) | i13) + 1) * 32)) * 1000000) / ((long) this.f11970i.f6195z));
                        qVar2.B(0);
                        this.d.b(18, qVar2);
                        this.f11966e = 2;
                    } else {
                        i13 = (bArr3[5] & 1) << 6;
                        b11 = bArr3[4];
                    }
                    i14 = b11 & 252;
                    this.f11969h = (int) ((((long) ((((i14 >> 2) | i13) + 1) * 32)) * 1000000) / ((long) this.f11970i.f6195z));
                    qVar2.B(0);
                    this.d.b(18, qVar2);
                    this.f11966e = 2;
                }
            } else {
                if (i19 != 2) {
                    throw new IllegalStateException();
                }
                int iMin3 = Math.min(i18, this.f11971j - this.f11967f);
                this.d.b(iMin3, qVar);
                int i38 = this.f11967f + iMin3;
                this.f11967f = i38;
                int i39 = this.f11971j;
                if (i38 == i39) {
                    long j10 = this.f11972k;
                    if (j10 != -9223372036854775807L) {
                        this.d.c(j10, 1, i39, 0, null);
                        this.f11972k += this.f11969h;
                    }
                    this.f11966e = 0;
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
            this.f11972k = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11965c = dVar.f11927e;
        dVar.b();
        this.d = jVar.r(dVar.d, 1);
    }
}
