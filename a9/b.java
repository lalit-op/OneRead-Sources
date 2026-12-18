package a9;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import ka.q;
import ka.z;
import p9.g;
import y8.e;
import y8.h;
import y8.i;
import y8.j;
import y8.m;
import y8.n;
import y8.o;
import y8.p;
import y8.r;
import y8.t;
import y8.u;
import y8.w;
import y8.y;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w f201f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k9.a f203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f206k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f207l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f208m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f209n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f197a = new byte[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f198b = new q(new byte[Variant.VT_RESERVED], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f199c = false;
    public final m.a d = new m.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f202g = 0;

    @Override // y8.h
    public final int b(i iVar, t tVar) throws ParserException {
        boolean z10;
        k9.a aVar;
        p pVar;
        k9.a aVar2;
        u bVar;
        long j10;
        boolean zA;
        int i10 = this.f202g;
        k9.a aVar3 = null;
        int i11 = 1;
        int i12 = 0;
        if (i10 == 0) {
            boolean z11 = !this.f199c;
            iVar.i();
            long jF = iVar.f();
            k9.a aVarA = new r().a(iVar, z11 ? null : g.f15311b);
            if (aVarA != null && aVarA.f13366a.length != 0) {
                aVar3 = aVarA;
            }
            iVar.j((int) (iVar.f() - jF));
            this.f203h = aVar3;
            this.f202g = 1;
            return 0;
        }
        byte[] bArr = this.f197a;
        if (i10 == 1) {
            iVar.a(0, bArr.length, bArr);
            iVar.i();
            this.f202g = 2;
            return 0;
        }
        int i13 = 24;
        int i14 = 3;
        int i15 = 4;
        if (i10 == 2) {
            byte[] bArr2 = new byte[4];
            iVar.readFully(bArr2, 0, 4);
            if ((((((long) bArr2[0]) & 255) << 24) | ((((long) bArr2[1]) & 255) << 16) | ((((long) bArr2[2]) & 255) << 8) | (((long) bArr2[3]) & 255)) != 1716281667) {
                throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
            }
            this.f202g = 3;
            return 0;
        }
        int i16 = 7;
        if (i10 == 3) {
            p pVar2 = this.f204i;
            boolean z12 = false;
            while (!z12) {
                iVar.i();
                i9.b bVar2 = new i9.b(new byte[i15], i11, i12);
                iVar.a(i12, i15, bVar2.f12455b);
                boolean zF = bVar2.f();
                int iG = bVar2.g(i16);
                int iG2 = bVar2.g(i13) + i15;
                if (iG == 0) {
                    byte[] bArr3 = new byte[38];
                    iVar.readFully(bArr3, i12, 38);
                    pVar2 = new p(bArr3, i15);
                    z10 = zF;
                } else {
                    if (pVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iG == i14) {
                        q qVar = new q(iG2);
                        iVar.readFully(qVar.f13436a, i12, iG2);
                        z10 = zF;
                        pVar = new p(pVar2.f19002a, pVar2.f19003b, pVar2.f19004c, pVar2.d, pVar2.f19005e, pVar2.f19007g, pVar2.f19008h, pVar2.f19010j, n.a(qVar), pVar2.f19012l);
                    } else {
                        z10 = zF;
                        k9.a aVar4 = pVar2.f19012l;
                        if (iG == i15) {
                            q qVar2 = new q(iG2);
                            iVar.readFully(qVar2.f13436a, 0, iG2);
                            qVar2.C(i15);
                            k9.a aVarA2 = y.a(Arrays.asList(y.b(qVar2, false, false).f19039a));
                            if (aVar4 == null) {
                                aVar2 = aVarA2;
                            } else {
                                if (aVarA2 != null) {
                                    k9.a.b[] bVarArr = aVarA2.f13366a;
                                    if (bVarArr.length != 0) {
                                        int i17 = z.f13456a;
                                        k9.a.b[] bVarArr2 = aVar4.f13366a;
                                        Object[] objArrCopyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                                        System.arraycopy(bVarArr, 0, objArrCopyOf, bVarArr2.length, bVarArr.length);
                                        aVar4 = new k9.a((k9.a.b[]) objArrCopyOf);
                                    }
                                }
                                aVar2 = aVar4;
                            }
                            pVar = new p(pVar2.f19002a, pVar2.f19003b, pVar2.f19004c, pVar2.d, pVar2.f19005e, pVar2.f19007g, pVar2.f19008h, pVar2.f19010j, pVar2.f19011k, aVar2);
                        } else if (iG == 6) {
                            q qVar3 = new q(iG2);
                            iVar.readFully(qVar3.f13436a, 0, iG2);
                            qVar3.C(4);
                            k9.a aVar5 = new k9.a(ImmutableList.of(n9.a.l(qVar3)));
                            if (aVar4 == null) {
                                aVar = aVar5;
                            } else {
                                k9.a.b[] bVarArr3 = aVar5.f13366a;
                                if (bVarArr3.length != 0) {
                                    int i18 = z.f13456a;
                                    k9.a.b[] bVarArr4 = aVar4.f13366a;
                                    Object[] objArrCopyOf2 = Arrays.copyOf(bVarArr4, bVarArr4.length + bVarArr3.length);
                                    System.arraycopy(bVarArr3, 0, objArrCopyOf2, bVarArr4.length, bVarArr3.length);
                                    aVar4 = new k9.a((k9.a.b[]) objArrCopyOf2);
                                }
                                aVar = aVar4;
                            }
                            pVar = new p(pVar2.f19002a, pVar2.f19003b, pVar2.f19004c, pVar2.d, pVar2.f19005e, pVar2.f19007g, pVar2.f19008h, pVar2.f19010j, pVar2.f19011k, aVar);
                        } else {
                            iVar.j(iG2);
                        }
                    }
                    pVar2 = pVar;
                }
                int i19 = z.f13456a;
                this.f204i = pVar2;
                z12 = z10;
                i11 = 1;
                i12 = 0;
                i13 = 24;
                i14 = 3;
                i15 = 4;
                i16 = 7;
            }
            this.f204i.getClass();
            this.f205j = Math.max(this.f204i.f19004c, 6);
            w wVar = this.f201f;
            int i20 = z.f13456a;
            wVar.d(this.f204i.c(bArr, this.f203h));
            this.f202g = 4;
            return 0;
        }
        long j11 = 0;
        if (i10 == 4) {
            iVar.i();
            byte[] bArr4 = new byte[2];
            iVar.a(0, 2, bArr4);
            int i21 = (bArr4[1] & 255) | ((bArr4[0] & 255) << 8);
            int i22 = i21 >> 2;
            iVar.i();
            if (i22 != 16382) {
                throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
            }
            this.f206k = i21;
            j jVar = this.f200e;
            int i23 = z.f13456a;
            long position = iVar.getPosition();
            long length = iVar.getLength();
            this.f204i.getClass();
            p pVar3 = this.f204i;
            if (pVar3.f19011k != null) {
                bVar = new o(pVar3, position);
            } else if (length == -1 || pVar3.f19010j <= 0) {
                bVar = new u.b(pVar3.b());
            } else {
                a aVar6 = new a(pVar3, this.f206k, position, length);
                this.f207l = aVar6;
                bVar = aVar6.f18958a;
            }
            jVar.u(bVar);
            this.f202g = 5;
            return 0;
        }
        if (i10 != 5) {
            throw new IllegalStateException();
        }
        this.f201f.getClass();
        this.f204i.getClass();
        a aVar7 = this.f207l;
        if (aVar7 != null) {
            if (aVar7.f18960c != null) {
                return aVar7.a(iVar, tVar);
            }
        }
        if (this.f209n == -1) {
            p pVar4 = this.f204i;
            iVar.i();
            iVar.g(1);
            byte[] bArr5 = new byte[1];
            iVar.a(0, 1, bArr5);
            boolean z13 = (bArr5[0] & 1) == 1;
            iVar.g(2);
            int i24 = z13 ? 7 : 6;
            q qVar4 = new q(i24);
            byte[] bArr6 = qVar4.f13436a;
            int i25 = 0;
            while (i25 < i24) {
                int iD = iVar.d(0 + i25, i24 - i25, bArr6);
                if (iD == -1) {
                    break;
                }
                i25 += iD;
            }
            qVar4.A(i25);
            iVar.i();
            try {
                long jX = qVar4.x();
                if (!z13) {
                    jX *= (long) pVar4.f19003b;
                }
                j11 = jX;
            } catch (NumberFormatException unused) {
                i11 = 0;
            }
            if (i11 == 0) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            this.f209n = j11;
            return 0;
        }
        q qVar5 = this.f198b;
        int i26 = qVar5.f13438c;
        if (i26 < 32768) {
            int i27 = iVar.read(qVar5.f13436a, i26, Variant.VT_RESERVED - i26);
            i11 = i27 != -1 ? 0 : 1;
            if (i11 == 0) {
                qVar5.A(i26 + i27);
            } else if (qVar5.f13438c - qVar5.f13437b == 0) {
                long j12 = this.f209n * 1000000;
                p pVar5 = this.f204i;
                int i28 = z.f13456a;
                this.f201f.c(j12 / ((long) pVar5.f19005e), 1, this.f208m, 0, null);
                return -1;
            }
        } else {
            i11 = 0;
        }
        int i29 = qVar5.f13437b;
        int i30 = this.f208m;
        int i31 = this.f205j;
        if (i30 < i31) {
            qVar5.C(Math.min(i31 - i30, qVar5.f13438c - i29));
        }
        this.f204i.getClass();
        int i32 = qVar5.f13437b;
        while (true) {
            int i33 = qVar5.f13438c - 16;
            m.a aVar8 = this.d;
            if (i32 > i33) {
                if (i11 != 0) {
                    while (true) {
                        int i34 = qVar5.f13438c;
                        if (i32 <= i34 - this.f205j) {
                            qVar5.B(i32);
                            try {
                                zA = m.a(qVar5, this.f204i, this.f206k, aVar8);
                            } catch (IndexOutOfBoundsException unused2) {
                                zA = false;
                            }
                            if (qVar5.f13437b > qVar5.f13438c) {
                                zA = false;
                            }
                            if (!zA) {
                                i32++;
                            }
                        } else {
                            qVar5.B(i34);
                        }
                    }
                } else {
                    qVar5.B(i32);
                }
                j10 = -1;
                break;
            }
            qVar5.B(i32);
            if (!m.a(qVar5, this.f204i, this.f206k, aVar8)) {
                i32++;
            }
            qVar5.B(i32);
            j10 = aVar8.f18999a;
            break;
        }
        int i35 = qVar5.f13437b - i29;
        qVar5.B(i29);
        this.f201f.b(i35, qVar5);
        int i36 = this.f208m + i35;
        this.f208m = i36;
        if (j10 != -1) {
            long j13 = this.f209n * 1000000;
            p pVar6 = this.f204i;
            int i37 = z.f13456a;
            this.f201f.c(j13 / ((long) pVar6.f19005e), 1, i36, 0, null);
            this.f208m = 0;
            this.f209n = j10;
        }
        int i38 = qVar5.f13438c;
        int i39 = qVar5.f13437b;
        int i40 = i38 - i39;
        if (i40 >= 16) {
            return 0;
        }
        byte[] bArr7 = qVar5.f13436a;
        System.arraycopy(bArr7, i39, bArr7, 0, i40);
        qVar5.B(0);
        qVar5.A(i40);
        return 0;
    }

    @Override // y8.h
    public final boolean e(i iVar) {
        k9.a aVarA = new r().a(iVar, g.f15311b);
        if (aVarA != null) {
            int length = aVarA.f13366a.length;
        }
        byte[] bArr = new byte[4];
        ((e) iVar).e(bArr, 0, 4, false);
        return ((((long) bArr[3]) & 255) | ((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8))) == 1716281667;
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        if (j10 == 0) {
            this.f202g = 0;
        } else {
            a aVar = this.f207l;
            if (aVar != null) {
                aVar.c(j11);
            }
        }
        this.f209n = j11 != 0 ? -1L : 0L;
        this.f208m = 0;
        this.f198b.y(0);
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f200e = jVar;
        this.f201f = jVar.r(0, 1);
        jVar.m();
    }

    @Override // y8.h
    public final void release() {
    }
}
