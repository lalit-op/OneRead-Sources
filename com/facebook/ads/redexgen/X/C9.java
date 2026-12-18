package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ApicFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.InternalFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.TextInformationFrame;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9 {
    public static byte[] A00;
    public static String[] A01 = {"EhkLIrimZn91jsZcFpUmC2em5xW8fygq", "2muUTIaleN4WCFoYMpHC6q6VhoZW7gkI", "J0NNw", "2CzwTP6LTBanpyFCXvhOIX0fZugLI5jl", "0apP5", "lsU8WbdbtAGyoZkM2wLzBQOBiAlwrCYY", "UBoaF0NE0j", "le0Whqwk6XHtUHT8tTexIPFnsukLnkb9"};
    public static final int A02;
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public static final String[] A0V;

    public static String A09(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 122);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        String[] strArr = A01;
        if (strArr[0].charAt(26) == strArr[5].charAt(26)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "xleJdT1MxCtz65Wgf6iqYH4Hd8f9hpAb";
        strArr2[3] = "1GjfW8HnlNldIpfsALSj4nEGGcVe2cv6";
        A00 = new byte[]{-8, -8, -8, -8, -75, 24, -9, 58, 56, Field.FORMCHECKBOX, 60, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, 56, 43, 60, Field.USERADDRESS, -12, 22, Field.NUMCHARS, 23, -16, 18, 24, 19, -49, -7, 16, 41, 41, Field.ASK, Field.NOTEREF, 78, Field.TOA, 5, Field.AUTONUMLGL, Field.LISTNUM, Field.FORMDROPDOWN, 80, 2, 36, 48, Field.AUTONUM, Field.AUTONUMOUT, Field.AUTONUMLGL, 42, 36, -7, 36, 44, 29, 42, Field.ASK, 10, Field.FILLIN, Field.NUMWORDS, Field.QUOTE, 44, Field.CONTROL, Field.SHAPE, 80, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, 76, Field.SHAPE, Field.ADVANCE, 97, 80, -58, -14, -25, -18, -22, -13, -7, -48, -3, -8, -4, -12, 29, 82, 61, 74, 80, Field.INCLUDEPICTURE, 61, 78, 64, Field.SECTION, Field.PAGEREF, Field.INCLUDETEXT, Field.AUTOTEXT, Field.AUTOTEXT, Field.INCLUDETEXT, Field.FORMCHECKBOX, Field.PAGEREF, Field.INCLUDETEXT, 86, 86, 21, 56, Field.AUTONUMOUT, Field.FORMCHECKBOX, -63, -28, -31, -18, -31, -29, 10, 8, -63, -29, 2, 15, 5, -64, -22, -33, -31, -23, -98, -53, -29, -14, -33, -22, 31, Field.TOA, 82, Field.SECTIONPAGES, Field.INCLUDETEXT, Field.AUTOTEXT, Field.USERADDRESS, 80, 80, Field.GLOSSARY, Field.AUTOTEXTLIST, 98, 82, 96, -6, Field.FILLIN, Field.FILLIN, 44, Field.EQ, -40, -6, 25, 43, 43, -7, 41, 32, 43, 7, Field.ASK, Field.FILLIN, -30, 0, 1, 0, 17, 4, 19, 8, 42, Field.EQ, Field.SYMBOL, Field.DDEAUTO, Field.DATA, 30, Field.INCLUDEPICTURE, 60, Field.NOTEREF, 61, 64, 77, -5, Field.DATA, 80, 78, Field.INCLUDETEXT, Field.USERADDRESS, 16, Field.AUTONUMLGL, Field.DDEAUTO, 59, 64, 60, 59, -19, 18, 25, Field.NUMCHARS, 31, 29, -59, -22, -12, -21, -11, -10, -21, -29, -16, -94, -55, -29, -16, -23, -11, -10, -29, -94, -44, -29, -14, 0, Field.PAGEREF, Field.GLOSSARY, Field.ASK, 48, Field.EQ, Field.ASK, 30, 43, -35, 15, 30, Field.DDE, -41, -4, 6, -3, 7, 8, -3, -11, 2, -76, -26, 3, -9, -1, -35, 6, -5, 13, 13, 3, -3, -70, -20, 9, -3, 5, -47, -6, -17, 1, 1, -9, -15, -17, -6, 3, 44, Field.AUTONUMLGL, 34, -21, 20, 29, 10, -43, -16, 23, 29, Field.NUMWORDS, 13, Field.DATA, Field.ADVANCE, 82, 74, Field.TOA, Field.GREETINGLINE, -32, 12, 11, 17, 2, 10, 13, 12, 15, -2, 15, 22, -67, -32, 5, 15, 6, 16, 17, 6, -2, 11, -42, 2, 8, 1, 7, 5, 12, -53, -6, -9, -5, -5, -9, -2, -19, -6, Field.DATA, Field.LISTNUM, Field.ADDIN, Field.AUTOTEXTLIST, -54, -25, -12, -23, -21, -2, Field.NUMWORDS, Field.DATA, 29, 31, -38, 2, Field.NUMWORDS, Field.ASK, Field.ASK, 24, Field.AUTONUMLGL, Field.FORMTEXT, Field.BARCODE, Field.MERGESEQ, Field.AUTONUMLGL, 74, Field.SYMBOL, Field.ASK, Field.FORMCHECKBOX, Field.INCLUDEPICTURE, 86, 74, 2, Field.GLOSSARY, Field.FORMCHECKBOX, 86, Field.INCLUDEPICTURE, 78, 8, Field.DDE, Field.IMPORT, Field.FILLIN, Field.MACROBUTTON, 1, Field.GLOSSARY, 34, 30, 42, -52, -6, -3, -11, -88, -82, -88, -54, -23, -5, -5, 21, Field.INCLUDEPICTURE, Field.FORMTEXT, Field.USERADDRESS, -15, 36, 64, 61, 64, 29, 78, Field.USERADDRESS, 77, -28, 0, 18, 24, -65, -21, 8, 18, 19, 4, 13, 8, 13, 6, -59, -20, -27, -29, -12, -14, -17, -18, -23, -29, -40, 7, -5, 1, -4, -10, Field.USERADDRESS, 110, 107, 104, Field.ASK, Field.SECTION, 104, 110, 108, Field.GREETINGLINE, Field.AUTONUM, 102, 99, 96, 30, Field.FILESIZE, 86, Field.ADVANCE, Field.AUTOTEXTLIST, Field.SHAPE, 96, -4, 44, 41, Field.ASK, Field.NUMWORDS, 24, Field.PAGEREF, 26, Field.NUMCHARS, -12, 15, 23, 26, 19, 18, -50, 34, 29, -50, 30, 15, 32, 33, 19, -50, 17, 29, Field.NUMWORDS, Field.NUMWORDS, 19, Field.NUMCHARS, 34, -50, 15, 34, 34, 32, 23, 16, Field.QUOTE, 34, 19, -24, -50, -52, -25, -17, -14, -21, -22, -90, -6, -11, -90, -10, -25, -8, -7, -21, -90, -23, -11, -4, -21, -8, -90, -25, -8, -6, -90, -25, -6, -6, -8, -17, -24, -5, -6, -21, -21, 6, 14, 17, 10, 9, -59, 25, 20, -59, 21, 6, 23, 24, 10, -59, 14, 19, 9, 10, 29, -44, 8, 20, 26, 19, 25, -59, 6, 25, 25, 23, 14, 7, 26, 25, 10, -33, -59, -3, 24, 32, Field.QUOTE, Field.NUMCHARS, Field.NUMWORDS, -41, 43, Field.ASK, -41, Field.FILLIN, 24, 41, 42, Field.NUMCHARS, -41, 42, 43, 24, Field.PAGEREF, Field.NUMWORDS, 24, 41, Field.NUMWORDS, -41, 30, Field.NUMCHARS, Field.PAGEREF, 41, Field.NUMCHARS, -41, 26, Field.ASK, Field.NUMWORDS, Field.NUMCHARS, -41, -14, -6, -3, -10, -11, -79, 5, 0, -79, 1, -14, 3, 4, -10, -79, 5, -10, 9, 5, -79, -14, 5, 5, 3, -6, -13, 6, 5, -10, -53, -79, 11, Field.ASK, Field.DDEAUTO, Field.EQ, 42, 41, -27, Field.SYMBOL, Field.AUTONUMOUT, -27, Field.AUTONUMLGL, Field.ASK, Field.IMPORT, 56, 42, -27, 58, Field.DDEAUTO, Field.MACROBUTTON, Field.SYMBOL, -3, -27, Field.ASK, Field.SYMBOL, Field.SYMBOL, Field.IMPORT, Field.DDEAUTO, Field.FILLIN, 58, Field.SYMBOL, 42, -27, 59, Field.ASK, Field.EQ, 58, 42, Field.PAGEREF, 64, Field.NOTEREF, Field.MERGESEQ, Field.INCLUDETEXT, Field.INCLUDEPICTURE, -1, Field.FORMDROPDOWN, 78, -1, Field.AUTOTEXT, 64, Field.ADDIN, 82, Field.INCLUDETEXT, -1, Field.ADVANCE, Field.NOTEREF, 77, Field.FORMDROPDOWN, 23, -1, 64, Field.FORMDROPDOWN, Field.FORMDROPDOWN, Field.ADDIN, Field.NOTEREF, Field.SECTION, Field.ADVANCE, Field.FORMDROPDOWN, Field.INCLUDETEXT, 25, -1, 42, Field.FILESIZE, Field.CONTROL, Field.HYPERLINK, 4, 42, Field.AUTOTEXTLIST, Field.CONTROL, 77, Field.FORMDROPDOWN, 82, 61, 102, 99, 98, Field.AUTONUMLGL, Field.GREETINGLINE, Field.HTMLCONTROL, Field.LISTNUM, Field.NUMCHARS, Field.SECTION, Field.GREETINGLINE, 82, Field.LISTNUM, -38, 3, 0, -1, 0, 3, 6, -7, 6, Field.GOTOBUTTON, Field.PAGEREF, Field.PAGEREF, Field.MACROBUTTON, Field.AUTONUMOUT, Field.SYMBOL, 44, Field.PAGEREF, Field.AUTONUM, 101, Field.GREETINGLINE, Field.HTMLCONTROL, 25, Field.NOTEREF, Field.FORMTEXT, 60, Field.SECTIONPAGES, Field.SECTION, -13, 13, 25, 17, -25, 1, 14, 7, 19, 20, 1, 6, Field.DDEAUTO, 32, -63, -23, -19, -22, -33, -26, 23, Field.BARCODE, Field.INCLUDETEXT, 56, Field.SYMBOL, Field.MACROBUTTON, 10, Field.GOTOBUTTON, Field.IMPORT, 43, 44, Field.ASK, -29, 21, Field.GOTOBUTTON, Field.ASK, Field.DDEAUTO, Field.AUTONUMLGL, 96, 99, Field.BIDIOUTLINE, Field.DOCPROPERTY, Field.FORMDROPDOWN, 26, Field.MACROBUTTON, Field.INCLUDETEXT, Field.AUTONUM, -14, 36, Field.SECTION, Field.AUTONUMLGL, 61, -18, 7, 24, 10, 9, 21, 24, 11, -24, 5, 1, 22, 25, -64, -19, 5, 20, 1, 12, -51, -18, -11, -78, -51, -12, -11, 31, Field.FORMTEXT, 76, 74, 60, Field.QUOTE, 80, Field.NOTEREF, 74, 80, 77, 44, Field.IMPORT, 56, Field.EQ, Field.DATA, Field.AUTONUM, 36, Field.FILLIN, Field.SYMBOL, 44, Field.AUTONUM, Field.GOTOBUTTON, Field.AUTONUMLGL, 60, -30, -19, -18, -25, -34, -20, -32, -38, -23, -27, -34, -20, -20, Field.PAGEREF, 74, 64, Field.FILESIZE, Field.SECTION, 22, 59, Field.EQ, Field.SECTIONPAGES, 64, Field.SECTION, Field.BARCODE, Field.AUTONUM, Field.DDEAUTO, Field.SYMBOL, -60, -23, -18, -17, -19, -16, -24, -32, -23, -17, -36, -25, 7, 44, Field.EQ, Field.GOTOBUTTON, 48, Field.MACROBUTTON, 43, Field.QUOTE, 44, Field.GOTOBUTTON, 31, 42, -34, 14, Field.DDE, Field.DDEAUTO, Field.NUMCHARS, Field.SECTION, Field.FORMTEXT, Field.FORMCHECKBOX, Field.FILESIZE, Field.NOTEREF, 64, 56, Field.SECTION, Field.FORMCHECKBOX, Field.AUTONUMOUT, Field.BARCODE, -13, Field.PAGEREF, Field.SECTIONPAGES, Field.AUTONUM, Field.USERADDRESS, 48, Field.FORMCHECKBOX, 96, 96, 60, Field.FORMDROPDOWN, 108, 108, 29, 56, 103, 96, Field.ADDRESSBLOCK, 36, 74, Field.TOA, 74, -46, -3, -10, -17, -12, -19, 10, 31, Field.GOTOBUTTON, Field.FILLIN, 44, -22, 13, -53, -28, 7, Field.SYMBOL, Field.ADDIN, 80, Field.DOCPROPERTY, 96, 77, 96, Field.DOCPROPERTY, 98, Field.ADDIN, 5, 29, 42, 29, Field.ASK, 31, Field.DDE, 29, -21, 3, 18, -1, 2, -1, 18, -1, -13, 18, 7, 10, 3, Field.NUMWORDS, 42, 23, 34, -39, 1, 
        -1, -11, -17, -19, -8, 58, 77, 96, Field.DOCPROPERTY, Field.HTMLCONTROL, Field.LISTNUM, 77, Field.HYPERLINK, 12, Field.GOTOBUTTON, Field.HTMLCONTROL, Field.HYPERLINK, Field.CONTROL, -11, 8, Field.NUMWORDS, 16, 29, 12, -57, -24, 20, 12, 25, 16, 10, 8, 21, Field.NUMWORDS, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.BARCODE, 61, Field.SECTIONPAGES, 59, 56, Field.INCLUDEPICTURE, Field.LISTNUM, 108, 21, Field.AUTONUM, Field.BIDIOUTLINE, Field.LISTNUM, -19, 4, 22, -65, -10, 0, 21, 4, -4, 29, 23, 33, 19, -23, 6, -2, 3, -1, 13, Field.DDEAUTO, Field.AUTOTEXT, Field.INCLUDETEXT, Field.ADDIN, 64, Field.SYMBOL, Field.GREETINGLINE, 82, Field.AUTOTEXT, Field.BIDIOUTLINE, Field.BARCODE, Field.GREETINGLINE, Field.HTMLCONTROL, Field.LISTNUM, 80, 41, Field.NOTEREF, Field.FILESIZE, 76, Field.INCLUDETEXT, -7, 41, 78, Field.FORMCHECKBOX, Field.INCLUDETEXT, -10, 21, 22, 48, Field.AUTOTEXT, 80, 13, Field.ASK, Field.AUTOTEXT, 76, Field.MERGESEQ, 42, Field.TOA, 74, 9, 32, Field.AUTOTEXT, Field.NOTEREF, Field.FILESIZE, 23, Field.AUTONUM, Field.SYMBOL, Field.AUTONUMLGL, -25, 14, Field.SYMBOL, Field.AUTONUM, Field.AUTONUM, 61, 44, -35, -4, 4, -14, -1, -83, -49, -18, -7, -7, -18, -15, 6, Field.DATA, 23, 36, 33, 41, -15, 19, 10, 14, 22, 20, -53, -19, -22, -30, -19, -32, -18, -18, -28, -15, -32, -101, -51, -22, -34, -26, -6, 29, Field.QUOTE, 13, 18, 11, 14, 15, 22, 19, 13, -5, 30, 36, 14, 19, 16, 15, 16, 23, 20, 14, -53, -3, 26, 14, 22, Field.INCLUDEPICTURE, 104, 97, Field.GREETINGLINE, -53, -16, -23, -26, -101, -51, -22, -34, -26, 23, -21, 7, Field.AUTONUM, Field.FILESIZE, Field.ADVANCE, 1, 16, Field.PAGEREF, 20, -41, -22, -20, -20, -26, -22, -23, -4, 11, 9, 6, 36, Field.IMPORT, Field.NOTEREF, 59, Field.NOTEREF, Field.MACROBUTTON, Field.USERADDRESS, 44, Field.SECTIONPAGES, Field.FORMDROPDOWN, 78, Field.SECTIONPAGES, Field.FORMCHECKBOX, Field.INCLUDEPICTURE, 61, -6, Field.DDE, Field.TOA, Field.AUTOTEXT, Field.FORMTEXT, -8, 21, 9, 17, -15, 14, 2, 10, -65, -59, -65, -15, 14, 11, 11, 59, Field.TOA, Field.ADVANCE, Field.HTMLCONTROL, Field.TOA, Field.DATA, Field.AUTONUM, Field.SECTIONPAGES, Field.IMPORT, Field.AUTONUM, 48, Field.USERADDRESS, Field.ADDIN, Field.FORMTEXT, Field.AUTOTEXT, Field.SECTIONPAGES, 22, 43, Field.GOTOBUTTON, 58, Field.IMPORT, 56, Field.EQ, Field.DATA, Field.AUTONUM, Field.AUTONUMOUT, 76, Field.SECTIONPAGES, -33, -9, -11, -4, -4, -15, -16, -84, 1, -6, -9, -6, -5, 3, -6, -84, -7, -15, 0, -19, -16, -19, 0, -19, -84, -15, -6, 0, -2, 5, -58, -84, -47, -22, -19, -11, -98, -56, -33, -21, 42, Field.INCLUDEPICTURE, Field.FORMTEXT, 78, -9, 41, Field.FORMTEXT, 58, Field.SECTIONPAGES, Field.USERADDRESS, Field.LISTNUM, Field.AUTOTEXTLIST, 76, Field.SHAPE, 76, 23, Field.MACROBUTTON, Field.SYMBOL, 48, Field.NUMCHARS, 56, Field.USERADDRESS, Field.IMPORT, Field.DDE, -23, 12, Field.AUTONUMLGL, Field.GOTOBUTTON, Field.SYMBOL, -19, 9, 15, 8, -2, 14, 12, -5, -3, 5, Field.IMPORT, Field.FORMDROPDOWN, Field.AUTOTEXTLIST, Field.HYPERLINK, 76, Field.TOA, 86, 82, 4, Field.AUTONUM, Field.FORMDROPDOWN, Field.FORMCHECKBOX, Field.AUTOTEXT, 11, Field.DATA, 25, Field.NUMWORDS, 29, 48, 77, Field.SECTIONPAGES, Field.SECTIONPAGES, 64, Field.FILESIZE, -26, 10, -4, 1, -6, -46, -8, -20, -17, -25, -18, -19, -24, -30, -97, -47, -18, -30, -22, 33, Field.FORMCHECKBOX, 59, Field.USERADDRESS, Field.AUTONUM, 61, 60, Field.FORMCHECKBOX, Field.EQ, Field.CONTROL, 76, 82, Field.FORMTEXT, 78, 77, 78, -39, -58, -47, -57, Field.NOTEREF, Field.AUTONUM, Field.INCLUDETEXT, Field.SECTION, -14, -31, -21, -18, -34, -51, -39, -41, 36, 19, 31, 30, 74, 58, Field.NOTEREF, Field.SYMBOL, Field.ASK, Field.NUMWORDS, Field.ASK, 3, 58, Field.GLOSSARY, 58, 24, 48, 44, 33, 13, Field.USERADDRESS, 58, Field.GLOSSARY, Field.NUMCHARS, 12, 8, 7, 11, -32, -34, -49, -41, 18, 17, 13, -16, Field.NUMCHARS, Field.NUMWORDS, 23, 9, 30, 29, 25, 13, Field.NUMWORDS, 26, 22, 23, 64, Field.BARCODE, 59, 64, -28, -29, -29, -43, -17, -15, -18, -29, -22, -14, Field.MERGESEQ, 77, 74, Field.BARCODE, Field.FORMTEXT, 78, 74, Field.FORMTEXT, Field.TOA, Field.MERGESEQ, Field.IMPORT, Field.INCLUDETEXT, Field.ADDIN, 74, 82, 22, Field.FILLIN, Field.PAGEREF, 42, 48, Field.EQ, Field.DDE, Field.USERADDRESS, 60, Field.SECTION, Field.FORMCHECKBOX, Field.NOTEREF, 6, 34, Field.FORMCHECKBOX, 61, 78, 76, 77, Field.MERGESEQ, Field.SECTIONPAGES, 58, Field.FILESIZE, -3, 14, Field.NUMWORDS, Field.NUMWORDS, 24, Field.NUMWORDS, -45, -25, -15, -32, -14, -25, -97, -52, -28, -13, -32, -21, Field.FORMTEXT, 97, 98, 18, Field.ASK, 34, -6, 24, 7, 15, 18, 11, 24, 77, 107, Field.LISTNUM, 103, Field.BIDIOUTLINE, Field.GREETINGLINE, -27, 3, -6, -13, -14, -3, 5, Field.QUOTE, 26, 33, -34, -7, 32, 33, 0, -2, -9, -1, -25, 0, 4, -9, -11, 1, -7, 0, -5, 12, -9, -10, -78, -11, 1, 8, -9, 4, -78, -13, 4, 6, -78, -8, -2, -13, -7, 5, -52, -78, 44, Field.FILESIZE, Field.SYMBOL, Field.IMPORT, Field.SECTIONPAGES, -17, -49, -32, -30, Field.FORMCHECKBOX, 82, Field.NOTEREF, Field.ADVANCE, Field.GREETINGLINE, 101, Field.MERGESEQ, Field.CONTROL, Field.DOCPROPERTY, -10, 2, 9, 5, 36, Field.EQ, 42, Field.DDE, 36, 33, Field.SYMBOL, Field.QUOTE, Field.DATA, Field.GOTOBUTTON, 42, Field.INCLUDETEXT, Field.SECTIONPAGES, Field.MERGESEQ, 31, Field.ASK, 42, 29, -9, 2, 0, Field.MERGESEQ, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.TOA, Field.FORMCHECKBOX, 17, 76, 82, Field.FORMCHECKBOX, Field.TOA, Field.DDE, Field.EQ, Field.PAGEREF, 43, 41, -13, Field.AUTONUMOUT, Field.GOTOBUTTON, 43, 6, 19, 12, -23, -36, -24, 25, 16, 10, 25, 10, 12, 6, -1, -18, -22, -36, -36, Field.MERGESEQ, Field.FORMCHECKBOX, Field.SYMBOL, Field.INCLUDETEXT, Field.FILESIZE, Field.SECTION, Field.MACROBUTTON, Field.INCLUDETEXT, Field.ASK, 34, 22, 34, -4, -8, -9, -10, Field.INCLUDEPICTURE, Field.BARCODE, Field.INCLUDEPICTURE, Field.USERADDRESS, 105, 98, 101, 100, -2, -7, -7, Field.USERADDRESS, 60, Field.AUTONUMLGL, 104, 102, Field.SHAPE, 98, 98, 100, 97, 86, Field.PAGEREF, 30, 20, 60, Field.IMPORT, Field.SYMBOL};
    }

    static {
        A0A();
        A0A = C0671Hs.A08(A09(1691, 3, 1));
        A0B = C0671Hs.A08(A09(1733, 3, 80));
        A04 = C0671Hs.A08(A09(1638, 3, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
        A0C = C0671Hs.A08(A09(1652, 3, 70));
        A03 = C0671Hs.A08(A09(14, 3, ShapeTypes.BORDER_CALLOUT_2));
        A07 = C0671Hs.A08(A09(1730, 3, 16));
        A02 = C0671Hs.A08(A09(1635, 3, 108));
        A05 = C0671Hs.A08(A09(1641, 3, 110));
        A06 = C0671Hs.A08(A09(1747, 3, 75));
        A09 = C0671Hs.A08(A09(1688, 3, 32));
        A08 = C0671Hs.A08(A09(1659, 3, 99));
        A0F = C0671Hs.A08(A09(1644, 4, 25));
        A0I = C0671Hs.A08(A09(1662, 4, 62));
        A0J = C0671Hs.A08(A09(1666, 3, 22));
        A0G = C0671Hs.A08(A09(1655, 4, 69));
        A0S = C0671Hs.A08(A09(1736, 4, ShapeTypes.RIBBON));
        A0R = C0671Hs.A08(A09(1726, 4, ShapeTypes.RIBBON_2));
        A0E = C0671Hs.A08(A09(1648, 4, 71));
        A0D = C0671Hs.A08(A09(1631, 4, 20));
        A0Q = C0671Hs.A08(A09(1718, 4, 15));
        A0M = C0671Hs.A08(A09(1706, 4, 94));
        A0O = C0671Hs.A08(A09(1710, 4, 88));
        A0N = C0671Hs.A08(A09(1702, 4, 1));
        A0P = C0671Hs.A08(A09(1714, 4, 57));
        A0L = C0671Hs.A08(A09(1698, 4, 30));
        A0H = C0671Hs.A08(A09(1694, 4, 47));
        A0U = C0671Hs.A08(A09(1722, 4, 86));
        A0T = C0671Hs.A08(A09(1740, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        A0K = C0671Hs.A08(A09(0, 4, 81));
        A0V = new String[]{A09(ShapeTypes.FLOW_CHART_DOCUMENT, 5, ShapeTypes.ACCENT_BORDER_CALLOUT_2), A09(246, 12, 32), A09(309, 7, 25), A09(329, 5, 12), A09(363, 5, 74), A09(744, 4, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), A09(791, 6, ShapeTypes.ACCENT_BORDER_CALLOUT_3), A09(825, 7, 11), A09(930, 4, 108), A09(993, 5, 60), A09(1042, 7, ShapeTypes.RIBBON_2), A09(1062, 6, 32), A09(1073, 5, ShapeTypes.BORDER_CALLOUT_2), A09(1093, 3, 44), A09(1203, 3, 75), A09(1206, 3, 106), A09(1213, 6, 11), A09(1244, 4, 44), A09(1518, 6, 72), A09(875, 10, 83), A09(57, 11, ShapeTypes.BORDER_CALLOUT_3), A09(1284, 3, 103), A09(352, 11, 104), A09(1135, 6, 60), A09(1356, 10, 32), A09(437, 11, ShapeTypes.WEDGE_ELLIPSE_CALLOUT), A09(68, 7, 11), A09(1584, 8, 55), A09(1626, 5, 92), A09(934, 9, ShapeTypes.CLOUD_CALLOUT), A09(748, 6, 89), A09(1572, 6, ShapeTypes.VERTICAL_SCROLL), A09(258, 9, 20), A09(885, 12, 1), A09(17, 4, 57), A09(832, 5, 93), A09(754, 4, 50), A09(1346, 10, 79), A09(768, 6, 0), A09(1057, 5, 52), A09(47, 10, 62), A09(96, 4, 105), A09(1342, 4, 74), A09(1190, 4, ShapeTypes.CLOUD), A09(1379, 5, 62), A09(963, 10, ShapeTypes.ACCENT_BORDER_CALLOUT_1), A09(897, 16, 68), A09(913, 17, 89), A09(421, 6, 25), A09(774, 6, 86), A09(344, 8, 90), A09(1524, 17, 95), A09(411, 10, 6), A09(1096, 8, 102), A09(448, 9, 61), A09(368, 5, 67), A09(1366, 13, 106), A09(281, 6, 107), A09(325, 4, 107), A09(758, 7, 38), A09(1559, 6, ShapeTypes.CLOUD_CALLOUT), A09(219, 13, 67), A09(1104, 8, 96), A09(947, 6, 14), A09(1018, 15, 45), A09(ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS, 7, 37), A09(1049, 8, 37), A09(1163, 11, 48), A09(1209, 4, 53), A09(1275, 9, 73), A09(1565, 7, 44), A09(958, 5, 36), A09(1578, 6, 23), A09(30, 9, 107), A09(21, 9, 53), A09(1078, 5, ShapeTypes.WEDGE_RECT_CALLOUT), A09(1219, 5, 29), A09(998, 7, 18), A09(1248, 11, 37), A09(797, 9, 88), A09(714, 4, ShapeTypes.ELLIPSE_RIBBON_2), A09(718, 9, ShapeTypes.WEDGE_RECT_CALLOUT), A09(1005, 13, ShapeTypes.ACCENT_BORDER_CALLOUT_1), A09(1390, 5, 25), A09(703, 11, 106), A09(104, 5, 5), A09(953, 5, 68), A09(1224, 7, 88), A09(ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, 6, 75), A09(128, 9, 99), A09(80, 10, 98), A09(780, 11, 73), A09(1147, 16, 1), A09(1174, 16, 49), A09(1395, 14, 5), A09(1327, 9, 93), A09(109, 8, 39), A09(192, 6, 48), A09(397, 14, 37), A09(39, 8, 71), A09(837, 6, 97), A09(1384, 6, 99), A09(ShapeTypes.CHART_X, 7, 83), A09(1068, 5, 101), A09(ShapeTypes.ACTION_BUTTON_MOVIE, 13, 97), A09(1336, 6, ShapeTypes.BORDER_CALLOUT_3), A09(1409, 8, 84), A09(ShapeTypes.FLOW_CHART_MANUAL_OPERATION, 10, 62), A09(1141, 6, 39), A09(1112, 11, 77), A09(1269, 6, 99), A09(1319, 8, 4), A09(267, 4, 70), A09(1513, 5, 105), A09(1264, 5, 91), A09(727, 8, 26), A09(90, 6, 105), A09(1123, 12, 19), A09(1231, 13, 96), A09(735, 9, 70), A09(393, 4, 95), A09(1194, 9, 1), A09(384, 9, 87), A09(5, 9, 93), A09(427, 10, ShapeTypes.VERTICAL_SCROLL), A09(334, 10, 64), A09(765, 3, 69), A09(373, 11, 14), A09(271, 10, 46), A09(806, 8, 44), A09(1541, 6, 47), A09(870, 5, 98), A09(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 7, 61), A09(1033, 9, 83), A09(1083, 10, 95), A09(100, 4, 89), A09(198, 21, 8), A09(814, 11, 38), A09(ShapeTypes.WEDGE_RECT_CALLOUT, 11, 4), A09(316, 9, 14), A09(287, 22, 35), A09(232, 14, 26), A09(973, 8, 62), A09(1259, 5, 110), A09(1547, 12, 5), A09(75, 5, 21), A09(943, 4, 96), A09(1417, 8, 100)};
    }

    public static int A00(C0655Hc c0655Hc) {
        c0655Hc.A0Z(4);
        int iA08 = c0655Hc.A08();
        int atomType = AbstractC0532Bw.A0G;
        if (iA08 == atomType) {
            c0655Hc.A0Z(8);
            int iA0E = c0655Hc.A0E();
            String[] strArr = A01;
            String str = strArr[1];
            String str2 = strArr[3];
            int iCharAt = str.charAt(14);
            int atomType2 = str2.charAt(14);
            if (iCharAt == atomType2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[0] = "GjVXpovJSyy6mQWDRr4cQgwB00EJH49E";
            strArr2[5] = "xcPAZNa3uOjbgwQtoRI2m5rOjGrE9lkV";
            return iA0E;
        }
        Log.w(A09(981, 12, 36), A09(633, 37, 75));
        return -1;
    }

    public static Metadata.Entry A01(C0655Hc c0655Hc) {
        int position = c0655Hc.A06();
        int shortType = c0655Hc.A08() + position;
        int iA08 = c0655Hc.A08();
        int position2 = iA08 >> 24;
        int endPosition = position2 & FunctionEval.FunctionID.EXTERNAL_FUNC;
        try {
            if (endPosition == 169 || endPosition == 65533) {
                int endPosition2 = 16777215 & iA08;
                int position3 = A04;
                if (endPosition2 == position3) {
                    CommentFrame commentFrameA03 = A03(iA08, c0655Hc);
                    c0655Hc.A0Y(shortType);
                    return commentFrameA03;
                }
                int position4 = A0A;
                if (endPosition2 != position4) {
                    int position5 = A0B;
                    if (endPosition2 != position5) {
                        int position6 = A05;
                        if (endPosition2 != position6) {
                            int position7 = A06;
                            if (endPosition2 != position7) {
                                int position8 = A0C;
                                if (endPosition2 == position8) {
                                    TextInformationFrame textInformationFrameA07 = A07(iA08, A09(1445, 4, ShapeTypes.ELLIPSE_RIBBON), c0655Hc);
                                    c0655Hc.A0Y(shortType);
                                    String[] strArr = A01;
                                    String str = strArr[0];
                                    String str2 = strArr[5];
                                    int endPosition3 = str.charAt(26);
                                    int position9 = str2.charAt(26);
                                    if (endPosition3 != position9) {
                                        A01[6] = "KtNiMY4UJa";
                                        return textInformationFrameA07;
                                    }
                                    throw new RuntimeException();
                                }
                                int position10 = A03;
                                if (endPosition2 == position10) {
                                    TextInformationFrame textInformationFrameA08 = A07(iA08, A09(1457, 4, 98), c0655Hc);
                                    c0655Hc.A0Y(shortType);
                                    return textInformationFrameA08;
                                }
                                int position11 = A07;
                                if (endPosition2 == position11) {
                                    TextInformationFrame textInformationFrameA09 = A07(iA08, A09(1493, 4, 22), c0655Hc);
                                    c0655Hc.A0Y(shortType);
                                    String[] strArr2 = A01;
                                    String str3 = strArr2[0];
                                    String str4 = strArr2[5];
                                    int endPosition4 = str3.charAt(26);
                                    int position12 = str4.charAt(26);
                                    if (endPosition4 != position12) {
                                        String[] strArr3 = A01;
                                        strArr3[1] = "FviwNfHBHxND15QGSpqwV8x7AyvozGHN";
                                        strArr3[3] = "HvXEJfz44sLiDwH5hCjHICHtRBTPjhas";
                                        return textInformationFrameA09;
                                    }
                                    String[] strArr4 = A01;
                                    strArr4[0] = "qX72GC3UIcHuFEUQpFobTBXSn3sCUpfY";
                                    strArr4[5] = "5z1NtpBu5rnrgf5mkbR0ELddR2XzE6TQ";
                                    return textInformationFrameA09;
                                }
                                int position13 = A02;
                                if (endPosition2 == position13) {
                                    TextInformationFrame textInformationFrameA010 = A07(iA08, A09(1425, 4, 11), c0655Hc);
                                    c0655Hc.A0Y(shortType);
                                    return textInformationFrameA010;
                                }
                                int position14 = A09;
                                if (endPosition2 == position14) {
                                    TextInformationFrame textInformationFrameA011 = A07(iA08, A09(1592, 4, 49), c0655Hc);
                                    c0655Hc.A0Y(shortType);
                                    return textInformationFrameA011;
                                }
                                int position15 = A08;
                                if (endPosition2 == position15) {
                                    TextInformationFrame textInformationFrameA012 = A07(iA08, A09(1441, 4, 86), c0655Hc);
                                    c0655Hc.A0Y(shortType);
                                    return textInformationFrameA012;
                                }
                                int position16 = A0J;
                                if (endPosition2 == position16) {
                                    TextInformationFrame textInformationFrameA013 = A07(iA08, A09(1449, 4, 88), c0655Hc);
                                    c0655Hc.A0Y(shortType);
                                    return textInformationFrameA013;
                                }
                                String str5 = A09(1287, 32, 18) + AbstractC0532Bw.A02(iA08);
                                c0655Hc.A0Y(shortType);
                                return null;
                            }
                        }
                        TextInformationFrame textInformationFrameA014 = A07(iA08, A09(1437, 4, 16), c0655Hc);
                        c0655Hc.A0Y(shortType);
                        return textInformationFrameA014;
                    }
                }
                TextInformationFrame textInformationFrameA015 = A07(iA08, A09(1453, 4, 108), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA015;
            }
            int position17 = A0I;
            if (iA08 == position17) {
                TextInformationFrame textInformationFrameA016 = A08(c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA016;
            }
            int position18 = A0G;
            if (iA08 == position18) {
                TextInformationFrame textInformationFrameA06 = A06(iA08, A09(1465, 4, 62), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA06;
            }
            int position19 = A0S;
            if (iA08 == position19) {
                TextInformationFrame textInformationFrameA017 = A06(iA08, A09(1469, 4, 18), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA017;
            }
            int position20 = A0R;
            if (iA08 == position20) {
                Id3Frame id3FrameA04 = A04(iA08, A09(1429, 4, ShapeTypes.RIBBON), c0655Hc, true, false);
                c0655Hc.A0Y(shortType);
                return id3FrameA04;
            }
            int position21 = A0E;
            if (iA08 == position21) {
                Id3Frame id3FrameA05 = A04(iA08, A09(1433, 4, 36), c0655Hc, true, true);
                c0655Hc.A0Y(shortType);
                return id3FrameA05;
            }
            int position22 = A0F;
            if (iA08 == position22) {
                ApicFrame apicFrameA02 = A02(c0655Hc);
                c0655Hc.A0Y(shortType);
                return apicFrameA02;
            }
            int position23 = A0D;
            if (iA08 == position23) {
                TextInformationFrame textInformationFrameA018 = A07(iA08, A09(1461, 4, ShapeTypes.BORDER_CALLOUT_2), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA018;
            }
            int position24 = A0Q;
            if (iA08 == position24) {
                TextInformationFrame textInformationFrameA019 = A07(iA08, A09(1489, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_1), c0655Hc);
                c0655Hc.A0Y(shortType);
                if (A01[7].charAt(17) != 85) {
                    A01[7] = "xeKd2Vwz6uwpnqGkWHeZP51E26XTmwBM";
                    return textInformationFrameA019;
                }
                throw new RuntimeException();
            }
            int position25 = A0M;
            if (iA08 == position25) {
                TextInformationFrame textInformationFrameA020 = A07(iA08, A09(1473, 4, 68), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA020;
            }
            int position26 = A0O;
            if (iA08 == position26) {
                TextInformationFrame textInformationFrameA021 = A07(iA08, A09(1477, 4, 78), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA021;
            }
            int position27 = A0N;
            if (iA08 == position27) {
                TextInformationFrame textInformationFrameA022 = A07(iA08, A09(1485, 4, 77), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA022;
            }
            int position28 = A0P;
            if (iA08 == position28) {
                TextInformationFrame textInformationFrameA023 = A07(iA08, A09(1481, 4, 80), c0655Hc);
                c0655Hc.A0Y(shortType);
                String[] strArr5 = A01;
                String str6 = strArr5[2];
                String str7 = strArr5[4];
                int endPosition5 = str6.length();
                int position29 = str7.length();
                if (endPosition5 != position29) {
                    return textInformationFrameA023;
                }
                A01[7] = "Y77nxA9IdZopsbYWRCiakTKBvlaFI6Yd";
                return textInformationFrameA023;
            }
            int position30 = A0L;
            if (iA08 == position30) {
                Id3Frame id3FrameA06 = A04(iA08, A09(843, 14, 105), c0655Hc, false, false);
                c0655Hc.A0Y(shortType);
                return id3FrameA06;
            }
            int position31 = A0H;
            if (iA08 == position31) {
                Id3Frame id3FrameA07 = A04(iA08, A09(857, 13, 31), c0655Hc, false, true);
                c0655Hc.A0Y(shortType);
                return id3FrameA07;
            }
            int position32 = A0U;
            if (iA08 == position32) {
                TextInformationFrame textInformationFrameA024 = A07(iA08, A09(1503, 10, ShapeTypes.ELLIPSE_RIBBON_2), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA024;
            }
            int position33 = A0T;
            if (iA08 == position33) {
                TextInformationFrame textInformationFrameA025 = A07(iA08, A09(1497, 6, 33), c0655Hc);
                c0655Hc.A0Y(shortType);
                return textInformationFrameA025;
            }
            int position34 = A0K;
            if (iA08 == position34) {
                Id3Frame id3FrameA08 = A05(c0655Hc, shortType);
                c0655Hc.A0Y(shortType);
                return id3FrameA08;
            }
            String str8 = A09(1287, 32, 18) + AbstractC0532Bw.A02(iA08);
            c0655Hc.A0Y(shortType);
            return null;
        } catch (Throwable th2) {
            c0655Hc.A0Y(shortType);
            throw th2;
        }
    }

    public static ApicFrame A02(C0655Hc c0655Hc) {
        String strA09;
        int iA08 = c0655Hc.A08();
        int iA09 = c0655Hc.A08();
        int i10 = AbstractC0532Bw.A0G;
        String strA010 = A09(981, 12, 36);
        if (iA09 == i10) {
            int atomSize = c0655Hc.A08();
            int iA00 = AbstractC0532Bw.A00(atomSize);
            if (iA00 == 13) {
                strA09 = A09(1669, 10, 104);
            } else {
                strA09 = iA00 == 14 ? A09(1679, 9, 74) : null;
            }
            if (strA09 == null) {
                Log.w(strA010, A09(1596, 30, 24) + iA00);
                return null;
            }
            c0655Hc.A0Z(4);
            int atomSize2 = iA08 - 16;
            byte[] bArr = new byte[atomSize2];
            int atomSize3 = bArr.length;
            c0655Hc.A0c(bArr, 0, atomSize3);
            return new ApicFrame(strA09, null, 3, bArr);
        }
        Log.w(strA010, A09(492, 35, 12));
        return null;
    }

    public static CommentFrame A03(int i10, C0655Hc c0655Hc) {
        int iA08 = c0655Hc.A08();
        int atomType = c0655Hc.A08();
        int atomSize = AbstractC0532Bw.A0G;
        if (atomType == atomSize) {
            c0655Hc.A0Z(8);
            int atomSize2 = iA08 - 16;
            String strA0R = c0655Hc.A0R(atomSize2);
            return new CommentFrame(A09(1744, 3, 54), strA0R, strA0R);
        }
        Log.w(A09(981, 12, 36), A09(457, 35, 52) + AbstractC0532Bw.A02(i10));
        return null;
    }

    public static Id3Frame A04(int i10, String str, C0655Hc c0655Hc, boolean z10, boolean z11) {
        int iA00 = A00(c0655Hc);
        if (z11) {
            iA00 = Math.min(1, iA00);
        }
        if (iA00 >= 0) {
            if (z10) {
                return new TextInformationFrame(str, null, Integer.toString(iA00));
            }
            return new CommentFrame(A09(1744, 3, 54), str, Integer.toString(iA00));
        }
        Log.w(A09(981, 12, 36), A09(670, 33, 101) + AbstractC0532Bw.A02(i10));
        return null;
    }

    public static Id3Frame A05(C0655Hc c0655Hc, int i10) {
        String strA0R = null;
        String strA0R2 = null;
        int atomType = -1;
        int i11 = -1;
        while (c0655Hc.A06() < i10) {
            int atomSize = c0655Hc.A06();
            int atomPosition = c0655Hc.A08();
            int iA08 = c0655Hc.A08();
            c0655Hc.A0Z(4);
            if (iA08 == AbstractC0532Bw.A0f) {
                strA0R = c0655Hc.A0R(atomPosition - 12);
            } else if (iA08 == AbstractC0532Bw.A0p) {
                strA0R2 = c0655Hc.A0R(atomPosition - 12);
            } else {
                if (iA08 == AbstractC0532Bw.A0G) {
                    atomType = atomSize;
                    i11 = atomPosition;
                }
                c0655Hc.A0Z(atomPosition - 12);
            }
        }
        if (strA0R == null || strA0R2 == null || atomType == -1) {
            return null;
        }
        c0655Hc.A0Y(atomType);
        c0655Hc.A0Z(16);
        String name = c0655Hc.A0R(i11 - 16);
        return new InternalFrame(strA0R, strA0R2, name);
    }

    public static TextInformationFrame A06(int i10, String str, C0655Hc c0655Hc) {
        int iA08 = c0655Hc.A08();
        int atomType = c0655Hc.A08();
        int atomSize = AbstractC0532Bw.A0G;
        if (atomType == atomSize && iA08 >= 22) {
            c0655Hc.A0Z(10);
            int iA0I = c0655Hc.A0I();
            if (iA0I > 0) {
                String str2 = A09(0, 0, 7) + iA0I;
                int count = c0655Hc.A0I();
                if (count > 0) {
                    str2 = str2 + A09(4, 1, 12) + count;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        Log.w(A09(981, 12, 36), A09(527, 39, 43) + AbstractC0532Bw.A02(i10));
        return null;
    }

    public static TextInformationFrame A07(int i10, String str, C0655Hc c0655Hc) {
        int iA08 = c0655Hc.A08();
        int atomType = c0655Hc.A08();
        int atomSize = AbstractC0532Bw.A0G;
        if (atomType == atomSize) {
            c0655Hc.A0Z(8);
            int atomSize2 = iA08 - 16;
            return new TextInformationFrame(str, null, c0655Hc.A0R(atomSize2));
        }
        Log.w(A09(981, 12, 36), A09(601, 32, 23) + AbstractC0532Bw.A02(i10));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
    public static TextInformationFrame A08(C0655Hc c0655Hc) {
        String str;
        int length;
        int genreCode;
        int iA00 = A00(c0655Hc);
        if (iA00 > 0) {
            String[] strArr = A0V;
            String[] strArr2 = A01;
            String str2 = strArr2[1];
            String str3 = strArr2[3];
            int iCharAt = str2.charAt(14);
            int genreCode2 = str3.charAt(14);
            if (iCharAt != genreCode2) {
                A01[6] = "THrXwLKnbb";
                int genreCode3 = strArr.length;
                if (iA00 <= genreCode3) {
                    int genreCode4 = iA00 - 1;
                    str = strArr[genreCode4];
                } else {
                    str = null;
                }
                if (str != null) {
                    return new TextInformationFrame(A09(1441, 4, 86), null, str);
                }
                Log.w(A09(981, 12, 36), A09(566, 35, 61));
                String[] strArr3 = A01;
                String str4 = strArr3[2];
                String str5 = strArr3[4];
                length = str4.length();
                genreCode = str5.length();
                if (length == genreCode) {
                    String[] strArr4 = A01;
                    strArr4[2] = "0SqeA";
                    strArr4[4] = "mLxDv";
                    return null;
                }
            }
        } else {
            str = null;
            if (str != null) {
                return new TextInformationFrame(A09(1441, 4, 86), null, str);
            }
            Log.w(A09(981, 12, 36), A09(566, 35, 61));
            String[] strArr5 = A01;
            String str6 = strArr5[2];
            String str7 = strArr5[4];
            length = str6.length();
            genreCode = str7.length();
            if (length == genreCode) {
                String[] strArr6 = A01;
                strArr6[2] = "0SqeA";
                strArr6[4] = "mLxDv";
                return null;
            }
        }
        throw new RuntimeException();
    }
}
