package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public enum KA {
    A04(0),
    A0C(1),
    A07(2),
    A0A(3),
    A08(4),
    A0B(5),
    A03(6),
    A09(7),
    A05(8),
    A06(9);

    public static byte[] A01;
    public int A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.DOCPROPERTY, Field.ADDRESSBLOCK, 64, Field.INCLUDETEXT, Field.TOA, Field.AUTOTEXT, Field.ADDIN, Field.FORMDROPDOWN, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.FORMTEXT, Field.AUTOTEXTLIST, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.DOCPROPERTY, Field.INCLUDEPICTURE, Field.AUTOTEXT, Field.SECTIONPAGES, Field.DOCPROPERTY, 86, Field.BIDIOUTLINE, Field.DOCPROPERTY, Field.FORMDROPDOWN, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.SHAPE, Field.GREETINGLINE, Field.ASK, 36, Field.GLOSSARY, 36, Field.MACROBUTTON, Field.DATA, 34, Field.USERADDRESS, 36, Field.MACROBUTTON, Field.MACROBUTTON, Field.DDEAUTO, Field.MACROBUTTON, 102, 107, 127, 100, 105, 98, 111, 120, 117, 108, 101, 127, 100, 110, 117, 107, 122, 99, 24, Field.NUMWORDS, Field.PAGEREF, Field.DATA, 60, Field.FILLIN, 42, 33, 44, 59, Field.AUTONUM, Field.GLOSSARY, Field.ASK, 60, Field.FILLIN, Field.DDE, Field.AUTONUM, 59, 44, Field.GLOSSARY, Field.PAGEREF, 44, 42, 61, 32, Field.ASK, Field.FILLIN, 59, 58, 42, Field.AUTONUMOUT, Field.AUTONUM, 33, 60, Field.QUOTE, 60, 33, 44, 42, Field.ASK, 48, Field.FILLIN, Field.QUOTE, 60, Field.AUTONUM, 48, Field.INCLUDEPICTURE, Field.SECTIONPAGES, 82, Field.SECTION, 76, Field.HYPERLINK, Field.INCLUDEPICTURE, 78, Field.FILESIZE, Field.NOTEREF, Field.SHAPE, 82, Field.MERGESEQ, Field.SECTIONPAGES, Field.HYPERLINK, Field.INCLUDEPICTURE, Field.TOA, 82, 76, Field.ADDRESSBLOCK, Field.INCLUDETEXT, Field.BARCODE, 60, 32, 33, Field.EQ, 34, Field.GLOSSARY, 59, 32, Field.DDE, Field.ASK, 43, 60, Field.EQ, Field.DATA, 33, 59, 32, 42, Field.EQ, 60, 43, Field.DATA, 34, 43, Field.DDE, 58, Field.FILLIN, 33, 32, Field.HTMLCONTROL, Field.LISTNUM, 74, Field.FORMCHECKBOX, 64, Field.HTMLCONTROL, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.HTMLCONTROL, 82, 74, Field.SECTION, Field.ADVANCE, Field.FORMTEXT, Field.GREETINGLINE, Field.FORMTEXT, 102, 125, 100, 100, 119, 105, 107, 124, 97, 126, 97, 124, 97, 109, 123, 119, 122, 109, 110, 100, 109, 107, 124, 97, 103, 102, Field.NOTEREF, Field.FORMDROPDOWN, 74, 74, Field.AUTOTEXTLIST, Field.FILESIZE, Field.TOA, Field.NOTEREF, 82, Field.INCLUDEPICTURE, Field.GREETINGLINE, 82};
    }

    static {
        A01();
    }

    KA(int i10) {
        this.A00 = i10;
    }
}
