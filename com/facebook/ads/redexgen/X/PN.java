package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public enum PN {
    A06(A00(425, 41, 50)),
    A07(A00(466, 56, 61)),
    A08(A00(522, 44, 29)),
    A09(A00(566, 37, 13)),
    A04(A00(302, 40, 62)),
    A0A(A00(342, 45, 88)),
    A05(A00(387, 38, 60)),
    A0C(A00(655, 53, ShapeTypes.CLOUD)),
    A0B(A00(603, 52, 10)),
    A03(A00(252, 50, 8));

    public static byte[] A01;
    public String A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 119);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{44, -4, -17, 1, -21, -4, -18, -17, -18, 9, 0, -13, -18, -17, -7, 9, -21, -19, -2, -13, 0, -13, -2, 3, 9, -18, -17, -3, -2, -4, -7, 3, -17, -18, 25, 12, 30, 8, 25, 11, 12, 11, Field.ASK, 29, 16, 11, 12, 22, Field.ASK, 8, 11, Field.ASK, 10, 19, 16, 10, 18, 10, -3, 15, -7, 10, -4, -3, -4, 23, 14, 1, -4, -3, 7, 23, -5, 4, 7, 11, -3, -4, 44, 31, Field.EQ, Field.NUMWORDS, 44, 30, 31, 30, Field.SYMBOL, 48, Field.QUOTE, 30, 31, 41, Field.SYMBOL, 29, 41, Field.FILLIN, 42, Field.ASK, 31, Field.DDEAUTO, 31, Field.FILLIN, 26, 44, 22, Field.FILLIN, 25, 26, 25, Field.AUTONUMOUT, 43, 30, 25, 26, 36, Field.AUTONUMOUT, 24, 36, 34, Field.PAGEREF, 33, 26, 41, 26, Field.AUTONUMOUT, 44, 30, 41, 29, 36, 42, 41, Field.AUTONUMOUT, Field.FILLIN, 26, 44, 22, Field.FILLIN, 25, Field.NUMCHARS, 15, 33, 11, Field.NUMCHARS, 14, 15, 14, 41, 32, 19, 14, 15, 25, 41, 15, 24, 14, 41, 11, 13, 30, 19, 32, 19, 30, Field.QUOTE, 4, -9, 9, -13, 4, -10, -9, -10, 17, 8, -5, -10, -9, 1, 17, -9, 4, 4, 1, 4, 60, Field.GLOSSARY, Field.SECTION, 43, 60, Field.DDEAUTO, Field.GLOSSARY, Field.DDEAUTO, Field.TOA, 64, Field.MACROBUTTON, Field.DDEAUTO, Field.GLOSSARY, Field.SYMBOL, Field.TOA, Field.MACROBUTTON, Field.IMPORT, 58, 60, Field.GLOSSARY, 61, 61, Field.MACROBUTTON, Field.SYMBOL, 56, Field.DDE, 32, Field.GOTOBUTTON, Field.NUMCHARS, Field.DDE, 31, 58, Field.DDEAUTO, 32, Field.DDE, Field.EQ, 32, Field.DDE, 58, 33, Field.NUMCHARS, 36, Field.FILLIN, 32, 31, 33, 20, Field.ASK, 16, 33, 19, Field.DDEAUTO, 34, 20, 33, Field.PAGEREF, 20, 33, Field.DDEAUTO, 34, 36, 18, 18, 20, 34, 34, -30, -18, -20, -83, -27, -32, -30, -28, -31, -18, -18, -22, -83, -32, -29, -14, -83, -15, -28, -10, -32, -15, -29, -28, -29, -34, -11, -24, -29, -28, -18, -83, -32, -30, -13, -24, -11, -24, -13, -8, -34, -29, -28, -14, -13, -15, -18, -8, -28, -29, 24, 36, 34, -29, Field.NUMWORDS, 22, 24, 26, 23, 36, 36, 32, -29, 22, 25, Field.DATA, -29, Field.FILLIN, 26, 44, 22, Field.FILLIN, 25, 26, 25, 20, 43, 30, 25, 26, 36, -29, 22, 25, 20, 24, 33, 30, 24, 32, Field.GOTOBUTTON, Field.USERADDRESS, 60, -3, Field.AUTONUMLGL, 48, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.EQ, Field.USERADDRESS, Field.USERADDRESS, 58, -3, 48, Field.MACROBUTTON, Field.SECTIONPAGES, -3, Field.SECTION, Field.AUTONUMOUT, Field.FORMTEXT, 48, Field.SECTION, Field.MACROBUTTON, Field.AUTONUMOUT, Field.MACROBUTTON, Field.DDEAUTO, Field.FILESIZE, 56, Field.MACROBUTTON, Field.AUTONUMOUT, Field.USERADDRESS, -3, 48, Field.MACROBUTTON, Field.DDEAUTO, 56, 60, Field.BARCODE, Field.SECTION, Field.AUTONUMOUT, Field.SECTIONPAGES, Field.SECTIONPAGES, 56, Field.USERADDRESS, 61, 22, 34, 32, -31, 25, 20, 22, 24, 21, 34, 34, 30, -31, 20, 23, Field.ASK, -31, Field.PAGEREF, 24, 42, 20, Field.PAGEREF, 23, 24, 23, 18, 41, Field.NUMCHARS, 23, 24, 34, -31, 22, 31, 34, Field.ASK, 24, 23, 12, 24, 22, -41, 15, 10, 12, 14, 11, 24, 24, 20, -41, 10, 13, Field.NUMCHARS, -41, Field.NUMWORDS, 14, 32, 10, Field.NUMWORDS, 13, 14, 13, 8, 31, 18, 13, 14, 24, -41, 12, 24, 22, 25, 21, 14, 29, 14, 13, 23, Field.QUOTE, 33, -30, 26, 21, 23, 25, 22, Field.QUOTE, Field.QUOTE, 31, -30, 21, 24, Field.FILLIN, -30, Field.ASK, 25, 43, 21, Field.ASK, 24, 25, 24, 19, 42, 29, 24, 25, Field.QUOTE, -30, 23, Field.QUOTE, 33, 36, 32, 25, Field.DATA, 25, 24, -30, 43, 29, Field.DATA, Field.NUMCHARS, Field.QUOTE, 41, Field.DATA, -30, Field.ASK, 25, 43, 21, Field.ASK, 24, -9, 3, 1, -62, -6, -11, -9, -7, -10, 3, 3, -1, -62, -11, -8, 7, -62, 6, -7, 11, -11, 6, -8, -7, -8, -13, 10, -3, -8, -7, 3, -62, -7, 2, -8, -13, -11, -9, 8, -3, 10, -3, 8, 13, -25, -13, -15, -78, -22, -27, -25, -23, -26, -13, -13, -17, -78, -27, -24, -9, -78, -10, -23, -5, -27, -10, -24, -23, -24, -29, -6, -19, -24, -23, -13, -78, -23, -10, -10, -13, -10, -28, -16, -18, -81, -25, -30, -28, -26, -29, -16, -16, -20, -81, -30, -27, -12, -81, -13, -26, -8, -30, -13, -27, -26, -27, -32, -9, -22, -27, -26, -16, -81, -12, -26, -13, -9, -26, -13, -32, -13, -26, -8, -30, -13, -27, -32, -25, -30, -22, -19, -26, -27, Field.FORMDROPDOWN, Field.SHAPE, Field.ADDRESSBLOCK, 30, 86, Field.ADDIN, Field.FORMDROPDOWN, Field.DOCPROPERTY, 82, Field.SHAPE, Field.SHAPE, Field.HTMLCONTROL, 30, Field.ADDIN, Field.ADVANCE, 99, 30, 98, Field.DOCPROPERTY, 103, Field.ADDIN, 98, Field.ADVANCE, Field.DOCPROPERTY, Field.ADVANCE, Field.AUTOTEXT, 102, Field.AUTOTEXTLIST, Field.ADVANCE, Field.DOCPROPERTY, Field.SHAPE, 30, 99, Field.DOCPROPERTY, 98, 102, Field.DOCPROPERTY, 98, Field.AUTOTEXT, 98, Field.DOCPROPERTY, 103, Field.ADDIN, 98, Field.ADVANCE, Field.AUTOTEXT, 99, 101, Field.FORMDROPDOWN, Field.FORMDROPDOWN, Field.DOCPROPERTY, 99, 99};
    }

    static {
        A01();
    }

    PN(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }

    public final String A03(String str) {
        return this.A00 + A00(0, 1, ShapeTypes.RIBBON_2) + str;
    }
}
