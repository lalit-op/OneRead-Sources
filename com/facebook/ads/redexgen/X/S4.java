package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class S4 extends K1 {
    public static byte[] A01;
    public final /* synthetic */ OE A00;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{5, 58, Field.IMPORT, Field.AUTONUM, 60, 115, 61, Field.AUTONUM, Field.PAGEREF, Field.AUTONUM, 33, 115, 32, Field.FILLIN, Field.GOTOBUTTON, 33, Field.FILLIN, Field.AUTONUM, Field.IMPORT, 115, Field.QUOTE, Field.BARCODE, Field.GOTOBUTTON, 42, 58, 61, Field.AUTONUMOUT};
    }

    public S4(OE oe2) {
        this.A00 = oe2;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A04) {
            this.A00.A0I(A00(0, 27, ShapeTypes.RIBBON));
        }
    }
}
