package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8X {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-2, -15, -17, -5, -2, -16, -21, -16, -19, 0, -19, -18, -19, -1, -15};
    }

    public static C8Z A00(C1058Xb c1058Xb) {
        try {
            return new X2(c1058Xb);
        } catch (IOException e4) {
            c1058Xb.A07().A9C(A02(0, 15, 89), C04347s.A2J, new C04357t(e4));
            return new X5();
        }
    }

    public static C0568Dp A01(C1058Xb c1058Xb) {
        return new C0568Dp(c1058Xb);
    }
}
