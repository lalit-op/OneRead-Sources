package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public enum PF {
    A06(101),
    A09(102),
    A0A(103),
    A07(104),
    A08(105),
    A05(106),
    A04(107),
    A03(108);

    public static byte[] A01;
    public final int A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{9, 30, 1, 18, 5, 20, 15, 31, 4, 9, 18, 2, 3, 18, 9, 8, 30, 25, 31, 2, 20, 8, 31, 0, 19, 4, 21, 14, 30, 5, 8, 19, 31, 7, 5, Field.NUMCHARS, Field.ASK, Field.AUTONUMLGL, 44, 44, Field.MACROBUTTON, Field.QUOTE, Field.GOTOBUTTON, Field.PAGEREF, Field.PAGEREF, Field.DDEAUTO, Field.BARCODE, Field.AUTONUM, 41, 36, Field.PAGEREF, Field.GLOSSARY, Field.BARCODE, Field.AUTONUM, 41, Field.PAGEREF, Field.IMPORT, Field.BARCODE, Field.GLOSSARY, Field.DDEAUTO, Field.BARCODE, 36, Field.PAGEREF, Field.MACROBUTTON, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.GLOSSARY, Field.SYMBOL, Field.AUTOTEXTLIST, Field.GREETINGLINE, Field.INCLUDETEXT, Field.DOCPROPERTY, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.ADDIN, Field.BIDIOUTLINE, Field.AUTOTEXT, Field.FORMTEXT, Field.AUTOTEXTLIST, Field.ADVANCE, Field.DOCPROPERTY, Field.SHAPE, Field.AUTOTEXT, Field.FORMTEXT, Field.AUTOTEXTLIST, Field.DOCPROPERTY, Field.FORMCHECKBOX, Field.AUTOTEXT, Field.ADVANCE, Field.DOCPROPERTY, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.SECTIONPAGES, Field.SHAPE, Field.TOA, 23, Field.NUMCHARS, 14, 6, 15, 16, 29, Field.NUMCHARS, 22, 6, 16, 23, 13, Field.NUMCHARS, 11, 10, 13, 16, 13, 16, 24, 21, 6, 23, 30, 13, 6, Field.NUMWORDS, 12, 13, 13, 22, 23, 80, Field.HTMLCONTROL, Field.TOA, Field.SECTION, Field.NOTEREF, Field.CONTROL, Field.LISTNUM, Field.HTMLCONTROL, Field.ADDIN, Field.SECTION, Field.CONTROL, 80, 74, Field.HTMLCONTROL, 76, 77, 74, Field.CONTROL, 74, Field.CONTROL, Field.SHAPE, 82, Field.SECTION, 74, Field.ADDIN, Field.ADDIN, 82, Field.BIDIOUTLINE, Field.SHAPE, 76, Field.SECTION, Field.ADDRESSBLOCK, 82, Field.ADDIN, 77, Field.HTMLCONTROL, Field.SECTION, Field.ADDRESSBLOCK, 82, Field.CONTROL, Field.ADDRESSBLOCK, Field.DOCPROPERTY, Field.HTMLCONTROL, Field.LISTNUM, 86, Field.SECTION, Field.FORMDROPDOWN, Field.FILESIZE, 86, 64, Field.SECTION, 64, Field.HTMLCONTROL, 82, 77, 64, Field.SECTION, Field.MERGESEQ, Field.HTMLCONTROL, 80, Field.MERGESEQ, Field.MERGESEQ, Field.NOTEREF, Field.FORMTEXT, Field.FILESIZE, 86, Field.HTMLCONTROL, Field.FORMCHECKBOX, Field.NOTEREF, Field.MERGESEQ, Field.CONTROL, Field.SECTION, Field.HTMLCONTROL, Field.FORMCHECKBOX, Field.NOTEREF, 77, Field.FORMCHECKBOX, Field.AUTOTEXT, Field.SECTION, 64, Field.DATA, 48, Field.GOTOBUTTON, 43, 36, 43, Field.IMPORT, Field.DDEAUTO, 60, Field.GOTOBUTTON, Field.AUTONUMLGL};
    }

    static {
        A01();
    }

    PF(int i10) {
        this.A00 = i10;
    }

    public final int A02() {
        return this.A00;
    }
}
