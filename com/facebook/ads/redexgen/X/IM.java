package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IM {
    public static byte[] A00;
    public static String[] A01 = {"UmMlfAJJysNoFzDVq3Qadmy32zpeb1XF", "HllnJbGbN3", "8LLGh47zYIGz9mlPEtFaTcZuh", "UxHymo9qL", "LEtC8FtnVg5ihxRCphfXt4mvpUeUrdN6", "uWIYhcHXlNvGJXs3GUOJ1PEuERlV4x7", "VZrIuYan0GxbimTZrmDwvEADARuUOj", "38Z9W6n0Eu6i9ylO2bMusVthcISfAJzl"};

    public static String A0L(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[2].length() == 18) {
                throw new RuntimeException();
            }
            A01[0] = "coY8s09zVAK7eBnMiZlV9B8LCQZOBRZX";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 10);
            i13++;
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static HashMap<String, Integer> A0M(Context context) throws JSONException {
        String strA2K = IK.A0P(context).A2K(A0L(24, 35, ShapeTypes.RIBBON_2), A0L(22, 2, 109));
        HashMap<String, Integer> map = new HashMap<>();
        JSONArray jSONArray = new JSONArray(strA2K);
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String strOptString = jSONArray.optString(i10);
            if (!TextUtils.isEmpty(strOptString)) {
                String strA0L = A0L(0, 1, 69);
                if (strOptString.contains(strA0L)) {
                    String[] strArrSplit = strOptString.split(strA0L);
                    try {
                        map.put(strArrSplit[0], Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                    } catch (NumberFormatException unused) {
                        throw new JSONException(A0L(1, 21, ShapeTypes.CLOUD));
                    }
                } else {
                    map.put(strOptString, -1);
                }
            }
        }
        return map;
    }

    public static void A0N() {
        A00 = new byte[]{113, 48, 18, 29, Field.ADVANCE, 7, Field.FORMDROPDOWN, 3, 18, 1, 0, 22, Field.FORMDROPDOWN, 0, 18, 30, 3, 31, 26, 29, 20, Field.ADDRESSBLOCK, 60, 58, 16, 21, 21, 24, 5, 24, 30, 31, 16, 29, Field.DDEAUTO, 21, 20, 19, 4, 22, Field.DDEAUTO, 29, 30, 22, 22, 24, 31, 22, Field.DDEAUTO, 19, 29, 16, 18, 26, Field.DDEAUTO, 29, 24, 2, 5, Field.IMPORT, Field.GOTOBUTTON, Field.GOTOBUTTON, Field.BARCODE, 34, Field.BARCODE, Field.SYMBOL, 56, Field.IMPORT, 58, 9, Field.GOTOBUTTON, Field.MACROBUTTON, Field.AUTONUMOUT, Field.QUOTE, Field.EQ, 9, 58, Field.SYMBOL, Field.EQ, Field.EQ, Field.BARCODE, 56, Field.EQ, 9, Field.AUTONUMOUT, 58, Field.IMPORT, Field.AUTONUMLGL, 61, 9, 58, Field.BARCODE, Field.PAGEREF, 34, 9, Field.ASK, Field.MACROBUTTON, 36, Field.AUTONUMLGL, Field.MACROBUTTON, 56, 34, Field.IMPORT, Field.EQ, Field.MACROBUTTON, Field.FORMTEXT, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, 78, Field.FORMDROPDOWN, 78, Field.NOTEREF, Field.TOA, Field.FORMTEXT, Field.MERGESEQ, 120, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.FILESIZE, 82, 64, 120, Field.MERGESEQ, Field.NOTEREF, 64, 64, 78, Field.TOA, 64, 120, Field.ADVANCE, Field.FORMTEXT, 74, Field.CONTROL, Field.MERGESEQ, 78, Field.TOA, 64, 120, Field.CONTROL, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.INCLUDETEXT, Field.SECTIONPAGES, Field.TOA, Field.FORMDROPDOWN, Field.FORMTEXT, 64, Field.SECTIONPAGES, 48, Field.AUTONUMLGL, Field.BARCODE, Field.ASK, 14, 48, Field.AUTONUMLGL, Field.AUTONUMLGL, 56, Field.PAGEREF, 56, Field.USERADDRESS, Field.BARCODE, 48, 61, 14, 61, Field.USERADDRESS, Field.AUTONUM, Field.AUTONUM, 56, Field.BARCODE, Field.AUTONUM, 14, Field.QUOTE, Field.AUTONUMOUT, Field.PAGEREF, Field.QUOTE, Field.DATA, 14, 61, 56, 60, 56, Field.PAGEREF, 9, 12, 6, 31, Field.IMPORT, 9, 12, 12, 1, Field.NUMCHARS, 1, 7, 6, 9, 4, Field.IMPORT, 4, 7, 15, 15, 1, 6, 15, Field.IMPORT, 29, Field.NUMWORDS, 13, Field.IMPORT, Field.NUMCHARS, 13, 5, 24, Field.IMPORT, 14, 1, 4, 13, Field.IMPORT, 14, 7, 26, Field.IMPORT, 26, 13, 31, 26, 1, Field.NUMCHARS, 13, 80, Field.DOCPROPERTY, Field.SHAPE, Field.FORMTEXT, 110, 80, Field.SHAPE, Field.DOCPROPERTY, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.HYPERLINK, Field.DOCPROPERTY, 110, 80, Field.ADDRESSBLOCK, Field.FORMTEXT, 80, Field.NOTEREF, Field.SECTIONPAGES, 110, Field.ADDRESSBLOCK, Field.GREETINGLINE, 86, 110, 82, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.ADVANCE, 110, Field.CONTROL, Field.INCLUDETEXT, Field.SHAPE, Field.SHAPE, Field.ADVANCE, Field.ADDRESSBLOCK, 110, Field.ADVANCE, Field.FORMCHECKBOX, Field.ADVANCE, Field.SHAPE, Field.FILESIZE, Field.SECTIONPAGES, Field.NUMCHARS, 25, 19, 10, 34, Field.NUMCHARS, 19, 25, 15, 18, 20, 25, 34, 30, Field.NUMCHARS, 30, 21, 24, 34, 25, 24, 31, 8, 26, 34, 24, 11, 24, 19, 9, 14, 34, 14, Field.NUMCHARS, 16, 13, 17, 20, 19, 26, 34, 15, Field.NUMCHARS, 9, 24, 17, 20, 30, 7, Field.GLOSSARY, 17, 30, 20, 2, 31, 25, 20, Field.GLOSSARY, 20, 25, 3, 0, 17, 4, 19, 24, 21, 2, Field.GLOSSARY, 25, 30, 25, 4, 25, 17, Field.NUMCHARS, Field.GLOSSARY, 2, 21, 4, 2, 9, Field.GLOSSARY, 20, 21, Field.NUMCHARS, 17, 9, Field.GLOSSARY, 29, 3, 113, 116, 126, 103, Field.AUTOTEXT, 113, 126, 116, 98, 127, 121, 116, Field.AUTOTEXT, 116, 121, 99, 96, 113, 100, 115, 120, 117, 98, Field.AUTOTEXT, 125, 113, 104, Field.AUTOTEXT, 98, 117, 100, 98, 105, Field.AUTOTEXT, 115, 127, 101, 126, 100, 8, 13, 7, 30, Field.AUTONUM, 8, 7, 13, Field.NUMWORDS, 6, 0, 13, Field.AUTONUM, 15, Field.NUMCHARS, 7, 7, 12, 5, Field.AUTONUM, 13, 12, 11, Field.NUMCHARS, 14, Field.AUTONUM, 12, 31, 12, 7, 29, 26, Field.AUTONUM, 26, 8, 4, 25, 5, 0, 7, 14, Field.AUTONUM, Field.NUMWORDS, 8, 29, 12, 16, 21, 31, 6, Field.DDEAUTO, 16, 31, 21, 3, 30, 24, 21, Field.DDEAUTO, 24, 1, 18, Field.DDEAUTO, 21, 20, 19, 4, 22, Field.DDEAUTO, 20, 7, 20, 31, 5, 2, Field.DDEAUTO, 2, 16, Field.NUMCHARS, 1, 29, 24, 31, 22, Field.DDEAUTO, 3, 16, 5, 20, 114, 119, 125, 100, 76, 114, 125, 119, 97, 124, 122, 119, 76, 127, 124, 112, 114, 127, 76, 112, 124, 102, 125, 103, 118, 97, 96, 76, 96, 114, 126, 99, 127, 122, 125, 116, 76, 97, 114, 103, 118, 96, 101, 111, 118, Field.GREETINGLINE, 96, 111, 101, 115, 110, 104, 101, Field.GREETINGLINE, 111, 96, 117, 104, 119, 100, Field.GREETINGLINE, 119, 104, 100, 118, 96, 99, 104, 109, 104, 117, 120, Field.GREETINGLINE, 105, 104, 114, 117, 110, 115, 120, Field.GREETINGLINE, 114, 96, 108, 113, 109, 104, 111, 102, Field.GREETINGLINE, 115, 96, 117, 100, Field.SECTIONPAGES, Field.FORMCHECKBOX, 77, Field.ADVANCE, 124, Field.SECTIONPAGES, 77, Field.FORMCHECKBOX, Field.ADDIN, 76, 74, Field.FORMCHECKBOX, 124, 77, Field.FORMTEXT, Field.CONTROL, Field.ADVANCE, 76, Field.ADDIN, Field.NOTEREF, 124, Field.FORMCHECKBOX, Field.FORMTEXT, Field.SECTION, 86, Field.INCLUDETEXT, 124, Field.FORMTEXT, Field.DOCPROPERTY, Field.FORMTEXT, 77, Field.CONTROL, 80, 124, 80, Field.SECTIONPAGES, 78, Field.FORMDROPDOWN, Field.AUTOTEXT, 74, 77, Field.INCLUDETEXT, 124, Field.ADDIN, Field.SECTIONPAGES, Field.CONTROL, Field.FORMTEXT, Field.MACROBUTTON, Field.AUTONUM, 60, Field.PAGEREF, 13, Field.MACROBUTTON, 60, Field.AUTONUM, 32, 61, 59, Field.AUTONUM, 13, Field.FILLIN, 33, Field.IMPORT, 13, Field.USERADDRESS, 61, Field.EQ, Field.MACROBUTTON, Field.USERADDRESS, 13, Field.EQ, 61, Field.FILLIN, 60, Field.ASK, Field.IMPORT, 32, 33, 74, Field.AUTOTEXT, Field.FILESIZE, Field.BIDIOUTLINE, 116, Field.AUTOTEXT, 78, Field.TOA, Field.GREETINGLINE, 76, 116, Field.FORMCHECKBOX, Field.INCLUDETEXT, 76, 116, 77, Field.SECTIONPAGES, Field.FORMCHECKBOX, 78, 116, Field.HYPERLINK, Field.SECTIONPAGES, Field.ADDIN, 78, 116, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.FORMTEXT, Field.SECTIONPAGES, Field.SHAPE, 116, Field.TOA, 82, Field.SHAPE, 78, Field.HYPERLINK, Field.GREETINGLINE, Field.HTMLCONTROL, Field.ADDIN, Field.NOTEREF, 96, Field.HTMLCONTROL, Field.LISTNUM, Field.ADDRESSBLOCK, 74, Field.HYPERLINK, 96, Field.FORMDROPDOWN, 80, Field.HYPERLINK, Field.HYPERLINK, 86, Field.ADDIN, Field.HYPERLINK, 44, 41, Field.QUOTE, 58, 18, 41, Field.DATA, Field.GLOSSARY, 56, 42, 18, 33, 34, 42, 42, 36, Field.QUOTE, 42, 18, Field.DATA, 59, Field.DATA, Field.QUOTE, Field.SYMBOL, 18, 33, 36, 32, 36, Field.SYMBOL, 15, 10, 0, 25, Field.EQ, 2, 1, 9, Field.EQ, 15, 10, 10, 7, 26, 7, 1, 0, 15, 2, Field.EQ, 2, 1, 9, 9, 7, 0, 9, Field.EQ, 11, 24, 11, 0, 26, 29, Field.EQ, 2, 7, 3, 7, 26, 100, 97, 107, 114, Field.LISTNUM, 105, 106, 98, Field.LISTNUM, 100, 97, 97, 108, 113, 108, 106, 107, 100, 105, Field.LISTNUM, 105, 106, 98, 98, 108, 107, 98, Field.LISTNUM, 108, 107, Field.LISTNUM, 104, 96, 104, 106, 119, 124, Field.LISTNUM, 96, 115, 96, 107, 113, 118, Field.LISTNUM, 105, 108, 104, 108, 113, Field.SECTIONPAGES, Field.FORMCHECKBOX, 77, Field.ADVANCE, 124, Field.AUTOTEXT, 76, Field.INCLUDETEXT, 124, Field.SECTIONPAGES, Field.FORMCHECKBOX, Field.FORMCHECKBOX, 74, Field.CONTROL, 74, 76, 77, Field.SECTIONPAGES, Field.AUTOTEXT, 124, Field.AUTOTEXT, 76, Field.INCLUDETEXT, Field.INCLUDETEXT, 74, 77, Field.INCLUDETEXT, 124, 80, Field.FORMTEXT, 80, 80, 74, 76, 77, 124, Field.FORMTEXT, Field.DOCPROPERTY, Field.FORMTEXT, 77, Field.CONTROL, 80, 124, Field.SECTIONPAGES, Field.AUTOTEXT, Field.ADVANCE, Field.SECTIONPAGES, Field.LISTNUM, 80, 99, 102, 108, 117, Field.ADDRESSBLOCK, 113, 103, 108, 102, Field.ADDRESSBLOCK, 99, 102, 102, 107, 118, 107, 109, 108, 99, 110, Field.ADDRESSBLOCK, 102, 103, 96, 119, 101, Field.ADDRESSBLOCK, 110, 109, 101, 101, 107, 108, 101, Field.ADDRESSBLOCK, 113, 118, 99, 97, 105, 118, 112, 99, 97, 103, 123, 126, 116, 109, Field.FILESIZE, 105, 114, 117, 111, 118, 126, Field.FILESIZE, 111, 105, 127, Field.FILESIZE, 124, 115, 118, 127, Field.FILESIZE, 120, 123, 105, 127, 126, Field.FILESIZE, 104, 127, 121, 117, 104, 126, Field.FILESIZE, 126, 123, 110, 123, 120, 123, 105, 127, Field.QUOTE, Field.ASK, 44, Field.AUTONUMLGL, 29, Field.IMPORT, Field.EQ, Field.FILLIN, 29, Field.EQ, 42, Field.DDE, 48, Field.AUTONUM, 29, Field.FILLIN, 44, Field.AUTONUMOUT, 29, Field.ASK, Field.QUOTE, Field.AUTONUM, Field.QUOTE, 29, 
        36, Field.DDE, 48, 29, Field.QUOTE, Field.ASK, Field.ASK, 43, Field.AUTONUM, 43, Field.DDE, 44, Field.QUOTE, Field.DDEAUTO, 29, Field.DDEAUTO, Field.DDE, Field.PAGEREF, Field.PAGEREF, 43, 44, Field.PAGEREF, 123, 125, Field.FORMTEXT, 125, 120, 109, 120, Field.FORMTEXT, 117, 118, 126, 126, 112, 119, 126, Field.FORMTEXT, 117, 112, 116, 112, 109, 61, Field.ASK, 33, Field.DDEAUTO, 33, Field.DDE, 44, 23, 36, Field.FILLIN, Field.GLOSSARY, Field.GLOSSARY, 33, Field.ASK, Field.GLOSSARY, 23, 44, 33, 59, 56, 41, 60, 43, 32, 23, 33, Field.ASK, 60, Field.DDE, 58, Field.USERADDRESS, 41, 36, 23, 59, Field.DDE, 43, Field.FILLIN, Field.ASK, 44, 59, 114, 105, 110, 97, 110, 98, 99, Field.HYPERLINK, 107, 104, 96, 96, 110, 105, 96, Field.HYPERLINK, 98, 113, 98, 105, 115, Field.HYPERLINK, 107, 110, 106, 110, 115, 25, 2, 5, 10, 5, 9, 8, Field.MACROBUTTON, 0, 3, 11, 11, 5, 2, 11, Field.MACROBUTTON, 5, 1, 1, 9, 8, 5, 13, 24, 9, Field.MACROBUTTON, 8, 9, 0, 13, 21, Field.MACROBUTTON, 1, 31, 126, 101, 98, 109, 98, 110, 111, Field.ADVANCE, 103, 100, 108, 108, 98, 101, 108, Field.ADVANCE, 121, 110, 127, 121, 114, Field.ADVANCE, 103, 98, 102, 98, 127};
    }

    static {
        A0N();
    }

    public static int A00(Context context) {
        return IK.A0P(context).A2I(A0L(750, 40, 100), 10);
    }

    public static int A01(Context context) {
        return IK.A0P(context).A2I(A0L(790, 50, 15), 50);
    }

    public static int A02(Context context) {
        return IK.A0P(context).A2I(A0L(ShapeTypes.FLOW_CHART_SORT, 35, 91), 1);
    }

    public static int A03(Context context) {
        return A0H(context, A0L(59, 46, 92), 0);
    }

    public static int A04(Context context) {
        return A0H(context, A0L(105, 44, 45), 0);
    }

    public static int A05(Context context) {
        return IK.A0P(context).A2I(A0L(1022, 21, 19), 10);
    }

    public static int A06(Context context) {
        return IK.A0P(context).A2I(A0L(275, 45, ShapeTypes.WEDGE_ELLIPSE_CALLOUT), 0);
    }

    public static int A07(Context context) {
        return IK.A0P(context).A2I(A0L(666, 36, 33), 10485760);
    }

    public static int A08(Context context) {
        return IK.A0P(context).A2I(A0L(720, 30, 71), 30);
    }

    public static int A09(Context context) {
        return IK.A0P(context).A2I(A0L(366, 39, 26), 5);
    }

    public static int A0A(Context context) {
        return IK.A0P(context).A2I(A0L(405, 46, 99), 0);
    }

    public static int A0B(Context context) {
        return IK.A0P(context).A2I(A0L(451, 43, ShapeTypes.RIBBON_2), 0);
    }

    public static int A0C(Context context) {
        return IK.A0P(context).A2I(A0L(494, 41, 25), 0);
    }

    public static int A0D(Context context) {
        return IK.A0P(context).A2I(A0L(535, 53, 11), 0);
    }

    public static int A0E(Context context) {
        return IK.A0P(context).A2I(A0L(588, 47, 41), 0);
    }

    public static int A0F(Context context) {
        return IK.A0P(context).A2I(A0L(1084, 27, 13), 30);
    }

    public static int A0G(Context context) {
        return IK.A0P(context).A2I(A0L(1145, 27, 1), 20);
    }

    public static int A0H(Context context, String str, int i10) {
        int iA2I = IK.A0P(context).A2I(str, i10);
        if (iA2I >= 0 && iA2I < 101) {
            return iA2I;
        }
        return i10;
    }

    public static long A0I(Context context) {
        return IK.A0P(context).A2J(A0L(320, 46, ShapeTypes.RIBBON), 2000L);
    }

    public static long A0J(Context context) {
        return ((long) IK.A0P(context).A2I(A0L(1043, 41, 66), 300)) * 1000;
    }

    public static long A0K(Context context) {
        return IK.A0P(context).A2J(A0L(1111, 34, 102), 500L);
    }

    public static boolean A0O(Context context) {
        return IK.A0P(context).A2N(A0L(ShapeTypes.PLAQUE_TABS, 49, 98), true);
    }

    public static boolean A0P(Context context) {
        return IK.A0P(context).A2N(A0L(702, 18, 53), false);
    }

    public static boolean A0Q(Context context) {
        return IK.A0P(context).A2N(A0L(840, 49, 41), true);
    }

    public static boolean A0R(Context context) {
        return IK.A0P(context).A2N(A0L(889, 45, 8), false);
    }

    public static boolean A0S(Context context) {
        return IK.A0P(context).A2N(A0L(UnknownRecord.BITMAP_00E9, 42, 59), true);
    }

    public static boolean A0T(Context context) {
        return IK.A0P(context).A2N(A0L(934, 42, 16), false);
    }

    public static boolean A0U(Context context) {
        return IK.A0P(context).A2N(A0L(635, 31, 88), false);
    }

    public static boolean A0V(Context context) {
        return IK.A0P(context).A2N(A0L(976, 46, 72), true);
    }
}
