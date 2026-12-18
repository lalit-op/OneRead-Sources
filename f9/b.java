package f9;

import alldocumentreader.office.viewer.filereader.utils.o;
import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ka.n;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f11113a = z.w("OpusHead");

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11116c;
        public long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f11117e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final q f11118f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final q f11119g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f11120h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f11121i;

        public a(q qVar, q qVar2, boolean z10) throws ParserException {
            this.f11119g = qVar;
            this.f11118f = qVar2;
            this.f11117e = z10;
            qVar2.B(12);
            this.f11114a = qVar2.u();
            qVar.B(12);
            this.f11121i = qVar.u();
            y8.k.a("first_chunk must be 1", qVar.c() == 1);
            this.f11115b = -1;
        }

        public final boolean a() {
            int i10 = this.f11115b + 1;
            this.f11115b = i10;
            if (i10 == this.f11114a) {
                return false;
            }
            boolean z10 = this.f11117e;
            q qVar = this.f11118f;
            this.d = z10 ? qVar.v() : qVar.s();
            if (this.f11115b == this.f11120h) {
                q qVar2 = this.f11119g;
                this.f11116c = qVar2.u();
                qVar2.C(4);
                int i11 = this.f11121i - 1;
                this.f11121i = i11;
                this.f11120h = i11 > 0 ? qVar2.u() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: f9.b$b, reason: collision with other inner class name */
    public interface InterfaceC0115b {
        int a();

        int b();

        int c();
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k[] f11122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j0 f11123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11124c;
        public int d = 0;

        public c(int i10) {
            this.f11122a = new k[i10];
        }
    }

    public static final class d implements InterfaceC0115b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final q f11127c;

        public d(f9.a.b bVar, j0 j0Var) {
            q qVar = bVar.f11112b;
            this.f11127c = qVar;
            qVar.B(12);
            int iU = qVar.u();
            if ("audio/raw".equals(j0Var.f6183l)) {
                int iT = z.t(j0Var.A, j0Var.f6194y);
                if (iU == 0 || iU % iT != 0) {
                    StringBuilder sb2 = new StringBuilder(88);
                    sb2.append("Audio sample size mismatch. stsd sample size: ");
                    sb2.append(iT);
                    sb2.append(", stsz sample size: ");
                    sb2.append(iU);
                    Log.w("AtomParsers", sb2.toString());
                    iU = iT;
                }
            }
            this.f11125a = iU == 0 ? -1 : iU;
            this.f11126b = qVar.u();
        }

        @Override // f9.b.InterfaceC0115b
        public final int a() {
            return this.f11125a;
        }

        @Override // f9.b.InterfaceC0115b
        public final int b() {
            return this.f11126b;
        }

        @Override // f9.b.InterfaceC0115b
        public final int c() {
            int i10 = this.f11125a;
            return i10 == -1 ? this.f11127c.u() : i10;
        }
    }

    public static final class e implements InterfaceC0115b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f11128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11130c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11131e;

        public e(f9.a.b bVar) {
            q qVar = bVar.f11112b;
            this.f11128a = qVar;
            qVar.B(12);
            this.f11130c = qVar.u() & FunctionEval.FunctionID.EXTERNAL_FUNC;
            this.f11129b = qVar.u();
        }

        @Override // f9.b.InterfaceC0115b
        public final int a() {
            return -1;
        }

        @Override // f9.b.InterfaceC0115b
        public final int b() {
            return this.f11129b;
        }

        @Override // f9.b.InterfaceC0115b
        public final int c() {
            q qVar = this.f11128a;
            int i10 = this.f11130c;
            if (i10 == 8) {
                return qVar.r();
            }
            if (i10 == 16) {
                return qVar.w();
            }
            int i11 = this.d;
            this.d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f11131e & 15;
            }
            int iR = qVar.r();
            this.f11131e = iR;
            return (iR & 240) >> 4;
        }
    }

    public static Pair a(int i10, q qVar) {
        qVar.B(i10 + 8 + 4);
        qVar.C(1);
        b(qVar);
        qVar.C(2);
        int iR = qVar.r();
        if ((iR & 128) != 0) {
            qVar.C(2);
        }
        if ((iR & 64) != 0) {
            qVar.C(qVar.w());
        }
        if ((iR & 32) != 0) {
            qVar.C(2);
        }
        qVar.C(1);
        b(qVar);
        String strE = n.e(qVar.r());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return Pair.create(strE, null);
        }
        qVar.C(12);
        qVar.C(1);
        int iB = b(qVar);
        byte[] bArr = new byte[iB];
        qVar.b(0, iB, bArr);
        return Pair.create(strE, bArr);
    }

    public static int b(q qVar) {
        int iR = qVar.r();
        int i10 = iR & ShapeTypes.VERTICAL_SCROLL;
        while ((iR & 128) == 128) {
            iR = qVar.r();
            i10 = (i10 << 7) | (iR & ShapeTypes.VERTICAL_SCROLL);
        }
        return i10;
    }

    public static Pair<Integer, k> c(q qVar, int i10, int i11) throws ParserException {
        k kVar;
        Pair<Integer, k> pairCreate;
        int i12;
        int i13;
        byte[] bArr;
        int i14 = qVar.f13437b;
        while (i14 - i10 < i11) {
            qVar.B(i14);
            int iC = qVar.c();
            y8.k.a("childAtomSize must be positive", iC > 0);
            if (qVar.c() == 1936289382) {
                int i15 = i14 + 8;
                int i16 = -1;
                int i17 = 0;
                String strO = null;
                Integer numValueOf = null;
                while (i15 - i14 < iC) {
                    qVar.B(i15);
                    int iC2 = qVar.c();
                    int iC3 = qVar.c();
                    if (iC3 == 1718775137) {
                        numValueOf = Integer.valueOf(qVar.c());
                    } else if (iC3 == 1935894637) {
                        qVar.C(4);
                        strO = qVar.o(4);
                    } else if (iC3 == 1935894633) {
                        i16 = i15;
                        i17 = iC2;
                    }
                    i15 += iC2;
                }
                if ("cenc".equals(strO) || "cbc1".equals(strO) || "cens".equals(strO) || "cbcs".equals(strO)) {
                    y8.k.a("frma atom is mandatory", numValueOf != null);
                    y8.k.a("schi atom is mandatory", i16 != -1);
                    int i18 = i16 + 8;
                    while (true) {
                        if (i18 - i16 >= i17) {
                            kVar = null;
                            break;
                        }
                        qVar.B(i18);
                        int iC4 = qVar.c();
                        if (qVar.c() == 1952804451) {
                            int iC5 = (qVar.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                            qVar.C(1);
                            if (iC5 == 0) {
                                qVar.C(1);
                                i12 = 0;
                                i13 = 0;
                            } else {
                                int iR = qVar.r();
                                int i19 = (iR & 240) >> 4;
                                i12 = iR & 15;
                                i13 = i19;
                            }
                            boolean z10 = qVar.r() == 1;
                            int iR2 = qVar.r();
                            byte[] bArr2 = new byte[16];
                            qVar.b(0, 16, bArr2);
                            if (z10 && iR2 == 0) {
                                int iR3 = qVar.r();
                                byte[] bArr3 = new byte[iR3];
                                qVar.b(0, iR3, bArr3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            kVar = new k(z10, strO, iR2, bArr2, i13, i12, bArr);
                            break;
                        }
                        i18 += iC4;
                    }
                    y8.k.a("tenc atom is mandatory", kVar != null);
                    int i20 = z.f13456a;
                    pairCreate = Pair.create(numValueOf, kVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i14 += iC;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:229:0x036b  */
    /* JADX WARN: Code duplicated, block: B:231:0x0376  */
    /* JADX WARN: Code duplicated, block: B:232:0x0378  */
    /* JADX WARN: Code duplicated, block: B:235:0x0387  */
    /* JADX WARN: Code duplicated, block: B:239:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:247:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:249:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:251:0x040d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0412  */
    /* JADX WARN: Code duplicated, block: B:255:0x043b  */
    /* JADX WARN: Code duplicated, block: B:266:0x0467  */
    /* JADX WARN: Code duplicated, block: B:268:0x0481  */
    /* JADX WARN: Code duplicated, block: B:270:0x0488  */
    /* JADX WARN: Code duplicated, block: B:272:0x049f  */
    /* JADX WARN: Code duplicated, block: B:273:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:275:0x04be  */
    /* JADX WARN: Code duplicated, block: B:277:0x04c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:281:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:283:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:285:0x0506  */
    /* JADX WARN: Code duplicated, block: B:287:0x050b  */
    /* JADX WARN: Code duplicated, block: B:288:0x0524  */
    /* JADX WARN: Code duplicated, block: B:290:0x0529  */
    /* JADX WARN: Code duplicated, block: B:291:0x0552  */
    /* JADX WARN: Code duplicated, block: B:293:0x0557  */
    /* JADX WARN: Code duplicated, block: B:296:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:299:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:300:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:302:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:303:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:307:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:309:0x05db  */
    /* JADX WARN: Code duplicated, block: B:313:0x05eb A[LOOP:2: B:305:0x05ca->B:313:0x05eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:317:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:319:0x060c  */
    /* JADX WARN: Code duplicated, block: B:321:0x0614  */
    /* JADX WARN: Code duplicated, block: B:542:0x04cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:550:0x062b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:0x05f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x05fb A[EDGE_INSN: B:552:0x05fb->B:315:0x05fb BREAK  A[LOOP:2: B:305:0x05ca->B:313:0x05eb], SYNTHETIC] */
    public static c d(q qVar, int i10, int i11, String str, com.google.android.exoplayer2.drm.b bVar, boolean z10) throws ParserException {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        com.google.android.exoplayer2.drm.b bVarL;
        String str2;
        int i17;
        byte[] bArr;
        int i18;
        int i19;
        int i20;
        int i21;
        c cVar;
        float fU;
        int i22;
        int i23;
        List<byte[]> list;
        String str3;
        List<byte[]> list2;
        String str4;
        int iW;
        int iW2;
        int iRound;
        int i24;
        int i25;
        int i26;
        com.google.android.exoplayer2.drm.b bVarL2;
        String str5;
        String str6;
        int i27;
        int i28;
        int i29;
        int iIntValue;
        String str7;
        List<byte[]> listOf;
        int i30;
        String str8;
        int iC;
        boolean z11;
        int iC2;
        String str9;
        int i31;
        boolean z12;
        int i32;
        boolean z13;
        int i33;
        String str10;
        int i34;
        int iC3;
        String str11;
        byte[] bArr2;
        int[] iArr;
        int[] iArr2;
        int i35;
        int iIntValue2;
        List<byte[]> listOf2;
        j0 j0Var;
        int i36;
        int iR;
        int i37;
        String str12;
        int iR2;
        int i38;
        String str13;
        ImmutableList immutableListOf;
        qVar.B(12);
        int iC4 = qVar.c();
        c cVar2 = new c(iC4);
        int i39 = 0;
        while (i39 < iC4) {
            int i40 = qVar.f13437b;
            int iC5 = qVar.c();
            String str14 = "childAtomSize must be positive";
            y8.k.a("childAtomSize must be positive", iC5 > 0);
            int iC6 = qVar.c();
            k[] kVarArr = cVar2.f11122a;
            if (iC6 == 1635148593 || iC6 == 1635148595 || iC6 == 1701733238 || iC6 == 1831958048 || iC6 == 1836070006 || iC6 == 1752589105 || iC6 == 1751479857 || iC6 == 1932670515 || iC6 == 1211250227 || iC6 == 1987063864 || iC6 == 1987063865 || iC6 == 1635135537 || iC6 == 1685479798 || iC6 == 1685479729 || iC6 == 1685481573 || iC6 == 1685481521) {
                i12 = iC4;
                i13 = i39;
                qVar.B(i40 + 8 + 8);
                qVar.C(16);
                int iW3 = qVar.w();
                int iW4 = qVar.w();
                qVar.C(50);
                int i41 = qVar.f13437b;
                if (iC6 == 1701733238) {
                    i14 = iC5;
                    i15 = i40;
                    Pair<Integer, k> pairC = c(qVar, i15, i14);
                    if (pairC != null) {
                        int iIntValue3 = ((Integer) pairC.first).intValue();
                        bVarL = bVar == null ? null : bVar.l(((k) pairC.second).f11219b);
                        kVarArr[i13] = (k) pairC.second;
                        i16 = iIntValue3;
                    } else {
                        i16 = iC6;
                        bVarL = bVar;
                    }
                    qVar.B(i41);
                } else {
                    i14 = iC5;
                    i15 = i40;
                    i16 = iC6;
                    bVarL = bVar;
                }
                if (i16 == 1831958048) {
                    str2 = "video/mpeg";
                } else {
                    str2 = i16 == 1211250227 ? "video/3gpp" : null;
                }
                String str15 = str2;
                int i42 = i41;
                com.google.android.exoplayer2.drm.b bVar2 = bVarL;
                int i43 = -1;
                byte[] bArrCopyOfRange = null;
                String str16 = null;
                float f10 = 1.0f;
                ByteBuffer byteBufferOrder = null;
                int i44 = -1;
                int i45 = -1;
                int i46 = -1;
                boolean z14 = false;
                List<byte[]> list3 = null;
                while (true) {
                    if (i42 - i15 >= i14) {
                        i17 = i43;
                        bArr = bArrCopyOfRange;
                        break;
                    }
                    qVar.B(i42);
                    int i47 = qVar.f13437b;
                    i17 = i43;
                    int iC7 = qVar.c();
                    bArr = bArrCopyOfRange;
                    if (iC7 == 0 && qVar.f13437b - i15 == i14) {
                        break;
                    }
                    y8.k.a(str14, iC7 > 0);
                    int iC8 = qVar.c();
                    String str17 = str14;
                    if (iC8 == 1635148611) {
                        y8.k.a(null, str15 == null);
                        qVar.B(i47 + 8);
                        la.a aVarA = la.a.a(qVar);
                        cVar2.f11124c = aVarA.f13802b;
                        if (!z14) {
                            f10 = aVarA.f13804e;
                        }
                        str3 = "video/avc";
                        list2 = aVarA.f13801a;
                        str4 = aVarA.f13805f;
                    } else {
                        if (iC8 == 1752589123) {
                            y8.k.a(null, str15 == null);
                            qVar.B(i47 + 8);
                            la.f fVarA = la.f.a(qVar);
                            cVar2.f11124c = fVarA.f13832b;
                            if (!z14) {
                                f10 = fVarA.f13833c;
                            }
                            str3 = "video/hevc";
                            list2 = fVarA.f13831a;
                            str4 = fVarA.d;
                        } else {
                            if (iC8 == 1685480259 || iC8 == 1685485123) {
                                iW3 = iW3;
                                cVar2 = cVar2;
                                iW4 = iW4;
                                i15 = i15;
                                i14 = i14;
                                i16 = i16;
                                fU = f10;
                                la.c cVarA = la.c.a(qVar);
                                if (cVarA != null) {
                                    str16 = cVarA.f13811a;
                                    str15 = "video/dolby-vision";
                                }
                            } else {
                                if (iC8 == 1987076931) {
                                    y8.k.a(null, str15 == null);
                                    str15 = i16 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                } else if (iC8 == 1635135811) {
                                    y8.k.a(null, str15 == null);
                                    str15 = "video/av01";
                                } else if (iC8 == 1668050025) {
                                    ByteBuffer byteBufferOrder2 = byteBufferOrder == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBufferOrder;
                                    byteBufferOrder2.position(21);
                                    byteBufferOrder2.putShort(qVar.n());
                                    byteBufferOrder2.putShort(qVar.n());
                                    byteBufferOrder = byteBufferOrder2;
                                } else if (iC8 == 1835295606) {
                                    if (byteBufferOrder == null) {
                                        byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                    }
                                    ByteBuffer byteBuffer = byteBufferOrder;
                                    short sN = qVar.n();
                                    short sN2 = qVar.n();
                                    short sN3 = qVar.n();
                                    short sN4 = qVar.n();
                                    short sN5 = qVar.n();
                                    short sN6 = qVar.n();
                                    float f11 = f10;
                                    short sN7 = qVar.n();
                                    short sN8 = qVar.n();
                                    long jS = qVar.s();
                                    long jS2 = qVar.s();
                                    byteBuffer.position(1);
                                    byteBuffer.putShort(sN5);
                                    byteBuffer.putShort(sN6);
                                    byteBuffer.putShort(sN);
                                    byteBuffer.putShort(sN2);
                                    byteBuffer.putShort(sN3);
                                    byteBuffer.putShort(sN4);
                                    byteBuffer.putShort(sN7);
                                    byteBuffer.putShort(sN8);
                                    byteBuffer.putShort((short) (jS / 10000));
                                    byteBuffer.putShort((short) (jS2 / 10000));
                                    byteBufferOrder = byteBuffer;
                                    list = list3;
                                    f10 = f11;
                                    list3 = list;
                                    fU = f10;
                                    bArrCopyOfRange = bArr;
                                } else {
                                    iW3 = iW3;
                                    cVar2 = cVar2;
                                    iW4 = iW4;
                                    i15 = i15;
                                    i14 = i14;
                                    i16 = i16;
                                    fU = f10;
                                    if (iC8 == 1681012275) {
                                        y8.k.a(null, str15 == null);
                                        str15 = "video/3gpp";
                                    } else if (iC8 == 1702061171) {
                                        y8.k.a(null, str15 == null);
                                        Pair pairA = a(i47, qVar);
                                        String str18 = (String) pairA.first;
                                        byte[] bArr3 = (byte[]) pairA.second;
                                        List<byte[]> listOf3 = bArr3 != null ? ImmutableList.of(bArr3) : list3;
                                        str15 = str18;
                                        list3 = listOf3;
                                    } else if (iC8 == 1885434736) {
                                        qVar.B(i47 + 8);
                                        fU = qVar.u() / qVar.u();
                                        bArrCopyOfRange = bArr;
                                        z14 = true;
                                    } else if (iC8 == 1937126244) {
                                        int i48 = i47 + 8;
                                        while (true) {
                                            if (i48 - i47 >= iC7) {
                                                bArrCopyOfRange = null;
                                                break;
                                            }
                                            qVar.B(i48);
                                            int iC9 = qVar.c();
                                            if (qVar.c() == 1886547818) {
                                                bArrCopyOfRange = Arrays.copyOfRange(qVar.f13436a, i48, iC9 + i48);
                                                break;
                                            }
                                            i48 += iC9;
                                        }
                                    } else if (iC8 == 1936995172) {
                                        int iR3 = qVar.r();
                                        qVar.C(3);
                                        if (iR3 == 0) {
                                            int iR4 = qVar.r();
                                            if (iR4 == 0) {
                                                i17 = 0;
                                            } else if (iR4 == 1) {
                                                i17 = 1;
                                            } else if (iR4 == 2) {
                                                i17 = 2;
                                            } else if (iR4 == 3) {
                                                i17 = 3;
                                            }
                                        }
                                    } else if (iC8 == 1668246642) {
                                        int iC10 = qVar.c();
                                        if (iC10 == 1852009592 || iC10 == 1852009571) {
                                            int iW5 = qVar.w();
                                            int iW6 = qVar.w();
                                            qVar.C(2);
                                            boolean z15 = iC7 == 19 && (qVar.r() & 128) != 0;
                                            if (iW5 == 1) {
                                                i22 = 1;
                                            } else if (iW5 != 9) {
                                                i22 = (iW5 == 4 || iW5 == 5 || iW5 == 6 || iW5 == 7) ? 2 : -1;
                                            } else {
                                                i22 = 6;
                                            }
                                            int i49 = z15 ? 1 : 2;
                                            if (iW6 != 1) {
                                                if (iW6 != 16) {
                                                    i23 = 7;
                                                    if (iW6 != 18) {
                                                        if (iW6 != 6 && iW6 != 7) {
                                                            i23 = -1;
                                                        }
                                                    }
                                                } else {
                                                    i23 = 6;
                                                }
                                                i44 = i23;
                                                i46 = i22;
                                                i45 = i49;
                                            }
                                            i23 = 3;
                                            i44 = i23;
                                            i46 = i22;
                                            i45 = i49;
                                        } else {
                                            String strValueOf = String.valueOf(f9.a.a(iC10));
                                            Log.w("AtomParsers", strValueOf.length() != 0 ? "Unsupported color type: ".concat(strValueOf) : new String("Unsupported color type: "));
                                        }
                                    }
                                }
                                list = list3;
                                list3 = list;
                                fU = f10;
                                bArrCopyOfRange = bArr;
                            }
                            bArrCopyOfRange = bArr;
                        }
                        i42 += iC7;
                        i43 = i17;
                        str14 = str17;
                        i16 = i16;
                        i15 = i15;
                        i14 = i14;
                        cVar2 = cVar2;
                        f10 = fU;
                        iW4 = iW4;
                        iW3 = iW3;
                    }
                    list = list2;
                    str16 = str4;
                    str15 = str3;
                    list3 = list;
                    fU = f10;
                    bArrCopyOfRange = bArr;
                    i42 += iC7;
                    i43 = i17;
                    str14 = str17;
                    i16 = i16;
                    i15 = i15;
                    i14 = i14;
                    cVar2 = cVar2;
                    f10 = fU;
                    iW4 = iW4;
                    iW3 = iW3;
                }
                int i50 = iW4;
                i18 = i15;
                i19 = i14;
                float f12 = f10;
                if (str15 == null) {
                    cVar = cVar2;
                } else {
                    j0.a aVar = new j0.a();
                    aVar.b(i10);
                    aVar.f6205k = str15;
                    aVar.f6202h = str16;
                    aVar.f6210p = iW3;
                    aVar.f6211q = i50;
                    aVar.t = f12;
                    aVar.f6213s = i11;
                    aVar.f6214u = bArr;
                    aVar.f6215v = i17;
                    aVar.f6207m = list3;
                    aVar.f6208n = bVar2;
                    int i51 = i46;
                    if (i51 == -1) {
                        i21 = i45;
                        i20 = i44;
                        if (i21 != -1 || i20 != -1 || byteBufferOrder != null) {
                        }
                        j0 j0Var2 = new j0(aVar);
                        cVar = cVar2;
                        cVar.f11123b = j0Var2;
                    } else {
                        i20 = i44;
                        i21 = i45;
                    }
                    aVar.f6216w = new la.b(i51, i21, i20, byteBufferOrder != null ? byteBufferOrder.array() : null);
                    j0 j0Var3 = new j0(aVar);
                    cVar = cVar2;
                    cVar.f11123b = j0Var3;
                }
            } else if (iC6 == 1836069985 || iC6 == 1701733217 || iC6 == 1633889587 || iC6 == 1700998451 || iC6 == 1633889588 || iC6 == 1835823201 || iC6 == 1685353315 || iC6 == 1685353317 || iC6 == 1685353320 || iC6 == 1685353324 || iC6 == 1685353336 || iC6 == 1935764850 || iC6 == 1935767394 || iC6 == 1819304813 || iC6 == 1936684916 || iC6 == 1953984371 || iC6 == 778924082 || iC6 == 778924083 || iC6 == 1835557169 || iC6 == 1835560241 || iC6 == 1634492771 || iC6 == 1634492791 || iC6 == 1970037111 || iC6 == 1332770163 || iC6 == 1716281667) {
                qVar.B(i40 + 8 + 8);
                if (z10) {
                    iW = qVar.w();
                    qVar.C(6);
                } else {
                    qVar.C(8);
                    iW = 0;
                }
                if (iW == 0 || iW == 1) {
                    iW2 = qVar.w();
                    qVar.C(6);
                    byte[] bArr4 = qVar.f13436a;
                    int i52 = qVar.f13437b;
                    int i53 = i52 + 1;
                    int i54 = (bArr4[i53] & 255) | ((bArr4[i52] & 255) << 8);
                    int i55 = i53 + 1 + 2;
                    qVar.f13437b = i55;
                    qVar.B(i55 - 4);
                    int iC11 = qVar.c();
                    if (iW == 1) {
                        qVar.C(16);
                    }
                    iRound = i54;
                    i24 = iC11;
                } else {
                    if (iW == 2) {
                        qVar.C(16);
                        iRound = (int) Math.round(Double.longBitsToDouble(qVar.k()));
                        iW2 = qVar.u();
                        qVar.C(20);
                        i24 = 0;
                    } else {
                        i12 = iC4;
                        i13 = i39;
                        i25 = i40;
                        i26 = iC5;
                    }
                    cVar = cVar2;
                    i19 = i26;
                    i18 = i25;
                }
                int i56 = qVar.f13437b;
                i12 = iC4;
                int iIntValue4 = iC6;
                if (iIntValue4 == 1701733217) {
                    Pair<Integer, k> pairC2 = c(qVar, i40, iC5);
                    if (pairC2 != null) {
                        iIntValue4 = ((Integer) pairC2.first).intValue();
                        bVarL2 = bVar == 0 ? null : bVar.l(((k) pairC2.second).f11219b);
                        kVarArr[i39] = (k) pairC2.second;
                    } else {
                        bVarL2 = bVar;
                    }
                    qVar.B(i56);
                } else {
                    iRound = iRound;
                    bVarL2 = bVar;
                }
                String str19 = "audio/ac4";
                int i57 = iW2;
                String str20 = "audio/ac3";
                if (iIntValue4 == 1633889587) {
                    str5 = "audio/ac3";
                } else if (iIntValue4 == 1700998451) {
                    str5 = "audio/eac3";
                } else if (iIntValue4 == 1633889588) {
                    str5 = "audio/ac4";
                } else if (iIntValue4 == 1685353315) {
                    str5 = "audio/vnd.dts";
                } else if (iIntValue4 == 1685353320 || iIntValue4 == 1685353324) {
                    str5 = "audio/vnd.dts.hd";
                } else if (iIntValue4 == 1685353317) {
                    str5 = "audio/vnd.dts.hd;profile=lbr";
                } else if (iIntValue4 == 1685353336) {
                    str5 = "audio/vnd.dts.uhd;profile=p2";
                } else if (iIntValue4 == 1935764850) {
                    str5 = "audio/3gpp";
                } else if (iIntValue4 == 1935767394) {
                    str5 = "audio/amr-wb";
                } else {
                    str6 = "audio/raw";
                    if (iIntValue4 == 1819304813 || iIntValue4 == 1936684916) {
                        i27 = 2;
                    } else if (iIntValue4 == 1953984371) {
                        i27 = 268435456;
                    } else if (iIntValue4 == 778924082 || iIntValue4 == 778924083) {
                        str5 = "audio/mpeg";
                    } else if (iIntValue4 == 1835557169) {
                        str5 = "audio/mha1";
                    } else if (iIntValue4 == 1835560241) {
                        str5 = "audio/mhm1";
                    } else if (iIntValue4 == 1634492771) {
                        str5 = "audio/alac";
                    } else if (iIntValue4 == 1634492791) {
                        str5 = "audio/g711-alaw";
                    } else if (iIntValue4 == 1970037111) {
                        str5 = "audio/g711-mlaw";
                    } else if (iIntValue4 == 1332770163) {
                        str5 = "audio/opus";
                    } else if (iIntValue4 == 1716281667) {
                        str5 = "audio/flac";
                    } else if (iIntValue4 == 1835823201) {
                        str5 = "audio/true-hd";
                    } else {
                        i27 = -1;
                        str6 = null;
                    }
                    i13 = i39;
                    i28 = i56;
                    i29 = iRound;
                    iIntValue = i57;
                    str7 = null;
                    listOf = null;
                    i30 = i27;
                    str8 = str6;
                    while (i28 - i40 < iC5) {
                        qVar.B(i28);
                        iC = qVar.c();
                        int i58 = iC5;
                        if (iC > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        y8.k.a(str14, z11);
                        iC2 = qVar.c();
                        int i59 = i40;
                        if (iC2 == 1835557187) {
                            int i60 = iC - 13;
                            byte[] bArr5 = new byte[i60];
                            str9 = str14;
                            qVar.B(i28 + 13);
                            qVar.b(0, i60, bArr5);
                            listOf = ImmutableList.of(bArr5);
                            i35 = iC;
                        } else {
                            str9 = str14;
                            i31 = 1702061171;
                            if (iC2 == 1702061171) {
                                if (z10 || iC2 != 2002876005) {
                                    iArr = v8.b.d;
                                    iArr2 = v8.b.f17019b;
                                    i35 = iC;
                                    if (iC2 == 1684103987) {
                                        qVar.B(i28 + 8);
                                        String string = Integer.toString(i10);
                                        int i61 = iArr2[(qVar.r() & 192) >> 6];
                                        iR2 = qVar.r();
                                        i38 = iArr[(iR2 & 56) >> 3];
                                        if ((iR2 & 4) != 0) {
                                            i38++;
                                        }
                                        j0.a aVar2 = new j0.a();
                                        aVar2.f6196a = string;
                                        aVar2.f6205k = str20;
                                        aVar2.x = i38;
                                        aVar2.f6217y = i61;
                                        aVar2.f6208n = bVarL2;
                                        aVar2.f6198c = str;
                                        cVar2.f11123b = new j0(aVar2);
                                    } else {
                                        if (iC2 == 1684366131) {
                                            qVar.B(i28 + 8);
                                            String string2 = Integer.toString(i10);
                                            qVar.C(2);
                                            int i62 = iArr2[(qVar.r() & 192) >> 6];
                                            iR = qVar.r();
                                            i37 = iArr[(iR & 14) >> 1];
                                            if ((iR & 1) != 0) {
                                                i37++;
                                            }
                                            if (((qVar.r() & 30) >> 1) > 0 && (qVar.r() & 2) != 0) {
                                                i37 += 2;
                                            }
                                            str20 = str20;
                                            if (qVar.f13438c - qVar.f13437b > 0 || (qVar.r() & 1) == 0) {
                                                str12 = "audio/eac3";
                                            } else {
                                                str12 = "audio/eac3-joc";
                                            }
                                            j0.a aVar3 = new j0.a();
                                            aVar3.f6196a = string2;
                                            aVar3.f6205k = str12;
                                            aVar3.x = i37;
                                            aVar3.f6217y = i62;
                                            aVar3.f6208n = bVarL2;
                                            aVar3.f6198c = str;
                                            j0Var = new j0(aVar3);
                                        } else {
                                            str20 = str20;
                                            if (iC2 == 1684103988) {
                                                qVar.B(i28 + 8);
                                                String string3 = Integer.toString(i10);
                                                qVar.C(1);
                                                if (((qVar.r() & 32) >> 5) == 1) {
                                                    i36 = 48000;
                                                } else {
                                                    i36 = 44100;
                                                }
                                                j0.a aVar4 = new j0.a();
                                                aVar4.f6196a = string3;
                                                aVar4.f6205k = str19;
                                                aVar4.x = 2;
                                                aVar4.f6217y = i36;
                                                aVar4.f6208n = bVarL2;
                                                aVar4.f6198c = str;
                                                j0Var = new j0(aVar4);
                                            } else {
                                                if (iC2 == 1684892784) {
                                                    if (i24 > 0) {
                                                        StringBuilder sb2 = new StringBuilder(60);
                                                        sb2.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                                        sb2.append(i24);
                                                        throw ParserException.createForMalformedContainer(sb2.toString(), null);
                                                    }
                                                    i29 = i24;
                                                    iIntValue = 2;
                                                } else if (iC2 == 1684305011) {
                                                    j0.a aVar5 = new j0.a();
                                                    aVar5.b(i10);
                                                    aVar5.f6205k = str8;
                                                    aVar5.x = iIntValue;
                                                    aVar5.f6217y = i29;
                                                    aVar5.f6208n = bVarL2;
                                                    aVar5.f6198c = str;
                                                    j0Var = new j0(aVar5);
                                                } else if (iC2 == 1682927731) {
                                                    int i63 = i35 - 8;
                                                    byte[] bArr6 = f11113a;
                                                    byte[] bArrCopyOf = Arrays.copyOf(bArr6, bArr6.length + i63);
                                                    qVar.B(i28 + 8);
                                                    qVar.b(bArr6.length, i63, bArrCopyOf);
                                                    listOf = o.d(bArrCopyOf);
                                                } else if (iC2 == 1684425825) {
                                                    int i64 = i35 - 12;
                                                    byte[] bArr7 = new byte[i64 + 4];
                                                    bArr7[0] = 102;
                                                    bArr7[1] = 76;
                                                    bArr7[2] = 97;
                                                    bArr7[3] = Field.INCLUDEPICTURE;
                                                    qVar.B(i28 + 12);
                                                    qVar.b(4, i64, bArr7);
                                                    listOf = ImmutableList.of(bArr7);
                                                } else if (iC2 == 1634492771) {
                                                    int i65 = i35 - 12;
                                                    byte[] bArr8 = new byte[i65];
                                                    qVar.B(i28 + 12);
                                                    qVar.b(0, i65, bArr8);
                                                    q qVar2 = new q(bArr8);
                                                    qVar2.B(9);
                                                    int iR5 = qVar2.r();
                                                    qVar2.B(20);
                                                    Pair pairCreate = Pair.create(Integer.valueOf(qVar2.u()), Integer.valueOf(iR5));
                                                    iIntValue2 = ((Integer) pairCreate.first).intValue();
                                                    iIntValue = ((Integer) pairCreate.second).intValue();
                                                    listOf2 = ImmutableList.of(bArr8);
                                                }
                                                iIntValue2 = i29;
                                                listOf2 = listOf;
                                            }
                                        }
                                        cVar2.f11123b = j0Var;
                                        iIntValue2 = i29;
                                        listOf2 = listOf;
                                    }
                                    listOf = listOf2;
                                    i29 = iIntValue2;
                                    i33 = i35;
                                    str14 = str9;
                                    str10 = str19;
                                    i28 += i33;
                                    str19 = str10;
                                    iC5 = i58;
                                    i40 = i59;
                                    str20 = str20;
                                } else {
                                    i31 = 1702061171;
                                }
                            }
                            z12 = false;
                            if (iC2 == i31) {
                                i32 = i28;
                                i33 = iC;
                                str14 = str9;
                                i34 = -1;
                                str10 = str19;
                            } else {
                                i32 = qVar.f13437b;
                                if (i32 >= i28) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                y8.k.a(null, z13);
                                while (true) {
                                    i33 = iC;
                                    if (i32 - i28 < i33) {
                                        str10 = str19;
                                        str14 = str9;
                                        i32 = -1;
                                        break;
                                    }
                                    qVar.B(i32);
                                    iC3 = qVar.c();
                                    str14 = str9;
                                    if (iC3 > 0) {
                                        z12 = true;
                                    }
                                    y8.k.a(str14, z12);
                                    str10 = str19;
                                    if (qVar.c() == 1702061171) {
                                        break;
                                    }
                                    i32 += iC3;
                                    str9 = str14;
                                    str19 = str10;
                                    z12 = false;
                                    iC = i33;
                                }
                                i34 = -1;
                            }
                            if (i32 != i34) {
                                Pair pairA2 = a(i32, qVar);
                                str11 = (String) pairA2.first;
                                bArr2 = (byte[]) pairA2.second;
                                if (bArr2 != null) {
                                    if ("audio/mp4a-latm".equals(str11)) {
                                        v8.a.C0210a c0210aC = v8.a.c(bArr2);
                                        int i66 = c0210aC.f17015a;
                                        int i67 = c0210aC.f17016b;
                                        str7 = c0210aC.f17017c;
                                        i29 = i66;
                                        iIntValue = i67;
                                    }
                                    listOf = ImmutableList.of(bArr2);
                                }
                                str7 = str7;
                                str8 = str11;
                            }
                            i28 += i33;
                            str19 = str10;
                            iC5 = i58;
                            i40 = i59;
                            str20 = str20;
                        }
                        str20 = str20;
                        iIntValue2 = i29;
                        listOf2 = listOf;
                        listOf = listOf2;
                        i29 = iIntValue2;
                        i33 = i35;
                        str14 = str9;
                        str10 = str19;
                        i28 += i33;
                        str19 = str10;
                        iC5 = i58;
                        i40 = i59;
                        str20 = str20;
                    }
                    i25 = i40;
                    i26 = iC5;
                    if (cVar2.f11123b == null && str8 != null) {
                        j0.a aVar6 = new j0.a();
                        aVar6.b(i10);
                        aVar6.f6205k = str8;
                        aVar6.f6202h = str7;
                        aVar6.x = iIntValue;
                        aVar6.f6217y = i29;
                        aVar6.f6218z = i30;
                        aVar6.f6207m = listOf;
                        aVar6.f6208n = bVarL2;
                        aVar6.f6198c = str;
                        cVar2.f11123b = new j0(aVar6);
                    }
                    cVar = cVar2;
                    i19 = i26;
                    i18 = i25;
                }
                str6 = str5;
                i27 = -1;
                i13 = i39;
                i28 = i56;
                i29 = iRound;
                iIntValue = i57;
                str7 = null;
                listOf = null;
                i30 = i27;
                str8 = str6;
                while (i28 - i40 < iC5) {
                    qVar.B(i28);
                    iC = qVar.c();
                    int i510 = iC5;
                    if (iC > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    y8.k.a(str14, z11);
                    iC2 = qVar.c();
                    int i511 = i40;
                    if (iC2 == 1835557187) {
                        int i68 = iC - 13;
                        byte[] bArr9 = new byte[i68];
                        str9 = str14;
                        qVar.B(i28 + 13);
                        qVar.b(0, i68, bArr9);
                        listOf = ImmutableList.of(bArr9);
                        i35 = iC;
                    } else {
                        str9 = str14;
                        i31 = 1702061171;
                        if (iC2 == 1702061171) {
                            if (z10) {
                            }
                            iArr = v8.b.d;
                            iArr2 = v8.b.f17019b;
                            i35 = iC;
                            if (iC2 == 1684103987) {
                                qVar.B(i28 + 8);
                                String string4 = Integer.toString(i10);
                                int i69 = iArr2[(qVar.r() & 192) >> 6];
                                iR2 = qVar.r();
                                i38 = iArr[(iR2 & 56) >> 3];
                                if ((iR2 & 4) != 0) {
                                    i38++;
                                }
                                j0.a aVar7 = new j0.a();
                                aVar7.f6196a = string4;
                                aVar7.f6205k = str20;
                                aVar7.x = i38;
                                aVar7.f6217y = i69;
                                aVar7.f6208n = bVarL2;
                                aVar7.f6198c = str;
                                cVar2.f11123b = new j0(aVar7);
                            } else {
                                if (iC2 == 1684366131) {
                                    qVar.B(i28 + 8);
                                    String string5 = Integer.toString(i10);
                                    qVar.C(2);
                                    int i610 = iArr2[(qVar.r() & 192) >> 6];
                                    iR = qVar.r();
                                    i37 = iArr[(iR & 14) >> 1];
                                    if ((iR & 1) != 0) {
                                        i37++;
                                    }
                                    if (((qVar.r() & 30) >> 1) > 0) {
                                        i37 += 2;
                                    }
                                    str20 = str20;
                                    if (qVar.f13438c - qVar.f13437b > 0) {
                                        str12 = "audio/eac3";
                                    } else {
                                        str12 = "audio/eac3";
                                    }
                                    j0.a aVar8 = new j0.a();
                                    aVar8.f6196a = string5;
                                    aVar8.f6205k = str12;
                                    aVar8.x = i37;
                                    aVar8.f6217y = i610;
                                    aVar8.f6208n = bVarL2;
                                    aVar8.f6198c = str;
                                    j0Var = new j0(aVar8);
                                } else {
                                    str20 = str20;
                                    if (iC2 == 1684103988) {
                                        qVar.B(i28 + 8);
                                        String string6 = Integer.toString(i10);
                                        qVar.C(1);
                                        if (((qVar.r() & 32) >> 5) == 1) {
                                            i36 = 48000;
                                        } else {
                                            i36 = 44100;
                                        }
                                        j0.a aVar9 = new j0.a();
                                        aVar9.f6196a = string6;
                                        aVar9.f6205k = str19;
                                        aVar9.x = 2;
                                        aVar9.f6217y = i36;
                                        aVar9.f6208n = bVarL2;
                                        aVar9.f6198c = str;
                                        j0Var = new j0(aVar9);
                                    } else {
                                        if (iC2 == 1684892784) {
                                            if (i24 > 0) {
                                                StringBuilder sb3 = new StringBuilder(60);
                                                sb3.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                                sb3.append(i24);
                                                throw ParserException.createForMalformedContainer(sb3.toString(), null);
                                            }
                                            i29 = i24;
                                            iIntValue = 2;
                                        } else if (iC2 == 1684305011) {
                                            j0.a aVar10 = new j0.a();
                                            aVar10.b(i10);
                                            aVar10.f6205k = str8;
                                            aVar10.x = iIntValue;
                                            aVar10.f6217y = i29;
                                            aVar10.f6208n = bVarL2;
                                            aVar10.f6198c = str;
                                            j0Var = new j0(aVar10);
                                        } else if (iC2 == 1682927731) {
                                            int i611 = i35 - 8;
                                            byte[] bArr10 = f11113a;
                                            byte[] bArrCopyOf2 = Arrays.copyOf(bArr10, bArr10.length + i611);
                                            qVar.B(i28 + 8);
                                            qVar.b(bArr10.length, i611, bArrCopyOf2);
                                            listOf = o.d(bArrCopyOf2);
                                        } else if (iC2 == 1684425825) {
                                            int i612 = i35 - 12;
                                            byte[] bArr11 = new byte[i612 + 4];
                                            bArr11[0] = 102;
                                            bArr11[1] = 76;
                                            bArr11[2] = 97;
                                            bArr11[3] = Field.INCLUDEPICTURE;
                                            qVar.B(i28 + 12);
                                            qVar.b(4, i612, bArr11);
                                            listOf = ImmutableList.of(bArr11);
                                        } else if (iC2 == 1634492771) {
                                            int i613 = i35 - 12;
                                            byte[] bArr12 = new byte[i613];
                                            qVar.B(i28 + 12);
                                            qVar.b(0, i613, bArr12);
                                            q qVar3 = new q(bArr12);
                                            qVar3.B(9);
                                            int iR6 = qVar3.r();
                                            qVar3.B(20);
                                            Pair pairCreate2 = Pair.create(Integer.valueOf(qVar3.u()), Integer.valueOf(iR6));
                                            iIntValue2 = ((Integer) pairCreate2.first).intValue();
                                            iIntValue = ((Integer) pairCreate2.second).intValue();
                                            listOf2 = ImmutableList.of(bArr12);
                                        }
                                        iIntValue2 = i29;
                                        listOf2 = listOf;
                                    }
                                }
                                cVar2.f11123b = j0Var;
                                iIntValue2 = i29;
                                listOf2 = listOf;
                            }
                            listOf = listOf2;
                            i29 = iIntValue2;
                            i33 = i35;
                            str14 = str9;
                            str10 = str19;
                            i28 += i33;
                            str19 = str10;
                            iC5 = i510;
                            i40 = i511;
                            str20 = str20;
                        }
                        z12 = false;
                        if (iC2 == i31) {
                            i32 = i28;
                            i33 = iC;
                            str14 = str9;
                            i34 = -1;
                            str10 = str19;
                        } else {
                            i32 = qVar.f13437b;
                            if (i32 >= i28) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            y8.k.a(null, z13);
                            while (true) {
                                i33 = iC;
                                if (i32 - i28 < i33) {
                                    str10 = str19;
                                    str14 = str9;
                                    i32 = -1;
                                    break;
                                }
                                qVar.B(i32);
                                iC3 = qVar.c();
                                str14 = str9;
                                if (iC3 > 0) {
                                    z12 = true;
                                }
                                y8.k.a(str14, z12);
                                str10 = str19;
                                if (qVar.c() == 1702061171) {
                                    break;
                                    break;
                                }
                                i32 += iC3;
                                str9 = str14;
                                str19 = str10;
                                z12 = false;
                                iC = i33;
                            }
                            i34 = -1;
                        }
                        if (i32 != i34) {
                            Pair pairA3 = a(i32, qVar);
                            str11 = (String) pairA3.first;
                            bArr2 = (byte[]) pairA3.second;
                            if (bArr2 != null) {
                                if ("audio/mp4a-latm".equals(str11)) {
                                    v8.a.C0210a c0210aC2 = v8.a.c(bArr2);
                                    int i614 = c0210aC2.f17015a;
                                    int i615 = c0210aC2.f17016b;
                                    str7 = c0210aC2.f17017c;
                                    i29 = i614;
                                    iIntValue = i615;
                                }
                                listOf = ImmutableList.of(bArr2);
                            }
                            str7 = str7;
                            str8 = str11;
                        }
                        i28 += i33;
                        str19 = str10;
                        iC5 = i510;
                        i40 = i511;
                        str20 = str20;
                    }
                    str20 = str20;
                    iIntValue2 = i29;
                    listOf2 = listOf;
                    listOf = listOf2;
                    i29 = iIntValue2;
                    i33 = i35;
                    str14 = str9;
                    str10 = str19;
                    i28 += i33;
                    str19 = str10;
                    iC5 = i510;
                    i40 = i511;
                    str20 = str20;
                }
                i25 = i40;
                i26 = iC5;
                if (cVar2.f11123b == null) {
                    j0.a aVar11 = new j0.a();
                    aVar11.b(i10);
                    aVar11.f6205k = str8;
                    aVar11.f6202h = str7;
                    aVar11.x = iIntValue;
                    aVar11.f6217y = i29;
                    aVar11.f6218z = i30;
                    aVar11.f6207m = listOf;
                    aVar11.f6208n = bVarL2;
                    aVar11.f6198c = str;
                    cVar2.f11123b = new j0(aVar11);
                }
                cVar = cVar2;
                i19 = i26;
                i18 = i25;
            } else {
                if (iC6 == 1414810956 || iC6 == 1954034535 || iC6 == 2004251764 || iC6 == 1937010800 || iC6 == 1664495672) {
                    qVar.B(i40 + 8 + 8);
                    String str21 = "application/ttml+xml";
                    long j10 = Long.MAX_VALUE;
                    if (iC6 == 1414810956) {
                        str13 = str21;
                        immutableListOf = null;
                    } else if (iC6 == 1954034535) {
                        int i70 = (iC5 - 8) - 8;
                        byte[] bArr13 = new byte[i70];
                        qVar.b(0, i70, bArr13);
                        immutableListOf = ImmutableList.of(bArr13);
                        str13 = "application/x-quicktime-tx3g";
                    } else {
                        if (iC6 == 2004251764) {
                            str21 = "application/x-mp4-vtt";
                        } else if (iC6 == 1937010800) {
                            j10 = 0;
                        } else {
                            if (iC6 != 1664495672) {
                                throw new IllegalStateException();
                            }
                            cVar2.d = 1;
                            str21 = "application/x-mp4-cea-608";
                        }
                        str13 = str21;
                        immutableListOf = null;
                    }
                    j0.a aVar12 = new j0.a();
                    aVar12.b(i10);
                    aVar12.f6205k = str13;
                    aVar12.f6198c = str;
                    aVar12.f6209o = j10;
                    aVar12.f6207m = immutableListOf;
                    cVar2.f11123b = new j0(aVar12);
                } else if (iC6 == 1835365492) {
                    qVar.B(i40 + 8 + 8);
                    if (iC6 == 1835365492) {
                        qVar.l();
                        String strL = qVar.l();
                        if (strL != null) {
                            j0.a aVar13 = new j0.a();
                            aVar13.b(i10);
                            aVar13.f6205k = strL;
                            cVar2.f11123b = new j0(aVar13);
                        }
                    }
                } else if (iC6 == 1667329389) {
                    j0.a aVar14 = new j0.a();
                    aVar14.b(i10);
                    aVar14.f6205k = "application/x-camera-motion";
                    cVar2.f11123b = new j0(aVar14);
                }
                i12 = iC4;
                cVar = cVar2;
                i13 = i39;
                i18 = i40;
                i19 = iC5;
            }
            qVar.B(i18 + i19);
            i39 = i13 + 1;
            cVar2 = cVar;
            iC4 = i12;
        }
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0282  */
    /* JADX WARN: Code duplicated, block: B:122:0x0292  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:129:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:131:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:134:0x0309  */
    /* JADX WARN: Code duplicated, block: B:136:0x031f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0328  */
    /* JADX WARN: Code duplicated, block: B:139:0x0334  */
    /* JADX WARN: Code duplicated, block: B:142:0x0352  */
    /* JADX WARN: Code duplicated, block: B:143:0x0355  */
    /* JADX WARN: Code duplicated, block: B:146:0x035f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0362  */
    /* JADX WARN: Code duplicated, block: B:150:0x0383  */
    /* JADX WARN: Code duplicated, block: B:151:0x038b  */
    /* JADX WARN: Code duplicated, block: B:153:0x038e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0397  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:161:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:173:0x03da  */
    /* JADX WARN: Code duplicated, block: B:176:0x03e6 A[LOOP:1: B:174:0x03e0->B:176:0x03e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x03f9 A[LOOP:2: B:178:0x03f7->B:179:0x03f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x0415  */
    /* JADX WARN: Code duplicated, block: B:184:0x0429 A[LOOP:4: B:183:0x0427->B:184:0x0429, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x046f  */
    /* JADX WARN: Code duplicated, block: B:190:0x049a  */
    /* JADX WARN: Code duplicated, block: B:192:0x049e  */
    /* JADX WARN: Code duplicated, block: B:194:0x04a4 A[LOOP:11: B:191:0x049c->B:194:0x04a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x04d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x04db A[ADDED_TO_REGION, LOOP:12: B:199:0x04db->B:201:0x04df, LOOP_START, PHI: r16 r42 r43
  0x04db: PHI (r16v10 int) = (r16v5 int), (r16v11 int) binds: [B:198:0x04d9, B:201:0x04df] A[DONT_GENERATE, DONT_INLINE]
  0x04db: PHI (r42v4 int) = (r42v1 int), (r42v5 int) binds: [B:198:0x04d9, B:201:0x04df] A[DONT_GENERATE, DONT_INLINE]
  0x04db: PHI (r43v3 int) = (r43v1 int), (r43v5 int) binds: [B:198:0x04d9, B:201:0x04df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:200:0x04dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:208:0x0500  */
    /* JADX WARN: Code duplicated, block: B:209:0x0502  */
    /* JADX WARN: Code duplicated, block: B:212:0x0507  */
    /* JADX WARN: Code duplicated, block: B:214:0x050e  */
    /* JADX WARN: Code duplicated, block: B:217:0x0521 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x052e  */
    /* JADX WARN: Code duplicated, block: B:224:0x055d A[DONT_INVERT, LOOP:13: B:224:0x055d->B:228:0x0567, LOOP_START, PHI: r16
  0x055d: PHI (r16v7 int) = (r16v5 int), (r16v8 int) binds: [B:223:0x055b, B:228:0x0567] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:225:0x055f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0567 A[LOOP:13: B:224:0x055d->B:228:0x0567, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:229:0x056d A[EDGE_INSN: B:229:0x056d->B:230:0x056e BREAK  A[LOOP:13: B:224:0x055d->B:228:0x0567]] */
    /* JADX WARN: Code duplicated, block: B:231:0x0570 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x0580  */
    /* JADX WARN: Code duplicated, block: B:241:0x0584  */
    /* JADX WARN: Code duplicated, block: B:242:0x0587  */
    /* JADX WARN: Code duplicated, block: B:247:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:248:0x0600  */
    /* JADX WARN: Code duplicated, block: B:250:0x0608 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:274:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:277:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:284:0x070a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:287:0x0710  */
    /* JADX WARN: Code duplicated, block: B:288:0x0712  */
    /* JADX WARN: Code duplicated, block: B:292:0x0723  */
    /* JADX WARN: Code duplicated, block: B:294:0x072b  */
    /* JADX WARN: Code duplicated, block: B:297:0x0752  */
    /* JADX WARN: Code duplicated, block: B:302:0x0763  */
    /* JADX WARN: Code duplicated, block: B:303:0x0765  */
    /* JADX WARN: Code duplicated, block: B:305:0x076b  */
    /* JADX WARN: Code duplicated, block: B:310:0x077e  */
    /* JADX WARN: Code duplicated, block: B:313:0x0783  */
    /* JADX WARN: Code duplicated, block: B:314:0x0787  */
    /* JADX WARN: Code duplicated, block: B:316:0x078a  */
    /* JADX WARN: Code duplicated, block: B:317:0x078e  */
    /* JADX WARN: Code duplicated, block: B:319:0x0792  */
    /* JADX WARN: Code duplicated, block: B:321:0x0796  */
    /* JADX WARN: Code duplicated, block: B:322:0x079a  */
    /* JADX WARN: Code duplicated, block: B:326:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:328:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:329:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:331:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:333:0x0800  */
    /* JADX WARN: Code duplicated, block: B:347:0x0856 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x075c A[ADDED_TO_REGION, EDGE_INSN: B:359:0x075c->B:300:0x075c BREAK  A[LOOP:7: B:295:0x074c->B:299:0x0757], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0807 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x04c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x054c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x04b9 A[EDGE_INSN: B:371:0x04b9->B:195:0x04b9 BREAK  A[LOOP:11: B:191:0x049c->B:194:0x04a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x056d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x0565 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x010e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0119 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0122  */
    /* JADX WARN: Code duplicated, block: B:75:0x012d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0140  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x0156  */
    /* JADX WARN: Code duplicated, block: B:86:0x0190  */
    /* JADX WARN: Code duplicated, block: B:87:0x0193  */
    /* JADX WARN: Code duplicated, block: B:90:0x019e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a0  */
    public static ArrayList e(f9.a.C0114a c0114a, y8.q qVar, long j10, com.google.android.exoplayer2.drm.b bVar, boolean z10, boolean z11, com.google.common.base.c cVar) throws ParserException {
        int i10;
        boolean z12;
        long jS;
        int i11;
        int iC;
        int i12;
        q qVar2;
        int i13;
        long jS2;
        long jE;
        int iC2;
        int i14;
        int i15;
        int i16;
        Pair pairCreate;
        c cVarD;
        long j11;
        long[] jArr;
        long[] jArr2;
        j jVar;
        f9.a.C0114a c0114aB;
        Pair pairCreate2;
        j jVar2;
        f9.a.C0114a c0114aB2;
        f9.a.b bVarC;
        j0 j0Var;
        f9.a.b bVarC2;
        InterfaceC0115b eVar;
        int iB;
        f9.a.b bVarC3;
        boolean z13;
        f9.a.b bVarC4;
        q qVar3;
        f9.a.b bVarC5;
        q qVar4;
        a aVar;
        int iU;
        int iU2;
        int iU3;
        int iU4;
        int i17;
        q qVar5;
        int iU5;
        int iU6;
        int iA;
        int i18;
        boolean z14;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int i19;
        int i20;
        int i21;
        long j12;
        long j13;
        int iC3;
        int iU7;
        int iU8;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z15;
        int i26;
        String str;
        long[] jArr3;
        int[] iArr;
        int i27;
        long[] jArr4;
        long j14;
        boolean zA;
        int i28;
        int i29;
        int iC4;
        int i30;
        int iU9;
        int iC5;
        long jE2;
        long j15;
        long[] jArr5;
        int length;
        int i31;
        long[] jArr6;
        int i32;
        int[] iArr2;
        int i33;
        long[] jArr7;
        int[] iArr3;
        boolean z16;
        int[] iArr4;
        int[] iArr5;
        int i34;
        boolean z17;
        int i35;
        int i36;
        long[] jArr8;
        boolean z18;
        long[] jArr9;
        int[] iArr6;
        int[] iArr7;
        long[] jArr10;
        int i37;
        int i38;
        long j16;
        m mVar;
        long j17;
        int i39;
        int i40;
        int[] iArr8;
        int[] iArr9;
        long j18;
        int i41;
        int i42;
        int i43;
        int i44;
        boolean z19;
        int i45;
        long[] jArr11;
        int[] iArr10;
        long j19;
        int i46;
        int i47;
        int i48;
        long[] jArr12;
        int[] iArr11;
        int[] iArr12;
        int i49;
        int i50;
        int i51;
        long j20;
        int iMax;
        int i52;
        int i53;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        int i54 = 0;
        while (true) {
            ArrayList arrayList3 = c0114a.d;
            if (i54 >= arrayList3.size()) {
                return arrayList2;
            }
            f9.a.C0114a c0114a2 = (f9.a.C0114a) arrayList3.get(i54);
            if (c0114a2.f11109a != 1953653099) {
                arrayList = arrayList2;
                i16 = i54;
            } else {
                f9.a.b bVarC6 = c0114a.c(1836476516);
                bVarC6.getClass();
                f9.a.C0114a c0114aB3 = c0114a2.b(1835297121);
                c0114aB3.getClass();
                f9.a.b bVarC7 = c0114aB3.c(1751411826);
                bVarC7.getClass();
                q qVar6 = bVarC7.f11112b;
                qVar6.B(16);
                int iC6 = qVar6.c();
                if (iC6 == 1936684398) {
                    i10 = 1;
                } else if (iC6 == 1986618469) {
                    i10 = 2;
                } else if (iC6 == 1952807028 || iC6 == 1935832172 || iC6 == 1937072756 || iC6 == 1668047728) {
                    i10 = 3;
                } else {
                    i10 = iC6 == 1835365473 ? 5 : -1;
                }
                if (i10 == -1) {
                    arrayList2 = arrayList2;
                    i16 = i54;
                } else {
                    f9.a.b bVarC8 = c0114a2.c(1953196132);
                    bVarC8.getClass();
                    q qVar7 = bVarC8.f11112b;
                    qVar7.B(8);
                    int iC7 = (qVar7.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                    qVar7.C(iC7 != 0 ? 16 : 8);
                    int iC8 = qVar7.c();
                    qVar7.C(4);
                    int i55 = qVar7.f13437b;
                    int i56 = iC7 == 0 ? 4 : 8;
                    int i57 = 0;
                    while (true) {
                        if (i57 >= i56) {
                            z12 = true;
                            break;
                        }
                        if (qVar7.f13436a[i55 + i57] != -1) {
                            z12 = false;
                            break;
                        }
                        i57++;
                    }
                    if (z12) {
                        qVar7.C(i56);
                    } else {
                        jS = iC7 == 0 ? qVar7.s() : qVar7.v();
                        if (jS != 0) {
                            i11 = 16;
                        }
                        qVar7.C(i11);
                        iC = qVar7.c();
                        int iC9 = qVar7.c();
                        qVar7.C(4);
                        int iC10 = qVar7.c();
                        int iC11 = qVar7.c();
                        if (iC != 0 && iC9 == 65536 && iC10 == -65536 && iC11 == 0) {
                            i12 = 90;
                        } else if (iC != 0 && iC9 == -65536 && iC10 == 65536 && iC11 == 0) {
                            i12 = 270;
                        } else if (iC != -65536 && iC9 == 0 && iC10 == 0 && iC11 == -65536) {
                            i12 = ShapeTypes.MATH_EQUAL;
                        } else {
                            i12 = 0;
                        }
                        if (j10 != -9223372036854775807L) {
                            jS = j10;
                        }
                        qVar2 = bVarC6.f11112b;
                        qVar2.B(8);
                        if (((qVar2.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) == 0) {
                            i13 = 8;
                        } else {
                            i13 = 16;
                        }
                        qVar2.C(i13);
                        jS2 = qVar2.s();
                        jE = jS != -9223372036854775807L ? z.E(jS, 1000000L, jS2) : -9223372036854775807L;
                        f9.a.C0114a c0114aB4 = c0114aB3.b(1835626086);
                        c0114aB4.getClass();
                        f9.a.C0114a c0114aB5 = c0114aB4.b(1937007212);
                        c0114aB5.getClass();
                        f9.a.b bVarC9 = c0114aB3.c(1835296868);
                        bVarC9.getClass();
                        q qVar8 = bVarC9.f11112b;
                        qVar8.B(8);
                        iC2 = (qVar8.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                        if (iC2 == 0) {
                            i14 = 8;
                        } else {
                            i14 = 16;
                        }
                        qVar8.C(i14);
                        long jS3 = qVar8.s();
                        if (iC2 == 0) {
                            i15 = 4;
                        } else {
                            i15 = 8;
                        }
                        qVar8.C(i15);
                        int iW = qVar8.w();
                        i16 = i54;
                        StringBuilder sb2 = new StringBuilder(3);
                        sb2.append((char) (((iW >> 10) & 31) + 96));
                        sb2.append((char) (((iW >> 5) & 31) + 96));
                        sb2.append((char) ((iW & 31) + 96));
                        pairCreate = Pair.create(Long.valueOf(jS3), sb2.toString());
                        f9.a.b bVarC10 = c0114aB5.c(1937011556);
                        bVarC10.getClass();
                        cVarD = d(bVarC10.f11112b, iC8, i12, (String) pairCreate.second, bVar, z11);
                        if (!z10 || (c0114aB = c0114a2.b(1701082227)) == null) {
                            arrayList2 = arrayList2;
                            j11 = jE;
                        } else {
                            f9.a.b bVarC11 = c0114aB.c(1701606260);
                            if (bVarC11 == null) {
                                j11 = jE;
                                pairCreate2 = null;
                            } else {
                                q qVar9 = bVarC11.f11112b;
                                qVar9.B(8);
                                int iC12 = (qVar9.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                int iU10 = qVar9.u();
                                long[] jArr13 = new long[iU10];
                                long[] jArr14 = new long[iU10];
                                int i58 = 0;
                                while (i58 < iU10) {
                                    int i59 = iU10;
                                    jArr13[i58] = iC12 == 1 ? qVar9.v() : qVar9.s();
                                    jArr14[i58] = iC12 == 1 ? qVar9.k() : qVar9.c();
                                    if (qVar9.n() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    qVar9.C(2);
                                    i58++;
                                    iU10 = i59;
                                    jE = jE;
                                }
                                j11 = jE;
                                pairCreate2 = Pair.create(jArr13, jArr14);
                            }
                            if (pairCreate2 != null) {
                                long[] jArr15 = (long[]) pairCreate2.first;
                                jArr2 = (long[]) pairCreate2.second;
                                jArr = jArr15;
                            }
                            if (cVarD.f11123b != null) {
                                jVar = new j(iC8, i10, ((Long) pairCreate.first).longValue(), jS2, j11, cVarD.f11123b, cVarD.d, cVarD.f11122a, cVarD.f11124c, jArr, jArr2);
                            }
                            jVar2 = (j) cVar.apply(jVar);
                            if (jVar2 == null) {
                                arrayList = arrayList2;
                            } else {
                                f9.a.C0114a c0114aB6 = c0114a2.b(1835297121);
                                c0114aB6.getClass();
                                f9.a.C0114a c0114aB7 = c0114aB6.b(1835626086);
                                c0114aB7.getClass();
                                c0114aB2 = c0114aB7.b(1937007212);
                                c0114aB2.getClass();
                                bVarC = c0114aB2.c(1937011578);
                                j0Var = jVar2.f11212f;
                                if (bVarC != null) {
                                    eVar = new d(bVarC, j0Var);
                                } else {
                                    bVarC2 = c0114aB2.c(1937013298);
                                    if (bVarC2 != null) {
                                        throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
                                    }
                                    eVar = new e(bVarC2);
                                }
                                iB = eVar.b();
                                if (iB == 0) {
                                    mVar = new m(jVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                                } else {
                                    bVarC3 = c0114aB2.c(1937007471);
                                    if (bVarC3 == null) {
                                        bVarC3 = c0114aB2.c(1668232756);
                                        bVarC3.getClass();
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    f9.a.b bVarC12 = c0114aB2.c(1937011555);
                                    bVarC12.getClass();
                                    f9.a.b bVarC13 = c0114aB2.c(1937011827);
                                    bVarC13.getClass();
                                    bVarC4 = c0114aB2.c(1937011571);
                                    if (bVarC4 != null) {
                                        qVar3 = bVarC4.f11112b;
                                    } else {
                                        qVar3 = null;
                                    }
                                    bVarC5 = c0114aB2.c(1668576371);
                                    if (bVarC5 != null) {
                                        qVar4 = bVarC5.f11112b;
                                    } else {
                                        qVar4 = null;
                                    }
                                    aVar = new a(bVarC12.f11112b, bVarC3.f11112b, z13);
                                    q qVar10 = bVarC13.f11112b;
                                    qVar10.B(12);
                                    iU = qVar10.u() - 1;
                                    iU2 = qVar10.u();
                                    iU3 = qVar10.u();
                                    if (qVar4 != null) {
                                        qVar4.B(12);
                                        iU4 = qVar4.u();
                                    } else {
                                        iU4 = 0;
                                    }
                                    if (qVar3 != null) {
                                        qVar3.B(12);
                                        iU5 = qVar3.u();
                                        if (iU5 > 0) {
                                            i17 = -1;
                                            iU6 = qVar3.u() - 1;
                                        } else {
                                            i17 = -1;
                                            qVar5 = null;
                                        }
                                        iA = eVar.a();
                                        i18 = iU6;
                                        String str2 = j0Var.f6183l;
                                        if (iA == i17 && (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iU == 0 && iU4 == 0 && iU5 == 0)) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            i45 = aVar.f11114a;
                                            jArr11 = new long[i45];
                                            iArr10 = new int[i45];
                                            while (aVar.a()) {
                                                int i60 = aVar.f11115b;
                                                jArr11[i60] = aVar.d;
                                                iArr10[i60] = aVar.f11116c;
                                            }
                                            j19 = iU3;
                                            i46 = 8192 / iA;
                                            i48 = 0;
                                            for (i47 = 0; i47 < i45; i47++) {
                                                int i61 = iArr10[i47];
                                                int i62 = z.f13456a;
                                                i48 += ((i61 + i46) - 1) / i46;
                                            }
                                            jArr12 = new long[i48];
                                            iArr11 = new int[i48];
                                            jArr4 = new long[i48];
                                            iArr12 = new int[i48];
                                            i49 = 0;
                                            i50 = 0;
                                            i27 = 0;
                                            i51 = 0;
                                            while (i50 < i45) {
                                                int i63 = iArr10[i50];
                                                j20 = jArr11[i50];
                                                int i64 = i51;
                                                int i65 = i45;
                                                iMax = i27;
                                                i52 = i64;
                                                long[] jArr16 = jArr11;
                                                i53 = i63;
                                                while (i53 > 0) {
                                                    int iMin = Math.min(i46, i53);
                                                    jArr12[i52] = j20;
                                                    int[] iArr13 = iArr10;
                                                    int i66 = iA * iMin;
                                                    iArr11[i52] = i66;
                                                    iMax = Math.max(iMax, i66);
                                                    jArr4[i52] = ((long) i49) * j19;
                                                    iArr12[i52] = 1;
                                                    j20 += (long) iArr11[i52];
                                                    i49 += iMin;
                                                    i53 -= iMin;
                                                    i52++;
                                                    iArr10 = iArr13;
                                                    i46 = i46;
                                                }
                                                i50++;
                                                jArr11 = jArr16;
                                                int i67 = i52;
                                                i27 = iMax;
                                                i45 = i65;
                                                i51 = i67;
                                            }
                                            j14 = j19 * ((long) i49);
                                            jArr3 = jArr12;
                                            iArrCopyOf2 = iArr12;
                                            iArr = iArr11;
                                        } else {
                                            jArrCopyOf = new long[iB];
                                            iArrCopyOf = new int[iB];
                                            jArrCopyOf2 = new long[iB];
                                            iArrCopyOf2 = new int[iB];
                                            int i68 = iU;
                                            i19 = 0;
                                            i20 = 0;
                                            i21 = 0;
                                            j12 = 0;
                                            j13 = 0;
                                            iC3 = 0;
                                            iU7 = 0;
                                            iU8 = i18;
                                            int i69 = iU4;
                                            i22 = iU3;
                                            i23 = iU2;
                                            i24 = i69;
                                            while (true) {
                                                if (i20 < iB) {
                                                    i25 = i23;
                                                    break;
                                                }
                                                zA = true;
                                                while (i21 == 0) {
                                                    zA = aVar.a();
                                                    if (zA) {
                                                        break;
                                                    }
                                                    int i70 = i23;
                                                    long j21 = aVar.d;
                                                    i21 = aVar.f11116c;
                                                    j13 = j21;
                                                    i23 = i70;
                                                    i22 = i22;
                                                    iB = iB;
                                                }
                                                i28 = iB;
                                                i25 = i23;
                                                i29 = i22;
                                                if (!zA) {
                                                    Log.w("AtomParsers", "Unexpected end of chunk data");
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                                    iB = i20;
                                                    break;
                                                }
                                                if (qVar4 != null) {
                                                    while (iU7 == 0 && i24 > 0) {
                                                        iU7 = qVar4.u();
                                                        iC3 = qVar4.c();
                                                        i24--;
                                                    }
                                                    iU7--;
                                                }
                                                int i71 = iC3;
                                                jArrCopyOf[i20] = j13;
                                                iC4 = eVar.c();
                                                iArrCopyOf[i20] = iC4;
                                                if (iC4 > i19) {
                                                    i19 = iC4;
                                                }
                                                jArrCopyOf2[i20] = j12 + ((long) i71);
                                                if (qVar3 == null) {
                                                    i30 = 1;
                                                } else {
                                                    i30 = 0;
                                                }
                                                iArrCopyOf2[i20] = i30;
                                                if (i20 == iU8) {
                                                    iArrCopyOf2[i20] = 1;
                                                    iU5--;
                                                    if (iU5 > 0) {
                                                        qVar3.getClass();
                                                        iU8 = qVar3.u() - 1;
                                                    }
                                                }
                                                int i72 = iU8;
                                                j12 += (long) i29;
                                                iU9 = i25 - 1;
                                                if (iU9 == 0 || i68 <= 0) {
                                                    iC5 = i29;
                                                } else {
                                                    iU9 = qVar10.u();
                                                    iC5 = qVar10.c();
                                                    i68--;
                                                }
                                                i23 = iU9;
                                                j13 += (long) iArrCopyOf[i20];
                                                i21--;
                                                i20++;
                                                iC3 = i71;
                                                jArrCopyOf = jArrCopyOf;
                                                iArrCopyOf = iArrCopyOf;
                                                iB = i28;
                                                i22 = iC5;
                                                iU8 = i72;
                                            }
                                            int i73 = i21;
                                            long j22 = j12 + ((long) iC3);
                                            if (qVar4 != null) {
                                                z15 = true;
                                                break;
                                            }
                                            while (true) {
                                                if (i24 > 0) {
                                                    z15 = true;
                                                    break;
                                                }
                                                if (qVar4.u() != 0) {
                                                    z15 = false;
                                                    break;
                                                }
                                                qVar4.c();
                                                i24--;
                                            }
                                            if (iU5 != 0 && i25 == 0 && i73 == 0 && i68 == 0) {
                                                i26 = iU7;
                                                if (i26 == 0 && z15) {
                                                    jVar2 = jVar2;
                                                }
                                                jArr3 = jArrCopyOf;
                                                iArr = iArrCopyOf;
                                                i27 = i19;
                                                jArr4 = jArrCopyOf2;
                                                j14 = j22;
                                            } else {
                                                i26 = iU7;
                                            }
                                            if (z15) {
                                                str = "";
                                            } else {
                                                str = ", ctts invalid";
                                            }
                                            StringBuilder sb3 = new StringBuilder(str.length() + 262);
                                            sb3.append("Inconsistent stbl box for track ");
                                            jVar2 = jVar2;
                                            sb3.append(jVar2.f11208a);
                                            sb3.append(": remainingSynchronizationSamples ");
                                            sb3.append(iU5);
                                            sb3.append(", remainingSamplesAtTimestampDelta ");
                                            sb3.append(i25);
                                            sb3.append(", remainingSamplesInChunk ");
                                            sb3.append(i73);
                                            sb3.append(", remainingTimestampDeltaChanges ");
                                            sb3.append(i68);
                                            sb3.append(", remainingSamplesAtTimestampOffset ");
                                            sb3.append(i26);
                                            sb3.append(str);
                                            Log.w("AtomParsers", sb3.toString());
                                            jArr3 = jArrCopyOf;
                                            iArr = iArrCopyOf;
                                            i27 = i19;
                                            jArr4 = jArrCopyOf2;
                                            j14 = j22;
                                        }
                                        jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                                        j15 = jVar2.f11210c;
                                        jArr5 = jVar2.f11214h;
                                        if (jArr5 == null) {
                                            z.F(jArr4, j15);
                                            mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                                        } else {
                                            length = jArr5.length;
                                            i31 = jVar2.f11209b;
                                            jArr6 = jVar2.f11215i;
                                            if (length == 1 || i31 != 1 || jArr4.length < 2) {
                                                i32 = iB;
                                                iArr2 = iArr;
                                                i33 = i31;
                                                jArr7 = jArr6;
                                                iArr3 = iArrCopyOf2;
                                            } else {
                                                jArr6.getClass();
                                                long j23 = jArr6[0];
                                                i33 = i31;
                                                i32 = iB;
                                                iArr2 = iArr;
                                                long jE3 = z.E(jArr5[0], jVar2.f11210c, jVar2.d) + j23;
                                                int length2 = jArr4.length - 1;
                                                jArr7 = jArr6;
                                                int iH = z.h(4, 0, length2);
                                                iArr3 = iArrCopyOf2;
                                                int iH2 = z.h(jArr4.length - 4, 0, length2);
                                                long j24 = jArr4[0];
                                                if (j24 <= j23 && j23 < jArr4[iH] && jArr4[iH2] < jE3 && jE3 <= j14) {
                                                    long j25 = j14 - jE3;
                                                    int i74 = j0Var.f6195z;
                                                    long jE4 = z.E(j23 - j24, i74, jVar2.f11210c);
                                                    long jE5 = z.E(j25, i74, jVar2.f11210c);
                                                    if ((jE4 != 0 || jE5 != 0) && jE4 <= 2147483647L && jE5 <= 2147483647L) {
                                                        qVar.f19016a = (int) jE4;
                                                        qVar.f19017b = (int) jE5;
                                                        z.F(jArr4, j15);
                                                        mVar = new m(jVar2, jArr3, iArr2, i27, jArr4, iArr3, z.E(jArr5[0], 1000000L, jVar2.d));
                                                    }
                                                }
                                            }
                                            if (jArr5.length == 1 || jArr5[0] != 0) {
                                                if (i33 == 1) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                iArr4 = new int[jArr5.length];
                                                iArr5 = new int[jArr5.length];
                                                jArr7.getClass();
                                                i34 = 0;
                                                z17 = false;
                                                i35 = 0;
                                                i36 = 0;
                                                while (i34 < jArr5.length) {
                                                    j18 = jArr7[i34];
                                                    if (j18 != -1) {
                                                        i41 = i34;
                                                        i42 = i36;
                                                        long jE6 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                        iArr4[i41] = z.f(jArr4, j18, true);
                                                        iArr5[i41] = z.b(jArr4, j18 + jE6, z16);
                                                        while (true) {
                                                            i43 = iArr4[i41];
                                                            i44 = iArr5[i41];
                                                            if (i43 < i44 || (iArr3[i43] & 1) != 0) {
                                                                break;
                                                            }
                                                            iArr4[i41] = i43 + 1;
                                                        }
                                                        int i75 = (i44 - i43) + i35;
                                                        if (i42 != i43) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        z17 = z19 | z17;
                                                        i35 = i75;
                                                        i36 = i44;
                                                    } else {
                                                        i41 = i34;
                                                    }
                                                    i34 = i41 + 1;
                                                    jArr5 = jArr5;
                                                }
                                                jArr8 = jArr5;
                                                z18 = z17 | (i35 != i32);
                                                if (z18) {
                                                    jArr9 = new long[i35];
                                                } else {
                                                    jArr9 = jArr3;
                                                }
                                                if (z18) {
                                                    iArr6 = new int[i35];
                                                } else {
                                                    iArr6 = iArr2;
                                                }
                                                if (z18) {
                                                    i27 = 0;
                                                }
                                                if (z18) {
                                                    iArr7 = new int[i35];
                                                } else {
                                                    iArr7 = iArr3;
                                                }
                                                jArr10 = new long[i35];
                                                int i76 = i27;
                                                i37 = 0;
                                                i38 = 0;
                                                j16 = 0;
                                                while (i37 < jArr8.length) {
                                                    j17 = jArr7[i37];
                                                    i39 = iArr4[i37];
                                                    int[] iArr14 = iArr4;
                                                    i40 = iArr5[i37];
                                                    int[] iArr15 = iArr5;
                                                    if (z18) {
                                                        int i77 = i40 - i39;
                                                        System.arraycopy(jArr3, i39, jArr9, i38, i77);
                                                        iArr9 = iArr2;
                                                        System.arraycopy(iArr9, i39, iArr6, i38, i77);
                                                        iArr8 = iArr3;
                                                        System.arraycopy(iArr8, i39, iArr7, i38, i77);
                                                    } else {
                                                        iArr8 = iArr3;
                                                        iArr9 = iArr2;
                                                    }
                                                    while (i39 < i40) {
                                                        int i78 = i40;
                                                        long[] jArr17 = jArr4;
                                                        int[] iArr16 = iArr8;
                                                        int[] iArr17 = iArr7;
                                                        int i79 = i39;
                                                        jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                        if (!z18 && iArr6[i38] > i76) {
                                                            i76 = iArr9[i79];
                                                        }
                                                        i38++;
                                                        i39 = i79 + 1;
                                                        i40 = i78;
                                                        iArr7 = iArr17;
                                                        jArr4 = jArr17;
                                                        iArr8 = iArr16;
                                                    }
                                                    j16 += jArr8[i37];
                                                    i37++;
                                                    iArr4 = iArr14;
                                                    iArr5 = iArr15;
                                                    iArr7 = iArr7;
                                                    iArr3 = iArr8;
                                                    iArr2 = iArr9;
                                                    jArr3 = jArr3;
                                                }
                                                mVar = new m(jVar2, jArr9, iArr6, i76, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                            } else {
                                                jArr7.getClass();
                                                long j26 = jArr7[0];
                                                for (int i80 = 0; i80 < jArr4.length; i80++) {
                                                    jArr4[i80] = z.E(jArr4[i80] - j26, 1000000L, jVar2.f11210c);
                                                }
                                                mVar = new m(jVar2, jArr3, iArr2, i27, jArr4, iArr3, z.E(j14 - j26, 1000000L, jVar2.f11210c));
                                            }
                                        }
                                    } else {
                                        i17 = -1;
                                        qVar5 = qVar3;
                                        iU5 = 0;
                                    }
                                    qVar3 = qVar5;
                                    iU6 = -1;
                                    iA = eVar.a();
                                    i18 = iU6;
                                    String str3 = j0Var.f6183l;
                                    if (iA == i17) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        i45 = aVar.f11114a;
                                        jArr11 = new long[i45];
                                        iArr10 = new int[i45];
                                        while (aVar.a()) {
                                            int i610 = aVar.f11115b;
                                            jArr11[i610] = aVar.d;
                                            iArr10[i610] = aVar.f11116c;
                                        }
                                        j19 = iU3;
                                        i46 = 8192 / iA;
                                        i48 = 0;
                                        while (i47 < i45) {
                                            int i611 = iArr10[i47];
                                            int i612 = z.f13456a;
                                            i48 += ((i611 + i46) - 1) / i46;
                                        }
                                        jArr12 = new long[i48];
                                        iArr11 = new int[i48];
                                        jArr4 = new long[i48];
                                        iArr12 = new int[i48];
                                        i49 = 0;
                                        i50 = 0;
                                        i27 = 0;
                                        i51 = 0;
                                        while (i50 < i45) {
                                            int i613 = iArr10[i50];
                                            j20 = jArr11[i50];
                                            int i614 = i51;
                                            int i615 = i45;
                                            iMax = i27;
                                            i52 = i614;
                                            long[] jArr18 = jArr11;
                                            i53 = i613;
                                            while (i53 > 0) {
                                                int iMin2 = Math.min(i46, i53);
                                                jArr12[i52] = j20;
                                                int[] iArr18 = iArr10;
                                                int i616 = iA * iMin2;
                                                iArr11[i52] = i616;
                                                iMax = Math.max(iMax, i616);
                                                jArr4[i52] = ((long) i49) * j19;
                                                iArr12[i52] = 1;
                                                j20 += (long) iArr11[i52];
                                                i49 += iMin2;
                                                i53 -= iMin2;
                                                i52++;
                                                iArr10 = iArr18;
                                                i46 = i46;
                                            }
                                            i50++;
                                            jArr11 = jArr18;
                                            int i617 = i52;
                                            i27 = iMax;
                                            i45 = i615;
                                            i51 = i617;
                                        }
                                        j14 = j19 * ((long) i49);
                                        jArr3 = jArr12;
                                        iArrCopyOf2 = iArr12;
                                        iArr = iArr11;
                                    } else {
                                        jArrCopyOf = new long[iB];
                                        iArrCopyOf = new int[iB];
                                        jArrCopyOf2 = new long[iB];
                                        iArrCopyOf2 = new int[iB];
                                        int i618 = iU;
                                        i19 = 0;
                                        i20 = 0;
                                        i21 = 0;
                                        j12 = 0;
                                        j13 = 0;
                                        iC3 = 0;
                                        iU7 = 0;
                                        iU8 = i18;
                                        int i619 = iU4;
                                        i22 = iU3;
                                        i23 = iU2;
                                        i24 = i619;
                                        while (true) {
                                            if (i20 < iB) {
                                                i25 = i23;
                                                break;
                                            }
                                            zA = true;
                                            while (i21 == 0) {
                                                zA = aVar.a();
                                                if (zA) {
                                                    break;
                                                    break;
                                                }
                                                int i710 = i23;
                                                long j27 = aVar.d;
                                                i21 = aVar.f11116c;
                                                j13 = j27;
                                                i23 = i710;
                                                i22 = i22;
                                                iB = iB;
                                            }
                                            i28 = iB;
                                            i25 = i23;
                                            i29 = i22;
                                            if (!zA) {
                                                Log.w("AtomParsers", "Unexpected end of chunk data");
                                                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                                iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                                iB = i20;
                                                break;
                                            }
                                            if (qVar4 != null) {
                                                while (iU7 == 0) {
                                                    iU7 = qVar4.u();
                                                    iC3 = qVar4.c();
                                                    i24--;
                                                }
                                                iU7--;
                                            }
                                            int i711 = iC3;
                                            jArrCopyOf[i20] = j13;
                                            iC4 = eVar.c();
                                            iArrCopyOf[i20] = iC4;
                                            if (iC4 > i19) {
                                                i19 = iC4;
                                            }
                                            jArrCopyOf2[i20] = j12 + ((long) i711);
                                            if (qVar3 == null) {
                                                i30 = 1;
                                            } else {
                                                i30 = 0;
                                            }
                                            iArrCopyOf2[i20] = i30;
                                            if (i20 == iU8) {
                                                iArrCopyOf2[i20] = 1;
                                                iU5--;
                                                if (iU5 > 0) {
                                                    qVar3.getClass();
                                                    iU8 = qVar3.u() - 1;
                                                }
                                            }
                                            int i712 = iU8;
                                            j12 += (long) i29;
                                            iU9 = i25 - 1;
                                            if (iU9 == 0) {
                                                iC5 = i29;
                                            } else {
                                                iC5 = i29;
                                            }
                                            i23 = iU9;
                                            j13 += (long) iArrCopyOf[i20];
                                            i21--;
                                            i20++;
                                            iC3 = i711;
                                            jArrCopyOf = jArrCopyOf;
                                            iArrCopyOf = iArrCopyOf;
                                            iB = i28;
                                            i22 = iC5;
                                            iU8 = i712;
                                        }
                                        int i713 = i21;
                                        long j28 = j12 + ((long) iC3);
                                        if (qVar4 != null) {
                                            z15 = true;
                                            break;
                                        }
                                        while (true) {
                                            if (i24 > 0) {
                                                z15 = true;
                                                break;
                                            }
                                            if (qVar4.u() != 0) {
                                                z15 = false;
                                                break;
                                            }
                                            qVar4.c();
                                            i24--;
                                        }
                                        if (iU5 != 0) {
                                            i26 = iU7;
                                            if (z15) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            StringBuilder sb4 = new StringBuilder(str.length() + 262);
                                            sb4.append("Inconsistent stbl box for track ");
                                            jVar2 = jVar2;
                                            sb4.append(jVar2.f11208a);
                                            sb4.append(": remainingSynchronizationSamples ");
                                            sb4.append(iU5);
                                            sb4.append(", remainingSamplesAtTimestampDelta ");
                                            sb4.append(i25);
                                            sb4.append(", remainingSamplesInChunk ");
                                            sb4.append(i713);
                                            sb4.append(", remainingTimestampDeltaChanges ");
                                            sb4.append(i618);
                                            sb4.append(", remainingSamplesAtTimestampOffset ");
                                            sb4.append(i26);
                                            sb4.append(str);
                                            Log.w("AtomParsers", sb4.toString());
                                        } else {
                                            i26 = iU7;
                                            if (z15) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            StringBuilder sb5 = new StringBuilder(str.length() + 262);
                                            sb5.append("Inconsistent stbl box for track ");
                                            jVar2 = jVar2;
                                            sb5.append(jVar2.f11208a);
                                            sb5.append(": remainingSynchronizationSamples ");
                                            sb5.append(iU5);
                                            sb5.append(", remainingSamplesAtTimestampDelta ");
                                            sb5.append(i25);
                                            sb5.append(", remainingSamplesInChunk ");
                                            sb5.append(i713);
                                            sb5.append(", remainingTimestampDeltaChanges ");
                                            sb5.append(i618);
                                            sb5.append(", remainingSamplesAtTimestampOffset ");
                                            sb5.append(i26);
                                            sb5.append(str);
                                            Log.w("AtomParsers", sb5.toString());
                                        }
                                        jArr3 = jArrCopyOf;
                                        iArr = iArrCopyOf;
                                        i27 = i19;
                                        jArr4 = jArrCopyOf2;
                                        j14 = j28;
                                    }
                                    jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                                    j15 = jVar2.f11210c;
                                    jArr5 = jVar2.f11214h;
                                    if (jArr5 == null) {
                                        z.F(jArr4, j15);
                                        mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                                    } else {
                                        length = jArr5.length;
                                        i31 = jVar2.f11209b;
                                        jArr6 = jVar2.f11215i;
                                        if (length == 1) {
                                            i32 = iB;
                                            iArr2 = iArr;
                                            i33 = i31;
                                            jArr7 = jArr6;
                                            iArr3 = iArrCopyOf2;
                                            if (jArr5.length == 1) {
                                            }
                                            if (i33 == 1) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            iArr4 = new int[jArr5.length];
                                            iArr5 = new int[jArr5.length];
                                            jArr7.getClass();
                                            i34 = 0;
                                            z17 = false;
                                            i35 = 0;
                                            i36 = 0;
                                            while (i34 < jArr5.length) {
                                                j18 = jArr7[i34];
                                                if (j18 != -1) {
                                                    i41 = i34;
                                                    i42 = i36;
                                                    long jE7 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                    iArr4[i41] = z.f(jArr4, j18, true);
                                                    iArr5[i41] = z.b(jArr4, j18 + jE7, z16);
                                                    while (true) {
                                                        i43 = iArr4[i41];
                                                        i44 = iArr5[i41];
                                                        if (i43 < i44) {
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr4[i41] = i43 + 1;
                                                    }
                                                    int i714 = (i44 - i43) + i35;
                                                    if (i42 != i43) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    z17 = z19 | z17;
                                                    i35 = i714;
                                                    i36 = i44;
                                                } else {
                                                    i41 = i34;
                                                }
                                                i34 = i41 + 1;
                                                jArr5 = jArr5;
                                            }
                                            jArr8 = jArr5;
                                            z18 = z17 | (i35 != i32);
                                            if (z18) {
                                                jArr9 = new long[i35];
                                            } else {
                                                jArr9 = jArr3;
                                            }
                                            if (z18) {
                                                iArr6 = new int[i35];
                                            } else {
                                                iArr6 = iArr2;
                                            }
                                            if (z18) {
                                                i27 = 0;
                                            }
                                            if (z18) {
                                                iArr7 = new int[i35];
                                            } else {
                                                iArr7 = iArr3;
                                            }
                                            jArr10 = new long[i35];
                                            int i715 = i27;
                                            i37 = 0;
                                            i38 = 0;
                                            j16 = 0;
                                            while (i37 < jArr8.length) {
                                                j17 = jArr7[i37];
                                                i39 = iArr4[i37];
                                                int[] iArr19 = iArr4;
                                                i40 = iArr5[i37];
                                                int[] iArr110 = iArr5;
                                                if (z18) {
                                                    int i716 = i40 - i39;
                                                    System.arraycopy(jArr3, i39, jArr9, i38, i716);
                                                    iArr9 = iArr2;
                                                    System.arraycopy(iArr9, i39, iArr6, i38, i716);
                                                    iArr8 = iArr3;
                                                    System.arraycopy(iArr8, i39, iArr7, i38, i716);
                                                } else {
                                                    iArr8 = iArr3;
                                                    iArr9 = iArr2;
                                                }
                                                while (i39 < i40) {
                                                    int i717 = i40;
                                                    long[] jArr19 = jArr4;
                                                    int[] iArr111 = iArr8;
                                                    int[] iArr112 = iArr7;
                                                    int i718 = i39;
                                                    jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                    if (!z18) {
                                                    }
                                                    i38++;
                                                    i39 = i718 + 1;
                                                    i40 = i717;
                                                    iArr7 = iArr112;
                                                    jArr4 = jArr19;
                                                    iArr8 = iArr111;
                                                }
                                                j16 += jArr8[i37];
                                                i37++;
                                                iArr4 = iArr19;
                                                iArr5 = iArr110;
                                                iArr7 = iArr7;
                                                iArr3 = iArr8;
                                                iArr2 = iArr9;
                                                jArr3 = jArr3;
                                            }
                                            mVar = new m(jVar2, jArr9, iArr6, i715, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                        } else {
                                            i32 = iB;
                                            iArr2 = iArr;
                                            i33 = i31;
                                            jArr7 = jArr6;
                                            iArr3 = iArrCopyOf2;
                                            if (jArr5.length == 1) {
                                            }
                                            if (i33 == 1) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            iArr4 = new int[jArr5.length];
                                            iArr5 = new int[jArr5.length];
                                            jArr7.getClass();
                                            i34 = 0;
                                            z17 = false;
                                            i35 = 0;
                                            i36 = 0;
                                            while (i34 < jArr5.length) {
                                                j18 = jArr7[i34];
                                                if (j18 != -1) {
                                                    i41 = i34;
                                                    i42 = i36;
                                                    long jE8 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                    iArr4[i41] = z.f(jArr4, j18, true);
                                                    iArr5[i41] = z.b(jArr4, j18 + jE8, z16);
                                                    while (true) {
                                                        i43 = iArr4[i41];
                                                        i44 = iArr5[i41];
                                                        if (i43 < i44) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr4[i41] = i43 + 1;
                                                    }
                                                    int i719 = (i44 - i43) + i35;
                                                    if (i42 != i43) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    z17 = z19 | z17;
                                                    i35 = i719;
                                                    i36 = i44;
                                                } else {
                                                    i41 = i34;
                                                }
                                                i34 = i41 + 1;
                                                jArr5 = jArr5;
                                            }
                                            jArr8 = jArr5;
                                            z18 = z17 | (i35 != i32);
                                            if (z18) {
                                                jArr9 = new long[i35];
                                            } else {
                                                jArr9 = jArr3;
                                            }
                                            if (z18) {
                                                iArr6 = new int[i35];
                                            } else {
                                                iArr6 = iArr2;
                                            }
                                            if (z18) {
                                                i27 = 0;
                                            }
                                            if (z18) {
                                                iArr7 = new int[i35];
                                            } else {
                                                iArr7 = iArr3;
                                            }
                                            jArr10 = new long[i35];
                                            int i7110 = i27;
                                            i37 = 0;
                                            i38 = 0;
                                            j16 = 0;
                                            while (i37 < jArr8.length) {
                                                j17 = jArr7[i37];
                                                i39 = iArr4[i37];
                                                int[] iArr113 = iArr4;
                                                i40 = iArr5[i37];
                                                int[] iArr114 = iArr5;
                                                if (z18) {
                                                    int i7111 = i40 - i39;
                                                    System.arraycopy(jArr3, i39, jArr9, i38, i7111);
                                                    iArr9 = iArr2;
                                                    System.arraycopy(iArr9, i39, iArr6, i38, i7111);
                                                    iArr8 = iArr3;
                                                    System.arraycopy(iArr8, i39, iArr7, i38, i7111);
                                                } else {
                                                    iArr8 = iArr3;
                                                    iArr9 = iArr2;
                                                }
                                                while (i39 < i40) {
                                                    int i7112 = i40;
                                                    long[] jArr110 = jArr4;
                                                    int[] iArr115 = iArr8;
                                                    int[] iArr116 = iArr7;
                                                    int i7113 = i39;
                                                    jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                    if (!z18) {
                                                    }
                                                    i38++;
                                                    i39 = i7113 + 1;
                                                    i40 = i7112;
                                                    iArr7 = iArr116;
                                                    jArr4 = jArr110;
                                                    iArr8 = iArr115;
                                                }
                                                j16 += jArr8[i37];
                                                i37++;
                                                iArr4 = iArr113;
                                                iArr5 = iArr114;
                                                iArr7 = iArr7;
                                                iArr3 = iArr8;
                                                iArr2 = iArr9;
                                                jArr3 = jArr3;
                                            }
                                            mVar = new m(jVar2, jArr9, iArr6, i7110, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                        }
                                    }
                                }
                                arrayList = arrayList2;
                                arrayList.add(mVar);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        if (cVarD.f11123b != null) {
                            jVar = new j(iC8, i10, ((Long) pairCreate.first).longValue(), jS2, j11, cVarD.f11123b, cVarD.d, cVarD.f11122a, cVarD.f11124c, jArr, jArr2);
                        }
                        jVar2 = (j) cVar.apply(jVar);
                        if (jVar2 == null) {
                            arrayList = arrayList2;
                        } else {
                            f9.a.C0114a c0114aB8 = c0114a2.b(1835297121);
                            c0114aB8.getClass();
                            f9.a.C0114a c0114aB9 = c0114aB8.b(1835626086);
                            c0114aB9.getClass();
                            c0114aB2 = c0114aB9.b(1937007212);
                            c0114aB2.getClass();
                            bVarC = c0114aB2.c(1937011578);
                            j0Var = jVar2.f11212f;
                            if (bVarC != null) {
                                eVar = new d(bVarC, j0Var);
                            } else {
                                bVarC2 = c0114aB2.c(1937013298);
                                if (bVarC2 != null) {
                                    throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
                                }
                                eVar = new e(bVarC2);
                            }
                            iB = eVar.b();
                            if (iB == 0) {
                                mVar = new m(jVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                            } else {
                                bVarC3 = c0114aB2.c(1937007471);
                                if (bVarC3 == null) {
                                    bVarC3 = c0114aB2.c(1668232756);
                                    bVarC3.getClass();
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                f9.a.b bVarC14 = c0114aB2.c(1937011555);
                                bVarC14.getClass();
                                f9.a.b bVarC15 = c0114aB2.c(1937011827);
                                bVarC15.getClass();
                                bVarC4 = c0114aB2.c(1937011571);
                                if (bVarC4 != null) {
                                    qVar3 = bVarC4.f11112b;
                                } else {
                                    qVar3 = null;
                                }
                                bVarC5 = c0114aB2.c(1668576371);
                                if (bVarC5 != null) {
                                    qVar4 = bVarC5.f11112b;
                                } else {
                                    qVar4 = null;
                                }
                                aVar = new a(bVarC14.f11112b, bVarC3.f11112b, z13);
                                q qVar11 = bVarC15.f11112b;
                                qVar11.B(12);
                                iU = qVar11.u() - 1;
                                iU2 = qVar11.u();
                                iU3 = qVar11.u();
                                if (qVar4 != null) {
                                    qVar4.B(12);
                                    iU4 = qVar4.u();
                                } else {
                                    iU4 = 0;
                                }
                                if (qVar3 != null) {
                                    qVar3.B(12);
                                    iU5 = qVar3.u();
                                    if (iU5 > 0) {
                                        i17 = -1;
                                        iU6 = qVar3.u() - 1;
                                    } else {
                                        i17 = -1;
                                        qVar5 = null;
                                    }
                                    iA = eVar.a();
                                    i18 = iU6;
                                    String str4 = j0Var.f6183l;
                                    if (iA == i17) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        i45 = aVar.f11114a;
                                        jArr11 = new long[i45];
                                        iArr10 = new int[i45];
                                        while (aVar.a()) {
                                            int i6110 = aVar.f11115b;
                                            jArr11[i6110] = aVar.d;
                                            iArr10[i6110] = aVar.f11116c;
                                        }
                                        j19 = iU3;
                                        i46 = 8192 / iA;
                                        i48 = 0;
                                        while (i47 < i45) {
                                            int i6111 = iArr10[i47];
                                            int i6112 = z.f13456a;
                                            i48 += ((i6111 + i46) - 1) / i46;
                                        }
                                        jArr12 = new long[i48];
                                        iArr11 = new int[i48];
                                        jArr4 = new long[i48];
                                        iArr12 = new int[i48];
                                        i49 = 0;
                                        i50 = 0;
                                        i27 = 0;
                                        i51 = 0;
                                        while (i50 < i45) {
                                            int i6113 = iArr10[i50];
                                            j20 = jArr11[i50];
                                            int i6114 = i51;
                                            int i6115 = i45;
                                            iMax = i27;
                                            i52 = i6114;
                                            long[] jArr111 = jArr11;
                                            i53 = i6113;
                                            while (i53 > 0) {
                                                int iMin3 = Math.min(i46, i53);
                                                jArr12[i52] = j20;
                                                int[] iArr117 = iArr10;
                                                int i6116 = iA * iMin3;
                                                iArr11[i52] = i6116;
                                                iMax = Math.max(iMax, i6116);
                                                jArr4[i52] = ((long) i49) * j19;
                                                iArr12[i52] = 1;
                                                j20 += (long) iArr11[i52];
                                                i49 += iMin3;
                                                i53 -= iMin3;
                                                i52++;
                                                iArr10 = iArr117;
                                                i46 = i46;
                                            }
                                            i50++;
                                            jArr11 = jArr111;
                                            int i6117 = i52;
                                            i27 = iMax;
                                            i45 = i6115;
                                            i51 = i6117;
                                        }
                                        j14 = j19 * ((long) i49);
                                        jArr3 = jArr12;
                                        iArrCopyOf2 = iArr12;
                                        iArr = iArr11;
                                    } else {
                                        jArrCopyOf = new long[iB];
                                        iArrCopyOf = new int[iB];
                                        jArrCopyOf2 = new long[iB];
                                        iArrCopyOf2 = new int[iB];
                                        int i6118 = iU;
                                        i19 = 0;
                                        i20 = 0;
                                        i21 = 0;
                                        j12 = 0;
                                        j13 = 0;
                                        iC3 = 0;
                                        iU7 = 0;
                                        iU8 = i18;
                                        int i6119 = iU4;
                                        i22 = iU3;
                                        i23 = iU2;
                                        i24 = i6119;
                                        while (true) {
                                            if (i20 < iB) {
                                                i25 = i23;
                                                break;
                                            }
                                            zA = true;
                                            while (i21 == 0) {
                                                zA = aVar.a();
                                                if (zA) {
                                                    break;
                                                    break;
                                                }
                                                int i7114 = i23;
                                                long j29 = aVar.d;
                                                i21 = aVar.f11116c;
                                                j13 = j29;
                                                i23 = i7114;
                                                i22 = i22;
                                                iB = iB;
                                            }
                                            i28 = iB;
                                            i25 = i23;
                                            i29 = i22;
                                            if (!zA) {
                                                Log.w("AtomParsers", "Unexpected end of chunk data");
                                                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                                iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                                iB = i20;
                                                break;
                                            }
                                            if (qVar4 != null) {
                                                while (iU7 == 0) {
                                                    iU7 = qVar4.u();
                                                    iC3 = qVar4.c();
                                                    i24--;
                                                }
                                                iU7--;
                                            }
                                            int i7115 = iC3;
                                            jArrCopyOf[i20] = j13;
                                            iC4 = eVar.c();
                                            iArrCopyOf[i20] = iC4;
                                            if (iC4 > i19) {
                                                i19 = iC4;
                                            }
                                            jArrCopyOf2[i20] = j12 + ((long) i7115);
                                            if (qVar3 == null) {
                                                i30 = 1;
                                            } else {
                                                i30 = 0;
                                            }
                                            iArrCopyOf2[i20] = i30;
                                            if (i20 == iU8) {
                                                iArrCopyOf2[i20] = 1;
                                                iU5--;
                                                if (iU5 > 0) {
                                                    qVar3.getClass();
                                                    iU8 = qVar3.u() - 1;
                                                }
                                            }
                                            int i7116 = iU8;
                                            j12 += (long) i29;
                                            iU9 = i25 - 1;
                                            if (iU9 == 0) {
                                                iC5 = i29;
                                            } else {
                                                iC5 = i29;
                                            }
                                            i23 = iU9;
                                            j13 += (long) iArrCopyOf[i20];
                                            i21--;
                                            i20++;
                                            iC3 = i7115;
                                            jArrCopyOf = jArrCopyOf;
                                            iArrCopyOf = iArrCopyOf;
                                            iB = i28;
                                            i22 = iC5;
                                            iU8 = i7116;
                                        }
                                        int i7117 = i21;
                                        long j210 = j12 + ((long) iC3);
                                        if (qVar4 != null) {
                                            z15 = true;
                                            break;
                                        }
                                        while (true) {
                                            if (i24 > 0) {
                                                z15 = true;
                                                break;
                                            }
                                            if (qVar4.u() != 0) {
                                                z15 = false;
                                                break;
                                            }
                                            qVar4.c();
                                            i24--;
                                        }
                                        if (iU5 != 0) {
                                            i26 = iU7;
                                            if (z15) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            StringBuilder sb6 = new StringBuilder(str.length() + 262);
                                            sb6.append("Inconsistent stbl box for track ");
                                            jVar2 = jVar2;
                                            sb6.append(jVar2.f11208a);
                                            sb6.append(": remainingSynchronizationSamples ");
                                            sb6.append(iU5);
                                            sb6.append(", remainingSamplesAtTimestampDelta ");
                                            sb6.append(i25);
                                            sb6.append(", remainingSamplesInChunk ");
                                            sb6.append(i7117);
                                            sb6.append(", remainingTimestampDeltaChanges ");
                                            sb6.append(i6118);
                                            sb6.append(", remainingSamplesAtTimestampOffset ");
                                            sb6.append(i26);
                                            sb6.append(str);
                                            Log.w("AtomParsers", sb6.toString());
                                        } else {
                                            i26 = iU7;
                                            if (z15) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            StringBuilder sb7 = new StringBuilder(str.length() + 262);
                                            sb7.append("Inconsistent stbl box for track ");
                                            jVar2 = jVar2;
                                            sb7.append(jVar2.f11208a);
                                            sb7.append(": remainingSynchronizationSamples ");
                                            sb7.append(iU5);
                                            sb7.append(", remainingSamplesAtTimestampDelta ");
                                            sb7.append(i25);
                                            sb7.append(", remainingSamplesInChunk ");
                                            sb7.append(i7117);
                                            sb7.append(", remainingTimestampDeltaChanges ");
                                            sb7.append(i6118);
                                            sb7.append(", remainingSamplesAtTimestampOffset ");
                                            sb7.append(i26);
                                            sb7.append(str);
                                            Log.w("AtomParsers", sb7.toString());
                                        }
                                        jArr3 = jArrCopyOf;
                                        iArr = iArrCopyOf;
                                        i27 = i19;
                                        jArr4 = jArrCopyOf2;
                                        j14 = j210;
                                    }
                                    jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                                    j15 = jVar2.f11210c;
                                    jArr5 = jVar2.f11214h;
                                    if (jArr5 == null) {
                                        z.F(jArr4, j15);
                                        mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                                    } else {
                                        length = jArr5.length;
                                        i31 = jVar2.f11209b;
                                        jArr6 = jVar2.f11215i;
                                        if (length == 1) {
                                            i32 = iB;
                                            iArr2 = iArr;
                                            i33 = i31;
                                            jArr7 = jArr6;
                                            iArr3 = iArrCopyOf2;
                                            if (jArr5.length == 1) {
                                            }
                                            if (i33 == 1) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            iArr4 = new int[jArr5.length];
                                            iArr5 = new int[jArr5.length];
                                            jArr7.getClass();
                                            i34 = 0;
                                            z17 = false;
                                            i35 = 0;
                                            i36 = 0;
                                            while (i34 < jArr5.length) {
                                                j18 = jArr7[i34];
                                                if (j18 != -1) {
                                                    i41 = i34;
                                                    i42 = i36;
                                                    long jE9 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                    iArr4[i41] = z.f(jArr4, j18, true);
                                                    iArr5[i41] = z.b(jArr4, j18 + jE9, z16);
                                                    while (true) {
                                                        i43 = iArr4[i41];
                                                        i44 = iArr5[i41];
                                                        if (i43 < i44) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr4[i41] = i43 + 1;
                                                    }
                                                    int i7118 = (i44 - i43) + i35;
                                                    if (i42 != i43) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    z17 = z19 | z17;
                                                    i35 = i7118;
                                                    i36 = i44;
                                                } else {
                                                    i41 = i34;
                                                }
                                                i34 = i41 + 1;
                                                jArr5 = jArr5;
                                            }
                                            jArr8 = jArr5;
                                            z18 = z17 | (i35 != i32);
                                            if (z18) {
                                                jArr9 = new long[i35];
                                            } else {
                                                jArr9 = jArr3;
                                            }
                                            if (z18) {
                                                iArr6 = new int[i35];
                                            } else {
                                                iArr6 = iArr2;
                                            }
                                            if (z18) {
                                                i27 = 0;
                                            }
                                            if (z18) {
                                                iArr7 = new int[i35];
                                            } else {
                                                iArr7 = iArr3;
                                            }
                                            jArr10 = new long[i35];
                                            int i7119 = i27;
                                            i37 = 0;
                                            i38 = 0;
                                            j16 = 0;
                                            while (i37 < jArr8.length) {
                                                j17 = jArr7[i37];
                                                i39 = iArr4[i37];
                                                int[] iArr118 = iArr4;
                                                i40 = iArr5[i37];
                                                int[] iArr119 = iArr5;
                                                if (z18) {
                                                    int i71110 = i40 - i39;
                                                    System.arraycopy(jArr3, i39, jArr9, i38, i71110);
                                                    iArr9 = iArr2;
                                                    System.arraycopy(iArr9, i39, iArr6, i38, i71110);
                                                    iArr8 = iArr3;
                                                    System.arraycopy(iArr8, i39, iArr7, i38, i71110);
                                                } else {
                                                    iArr8 = iArr3;
                                                    iArr9 = iArr2;
                                                }
                                                while (i39 < i40) {
                                                    int i71111 = i40;
                                                    long[] jArr112 = jArr4;
                                                    int[] iArr1110 = iArr8;
                                                    int[] iArr1111 = iArr7;
                                                    int i71112 = i39;
                                                    jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                    if (!z18) {
                                                    }
                                                    i38++;
                                                    i39 = i71112 + 1;
                                                    i40 = i71111;
                                                    iArr7 = iArr1111;
                                                    jArr4 = jArr112;
                                                    iArr8 = iArr1110;
                                                }
                                                j16 += jArr8[i37];
                                                i37++;
                                                iArr4 = iArr118;
                                                iArr5 = iArr119;
                                                iArr7 = iArr7;
                                                iArr3 = iArr8;
                                                iArr2 = iArr9;
                                                jArr3 = jArr3;
                                            }
                                            mVar = new m(jVar2, jArr9, iArr6, i7119, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                        } else {
                                            i32 = iB;
                                            iArr2 = iArr;
                                            i33 = i31;
                                            jArr7 = jArr6;
                                            iArr3 = iArrCopyOf2;
                                            if (jArr5.length == 1) {
                                            }
                                            if (i33 == 1) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            iArr4 = new int[jArr5.length];
                                            iArr5 = new int[jArr5.length];
                                            jArr7.getClass();
                                            i34 = 0;
                                            z17 = false;
                                            i35 = 0;
                                            i36 = 0;
                                            while (i34 < jArr5.length) {
                                                j18 = jArr7[i34];
                                                if (j18 != -1) {
                                                    i41 = i34;
                                                    i42 = i36;
                                                    long jE10 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                    iArr4[i41] = z.f(jArr4, j18, true);
                                                    iArr5[i41] = z.b(jArr4, j18 + jE10, z16);
                                                    while (true) {
                                                        i43 = iArr4[i41];
                                                        i44 = iArr5[i41];
                                                        if (i43 < i44) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr4[i41] = i43 + 1;
                                                    }
                                                    int i71113 = (i44 - i43) + i35;
                                                    if (i42 != i43) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    z17 = z19 | z17;
                                                    i35 = i71113;
                                                    i36 = i44;
                                                } else {
                                                    i41 = i34;
                                                }
                                                i34 = i41 + 1;
                                                jArr5 = jArr5;
                                            }
                                            jArr8 = jArr5;
                                            z18 = z17 | (i35 != i32);
                                            if (z18) {
                                                jArr9 = new long[i35];
                                            } else {
                                                jArr9 = jArr3;
                                            }
                                            if (z18) {
                                                iArr6 = new int[i35];
                                            } else {
                                                iArr6 = iArr2;
                                            }
                                            if (z18) {
                                                i27 = 0;
                                            }
                                            if (z18) {
                                                iArr7 = new int[i35];
                                            } else {
                                                iArr7 = iArr3;
                                            }
                                            jArr10 = new long[i35];
                                            int i71114 = i27;
                                            i37 = 0;
                                            i38 = 0;
                                            j16 = 0;
                                            while (i37 < jArr8.length) {
                                                j17 = jArr7[i37];
                                                i39 = iArr4[i37];
                                                int[] iArr1112 = iArr4;
                                                i40 = iArr5[i37];
                                                int[] iArr1113 = iArr5;
                                                if (z18) {
                                                    int i71115 = i40 - i39;
                                                    System.arraycopy(jArr3, i39, jArr9, i38, i71115);
                                                    iArr9 = iArr2;
                                                    System.arraycopy(iArr9, i39, iArr6, i38, i71115);
                                                    iArr8 = iArr3;
                                                    System.arraycopy(iArr8, i39, iArr7, i38, i71115);
                                                } else {
                                                    iArr8 = iArr3;
                                                    iArr9 = iArr2;
                                                }
                                                while (i39 < i40) {
                                                    int i71116 = i40;
                                                    long[] jArr113 = jArr4;
                                                    int[] iArr1114 = iArr8;
                                                    int[] iArr1115 = iArr7;
                                                    int i71117 = i39;
                                                    jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                    if (!z18) {
                                                    }
                                                    i38++;
                                                    i39 = i71117 + 1;
                                                    i40 = i71116;
                                                    iArr7 = iArr1115;
                                                    jArr4 = jArr113;
                                                    iArr8 = iArr1114;
                                                }
                                                j16 += jArr8[i37];
                                                i37++;
                                                iArr4 = iArr1112;
                                                iArr5 = iArr1113;
                                                iArr7 = iArr7;
                                                iArr3 = iArr8;
                                                iArr2 = iArr9;
                                                jArr3 = jArr3;
                                            }
                                            mVar = new m(jVar2, jArr9, iArr6, i71114, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                        }
                                    }
                                } else {
                                    i17 = -1;
                                    qVar5 = qVar3;
                                    iU5 = 0;
                                }
                                qVar3 = qVar5;
                                iU6 = -1;
                                iA = eVar.a();
                                i18 = iU6;
                                String str5 = j0Var.f6183l;
                                if (iA == i17) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    i45 = aVar.f11114a;
                                    jArr11 = new long[i45];
                                    iArr10 = new int[i45];
                                    while (aVar.a()) {
                                        int i61110 = aVar.f11115b;
                                        jArr11[i61110] = aVar.d;
                                        iArr10[i61110] = aVar.f11116c;
                                    }
                                    j19 = iU3;
                                    i46 = 8192 / iA;
                                    i48 = 0;
                                    while (i47 < i45) {
                                        int i61111 = iArr10[i47];
                                        int i61112 = z.f13456a;
                                        i48 += ((i61111 + i46) - 1) / i46;
                                    }
                                    jArr12 = new long[i48];
                                    iArr11 = new int[i48];
                                    jArr4 = new long[i48];
                                    iArr12 = new int[i48];
                                    i49 = 0;
                                    i50 = 0;
                                    i27 = 0;
                                    i51 = 0;
                                    while (i50 < i45) {
                                        int i61113 = iArr10[i50];
                                        j20 = jArr11[i50];
                                        int i61114 = i51;
                                        int i61115 = i45;
                                        iMax = i27;
                                        i52 = i61114;
                                        long[] jArr114 = jArr11;
                                        i53 = i61113;
                                        while (i53 > 0) {
                                            int iMin4 = Math.min(i46, i53);
                                            jArr12[i52] = j20;
                                            int[] iArr1116 = iArr10;
                                            int i61116 = iA * iMin4;
                                            iArr11[i52] = i61116;
                                            iMax = Math.max(iMax, i61116);
                                            jArr4[i52] = ((long) i49) * j19;
                                            iArr12[i52] = 1;
                                            j20 += (long) iArr11[i52];
                                            i49 += iMin4;
                                            i53 -= iMin4;
                                            i52++;
                                            iArr10 = iArr1116;
                                            i46 = i46;
                                        }
                                        i50++;
                                        jArr11 = jArr114;
                                        int i61117 = i52;
                                        i27 = iMax;
                                        i45 = i61115;
                                        i51 = i61117;
                                    }
                                    j14 = j19 * ((long) i49);
                                    jArr3 = jArr12;
                                    iArrCopyOf2 = iArr12;
                                    iArr = iArr11;
                                } else {
                                    jArrCopyOf = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    jArrCopyOf2 = new long[iB];
                                    iArrCopyOf2 = new int[iB];
                                    int i61118 = iU;
                                    i19 = 0;
                                    i20 = 0;
                                    i21 = 0;
                                    j12 = 0;
                                    j13 = 0;
                                    iC3 = 0;
                                    iU7 = 0;
                                    iU8 = i18;
                                    int i61119 = iU4;
                                    i22 = iU3;
                                    i23 = iU2;
                                    i24 = i61119;
                                    while (true) {
                                        if (i20 < iB) {
                                            i25 = i23;
                                            break;
                                        }
                                        zA = true;
                                        while (i21 == 0) {
                                            zA = aVar.a();
                                            if (zA) {
                                                break;
                                                break;
                                            }
                                            int i71118 = i23;
                                            long j211 = aVar.d;
                                            i21 = aVar.f11116c;
                                            j13 = j211;
                                            i23 = i71118;
                                            i22 = i22;
                                            iB = iB;
                                        }
                                        i28 = iB;
                                        i25 = i23;
                                        i29 = i22;
                                        if (!zA) {
                                            Log.w("AtomParsers", "Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                            iB = i20;
                                            break;
                                        }
                                        if (qVar4 != null) {
                                            while (iU7 == 0) {
                                                iU7 = qVar4.u();
                                                iC3 = qVar4.c();
                                                i24--;
                                            }
                                            iU7--;
                                        }
                                        int i71119 = iC3;
                                        jArrCopyOf[i20] = j13;
                                        iC4 = eVar.c();
                                        iArrCopyOf[i20] = iC4;
                                        if (iC4 > i19) {
                                            i19 = iC4;
                                        }
                                        jArrCopyOf2[i20] = j12 + ((long) i71119);
                                        if (qVar3 == null) {
                                            i30 = 1;
                                        } else {
                                            i30 = 0;
                                        }
                                        iArrCopyOf2[i20] = i30;
                                        if (i20 == iU8) {
                                            iArrCopyOf2[i20] = 1;
                                            iU5--;
                                            if (iU5 > 0) {
                                                qVar3.getClass();
                                                iU8 = qVar3.u() - 1;
                                            }
                                        }
                                        int i71120 = iU8;
                                        j12 += (long) i29;
                                        iU9 = i25 - 1;
                                        if (iU9 == 0) {
                                            iC5 = i29;
                                        } else {
                                            iC5 = i29;
                                        }
                                        i23 = iU9;
                                        j13 += (long) iArrCopyOf[i20];
                                        i21--;
                                        i20++;
                                        iC3 = i71119;
                                        jArrCopyOf = jArrCopyOf;
                                        iArrCopyOf = iArrCopyOf;
                                        iB = i28;
                                        i22 = iC5;
                                        iU8 = i71120;
                                    }
                                    int i71121 = i21;
                                    long j212 = j12 + ((long) iC3);
                                    if (qVar4 != null) {
                                        z15 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i24 > 0) {
                                            z15 = true;
                                            break;
                                        }
                                        if (qVar4.u() != 0) {
                                            z15 = false;
                                            break;
                                        }
                                        qVar4.c();
                                        i24--;
                                    }
                                    if (iU5 != 0) {
                                        i26 = iU7;
                                        if (z15) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        StringBuilder sb8 = new StringBuilder(str.length() + 262);
                                        sb8.append("Inconsistent stbl box for track ");
                                        jVar2 = jVar2;
                                        sb8.append(jVar2.f11208a);
                                        sb8.append(": remainingSynchronizationSamples ");
                                        sb8.append(iU5);
                                        sb8.append(", remainingSamplesAtTimestampDelta ");
                                        sb8.append(i25);
                                        sb8.append(", remainingSamplesInChunk ");
                                        sb8.append(i71121);
                                        sb8.append(", remainingTimestampDeltaChanges ");
                                        sb8.append(i61118);
                                        sb8.append(", remainingSamplesAtTimestampOffset ");
                                        sb8.append(i26);
                                        sb8.append(str);
                                        Log.w("AtomParsers", sb8.toString());
                                    } else {
                                        i26 = iU7;
                                        if (z15) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        StringBuilder sb9 = new StringBuilder(str.length() + 262);
                                        sb9.append("Inconsistent stbl box for track ");
                                        jVar2 = jVar2;
                                        sb9.append(jVar2.f11208a);
                                        sb9.append(": remainingSynchronizationSamples ");
                                        sb9.append(iU5);
                                        sb9.append(", remainingSamplesAtTimestampDelta ");
                                        sb9.append(i25);
                                        sb9.append(", remainingSamplesInChunk ");
                                        sb9.append(i71121);
                                        sb9.append(", remainingTimestampDeltaChanges ");
                                        sb9.append(i61118);
                                        sb9.append(", remainingSamplesAtTimestampOffset ");
                                        sb9.append(i26);
                                        sb9.append(str);
                                        Log.w("AtomParsers", sb9.toString());
                                    }
                                    jArr3 = jArrCopyOf;
                                    iArr = iArrCopyOf;
                                    i27 = i19;
                                    jArr4 = jArrCopyOf2;
                                    j14 = j212;
                                }
                                jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                                j15 = jVar2.f11210c;
                                jArr5 = jVar2.f11214h;
                                if (jArr5 == null) {
                                    z.F(jArr4, j15);
                                    mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                                } else {
                                    length = jArr5.length;
                                    i31 = jVar2.f11209b;
                                    jArr6 = jVar2.f11215i;
                                    if (length == 1) {
                                        i32 = iB;
                                        iArr2 = iArr;
                                        i33 = i31;
                                        jArr7 = jArr6;
                                        iArr3 = iArrCopyOf2;
                                        if (jArr5.length == 1) {
                                        }
                                        if (i33 == 1) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        iArr4 = new int[jArr5.length];
                                        iArr5 = new int[jArr5.length];
                                        jArr7.getClass();
                                        i34 = 0;
                                        z17 = false;
                                        i35 = 0;
                                        i36 = 0;
                                        while (i34 < jArr5.length) {
                                            j18 = jArr7[i34];
                                            if (j18 != -1) {
                                                i41 = i34;
                                                i42 = i36;
                                                long jE11 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                iArr4[i41] = z.f(jArr4, j18, true);
                                                iArr5[i41] = z.b(jArr4, j18 + jE11, z16);
                                                while (true) {
                                                    i43 = iArr4[i41];
                                                    i44 = iArr5[i41];
                                                    if (i43 < i44) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr4[i41] = i43 + 1;
                                                }
                                                int i711110 = (i44 - i43) + i35;
                                                if (i42 != i43) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                z17 = z19 | z17;
                                                i35 = i711110;
                                                i36 = i44;
                                            } else {
                                                i41 = i34;
                                            }
                                            i34 = i41 + 1;
                                            jArr5 = jArr5;
                                        }
                                        jArr8 = jArr5;
                                        z18 = z17 | (i35 != i32);
                                        if (z18) {
                                            jArr9 = new long[i35];
                                        } else {
                                            jArr9 = jArr3;
                                        }
                                        if (z18) {
                                            iArr6 = new int[i35];
                                        } else {
                                            iArr6 = iArr2;
                                        }
                                        if (z18) {
                                            i27 = 0;
                                        }
                                        if (z18) {
                                            iArr7 = new int[i35];
                                        } else {
                                            iArr7 = iArr3;
                                        }
                                        jArr10 = new long[i35];
                                        int i711111 = i27;
                                        i37 = 0;
                                        i38 = 0;
                                        j16 = 0;
                                        while (i37 < jArr8.length) {
                                            j17 = jArr7[i37];
                                            i39 = iArr4[i37];
                                            int[] iArr1117 = iArr4;
                                            i40 = iArr5[i37];
                                            int[] iArr1118 = iArr5;
                                            if (z18) {
                                                int i711112 = i40 - i39;
                                                System.arraycopy(jArr3, i39, jArr9, i38, i711112);
                                                iArr9 = iArr2;
                                                System.arraycopy(iArr9, i39, iArr6, i38, i711112);
                                                iArr8 = iArr3;
                                                System.arraycopy(iArr8, i39, iArr7, i38, i711112);
                                            } else {
                                                iArr8 = iArr3;
                                                iArr9 = iArr2;
                                            }
                                            while (i39 < i40) {
                                                int i711113 = i40;
                                                long[] jArr115 = jArr4;
                                                int[] iArr1119 = iArr8;
                                                int[] iArr11110 = iArr7;
                                                int i711114 = i39;
                                                jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                if (!z18) {
                                                }
                                                i38++;
                                                i39 = i711114 + 1;
                                                i40 = i711113;
                                                iArr7 = iArr11110;
                                                jArr4 = jArr115;
                                                iArr8 = iArr1119;
                                            }
                                            j16 += jArr8[i37];
                                            i37++;
                                            iArr4 = iArr1117;
                                            iArr5 = iArr1118;
                                            iArr7 = iArr7;
                                            iArr3 = iArr8;
                                            iArr2 = iArr9;
                                            jArr3 = jArr3;
                                        }
                                        mVar = new m(jVar2, jArr9, iArr6, i711111, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                    } else {
                                        i32 = iB;
                                        iArr2 = iArr;
                                        i33 = i31;
                                        jArr7 = jArr6;
                                        iArr3 = iArrCopyOf2;
                                        if (jArr5.length == 1) {
                                        }
                                        if (i33 == 1) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        iArr4 = new int[jArr5.length];
                                        iArr5 = new int[jArr5.length];
                                        jArr7.getClass();
                                        i34 = 0;
                                        z17 = false;
                                        i35 = 0;
                                        i36 = 0;
                                        while (i34 < jArr5.length) {
                                            j18 = jArr7[i34];
                                            if (j18 != -1) {
                                                i41 = i34;
                                                i42 = i36;
                                                long jE12 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                iArr4[i41] = z.f(jArr4, j18, true);
                                                iArr5[i41] = z.b(jArr4, j18 + jE12, z16);
                                                while (true) {
                                                    i43 = iArr4[i41];
                                                    i44 = iArr5[i41];
                                                    if (i43 < i44) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr4[i41] = i43 + 1;
                                                }
                                                int i711115 = (i44 - i43) + i35;
                                                if (i42 != i43) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                z17 = z19 | z17;
                                                i35 = i711115;
                                                i36 = i44;
                                            } else {
                                                i41 = i34;
                                            }
                                            i34 = i41 + 1;
                                            jArr5 = jArr5;
                                        }
                                        jArr8 = jArr5;
                                        z18 = z17 | (i35 != i32);
                                        if (z18) {
                                            jArr9 = new long[i35];
                                        } else {
                                            jArr9 = jArr3;
                                        }
                                        if (z18) {
                                            iArr6 = new int[i35];
                                        } else {
                                            iArr6 = iArr2;
                                        }
                                        if (z18) {
                                            i27 = 0;
                                        }
                                        if (z18) {
                                            iArr7 = new int[i35];
                                        } else {
                                            iArr7 = iArr3;
                                        }
                                        jArr10 = new long[i35];
                                        int i711116 = i27;
                                        i37 = 0;
                                        i38 = 0;
                                        j16 = 0;
                                        while (i37 < jArr8.length) {
                                            j17 = jArr7[i37];
                                            i39 = iArr4[i37];
                                            int[] iArr11111 = iArr4;
                                            i40 = iArr5[i37];
                                            int[] iArr11112 = iArr5;
                                            if (z18) {
                                                int i711117 = i40 - i39;
                                                System.arraycopy(jArr3, i39, jArr9, i38, i711117);
                                                iArr9 = iArr2;
                                                System.arraycopy(iArr9, i39, iArr6, i38, i711117);
                                                iArr8 = iArr3;
                                                System.arraycopy(iArr8, i39, iArr7, i38, i711117);
                                            } else {
                                                iArr8 = iArr3;
                                                iArr9 = iArr2;
                                            }
                                            while (i39 < i40) {
                                                int i711118 = i40;
                                                long[] jArr116 = jArr4;
                                                int[] iArr11113 = iArr8;
                                                int[] iArr11114 = iArr7;
                                                int i711119 = i39;
                                                jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                if (!z18) {
                                                }
                                                i38++;
                                                i39 = i711119 + 1;
                                                i40 = i711118;
                                                iArr7 = iArr11114;
                                                jArr4 = jArr116;
                                                iArr8 = iArr11113;
                                            }
                                            j16 += jArr8[i37];
                                            i37++;
                                            iArr4 = iArr11111;
                                            iArr5 = iArr11112;
                                            iArr7 = iArr7;
                                            iArr3 = iArr8;
                                            iArr2 = iArr9;
                                            jArr3 = jArr3;
                                        }
                                        mVar = new m(jVar2, jArr9, iArr6, i711116, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                    }
                                }
                            }
                            arrayList = arrayList2;
                            arrayList.add(mVar);
                        }
                    }
                    i11 = 16;
                    jS = -9223372036854775807L;
                    qVar7.C(i11);
                    iC = qVar7.c();
                    int iC13 = qVar7.c();
                    qVar7.C(4);
                    int iC14 = qVar7.c();
                    int iC15 = qVar7.c();
                    if (iC != 0) {
                        if (iC != 0) {
                            if (iC != -65536) {
                                i12 = 0;
                            } else {
                                i12 = 0;
                            }
                        } else if (iC != -65536) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                        }
                    } else if (iC != 0) {
                        if (iC != -65536) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                        }
                    } else if (iC != -65536) {
                        i12 = 0;
                    } else {
                        i12 = 0;
                    }
                    if (j10 != -9223372036854775807L) {
                        jS = j10;
                    }
                    qVar2 = bVarC6.f11112b;
                    qVar2.B(8);
                    if (((qVar2.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC) == 0) {
                        i13 = 8;
                    } else {
                        i13 = 16;
                    }
                    qVar2.C(i13);
                    jS2 = qVar2.s();
                    if (jS != -9223372036854775807L) {
                    }
                    f9.a.C0114a c0114aB10 = c0114aB3.b(1835626086);
                    c0114aB10.getClass();
                    f9.a.C0114a c0114aB11 = c0114aB10.b(1937007212);
                    c0114aB11.getClass();
                    f9.a.b bVarC16 = c0114aB3.c(1835296868);
                    bVarC16.getClass();
                    q qVar12 = bVarC16.f11112b;
                    qVar12.B(8);
                    iC2 = (qVar12.c() >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                    if (iC2 == 0) {
                        i14 = 8;
                    } else {
                        i14 = 16;
                    }
                    qVar12.C(i14);
                    long jS4 = qVar12.s();
                    if (iC2 == 0) {
                        i15 = 4;
                    } else {
                        i15 = 8;
                    }
                    qVar12.C(i15);
                    int iW2 = qVar12.w();
                    i16 = i54;
                    StringBuilder sb10 = new StringBuilder(3);
                    sb10.append((char) (((iW2 >> 10) & 31) + 96));
                    sb10.append((char) (((iW2 >> 5) & 31) + 96));
                    sb10.append((char) ((iW2 & 31) + 96));
                    pairCreate = Pair.create(Long.valueOf(jS4), sb10.toString());
                    f9.a.b bVarC17 = c0114aB11.c(1937011556);
                    bVarC17.getClass();
                    cVarD = d(bVarC17.f11112b, iC8, i12, (String) pairCreate.second, bVar, z11);
                    if (z10) {
                        arrayList2 = arrayList2;
                        j11 = jE;
                        jArr = null;
                        jArr2 = null;
                    } else {
                        arrayList2 = arrayList2;
                        j11 = jE;
                        jArr = null;
                        jArr2 = null;
                    }
                    if (cVarD.f11123b != null) {
                        jVar = new j(iC8, i10, ((Long) pairCreate.first).longValue(), jS2, j11, cVarD.f11123b, cVarD.d, cVarD.f11122a, cVarD.f11124c, jArr, jArr2);
                    }
                    jVar2 = (j) cVar.apply(jVar);
                    if (jVar2 == null) {
                        arrayList = arrayList2;
                    } else {
                        f9.a.C0114a c0114aB12 = c0114a2.b(1835297121);
                        c0114aB12.getClass();
                        f9.a.C0114a c0114aB13 = c0114aB12.b(1835626086);
                        c0114aB13.getClass();
                        c0114aB2 = c0114aB13.b(1937007212);
                        c0114aB2.getClass();
                        bVarC = c0114aB2.c(1937011578);
                        j0Var = jVar2.f11212f;
                        if (bVarC != null) {
                            eVar = new d(bVarC, j0Var);
                        } else {
                            bVarC2 = c0114aB2.c(1937013298);
                            if (bVarC2 != null) {
                                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
                            }
                            eVar = new e(bVarC2);
                        }
                        iB = eVar.b();
                        if (iB == 0) {
                            mVar = new m(jVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                        } else {
                            bVarC3 = c0114aB2.c(1937007471);
                            if (bVarC3 == null) {
                                bVarC3 = c0114aB2.c(1668232756);
                                bVarC3.getClass();
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            f9.a.b bVarC18 = c0114aB2.c(1937011555);
                            bVarC18.getClass();
                            f9.a.b bVarC19 = c0114aB2.c(1937011827);
                            bVarC19.getClass();
                            bVarC4 = c0114aB2.c(1937011571);
                            if (bVarC4 != null) {
                                qVar3 = bVarC4.f11112b;
                            } else {
                                qVar3 = null;
                            }
                            bVarC5 = c0114aB2.c(1668576371);
                            if (bVarC5 != null) {
                                qVar4 = bVarC5.f11112b;
                            } else {
                                qVar4 = null;
                            }
                            aVar = new a(bVarC18.f11112b, bVarC3.f11112b, z13);
                            q qVar13 = bVarC19.f11112b;
                            qVar13.B(12);
                            iU = qVar13.u() - 1;
                            iU2 = qVar13.u();
                            iU3 = qVar13.u();
                            if (qVar4 != null) {
                                qVar4.B(12);
                                iU4 = qVar4.u();
                            } else {
                                iU4 = 0;
                            }
                            if (qVar3 != null) {
                                qVar3.B(12);
                                iU5 = qVar3.u();
                                if (iU5 > 0) {
                                    i17 = -1;
                                    iU6 = qVar3.u() - 1;
                                } else {
                                    i17 = -1;
                                    qVar5 = null;
                                }
                                iA = eVar.a();
                                i18 = iU6;
                                String str6 = j0Var.f6183l;
                                if (iA == i17) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    i45 = aVar.f11114a;
                                    jArr11 = new long[i45];
                                    iArr10 = new int[i45];
                                    while (aVar.a()) {
                                        int i611110 = aVar.f11115b;
                                        jArr11[i611110] = aVar.d;
                                        iArr10[i611110] = aVar.f11116c;
                                    }
                                    j19 = iU3;
                                    i46 = 8192 / iA;
                                    i48 = 0;
                                    while (i47 < i45) {
                                        int i611111 = iArr10[i47];
                                        int i611112 = z.f13456a;
                                        i48 += ((i611111 + i46) - 1) / i46;
                                    }
                                    jArr12 = new long[i48];
                                    iArr11 = new int[i48];
                                    jArr4 = new long[i48];
                                    iArr12 = new int[i48];
                                    i49 = 0;
                                    i50 = 0;
                                    i27 = 0;
                                    i51 = 0;
                                    while (i50 < i45) {
                                        int i611113 = iArr10[i50];
                                        j20 = jArr11[i50];
                                        int i611114 = i51;
                                        int i611115 = i45;
                                        iMax = i27;
                                        i52 = i611114;
                                        long[] jArr117 = jArr11;
                                        i53 = i611113;
                                        while (i53 > 0) {
                                            int iMin5 = Math.min(i46, i53);
                                            jArr12[i52] = j20;
                                            int[] iArr11115 = iArr10;
                                            int i611116 = iA * iMin5;
                                            iArr11[i52] = i611116;
                                            iMax = Math.max(iMax, i611116);
                                            jArr4[i52] = ((long) i49) * j19;
                                            iArr12[i52] = 1;
                                            j20 += (long) iArr11[i52];
                                            i49 += iMin5;
                                            i53 -= iMin5;
                                            i52++;
                                            iArr10 = iArr11115;
                                            i46 = i46;
                                        }
                                        i50++;
                                        jArr11 = jArr117;
                                        int i611117 = i52;
                                        i27 = iMax;
                                        i45 = i611115;
                                        i51 = i611117;
                                    }
                                    j14 = j19 * ((long) i49);
                                    jArr3 = jArr12;
                                    iArrCopyOf2 = iArr12;
                                    iArr = iArr11;
                                } else {
                                    jArrCopyOf = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    jArrCopyOf2 = new long[iB];
                                    iArrCopyOf2 = new int[iB];
                                    int i611118 = iU;
                                    i19 = 0;
                                    i20 = 0;
                                    i21 = 0;
                                    j12 = 0;
                                    j13 = 0;
                                    iC3 = 0;
                                    iU7 = 0;
                                    iU8 = i18;
                                    int i611119 = iU4;
                                    i22 = iU3;
                                    i23 = iU2;
                                    i24 = i611119;
                                    while (true) {
                                        if (i20 < iB) {
                                            i25 = i23;
                                            break;
                                        }
                                        zA = true;
                                        while (i21 == 0) {
                                            zA = aVar.a();
                                            if (zA) {
                                                break;
                                                break;
                                            }
                                            int i711120 = i23;
                                            long j213 = aVar.d;
                                            i21 = aVar.f11116c;
                                            j13 = j213;
                                            i23 = i711120;
                                            i22 = i22;
                                            iB = iB;
                                        }
                                        i28 = iB;
                                        i25 = i23;
                                        i29 = i22;
                                        if (!zA) {
                                            Log.w("AtomParsers", "Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                            iB = i20;
                                            break;
                                        }
                                        if (qVar4 != null) {
                                            while (iU7 == 0) {
                                                iU7 = qVar4.u();
                                                iC3 = qVar4.c();
                                                i24--;
                                            }
                                            iU7--;
                                        }
                                        int i711121 = iC3;
                                        jArrCopyOf[i20] = j13;
                                        iC4 = eVar.c();
                                        iArrCopyOf[i20] = iC4;
                                        if (iC4 > i19) {
                                            i19 = iC4;
                                        }
                                        jArrCopyOf2[i20] = j12 + ((long) i711121);
                                        if (qVar3 == null) {
                                            i30 = 1;
                                        } else {
                                            i30 = 0;
                                        }
                                        iArrCopyOf2[i20] = i30;
                                        if (i20 == iU8) {
                                            iArrCopyOf2[i20] = 1;
                                            iU5--;
                                            if (iU5 > 0) {
                                                qVar3.getClass();
                                                iU8 = qVar3.u() - 1;
                                            }
                                        }
                                        int i71122 = iU8;
                                        j12 += (long) i29;
                                        iU9 = i25 - 1;
                                        if (iU9 == 0) {
                                            iC5 = i29;
                                        } else {
                                            iC5 = i29;
                                        }
                                        i23 = iU9;
                                        j13 += (long) iArrCopyOf[i20];
                                        i21--;
                                        i20++;
                                        iC3 = i711121;
                                        jArrCopyOf = jArrCopyOf;
                                        iArrCopyOf = iArrCopyOf;
                                        iB = i28;
                                        i22 = iC5;
                                        iU8 = i71122;
                                    }
                                    int i71123 = i21;
                                    long j214 = j12 + ((long) iC3);
                                    if (qVar4 != null) {
                                        z15 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i24 > 0) {
                                            z15 = true;
                                            break;
                                        }
                                        if (qVar4.u() != 0) {
                                            z15 = false;
                                            break;
                                        }
                                        qVar4.c();
                                        i24--;
                                    }
                                    if (iU5 != 0) {
                                        i26 = iU7;
                                        if (z15) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        StringBuilder sb11 = new StringBuilder(str.length() + 262);
                                        sb11.append("Inconsistent stbl box for track ");
                                        jVar2 = jVar2;
                                        sb11.append(jVar2.f11208a);
                                        sb11.append(": remainingSynchronizationSamples ");
                                        sb11.append(iU5);
                                        sb11.append(", remainingSamplesAtTimestampDelta ");
                                        sb11.append(i25);
                                        sb11.append(", remainingSamplesInChunk ");
                                        sb11.append(i71123);
                                        sb11.append(", remainingTimestampDeltaChanges ");
                                        sb11.append(i611118);
                                        sb11.append(", remainingSamplesAtTimestampOffset ");
                                        sb11.append(i26);
                                        sb11.append(str);
                                        Log.w("AtomParsers", sb11.toString());
                                    } else {
                                        i26 = iU7;
                                        if (z15) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        StringBuilder sb12 = new StringBuilder(str.length() + 262);
                                        sb12.append("Inconsistent stbl box for track ");
                                        jVar2 = jVar2;
                                        sb12.append(jVar2.f11208a);
                                        sb12.append(": remainingSynchronizationSamples ");
                                        sb12.append(iU5);
                                        sb12.append(", remainingSamplesAtTimestampDelta ");
                                        sb12.append(i25);
                                        sb12.append(", remainingSamplesInChunk ");
                                        sb12.append(i71123);
                                        sb12.append(", remainingTimestampDeltaChanges ");
                                        sb12.append(i611118);
                                        sb12.append(", remainingSamplesAtTimestampOffset ");
                                        sb12.append(i26);
                                        sb12.append(str);
                                        Log.w("AtomParsers", sb12.toString());
                                    }
                                    jArr3 = jArrCopyOf;
                                    iArr = iArrCopyOf;
                                    i27 = i19;
                                    jArr4 = jArrCopyOf2;
                                    j14 = j214;
                                }
                                jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                                j15 = jVar2.f11210c;
                                jArr5 = jVar2.f11214h;
                                if (jArr5 == null) {
                                    z.F(jArr4, j15);
                                    mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                                } else {
                                    length = jArr5.length;
                                    i31 = jVar2.f11209b;
                                    jArr6 = jVar2.f11215i;
                                    if (length == 1) {
                                        i32 = iB;
                                        iArr2 = iArr;
                                        i33 = i31;
                                        jArr7 = jArr6;
                                        iArr3 = iArrCopyOf2;
                                        if (jArr5.length == 1) {
                                        }
                                        if (i33 == 1) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        iArr4 = new int[jArr5.length];
                                        iArr5 = new int[jArr5.length];
                                        jArr7.getClass();
                                        i34 = 0;
                                        z17 = false;
                                        i35 = 0;
                                        i36 = 0;
                                        while (i34 < jArr5.length) {
                                            j18 = jArr7[i34];
                                            if (j18 != -1) {
                                                i41 = i34;
                                                i42 = i36;
                                                long jE13 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                iArr4[i41] = z.f(jArr4, j18, true);
                                                iArr5[i41] = z.b(jArr4, j18 + jE13, z16);
                                                while (true) {
                                                    i43 = iArr4[i41];
                                                    i44 = iArr5[i41];
                                                    if (i43 < i44) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr4[i41] = i43 + 1;
                                                }
                                                int i7111110 = (i44 - i43) + i35;
                                                if (i42 != i43) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                z17 = z19 | z17;
                                                i35 = i7111110;
                                                i36 = i44;
                                            } else {
                                                i41 = i34;
                                            }
                                            i34 = i41 + 1;
                                            jArr5 = jArr5;
                                        }
                                        jArr8 = jArr5;
                                        z18 = z17 | (i35 != i32);
                                        if (z18) {
                                            jArr9 = new long[i35];
                                        } else {
                                            jArr9 = jArr3;
                                        }
                                        if (z18) {
                                            iArr6 = new int[i35];
                                        } else {
                                            iArr6 = iArr2;
                                        }
                                        if (z18) {
                                            i27 = 0;
                                        }
                                        if (z18) {
                                            iArr7 = new int[i35];
                                        } else {
                                            iArr7 = iArr3;
                                        }
                                        jArr10 = new long[i35];
                                        int i7111111 = i27;
                                        i37 = 0;
                                        i38 = 0;
                                        j16 = 0;
                                        while (i37 < jArr8.length) {
                                            j17 = jArr7[i37];
                                            i39 = iArr4[i37];
                                            int[] iArr11116 = iArr4;
                                            i40 = iArr5[i37];
                                            int[] iArr11117 = iArr5;
                                            if (z18) {
                                                int i7111112 = i40 - i39;
                                                System.arraycopy(jArr3, i39, jArr9, i38, i7111112);
                                                iArr9 = iArr2;
                                                System.arraycopy(iArr9, i39, iArr6, i38, i7111112);
                                                iArr8 = iArr3;
                                                System.arraycopy(iArr8, i39, iArr7, i38, i7111112);
                                            } else {
                                                iArr8 = iArr3;
                                                iArr9 = iArr2;
                                            }
                                            while (i39 < i40) {
                                                int i7111113 = i40;
                                                long[] jArr118 = jArr4;
                                                int[] iArr11118 = iArr8;
                                                int[] iArr11119 = iArr7;
                                                int i7111114 = i39;
                                                jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                if (!z18) {
                                                }
                                                i38++;
                                                i39 = i7111114 + 1;
                                                i40 = i7111113;
                                                iArr7 = iArr11119;
                                                jArr4 = jArr118;
                                                iArr8 = iArr11118;
                                            }
                                            j16 += jArr8[i37];
                                            i37++;
                                            iArr4 = iArr11116;
                                            iArr5 = iArr11117;
                                            iArr7 = iArr7;
                                            iArr3 = iArr8;
                                            iArr2 = iArr9;
                                            jArr3 = jArr3;
                                        }
                                        mVar = new m(jVar2, jArr9, iArr6, i7111111, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                    } else {
                                        i32 = iB;
                                        iArr2 = iArr;
                                        i33 = i31;
                                        jArr7 = jArr6;
                                        iArr3 = iArrCopyOf2;
                                        if (jArr5.length == 1) {
                                        }
                                        if (i33 == 1) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        iArr4 = new int[jArr5.length];
                                        iArr5 = new int[jArr5.length];
                                        jArr7.getClass();
                                        i34 = 0;
                                        z17 = false;
                                        i35 = 0;
                                        i36 = 0;
                                        while (i34 < jArr5.length) {
                                            j18 = jArr7[i34];
                                            if (j18 != -1) {
                                                i41 = i34;
                                                i42 = i36;
                                                long jE14 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                                iArr4[i41] = z.f(jArr4, j18, true);
                                                iArr5[i41] = z.b(jArr4, j18 + jE14, z16);
                                                while (true) {
                                                    i43 = iArr4[i41];
                                                    i44 = iArr5[i41];
                                                    if (i43 < i44) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr4[i41] = i43 + 1;
                                                }
                                                int i7111115 = (i44 - i43) + i35;
                                                if (i42 != i43) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                z17 = z19 | z17;
                                                i35 = i7111115;
                                                i36 = i44;
                                            } else {
                                                i41 = i34;
                                            }
                                            i34 = i41 + 1;
                                            jArr5 = jArr5;
                                        }
                                        jArr8 = jArr5;
                                        z18 = z17 | (i35 != i32);
                                        if (z18) {
                                            jArr9 = new long[i35];
                                        } else {
                                            jArr9 = jArr3;
                                        }
                                        if (z18) {
                                            iArr6 = new int[i35];
                                        } else {
                                            iArr6 = iArr2;
                                        }
                                        if (z18) {
                                            i27 = 0;
                                        }
                                        if (z18) {
                                            iArr7 = new int[i35];
                                        } else {
                                            iArr7 = iArr3;
                                        }
                                        jArr10 = new long[i35];
                                        int i7111116 = i27;
                                        i37 = 0;
                                        i38 = 0;
                                        j16 = 0;
                                        while (i37 < jArr8.length) {
                                            j17 = jArr7[i37];
                                            i39 = iArr4[i37];
                                            int[] iArr111110 = iArr4;
                                            i40 = iArr5[i37];
                                            int[] iArr111111 = iArr5;
                                            if (z18) {
                                                int i7111117 = i40 - i39;
                                                System.arraycopy(jArr3, i39, jArr9, i38, i7111117);
                                                iArr9 = iArr2;
                                                System.arraycopy(iArr9, i39, iArr6, i38, i7111117);
                                                iArr8 = iArr3;
                                                System.arraycopy(iArr8, i39, iArr7, i38, i7111117);
                                            } else {
                                                iArr8 = iArr3;
                                                iArr9 = iArr2;
                                            }
                                            while (i39 < i40) {
                                                int i7111118 = i40;
                                                long[] jArr119 = jArr4;
                                                int[] iArr111112 = iArr8;
                                                int[] iArr111113 = iArr7;
                                                int i7111119 = i39;
                                                jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                                if (!z18) {
                                                }
                                                i38++;
                                                i39 = i7111119 + 1;
                                                i40 = i7111118;
                                                iArr7 = iArr111113;
                                                jArr4 = jArr119;
                                                iArr8 = iArr111112;
                                            }
                                            j16 += jArr8[i37];
                                            i37++;
                                            iArr4 = iArr111110;
                                            iArr5 = iArr111111;
                                            iArr7 = iArr7;
                                            iArr3 = iArr8;
                                            iArr2 = iArr9;
                                            jArr3 = jArr3;
                                        }
                                        mVar = new m(jVar2, jArr9, iArr6, i7111116, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                    }
                                }
                            } else {
                                i17 = -1;
                                qVar5 = qVar3;
                                iU5 = 0;
                            }
                            qVar3 = qVar5;
                            iU6 = -1;
                            iA = eVar.a();
                            i18 = iU6;
                            String str7 = j0Var.f6183l;
                            if (iA == i17) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                i45 = aVar.f11114a;
                                jArr11 = new long[i45];
                                iArr10 = new int[i45];
                                while (aVar.a()) {
                                    int i6111110 = aVar.f11115b;
                                    jArr11[i6111110] = aVar.d;
                                    iArr10[i6111110] = aVar.f11116c;
                                }
                                j19 = iU3;
                                i46 = 8192 / iA;
                                i48 = 0;
                                while (i47 < i45) {
                                    int i6111111 = iArr10[i47];
                                    int i6111112 = z.f13456a;
                                    i48 += ((i6111111 + i46) - 1) / i46;
                                }
                                jArr12 = new long[i48];
                                iArr11 = new int[i48];
                                jArr4 = new long[i48];
                                iArr12 = new int[i48];
                                i49 = 0;
                                i50 = 0;
                                i27 = 0;
                                i51 = 0;
                                while (i50 < i45) {
                                    int i6111113 = iArr10[i50];
                                    j20 = jArr11[i50];
                                    int i6111114 = i51;
                                    int i6111115 = i45;
                                    iMax = i27;
                                    i52 = i6111114;
                                    long[] jArr1110 = jArr11;
                                    i53 = i6111113;
                                    while (i53 > 0) {
                                        int iMin6 = Math.min(i46, i53);
                                        jArr12[i52] = j20;
                                        int[] iArr111114 = iArr10;
                                        int i6111116 = iA * iMin6;
                                        iArr11[i52] = i6111116;
                                        iMax = Math.max(iMax, i6111116);
                                        jArr4[i52] = ((long) i49) * j19;
                                        iArr12[i52] = 1;
                                        j20 += (long) iArr11[i52];
                                        i49 += iMin6;
                                        i53 -= iMin6;
                                        i52++;
                                        iArr10 = iArr111114;
                                        i46 = i46;
                                    }
                                    i50++;
                                    jArr11 = jArr1110;
                                    int i6111117 = i52;
                                    i27 = iMax;
                                    i45 = i6111115;
                                    i51 = i6111117;
                                }
                                j14 = j19 * ((long) i49);
                                jArr3 = jArr12;
                                iArrCopyOf2 = iArr12;
                                iArr = iArr11;
                            } else {
                                jArrCopyOf = new long[iB];
                                iArrCopyOf = new int[iB];
                                jArrCopyOf2 = new long[iB];
                                iArrCopyOf2 = new int[iB];
                                int i6111118 = iU;
                                i19 = 0;
                                i20 = 0;
                                i21 = 0;
                                j12 = 0;
                                j13 = 0;
                                iC3 = 0;
                                iU7 = 0;
                                iU8 = i18;
                                int i6111119 = iU4;
                                i22 = iU3;
                                i23 = iU2;
                                i24 = i6111119;
                                while (true) {
                                    if (i20 < iB) {
                                        i25 = i23;
                                        break;
                                    }
                                    zA = true;
                                    while (i21 == 0) {
                                        zA = aVar.a();
                                        if (zA) {
                                            break;
                                            break;
                                        }
                                        int i711122 = i23;
                                        long j215 = aVar.d;
                                        i21 = aVar.f11116c;
                                        j13 = j215;
                                        i23 = i711122;
                                        i22 = i22;
                                        iB = iB;
                                    }
                                    i28 = iB;
                                    i25 = i23;
                                    i29 = i22;
                                    if (!zA) {
                                        Log.w("AtomParsers", "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                        iB = i20;
                                        break;
                                    }
                                    if (qVar4 != null) {
                                        while (iU7 == 0) {
                                            iU7 = qVar4.u();
                                            iC3 = qVar4.c();
                                            i24--;
                                        }
                                        iU7--;
                                    }
                                    int i711123 = iC3;
                                    jArrCopyOf[i20] = j13;
                                    iC4 = eVar.c();
                                    iArrCopyOf[i20] = iC4;
                                    if (iC4 > i19) {
                                        i19 = iC4;
                                    }
                                    jArrCopyOf2[i20] = j12 + ((long) i711123);
                                    if (qVar3 == null) {
                                        i30 = 1;
                                    } else {
                                        i30 = 0;
                                    }
                                    iArrCopyOf2[i20] = i30;
                                    if (i20 == iU8) {
                                        iArrCopyOf2[i20] = 1;
                                        iU5--;
                                        if (iU5 > 0) {
                                            qVar3.getClass();
                                            iU8 = qVar3.u() - 1;
                                        }
                                    }
                                    int i71124 = iU8;
                                    j12 += (long) i29;
                                    iU9 = i25 - 1;
                                    if (iU9 == 0) {
                                        iC5 = i29;
                                    } else {
                                        iC5 = i29;
                                    }
                                    i23 = iU9;
                                    j13 += (long) iArrCopyOf[i20];
                                    i21--;
                                    i20++;
                                    iC3 = i711123;
                                    jArrCopyOf = jArrCopyOf;
                                    iArrCopyOf = iArrCopyOf;
                                    iB = i28;
                                    i22 = iC5;
                                    iU8 = i71124;
                                }
                                int i71125 = i21;
                                long j216 = j12 + ((long) iC3);
                                if (qVar4 != null) {
                                    z15 = true;
                                    break;
                                }
                                while (true) {
                                    if (i24 > 0) {
                                        z15 = true;
                                        break;
                                    }
                                    if (qVar4.u() != 0) {
                                        z15 = false;
                                        break;
                                    }
                                    qVar4.c();
                                    i24--;
                                }
                                if (iU5 != 0) {
                                    i26 = iU7;
                                    if (z15) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    StringBuilder sb13 = new StringBuilder(str.length() + 262);
                                    sb13.append("Inconsistent stbl box for track ");
                                    jVar2 = jVar2;
                                    sb13.append(jVar2.f11208a);
                                    sb13.append(": remainingSynchronizationSamples ");
                                    sb13.append(iU5);
                                    sb13.append(", remainingSamplesAtTimestampDelta ");
                                    sb13.append(i25);
                                    sb13.append(", remainingSamplesInChunk ");
                                    sb13.append(i71125);
                                    sb13.append(", remainingTimestampDeltaChanges ");
                                    sb13.append(i6111118);
                                    sb13.append(", remainingSamplesAtTimestampOffset ");
                                    sb13.append(i26);
                                    sb13.append(str);
                                    Log.w("AtomParsers", sb13.toString());
                                } else {
                                    i26 = iU7;
                                    if (z15) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    StringBuilder sb14 = new StringBuilder(str.length() + 262);
                                    sb14.append("Inconsistent stbl box for track ");
                                    jVar2 = jVar2;
                                    sb14.append(jVar2.f11208a);
                                    sb14.append(": remainingSynchronizationSamples ");
                                    sb14.append(iU5);
                                    sb14.append(", remainingSamplesAtTimestampDelta ");
                                    sb14.append(i25);
                                    sb14.append(", remainingSamplesInChunk ");
                                    sb14.append(i71125);
                                    sb14.append(", remainingTimestampDeltaChanges ");
                                    sb14.append(i6111118);
                                    sb14.append(", remainingSamplesAtTimestampOffset ");
                                    sb14.append(i26);
                                    sb14.append(str);
                                    Log.w("AtomParsers", sb14.toString());
                                }
                                jArr3 = jArrCopyOf;
                                iArr = iArrCopyOf;
                                i27 = i19;
                                jArr4 = jArrCopyOf2;
                                j14 = j216;
                            }
                            jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                            j15 = jVar2.f11210c;
                            jArr5 = jVar2.f11214h;
                            if (jArr5 == null) {
                                z.F(jArr4, j15);
                                mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                            } else {
                                length = jArr5.length;
                                i31 = jVar2.f11209b;
                                jArr6 = jVar2.f11215i;
                                if (length == 1) {
                                    i32 = iB;
                                    iArr2 = iArr;
                                    i33 = i31;
                                    jArr7 = jArr6;
                                    iArr3 = iArrCopyOf2;
                                    if (jArr5.length == 1) {
                                    }
                                    if (i33 == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr4 = new int[jArr5.length];
                                    iArr5 = new int[jArr5.length];
                                    jArr7.getClass();
                                    i34 = 0;
                                    z17 = false;
                                    i35 = 0;
                                    i36 = 0;
                                    while (i34 < jArr5.length) {
                                        j18 = jArr7[i34];
                                        if (j18 != -1) {
                                            i41 = i34;
                                            i42 = i36;
                                            long jE15 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                            iArr4[i41] = z.f(jArr4, j18, true);
                                            iArr5[i41] = z.b(jArr4, j18 + jE15, z16);
                                            while (true) {
                                                i43 = iArr4[i41];
                                                i44 = iArr5[i41];
                                                if (i43 < i44) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr4[i41] = i43 + 1;
                                            }
                                            int i71111110 = (i44 - i43) + i35;
                                            if (i42 != i43) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            z17 = z19 | z17;
                                            i35 = i71111110;
                                            i36 = i44;
                                        } else {
                                            i41 = i34;
                                        }
                                        i34 = i41 + 1;
                                        jArr5 = jArr5;
                                    }
                                    jArr8 = jArr5;
                                    z18 = z17 | (i35 != i32);
                                    if (z18) {
                                        jArr9 = new long[i35];
                                    } else {
                                        jArr9 = jArr3;
                                    }
                                    if (z18) {
                                        iArr6 = new int[i35];
                                    } else {
                                        iArr6 = iArr2;
                                    }
                                    if (z18) {
                                        i27 = 0;
                                    }
                                    if (z18) {
                                        iArr7 = new int[i35];
                                    } else {
                                        iArr7 = iArr3;
                                    }
                                    jArr10 = new long[i35];
                                    int i71111111 = i27;
                                    i37 = 0;
                                    i38 = 0;
                                    j16 = 0;
                                    while (i37 < jArr8.length) {
                                        j17 = jArr7[i37];
                                        i39 = iArr4[i37];
                                        int[] iArr111115 = iArr4;
                                        i40 = iArr5[i37];
                                        int[] iArr111116 = iArr5;
                                        if (z18) {
                                            int i71111112 = i40 - i39;
                                            System.arraycopy(jArr3, i39, jArr9, i38, i71111112);
                                            iArr9 = iArr2;
                                            System.arraycopy(iArr9, i39, iArr6, i38, i71111112);
                                            iArr8 = iArr3;
                                            System.arraycopy(iArr8, i39, iArr7, i38, i71111112);
                                        } else {
                                            iArr8 = iArr3;
                                            iArr9 = iArr2;
                                        }
                                        while (i39 < i40) {
                                            int i71111113 = i40;
                                            long[] jArr1111 = jArr4;
                                            int[] iArr111117 = iArr8;
                                            int[] iArr111118 = iArr7;
                                            int i71111114 = i39;
                                            jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                            if (!z18) {
                                            }
                                            i38++;
                                            i39 = i71111114 + 1;
                                            i40 = i71111113;
                                            iArr7 = iArr111118;
                                            jArr4 = jArr1111;
                                            iArr8 = iArr111117;
                                        }
                                        j16 += jArr8[i37];
                                        i37++;
                                        iArr4 = iArr111115;
                                        iArr5 = iArr111116;
                                        iArr7 = iArr7;
                                        iArr3 = iArr8;
                                        iArr2 = iArr9;
                                        jArr3 = jArr3;
                                    }
                                    mVar = new m(jVar2, jArr9, iArr6, i71111111, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                } else {
                                    i32 = iB;
                                    iArr2 = iArr;
                                    i33 = i31;
                                    jArr7 = jArr6;
                                    iArr3 = iArrCopyOf2;
                                    if (jArr5.length == 1) {
                                    }
                                    if (i33 == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr4 = new int[jArr5.length];
                                    iArr5 = new int[jArr5.length];
                                    jArr7.getClass();
                                    i34 = 0;
                                    z17 = false;
                                    i35 = 0;
                                    i36 = 0;
                                    while (i34 < jArr5.length) {
                                        j18 = jArr7[i34];
                                        if (j18 != -1) {
                                            i41 = i34;
                                            i42 = i36;
                                            long jE16 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                            iArr4[i41] = z.f(jArr4, j18, true);
                                            iArr5[i41] = z.b(jArr4, j18 + jE16, z16);
                                            while (true) {
                                                i43 = iArr4[i41];
                                                i44 = iArr5[i41];
                                                if (i43 < i44) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr4[i41] = i43 + 1;
                                            }
                                            int i71111115 = (i44 - i43) + i35;
                                            if (i42 != i43) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            z17 = z19 | z17;
                                            i35 = i71111115;
                                            i36 = i44;
                                        } else {
                                            i41 = i34;
                                        }
                                        i34 = i41 + 1;
                                        jArr5 = jArr5;
                                    }
                                    jArr8 = jArr5;
                                    z18 = z17 | (i35 != i32);
                                    if (z18) {
                                        jArr9 = new long[i35];
                                    } else {
                                        jArr9 = jArr3;
                                    }
                                    if (z18) {
                                        iArr6 = new int[i35];
                                    } else {
                                        iArr6 = iArr2;
                                    }
                                    if (z18) {
                                        i27 = 0;
                                    }
                                    if (z18) {
                                        iArr7 = new int[i35];
                                    } else {
                                        iArr7 = iArr3;
                                    }
                                    jArr10 = new long[i35];
                                    int i71111116 = i27;
                                    i37 = 0;
                                    i38 = 0;
                                    j16 = 0;
                                    while (i37 < jArr8.length) {
                                        j17 = jArr7[i37];
                                        i39 = iArr4[i37];
                                        int[] iArr111119 = iArr4;
                                        i40 = iArr5[i37];
                                        int[] iArr1111110 = iArr5;
                                        if (z18) {
                                            int i71111117 = i40 - i39;
                                            System.arraycopy(jArr3, i39, jArr9, i38, i71111117);
                                            iArr9 = iArr2;
                                            System.arraycopy(iArr9, i39, iArr6, i38, i71111117);
                                            iArr8 = iArr3;
                                            System.arraycopy(iArr8, i39, iArr7, i38, i71111117);
                                        } else {
                                            iArr8 = iArr3;
                                            iArr9 = iArr2;
                                        }
                                        while (i39 < i40) {
                                            int i71111118 = i40;
                                            long[] jArr1112 = jArr4;
                                            int[] iArr1111111 = iArr8;
                                            int[] iArr1111112 = iArr7;
                                            int i71111119 = i39;
                                            jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                            if (!z18) {
                                            }
                                            i38++;
                                            i39 = i71111119 + 1;
                                            i40 = i71111118;
                                            iArr7 = iArr1111112;
                                            jArr4 = jArr1112;
                                            iArr8 = iArr1111111;
                                        }
                                        j16 += jArr8[i37];
                                        i37++;
                                        iArr4 = iArr111119;
                                        iArr5 = iArr1111110;
                                        iArr7 = iArr7;
                                        iArr3 = iArr8;
                                        iArr2 = iArr9;
                                        jArr3 = jArr3;
                                    }
                                    mVar = new m(jVar2, jArr9, iArr6, i71111116, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                }
                            }
                        }
                        arrayList = arrayList2;
                        arrayList.add(mVar);
                    }
                }
                jVar = null;
                jVar2 = (j) cVar.apply(jVar);
                if (jVar2 == null) {
                    arrayList = arrayList2;
                } else {
                    f9.a.C0114a c0114aB14 = c0114a2.b(1835297121);
                    c0114aB14.getClass();
                    f9.a.C0114a c0114aB15 = c0114aB14.b(1835626086);
                    c0114aB15.getClass();
                    c0114aB2 = c0114aB15.b(1937007212);
                    c0114aB2.getClass();
                    bVarC = c0114aB2.c(1937011578);
                    j0Var = jVar2.f11212f;
                    if (bVarC != null) {
                        eVar = new d(bVarC, j0Var);
                    } else {
                        bVarC2 = c0114aB2.c(1937013298);
                        if (bVarC2 != null) {
                            throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
                        }
                        eVar = new e(bVarC2);
                    }
                    iB = eVar.b();
                    if (iB == 0) {
                        mVar = new m(jVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                    } else {
                        bVarC3 = c0114aB2.c(1937007471);
                        if (bVarC3 == null) {
                            bVarC3 = c0114aB2.c(1668232756);
                            bVarC3.getClass();
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        f9.a.b bVarC110 = c0114aB2.c(1937011555);
                        bVarC110.getClass();
                        f9.a.b bVarC111 = c0114aB2.c(1937011827);
                        bVarC111.getClass();
                        bVarC4 = c0114aB2.c(1937011571);
                        if (bVarC4 != null) {
                            qVar3 = bVarC4.f11112b;
                        } else {
                            qVar3 = null;
                        }
                        bVarC5 = c0114aB2.c(1668576371);
                        if (bVarC5 != null) {
                            qVar4 = bVarC5.f11112b;
                        } else {
                            qVar4 = null;
                        }
                        aVar = new a(bVarC110.f11112b, bVarC3.f11112b, z13);
                        q qVar14 = bVarC111.f11112b;
                        qVar14.B(12);
                        iU = qVar14.u() - 1;
                        iU2 = qVar14.u();
                        iU3 = qVar14.u();
                        if (qVar4 != null) {
                            qVar4.B(12);
                            iU4 = qVar4.u();
                        } else {
                            iU4 = 0;
                        }
                        if (qVar3 != null) {
                            qVar3.B(12);
                            iU5 = qVar3.u();
                            if (iU5 > 0) {
                                i17 = -1;
                                iU6 = qVar3.u() - 1;
                            } else {
                                i17 = -1;
                                qVar5 = null;
                            }
                            iA = eVar.a();
                            i18 = iU6;
                            String str8 = j0Var.f6183l;
                            if (iA == i17) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                i45 = aVar.f11114a;
                                jArr11 = new long[i45];
                                iArr10 = new int[i45];
                                while (aVar.a()) {
                                    int i61111110 = aVar.f11115b;
                                    jArr11[i61111110] = aVar.d;
                                    iArr10[i61111110] = aVar.f11116c;
                                }
                                j19 = iU3;
                                i46 = 8192 / iA;
                                i48 = 0;
                                while (i47 < i45) {
                                    int i61111111 = iArr10[i47];
                                    int i61111112 = z.f13456a;
                                    i48 += ((i61111111 + i46) - 1) / i46;
                                }
                                jArr12 = new long[i48];
                                iArr11 = new int[i48];
                                jArr4 = new long[i48];
                                iArr12 = new int[i48];
                                i49 = 0;
                                i50 = 0;
                                i27 = 0;
                                i51 = 0;
                                while (i50 < i45) {
                                    int i61111113 = iArr10[i50];
                                    j20 = jArr11[i50];
                                    int i61111114 = i51;
                                    int i61111115 = i45;
                                    iMax = i27;
                                    i52 = i61111114;
                                    long[] jArr1113 = jArr11;
                                    i53 = i61111113;
                                    while (i53 > 0) {
                                        int iMin7 = Math.min(i46, i53);
                                        jArr12[i52] = j20;
                                        int[] iArr1111113 = iArr10;
                                        int i61111116 = iA * iMin7;
                                        iArr11[i52] = i61111116;
                                        iMax = Math.max(iMax, i61111116);
                                        jArr4[i52] = ((long) i49) * j19;
                                        iArr12[i52] = 1;
                                        j20 += (long) iArr11[i52];
                                        i49 += iMin7;
                                        i53 -= iMin7;
                                        i52++;
                                        iArr10 = iArr1111113;
                                        i46 = i46;
                                    }
                                    i50++;
                                    jArr11 = jArr1113;
                                    int i61111117 = i52;
                                    i27 = iMax;
                                    i45 = i61111115;
                                    i51 = i61111117;
                                }
                                j14 = j19 * ((long) i49);
                                jArr3 = jArr12;
                                iArrCopyOf2 = iArr12;
                                iArr = iArr11;
                            } else {
                                jArrCopyOf = new long[iB];
                                iArrCopyOf = new int[iB];
                                jArrCopyOf2 = new long[iB];
                                iArrCopyOf2 = new int[iB];
                                int i61111118 = iU;
                                i19 = 0;
                                i20 = 0;
                                i21 = 0;
                                j12 = 0;
                                j13 = 0;
                                iC3 = 0;
                                iU7 = 0;
                                iU8 = i18;
                                int i61111119 = iU4;
                                i22 = iU3;
                                i23 = iU2;
                                i24 = i61111119;
                                while (true) {
                                    if (i20 < iB) {
                                        i25 = i23;
                                        break;
                                    }
                                    zA = true;
                                    while (i21 == 0) {
                                        zA = aVar.a();
                                        if (zA) {
                                            break;
                                            break;
                                        }
                                        int i711124 = i23;
                                        long j217 = aVar.d;
                                        i21 = aVar.f11116c;
                                        j13 = j217;
                                        i23 = i711124;
                                        i22 = i22;
                                        iB = iB;
                                    }
                                    i28 = iB;
                                    i25 = i23;
                                    i29 = i22;
                                    if (!zA) {
                                        Log.w("AtomParsers", "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                        iB = i20;
                                        break;
                                    }
                                    if (qVar4 != null) {
                                        while (iU7 == 0) {
                                            iU7 = qVar4.u();
                                            iC3 = qVar4.c();
                                            i24--;
                                        }
                                        iU7--;
                                    }
                                    int i711125 = iC3;
                                    jArrCopyOf[i20] = j13;
                                    iC4 = eVar.c();
                                    iArrCopyOf[i20] = iC4;
                                    if (iC4 > i19) {
                                        i19 = iC4;
                                    }
                                    jArrCopyOf2[i20] = j12 + ((long) i711125);
                                    if (qVar3 == null) {
                                        i30 = 1;
                                    } else {
                                        i30 = 0;
                                    }
                                    iArrCopyOf2[i20] = i30;
                                    if (i20 == iU8) {
                                        iArrCopyOf2[i20] = 1;
                                        iU5--;
                                        if (iU5 > 0) {
                                            qVar3.getClass();
                                            iU8 = qVar3.u() - 1;
                                        }
                                    }
                                    int i71126 = iU8;
                                    j12 += (long) i29;
                                    iU9 = i25 - 1;
                                    if (iU9 == 0) {
                                        iC5 = i29;
                                    } else {
                                        iC5 = i29;
                                    }
                                    i23 = iU9;
                                    j13 += (long) iArrCopyOf[i20];
                                    i21--;
                                    i20++;
                                    iC3 = i711125;
                                    jArrCopyOf = jArrCopyOf;
                                    iArrCopyOf = iArrCopyOf;
                                    iB = i28;
                                    i22 = iC5;
                                    iU8 = i71126;
                                }
                                int i71127 = i21;
                                long j218 = j12 + ((long) iC3);
                                if (qVar4 != null) {
                                    z15 = true;
                                    break;
                                }
                                while (true) {
                                    if (i24 > 0) {
                                        z15 = true;
                                        break;
                                    }
                                    if (qVar4.u() != 0) {
                                        z15 = false;
                                        break;
                                    }
                                    qVar4.c();
                                    i24--;
                                }
                                if (iU5 != 0) {
                                    i26 = iU7;
                                    if (z15) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    StringBuilder sb15 = new StringBuilder(str.length() + 262);
                                    sb15.append("Inconsistent stbl box for track ");
                                    jVar2 = jVar2;
                                    sb15.append(jVar2.f11208a);
                                    sb15.append(": remainingSynchronizationSamples ");
                                    sb15.append(iU5);
                                    sb15.append(", remainingSamplesAtTimestampDelta ");
                                    sb15.append(i25);
                                    sb15.append(", remainingSamplesInChunk ");
                                    sb15.append(i71127);
                                    sb15.append(", remainingTimestampDeltaChanges ");
                                    sb15.append(i61111118);
                                    sb15.append(", remainingSamplesAtTimestampOffset ");
                                    sb15.append(i26);
                                    sb15.append(str);
                                    Log.w("AtomParsers", sb15.toString());
                                } else {
                                    i26 = iU7;
                                    if (z15) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    StringBuilder sb16 = new StringBuilder(str.length() + 262);
                                    sb16.append("Inconsistent stbl box for track ");
                                    jVar2 = jVar2;
                                    sb16.append(jVar2.f11208a);
                                    sb16.append(": remainingSynchronizationSamples ");
                                    sb16.append(iU5);
                                    sb16.append(", remainingSamplesAtTimestampDelta ");
                                    sb16.append(i25);
                                    sb16.append(", remainingSamplesInChunk ");
                                    sb16.append(i71127);
                                    sb16.append(", remainingTimestampDeltaChanges ");
                                    sb16.append(i61111118);
                                    sb16.append(", remainingSamplesAtTimestampOffset ");
                                    sb16.append(i26);
                                    sb16.append(str);
                                    Log.w("AtomParsers", sb16.toString());
                                }
                                jArr3 = jArrCopyOf;
                                iArr = iArrCopyOf;
                                i27 = i19;
                                jArr4 = jArrCopyOf2;
                                j14 = j218;
                            }
                            jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                            j15 = jVar2.f11210c;
                            jArr5 = jVar2.f11214h;
                            if (jArr5 == null) {
                                z.F(jArr4, j15);
                                mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                            } else {
                                length = jArr5.length;
                                i31 = jVar2.f11209b;
                                jArr6 = jVar2.f11215i;
                                if (length == 1) {
                                    i32 = iB;
                                    iArr2 = iArr;
                                    i33 = i31;
                                    jArr7 = jArr6;
                                    iArr3 = iArrCopyOf2;
                                    if (jArr5.length == 1) {
                                    }
                                    if (i33 == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr4 = new int[jArr5.length];
                                    iArr5 = new int[jArr5.length];
                                    jArr7.getClass();
                                    i34 = 0;
                                    z17 = false;
                                    i35 = 0;
                                    i36 = 0;
                                    while (i34 < jArr5.length) {
                                        j18 = jArr7[i34];
                                        if (j18 != -1) {
                                            i41 = i34;
                                            i42 = i36;
                                            long jE17 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                            iArr4[i41] = z.f(jArr4, j18, true);
                                            iArr5[i41] = z.b(jArr4, j18 + jE17, z16);
                                            while (true) {
                                                i43 = iArr4[i41];
                                                i44 = iArr5[i41];
                                                if (i43 < i44) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr4[i41] = i43 + 1;
                                            }
                                            int i711111110 = (i44 - i43) + i35;
                                            if (i42 != i43) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            z17 = z19 | z17;
                                            i35 = i711111110;
                                            i36 = i44;
                                        } else {
                                            i41 = i34;
                                        }
                                        i34 = i41 + 1;
                                        jArr5 = jArr5;
                                    }
                                    jArr8 = jArr5;
                                    z18 = z17 | (i35 != i32);
                                    if (z18) {
                                        jArr9 = new long[i35];
                                    } else {
                                        jArr9 = jArr3;
                                    }
                                    if (z18) {
                                        iArr6 = new int[i35];
                                    } else {
                                        iArr6 = iArr2;
                                    }
                                    if (z18) {
                                        i27 = 0;
                                    }
                                    if (z18) {
                                        iArr7 = new int[i35];
                                    } else {
                                        iArr7 = iArr3;
                                    }
                                    jArr10 = new long[i35];
                                    int i711111111 = i27;
                                    i37 = 0;
                                    i38 = 0;
                                    j16 = 0;
                                    while (i37 < jArr8.length) {
                                        j17 = jArr7[i37];
                                        i39 = iArr4[i37];
                                        int[] iArr1111114 = iArr4;
                                        i40 = iArr5[i37];
                                        int[] iArr1111115 = iArr5;
                                        if (z18) {
                                            int i711111112 = i40 - i39;
                                            System.arraycopy(jArr3, i39, jArr9, i38, i711111112);
                                            iArr9 = iArr2;
                                            System.arraycopy(iArr9, i39, iArr6, i38, i711111112);
                                            iArr8 = iArr3;
                                            System.arraycopy(iArr8, i39, iArr7, i38, i711111112);
                                        } else {
                                            iArr8 = iArr3;
                                            iArr9 = iArr2;
                                        }
                                        while (i39 < i40) {
                                            int i711111113 = i40;
                                            long[] jArr1114 = jArr4;
                                            int[] iArr1111116 = iArr8;
                                            int[] iArr1111117 = iArr7;
                                            int i711111114 = i39;
                                            jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                            if (!z18) {
                                            }
                                            i38++;
                                            i39 = i711111114 + 1;
                                            i40 = i711111113;
                                            iArr7 = iArr1111117;
                                            jArr4 = jArr1114;
                                            iArr8 = iArr1111116;
                                        }
                                        j16 += jArr8[i37];
                                        i37++;
                                        iArr4 = iArr1111114;
                                        iArr5 = iArr1111115;
                                        iArr7 = iArr7;
                                        iArr3 = iArr8;
                                        iArr2 = iArr9;
                                        jArr3 = jArr3;
                                    }
                                    mVar = new m(jVar2, jArr9, iArr6, i711111111, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                } else {
                                    i32 = iB;
                                    iArr2 = iArr;
                                    i33 = i31;
                                    jArr7 = jArr6;
                                    iArr3 = iArrCopyOf2;
                                    if (jArr5.length == 1) {
                                    }
                                    if (i33 == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr4 = new int[jArr5.length];
                                    iArr5 = new int[jArr5.length];
                                    jArr7.getClass();
                                    i34 = 0;
                                    z17 = false;
                                    i35 = 0;
                                    i36 = 0;
                                    while (i34 < jArr5.length) {
                                        j18 = jArr7[i34];
                                        if (j18 != -1) {
                                            i41 = i34;
                                            i42 = i36;
                                            long jE18 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                            iArr4[i41] = z.f(jArr4, j18, true);
                                            iArr5[i41] = z.b(jArr4, j18 + jE18, z16);
                                            while (true) {
                                                i43 = iArr4[i41];
                                                i44 = iArr5[i41];
                                                if (i43 < i44) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr4[i41] = i43 + 1;
                                            }
                                            int i711111115 = (i44 - i43) + i35;
                                            if (i42 != i43) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            z17 = z19 | z17;
                                            i35 = i711111115;
                                            i36 = i44;
                                        } else {
                                            i41 = i34;
                                        }
                                        i34 = i41 + 1;
                                        jArr5 = jArr5;
                                    }
                                    jArr8 = jArr5;
                                    z18 = z17 | (i35 != i32);
                                    if (z18) {
                                        jArr9 = new long[i35];
                                    } else {
                                        jArr9 = jArr3;
                                    }
                                    if (z18) {
                                        iArr6 = new int[i35];
                                    } else {
                                        iArr6 = iArr2;
                                    }
                                    if (z18) {
                                        i27 = 0;
                                    }
                                    if (z18) {
                                        iArr7 = new int[i35];
                                    } else {
                                        iArr7 = iArr3;
                                    }
                                    jArr10 = new long[i35];
                                    int i711111116 = i27;
                                    i37 = 0;
                                    i38 = 0;
                                    j16 = 0;
                                    while (i37 < jArr8.length) {
                                        j17 = jArr7[i37];
                                        i39 = iArr4[i37];
                                        int[] iArr1111118 = iArr4;
                                        i40 = iArr5[i37];
                                        int[] iArr1111119 = iArr5;
                                        if (z18) {
                                            int i711111117 = i40 - i39;
                                            System.arraycopy(jArr3, i39, jArr9, i38, i711111117);
                                            iArr9 = iArr2;
                                            System.arraycopy(iArr9, i39, iArr6, i38, i711111117);
                                            iArr8 = iArr3;
                                            System.arraycopy(iArr8, i39, iArr7, i38, i711111117);
                                        } else {
                                            iArr8 = iArr3;
                                            iArr9 = iArr2;
                                        }
                                        while (i39 < i40) {
                                            int i711111118 = i40;
                                            long[] jArr1115 = jArr4;
                                            int[] iArr11111110 = iArr8;
                                            int[] iArr11111111 = iArr7;
                                            int i711111119 = i39;
                                            jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                            if (!z18) {
                                            }
                                            i38++;
                                            i39 = i711111119 + 1;
                                            i40 = i711111118;
                                            iArr7 = iArr11111111;
                                            jArr4 = jArr1115;
                                            iArr8 = iArr11111110;
                                        }
                                        j16 += jArr8[i37];
                                        i37++;
                                        iArr4 = iArr1111118;
                                        iArr5 = iArr1111119;
                                        iArr7 = iArr7;
                                        iArr3 = iArr8;
                                        iArr2 = iArr9;
                                        jArr3 = jArr3;
                                    }
                                    mVar = new m(jVar2, jArr9, iArr6, i711111116, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                                }
                            }
                        } else {
                            i17 = -1;
                            qVar5 = qVar3;
                            iU5 = 0;
                        }
                        qVar3 = qVar5;
                        iU6 = -1;
                        iA = eVar.a();
                        i18 = iU6;
                        String str9 = j0Var.f6183l;
                        if (iA == i17) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            i45 = aVar.f11114a;
                            jArr11 = new long[i45];
                            iArr10 = new int[i45];
                            while (aVar.a()) {
                                int i611111110 = aVar.f11115b;
                                jArr11[i611111110] = aVar.d;
                                iArr10[i611111110] = aVar.f11116c;
                            }
                            j19 = iU3;
                            i46 = 8192 / iA;
                            i48 = 0;
                            while (i47 < i45) {
                                int i611111111 = iArr10[i47];
                                int i611111112 = z.f13456a;
                                i48 += ((i611111111 + i46) - 1) / i46;
                            }
                            jArr12 = new long[i48];
                            iArr11 = new int[i48];
                            jArr4 = new long[i48];
                            iArr12 = new int[i48];
                            i49 = 0;
                            i50 = 0;
                            i27 = 0;
                            i51 = 0;
                            while (i50 < i45) {
                                int i611111113 = iArr10[i50];
                                j20 = jArr11[i50];
                                int i611111114 = i51;
                                int i611111115 = i45;
                                iMax = i27;
                                i52 = i611111114;
                                long[] jArr1116 = jArr11;
                                i53 = i611111113;
                                while (i53 > 0) {
                                    int iMin8 = Math.min(i46, i53);
                                    jArr12[i52] = j20;
                                    int[] iArr11111112 = iArr10;
                                    int i611111116 = iA * iMin8;
                                    iArr11[i52] = i611111116;
                                    iMax = Math.max(iMax, i611111116);
                                    jArr4[i52] = ((long) i49) * j19;
                                    iArr12[i52] = 1;
                                    j20 += (long) iArr11[i52];
                                    i49 += iMin8;
                                    i53 -= iMin8;
                                    i52++;
                                    iArr10 = iArr11111112;
                                    i46 = i46;
                                }
                                i50++;
                                jArr11 = jArr1116;
                                int i611111117 = i52;
                                i27 = iMax;
                                i45 = i611111115;
                                i51 = i611111117;
                            }
                            j14 = j19 * ((long) i49);
                            jArr3 = jArr12;
                            iArrCopyOf2 = iArr12;
                            iArr = iArr11;
                        } else {
                            jArrCopyOf = new long[iB];
                            iArrCopyOf = new int[iB];
                            jArrCopyOf2 = new long[iB];
                            iArrCopyOf2 = new int[iB];
                            int i611111118 = iU;
                            i19 = 0;
                            i20 = 0;
                            i21 = 0;
                            j12 = 0;
                            j13 = 0;
                            iC3 = 0;
                            iU7 = 0;
                            iU8 = i18;
                            int i611111119 = iU4;
                            i22 = iU3;
                            i23 = iU2;
                            i24 = i611111119;
                            while (true) {
                                if (i20 < iB) {
                                    i25 = i23;
                                    break;
                                }
                                zA = true;
                                while (i21 == 0) {
                                    zA = aVar.a();
                                    if (zA) {
                                        break;
                                        break;
                                    }
                                    int i711126 = i23;
                                    long j219 = aVar.d;
                                    i21 = aVar.f11116c;
                                    j13 = j219;
                                    i23 = i711126;
                                    i22 = i22;
                                    iB = iB;
                                }
                                i28 = iB;
                                i25 = i23;
                                i29 = i22;
                                if (!zA) {
                                    Log.w("AtomParsers", "Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i20);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i20);
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i20);
                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i20);
                                    iB = i20;
                                    break;
                                }
                                if (qVar4 != null) {
                                    while (iU7 == 0) {
                                        iU7 = qVar4.u();
                                        iC3 = qVar4.c();
                                        i24--;
                                    }
                                    iU7--;
                                }
                                int i711127 = iC3;
                                jArrCopyOf[i20] = j13;
                                iC4 = eVar.c();
                                iArrCopyOf[i20] = iC4;
                                if (iC4 > i19) {
                                    i19 = iC4;
                                }
                                jArrCopyOf2[i20] = j12 + ((long) i711127);
                                if (qVar3 == null) {
                                    i30 = 1;
                                } else {
                                    i30 = 0;
                                }
                                iArrCopyOf2[i20] = i30;
                                if (i20 == iU8) {
                                    iArrCopyOf2[i20] = 1;
                                    iU5--;
                                    if (iU5 > 0) {
                                        qVar3.getClass();
                                        iU8 = qVar3.u() - 1;
                                    }
                                }
                                int i71128 = iU8;
                                j12 += (long) i29;
                                iU9 = i25 - 1;
                                if (iU9 == 0) {
                                    iC5 = i29;
                                } else {
                                    iC5 = i29;
                                }
                                i23 = iU9;
                                j13 += (long) iArrCopyOf[i20];
                                i21--;
                                i20++;
                                iC3 = i711127;
                                jArrCopyOf = jArrCopyOf;
                                iArrCopyOf = iArrCopyOf;
                                iB = i28;
                                i22 = iC5;
                                iU8 = i71128;
                            }
                            int i71129 = i21;
                            long j2110 = j12 + ((long) iC3);
                            if (qVar4 != null) {
                                z15 = true;
                                break;
                            }
                            while (true) {
                                if (i24 > 0) {
                                    z15 = true;
                                    break;
                                }
                                if (qVar4.u() != 0) {
                                    z15 = false;
                                    break;
                                }
                                qVar4.c();
                                i24--;
                            }
                            if (iU5 != 0) {
                                i26 = iU7;
                                if (z15) {
                                    str = ", ctts invalid";
                                } else {
                                    str = "";
                                }
                                StringBuilder sb17 = new StringBuilder(str.length() + 262);
                                sb17.append("Inconsistent stbl box for track ");
                                jVar2 = jVar2;
                                sb17.append(jVar2.f11208a);
                                sb17.append(": remainingSynchronizationSamples ");
                                sb17.append(iU5);
                                sb17.append(", remainingSamplesAtTimestampDelta ");
                                sb17.append(i25);
                                sb17.append(", remainingSamplesInChunk ");
                                sb17.append(i71129);
                                sb17.append(", remainingTimestampDeltaChanges ");
                                sb17.append(i611111118);
                                sb17.append(", remainingSamplesAtTimestampOffset ");
                                sb17.append(i26);
                                sb17.append(str);
                                Log.w("AtomParsers", sb17.toString());
                            } else {
                                i26 = iU7;
                                if (z15) {
                                    str = ", ctts invalid";
                                } else {
                                    str = "";
                                }
                                StringBuilder sb18 = new StringBuilder(str.length() + 262);
                                sb18.append("Inconsistent stbl box for track ");
                                jVar2 = jVar2;
                                sb18.append(jVar2.f11208a);
                                sb18.append(": remainingSynchronizationSamples ");
                                sb18.append(iU5);
                                sb18.append(", remainingSamplesAtTimestampDelta ");
                                sb18.append(i25);
                                sb18.append(", remainingSamplesInChunk ");
                                sb18.append(i71129);
                                sb18.append(", remainingTimestampDeltaChanges ");
                                sb18.append(i611111118);
                                sb18.append(", remainingSamplesAtTimestampOffset ");
                                sb18.append(i26);
                                sb18.append(str);
                                Log.w("AtomParsers", sb18.toString());
                            }
                            jArr3 = jArrCopyOf;
                            iArr = iArrCopyOf;
                            i27 = i19;
                            jArr4 = jArrCopyOf2;
                            j14 = j2110;
                        }
                        jE2 = z.E(j14, 1000000L, jVar2.f11210c);
                        j15 = jVar2.f11210c;
                        jArr5 = jVar2.f11214h;
                        if (jArr5 == null) {
                            z.F(jArr4, j15);
                            mVar = new m(jVar2, jArr3, iArr, i27, jArr4, iArrCopyOf2, jE2);
                        } else {
                            length = jArr5.length;
                            i31 = jVar2.f11209b;
                            jArr6 = jVar2.f11215i;
                            if (length == 1) {
                                i32 = iB;
                                iArr2 = iArr;
                                i33 = i31;
                                jArr7 = jArr6;
                                iArr3 = iArrCopyOf2;
                                if (jArr5.length == 1) {
                                }
                                if (i33 == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                iArr4 = new int[jArr5.length];
                                iArr5 = new int[jArr5.length];
                                jArr7.getClass();
                                i34 = 0;
                                z17 = false;
                                i35 = 0;
                                i36 = 0;
                                while (i34 < jArr5.length) {
                                    j18 = jArr7[i34];
                                    if (j18 != -1) {
                                        i41 = i34;
                                        i42 = i36;
                                        long jE19 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                        iArr4[i41] = z.f(jArr4, j18, true);
                                        iArr5[i41] = z.b(jArr4, j18 + jE19, z16);
                                        while (true) {
                                            i43 = iArr4[i41];
                                            i44 = iArr5[i41];
                                            if (i43 < i44) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr4[i41] = i43 + 1;
                                        }
                                        int i7111111110 = (i44 - i43) + i35;
                                        if (i42 != i43) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        z17 = z19 | z17;
                                        i35 = i7111111110;
                                        i36 = i44;
                                    } else {
                                        i41 = i34;
                                    }
                                    i34 = i41 + 1;
                                    jArr5 = jArr5;
                                }
                                jArr8 = jArr5;
                                z18 = z17 | (i35 != i32);
                                if (z18) {
                                    jArr9 = new long[i35];
                                } else {
                                    jArr9 = jArr3;
                                }
                                if (z18) {
                                    iArr6 = new int[i35];
                                } else {
                                    iArr6 = iArr2;
                                }
                                if (z18) {
                                    i27 = 0;
                                }
                                if (z18) {
                                    iArr7 = new int[i35];
                                } else {
                                    iArr7 = iArr3;
                                }
                                jArr10 = new long[i35];
                                int i7111111111 = i27;
                                i37 = 0;
                                i38 = 0;
                                j16 = 0;
                                while (i37 < jArr8.length) {
                                    j17 = jArr7[i37];
                                    i39 = iArr4[i37];
                                    int[] iArr11111113 = iArr4;
                                    i40 = iArr5[i37];
                                    int[] iArr11111114 = iArr5;
                                    if (z18) {
                                        int i7111111112 = i40 - i39;
                                        System.arraycopy(jArr3, i39, jArr9, i38, i7111111112);
                                        iArr9 = iArr2;
                                        System.arraycopy(iArr9, i39, iArr6, i38, i7111111112);
                                        iArr8 = iArr3;
                                        System.arraycopy(iArr8, i39, iArr7, i38, i7111111112);
                                    } else {
                                        iArr8 = iArr3;
                                        iArr9 = iArr2;
                                    }
                                    while (i39 < i40) {
                                        int i7111111113 = i40;
                                        long[] jArr1117 = jArr4;
                                        int[] iArr11111115 = iArr8;
                                        int[] iArr11111116 = iArr7;
                                        int i7111111114 = i39;
                                        jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                        if (!z18) {
                                        }
                                        i38++;
                                        i39 = i7111111114 + 1;
                                        i40 = i7111111113;
                                        iArr7 = iArr11111116;
                                        jArr4 = jArr1117;
                                        iArr8 = iArr11111115;
                                    }
                                    j16 += jArr8[i37];
                                    i37++;
                                    iArr4 = iArr11111113;
                                    iArr5 = iArr11111114;
                                    iArr7 = iArr7;
                                    iArr3 = iArr8;
                                    iArr2 = iArr9;
                                    jArr3 = jArr3;
                                }
                                mVar = new m(jVar2, jArr9, iArr6, i7111111111, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                            } else {
                                i32 = iB;
                                iArr2 = iArr;
                                i33 = i31;
                                jArr7 = jArr6;
                                iArr3 = iArrCopyOf2;
                                if (jArr5.length == 1) {
                                }
                                if (i33 == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                iArr4 = new int[jArr5.length];
                                iArr5 = new int[jArr5.length];
                                jArr7.getClass();
                                i34 = 0;
                                z17 = false;
                                i35 = 0;
                                i36 = 0;
                                while (i34 < jArr5.length) {
                                    j18 = jArr7[i34];
                                    if (j18 != -1) {
                                        i41 = i34;
                                        i42 = i36;
                                        long jE110 = z.E(jArr5[i34], jVar2.f11210c, jVar2.d);
                                        iArr4[i41] = z.f(jArr4, j18, true);
                                        iArr5[i41] = z.b(jArr4, j18 + jE110, z16);
                                        while (true) {
                                            i43 = iArr4[i41];
                                            i44 = iArr5[i41];
                                            if (i43 < i44) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr4[i41] = i43 + 1;
                                        }
                                        int i7111111115 = (i44 - i43) + i35;
                                        if (i42 != i43) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        z17 = z19 | z17;
                                        i35 = i7111111115;
                                        i36 = i44;
                                    } else {
                                        i41 = i34;
                                    }
                                    i34 = i41 + 1;
                                    jArr5 = jArr5;
                                }
                                jArr8 = jArr5;
                                z18 = z17 | (i35 != i32);
                                if (z18) {
                                    jArr9 = new long[i35];
                                } else {
                                    jArr9 = jArr3;
                                }
                                if (z18) {
                                    iArr6 = new int[i35];
                                } else {
                                    iArr6 = iArr2;
                                }
                                if (z18) {
                                    i27 = 0;
                                }
                                if (z18) {
                                    iArr7 = new int[i35];
                                } else {
                                    iArr7 = iArr3;
                                }
                                jArr10 = new long[i35];
                                int i7111111116 = i27;
                                i37 = 0;
                                i38 = 0;
                                j16 = 0;
                                while (i37 < jArr8.length) {
                                    j17 = jArr7[i37];
                                    i39 = iArr4[i37];
                                    int[] iArr11111117 = iArr4;
                                    i40 = iArr5[i37];
                                    int[] iArr11111118 = iArr5;
                                    if (z18) {
                                        int i7111111117 = i40 - i39;
                                        System.arraycopy(jArr3, i39, jArr9, i38, i7111111117);
                                        iArr9 = iArr2;
                                        System.arraycopy(iArr9, i39, iArr6, i38, i7111111117);
                                        iArr8 = iArr3;
                                        System.arraycopy(iArr8, i39, iArr7, i38, i7111111117);
                                    } else {
                                        iArr8 = iArr3;
                                        iArr9 = iArr2;
                                    }
                                    while (i39 < i40) {
                                        int i7111111118 = i40;
                                        long[] jArr1118 = jArr4;
                                        int[] iArr11111119 = iArr8;
                                        int[] iArr111111110 = iArr7;
                                        int i7111111119 = i39;
                                        jArr10[i38] = z.E(j16, 1000000L, jVar2.d) + z.E(Math.max(0L, jArr4[i39] - j17), 1000000L, jVar2.f11210c);
                                        if (!z18) {
                                        }
                                        i38++;
                                        i39 = i7111111119 + 1;
                                        i40 = i7111111118;
                                        iArr7 = iArr111111110;
                                        jArr4 = jArr1118;
                                        iArr8 = iArr11111119;
                                    }
                                    j16 += jArr8[i37];
                                    i37++;
                                    iArr4 = iArr11111117;
                                    iArr5 = iArr11111118;
                                    iArr7 = iArr7;
                                    iArr3 = iArr8;
                                    iArr2 = iArr9;
                                    jArr3 = jArr3;
                                }
                                mVar = new m(jVar2, jArr9, iArr6, i7111111116, jArr10, iArr7, z.E(j16, 1000000L, jVar2.d));
                            }
                        }
                    }
                    arrayList = arrayList2;
                    arrayList.add(mVar);
                }
            }
            i54 = i16 + 1;
            arrayList2 = arrayList;
        }
    }
}
