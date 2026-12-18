package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AD extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Field.QUOTE, Field.MERGESEQ, 121, Field.GLOSSARY, Field.QUOTE, Field.INCLUDETEXT, 7, 12, 5, 10, 10, 1, 8, 23, Field.INCLUDETEXT, 13, 10, Field.INCLUDETEXT, 1, 10, 7, 11, 0, 13, 10, 3, Field.INCLUDETEXT, 18, 41, Field.GLOSSARY, Field.ASK, 41, Field.QUOTE, 43, 34, Field.QUOTE, 103, 33, Field.DATA, Field.AUTONUMLGL, 42, Field.ASK, Field.MACROBUTTON, 125, 103};
    }

    public AD(int i10, int i11, int i12) {
        super(A00(27, 18, 32) + i10 + A00(0, 5, 100) + i11 + A00(5, 22, 3) + i12);
    }
}
