package y8;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.q f19018a = new ka.q(10);

    public final k9.a a(i iVar, n4.m mVar) {
        ka.q qVar = this.f19018a;
        k9.a aVarG = null;
        int i10 = 0;
        while (true) {
            try {
                iVar.a(0, 10, qVar.f13436a);
                qVar.B(0);
                if (qVar.t() != 4801587) {
                    break;
                }
                qVar.C(3);
                int iQ = qVar.q();
                int i11 = iQ + 10;
                if (aVarG == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(qVar.f13436a, 0, bArr, 0, 10);
                    iVar.a(10, iQ, bArr);
                    aVarG = new p9.g(mVar).G(i11, bArr);
                } else {
                    iVar.g(iQ);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        iVar.i();
        iVar.g(i10);
        return aVarG;
    }
}
