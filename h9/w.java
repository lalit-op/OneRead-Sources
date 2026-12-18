package h9;

import android.util.Log;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class w implements y8.h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f12160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f12161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y8.j f12162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12163k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.w f12154a = new ka.w(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.q f12156c = new ka.q(4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f12155b = new SparseArray<>();
    public final v d = new v();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f12164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ka.w f12165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i9.b f12166c = new i9.b(new byte[64], 1, 0);
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12167e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12168f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f12169g;

        public a(j jVar, ka.w wVar) {
            this.f12164a = jVar;
            this.f12165b = wVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01fb  */
    @Override // y8.h
    public final int b(y8.i iVar, y8.t tVar) {
        int i10;
        j kVar;
        int iW;
        y8.j jVar;
        y8.u bVar;
        ka.a.f(this.f12162j);
        long length = iVar.getLength();
        int i11 = 1;
        boolean z10 = length != -1;
        long j10 = -9223372036854775807L;
        v vVar = this.d;
        if (z10 && !vVar.f12149c) {
            boolean z11 = vVar.f12150e;
            ka.q qVar = vVar.f12148b;
            if (z11) {
                if (vVar.f12152g != -9223372036854775807L) {
                    if (vVar.d) {
                        long j11 = vVar.f12151f;
                        if (j11 != -9223372036854775807L) {
                            ka.w wVar = vVar.f12147a;
                            long jB = wVar.b(vVar.f12152g) - wVar.b(j11);
                            vVar.f12153h = jB;
                            if (jB < 0) {
                                StringBuilder sb2 = new StringBuilder(65);
                                sb2.append("Invalid duration: ");
                                sb2.append(jB);
                                sb2.append(". Using TIME_UNSET instead.");
                                Log.w("PsDurationReader", sb2.toString());
                                vVar.f12153h = -9223372036854775807L;
                            }
                        }
                    } else {
                        int iMin = (int) Math.min(20000L, iVar.getLength());
                        long j12 = 0;
                        if (iVar.getPosition() != j12) {
                            tVar.f19022a = j12;
                        } else {
                            qVar.y(iMin);
                            iVar.i();
                            iVar.a(0, iMin, qVar.f13436a);
                            int i12 = qVar.f13438c;
                            for (int i13 = qVar.f13437b; i13 < i12 - 3; i13++) {
                                if (v.b(i13, qVar.f13436a) == 442) {
                                    qVar.B(i13 + 4);
                                    long jC = v.c(qVar);
                                    if (jC != -9223372036854775807L) {
                                        j10 = jC;
                                        break;
                                    }
                                }
                            }
                            vVar.f12151f = j10;
                            vVar.d = true;
                            i11 = 0;
                        }
                    }
                }
                vVar.a(iVar);
                return 0;
            }
            long length2 = iVar.getLength();
            int iMin2 = (int) Math.min(20000L, length2);
            long j13 = length2 - ((long) iMin2);
            if (iVar.getPosition() != j13) {
                tVar.f19022a = j13;
            } else {
                qVar.y(iMin2);
                iVar.i();
                iVar.a(0, iMin2, qVar.f13436a);
                int i14 = qVar.f13437b;
                for (int i15 = qVar.f13438c - 4; i15 >= i14; i15--) {
                    if (v.b(i15, qVar.f13436a) == 442) {
                        qVar.B(i15 + 4);
                        long jC2 = v.c(qVar);
                        if (jC2 != -9223372036854775807L) {
                            j10 = jC2;
                            break;
                        }
                    }
                }
                vVar.f12152g = j10;
                vVar.f12150e = true;
                i11 = 0;
            }
            return i11;
        }
        if (this.f12163k) {
            i10 = UnknownRecord.CODENAME_1BA;
        } else {
            this.f12163k = true;
            long j14 = vVar.f12153h;
            if (j14 != -9223372036854775807L) {
                ka.w wVar2 = vVar.f12147a;
                i10 = UnknownRecord.CODENAME_1BA;
                u uVar = new u(wVar2, j14, length);
                this.f12161i = uVar;
                jVar = this.f12162j;
                bVar = uVar.f18958a;
            } else {
                i10 = UnknownRecord.CODENAME_1BA;
                jVar = this.f12162j;
                bVar = new y8.u.b(j14);
            }
            jVar.u(bVar);
        }
        u uVar2 = this.f12161i;
        if (uVar2 != null) {
            if (uVar2.f18960c != null) {
                return uVar2.a(iVar, tVar);
            }
        }
        iVar.i();
        long jF = length != -1 ? length - iVar.f() : -1L;
        if (jF != -1 && jF < 4) {
            return -1;
        }
        ka.q qVar2 = this.f12156c;
        if (!iVar.e(qVar2.f13436a, 0, 4, true)) {
            return -1;
        }
        qVar2.B(0);
        int iC = qVar2.c();
        if (iC == 441) {
            return -1;
        }
        if (iC == i10) {
            iVar.a(0, 10, qVar2.f13436a);
            qVar2.B(9);
            iW = (qVar2.r() & 7) + 14;
        } else {
            if (iC != 443) {
                if (((iC & (-256)) >> 8) != 1) {
                    iVar.j(1);
                    return 0;
                }
                int i16 = iC & FunctionEval.FunctionID.EXTERNAL_FUNC;
                SparseArray<a> sparseArray = this.f12155b;
                a aVar = sparseArray.get(i16);
                if (!this.f12157e) {
                    if (aVar == null) {
                        j jVar2 = null;
                        if (i16 == 189) {
                            kVar = new b(null);
                        } else {
                            if ((i16 & 224) == 192) {
                                kVar = new q(null);
                            } else if ((i16 & 240) == 224) {
                                kVar = new k(null);
                                this.f12159g = true;
                                jVar2 = kVar;
                                this.f12160h = iVar.getPosition();
                            }
                            if (jVar2 != null) {
                                jVar2.f(this.f12162j, new d0.d(i16, 256));
                                aVar = new a(jVar2, this.f12154a);
                                sparseArray.put(i16, aVar);
                            }
                        }
                        this.f12158f = true;
                        jVar2 = kVar;
                        this.f12160h = iVar.getPosition();
                        if (jVar2 != null) {
                            jVar2.f(this.f12162j, new d0.d(i16, 256));
                            aVar = new a(jVar2, this.f12154a);
                            sparseArray.put(i16, aVar);
                        }
                    }
                    if (iVar.getPosition() > ((this.f12158f && this.f12159g) ? this.f12160h + 8192 : 1048576L)) {
                        this.f12157e = true;
                        this.f12162j.m();
                    }
                }
                iVar.a(0, 2, qVar2.f13436a);
                qVar2.B(0);
                int iW2 = qVar2.w() + 6;
                if (aVar == null) {
                    iVar.j(iW2);
                } else {
                    qVar2.y(iW2);
                    iVar.readFully(qVar2.f13436a, 0, iW2);
                    qVar2.B(6);
                    i9.b bVar2 = aVar.f12166c;
                    qVar2.b(0, 3, bVar2.f12455b);
                    bVar2.k(0);
                    bVar2.m(8);
                    aVar.d = bVar2.f();
                    aVar.f12167e = bVar2.f();
                    bVar2.m(6);
                    qVar2.b(0, bVar2.g(8), bVar2.f12455b);
                    bVar2.k(0);
                    aVar.f12169g = 0L;
                    if (aVar.d) {
                        bVar2.m(4);
                        long jG = ((long) bVar2.g(3)) << 30;
                        bVar2.m(1);
                        long jG2 = jG | ((long) (bVar2.g(15) << 15));
                        bVar2.m(1);
                        long jG3 = jG2 | ((long) bVar2.g(15));
                        bVar2.m(1);
                        boolean z12 = aVar.f12168f;
                        ka.w wVar3 = aVar.f12165b;
                        if (!z12 && aVar.f12167e) {
                            bVar2.m(4);
                            long jG4 = ((long) bVar2.g(3)) << 30;
                            bVar2.m(1);
                            long jG5 = jG4 | ((long) (bVar2.g(15) << 15));
                            bVar2.m(1);
                            long jG6 = jG5 | ((long) bVar2.g(15));
                            bVar2.m(1);
                            wVar3.b(jG6);
                            aVar.f12168f = true;
                        }
                        aVar.f12169g = wVar3.b(jG3);
                    }
                    long j15 = aVar.f12169g;
                    j jVar3 = aVar.f12164a;
                    jVar3.e(4, j15);
                    jVar3.c(qVar2);
                    jVar3.d();
                    qVar2.A(qVar2.f13436a.length);
                }
                return 0;
            }
            iVar.a(0, 2, qVar2.f13436a);
            qVar2.B(0);
            iW = qVar2.w() + 6;
        }
        iVar.j(iW);
        return 0;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        y8.e eVar = (y8.e) iVar;
        eVar.e(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        eVar.k(bArr[13] & 7, false);
        eVar.e(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        ka.w wVar = this.f12154a;
        boolean z10 = wVar.d() == -9223372036854775807L;
        if (!z10) {
            long jC = wVar.c();
            z10 = (jC == -9223372036854775807L || jC == 0 || jC == j11) ? false : true;
        }
        if (z10) {
            wVar.e(j11);
        }
        u uVar = this.f12161i;
        if (uVar != null) {
            uVar.c(j11);
        }
        int i10 = 0;
        while (true) {
            SparseArray<a> sparseArray = this.f12155b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            a aVarValueAt = sparseArray.valueAt(i10);
            aVarValueAt.f12168f = false;
            aVarValueAt.f12164a.a();
            i10++;
        }
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        this.f12162j = jVar;
    }

    @Override // y8.h
    public final void release() {
    }
}
