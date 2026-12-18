package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0550Cs {
    public static byte[] A00;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static VW A00(BW bw) throws InterruptedException, IOException {
        HD.A01(bw);
        C0655Hc c0655Hc = new C0655Hc(16);
        if (C0549Cr.A00(bw, c0655Hc).A00 != C0671Hs.A08(A01(111, 4, ShapeTypes.BORDER_CALLOUT_2))) {
            return null;
        }
        int iA02 = 4;
        bw.ADP(c0655Hc.A00, 0, 4);
        c0655Hc.A0Y(0);
        int iA08 = c0655Hc.A08();
        int iA09 = C0671Hs.A08(A01(195, 4, 13));
        String strA01 = A01(199, 15, 13);
        if (iA08 != iA09) {
            Log.e(strA01, A01(ShapeTypes.ACCENT_BORDER_CALLOUT_2, 25, 27) + iA08);
            return null;
        }
        C0549Cr c0549CrA00 = C0549Cr.A00(bw, c0655Hc);
        while (c0549CrA00.A00 != C0671Hs.A08(A01(218, 4, 32))) {
            bw.A3L((int) c0549CrA00.A01);
            c0549CrA00 = C0549Cr.A00(bw, c0655Hc);
        }
        HD.A04(c0549CrA00.A01 >= 16);
        bw.ADP(c0655Hc.A00, 0, 16);
        c0655Hc.A0Y(0);
        int iA0C = c0655Hc.A0C();
        int iA0C2 = c0655Hc.A0C();
        int iA0B = c0655Hc.A0B();
        int iA0B2 = c0655Hc.A0B();
        int iA0C3 = c0655Hc.A0C();
        int iA0C4 = c0655Hc.A0C();
        int i10 = (iA0C2 * iA0C4) / 8;
        if (iA0C3 != i10) {
            throw new C9Y(A01(57, 26, 48) + i10 + A01(10, 7, 62) + iA0C3);
        }
        if (iA0C == 1) {
            iA02 = C0671Hs.A02(iA0C4);
        } else if (iA0C != 3) {
            if (iA0C != 65534) {
                Log.e(strA01, A01(ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, 29, 30) + iA0C);
                return null;
            }
            iA02 = C0671Hs.A02(iA0C4);
        } else if (iA0C4 != 32) {
            iA02 = 0;
        }
        if (iA02 != 0) {
            bw.A3L(((int) c0549CrA00.A01) - 16);
            return new VW(iA0C2, iA0B, iA0B2, iA0C3, iA0C4, iA02);
        }
        Log.e(strA01, A01(ShapeTypes.FLOW_CHART_PREPARATION, 26, 101) + iA0C4 + A01(0, 10, 35) + iA0C);
        return null;
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Field.FILLIN, 97, 104, 117, Field.FILLIN, 115, 126, 119, 98, Field.FILLIN, 33, 58, 125, 117, 110, 32, 58, 123, 80, 77, 86, Field.FORMDROPDOWN, 24, Field.ADDIN, Field.MERGESEQ, 24, 76, Field.CONTROL, Field.CONTROL, 24, Field.ADVANCE, Field.AUTOTEXTLIST, 74, Field.SHAPE, Field.ADDRESSBLOCK, 24, 16, Field.FORMTEXT, 10, 127, 122, 19, 17, 24, 76, Field.CONTROL, 24, Field.MERGESEQ, Field.FORMDROPDOWN, Field.ADDIN, Field.NOTEREF, 3, 24, Field.ADDIN, Field.BIDIOUTLINE, 2, 24, Field.ADDIN, 108, 100, 113, 119, 96, 113, 112, Field.AUTONUMOUT, 118, 120, 123, 119, 127, Field.AUTONUMOUT, 117, 120, 125, 115, 122, 121, 113, 122, 96, Field.DDEAUTO, Field.AUTONUMOUT, 103, Field.TOA, 64, Field.SECTION, Field.BIDIOUTLINE, Field.FORMCHECKBOX, 64, Field.TOA, 14, Field.HTMLCONTROL, 64, Field.FILESIZE, 64, Field.SECTION, Field.AUTOTEXTLIST, 64, 14, 121, 111, 120, 14, 77, Field.FORMTEXT, Field.HTMLCONTROL, 64, Field.FILESIZE, 20, 14, 6, 29, 18, 18, 106, Field.ADDIN, 76, 74, Field.AUTOTEXT, Field.AUTOTEXT, 80, 77, Field.MERGESEQ, Field.LISTNUM, Field.HTMLCONTROL, 31, 109, 118, 121, 121, 31, Field.AUTOTEXTLIST, 80, 77, 82, Field.GREETINGLINE, Field.MERGESEQ, 5, 31, 20, Field.GLOSSARY, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.EQ, Field.EQ, Field.DDEAUTO, Field.MACROBUTTON, Field.AUTONUMLGL, 36, Field.PAGEREF, 97, 22, 0, 23, 97, Field.QUOTE, Field.DATA, Field.AUTONUMLGL, 97, Field.PAGEREF, 36, Field.EQ, Field.AUTONUMLGL, 41, 97, 111, Field.ADVANCE, Field.TOA, Field.AUTOTEXT, 74, 74, Field.DOCPROPERTY, Field.NOTEREF, 78, Field.SHAPE, Field.GREETINGLINE, 26, 109, 123, 108, 26, Field.BIDIOUTLINE, Field.DOCPROPERTY, Field.NOTEREF, Field.CONTROL, Field.HTMLCONTROL, 78, 26, 78, Field.INCLUDEPICTURE, 74, Field.SHAPE, 0, 26, 126, 104, 127, 108, 126, Field.NOTEREF, Field.SHAPE, 97, 76, Field.NOTEREF, 77, 76, Field.HTMLCONTROL, 123, 76, Field.NOTEREF, 77, 76, Field.HTMLCONTROL, 10, 15, 26, 15, 98, 105, 112, 36};
    }

    public static void A03(BW bw, VW vw) throws InterruptedException, IOException {
        HD.A01(bw);
        HD.A01(vw);
        bw.AES();
        C0655Hc c0655Hc = new C0655Hc(8);
        C0549Cr c0549CrA00 = C0549Cr.A00(bw, c0655Hc);
        while (c0549CrA00.A00 != C0671Hs.A08(A01(214, 4, 74))) {
            Log.w(A01(199, 15, 13), A01(83, 28, 10) + c0549CrA00.A00);
            long j10 = c0549CrA00.A01 + 8;
            if (c0549CrA00.A00 == C0671Hs.A08(A01(111, 4, ShapeTypes.BORDER_CALLOUT_2))) {
                j10 = 12;
            }
            if (j10 <= 2147483647L) {
                bw.AFJ((int) j10);
                c0549CrA00 = C0549Cr.A00(bw, c0655Hc);
            } else {
                throw new C9Y(A01(17, 40, 28) + c0549CrA00.A00);
            }
        }
        bw.AFJ(8);
        vw.A06(bw.A7P(), c0549CrA00.A01);
    }
}
