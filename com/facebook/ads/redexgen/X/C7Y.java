package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum C7Y {
    A09(9000, A00(0, 30, ShapeTypes.ACCENT_BORDER_CALLOUT_3)),
    A07(3001, A00(160, 29, 56)),
    A06(PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED, A00(ShapeTypes.ELLIPSE_RIBBON_2, 35, 6)),
    A08(PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED, A00(189, 33, 36)),
    A05(PlaybackException.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED, A00(90, 35, 71));

    public static byte[] A02;
    public static String[] A03 = {"dUypCp5ZH75", "x5Qm8f9lc", "sq2W39eKqgwqqOWlIAV", "igK", "bv2fGbu4PZe4QDTt94R09bPmX6", "Gs0WF5WWQbMJ1GPXWCa", "E1e7Uw5ci0LxHvCHKGZ7MMTImO0krz0e", "59L0PM8TZSDfga3AwgwmMzwLrxdyp45T"};
    public final int A00;
    public final String A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[4].length() != 26) {
                throw new RuntimeException();
            }
            A03[5] = "61vyGPsquycEeLbb0w4";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            byte b10 = bArrCopyOfRange[i13];
            if (A03[6].charAt(17) != '3') {
                A03[3] = "XBx";
                bArrCopyOfRange[i13] = (byte) ((b10 ^ i12) ^ 105);
                i13++;
            } else {
                A03[3] = "7Eu";
                bArrCopyOfRange[i13] = (byte) ((b10 ^ i12) ^ 105);
                i13 += 0;
            }
        }
    }

    public static void A01() {
        A02 = new byte[]{Field.BIDIOUTLINE, 115, 61, 104, 115, 118, 115, 114, 106, 115, 61, 120, 111, 111, 114, 111, 61, 117, 124, 110, 61, 114, 126, 126, 104, 111, 111, 120, 121, Field.MACROBUTTON, 116, 113, 100, 113, 114, 113, 99, 117, 111, 116, 117, 124, 117, 100, 117, 56, 61, Field.DATA, 61, Field.USERADDRESS, 61, Field.GLOSSARY, Field.SYMBOL, Field.QUOTE, Field.AUTONUMLGL, Field.GOTOBUTTON, Field.GLOSSARY, Field.SYMBOL, Field.DDEAUTO, Field.DATA, Field.FILLIN, 34, Field.IMPORT, 34, 33, 34, 48, Field.ASK, 60, 48, Field.ASK, Field.GLOSSARY, Field.ASK, 32, Field.IMPORT, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 76, Field.AUTOTEXTLIST, Field.LISTNUM, Field.AUTOTEXTLIST, Field.MERGESEQ, Field.ADDRESSBLOCK, Field.FORMCHECKBOX, 77, Field.NOTEREF, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, 76, Field.ADDRESSBLOCK, 104, Field.AUTOTEXT, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.MERGESEQ, 74, 14, Field.LISTNUM, Field.SECTION, 14, 74, Field.MERGESEQ, Field.SECTIONPAGES, Field.MERGESEQ, Field.LISTNUM, Field.MERGESEQ, 14, Field.BIDIOUTLINE, Field.SECTION, Field.AUTOTEXTLIST, 14, Field.NOTEREF, Field.BIDIOUTLINE, Field.SECTION, Field.INCLUDEPICTURE, 14, 74, Field.AUTOTEXT, Field.LISTNUM, Field.AUTOTEXT, 76, Field.AUTOTEXT, Field.ADDRESSBLOCK, Field.MERGESEQ, 0, 41, 14, 6, 3, 10, 11, Field.AUTOTEXT, Field.NUMWORDS, 0, Field.AUTOTEXT, 6, 1, Field.NUMCHARS, 10, 29, Field.NUMWORDS, Field.AUTOTEXT, 29, 0, 24, Field.AUTOTEXT, 6, 1, Field.NUMWORDS, 0, Field.AUTOTEXT, 11, 14, Field.NUMWORDS, 14, 13, 14, Field.NUMCHARS, 10, Field.SECTION, 23, 48, 56, 61, Field.AUTONUMOUT, Field.AUTONUMLGL, 113, Field.PAGEREF, Field.USERADDRESS, 113, Field.QUOTE, Field.AUTONUMOUT, 48, Field.AUTONUMLGL, 113, Field.IMPORT, Field.QUOTE, Field.USERADDRESS, 60, 113, Field.AUTONUMLGL, 48, Field.PAGEREF, 48, Field.MACROBUTTON, 48, 34, Field.AUTONUMOUT, 127, 11, 44, 36, 33, Field.DATA, 41, 109, Field.SYMBOL, 34, 109, 56, 61, 41, 44, Field.SYMBOL, Field.DATA, 109, Field.BARCODE, 34, 58, 109, 36, Field.QUOTE, 109, 41, 44, Field.SYMBOL, 44, Field.GLOSSARY, 44, Field.USERADDRESS, Field.DATA, 99, 98, 121, 124, 121, 120, 96, 121};
    }

    static {
        A01();
    }

    C7Y(int i10, String str) {
        this.A00 = i10;
        this.A01 = str;
    }

    public final int A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A01;
    }
}
