package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1W {
    public static byte[] A00;
    public static String[] A01 = {"supQtyS8W3onVuHqEhPkAVSqBybkIcHU", "ff4vqjx7fpIi29JjE6r", "RJO08Ilt3bxePyobo0aBvpyFdtgNFIs", "R3lU2DY6GPkOKTyjngiZTwzyGAILDPw1", "PTr0crZaDt8NiWq0Xd4", "se", "v6JOSQzBecuGYHkCCuEqCb8OFKq6lcaT", "KM7IQOG2bb6CTRDJ7wtiRs"};

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[3].charAt(30) != 'w') {
                break;
            }
            A01[0] = "2ucutjIi0db0Y5lwkQhEiYj5DZ";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 90);
            if (A01[5].length() == 26) {
                break;
            }
            String[] strArr = A01;
            strArr[7] = "yFgBEeCsPvrqNYYpqLUckp";
            strArr[2] = "OqUlVlD6dU1uZ6pPsuYDm2OxFFgTM2s";
            i13++;
        }
        throw new RuntimeException();
    }

    public static void A0C() {
        A00 = new byte[]{11, Field.AUTONUMOUT, Field.IMPORT, 59, Field.DDE, -24, 9, 44, 11, Field.IMPORT, Field.AUTONUM, 60, Field.EQ, Field.AUTONUM, 61, Field.DDE, -24, 31, 41, 60, 43, 48, Field.EQ, Field.AUTONUM, Field.GLOSSARY, 2, Field.DDEAUTO, Field.DDE, Field.MACROBUTTON, Field.DATA, Field.DDE, Field.AUTONUMOUT, 36, -33, Field.AUTONUM, 32, Field.MACROBUTTON, 34, Field.FILLIN, Field.DATA, Field.DDE, Field.ASK, -33, Field.MACROBUTTON, Field.DDEAUTO, -33, Field.EQ, 36, 34, 36, Field.DATA, Field.AUTONUMLGL, 36, -33, 32, Field.DDE, -33, Field.DATA, Field.DDE, -20, Field.ASK, 32, 44, 36, -33, Field.EQ, 36, Field.AUTONUM, 32, Field.EQ, Field.QUOTE, -2, 42, 41, Field.GLOSSARY, 36, 41, 48, 32, -37, Field.GOTOBUTTON, Field.NUMCHARS, Field.GLOSSARY, 30, Field.QUOTE, 36, 41, 34, -37, Field.GLOSSARY, 42, -37, Field.DDE, 32, 30, 32, 36, Field.EQ, 32, -37, Field.AUTONUM, 44, 48, Field.NUMCHARS, 41, Field.GLOSSARY, 36, Field.GLOSSARY, Field.AUTONUMOUT, 56, Field.AUTONUM, 30, 48, Field.DDE, Field.DDE, 32, 41, 30, Field.AUTONUMOUT, 56, -86, -53, -64, -55, -60, -55, -62, 123, -60, -55, 123, -74, -50, -64, -66, -50, -72, -50, -10, 23, 12, 21, 16, 21, 14, -57, 16, 21, -43, -43, -43, -32, -13, 5, -17, 0, -14, -82, -9, -4, -82, -23, 1, -13, -15, 1, -21, 1, 7, 31, 29, 36, 8, Field.PAGEREF, 36, Field.QUOTE, Field.DATA, 36, Field.FILLIN, 26, 25, -51, -31, -32, -37, -49, -40, -43, -49, -41, -53, -43, -38, -53, -28, Field.AUTONUMOUT, Field.NOTEREF, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.AUTONUM, Field.BARCODE, 60, Field.AUTONUM, Field.USERADDRESS, Field.GOTOBUTTON, Field.SECTIONPAGES, Field.INCLUDEPICTURE, 56, Field.SECTION, 60, Field.SECTION, 58, -5, 4, 7, 11, -3, -9, -7, -4, 21, 33, 32, Field.ASK, Field.NUMWORDS, 32, Field.FILLIN, 23, 17, 41, 19, Field.ASK, 21, 26, Field.NUMWORDS, 32, 25, Field.AUTONUM, Field.SECTIONPAGES, Field.SECTION, Field.FORMCHECKBOX, 60, Field.SECTION, Field.NOTEREF, 56, Field.GOTOBUTTON, 74, Field.AUTONUMOUT, Field.FORMCHECKBOX, Field.AUTONUM, 59, 60, Field.SECTION, 58, Field.GOTOBUTTON, Field.SYMBOL, Field.SECTIONPAGES, Field.FILESIZE, Field.GOTOBUTTON, Field.FILESIZE, 56, 74, Field.AUTONUMOUT, Field.FILESIZE, Field.IMPORT, -33, -35, -26, -35, -22, -31, -37, -41, -22, -35, -17, -39, -22, -36, 9, 7, 16, 7, 20, 11, 5, 1, 22, 7, 26, 22, Field.FORMCHECKBOX, 58, 76, Field.AUTONUM, Field.FORMCHECKBOX, Field.SYMBOL, Field.AUTONUMOUT, Field.USERADDRESS, Field.INCLUDEPICTURE, Field.AUTONUMOUT, 77, Field.FORMTEXT, Field.USERADDRESS, 60, Field.INCLUDEPICTURE, 5, 2, 1, 0, 5, 1, 4, -9, -10};
    }

    static {
        A0C();
    }

    public static C1S A00(JSONObject jSONObject) {
        return new C1R().A06(A08(jSONObject)).A07(A07(jSONObject)).A05(A09(jSONObject)).A04(A06(jSONObject)).A08();
    }

    public static C02741b A01(JSONObject jSONObject) {
        return new C02731a().A06(A0A(jSONObject)).A07(A0B(jSONObject)).A05(A05(jSONObject)).A04(A04(jSONObject)).A08();
    }

    public static String A03(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(ShapeTypes.ACTION_BUTTON_MOVIE, 9, 91);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(306, 9, 56), strA02);
    }

    public static String A04(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(ShapeTypes.CLOUD_CALLOUT, 18, 1);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(ShapeTypes.MATH_NOT_EQUAL, 14, 18), strA02);
    }

    public static String A05(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(ShapeTypes.FLOW_CHART_MULTIDOCUMENT, 13, 77);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(195, 17, ShapeTypes.CLOUD), strA02);
    }

    public static String A06(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(0, 8, 110);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(212, 8, 62), strA02);
    }

    public static String A07(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(71, 49, 97);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(237, 28, ShapeTypes.CLOUD), strA02);
    }

    public static String A08(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(25, 46, 101);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(265, 14, 30), strA02);
    }

    public static String A09(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(8, 17, 110);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(220, 17, 88), strA02);
    }

    public static String A0A(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(ShapeTypes.FLOW_CHART_MERGE, 17, 52);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(291, 11, ShapeTypes.RIBBON_2), strA02);
    }

    public static String A0B(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(ShapeTypes.ACTION_BUTTON_BEGINNING, 4, 90);
        if (jSONObjectOptJSONObject == null) {
            return strA02;
        }
        if (A01[5].length() == 26) {
            throw new RuntimeException();
        }
        A01[6] = "TCZjzw6sPrB30puBIiA7RO8MkqmMxMbX";
        return jSONObjectOptJSONObject.optString(A02(302, 4, ShapeTypes.CLOUD), strA02);
    }
}
