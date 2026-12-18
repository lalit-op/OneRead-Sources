package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class O9 {
    public static byte[] A03;
    public static String[] A04 = {"fp2CaqTj", "LAEvMYTNrmfm1C97qtviMkf2yRu1DYDl", "t6JdD3of0IxrOsKa9BA81q59Uli9AsT8", "gJC7p3UN", "wkhfqpsDh9pZ7alJINp4k3fYjwmP5ybd", "PXJ05dfTFyjTm8LhPchB38r6NC9RTsQv", "bBNwT5q5CTYqEWiLjNbWq9cYv9", "kUvPfRU87m3C3sqCb"};
    public final int A00;
    public final String A01;
    public final String A02;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{Field.PAGEREF, Field.GOTOBUTTON, Field.DDE, Field.DDE, 14, 6, 6, 4, 19, Field.SECTION, 122, 117, 118, 120, 113, Field.AUTONUMOUT, 96, 123, Field.AUTONUMOUT, 119, 102, 113, 117, 96, 113, Field.AUTONUMOUT, 117, 112, 112, 125, 96, 125, 123, 122, 117, 120, Field.ADDRESSBLOCK, 122, 114, 123, Field.AUTOTEXTLIST, Field.BIDIOUTLINE, 103, Field.HTMLCONTROL, 74, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, 76, Field.ADDIN, 78, Field.ADDRESSBLOCK, 103, 76, Field.SECTION, Field.NOTEREF, Field.ADDRESSBLOCK, 12, 9, Field.GOTOBUTTON, 11, 2, 31, 0, 12, 25, Field.GOTOBUTTON, 25, 20, 29, 8, 108, 105, 82, 127, 104, 124, 120, 104, 126, 121, 82, 100, 105, 116, 99, 124, 111, 107, 103, 97, 99, 21, 10, 7, 6, 12};
    }

    static {
        A03();
    }

    public O9(String str, String str2, int i10) {
        String strA01;
        this.A02 = str;
        this.A00 = i10;
        if (!TextUtils.isEmpty(str2)) {
            strA01 = A01(91, 5, 62);
        } else {
            strA01 = A01(86, 5, 91);
        }
        this.A01 = strA01;
    }

    private C04357t A00(String str) {
        C04357t c04357t = new C04357t(str);
        c04357t.A05(A02());
        c04357t.A03(1);
        return c04357t;
    }

    private JSONObject A02() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A01(56, 14, 48), this.A00);
            jSONObject.put(A01(70, 13, 80), this.A02);
            jSONObject.put(A01(40, 16, 101), this.A01);
        } catch (JSONException e4) {
            Log.w(A01(0, 9, 60), A01(9, 31, 73), e4);
        }
        return jSONObject;
    }

    public final void A04(int i10, String str) {
        C1058Xb sdkContext = C7M.A00();
        if (sdkContext != null) {
            InterfaceC04337r interfaceC04337rA07 = sdkContext.A07();
            String[] strArr = A04;
            if (strArr[2].charAt(28) == strArr[4].charAt(28)) {
                throw new RuntimeException();
            }
            A04[1] = "oo4WYpYrHyZLXSXdo0EivsHVHotPm1t3";
            interfaceC04337rA07.A9C(A01(83, 3, 77), i10, A00(str));
        }
    }
}
