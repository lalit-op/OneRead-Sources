package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class S2 extends K1 {
    public static byte[] A02;
    public final /* synthetic */ OE A00;
    public final /* synthetic */ C04176y A01;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 46);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Field.ADDRESSBLOCK, 106, 121, 121, 122, 109, 118, 113, 120, Field.BARCODE, 118, 113, 123, 122, 121, 118, 113, 118, 107, 122, 115, 102};
    }

    public S2(OE oe2, C04176y c04176y) {
        this.A00 = oe2;
        this.A01 = c04176y;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A00.A0D.getState() == Q7.A02 && this.A00.A0D.getCurrentPositionInMillis() == A00()) {
            this.A00.A0I(A00(0, 22, 49));
        }
    }
}
