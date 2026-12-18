package com.facebook.ads.redexgen.X;

import android.content.Context;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IJ {
    public static byte[] A00;
    public static String[] A01 = {"z7fl6yLDnX", "I6ms8PC1R", "9l2yniCsNs", "ncU3wODxdj", "6", "W2f8yLUdf", "uAQeVH6Pts8Oja8tshXK2PPYPpxDyirV", "v"};

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 46);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Field.INCLUDETEXT, Field.SECTION, Field.MERGESEQ, 82, 122, Field.FORMTEXT, 74, Field.MERGESEQ, Field.INCLUDEPICTURE, 76, Field.SECTIONPAGES, 122, 86, 64, Field.MERGESEQ, Field.SECTION, 122, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, Field.TOA, 74, Field.SECTIONPAGES, 76, Field.MERGESEQ, 122, Field.INCLUDETEXT, 86, 76, Field.SECTION, Field.MERGESEQ, 78, Field.INCLUDETEXT, Field.ADDRESSBLOCK, 117, Field.INCLUDEPICTURE, 78, 76, Field.MERGESEQ, 117, Field.HYPERLINK, Field.AUTOTEXT, 76, Field.HYPERLINK, Field.AUTOTEXT, Field.AUTOTEXTLIST, Field.SECTIONPAGES, 117, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, Field.AUTOTEXT, 117, Field.FORMCHECKBOX, Field.AUTOTEXTLIST, 64, Field.FILESIZE, Field.AUTOTEXT, 86, 126, 82, Field.TOA, 78, Field.ADVANCE, 77, Field.FILESIZE, 126, 82, Field.INCLUDETEXT, Field.AUTOTEXT, Field.FILESIZE, 126, 64, Field.ADDIN, Field.ADDIN, 126, Field.NOTEREF, Field.AUTOTEXT, Field.FORMCHECKBOX, 78, 126, Field.NOTEREF, Field.AUTOTEXT, 126, Field.ADVANCE, 82, Field.INCLUDETEXT, Field.FORMDROPDOWN, 126, 64, Field.FORMTEXT, Field.INCLUDETEXT, Field.AUTOTEXT, Field.DOCPROPERTY, 19, 22, Field.NUMCHARS, 5, Field.DDE, 7, 1, 23, Field.DDE, 20, 16, Field.FORMTEXT, 19, Field.DDE, Field.NUMWORDS, 22, 78, Field.MERGESEQ, Field.SECTION, Field.HYPERLINK, 112, Field.LISTNUM, Field.BIDIOUTLINE, 74, 112, Field.TOA, 77, Field.NUMWORDS, 78, 112, Field.FORMTEXT, Field.MERGESEQ, 112, Field.TOA, Field.FORMTEXT, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, Field.HTMLCONTROL, 74, Field.AUTOTEXT, Field.FILESIZE, Field.BIDIOUTLINE, 116, Field.GREETINGLINE, Field.HYPERLINK, 78, Field.AUTOTEXTLIST, 116, 74, 76, 78, Field.FILESIZE, Field.SHAPE, 116, Field.AUTOTEXTLIST, 78, 77, Field.AUTOTEXTLIST, 78, Field.HYPERLINK, Field.INCLUDEPICTURE, 116, Field.SHAPE, Field.SECTIONPAGES, Field.FORMTEXT, 78, 116, Field.FORMTEXT, Field.HYPERLINK};
        String[] strArr = A01;
        if (strArr[3].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "p5GsoscRd";
        strArr2[5] = "RXaFE6KJ1";
    }

    static {
        A03();
    }

    public static long A00(Context context) {
        return IK.A0P(context).A2J(A02(29, 25, 4), -1L);
    }

    public static long A01(Context context) {
        return IK.A0P(context).A2J(A02(ShapeTypes.PLUS, 31, 5), -1L);
    }

    public static boolean A04(Context context) {
        return IK.A0P(context).A2N(A02(54, 39, 15), true);
    }

    public static boolean A05(Context context) {
        return IK.A0P(context).A2N(A02(0, 29, 11), false);
    }

    public static boolean A06(Context context) {
        return IK.A0P(context).A2N(A02(93, 16, 92), false);
    }

    public static boolean A07(Context context) {
        return IK.A0P(context).A2N(A02(109, 22, 1), false);
    }
}
