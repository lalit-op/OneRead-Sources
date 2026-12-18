package i9;

import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import ka.q;
import ka.z;
import y8.h;
import y8.i;
import y8.j;
import y8.t;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f12428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f12429b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f12431e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12430c = 0;
    public long d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12432f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f12433g = -1;

    /* JADX INFO: renamed from: i9.a$a, reason: collision with other inner class name */
    public static final class C0131a implements b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int[] f12434m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int[] f12435n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, ShapeTypes.DOUBLE_WAVE, ShapeTypes.FLOW_CHART_CONNECTOR, ShapeTypes.FLOW_CHART_DISPLAY, ShapeTypes.GEAR_6, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f12436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w f12437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i9.b f12438c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f12439e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final q f12440f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f12441g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final j0 f12442h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12443i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f12444j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12445k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f12446l;

        public C0131a(j jVar, w wVar, i9.b bVar) throws ParserException {
            this.f12436a = jVar;
            this.f12437b = wVar;
            this.f12438c = bVar;
            int i10 = bVar.f12456c;
            int iMax = Math.max(1, i10 / 10);
            this.f12441g = iMax;
            byte[] bArr = bVar.f12455b;
            int length = bArr.length;
            byte b10 = bArr[0];
            byte b11 = bArr[1];
            int i11 = ((bArr[3] & FunctionEval.FunctionID.EXTERNAL_FUNC) << 8) | (bArr[2] & FunctionEval.FunctionID.EXTERNAL_FUNC);
            this.d = i11;
            int i12 = bVar.f12454a;
            int i13 = bVar.d;
            int i14 = (((i13 - (i12 * 4)) * 8) / (bVar.f12457e * i12)) + 1;
            if (i11 != i14) {
                StringBuilder sb2 = new StringBuilder(56);
                sb2.append("Expected frames per block: ");
                sb2.append(i14);
                sb2.append("; got: ");
                sb2.append(i11);
                throw ParserException.createForMalformedContainer(sb2.toString(), null);
            }
            int i15 = z.f13456a;
            int i16 = ((iMax + i11) - 1) / i11;
            this.f12439e = new byte[i16 * i13];
            this.f12440f = new q(i11 * 2 * i12 * i16);
            int i17 = ((i13 * i10) * 8) / i11;
            j0.a aVar = new j0.a();
            aVar.f6205k = "audio/raw";
            aVar.f6200f = i17;
            aVar.f6201g = i17;
            aVar.f6206l = iMax * 2 * i12;
            aVar.x = i12;
            aVar.f6217y = i10;
            aVar.f6218z = 2;
            this.f12442h = new j0(aVar);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005b  */
        /* JADX WARN: Code duplicated, block: B:19:0x0062  */
        /* JADX WARN: Code duplicated, block: B:22:0x0067  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:37:0x0165  */
        /* JADX WARN: Code duplicated, block: B:38:0x0169  */
        /* JADX WARN: Code duplicated, block: B:44:0x0052 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:48:0x0136 A[EDGE_INSN: B:48:0x0136->B:35:0x0136 BREAK  A[LOOP:1: B:17:0x005c->B:34:0x0126], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x00e4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:8:0x0036  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0048 -> B:12:0x004a). Please report as a decompilation issue!!! */
        @Override // i9.a.b
        public final boolean a(i iVar, long j10) {
            int i10;
            boolean z10;
            long j11;
            int i11;
            i iVar2;
            byte[] bArr;
            int i12;
            i9.b bVar;
            boolean z11;
            int i13;
            int i14;
            int i15;
            q qVar;
            int i16;
            int i17;
            int i18;
            int i19;
            byte[] bArr2;
            int i20;
            int i21;
            int iH;
            int[] iArr;
            int i22;
            int i23;
            int iH2;
            int i24;
            int i25;
            int i26;
            int i27;
            int i28;
            int i29;
            int i30 = this.f12445k;
            i9.b bVar2 = this.f12438c;
            int i31 = i30 / (bVar2.f12454a * 2);
            int i32 = this.f12441g;
            int i33 = z.f13456a;
            int i34 = this.d;
            int i35 = ((((i32 - i31) + i34) - 1) / i34) * bVar2.d;
            i9.b bVar3 = bVar2;
            int i36 = i32;
            if (j10 != 0) {
                i10 = i34;
                z10 = false;
                j11 = j10;
                i11 = i35;
                iVar2 = iVar;
                while (true) {
                    bArr = this.f12439e;
                    if (z10 && (i28 = this.f12443i) < i11) {
                        i29 = iVar2.read(bArr, this.f12443i, (int) Math.min(i11 - i28, j11));
                        if (i29 == -1) {
                            break;
                        }
                        this.f12443i += i29;
                        bArr = this.f12439e;
                        if (z10) {
                        }
                    }
                    i12 = this.f12443i / bVar3.d;
                    bVar = this.f12438c;
                    if (i12 > 0) {
                        i14 = 0;
                        while (true) {
                            i15 = bVar3.d;
                            qVar = this.f12440f;
                            if (i14 < i12) {
                                break;
                            }
                            i18 = 0;
                            while (true) {
                                i19 = bVar3.f12454a;
                                if (i18 < i19) {
                                    bArr2 = qVar.f13436a;
                                    int i37 = (i18 * 4) + (i14 * i15);
                                    i20 = (i19 * 4) + i37;
                                    i21 = (i15 / i19) - 4;
                                    iH = (short) ((bArr[i37] & 255) | ((bArr[i37 + 1] & 255) << 8));
                                    int i38 = bArr[i37 + 2] & 255;
                                    i9.b bVar4 = bVar3;
                                    int iMin = Math.min(i38, 88);
                                    iArr = f12435n;
                                    i22 = iArr[iMin];
                                    i23 = ((i14 * i10 * i19) + i18) * 2;
                                    bArr2[i23] = (byte) (iH & FunctionEval.FunctionID.EXTERNAL_FUNC);
                                    bArr2[i23 + 1] = (byte) (iH >> 8);
                                    iH2 = iMin;
                                    boolean z12 = z10;
                                    i24 = 0;
                                    while (i24 < i21 * 2) {
                                        i25 = bArr[((i24 / 8) * i19 * 4) + i20 + ((i24 / 2) % 4)] & 255;
                                        if (i24 % 2 == 0) {
                                            i26 = i25 & 15;
                                        } else {
                                            i26 = i25 >> 4;
                                        }
                                        int i39 = (((i26 & 7) * 2) + 1) * i22;
                                        byte[] bArr3 = bArr;
                                        i27 = i39 >> 3;
                                        if ((i26 & 8) != 0) {
                                            i27 = -i27;
                                        }
                                        iH = z.h(iH + i27, -32768, 32767);
                                        i23 = (i19 * 2) + i23;
                                        bArr2[i23] = (byte) (iH & FunctionEval.FunctionID.EXTERNAL_FUNC);
                                        bArr2[i23 + 1] = (byte) (iH >> 8);
                                        iH2 = z.h(iH2 + f12434m[i26], 0, 88);
                                        i24++;
                                        bArr = bArr3;
                                        i36 = i36;
                                        i22 = iArr[iH2];
                                    }
                                    i18++;
                                    z10 = z12;
                                    bVar3 = bVar4;
                                }
                            }
                            i14++;
                        }
                        i16 = i36;
                        z11 = z10;
                        int i40 = i10 * i12 * 2 * bVar.f12454a;
                        qVar.B(0);
                        qVar.A(i40);
                        this.f12443i -= i12 * i15;
                        int i41 = qVar.f13438c;
                        this.f12437b.b(i41, qVar);
                        i17 = this.f12445k + i41;
                        this.f12445k = i17;
                        if (i17 / (bVar.f12454a * 2) >= i16) {
                            d(i16);
                        }
                    } else {
                        z11 = z10;
                    }
                    if (z11 && (i13 = this.f12445k / (bVar.f12454a * 2)) > 0) {
                        d(i13);
                    }
                    return z11;
                }
            }
            i10 = i34;
            j11 = j10;
            i11 = i35;
            iVar2 = iVar;
            z10 = true;
            while (true) {
                bArr = this.f12439e;
                if (z10) {
                }
                i12 = this.f12443i / bVar3.d;
                bVar = this.f12438c;
                if (i12 > 0) {
                    i14 = 0;
                    while (true) {
                        i15 = bVar3.d;
                        qVar = this.f12440f;
                        if (i14 < i12) {
                            break;
                            break;
                        }
                        i18 = 0;
                        while (true) {
                            i19 = bVar3.f12454a;
                            if (i18 < i19) {
                                bArr2 = qVar.f13436a;
                                int i310 = (i18 * 4) + (i14 * i15);
                                i20 = (i19 * 4) + i310;
                                i21 = (i15 / i19) - 4;
                                iH = (short) ((bArr[i310] & 255) | ((bArr[i310 + 1] & 255) << 8));
                                int i311 = bArr[i310 + 2] & 255;
                                i9.b bVar5 = bVar3;
                                int iMin2 = Math.min(i311, 88);
                                iArr = f12435n;
                                i22 = iArr[iMin2];
                                i23 = ((i14 * i10 * i19) + i18) * 2;
                                bArr2[i23] = (byte) (iH & FunctionEval.FunctionID.EXTERNAL_FUNC);
                                bArr2[i23 + 1] = (byte) (iH >> 8);
                                iH2 = iMin2;
                                boolean z13 = z10;
                                i24 = 0;
                                while (i24 < i21 * 2) {
                                    i25 = bArr[((i24 / 8) * i19 * 4) + i20 + ((i24 / 2) % 4)] & 255;
                                    if (i24 % 2 == 0) {
                                        i26 = i25 & 15;
                                    } else {
                                        i26 = i25 >> 4;
                                    }
                                    int i312 = (((i26 & 7) * 2) + 1) * i22;
                                    byte[] bArr4 = bArr;
                                    i27 = i312 >> 3;
                                    if ((i26 & 8) != 0) {
                                        i27 = -i27;
                                    }
                                    iH = z.h(iH + i27, -32768, 32767);
                                    i23 = (i19 * 2) + i23;
                                    bArr2[i23] = (byte) (iH & FunctionEval.FunctionID.EXTERNAL_FUNC);
                                    bArr2[i23 + 1] = (byte) (iH >> 8);
                                    iH2 = z.h(iH2 + f12434m[i26], 0, 88);
                                    i24++;
                                    bArr = bArr4;
                                    i36 = i36;
                                    i22 = iArr[iH2];
                                }
                                i18++;
                                z10 = z13;
                                bVar3 = bVar5;
                            }
                        }
                        i14++;
                    }
                    i16 = i36;
                    z11 = z10;
                    int i42 = i10 * i12 * 2 * bVar.f12454a;
                    qVar.B(0);
                    qVar.A(i42);
                    this.f12443i -= i12 * i15;
                    int i43 = qVar.f13438c;
                    this.f12437b.b(i43, qVar);
                    i17 = this.f12445k + i43;
                    this.f12445k = i17;
                    if (i17 / (bVar.f12454a * 2) >= i16) {
                        d(i16);
                    }
                } else {
                    z11 = z10;
                }
                if (z11) {
                    d(i13);
                }
                return z11;
                this.f12443i += i29;
            }
        }

        @Override // i9.a.b
        public final void b(long j10) {
            this.f12443i = 0;
            this.f12444j = j10;
            this.f12445k = 0;
            this.f12446l = 0L;
        }

        @Override // i9.a.b
        public final void c(int i10, long j10) {
            this.f12436a.u(new d(this.f12438c, this.d, i10, j10));
            this.f12437b.d(this.f12442h);
        }

        public final void d(int i10) {
            long j10 = this.f12444j;
            long j11 = this.f12446l;
            i9.b bVar = this.f12438c;
            long jE = j10 + z.E(j11, 1000000L, bVar.f12456c);
            int i11 = i10 * 2 * bVar.f12454a;
            this.f12437b.c(jE, 1, i11, this.f12445k - i11, null);
            this.f12446l += (long) i10;
            this.f12445k -= i11;
        }
    }

    public interface b {
        boolean a(i iVar, long j10);

        void b(long j10);

        void c(int i10, long j10);
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f12447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w f12448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i9.b f12449c;
        public final j0 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f12450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f12451f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12452g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f12453h;

        public c(j jVar, w wVar, i9.b bVar, String str, int i10) throws ParserException {
            this.f12447a = jVar;
            this.f12448b = wVar;
            this.f12449c = bVar;
            int i11 = bVar.f12457e;
            int i12 = bVar.f12454a;
            int i13 = (i11 * i12) / 8;
            int i14 = bVar.d;
            if (i14 != i13) {
                StringBuilder sb2 = new StringBuilder(50);
                sb2.append("Expected block size: ");
                sb2.append(i13);
                sb2.append("; got: ");
                sb2.append(i14);
                throw ParserException.createForMalformedContainer(sb2.toString(), null);
            }
            int i15 = bVar.f12456c;
            int i16 = i15 * i13;
            int i17 = i16 * 8;
            int iMax = Math.max(i13, i16 / 10);
            this.f12450e = iMax;
            j0.a aVar = new j0.a();
            aVar.f6205k = str;
            aVar.f6200f = i17;
            aVar.f6201g = i17;
            aVar.f6206l = iMax;
            aVar.x = i12;
            aVar.f6217y = i15;
            aVar.f6218z = i10;
            this.d = new j0(aVar);
        }

        @Override // i9.a.b
        public final boolean a(i iVar, long j10) {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f12452g) < (i11 = this.f12450e)) {
                int iA = this.f12448b.a(iVar, (int) Math.min(i11 - i10, j11), true);
                if (iA == -1) {
                    j11 = 0;
                } else {
                    this.f12452g += iA;
                    j11 -= (long) iA;
                }
            }
            i9.b bVar = this.f12449c;
            int i12 = bVar.d;
            int i13 = this.f12452g / i12;
            if (i13 > 0) {
                long jE = this.f12451f + z.E(this.f12453h, 1000000L, bVar.f12456c);
                int i14 = i13 * i12;
                int i15 = this.f12452g - i14;
                this.f12448b.c(jE, 1, i14, i15, null);
                this.f12453h += (long) i13;
                this.f12452g = i15;
            }
            return j11 <= 0;
        }

        @Override // i9.a.b
        public final void b(long j10) {
            this.f12451f = j10;
            this.f12452g = 0;
            this.f12453h = 0L;
        }

        @Override // i9.a.b
        public final void c(int i10, long j10) {
            this.f12447a.u(new d(this.f12449c, 1, i10, j10));
            this.f12448b.d(this.d);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0185  */
    @Override // y8.h
    public final int b(i iVar, t tVar) throws ParserException {
        byte[] bArr;
        int i10;
        b cVar;
        ka.a.f(this.f12429b);
        int i11 = z.f13456a;
        int i12 = this.f12430c;
        int iS = 4;
        if (i12 == 0) {
            ka.a.e(iVar.getPosition() == 0);
            int i13 = this.f12432f;
            if (i13 != -1) {
                iVar.j(i13);
                this.f12430c = 4;
            } else {
                if (!i9.c.a(iVar)) {
                    throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
                }
                iVar.j((int) (iVar.f() - iVar.getPosition()));
                this.f12430c = 1;
            }
            return 0;
        }
        long jF = -1;
        if (i12 == 1) {
            q qVar = new q(8);
            i9.c.a aVarA = i9.c.a.a(iVar, qVar);
            if (aVarA.f12458a != 1685272116) {
                iVar.i();
            } else {
                iVar.g(8);
                qVar.B(0);
                iVar.a(0, 8, qVar.f13436a);
                jF = qVar.f();
                iVar.j(((int) aVarA.f12459b) + 8);
            }
            this.d = jF;
            this.f12430c = 2;
            return 0;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException();
                }
                ka.a.e(this.f12433g != -1);
                long position = this.f12433g - iVar.getPosition();
                b bVar = this.f12431e;
                bVar.getClass();
                return bVar.a(iVar, position) ? -1 : 0;
            }
            iVar.i();
            i9.c.a aVarB = i9.c.b(1684108385, iVar, new q(8));
            iVar.j(8);
            Pair pairCreate = Pair.create(Long.valueOf(iVar.getPosition()), Long.valueOf(aVarB.f12459b));
            this.f12432f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j10 = this.d;
            if (j10 != -1 && jLongValue == 4294967295L) {
                jLongValue = j10;
            }
            this.f12433g = ((long) this.f12432f) + jLongValue;
            long length = iVar.getLength();
            if (length != -1) {
                long j11 = this.f12433g;
                if (j11 > length) {
                    StringBuilder sb2 = new StringBuilder(69);
                    sb2.append("Data exceeds input length: ");
                    sb2.append(j11);
                    sb2.append(", ");
                    sb2.append(length);
                    Log.w("WavExtractor", sb2.toString());
                    this.f12433g = length;
                }
            }
            b bVar2 = this.f12431e;
            bVar2.getClass();
            bVar2.c(this.f12432f, this.f12433g);
            this.f12430c = 4;
            return 0;
        }
        q qVar2 = new q(16);
        long j12 = i9.c.b(1718449184, iVar, qVar2).f12459b;
        ka.a.e(j12 >= 16);
        iVar.a(0, 16, qVar2.f13436a);
        qVar2.B(0);
        int iJ = qVar2.j();
        int iJ2 = qVar2.j();
        int i14 = qVar2.i();
        qVar2.i();
        int iJ3 = qVar2.j();
        int iJ4 = qVar2.j();
        int i15 = ((int) j12) - 16;
        if (i15 > 0) {
            bArr = new byte[i15];
            iVar.a(0, i15, bArr);
        } else {
            bArr = z.f13460f;
        }
        iVar.j((int) (iVar.f() - iVar.getPosition()));
        i9.b bVar3 = new i9.b(iJ, iJ2, i14, iJ3, iJ4, bArr);
        if (iJ == 17) {
            cVar = new C0131a(this.f12428a, this.f12429b, bVar3);
        } else if (iJ == 6) {
            cVar = new c(this.f12428a, this.f12429b, bVar3, "audio/g711-alaw", -1);
        } else if (iJ == 7) {
            cVar = new c(this.f12428a, this.f12429b, bVar3, "audio/g711-mlaw", -1);
        } else {
            if (iJ == 1) {
                iS = z.s(iJ4);
                i10 = iS;
            } else if (iJ == 3) {
                if (iJ4 != 32) {
                    iS = 0;
                }
                i10 = iS;
            } else if (iJ != 65534) {
                i10 = 0;
            } else {
                iS = z.s(iJ4);
                i10 = iS;
            }
            if (i10 == 0) {
                StringBuilder sb3 = new StringBuilder(40);
                sb3.append("Unsupported WAV format type: ");
                sb3.append(iJ);
                throw ParserException.createForUnsupportedContainerFeature(sb3.toString());
            }
            cVar = new c(this.f12428a, this.f12429b, bVar3, "audio/raw", i10);
        }
        this.f12431e = cVar;
        this.f12430c = 3;
        return 0;
    }

    @Override // y8.h
    public final boolean e(i iVar) {
        return i9.c.a(iVar);
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.f12430c = j10 == 0 ? 0 : 4;
        b bVar = this.f12431e;
        if (bVar != null) {
            bVar.b(j11);
        }
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f12428a = jVar;
        this.f12429b = jVar.r(0, 1);
        jVar.m();
    }

    @Override // y8.h
    public final void release() {
    }
}
