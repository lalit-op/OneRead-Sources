package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1K, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1K {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{43, 41, 58, Field.IMPORT, 61, 59, Field.DDE, Field.AUTONUMOUT, -39, -54, -37, -36, -46, -41, -48, Field.DDEAUTO, 33, Field.NUMCHARS, 29, Field.FILLIN, 23, Field.DDE, 42, 36};
    }

    public static List<C1C> A01(JSONArray jSONArray, JSONObject jSONObject, C1059Xc c1059Xc, C1O c1o) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (i10 == 0) {
                    A03(jSONObject2, jSONObject);
                }
                C1C c1cA00 = C1C.A00(jSONObject2);
                c1o.A3C(c1cA00, jSONObject2);
                arrayList.add(c1cA00);
            } catch (JSONException e4) {
                c1059Xc.A07().A9C(A00(8, 7, 31), C04347s.A2A, new C04357t(e4));
            }
        }
        return arrayList;
    }

    public static void A03(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!next.equals(A00(15, 9, 110)) && !next.equals(A00(0, 8, ShapeTypes.LEFT_RIGHT_RIBBON)) && !jSONObject.has(next)) {
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
    }
}
