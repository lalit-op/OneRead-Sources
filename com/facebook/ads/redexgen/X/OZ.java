package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class OZ {
    public static byte[] A00;
    public static String[] A01 = {"xPMOoUfbkmQ5kvnU3jbgLL47OcFEjU7z", "1dodMLotzUEJucQn2MWgY64F", "Ei0kY7ZOP", "czo3jP2JN", "", "hHdeWCinA2EaAz86iaUgwk6OrkZVXmHI", "CkfkaUvdCRi5J5AIUl6JSr62iIVQ3RiE", "AT3hLPm3hPYjZ73rxoY4ER"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static OY A00(C1059Xc c1059Xc, JSONObject jSONObject, C6M c6m, C0685Ii c0685Ii, O9 o10, boolean z10) {
        boolean z11;
        String strA0R;
        String strA0R2;
        boolean z12 = z10;
        String strA01 = A01(ShapeTypes.FLOW_CHART_MANUAL_OPERATION, 3, 82);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String strOptString = jSONObject.optString(A01(92, 26, ShapeTypes.LEFT_RIGHT_RIBBON));
        String strOptString2 = jSONObject.optString(A01(51, 41, 80));
        arrayList3.add(strOptString);
        arrayList3.add(strOptString2);
        if (z12) {
            strA0R = c6m.A0R(strOptString);
            strA0R2 = c6m.A0R(strOptString2);
            if (strOptString.equals(strA0R) || strOptString2.equals(strA0R2)) {
                z12 = false;
                z11 = false;
            } else {
                z11 = z12;
            }
        } else {
            z11 = z12;
            strA0R = strOptString;
            strA0R2 = strOptString2;
        }
        c0685Ii.A04(EnumC0684Ih.A0P, null);
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(ShapeTypes.FLOW_CHART_DECISION, 4, 36));
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString(strA01) != null) {
                arrayList.add(jSONObjectOptJSONObject.optString(strA01));
                if (z11) {
                    jSONObjectOptJSONObject.put(strA01, c6m.A0Q(jSONObjectOptJSONObject.optString(strA01)));
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A01(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, 15, 1));
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    String strOptString3 = jSONArrayOptJSONArray.optString(i10);
                    arrayList.add(strOptString3);
                    if (z11) {
                        jSONArrayOptJSONArray.put(i10, c6m.A0Q(strOptString3));
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(A01(43, 8, 26));
            if (jSONArrayOptJSONArray2 != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                    A03(arrayList, arrayList2, jSONArrayOptJSONArray2.optJSONObject(i11), c6m, z11);
                }
            } else {
                A03(arrayList, arrayList2, jSONObject, c6m, z11);
            }
        } catch (JSONException unused) {
            o10.A04(C04347s.A15, A01(0, 43, 79));
        }
        return new OY(jSONObject, strA0R, strA0R2, arrayList, arrayList2, arrayList3, z12);
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Field.FILESIZE, 114, 114, 111, 114, 32, 116, 114, 97, 110, 115, 102, 111, 114, 109, 105, 110, 103, 32, 74, Field.FORMDROPDOWN, Field.AUTOTEXT, 78, 32, 105, 110, 32, 117, 112, 100, 97, 116, 101, Field.INCLUDEPICTURE, 97, 99, 104, 101, 100, Field.DOCPROPERTY, 114, 108, 115, Field.AUTONUM, Field.AUTONUMOUT, Field.FILLIN, 58, 32, Field.ASK, 48, Field.SYMBOL, 123, 102, 113, 126, 114, 118, 124, 64, 108, 123, 116, 64, 115, 126, 102, 122, 109, 64, 124, 112, 114, 111, 126, 113, 118, 112, 113, 64, 105, 118, 122, 104, 64, 119, 107, 114, 115, 64, 106, 109, 115, Field.DOCPROPERTY, Field.NOTEREF, Field.SHAPE, 80, Field.BIDIOUTLINE, Field.HYPERLINK, 82, 110, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.LISTNUM, 110, Field.ADDRESSBLOCK, 80, Field.NOTEREF, Field.ADVANCE, Field.INCLUDEPICTURE, 110, Field.AUTOTEXTLIST, Field.FILESIZE, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 110, Field.INCLUDETEXT, Field.INCLUDEPICTURE, Field.ADDRESSBLOCK, 43, 32, 42, 17, Field.DDE, Field.GLOSSARY, 60, 42, 17, Field.FILLIN, Field.QUOTE, Field.GLOSSARY, 41, 43, 61, 2, 8, 4, 5, 76, Field.NOTEREF, Field.INCLUDETEXT, Field.SECTIONPAGES, 64, 104, 111, 113, 21, 10, 7, 6, 12, 60, 22, 17, 15};
    }

    static {
        A02();
    }

    public static void A03(ArrayList<String> videoUrls, ArrayList<String> arrayList, JSONObject jSONObject, C6M c6m, boolean z10) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(ShapeTypes.FLOW_CHART_DOCUMENT, 5, 106));
        if (jSONObjectOptJSONObject != null) {
            String strA01 = A01(ShapeTypes.FLOW_CHART_MANUAL_OPERATION, 3, 82);
            if (A01[1].length() == 1) {
                throw new RuntimeException();
            }
            A01[7] = "G1neCcMuoIIVUH8A2yIEObncf";
            if (jSONObjectOptJSONObject.optString(strA01) != null) {
                String strOptString = jSONObjectOptJSONObject.optString(strA01);
                videoUrls.add(strOptString);
                if (z10) {
                    jSONObjectOptJSONObject.put(strA01, c6m.A0Q(strOptString));
                }
            }
        }
        String strA02 = A01(ShapeTypes.FLOW_CHART_PUNCHED_TAPE, 9, 44);
        if (!TextUtils.isEmpty(jSONObject.optString(strA02))) {
            String strOptString2 = jSONObject.optString(strA02);
            arrayList.add(strOptString2);
            if (z10) {
                jSONObject.put(strA02, c6m.A0R(strOptString2));
            }
        }
    }
}
