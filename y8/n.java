package y8;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static p.a a(ka.q qVar) {
        qVar.C(1);
        int iT = qVar.t();
        long j10 = ((long) qVar.f13437b) + ((long) iT);
        int i10 = iT / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jK = qVar.k();
            if (jK == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jK;
            jArrCopyOf2[i11] = qVar.k();
            qVar.C(2);
        }
        qVar.C((int) (j10 - ((long) qVar.f13437b)));
        return new p.a(jArrCopyOf, jArrCopyOf2);
    }
}
