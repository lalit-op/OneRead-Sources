package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Id, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC0680Id {
    A0S(A01(710, 4, 82)),
    A06(A01(431, 15, ShapeTypes.WEDGE_RECT_CALLOUT)),
    A08(A01(457, 5, 6)),
    A0P(A01(680, 14, ShapeTypes.BORDER_CALLOUT_2)),
    A0D(A01(490, 10, 22)),
    A0N(A01(635, 25, ShapeTypes.BORDER_CALLOUT_3)),
    A0O(A01(660, 20, 107)),
    A0F(A01(512, 37, 57)),
    A0E(A01(500, 12, 14)),
    A0Q(A01(694, 5, 109)),
    A0J(A01(576, 16, 59)),
    A0K(A01(592, 9, 70)),
    A0G(A01(549, 11, 57)),
    A0W(A01(764, 5, 48)),
    A0V(A01(744, 11, 79)),
    A04(A01(790, 5, 30)),
    A0M(A01(617, 18, 15)),
    A05(A01(401, 12, 106)),
    A07(A01(446, 11, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT)),
    A0T(A01(729, 15, 32)),
    A0U(A01(714, 15, 4)),
    A0R(A01(699, 11, 73)),
    A09(A01(413, 18, 110)),
    A0X(A01(769, 21, 25)),
    A0C(A01(755, 9, ShapeTypes.BORDER_CALLOUT_2)),
    A0L(A01(601, 16, 96)),
    A0B(A01(467, 23, 54)),
    A0I(A01(570, 6, 97)),
    A0A(A01(462, 5, 24)),
    A0H(A01(560, 10, 33));

    public static byte[] A01;
    public static String[] A02 = {"pTWsWF2qz8Xr2QvNaoeX4WQy7B5K1AFD", "7iAt0ZQxlGPQ5tCLEuhHxDXKOxsROBn5", "RGBijebKMO9pnGzWLafy", "8GKiNnUVprvv3BQA7RRGlTYk7sqsrZd2", "dbszNjxVwRAY2WZF", "mcSvbra1TWloRdhWTFL80td7BovB7Z6D", "FcsNCE2HBJuao8xA2rTiJTUxq38jGWif", "poMRnmB7rAFaE3bMUxI6O2dxmVQ0Moe"};
    public String A00;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{36, 33, 58, Field.IMPORT, 32, Field.AUTONUMLGL, 42, Field.IMPORT, Field.EQ, 44, 43, 34, 108, 105, 114, 126, 104, 97, 104, 110, 121, 100, 98, 99, 43, 59, Field.ASK, Field.USERADDRESS, 58, 44, 59, Field.AUTONUM, 58, 44, 58, 58, 32, Field.ASK, Field.FILLIN, Field.AUTONUMLGL, 58, Field.BARCODE, Field.AUTONUMLGL, 61, 41, Field.EQ, Field.QUOTE, Field.IMPORT, 36, Field.GOTOBUTTON, 26, 21, 22, 10, Field.NUMCHARS, 8, 7, 4, 24, 14, 20, 9, 25, 4, Field.NUMCHARS, 24, 14, 20, 29, 2, 14, Field.NUMCHARS, 100, 101, 98, 117, 103, 41, Field.AUTONUMOUT, Field.QUOTE, 44, 32, 36, Field.DDEAUTO, Field.GOTOBUTTON, Field.USERADDRESS, 41, Field.ASK, Field.GOTOBUTTON, 33, 44, Field.AUTONUMOUT, Field.DATA, Field.BARCODE, Field.GOTOBUTTON, Field.DATA, 59, Field.DATA, Field.QUOTE, Field.SYMBOL, 21, 6, 29, 29, 22, 31, 12, 31, Field.NUMCHARS, 20, 20, 26, 29, 20, 41, Field.DDE, 48, Field.GOTOBUTTON, Field.PAGEREF, Field.MACROBUTTON, Field.MACROBUTTON, 41, Field.GLOSSARY, Field.DDEAUTO, Field.TOA, 78, 86, Field.SECTION, 76, Field.TOA, Field.INCLUDETEXT, Field.SECTION, Field.ADVANCE, Field.TOA, Field.AUTOTEXT, 78, 107, 98, 116, 116, 120, 116, 115, 117, 110, 100, 115, 120, 116, 98, 100, 104, 105, 99, 120, 100, 111, 102, 105, 105, 98, 107, 120, 110, 106, 119, 117, 98, 116, 116, 110, 104, 105, 98, 109, 120, 101, 122, 105, 115, 122, 101, 105, 123, Field.EQ, Field.USERADDRESS, 41, Field.AUTONUM, 56, Field.USERADDRESS, 43, Field.AUTONUM, 48, Field.EQ, 5, 9, 31, 6, 31, 25, 118, 127, 127, 102, 109, 120, 107, 126, 124, 109, 102, 122, 117, 112, 122, 114, 29, 2, 23, Field.NUMCHARS, 13, 30, Field.NUMWORDS, Field.NUMCHARS, 25, 12, 16, 29, 5, 29, 30, 16, 25, 3, 17, 25, 8, 14, 21, 31, 15, Field.SECTION, Field.INCLUDEPICTURE, Field.ADVANCE, Field.FORMCHECKBOX, Field.HYPERLINK, Field.ADVANCE, Field.FORMTEXT, 78, Field.HYPERLINK, Field.BIDIOUTLINE, Field.SECTION, Field.INCLUDEPICTURE, Field.ADVANCE, Field.SECTIONPAGES, Field.SECTIONPAGES, Field.HYPERLINK, Field.GREETINGLINE, Field.SHAPE, 11, 29, Field.NUMWORDS, 23, 22, Field.NUMCHARS, 7, Field.NUMWORDS, 16, 25, 22, 22, 29, 20, 7, 17, 21, 8, 10, 29, 11, 11, 17, 23, 22, Field.DATA, Field.USERADDRESS, 56, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.BARCODE, 36, 56, Field.MACROBUTTON, 58, Field.AUTONUMLGL, Field.AUTONUMLGL, Field.USERADDRESS, Field.IMPORT, 36, Field.DDE, Field.GOTOBUTTON, Field.BARCODE, Field.USERADDRESS, Field.AUTONUMOUT, Field.AUTONUMOUT, Field.GLOSSARY, Field.DATA, 48, 56, Field.ASK, Field.QUOTE, 56, 36, Field.ASK, 43, 43, 34, Field.QUOTE, Field.SHAPE, Field.HYPERLINK, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.TOA, 109, 105, 119, 110, 123, 97, 106, 113, 97, 125, 114, 119, 125, 117, 99, 114, 100, 99, 20, 23, 15, 31, 19, 20, 5, 16, 120, 123, 99, 115, 127, 120, 105, 124, 115, 111, 109, 98, 111, 105, 96, 44, 42, 60, 43, Field.ASK, 43, 60, Field.DDE, 44, 43, Field.IMPORT, 116, 107, 102, 103, 109, 10, Field.NUMCHARS, 9, 30, 21, 2, Field.NUMCHARS, 19, 25, 2, 5, 2, 16, 20, 19, 20, 16, 20, 7, 24, 25, 23, 18, 41, 5, 19, 26, 19, 21, 2, 31, 25, 24, 16, 0, 29, 5, 1, 23, Field.DDE, 4, Field.NUMWORDS, 23, 5, Field.DDE, 17, 30, 29, 1, 23, 22, 11, Field.NUMWORDS, 6, 30, 26, 12, Field.NUMWORDS, Field.AUTONUM, 26, 12, 26, 26, 0, 6, 7, 9, 6, 3, 9, 1, Field.AUTONUMLGL, 13, 31, 11, 24, 14, 121, 118, 117, 105, 127, 96, 97, 102, 113, 99, 78, Field.FORMDROPDOWN, Field.INCLUDETEXT, Field.MERGESEQ, Field.FORMCHECKBOX, Field.INCLUDEPICTURE, Field.TOA, 117, Field.AUTOTEXTLIST, 78, Field.SECTION, 117, Field.FORMTEXT, Field.MERGESEQ, Field.FORMDROPDOWN, Field.AUTOTEXT, Field.HYPERLINK, 117, Field.AUTOTEXT, Field.BIDIOUTLINE, Field.AUTOTEXT, Field.INCLUDETEXT, Field.GREETINGLINE, 99, 103, 122, 120, 111, 121, 121, 99, 101, 100, 123, 124, 100, 115, 126, 123, 118, 115, 102, 123, 125, 124, Field.TOA, 64, 86, 86, 122, 86, Field.ADDIN, Field.CONTROL, 76, Field.FORMTEXT, Field.ADDIN, 122, 86, 64, Field.FORMTEXT, 74, Field.MERGESEQ, Field.SECTION, 122, Field.FORMTEXT, 77, Field.INCLUDETEXT, Field.MERGESEQ, Field.MERGESEQ, 64, Field.TOA, 122, 76, Field.NOTEREF, Field.DOCPROPERTY, Field.CONTROL, 64, 86, 86, 76, 74, Field.MERGESEQ, Field.MERGESEQ, Field.INCLUDETEXT, Field.ADDIN, 76, Field.FORMDROPDOWN, 64, 122, Field.FORMDROPDOWN, 76, 64, 82, Field.FORMDROPDOWN, Field.BIDIOUTLINE, Field.MERGESEQ, Field.ADVANCE, Field.LISTNUM, Field.BIDIOUTLINE, Field.TOA, Field.ADVANCE, 82, Field.FORMDROPDOWN, 18, 30, 8, 17, 8, 14, Field.NOTEREF, Field.SECTION, Field.SECTION, 120, Field.FORMDROPDOWN, Field.FORMTEXT, Field.DOCPROPERTY, 64, Field.SECTIONPAGES, Field.FORMDROPDOWN, 120, Field.INCLUDETEXT, Field.MERGESEQ, 78, Field.INCLUDETEXT, 76, Field.AUTONUMLGL, 42, Field.BARCODE, Field.AUTONUMOUT, 5, Field.AUTONUM, Field.MACROBUTTON, Field.AUTONUMOUT, Field.EQ, 12, 16, 29, 5, 29, 30, 16, 25, Field.QUOTE, 17, 25, 8, 14, 21, 31, 15, 99, 97, 118, 101, 122, 118, 100, 76, 122, 126, 99, 97, 118, 96, 96, 122, 124, 125, 30, 8, 14, 2, 3, 9, Field.GOTOBUTTON, 14, 5, 12, 3, 3, 8, 1, Field.GOTOBUTTON, 4, 0, 29, 31, 8, 30, 30, 4, 2, 3, 4, 18, 20, 24, 25, 19, Field.DATA, 20, 31, 22, 25, 25, 18, Field.NUMWORDS, Field.DATA, 1, 30, 19, 18, 24, 31, 4, 3, Field.NUMWORDS, Field.MACROBUTTON, 13, 8, Field.MACROBUTTON, 15, 13, 0, 0, 9, 8, 2, 5, 30, 3, 20, Field.ASK, 34, 60, Field.PAGEREF, 48, 10, Field.AUTONUM, Field.SYMBOL, 60, Field.AUTONUM, Field.USERADDRESS, 58, 43, 61, 58, 108, 111, 119, Field.FORMCHECKBOX, 107, 108, 125, 104, Field.FORMCHECKBOX, 123, 121, 118, 123, 125, 116, Field.NOTEREF, Field.MERGESEQ, Field.FORMDROPDOWN, 99, Field.AUTOTEXT, Field.NOTEREF, Field.AUTOTEXTLIST, 76, 99, Field.HYPERLINK, Field.DOCPROPERTY, Field.ADDRESSBLOCK, 80, Field.FORMDROPDOWN, Field.HTMLCONTROL, Field.ASK, 32, Field.AUTONUM, 33, 12, 33, Field.AUTONUM, Field.FILLIN, Field.ASK, 33, 61, 25, 20, Field.MACROBUTTON, 10, 25, 2, 2, 9, 0, Field.LISTNUM, Field.FILESIZE, Field.NOTEREF, Field.TOA, Field.INCLUDEPICTURE, 114, 100, 113, 102, 109, Field.LISTNUM, 100, 107, 97, Field.LISTNUM, 125, Field.LISTNUM, 104, 108, 107, 108, 104, 108, 127, 96, 97, 122, Field.ADDRESSBLOCK, 109, 119, 118};
    }

    static {
        A02();
    }

    EnumC0680Id(String str) {
        this.A00 = str;
    }

    public static EnumC0680Id A00(String str) {
        for (EnumC0680Id enumC0680Id : values()) {
            if (enumC0680Id.A00.equalsIgnoreCase(str)) {
                return enumC0680Id;
            }
        }
        String[] strArr = A02;
        if (strArr[3].charAt(21) != strArr[6].charAt(21)) {
            throw new RuntimeException();
        }
        A02[7] = "xhmlKR2vVr43obLaG";
        return null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }
}
