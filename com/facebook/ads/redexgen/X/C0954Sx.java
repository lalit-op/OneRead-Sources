package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0954Sx implements MC {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Field.GOTOBUTTON, Field.USERADDRESS, 60, 127, Field.IMPORT, 48, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.MACROBUTTON, Field.USERADDRESS, Field.USERADDRESS, 58, 127, 48, Field.AUTONUMLGL, 34, 127, 56, Field.BARCODE, Field.PAGEREF, Field.AUTONUMOUT, Field.QUOTE, 34, Field.PAGEREF, 56, Field.PAGEREF, 56, 48, 61, 127, Field.GOTOBUTTON, 61, 56, Field.GOTOBUTTON, 58, Field.AUTONUMOUT, Field.AUTONUMLGL, 103, 107, 105, 42, 98, 101, 103, 97, 102, 107, 107, 111, 42, 101, 96, 119, 42, 109, 106, 112, 97, 118, 119, 112, 109, 112, 109, 101, 104, 42, 97, 118, 118, 107, 118, Field.AUTONUM, 58, 56, 123, Field.MACROBUTTON, Field.AUTONUMOUT, Field.AUTONUM, 48, Field.IMPORT, 58, 58, Field.USERADDRESS, 123, Field.AUTONUMOUT, Field.EQ, Field.ASK, 123, 60, 59, 33, 48, Field.FILLIN, Field.ASK, 33, 60, 33, 60, Field.AUTONUMOUT, Field.SYMBOL, 123, Field.MACROBUTTON, 60, 59, 60, Field.ASK, 61, 10, Field.AUTONUMOUT, Field.AUTONUM, 33, 60, Field.QUOTE, 60, 33, 44, Field.SECTIONPAGES, 78, 76, 15, Field.FORMCHECKBOX, 64, Field.SECTIONPAGES, Field.INCLUDETEXT, Field.INCLUDEPICTURE, 78, 78, 74, 15, 64, Field.FILESIZE, 82, 15, Field.NOTEREF, Field.AUTOTEXT, Field.DOCPROPERTY, Field.INCLUDETEXT, Field.FORMDROPDOWN, 82, Field.DOCPROPERTY, Field.NOTEREF, Field.DOCPROPERTY, Field.NOTEREF, 64, 77, 15, Field.NOTEREF, 76, Field.ADDIN, Field.FORMDROPDOWN, Field.INCLUDETEXT, 82, 82, Field.NOTEREF, 78, Field.AUTOTEXT, 15, 77, 78, Field.FORMTEXT, Field.FORMTEXT, Field.INCLUDETEXT, Field.FILESIZE, 29, 17, 19, 80, 24, 31, 29, Field.NUMWORDS, Field.NUMCHARS, 17, 17, 21, 80, 31, 26, 13, 80, 23, 16, 10, Field.NUMWORDS, 12, 13, 10, 23, 10, 23, 31, 18, 80, 12, Field.NUMWORDS, 9, 31, 12, 26, 32, 44, Field.DDEAUTO, 109, Field.PAGEREF, 34, 32, Field.ASK, 33, 44, 44, Field.DATA, 109, 34, Field.FILLIN, 48, 109, 42, Field.DDE, Field.IMPORT, Field.ASK, Field.EQ, 48, Field.IMPORT, 42, Field.IMPORT, 42, 34, Field.GLOSSARY, 109, Field.EQ, Field.ASK, Field.AUTONUMOUT, 34, Field.EQ, Field.FILLIN, Field.NUMCHARS, 48, Field.ASK, Field.EQ, Field.AUTONUMLGL, Field.ASK, Field.EQ, Field.NUMCHARS, Field.PAGEREF, 34, 42, Field.GLOSSARY, Field.AUTONUM, Field.EQ, Field.ASK, 10, 6, 4, Field.FORMCHECKBOX, 15, 8, 10, 12, 11, 6, 6, 2, Field.FORMCHECKBOX, 8, 13, 26, Field.FORMCHECKBOX, 0, 7, 29, 12, Field.NUMWORDS, 26, 29, 0, 29, 0, 8, 5, Field.FORMCHECKBOX, Field.NUMWORDS, 12, 30, 8, Field.NUMWORDS, 13, Field.AUTONUM, 26, 12, Field.NUMWORDS, 31, 12, Field.NUMWORDS, Field.AUTONUM, 26, Field.NUMCHARS, 10, 10, 12, 26, 26};
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A5c() {
        return A00(164, 36, 13);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6A() {
        return A00(0, 37, 34);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6b() {
        return A00(72, 45, 38);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6g() {
        return A00(37, 35, ShapeTypes.WEDGE_ELLIPSE_CALLOUT);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6t() {
        return A00(ShapeTypes.WEDGE_RECT_CALLOUT, 47, 82);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A7M() {
        return AdPlacementType.INTERSTITIAL.toString();
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A7d() {
        return A00(200, 51, 48);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A7e() {
        return A00(251, 51, 26);
    }
}
