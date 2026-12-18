package h9;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements y8.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f11856a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.q f11857b = new ka.q(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11858c;

    @Override // y8.h
    public final int b(y8.i iVar, y8.t tVar) {
        ka.q qVar = this.f11857b;
        int i10 = iVar.read(qVar.f13436a, 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        qVar.B(0);
        qVar.A(i10);
        boolean z10 = this.f11858c;
        b bVar = this.f11856a;
        if (!z10) {
            bVar.e(4, 0L);
            this.f11858c = true;
        }
        bVar.c(qVar);
        return 0;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) throws EOFException, InterruptedIOException {
        y8.e eVar;
        int iA;
        ka.q qVar = new ka.q(10);
        int i10 = 0;
        while (true) {
            eVar = (y8.e) iVar;
            eVar.e(qVar.f13436a, 0, 10, false);
            qVar.B(0);
            if (qVar.t() != 4801587) {
                break;
            }
            qVar.C(3);
            int iQ = qVar.q();
            i10 += iQ + 10;
            eVar.k(iQ, false);
        }
        eVar.f18992f = 0;
        eVar.k(i10, false);
        int i11 = i10;
        while (true) {
            int i12 = 0;
            while (true) {
                eVar.e(qVar.f13436a, 0, 6, false);
                qVar.B(0);
                if (qVar.w() != 2935) {
                    break;
                }
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                byte[] bArr = qVar.f13436a;
                if (bArr.length < 6) {
                    iA = -1;
                } else {
                    if (((bArr[5] & 248) >> 3) > 10) {
                        iA = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                    } else {
                        byte b10 = bArr[4];
                        iA = v8.b.a((b10 & 192) >> 6, b10 & Field.BARCODE);
                    }
                }
                if (iA == -1) {
                    return false;
                }
                eVar.k(iA - 6, false);
            }
            eVar.f18992f = 0;
            i11++;
            if (i11 - i10 >= 8192) {
                return false;
            }
            eVar.k(i11, false);
        }
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.f11858c = false;
        this.f11856a.a();
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        this.f11856a.f(jVar, new d0.d(0, 1));
        jVar.m();
        jVar.u(new y8.u.b(-9223372036854775807L));
    }

    @Override // y8.h
    public final void release() {
    }
}
