package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.13, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass13 {
    public static byte[] A00;
    public static String[] A01 = {"qHmRz", "buvn2cesYrN8zmkoMAJdpkbnyQRY3iAF", "x7vS8I9TWcDRkC3QyQGWlMzhObF4g2wW", "AIjy2jeTbkREqnWnmOA9dVfWABJZ", "IfUpOWHYsX9n2UOxpamTmBNI3XVXxi7a", "s9Ktc", "3piv7SWQV7vtTtwTZRFeo4G9v1NaSSob", "iW7v8IxehIW1LC67DBoujqNPrB3dw9pM"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static AnonymousClass11 A01(C1059Xc c1059Xc, JSONObject jSONObject, String str, boolean z10, int i10, int i11) {
        ArrayList arrayList;
        if (jSONObject == null) {
            return new AnonymousClass11();
        }
        KZ.A02(c1059Xc, A02(0, 23, 77));
        String strOptString = jSONObject.optString(A02(371, 10, 84));
        int iOptInt = jSONObject.optInt(A02(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 12, 73), 0);
        String strOptString2 = jSONObject.optString(A02(253, 13, 84));
        String strA02 = C0740Kq.A02(jSONObject, A02(266, 12, ShapeTypes.WEDGE_RECT_CALLOUT));
        Uri uriA00 = TextUtils.isEmpty(strA02) ? null : KT.A00(strA02);
        String strA03 = C0740Kq.A02(jSONObject, A02(128, 4, 27));
        String strA01 = L5.A01(strA03);
        String strA04 = C0740Kq.A02(jSONObject, A02(101, 15, ShapeTypes.ACCENT_BORDER_CALLOUT_2));
        String strA05 = C0740Kq.A02(jSONObject, A02(485, 5, 93));
        String strA06 = C0740Kq.A02(jSONObject, A02(477, 8, 5));
        String strA07 = C0740Kq.A02(jSONObject, A02(278, 8, 19));
        String strA08 = C0740Kq.A02(jSONObject, A02(431, 14, 38));
        String strA09 = C0740Kq.A02(jSONObject, A02(295, 16, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        String strA010 = C0740Kq.A02(jSONObject, A02(445, 21, 93));
        String strA011 = C0740Kq.A02(jSONObject, A02(87, 14, 42));
        String strA012 = C0740Kq.A02(jSONObject, A02(UnknownRecord.LABELRANGES_015F, 20, 77));
        String strA013 = C0740Kq.A02(jSONObject, A02(335, 16, 70));
        String strA014 = C0740Kq.A02(jSONObject, A02(318, 17, 98));
        String strA015 = C0740Kq.A02(jSONObject, A02(ShapeTypes.FLOW_CHART_PROCESS, 14, 22));
        C0600Ev c0600EvA02 = C0600Ev.A02(jSONObject, c1059Xc);
        C0701Iy c0701IyA00 = C0701Iy.A00(jSONObject.optJSONObject(A02(286, 4, 64)));
        C0701Iy c0701IyA01 = C0701Iy.A00(jSONObject.optJSONObject(A02(290, 5, 93)));
        C0702Iz c0702IzA00 = C0702Iz.A00(jSONObject.optJSONObject(A02(466, 11, ShapeTypes.ELLIPSE_RIBBON_2)));
        String strA016 = C0740Kq.A02(jSONObject, A02(490, 15, 84));
        boolean zOptBoolean = jSONObject.optBoolean(A02(238, 15, 6));
        boolean zOptBoolean2 = jSONObject.optBoolean(A02(219, 19, 21));
        int iOptInt2 = jSONObject.optInt(A02(406, 25, 21), 4);
        int iOptInt3 = jSONObject.optInt(A02(381, 25, ShapeTypes.BORDER_CALLOUT_2), 0);
        int iOptInt4 = jSONObject.optInt(A02(569, 31, 30), 0);
        int iOptInt5 = jSONObject.optInt(A02(600, 26, 108), 1000);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(53, 15, 6));
        C0701Iy c0701IyA02 = jSONObjectOptJSONObject != null ? C0701Iy.A00(jSONObjectOptJSONObject) : null;
        String strA017 = C0740Kq.A02(jSONObject, A02(68, 19, 17));
        EnumC02550h enumC02550hA00 = C02570j.A00(jSONObject);
        Collection<String> collectionA03 = C02570j.A03(c1059Xc, jSONObject);
        String strA018 = C0740Kq.A02(jSONObject, A02(560, 9, 56));
        long jOptLong = jSONObject.optLong(A02(536, 24, 95), -1L);
        String strA019 = C0740Kq.A02(jSONObject, A02(527, 9, 77));
        String strA020 = A02(505, 22, 61);
        J3 j10 = jSONObject.has(strA020) ? jSONObject.optBoolean(strA020) ? J3.A05 : J3.A04 : J3.A03;
        boolean zOptBoolean3 = jSONObject.optBoolean(A02(190, 29, 72));
        int iOptInt6 = jSONObject.optInt(A02(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 36, 110), 100);
        ArrayList arrayList2 = null;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A02(ShapeTypes.FLOW_CHART_SUMMING_JUNCTION, 8, 0));
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                arrayList = null;
            } else {
                int length = jSONArrayOptJSONArray.length();
                arrayList = new ArrayList(length);
                for (int i12 = 0; i12 < length; i12++) {
                    try {
                        arrayList.add(A01(c1059Xc, jSONArrayOptJSONArray.getJSONObject(i12), str, true, i12, length));
                    } catch (JSONException e4) {
                        e = e4;
                        if (A01[6].charAt(19) != 'e') {
                            throw new RuntimeException();
                        }
                        String[] strArr = A01;
                        strArr[0] = "nA4Cb";
                        strArr[5] = "npWbY";
                        arrayList2 = arrayList;
                        c1059Xc.A07().A9C(A02(311, 7, 91), C04347s.A29, new C04357t(e));
                        Log.e(C1139a7.A0C, A02(23, 30, 50), e);
                        return new AnonymousClass11(strA017, strA01, strA03, strA04, strA05, strA06, strA07, strA08, strA09, strA010, strA011, strA012, strA013, strA014, strA015, c0701IyA02, c0600EvA02, c0701IyA00, c0701IyA01, c0702IzA00, strA018, strA019, jOptLong, j10, z10, i10, i11, arrayList2, str, strOptString, iOptInt, strOptString2, uriA00, strA016, zOptBoolean, zOptBoolean2, iOptInt3, iOptInt2, iOptInt4, iOptInt5, enumC02550hA00, collectionA03, iOptInt6, zOptBoolean3);
                    }
                }
            }
            arrayList2 = arrayList;
        } catch (JSONException e10) {
            e = e10;
        }
        return new AnonymousClass11(strA017, strA01, strA03, strA04, strA05, strA06, strA07, strA08, strA09, strA010, strA011, strA012, strA013, strA014, strA015, c0701IyA02, c0600EvA02, c0701IyA00, c0701IyA01, c0702IzA00, strA018, strA019, jOptLong, j10, z10, i10, i11, arrayList2, str, strOptString, iOptInt, strOptString2, uriA00, strA016, zOptBoolean, zOptBoolean2, iOptInt3, iOptInt2, iOptInt4, iOptInt5, enumC02550hA00, collectionA03, iOptInt6, zOptBoolean3);
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 112);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-2, Field.GOTOBUTTON, 33, Field.ASK, 34, 43, 32, 34, -35, 11, 34, Field.EQ, Field.AUTONUMOUT, 44, Field.GLOSSARY, Field.DATA, -35, 9, 44, 30, 33, 34, 33, -9, 16, 3, 4, 14, 7, -62, 22, 17, -62, 18, 3, 20, 21, 7, -62, 5, 3, 20, 17, 23, 21, 7, 14, -62, 6, 3, 22, 3, -48, -41, -38, -43, -39, -34, -27, -33, -39, -37, -23, -43, -33, -39, -27, -28, -30, -27, -32, -28, -23, -16, -22, -28, -26, -12, -32, -19, -22, -17, -20, -32, -10, -13, -19, -5, -2, -7, 14, 12, -5, 8, 13, 6, -5, 14, 3, 9, 8, Field.INCLUDETEXT, Field.FORMCHECKBOX, Field.AUTOTEXTLIST, Field.NOTEREF, Field.DOCPROPERTY, Field.CONTROL, 76, 86, Field.NOTEREF, Field.DOCPROPERTY, Field.SECTIONPAGES, Field.ADDIN, Field.INCLUDETEXT, 80, Field.NOTEREF, 26, Field.FILLIN, 24, Field.PAGEREF, Field.DATA, 32, Field.DATA, 24, Field.DDE, Field.GOTOBUTTON, 41, 30, -19, -6, -17, 4, -23, -25, -14, -14, -27, -6, -11, -27, -25, -23, -6, -17, -11, -12, -45, -47, -30, -33, -27, -29, -43, -36, Field.SECTION, 77, 76, 82, Field.BARCODE, Field.FORMCHECKBOX, 76, Field.INCLUDEPICTURE, 80, 61, Field.ADVANCE, Field.FORMCHECKBOX, Field.INCLUDEPICTURE, Field.DOCPROPERTY, Field.BARCODE, 64, Field.FORMCHECKBOX, 74, Field.FORMCHECKBOX, 82, Field.CONTROL, 61, Field.SECTION, Field.FORMTEXT, Field.INCLUDEPICTURE, Field.SECTION, Field.TOA, 61, Field.FORMCHECKBOX, 76, 82, Field.INCLUDEPICTURE, 80, Field.ADVANCE, Field.BARCODE, 74, Field.NUMWORDS, Field.FILLIN, Field.ASK, 44, 25, 33, Field.ASK, 29, 42, 23, Field.DDEAUTO, 33, 29, Field.GLOSSARY, 25, 26, 33, 36, 33, 44, Field.EQ, 23, 29, Field.ASK, 25, 26, 36, 29, Field.NUMCHARS, -22, -13, -26, -25, -15, -22, -28, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, -37, -28, -41, -40, -30, -37, -43, -20, -33, -37, -19, -43, -30, -27, -35, 41, Field.GOTOBUTTON, Field.FILLIN, Field.AUTONUM, 61, Field.AUTONUMOUT, 56, 41, Field.DATA, Field.QUOTE, Field.FILLIN, Field.AUTONUMOUT, Field.EQ, Field.MERGESEQ, Field.FORMCHECKBOX, Field.FORMTEXT, Field.TOA, Field.INCLUDETEXT, Field.NOTEREF, Field.ADVANCE, 82, 82, Field.FORMTEXT, Field.FORMDROPDOWN, Field.TOA, -21, -24, -28, -25, -17, -20, -15, -24, 25, 19, 31, 30, Field.AUTONUM, 58, Field.DDEAUTO, Field.AUTONUMOUT, Field.GOTOBUTTON, 80, 77, 82, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.NOTEREF, Field.TOA, Field.CONTROL, Field.FORMCHECKBOX, 86, 77, Field.ADVANCE, Field.HYPERLINK, 77, Field.FORMDROPDOWN, 82, 59, 44, 61, Field.USERADDRESS, Field.AUTONUMOUT, Field.SYMBOL, Field.GOTOBUTTON, Field.SECTIONPAGES, Field.MACROBUTTON, Field.FORMCHECKBOX, Field.FILESIZE, Field.IMPORT, Field.EQ, Field.FORMTEXT, Field.INCLUDETEXT, Field.MACROBUTTON, 64, Field.FILESIZE, Field.USERADDRESS, Field.MACROBUTTON, Field.FORMTEXT, 59, Field.SECTION, 64, Field.ASK, 34, 23, Field.GLOSSARY, 21, 42, Field.DATA, 23, 36, 41, 34, 23, 42, 31, Field.PAGEREF, 36, Field.DDE, Field.GLOSSARY, 44, 42, 44, Field.EQ, 34, 33, Field.NUMCHARS, Field.EQ, Field.GLOSSARY, 30, 43, 48, 41, 30, Field.EQ, Field.ASK, 44, 43, Field.AUTONUM, 41, Field.AUTONUMLGL, Field.SYMBOL, 41, Field.IMPORT, 56, Field.QUOTE, Field.DDE, Field.DATA, Field.FORMDROPDOWN, 78, Field.SECTION, 80, Field.FORMDROPDOWN, Field.NOTEREF, Field.AUTOTEXT, Field.ADVANCE, Field.BARCODE, Field.INCLUDEPICTURE, Field.AUTOTEXT, 77, 80, 82, Field.FILESIZE, Field.FORMDROPDOWN, Field.FORMDROPDOWN, Field.BARCODE, Field.ADDIN, Field.DOCPROPERTY, Field.SECTION, 76, Field.TOA, Field.ADVANCE, Field.AUTOTEXTLIST, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, -28, -23, -22, -15, -26, -2, -28, -8, -22, -24, -12, -13, -23, 9, 5, -7, -1, -9, 2, -11, -7, 5, 4, 10, -5, 14, 10, 64, 61, 60, 59, 64, 60, Field.BARCODE, Field.GOTOBUTTON, Field.EQ, 44, Field.SECTION, Field.BARCODE, Field.DDEAUTO, 59, 64, Field.SYMBOL, Field.DDEAUTO, Field.SECTION, Field.AUTONUM, 60, 59, 96, 97, 78, Field.SHAPE, 76, Field.SHAPE, 78, 97, 86, Field.HTMLCONTROL, Field.ADVANCE, -24, -22, -41, -23, -34, -23, -31, -38, Field.SECTION, Field.AUTONUM, Field.SECTION, Field.SYMBOL, Field.GOTOBUTTON, Field.SYMBOL, Field.IMPORT, 41, Field.DATA, Field.QUOTE, Field.AUTONUM, 41, Field.AUTONUMOUT, Field.MACROBUTTON, Field.AUTONUM, 56, Field.QUOTE, Field.SYMBOL, Field.AUTONUM, 48, Field.QUOTE, 22, 17, 18, Field.NUMCHARS, 12, 14, 34, 33, Field.NUMCHARS, 29, 25, 14, Field.ASK, 12, 18, Field.NUMWORDS, 14, 15, 25, 18, 17, Field.MACROBUTTON, Field.ASK, 33, 34, 44, Field.NUMCHARS, 42, Field.DDE, 33, Field.FILESIZE, 56, Field.MACROBUTTON, Field.AUTONUMOUT, Field.USERADDRESS, Field.DDEAUTO, Field.BARCODE, Field.SECTION, Field.AUTONUMOUT, 59, Field.USERADDRESS, 48, Field.MACROBUTTON, Field.DDEAUTO, Field.SECTIONPAGES, 56, Field.TOA, Field.AUTONUMOUT, Field.DDEAUTO, Field.EQ, Field.NOTEREF, Field.INCLUDEPICTURE, Field.AUTONUMOUT, Field.SECTIONPAGES, 30, 17, 12, 13, 23, 7, 29, 26, 20, 4, -9, -13, 5, -17, -16, -9, -6, -9, 2, 7, -19, -15, -10, -13, -15, -7, -19, -9, -4, -9, 2, -9, -17, -6, -19, -14, -13, -6, -17, 7, 82, Field.FILESIZE, Field.SECTION, Field.FORMDROPDOWN, 61, Field.USERADDRESS, Field.FILESIZE, Field.NOTEREF, Field.FILESIZE, 80, Field.DOCPROPERTY, 59, Field.BARCODE, Field.INCLUDETEXT, Field.SECTION, Field.BARCODE, Field.FORMCHECKBOX, 59, Field.FILESIZE, 74, 80, Field.SECTION, 78, 82, 61, Field.NOTEREF};
        String[] strArr = A01;
        if (strArr[1].charAt(29) != strArr[4].charAt(29)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "aYUm7";
        strArr2[5] = "aSssW";
    }

    static {
        A03();
    }

    public static AnonymousClass11 A00(C1059Xc c1059Xc, JSONObject jSONObject, String str) {
        return A01(c1059Xc, jSONObject, str, false, -1, 0);
    }
}
