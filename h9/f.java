package h9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.j0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f11941v = {Field.TOA, Field.INCLUDETEXT, Field.MACROBUTTON};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11942a;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y8.w f11946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y8.w f11947g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11952l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11955o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11956p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11958r;
    public y8.w t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f11960u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i9.b f11943b = new i9.b(new byte[7], 1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.q f11944c = new ka.q(Arrays.copyOf(f11941v, 10));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11948h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11949i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11950j = 256;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11953m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11954n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f11957q = -9223372036854775807L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11959s = -9223372036854775807L;

    public f(boolean z10, String str) {
        this.f11942a = z10;
        this.d = str;
    }

    @Override // h9.j
    public final void a() {
        this.f11959s = -9223372036854775807L;
        this.f11952l = false;
        this.f11948h = 0;
        this.f11949i = 0;
        this.f11950j = 256;
    }

    public final boolean b(int i10, ka.q qVar, byte[] bArr) {
        int iMin = Math.min(qVar.f13438c - qVar.f13437b, i10 - this.f11949i);
        qVar.b(this.f11949i, iMin, bArr);
        int i11 = this.f11949i + iMin;
        this.f11949i = i11;
        return i11 == i10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0247  */
    /* JADX WARN: Code duplicated, block: B:102:0x0254  */
    /* JADX WARN: Code duplicated, block: B:103:0x0256  */
    /* JADX WARN: Code duplicated, block: B:108:0x0260  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:149:0x02db  */
    /* JADX WARN: Code duplicated, block: B:150:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0209  */
    /* JADX WARN: Code duplicated, block: B:85:0x021a  */
    /* JADX WARN: Code duplicated, block: B:86:0x021d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0225  */
    /* JADX WARN: Code duplicated, block: B:89:0x0227  */
    /* JADX WARN: Code duplicated, block: B:92:0x0234  */
    /* JADX WARN: Code duplicated, block: B:95:0x023d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0242  */
    @Override // h9.j
    public final void c(ka.q qVar) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        byte[] bArr;
        boolean z12;
        int iG;
        byte[] bArr2;
        int i13;
        int i14;
        byte b10;
        int i15;
        int i16;
        int i17;
        byte b11;
        boolean z13;
        boolean z14;
        this.f11946f.getClass();
        int i18 = ka.z.f13456a;
        while (true) {
            int i19 = qVar.f13438c;
            int i20 = qVar.f13437b;
            int i21 = i19 - i20;
            if (i21 <= 0) {
                return;
            }
            int i22 = this.f11948h;
            int i23 = 13;
            int i24 = 4;
            ka.q qVar2 = this.f11944c;
            i9.b bVar = this.f11943b;
            if (i22 == 0) {
                byte[] bArr3 = qVar.f13436a;
                while (true) {
                    if (i20 < i19) {
                        int i25 = i20 + 1;
                        int i26 = bArr3[i20] & 255;
                        if (this.f11950j != 512) {
                            i10 = this.f11950j;
                            i11 = i26 | i10;
                            if (i11 != 329) {
                                i12 = 768;
                            } else if (i11 != 511) {
                                if (i11 != 836) {
                                    i12 = 1024;
                                } else if (i11 != 1075) {
                                    this.f11948h = 2;
                                    this.f11949i = 3;
                                    this.f11958r = 0;
                                    qVar2.B(0);
                                } else if (i10 != 256) {
                                    this.f11950j = 256;
                                    i20 = i25 - 1;
                                } else {
                                    i20 = i25;
                                }
                                i23 = 13;
                                i24 = 4;
                            } else {
                                i12 = 512;
                            }
                            this.f11950j = i12;
                            i20 = i25;
                            i23 = 13;
                            i24 = 4;
                        } else {
                            if ((((((byte) i26) & 255) | 65280) & 65526) == 65520) {
                                if (!this.f11952l) {
                                    int i27 = i25 - 2;
                                    qVar.B(i27 + 1);
                                    byte[] bArr4 = bVar.f12455b;
                                    if (qVar.f13438c - qVar.f13437b < 1) {
                                        z10 = false;
                                    } else {
                                        qVar.b(0, 1, bArr4);
                                        z10 = true;
                                    }
                                    if (z10) {
                                        bVar.k(i24);
                                        int iG2 = bVar.g(1);
                                        int i28 = this.f11953m;
                                        if (i28 != -1 && iG2 != i28) {
                                            z11 = false;
                                        } else if (this.f11954n != -1) {
                                            byte[] bArr5 = bVar.f12455b;
                                            if (qVar.f13438c - qVar.f13437b < 1) {
                                                z14 = false;
                                            } else {
                                                qVar.b(0, 1, bArr5);
                                                z14 = true;
                                            }
                                            if (z14) {
                                                bVar.k(2);
                                                if (bVar.g(i24) == this.f11954n) {
                                                    qVar.B(i27 + 2);
                                                    bArr = bVar.f12455b;
                                                    if (qVar.f13438c - qVar.f13437b < i24) {
                                                        z12 = false;
                                                    } else {
                                                        qVar.b(0, i24, bArr);
                                                        z12 = true;
                                                    }
                                                    if (!z12) {
                                                        bVar.k(14);
                                                        iG = bVar.g(i23);
                                                        if (iG < 7) {
                                                            bArr2 = qVar.f13436a;
                                                            i13 = qVar.f13438c;
                                                            i14 = i27 + iG;
                                                            if (i14 >= i13) {
                                                                b10 = bArr2[i14];
                                                                if (b10 == -1) {
                                                                    i17 = i14 + 1;
                                                                    if (i17 != i13) {
                                                                        b11 = bArr2[i17];
                                                                        if ((((b11 & 255) | 65280) & 65526) == 65520) {
                                                                            z13 = true;
                                                                        } else {
                                                                            z13 = false;
                                                                        }
                                                                        if (z13 || ((b11 & 8) >> 3) != iG2) {
                                                                        }
                                                                    }
                                                                } else if (b10 == 73 && ((i15 = i14 + 1) == i13 || (bArr2[i15] == 68 && ((i16 = i14 + 2) == i13 || bArr2[i16] == 51)))) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                z11 = false;
                                            }
                                            z11 = true;
                                        } else {
                                            bArr = bVar.f12455b;
                                            if (qVar.f13438c - qVar.f13437b < i24) {
                                                z12 = false;
                                            } else {
                                                qVar.b(0, i24, bArr);
                                                z12 = true;
                                            }
                                            if (!z12) {
                                                bVar.k(14);
                                                iG = bVar.g(i23);
                                                if (iG < 7) {
                                                    bArr2 = qVar.f13436a;
                                                    i13 = qVar.f13438c;
                                                    i14 = i27 + iG;
                                                    if (i14 >= i13) {
                                                        b10 = bArr2[i14];
                                                        if (b10 == -1) {
                                                            i17 = i14 + 1;
                                                            if (i17 != i13) {
                                                                b11 = bArr2[i17];
                                                                if ((((b11 & 255) | 65280) & 65526) == 65520) {
                                                                    z13 = true;
                                                                } else {
                                                                    z13 = false;
                                                                }
                                                                if (z13) {
                                                                }
                                                            }
                                                        } else if (b10 == 73) {
                                                        }
                                                    }
                                                }
                                                z11 = false;
                                            }
                                            z11 = true;
                                        }
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                    }
                                }
                                this.f11955o = (i26 & 8) >> 3;
                                this.f11951k = (i26 & 1) == 0;
                                if (this.f11952l) {
                                    this.f11948h = 3;
                                    this.f11949i = 0;
                                } else {
                                    this.f11948h = 1;
                                    this.f11949i = 0;
                                }
                            }
                            i10 = this.f11950j;
                            i11 = i26 | i10;
                            if (i11 != 329) {
                                i12 = 768;
                            } else if (i11 != 511) {
                                if (i11 != 836) {
                                    i12 = 1024;
                                } else if (i11 != 1075) {
                                    this.f11948h = 2;
                                    this.f11949i = 3;
                                    this.f11958r = 0;
                                    qVar2.B(0);
                                } else if (i10 != 256) {
                                    this.f11950j = 256;
                                    i20 = i25 - 1;
                                } else {
                                    i20 = i25;
                                }
                                i23 = 13;
                                i24 = 4;
                            } else {
                                i12 = 512;
                            }
                            this.f11950j = i12;
                            i20 = i25;
                            i23 = 13;
                            i24 = 4;
                        }
                        qVar.B(i25);
                    } else {
                        qVar.B(i20);
                    }
                }
            } else if (i22 != 1) {
                if (i22 != 2) {
                    if (i22 == 3) {
                        if (b(this.f11951k ? 7 : 5, qVar, bVar.f12455b)) {
                            bVar.k(0);
                            if (this.f11956p) {
                                bVar.m(10);
                            } else {
                                int iG3 = bVar.g(2) + 1;
                                if (iG3 != 2) {
                                    StringBuilder sb2 = new StringBuilder(61);
                                    sb2.append("Detected audio object type: ");
                                    sb2.append(iG3);
                                    sb2.append(", but assuming AAC LC.");
                                    Log.w("AdtsReader", sb2.toString());
                                    iG3 = 2;
                                }
                                bVar.m(5);
                                int iG4 = bVar.g(3);
                                int i29 = this.f11954n;
                                byte[] bArr6 = {(byte) (((iG3 << 3) & 248) | ((i29 >> 1) & 7)), (byte) (((i29 << 7) & 128) | ((iG4 << 3) & ShapeTypes.CLOUD_CALLOUT))};
                                v8.a.C0210a c0210aC = v8.a.c(bArr6);
                                j0.a aVar = new j0.a();
                                aVar.f6196a = this.f11945e;
                                aVar.f6205k = "audio/mp4a-latm";
                                aVar.f6202h = c0210aC.f17017c;
                                aVar.x = c0210aC.f17016b;
                                aVar.f6217y = c0210aC.f17015a;
                                aVar.f6207m = Collections.singletonList(bArr6);
                                aVar.f6198c = this.d;
                                j0 j0Var = new j0(aVar);
                                this.f11957q = 1024000000 / ((long) j0Var.f6195z);
                                this.f11946f.d(j0Var);
                                this.f11956p = true;
                            }
                            bVar.m(4);
                            int iG5 = (bVar.g(13) - 2) - 5;
                            if (this.f11951k) {
                                iG5 -= 2;
                            }
                            y8.w wVar = this.f11946f;
                            long j10 = this.f11957q;
                            this.f11948h = 4;
                            this.f11949i = 0;
                            this.t = wVar;
                            this.f11960u = j10;
                            this.f11958r = iG5;
                        }
                    } else {
                        if (i22 != 4) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(i21, this.f11958r - this.f11949i);
                        this.t.b(iMin, qVar);
                        int i30 = this.f11949i + iMin;
                        this.f11949i = i30;
                        int i31 = this.f11958r;
                        if (i30 == i31) {
                            long j11 = this.f11959s;
                            if (j11 != -9223372036854775807L) {
                                this.t.c(j11, 1, i31, 0, null);
                                this.f11959s += this.f11960u;
                            }
                            this.f11948h = 0;
                            this.f11949i = 0;
                            this.f11950j = 256;
                        }
                    }
                } else if (b(10, qVar, qVar2.f13436a)) {
                    this.f11947g.b(10, qVar2);
                    qVar2.B(6);
                    y8.w wVar2 = this.f11947g;
                    int iQ = qVar2.q() + 10;
                    this.f11948h = 4;
                    this.f11949i = 10;
                    this.t = wVar2;
                    this.f11960u = 0L;
                    this.f11958r = iQ;
                }
            } else if (i21 != 0) {
                bVar.f12455b[0] = qVar.f13436a[i20];
                bVar.k(2);
                int iG6 = bVar.g(4);
                int i32 = this.f11954n;
                if (i32 == -1 || iG6 == i32) {
                    if (!this.f11952l) {
                        this.f11952l = true;
                        this.f11953m = this.f11955o;
                        this.f11954n = iG6;
                    }
                    this.f11948h = 3;
                    this.f11949i = 0;
                } else {
                    this.f11952l = false;
                    this.f11948h = 0;
                    this.f11949i = 0;
                    this.f11950j = 256;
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
            this.f11959s = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11945e = dVar.f11927e;
        dVar.b();
        y8.w wVarR = jVar.r(dVar.d, 1);
        this.f11946f = wVarR;
        this.t = wVarR;
        if (!this.f11942a) {
            this.f11947g = new y8.g();
            return;
        }
        dVar.a();
        dVar.b();
        y8.w wVarR2 = jVar.r(dVar.d, 5);
        this.f11947g = wVarR2;
        j0.a aVar = new j0.a();
        dVar.b();
        aVar.f6196a = dVar.f11927e;
        aVar.f6205k = "application/id3";
        wVarR2.d(new j0(aVar));
    }
}
