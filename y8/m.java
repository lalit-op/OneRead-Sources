package y8;

import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f18999a;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x00bb, please report this as an issue */
    public static boolean a(ka.q qVar, p pVar, int i10, a aVar) {
        boolean z10;
        boolean z11;
        long jS = qVar.s();
        long j10 = jS >>> 16;
        if (j10 != i10) {
            return false;
        }
        boolean z12 = (j10 & 1) == 1;
        int i11 = (int) ((jS >> 12) & 15);
        int i12 = (int) ((jS >> 8) & 15);
        int i13 = (int) (15 & (jS >> 4));
        int i14 = (int) ((jS >> 1) & 7);
        boolean z13 = (jS & 1) == 1;
        if (!(i13 > 7 ? !(i13 > 10 || pVar.f19007g != 2) : i13 == pVar.f19007g - 1)) {
            return false;
        }
        if (!(i14 == 0 || i14 == pVar.f19009i) || z13) {
            return false;
        }
        try {
            long jX = qVar.x();
            if (!z12) {
                jX *= (long) pVar.f19003b;
            }
            aVar.f18999a = jX;
            z10 = true;
        } catch (NumberFormatException unused) {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        int iB = b(i11, qVar);
        if (!(iB != -1 && iB <= pVar.f19003b)) {
            return false;
        }
        int i15 = pVar.f19005e;
        if (i12 != 0) {
            if (i12 <= 11) {
                if (i12 == pVar.f19006f) {
                }
            } else if (i12 != 12) {
                if (i12 <= 14) {
                    int iW = qVar.w();
                    if (i12 == 14) {
                        iW *= 10;
                    }
                    z11 = iW == i15;
                }
            } else if (qVar.r() * 1000 == i15) {
            }
        }
        if (!z11) {
            return false;
        }
        int iR = qVar.r();
        int i16 = qVar.f13437b;
        byte[] bArr = qVar.f13436a;
        int i17 = i16 - 1;
        int i18 = z.f13456a;
        int i19 = 0;
        for (int i20 = qVar.f13437b; i20 < i17; i20++) {
            i19 = z.f13467m[i19 ^ (bArr[i20] & 255)];
        }
        return iR == i19;
    }

    public static int b(int i10, ka.q qVar) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return qVar.r() + 1;
            case 7:
                return qVar.w() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
