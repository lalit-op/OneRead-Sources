package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public enum PM {
    A04(A00(ShapeTypes.FLOW_CHART_OR, 33, 28)),
    A05(A00(ShapeTypes.MATH_EQUAL, 36, 56)),
    A06(A00(216, 29, 15)),
    A03(A00(78, 32, 93)),
    A07(A00(110, 37, 32));

    public static byte[] A01;
    public String A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.AUTOTEXT, 64, Field.DOCPROPERTY, Field.NOTEREF, Field.CONTROL, Field.INCLUDETEXT, Field.GREETINGLINE, 64, Field.FILESIZE, Field.GREETINGLINE, Field.SECTIONPAGES, 77, Field.NOTEREF, Field.SECTIONPAGES, 74, Field.DDE, 34, Field.IMPORT, 42, Field.AUTONUMLGL, Field.ASK, 60, 32, 44, Field.DDEAUTO, Field.MACROBUTTON, Field.GLOSSARY, Field.ASK, Field.IMPORT, Field.ASK, 113, 126, 107, 118, 105, 122, 96, 122, 113, 123, 96, 126, 124, 107, 118, 105, 118, 107, 102, 60, Field.MACROBUTTON, Field.ASK, 59, 36, Field.IMPORT, Field.DDE, Field.IMPORT, 32, 32, 61, 32, 121, 118, 99, 126, 97, 114, 104, 126, 122, 103, 101, 114, 100, 100, 126, 120, 121, 121, 117, 119, Field.AUTONUMOUT, 124, 123, 121, 127, 120, 117, 117, 113, Field.AUTONUMOUT, 123, 126, 105, Field.AUTONUMOUT, 116, 123, 110, 115, 108, 127, Field.AUTONUMOUT, 123, 126, Field.FILESIZE, 121, 118, 115, 121, 113, 4, 8, 10, Field.TOA, 1, 6, 4, 2, 5, 8, 8, 12, Field.TOA, 6, 3, 20, Field.TOA, 9, 6, 19, 14, 17, 2, Field.TOA, 6, 3, 56, 14, 10, 23, 21, 2, 20, 20, 14, 8, 9, 56, Field.AUTONUMOUT, Field.AUTONUM, 117, 61, 58, 56, Field.USERADDRESS, Field.SYMBOL, Field.AUTONUMOUT, Field.AUTONUMOUT, 48, 117, 58, Field.BARCODE, Field.DATA, 117, Field.AUTONUMLGL, 58, Field.GLOSSARY, Field.GOTOBUTTON, Field.DDE, Field.USERADDRESS, 117, 56, Field.AUTONUMOUT, Field.AUTONUM, 43, Field.IMPORT, Field.USERADDRESS, Field.GLOSSARY, Field.USERADDRESS, Field.BARCODE, Field.NUMCHARS, 16, 18, Field.ADDIN, 25, 30, Field.NUMCHARS, 26, 29, 16, 16, 20, Field.ADDIN, 30, Field.NUMWORDS, 12, Field.ADDIN, 17, 30, 11, 22, 9, 26, Field.ADDIN, 26, 17, Field.NUMWORDS, 32, 30, Field.NUMCHARS, 11, 22, 9, 22, 11, 6, 43, Field.FILLIN, Field.PAGEREF, 102, Field.DDEAUTO, 41, 43, Field.DDE, 42, Field.FILLIN, Field.FILLIN, Field.QUOTE, 102, 41, 44, 59, 102, Field.ASK, 41, 60, 33, Field.USERADDRESS, Field.DDE, 102, Field.DDE, 58, 58, Field.FILLIN, 58};
    }

    static {
        A01();
    }

    PM(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }
}
