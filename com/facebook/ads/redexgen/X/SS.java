package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SS extends K1 {
    public static byte[] A02;
    public final /* synthetic */ C0805Nd A00;
    public final /* synthetic */ C04176y A01;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-96, -45, -60, -60, -61, -48, -57, -52, -59, 126, -57, -52, -62, -61, -60, -57, -52, -57, -46, -61, -54, -41};
    }

    public SS(C0805Nd c0805Nd, C04176y c04176y) {
        this.A00 = c0805Nd;
        this.A01 = c04176y;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A00.A0P.getState() == Q7.A02 && this.A00.A0P.getCurrentPositionInMillis() == A00()) {
            this.A00.A0M.ACz(A00(0, 22, 75));
        }
    }
}
