package h9;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements y8.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f11881a = new d(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.q f11882b = new ka.q(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11883c;

    @Override // y8.h
    public final int b(y8.i iVar, y8.t tVar) {
        ka.q qVar = this.f11882b;
        int i10 = iVar.read(qVar.f13436a, 0, 16384);
        if (i10 == -1) {
            return -1;
        }
        qVar.B(0);
        qVar.A(i10);
        boolean z10 = this.f11883c;
        d dVar = this.f11881a;
        if (!z10) {
            dVar.e(4, 0L);
            this.f11883c = true;
        }
        dVar.c(qVar);
        return 0;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) throws EOFException, InterruptedIOException {
        y8.e eVar;
        int i10;
        ka.q qVar = new ka.q(10);
        int i11 = 0;
        while (true) {
            eVar = (y8.e) iVar;
            eVar.e(qVar.f13436a, 0, 10, false);
            qVar.B(0);
            if (qVar.t() != 4801587) {
                break;
            }
            qVar.C(3);
            int iQ = qVar.q();
            i11 += iQ + 10;
            eVar.k(iQ, false);
        }
        eVar.f18992f = 0;
        eVar.k(i11, false);
        int i12 = i11;
        while (true) {
            int i13 = 0;
            while (true) {
                int i14 = 7;
                eVar.e(qVar.f13436a, 0, 7, false);
                qVar.B(0);
                int iW = qVar.w();
                if (iW == 44096 || iW == 44097) {
                    i13++;
                    if (i13 >= 4) {
                        return true;
                    }
                    byte[] bArr = qVar.f13436a;
                    if (bArr.length < 7) {
                        i10 = -1;
                    } else {
                        int i15 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                        if (i15 == 65535) {
                            i15 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                        } else {
                            i14 = 4;
                        }
                        if (iW == 44097) {
                            i14 += 2;
                        }
                        i10 = i15 + i14;
                    }
                    if (i10 == -1) {
                        return false;
                    }
                    eVar.k(i10 - 7, false);
                }
            }
            eVar.f18992f = 0;
            i12++;
            if (i12 - i11 >= 8192) {
                return false;
            }
            eVar.k(i12, false);
        }
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.f11883c = false;
        this.f11881a.a();
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        this.f11881a.f(jVar, new d0.d(0, 1));
        jVar.m();
        jVar.u(new y8.u.b(-9223372036854775807L));
    }

    @Override // y8.h
    public final void release() {
    }
}
