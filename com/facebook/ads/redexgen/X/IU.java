package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public enum IU {
    A03,
    A02;

    public static byte[] A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Field.FILLIN, Field.AUTONUM, 34, 36, Field.GOTOBUTTON, Field.MACROBUTTON, Field.DDEAUTO, Field.GOTOBUTTON, Field.BARCODE, Field.FILLIN, Field.IMPORT, 48, Field.SYMBOL};
    }

    static {
        A01();
    }
}
