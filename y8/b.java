package y8;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(long j10, ka.q qVar, w[] wVarArr) {
        int i10;
        int iR;
        while (true) {
            if (qVar.f13438c - qVar.f13437b <= 1) {
                return;
            }
            int i11 = 0;
            while (true) {
                if (qVar.f13438c - qVar.f13437b == 0) {
                    i10 = -1;
                    break;
                }
                int iR2 = qVar.r();
                i11 += iR2;
                if (iR2 != 255) {
                    i10 = i11;
                    break;
                }
            }
            int i12 = 0;
            do {
                if (qVar.f13438c - qVar.f13437b == 0) {
                    i12 = -1;
                    break;
                } else {
                    iR = qVar.r();
                    i12 += iR;
                }
            } while (iR == 255);
            int i13 = qVar.f13437b;
            int i14 = i13 + i12;
            if (i12 == -1 || i12 > qVar.f13438c - i13) {
                Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i14 = qVar.f13438c;
            } else if (i10 == 4 && i12 >= 8) {
                int iR3 = qVar.r();
                int iW = qVar.w();
                int iC = iW == 49 ? qVar.c() : 0;
                int iR4 = qVar.r();
                if (iW == 47) {
                    qVar.C(1);
                }
                boolean z10 = iR3 == 181 && (iW == 49 || iW == 47) && iR4 == 3;
                if (iW == 49) {
                    z10 &= iC == 1195456820;
                }
                if (z10) {
                    b(j10, qVar, wVarArr);
                }
            }
            qVar.B(i14);
        }
    }

    public static void b(long j10, ka.q qVar, w[] wVarArr) {
        int iR = qVar.r();
        if ((iR & 64) != 0) {
            qVar.C(1);
            int i10 = (iR & 31) * 3;
            int i11 = qVar.f13437b;
            for (w wVar : wVarArr) {
                qVar.B(i11);
                wVar.b(i10, qVar);
                if (j10 != -9223372036854775807L) {
                    wVar.c(j10, 1, i10, 0, null);
                }
            }
        }
    }
}
