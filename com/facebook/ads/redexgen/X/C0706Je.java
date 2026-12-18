package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0706Je {
    public static C0706Je A00;
    public static byte[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C0959Tc A01(C1059Xc c1059Xc, JSONObject jSONObject, long j10) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONArray(A04(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 10, 21)).getJSONObject(0);
        C8A c8a = new C8A(C8B.A00(jSONObject2.getJSONObject(A04(100, 10, 87))), jSONObject2.optString(A04(ShapeTypes.ACCENT_BORDER_CALLOUT_2, 14, 88)), jSONObject2.optString(A04(0, 19, 98)));
        String strA04 = A04(26, 3, 57);
        if (jSONObject2.has(strA04)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(strA04);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                C0687Ik.A06(c1059Xc, jSONObject3, j10, null);
                String strOptString = jSONObject3.optString(A04(19, 7, 39));
                String strOptString2 = jSONObject3.optString(A04(85, 15, 63));
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(A04(63, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
                JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(A04(ShapeTypes.FLOW_CHART_SUMMING_JUNCTION, 8, 78));
                if (jSONObjectOptJSONObject != null) {
                    c8a.A0A(new AnonymousClass88(strOptString, strOptString2, jSONObjectOptJSONObject, jSONArrayOptJSONArray));
                } else {
                    c1059Xc.A0E().A4c(AdErrorType.UNKNOWN_ERROR.getErrorCode(), A04(67, 18, 82));
                }
            }
        }
        String strA05 = A04(47, 12, ShapeTypes.ACCENT_BORDER_CALLOUT_3);
        if (jSONObject2.has(strA05)) {
            c8a.A0B(jSONObject2.getJSONObject(strA05));
        }
        return new C0959Tc(c8a, jSONObject.optString(A04(29, 18, 1)));
    }

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.WEDGE_ELLIPSE_CALLOUT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A01 = new byte[]{116, 113, 74, 103, 112, 101, 122, 103, 97, 124, 123, 114, 74, 118, 122, 123, 115, 124, 114, Field.EQ, Field.AUTONUMOUT, Field.EQ, 32, 36, Field.AUTONUMLGL, 34, Field.GLOSSARY, 42, 61, 23, 24, 41, 0, 23, 26, 31, 18, 23, 2, 31, 25, 24, 41, 3, 3, 31, 18, 96, 107, 98, 106, 109, Field.BIDIOUTLINE, 115, 98, 113, 98, 110, 112, 23, Field.NUMWORDS, 16, 17, 103, 98, 119, 98, Field.SECTION, Field.INCLUDETEXT, Field.ADDIN, Field.INCLUDETEXT, 106, Field.FORMCHECKBOX, Field.AUTOTEXT, 64, Field.FORMTEXT, Field.ADDIN, 5, 76, 86, 5, Field.MERGESEQ, 80, Field.TOA, Field.TOA, 44, 41, 60, 41, 23, Field.PAGEREF, Field.FILLIN, 44, Field.DDE, 36, 23, 60, Field.EQ, 56, Field.DDE, Field.INCLUDETEXT, Field.FILESIZE, Field.FORMTEXT, Field.TOA, 78, Field.TOA, Field.ADVANCE, Field.TOA, Field.AUTOTEXT, 78, Field.ADVANCE, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.TOA, 74, 78, Field.HTMLCONTROL, Field.LISTNUM, Field.ADDRESSBLOCK, 74, 112, 76, 64, Field.SECTION, Field.TOA, Field.FORMTEXT, Field.NOTEREF, 8, 0, 22, 22, 4, 2, 0, 18, 14, 3, 1, 7, 15, 7, 12, 22, 17, 77, Field.MERGESEQ, Field.HYPERLINK, Field.LISTNUM, 82, Field.BIDIOUTLINE, Field.MERGESEQ, 74, Field.AUTOTEXTLIST, Field.ADVANCE, Field.ADDRESSBLOCK, Field.NOTEREF};
    }

    static {
        A05();
        A00 = new C0706Je();
    }

    public static synchronized C0706Je A00() {
        return A00;
    }

    private C0958Tb A02(JSONObject jSONObject) {
        return new C0958Tb(jSONObject.optString(A04(129, 7, 18), A04(0, 0, 87)), jSONObject.optInt(A04(59, 4, 3), 0), null);
    }

    private C0958Tb A03(JSONObject jSONObject) {
        try {
            JSONArray placements = jSONObject.getJSONArray(A04(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 10, 21));
            JSONObject definition = placements.getJSONObject(0);
            C8B c8bA00 = C8B.A00(definition.getJSONObject(A04(100, 10, 87)));
            String featureConfig = definition.optString(A04(ShapeTypes.ACCENT_BORDER_CALLOUT_2, 14, 88));
            return new C0958Tb(jSONObject.optString(A04(129, 7, 18), A04(0, 0, 87)), jSONObject.optInt(A04(59, 4, 3), 0), new C8A(c8bA00, featureConfig, definition.optString(A04(0, 19, 98))));
        } catch (JSONException unused) {
            return A02(jSONObject);
        }
    }

    public final C0708Jg A06(C1059Xc c1059Xc, String str, long j10) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(A04(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 4, 90));
            byte b10 = -1;
            int iHashCode = strOptString.hashCode();
            String strA04 = A04(110, 5, 70);
            if (iHashCode != 96432) {
                if (iHashCode == 96784904 && strOptString.equals(strA04)) {
                    b10 = 1;
                }
            } else if (strOptString.equals(A04(26, 3, 57))) {
                b10 = 0;
            }
            if (b10 == 0) {
                return A01(c1059Xc, jSONObject, j10);
            }
            if (b10 != 1) {
                JSONObject jsonResponse = jSONObject.optJSONObject(strA04);
                if (jsonResponse != null) {
                    return A02(jsonResponse);
                }
            } else {
                return A03(jSONObject);
            }
        }
        return new C0708Jg(EnumC0707Jf.A04);
    }
}
