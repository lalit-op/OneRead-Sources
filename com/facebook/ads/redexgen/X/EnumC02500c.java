package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC02500c {
    A09(A00(103, 5, 27)),
    A07(A00(90, 5, 74)),
    A03(A00(54, 8, 22)),
    A08(A00(95, 8, 13)),
    A04(A00(62, 10, 107)),
    A06(A00(81, 9, 102)),
    A05(A00(72, 9, 56));

    public static byte[] A01;
    public final String A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{19, 17, 2, 31, 5, 3, 21, Field.NUMCHARS, 23, 0, 31, 12, Field.NUMWORDS, 10, 17, 1, 26, 23, 116, 99, 124, 111, 121, 125, 113, 119, 117, 22, 1, 30, 13, 4, Field.NUMWORDS, 22, 23, 29, 101, 97, 109, 107, 105, 78, 82, Field.SHAPE, Field.FORMCHECKBOX, Field.SHAPE, Field.BIDIOUTLINE, 82, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.INCLUDEPICTURE, 78, Field.AUTOTEXT, Field.FILESIZE, Field.FORMCHECKBOX, Field.FILESIZE, 86, Field.MERGESEQ, Field.ADDIN, Field.CONTROL, Field.SECTION, Field.NOTEREF, 61, 42, Field.AUTONUMLGL, 6, Field.EQ, 32, 59, 43, 48, 61, 110, 121, 102, Field.DOCPROPERTY, 99, 103, 107, 109, 111, 48, Field.FILLIN, 56, 11, 34, 61, 48, Field.EQ, 59, 17, 21, 25, 31, 29, Field.AUTOTEXT, Field.FORMDROPDOWN, Field.GREETINGLINE, Field.FORMTEXT, Field.GREETINGLINE, Field.ADDRESSBLOCK, Field.FORMDROPDOWN, Field.LISTNUM, Field.SHAPE, 64, 77, 76, Field.FORMTEXT};
    }

    static {
        A01();
    }

    EnumC02500c(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }
}
