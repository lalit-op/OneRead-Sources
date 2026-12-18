package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
@RequiresApi(21)
public class EH extends C1096Yn {
    public static byte[] A00;
    public static String[] A01 = {"lLTnlT7kdgZgpONat", "d79paUk3eSzGphhSN42PN5Aq8dj9iVyl", "SPt342n", "OIl1JjPDUNYuj0Z8zSbytdcas", "BSu1Ds7nymHwzPjWE4jzwGDd8JkRRJPQ", "PB1eQ9fbEyjMYRd9wV6iR7DUEeVSeCVP", "JUVWQPWt2QIcAEqAV6T0sxDALqwyj", "zKN2MvPWkZddLmlUYuVLkoywXLI"};

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[7].length() == 21) {
                throw new RuntimeException();
            }
            A01[7] = "QKmrPpG47xHIA";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 58);
            i13++;
        }
    }

    public static void A02() {
        A00 = new byte[]{Field.AUTOTEXT, 11, 0, 10, Field.NUMCHARS, Field.AUTOTEXT, 1, 0, Field.NUMWORDS, Field.AUTOTEXT, 6, 2, 31, 3, 10, 2, 10, 1, Field.NUMWORDS, Field.AUTOTEXT, 6, 1, Field.NUMWORDS, 10, 29, 9, 14, 12, 10, Field.AUTOTEXT, 2, 10, Field.NUMWORDS, 7, 0, 11, Field.AUTOTEXT, 0, 1, 33, 10, Field.NUMCHARS, Field.NUMWORDS, 10, 11, 41, 3, 6, 1, 8, 125, Field.SYMBOL, Field.GOTOBUTTON, 56, Field.DDEAUTO, 125, Field.MACROBUTTON, Field.GOTOBUTTON, 41, 125, Field.AUTONUMOUT, 48, Field.DDE, Field.EQ, 56, 48, 56, Field.MACROBUTTON, 41, 125, Field.AUTONUMOUT, Field.MACROBUTTON, 41, 56, Field.GLOSSARY, 59, 60, Field.USERADDRESS, 56, 125, 48, 56, 41, Field.AUTONUMLGL, Field.GOTOBUTTON, Field.SYMBOL, 125, Field.GOTOBUTTON, Field.MACROBUTTON, 19, 56, Field.DDEAUTO, 41, 56, Field.SYMBOL, 13, Field.GLOSSARY, 56, Field.NUMWORDS, Field.EQ, Field.AUTONUMOUT, Field.MACROBUTTON, 58, 5, Field.SECTION, 74, 64, 86, 5, Field.MERGESEQ, 74, Field.ADDIN, 5, 76, Field.NOTEREF, Field.DOCPROPERTY, Field.TOA, 64, Field.NOTEREF, 64, Field.MERGESEQ, Field.ADDIN, 5, 76, Field.MERGESEQ, Field.ADDIN, 64, Field.CONTROL, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.FORMTEXT, 64, 5, Field.NOTEREF, 64, Field.ADDIN, 77, 74, Field.SECTION, 5, 74, Field.MERGESEQ, 107, 64, 86, Field.ADDIN, 64, Field.SECTION, 117, Field.CONTROL, 64, 118, Field.FORMTEXT, Field.CONTROL, 74, Field.TOA, Field.TOA, 3, Field.FORMCHECKBOX, 76, Field.FORMTEXT, 80, 3, 77, 76, Field.CONTROL, 3, 74, 78, Field.FORMDROPDOWN, Field.AUTOTEXT, Field.FORMTEXT, 78, Field.FORMTEXT, 77, Field.CONTROL, 3, 74, 77, Field.CONTROL, Field.FORMTEXT, Field.ADDIN, Field.FILESIZE, Field.SECTIONPAGES, 64, Field.FORMTEXT, 3, 78, Field.FORMTEXT, Field.CONTROL, Field.MERGESEQ, 76, Field.FORMCHECKBOX, 3, 76, 77, 109, Field.FORMTEXT, 80, Field.CONTROL, Field.FORMTEXT, Field.FORMCHECKBOX, 112, 64, Field.ADDIN, 76, Field.AUTOTEXT, Field.AUTOTEXT, Field.QUOTE, 103, 108, 102, 112, Field.QUOTE, 109, 108, 119, Field.QUOTE, 106, 110, 115, 111, 102, 110, 102, 109, 119, Field.QUOTE, 106, 109, 119, 102, 113, 101, 98, 96, 102, Field.QUOTE, 110, 102, 119, 107, 108, 103, Field.QUOTE, 108, 109, 77, 102, 112, 119, 102, 103, 80, 96, 113, 108, 111, 111, Field.SECTIONPAGES, 96, 96, 102, 115, 119, 102, 103, Field.ADDIN, 21, 30, 20, 2, Field.ADDIN, 31, 30, 5, Field.ADDIN, 24, Field.NUMCHARS, 1, 29, 20, Field.NUMCHARS, 20, 31, 5, Field.ADDIN, 24, 31, 5, 20, 3, 23, 16, 18, 20, Field.ADDIN, Field.NUMCHARS, 20, 5, 25, 30, 21, Field.ADDIN, 30, 31, 34, 5, 16, 3, 5, Field.BARCODE, 20, 2, 5, 20, 21, 34, 18, 3, 30, 29, 29, Field.GLOSSARY, 107, 96, 106, 124, Field.GLOSSARY, 97, 96, 123, Field.GLOSSARY, 102, 98, 127, 99, 106, 98, 106, 97, 123, Field.GLOSSARY, 102, 97, 123, 106, 125, 105, 110, 108, 106, Field.GLOSSARY, 98, 106, 123, 103, 96, 107, Field.GLOSSARY, 96, 97, Field.BIDIOUTLINE, 123, 96, 127, Field.SECTION, 106, 124, 123, 106, 107, Field.BIDIOUTLINE, 108, 125, 96, 99, 99, Field.MERGESEQ, 116, 120, 106, 77, 124, 111, 120, 115, 105, 61, 80, 111, 99, 113, 86, 103, 116, 99, 104, 114, Field.FILESIZE, 105, 107, 118, 103, 114};
    }

    static {
        A02();
    }

    @Override // com.facebook.ads.redexgen.X.C3T
    public final void A03(ViewParent viewParent, View view) {
        try {
            viewParent.onStopNestedScroll(view);
        } catch (AbstractMethodError e4) {
            Log.e(A01(389, 16, 60), A01(378, 11, 39) + viewParent + A01(323, 55, 53), e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3T
    public final void A04(ViewParent viewParent, View view, int i10, int i11, int i12, int i13) {
        try {
            viewParent.onNestedScroll(view, i10, i11, i12, i13);
        } catch (AbstractMethodError e4) {
            Log.e(A01(389, 16, 60), A01(378, 11, 39) + viewParent + A01(ShapeTypes.FLOW_CHART_DISPLAY, 51, 25), e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3T
    public final void A05(ViewParent viewParent, View view, int i10, int i11, int[] iArr) {
        try {
            viewParent.onNestedPreScroll(view, i10, i11, iArr);
        } catch (AbstractMethodError e4) {
            Log.e(A01(389, 16, 60), A01(378, 11, 39) + viewParent + A01(103, 54, 31), e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3T
    public final void A06(ViewParent viewParent, View view, View view2, int i10) {
        try {
            viewParent.onNestedScrollAccepted(view, view2, i10);
        } catch (AbstractMethodError e4) {
            Log.e(A01(389, 16, 60), A01(378, 11, 39) + viewParent + A01(208, 59, 57), e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3T
    public final boolean A07(ViewParent viewParent, View view, float f10, float f11) {
        try {
            return viewParent.onNestedPreFling(view, f10, f11);
        } catch (AbstractMethodError e4) {
            Log.e(A01(389, 16, 60), A01(378, 11, 39) + viewParent + A01(50, 53, 103), e4);
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3T
    public final boolean A08(ViewParent viewParent, View view, float f10, float f11, boolean z10) {
        try {
            return viewParent.onNestedFling(view, f10, f11, z10);
        } catch (AbstractMethodError e4) {
            Log.e(A01(389, 16, 60), A01(378, 11, 39) + viewParent + A01(0, 50, 85), e4);
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3T
    public final boolean A09(ViewParent viewParent, View view, View view2, int i10) {
        try {
            return viewParent.onStartNestedScroll(view, view2, i10);
        } catch (AbstractMethodError e4) {
            Log.e(A01(389, 16, 60), A01(378, 11, 39) + viewParent + A01(267, 56, 75), e4);
            return false;
        }
    }
}
