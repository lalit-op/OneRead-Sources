package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0532Bw {
    public static byte[] A01;
    public static String[] A02 = {"2XyxPCiilzljguSsu4pGvmSFqHuWkoJe", "g", "wMW4OPeJECh2ZkwoYiApXMXnqUEtQuPd", "GR", "EhJM0Q80CeiIJrlXNLqbcFQzRLxkFlf7", "fAR2mqBd5uVx168qVX1Rgp4rBcKV4sud", "wZX2QCQ2RNkLqVcCCrLrgFB2S", "I3UDOxEYE9hNMyKmBrAakA4JcdpMHPAe"};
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
    public static final int A0V;
    public static final int A0W;
    public static final int A0X;
    public static final int A0Y;
    public static final int A0Z;
    public static final int A0a;
    public static final int A0b;
    public static final int A0c;
    public static final int A0d;
    public static final int A0e;
    public static final int A0f;
    public static final int A0g;
    public static final int A0h;
    public static final int A0i;
    public static final int A0j;
    public static final int A0k;
    public static final int A0l;
    public static final int A0m;
    public static final int A0n;
    public static final int A0o;
    public static final int A0p;
    public static final int A0q;
    public static final int A0r;
    public static final int A0s;
    public static final int A0t;
    public static final int A0u;
    public static final int A0v;
    public static final int A0w;
    public static final int A0x;
    public static final int A0y;
    public static final int A0z;
    public static final int A10;
    public static final int A11;
    public static final int A12;
    public static final int A13;
    public static final int A14;
    public static final int A15;
    public static final int A16;
    public static final int A17;
    public static final int A18;
    public static final int A19;
    public static final int A1A;
    public static final int A1B;
    public static final int A1C;
    public static final int A1D;
    public static final int A1E;
    public static final int A1F;
    public static final int A1G;
    public static final int A1H;
    public static final int A1I;
    public static final int A1J;
    public static final int A1K;
    public static final int A1L;
    public static final int A1M;
    public static final int A1N;
    public static final int A1O;
    public static final int A1P;
    public static final int A1Q;
    public static final int A1R;
    public static final int A1S;
    public static final int A1T;
    public static final int A1U;
    public static final int A1V;
    public static final int A1W;
    public static final int A1X;
    public final int A00;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {74, 9, 20, Field.CONTROL, 15, 15, 22, 23, 32, 34, 108, 114, 0, 13, 0, 2, 115, 100, 113, Field.QUOTE, 76, Field.HTMLCONTROL, 78, 30, Field.AUTONUM, 33, Field.AUTONUMOUT, 20, 101, 48, Field.AUTONUM, Field.USERADDRESS, Field.EQ, Field.MACROBUTTON, Field.BARCODE, Field.BARCODE, Field.HYPERLINK, Field.ADVANCE, 13, 15, Field.SECTION, 86, 86, Field.ADDIN, 14, Field.HYPERLINK, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, Field.BARCODE, 58, 56, 104, Field.DDEAUTO, 43, Field.USERADDRESS, 43, 59, 59, 43, 44, 41, Field.DATA, Field.DDEAUTO, 126, 23, 7, 0, 16, Field.GLOSSARY, Field.BARCODE, 56, Field.DDEAUTO, Field.INCLUDEPICTURE, Field.FORMDROPDOWN, Field.ADVANCE, Field.AUTOTEXT, 80, 64, Field.FORMCHECKBOX, Field.HYPERLINK, 115, 117, 59, Field.PAGEREF, 82, Field.FORMDROPDOWN, Field.INCLUDEPICTURE, Field.INCLUDETEXT, 106, 99, 124, 123, Field.TOA, Field.SECTION, Field.SHAPE, Field.MERGESEQ, 102, 109, 96, 98, Field.GLOSSARY, 36, 41, 60, Field.MERGESEQ, Field.ADDRESSBLOCK, 74, Field.ADDRESSBLOCK, 17, 5, 26, 22, Field.USERADDRESS, 44, 33, Field.DATA, 76, 64, Field.NOTEREF, 86, 1, 12, 31, Field.HYPERLINK, 104, 118, 99, Field.EQ, 118, 104, 125, Field.ADDRESSBLOCK, Field.PAGEREF, 32, Field.BARCODE, 56, 118, 106, 121, 119, Field.SYMBOL, 48, Field.AUTONUMLGL, 32, 74, Field.INCLUDEPICTURE, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.MACROBUTTON, 58, Field.IMPORT, Field.BARCODE, Field.MERGESEQ, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, Field.NOTEREF, 22, 30, 19, 31, 61, Field.AUTONUMLGL, 36, Field.EQ, Field.NOTEREF, 76, Field.MERGESEQ, Field.INCLUDEPICTURE, Field.ADVANCE, 86, 86, Field.SHAPE, 122, 120, 120, 97, 18, 15, Field.MERGESEQ, 30, 13, 16, Field.ADVANCE, 22, Field.AUTONUM, Field.DDE, Field.USERADDRESS, Field.QUOTE, 114, 105, 119, 123, 125, 114, 126, 118, 117, 100, 118, 117, Field.DOCPROPERTY, Field.CONTROL, 74, Field.AUTOTEXT, 18, 17, 17, 10, 58, 123, 127, 122, 109, 127, 119, 113, 0, 18, 26, 9, Field.MERGESEQ, Field.AUTOTEXTLIST, Field.DOCPROPERTY, 74, 113, 99, 117, 96, 118, 103, 98, 117, 16, 0, 11, 10, 100, 116, 127, 122, 0, 22, 29, 16, Field.AUTOTEXTLIST, 77, Field.LISTNUM, 78, 25, 3, 14, 18, Field.FORMTEXT, Field.BIDIOUTLINE, Field.HTMLCONTROL, Field.FORMDROPDOWN, 10, 22, 14, 13, Field.NUMCHARS, Field.NUMWORDS, Field.BIDIOUTLINE, 11, Field.AUTONUMOUT, Field.MACROBUTTON, Field.PAGEREF, 43, 43, 44, 59, Field.IMPORT, 5, 2, 6, 6, 31, 24, 31, 15, Field.CONTROL, 80, Field.CONTROL, 64, 41, Field.DDEAUTO, 41, 41, 7, 0, 7, 14, 110, 105, 105, 110, 7, 0, 14, Field.FORMTEXT, Field.ASK, Field.QUOTE, 102, Field.EQ, Field.DATA, Field.SYMBOL, Field.GOTOBUTTON, Field.BARCODE, 122, 104, 106, 122, Field.LISTNUM, Field.NOTEREF, Field.FORMTEXT, 74, Field.IMPORT, Field.DATA, 43, Field.FILLIN, 114, 116, 103, 96, 48, Field.AUTONUM, Field.PAGEREF, Field.GLOSSARY, 113, 119, 96, 125, 20, 18, 21, 14, 60, 48, 123, Field.GLOSSARY, 13, Field.NUMCHARS, 12, 25, 3, 3, 31, 18, Field.INCLUDEPICTURE, Field.HYPERLINK, Field.ADDRESSBLOCK, Field.ADDIN, 113, 119, Field.IMPORT, Field.BARCODE, Field.GREETINGLINE, Field.HYPERLINK, 24, 17, 112, 118, 101, Field.FILESIZE, Field.SECTIONPAGES, Field.ADVANCE, Field.INCLUDEPICTURE, 80, 127, 126, 124, 124};
        if (A02[1].length() != 1) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[0] = "9urlqVBgzNu2lPEtqyYfCO2dhYlEYkJ4";
        strArr[5] = "Fy8yYmAF0GIgc5OhzJupzMhc6ob0RfIG";
        A01 = bArr;
    }

    static {
        A04();
        A0V = C0671Hs.A08(A03(ShapeTypes.BORDER_CALLOUT_2, 4, 104));
        A07 = C0671Hs.A08(A03(16, 4, 34));
        A08 = C0671Hs.A08(A03(20, 4, 29));
        A0Y = C0671Hs.A08(A03(ShapeTypes.ELLIPSE_RIBBON, 4, 48));
        A0X = C0671Hs.A08(A03(ShapeTypes.CLOUD_CALLOUT, 4, 89));
        A0t = C0671Hs.A08(A03(208, 4, ShapeTypes.CLOUD));
        A0E = C0671Hs.A08(A03(44, 4, 90));
        A0c = C0671Hs.A08(A03(ShapeTypes.FLOW_CHART_PREPARATION, 4, 100));
        A0l = C0671Hs.A08(A03(ShapeTypes.MATH_PLUS, 4, 79));
        A04 = C0671Hs.A08(A03(0, 4, 84));
        A1W = C0671Hs.A08(A03(364, 4, 5));
        A0b = C0671Hs.A08(A03(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 4, 42));
        A15 = C0671Hs.A08(A03(256, 4, 73));
        A05 = C0671Hs.A08(A03(8, 4, ShapeTypes.BORDER_CALLOUT_3));
        A0F = C0671Hs.A08(A03(48, 4, 107));
        A0N = C0671Hs.A08(A03(80, 4, 38));
        A0I = C0671Hs.A08(A03(60, 4, ShapeTypes.ELLIPSE_RIBBON_2));
        A0J = C0671Hs.A08(A03(64, 4, 67));
        A0L = C0671Hs.A08(A03(72, 4, 23));
        A0M = C0671Hs.A08(A03(76, 4, 4));
        A0K = C0671Hs.A08(A03(68, 4, ShapeTypes.RIBBON_2));
        A0H = C0671Hs.A08(A03(56, 4, 111));
        A1I = C0671Hs.A08(A03(308, 4, 62));
        A1J = C0671Hs.A08(A03(312, 4, 30));
        A1N = C0671Hs.A08(A03(328, 4, 53));
        A1O = C0671Hs.A08(A03(332, 4, 80));
        A13 = C0671Hs.A08(A03(248, 4, 90));
        A0k = C0671Hs.A08(A03(ShapeTypes.ACTION_BUTTON_MOVIE, 4, 39));
        A0o = C0671Hs.A08(A03(188, 4, 47));
        A1M = C0671Hs.A08(A03(324, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        A0e = C0671Hs.A08(A03(148, 4, 110));
        A0i = C0671Hs.A08(A03(164, 4, 21));
        A17 = C0671Hs.A08(A03(264, 4, ShapeTypes.WEDGE_ELLIPSE_CALLOUT));
        A09 = C0671Hs.A08(A03(24, 4, 103));
        A0Z = C0671Hs.A08(A03(128, 4, 46));
        A0T = C0671Hs.A08(A03(104, 4, 30));
        A0j = C0671Hs.A08(A03(ShapeTypes.ACTION_BUTTON_BEGINNING, 4, 9));
        A1L = C0671Hs.A08(A03(320, 4, 54));
        A0n = C0671Hs.A08(A03(ShapeTypes.PLAQUE_TABS, 4, 107));
        A0g = C0671Hs.A08(A03(ShapeTypes.FLOW_CHART_MAGNETIC_DRUM, 4, 75));
        A1K = C0671Hs.A08(A03(316, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_2));
        A0O = C0671Hs.A08(A03(84, 4, 7));
        A0P = C0671Hs.A08(A03(88, 4, 63));
        A0d = C0671Hs.A08(A03(144, 4, 23));
        A0W = C0671Hs.A08(A03(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 4, 20));
        A1B = C0671Hs.A08(A03(280, 4, 20));
        A0s = C0671Hs.A08(A03(204, 4, 82));
        A14 = C0671Hs.A08(A03(252, 4, 5));
        A10 = C0671Hs.A08(A03(236, 4, 39));
        A0z = C0671Hs.A08(A03(232, 4, 83));
        A1H = C0671Hs.A08(A03(304, 4, 108));
        A0S = C0671Hs.A08(A03(100, 4, ShapeTypes.RIBBON));
        A0R = C0671Hs.A08(A03(96, 4, 51));
        A0U = C0671Hs.A08(A03(108, 4, 71));
        A0v = C0671Hs.A08(A03(216, 4, 67));
        A0u = C0671Hs.A08(A03(212, 4, 46));
        A0y = C0671Hs.A08(A03(228, 4, 53));
        A12 = C0671Hs.A08(A03(244, 4, 26));
        A1R = C0671Hs.A08(A03(344, 4, 70));
        A11 = C0671Hs.A08(A03(240, 4, 67));
        A0q = C0671Hs.A08(A03(196, 4, 53));
        A03 = C0671Hs.A08(A03(4, 4, 107));
        A1S = C0671Hs.A08(A03(348, 4, 5));
        A0m = C0671Hs.A08(A03(ShapeTypes.MATH_EQUAL, 4, 80));
        A1E = C0671Hs.A08(A03(292, 4, 45));
        A1C = C0671Hs.A08(A03(284, 4, 106));
        A0D = C0671Hs.A08(A03(40, 4, 18));
        A1A = C0671Hs.A08(A03(276, 4, 92));
        A1D = C0671Hs.A08(A03(288, 4, 68));
        A1F = C0671Hs.A08(A03(296, 4, 68));
        A18 = C0671Hs.A08(A03(268, 4, 104));
        A0C = C0671Hs.A08(A03(36, 4, 11));
        A1P = C0671Hs.A08(A03(336, 4, ShapeTypes.CLOUD_CALLOUT));
        A1X = C0671Hs.A08(A03(368, 4, 56));
        A19 = C0671Hs.A08(A03(272, 4, 70));
        A0A = C0671Hs.A08(A03(28, 4, 54));
        A0w = C0671Hs.A08(A03(220, 4, 8));
        A0x = C0671Hs.A08(A03(224, 4, 50));
        A1Q = C0671Hs.A08(A03(340, 4, 72));
        A0h = C0671Hs.A08(A03(160, 4, 96));
        A0a = C0671Hs.A08(A03(ShapeTypes.FLOW_CHART_PROCESS, 4, ShapeTypes.ELLIPSE_RIBBON));
        A0f = C0671Hs.A08(A03(ShapeTypes.FLOW_CHART_OFFLINE_STORAGE, 4, 22));
        A0p = C0671Hs.A08(A03(192, 4, 35));
        A0G = C0671Hs.A08(A03(52, 4, ShapeTypes.RIBBON));
        A0Q = C0671Hs.A08(A03(92, 4, 28));
        A16 = C0671Hs.A08(A03(260, 4, 95));
        A1G = C0671Hs.A08(A03(300, 4, 101));
        A0r = C0671Hs.A08(A03(200, 4, 21));
        A1T = C0671Hs.A08(A03(352, 4, 55));
        A1U = C0671Hs.A08(A03(356, 4, 24));
        A1V = C0671Hs.A08(A03(360, 4, 54));
        A0B = C0671Hs.A08(A03(32, 4, 98));
        A06 = C0671Hs.A08(A03(12, 4, 81));
    }

    public AbstractC0532Bw(int i10) {
        this.A00 = i10;
    }

    public static int A00(int i10) {
        return 16777215 & i10;
    }

    public static int A01(int i10) {
        return (i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
    }

    public static String A02(int i10) {
        return A03(0, 0, 81) + ((char) ((i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC)) + ((char) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC)) + ((char) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC)) + ((char) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC));
    }

    public String toString() {
        return A02(this.A00);
    }
}
