package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC04458d {
    A02,
    A04,
    A03;

    public static byte[] A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{58, Field.SYMBOL, Field.DATA, Field.BARCODE, Field.AUTONUMOUT, Field.SYMBOL, 56, Field.QUOTE, Field.DDEAUTO, Field.SYMBOL, Field.BARCODE, Field.MACROBUTTON, Field.DDEAUTO, 56, Field.GLOSSARY, Field.INCLUDEPICTURE, 64, Field.ADDIN, Field.FORMTEXT, 77, Field.LISTNUM, Field.FORMCHECKBOX, 80, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, 64, Field.CONTROL, Field.LISTNUM, Field.ADDIN, 74, 74, Field.LISTNUM, 86, Field.NOTEREF, Field.INCLUDETEXT, Field.TOA, Field.TOA, 77, 76, Field.BIDIOUTLINE, Field.ADDIN, Field.FORMTEXT, 64, 76, Field.ADDIN, Field.FORMCHECKBOX, 80, Field.BIDIOUTLINE, Field.CONTROL, 76, Field.BIDIOUTLINE, Field.FILESIZE, Field.FORMTEXT, Field.CONTROL, 64, Field.MERGESEQ};
    }

    static {
        A01();
    }
}
