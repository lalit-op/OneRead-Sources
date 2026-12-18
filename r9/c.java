package r9;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ka.q;
import ka.w;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f15774a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i9.b f15775b = new i9.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w f15776c;

    @Override // androidx.appcompat.widget.wps.system.b
    public final k9.a t(k9.d dVar, ByteBuffer byteBuffer) {
        k9.a.b eVar;
        long j10;
        long j11;
        ArrayList arrayList;
        long j12;
        long j13;
        boolean z10;
        boolean z11;
        boolean z12;
        int iW;
        int iR;
        int iR2;
        long jS;
        boolean z13;
        List list;
        long j14;
        long j15;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i10;
        int i11;
        int iR3;
        boolean z18;
        w wVar = this.f15776c;
        if (wVar == null || dVar.f13368i != wVar.d()) {
            w wVar2 = new w(dVar.f5992e);
            this.f15776c = wVar2;
            wVar2.a(dVar.f5992e - dVar.f13368i);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        q qVar = this.f15774a;
        qVar.z(iLimit, bArrArray);
        i9.b bVar = this.f15775b;
        bVar.j(iLimit, bArrArray);
        bVar.m(39);
        long jG = (((long) bVar.g(1)) << 32) | ((long) bVar.g(32));
        bVar.m(20);
        int iG = bVar.g(12);
        int iG2 = bVar.g(8);
        qVar.C(14);
        if (iG2 == 0) {
            eVar = new e();
        } else if (iG2 != 255) {
            long j16 = 0;
            long j17 = 1;
            long jS2 = -9223372036854775807L;
            if (iG2 == 4) {
                int iR4 = qVar.r();
                ArrayList arrayList2 = new ArrayList(iR4);
                int i12 = 0;
                while (i12 < iR4) {
                    long jS3 = qVar.s();
                    boolean z19 = (qVar.r() & 128) != 0;
                    ArrayList arrayList3 = new ArrayList();
                    if (z19) {
                        j10 = j17;
                        j11 = j16;
                        arrayList = arrayList3;
                        j12 = -9223372036854775807L;
                        j13 = -9223372036854775807L;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        iW = 0;
                        iR = 0;
                        iR2 = 0;
                    } else {
                        int iR5 = qVar.r();
                        boolean z20 = (iR5 & 128) != 0;
                        boolean z21 = (iR5 & 64) != 0;
                        boolean z22 = (iR5 & 32) != 0;
                        long jS4 = z21 ? qVar.s() : -9223372036854775807L;
                        if (!z21) {
                            int iR6 = qVar.r();
                            ArrayList arrayList4 = new ArrayList(iR6);
                            for (int i13 = 0; i13 < iR6; i13++) {
                                arrayList4.add(new f.b(qVar.r(), qVar.s()));
                            }
                            arrayList3 = arrayList4;
                        }
                        if (z22) {
                            long jR = qVar.r();
                            j11 = 0;
                            z13 = (jR & 128) != 0;
                            j10 = 1;
                            jS = ((((jR & 1) << 32) | qVar.s()) * 1000) / 90;
                        } else {
                            j10 = 1;
                            j11 = 0;
                            jS = -9223372036854775807L;
                            z13 = false;
                        }
                        z12 = z13;
                        arrayList = arrayList3;
                        z10 = z20;
                        z11 = z21;
                        j12 = jS4;
                        j13 = jS;
                        iW = qVar.w();
                        iR = qVar.r();
                        iR2 = qVar.r();
                    }
                    arrayList2.add(new f.c(jS3, z19, z10, z11, arrayList, j12, z12, j13, iW, iR, iR2));
                    i12++;
                    j16 = j11;
                    j17 = j10;
                }
                eVar = new f(arrayList2);
            } else if (iG2 == 5) {
                w wVar3 = this.f15776c;
                long jS5 = qVar.s();
                boolean z23 = (qVar.r() & 128) != 0;
                List listEmptyList = Collections.emptyList();
                if (z23) {
                    list = listEmptyList;
                    j14 = -9223372036854775807L;
                    j15 = -9223372036854775807L;
                    z14 = false;
                    z15 = false;
                    z16 = false;
                    z17 = false;
                    i10 = 0;
                    i11 = 0;
                    iR3 = 0;
                } else {
                    int iR7 = qVar.r();
                    boolean z24 = (iR7 & 128) != 0;
                    boolean z25 = (iR7 & 64) != 0;
                    boolean z26 = (iR7 & 32) != 0;
                    boolean z27 = (iR7 & 16) != 0;
                    long jL = (!z25 || z27) ? -9223372036854775807L : g.l(jG, qVar);
                    if (!z25) {
                        int iR8 = qVar.r();
                        ArrayList arrayList5 = new ArrayList(iR8);
                        for (int i14 = 0; i14 < iR8; i14++) {
                            int iR9 = qVar.r();
                            long jL2 = !z27 ? g.l(jG, qVar) : -9223372036854775807L;
                            arrayList5.add(new d.b(iR9, jL2, wVar3.b(jL2)));
                        }
                        listEmptyList = arrayList5;
                    }
                    if (z26) {
                        long jR2 = qVar.r();
                        z18 = (jR2 & 128) != 0;
                        jS2 = ((((jR2 & 1) << 32) | qVar.s()) * 1000) / 90;
                    } else {
                        z18 = false;
                    }
                    int iW2 = qVar.w();
                    int iR10 = qVar.r();
                    z17 = z18;
                    iR3 = qVar.r();
                    list = listEmptyList;
                    z14 = z24;
                    i10 = iW2;
                    i11 = iR10;
                    j15 = jS2;
                    long j18 = jL;
                    z16 = z27;
                    z15 = z25;
                    j14 = j18;
                }
                eVar = new d(jS5, z23, z14, z15, z16, j14, wVar3.b(j14), list, z17, j15, i10, i11, iR3);
            } else if (iG2 != 6) {
                eVar = null;
            } else {
                w wVar4 = this.f15776c;
                long jL3 = g.l(jG, qVar);
                eVar = new g(jL3, wVar4.b(jL3));
            }
        } else {
            long jS6 = qVar.s();
            int i15 = iG - 4;
            byte[] bArr = new byte[i15];
            qVar.b(0, i15, bArr);
            eVar = new a(jS6, bArr, jG);
        }
        return eVar == null ? new k9.a(new k9.a.b[0]) : new k9.a(eVar);
    }
}
