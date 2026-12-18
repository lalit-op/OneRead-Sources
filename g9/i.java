package g9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import ka.q;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import y8.y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f11604n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11605o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11606p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public y.c f11607q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public y.a f11608r;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y.c f11609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y.a f11610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f11611c;
        public final y.b[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11612e;

        public a(y.c cVar, y.a aVar, byte[] bArr, y.b[] bVarArr, int i10) {
            this.f11609a = cVar;
            this.f11610b = aVar;
            this.f11611c = bArr;
            this.d = bVarArr;
            this.f11612e = i10;
        }
    }

    @Override // g9.h
    public final void a(long j10) {
        this.f11595g = j10;
        this.f11606p = j10 != 0;
        y.c cVar = this.f11607q;
        this.f11605o = cVar != null ? cVar.f19044e : 0;
    }

    @Override // g9.h
    public final long b(q qVar) {
        byte b10 = qVar.f13436a[0];
        if ((b10 & 1) == 1) {
            return -1L;
        }
        a aVar = this.f11604n;
        ka.a.f(aVar);
        boolean z10 = aVar.d[(b10 >> 1) & (FunctionEval.FunctionID.EXTERNAL_FUNC >>> (8 - aVar.f11612e))].f19040a;
        y.c cVar = aVar.f11609a;
        int i10 = !z10 ? cVar.f19044e : cVar.f19045f;
        long j10 = this.f11606p ? (this.f11605o + i10) / 4 : 0;
        byte[] bArr = qVar.f13436a;
        int length = bArr.length;
        int i11 = qVar.f13438c + 4;
        if (length < i11) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
            qVar.z(bArrCopyOf.length, bArrCopyOf);
        } else {
            qVar.A(i11);
        }
        byte[] bArr2 = qVar.f13436a;
        int i12 = qVar.f13438c;
        bArr2[i12 - 4] = (byte) (j10 & 255);
        bArr2[i12 - 3] = (byte) ((j10 >>> 8) & 255);
        bArr2[i12 - 2] = (byte) ((j10 >>> 16) & 255);
        bArr2[i12 - 1] = (byte) ((j10 >>> 24) & 255);
        this.f11606p = true;
        this.f11605o = i10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x03e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:175:0x03ea  */
    @Override // g9.h
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean c(q qVar, long j10, h.a aVar) throws ParserException {
        a aVar2;
        int i10;
        int iG;
        y.c cVar;
        y.c cVar2;
        byte[] bArr;
        if (this.f11604n != null) {
            aVar.f11602a.getClass();
            return false;
        }
        y.c cVar3 = this.f11607q;
        int i11 = 4;
        if (cVar3 != null) {
            y.a aVar3 = this.f11608r;
            if (aVar3 == null) {
                this.f11608r = y.b(qVar, true, true);
            } else {
                int i12 = qVar.f13438c;
                byte[] bArr2 = new byte[i12];
                System.arraycopy(qVar.f13436a, 0, bArr2, 0, i12);
                int i13 = 5;
                y.c(5, qVar, false);
                int iR = qVar.r() + 1;
                i9.b bVar = new i9.b(qVar.f13436a, 0, 0);
                bVar.m(qVar.f13437b * 8);
                int i14 = 0;
                while (i14 < iR) {
                    if (bVar.g(24) != 5653314) {
                        int iE = bVar.e();
                        StringBuilder sb2 = new StringBuilder(66);
                        sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                        sb2.append(iE);
                        throw ParserException.createForMalformedContainer(sb2.toString(), null);
                    }
                    int iG2 = bVar.g(16);
                    int iG3 = bVar.g(24);
                    long[] jArr = new long[iG3];
                    long jFloor = 0;
                    if (bVar.f()) {
                        cVar2 = cVar3;
                        int iG4 = bVar.g(i13) + 1;
                        int i15 = 0;
                        while (i15 < iG3) {
                            int i16 = 0;
                            for (int i17 = iG3 - i15; i17 > 0; i17 >>>= 1) {
                                i16++;
                            }
                            int iG5 = bVar.g(i16);
                            int i18 = 0;
                            while (i18 < iG5 && i15 < iG3) {
                                jArr[i15] = iG4;
                                i15++;
                                i18++;
                                bArr2 = bArr2;
                            }
                            iG4++;
                            bArr2 = bArr2;
                        }
                        bArr = bArr2;
                        i11 = 4;
                    } else {
                        boolean zF = bVar.f();
                        int i19 = 0;
                        while (i19 < iG3) {
                            if (!zF) {
                                jArr[i19] = bVar.g(i13) + 1;
                            } else if (bVar.f()) {
                                jArr[i19] = bVar.g(i13) + 1;
                            } else {
                                jArr[i19] = 0;
                            }
                            i19++;
                            cVar3 = cVar3;
                            i11 = 4;
                        }
                        cVar2 = cVar3;
                        bArr = bArr2;
                    }
                    int iG6 = bVar.g(i11);
                    if (iG6 > 2) {
                        StringBuilder sb3 = new StringBuilder(53);
                        sb3.append("lookup type greater than 2 not decodable: ");
                        sb3.append(iG6);
                        throw ParserException.createForMalformedContainer(sb3.toString(), null);
                    }
                    if (iG6 == 1 || iG6 == 2) {
                        bVar.m(32);
                        bVar.m(32);
                        int iG7 = bVar.g(i11) + 1;
                        bVar.m(1);
                        if (iG6 != 1) {
                            jFloor = ((long) iG3) * ((long) iG2);
                        } else if (iG2 != 0) {
                            jFloor = (long) Math.floor(Math.pow(iG3, 1.0d / ((double) iG2)));
                        }
                        bVar.m((int) (((long) iG7) * jFloor));
                    }
                    i14++;
                    bArr2 = bArr;
                    cVar3 = cVar2;
                    i11 = 4;
                    i13 = 5;
                }
                y.c cVar4 = cVar3;
                byte[] bArr3 = bArr2;
                int i20 = 6;
                int iG8 = bVar.g(6) + 1;
                for (int i21 = 0; i21 < iG8; i21++) {
                    if (bVar.g(16) != 0) {
                        throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
                    }
                }
                int i22 = 1;
                int iG9 = bVar.g(6) + 1;
                int i23 = 0;
                while (true) {
                    int i24 = 3;
                    int i25 = 52;
                    if (i23 >= iG9) {
                        int i26 = 1;
                        int iG10 = bVar.g(i20) + 1;
                        int i27 = 0;
                        while (i27 < iG10) {
                            if (bVar.g(16) > 2) {
                                throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
                            }
                            bVar.m(24);
                            bVar.m(24);
                            bVar.m(24);
                            int iG11 = bVar.g(i20) + i26;
                            int i28 = 8;
                            bVar.m(8);
                            int[] iArr = new int[iG11];
                            for (int i29 = 0; i29 < iG11; i29++) {
                                iArr[i29] = ((bVar.f() ? bVar.g(5) : 0) * 8) + bVar.g(3);
                            }
                            int i30 = 0;
                            while (i30 < iG11) {
                                int i31 = 0;
                                while (i31 < i28) {
                                    if ((iArr[i30] & (1 << i31)) != 0) {
                                        bVar.m(i28);
                                    }
                                    i31++;
                                    i28 = 8;
                                }
                                i30++;
                                i28 = 8;
                            }
                            i27++;
                            i20 = 6;
                            i26 = 1;
                        }
                        int iG12 = bVar.g(i20) + 1;
                        int i32 = 0;
                        while (i32 < iG12) {
                            int iG13 = bVar.g(16);
                            if (iG13 != 0) {
                                StringBuilder sb4 = new StringBuilder(i25);
                                sb4.append("mapping type other than 0 not supported: ");
                                sb4.append(iG13);
                                Log.e("VorbisUtil", sb4.toString());
                                cVar = cVar4;
                            } else {
                                if (bVar.f()) {
                                    i10 = 1;
                                    iG = bVar.g(4) + 1;
                                } else {
                                    i10 = 1;
                                    iG = 1;
                                }
                                boolean zF2 = bVar.f();
                                cVar = cVar4;
                                int i33 = cVar.f19041a;
                                if (zF2) {
                                    int iG14 = bVar.g(8) + i10;
                                    for (int i34 = 0; i34 < iG14; i34++) {
                                        int i35 = i33 - 1;
                                        int i36 = 0;
                                        for (int i37 = i35; i37 > 0; i37 >>>= 1) {
                                            i36++;
                                        }
                                        bVar.m(i36);
                                        int i38 = 0;
                                        while (i35 > 0) {
                                            i38++;
                                            i35 >>>= 1;
                                        }
                                        bVar.m(i38);
                                    }
                                }
                                if (bVar.g(2) != 0) {
                                    throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (iG > 1) {
                                    for (int i39 = 0; i39 < i33; i39++) {
                                        bVar.m(4);
                                    }
                                }
                                for (int i40 = 0; i40 < iG; i40++) {
                                    bVar.m(8);
                                    bVar.m(8);
                                    bVar.m(8);
                                }
                            }
                            i32++;
                            cVar4 = cVar;
                            i25 = 52;
                        }
                        y.c cVar5 = cVar4;
                        int iG15 = bVar.g(6) + 1;
                        y.b[] bVarArr = new y.b[iG15];
                        for (int i41 = 0; i41 < iG15; i41++) {
                            boolean zF3 = bVar.f();
                            bVar.g(16);
                            bVar.g(16);
                            bVar.g(8);
                            bVarArr[i41] = new y.b(zF3);
                        }
                        if (!bVar.f()) {
                            throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
                        }
                        int i42 = 0;
                        for (int i43 = iG15 - 1; i43 > 0; i43 >>>= 1) {
                            i42++;
                        }
                        aVar2 = new a(cVar5, aVar3, bArr3, bVarArr, i42);
                        break;
                    }
                    int iG16 = bVar.g(16);
                    if (iG16 == 0) {
                        int i44 = 8;
                        bVar.m(8);
                        bVar.m(16);
                        bVar.m(16);
                        bVar.m(6);
                        bVar.m(8);
                        int iG17 = bVar.g(4) + 1;
                        int i45 = 0;
                        while (i45 < iG17) {
                            bVar.m(i44);
                            i45++;
                            i44 = 8;
                        }
                    } else {
                        if (iG16 != i22) {
                            StringBuilder sb5 = new StringBuilder(52);
                            sb5.append("floor type greater than 1 not decodable: ");
                            sb5.append(iG16);
                            throw ParserException.createForMalformedContainer(sb5.toString(), null);
                        }
                        int iG18 = bVar.g(5);
                        int[] iArr2 = new int[iG18];
                        int i46 = -1;
                        for (int i47 = 0; i47 < iG18; i47++) {
                            int iG19 = bVar.g(4);
                            iArr2[i47] = iG19;
                            if (iG19 > i46) {
                                i46 = iG19;
                            }
                        }
                        int i48 = i46 + 1;
                        int[] iArr3 = new int[i48];
                        int i49 = 0;
                        while (i49 < i48) {
                            iArr3[i49] = bVar.g(i24) + 1;
                            int iG20 = bVar.g(2);
                            int i50 = 8;
                            if (iG20 > 0) {
                                bVar.m(8);
                            }
                            int i51 = 0;
                            for (int i52 = 1; i51 < (i52 << iG20); i52 = 1) {
                                bVar.m(i50);
                                i51++;
                                i50 = 8;
                            }
                            i49++;
                            i24 = 3;
                        }
                        bVar.m(2);
                        int iG21 = bVar.g(4);
                        int i53 = 0;
                        int i54 = 0;
                        for (int i55 = 0; i55 < iG18; i55++) {
                            i53 += iArr3[iArr2[i55]];
                            while (i54 < i53) {
                                bVar.m(iG21);
                                i54++;
                            }
                        }
                    }
                    i23++;
                    i20 = 6;
                    i22 = 1;
                }
            }
            this.f11604n = aVar2;
            if (aVar2 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            y.c cVar6 = aVar2.f11609a;
            arrayList.add(cVar6.f19046g);
            arrayList.add(aVar2.f11611c);
            k9.a aVarA = y.a(ImmutableList.copyOf(aVar2.f11610b.f19039a));
            j0.a aVar4 = new j0.a();
            aVar4.f6205k = "audio/vorbis";
            aVar4.f6200f = cVar6.d;
            aVar4.f6201g = cVar6.f19043c;
            aVar4.x = cVar6.f19041a;
            aVar4.f6217y = cVar6.f19042b;
            aVar4.f6207m = arrayList;
            aVar4.f6203i = aVarA;
            aVar.f11602a = new j0(aVar4);
            return true;
        }
        y.c(1, qVar, false);
        qVar.i();
        int iR2 = qVar.r();
        int i56 = qVar.i();
        int iE2 = qVar.e();
        int i57 = iE2 <= 0 ? -1 : iE2;
        int iE3 = qVar.e();
        int i58 = iE3 <= 0 ? -1 : iE3;
        qVar.e();
        int iR3 = qVar.r();
        int iPow = (int) Math.pow(2.0d, iR3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iR3 & 240) >> 4);
        qVar.r();
        this.f11607q = new y.c(iR2, i56, i57, i58, iPow, iPow2, Arrays.copyOf(qVar.f13436a, qVar.f13438c));
        aVar2 = null;
        this.f11604n = aVar2;
        if (aVar2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        y.c cVar7 = aVar2.f11609a;
        arrayList2.add(cVar7.f19046g);
        arrayList2.add(aVar2.f11611c);
        k9.a aVarA2 = y.a(ImmutableList.copyOf(aVar2.f11610b.f19039a));
        j0.a aVar5 = new j0.a();
        aVar5.f6205k = "audio/vorbis";
        aVar5.f6200f = cVar7.d;
        aVar5.f6201g = cVar7.f19043c;
        aVar5.x = cVar7.f19041a;
        aVar5.f6217y = cVar7.f19042b;
        aVar5.f6207m = arrayList2;
        aVar5.f6203i = aVarA2;
        aVar.f11602a = new j0(aVar5);
        return true;
    }

    @Override // g9.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f11604n = null;
            this.f11607q = null;
            this.f11608r = null;
        }
        this.f11605o = 0;
        this.f11606p = false;
    }
}
