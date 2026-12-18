package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OT implements Runnable {
    public static byte[] A02;
    public final /* synthetic */ OX A00;
    public final /* synthetic */ String A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{108, 64, Field.LISTNUM, Field.INCLUDEPICTURE, Field.MERGESEQ, 15, Field.SECTION, 64, Field.HTMLCONTROL, 15, Field.SHAPE, 78, Field.ADDRESSBLOCK, Field.BIDIOUTLINE, 74, 15, Field.BIDIOUTLINE, 74, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, 74, Field.ADDRESSBLOCK, 15, Field.SECTIONPAGES, 74, Field.BIDIOUTLINE, Field.BIDIOUTLINE, 78, Field.NOTEREF, 74, 123, 76, 76, Field.ADDIN, 76, 30, 78, Field.SHAPE, 76, 77, Field.CONTROL, 80, Field.AUTOTEXTLIST, 30, 116, 109, 113, 112, 30, Field.CONTROL, 80, 30, 78, Field.ADDIN, 77, 74, 115, Field.HTMLCONTROL, 77, 77, Field.SHAPE, Field.AUTOTEXTLIST, Field.HTMLCONTROL, 30, 103, 115, 114, 110, 77, 99, 127, 32, 61, Field.EQ, Field.IMPORT, 36, 26, 33, 36, Field.EQ, 36, 108, 97, 104, 125, Field.NUMCHARS, 26};
    }

    public OT(OX ox, String str) {
        this.A00 = ox;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(this.A01);
                if (this.A00.A05.equals(jSONObject.optString(A00(64, 7, 47)))) {
                    this.A00.A0C(OV.A00(jSONObject.optString(A00(81, 4, 49))), jSONObject.optString(A00(71, 10, 108), A00(85, 2, 78)));
                } else {
                    this.A00.A04.A04(C04347s.A11, A00(0, 30, 6));
                }
            } catch (JSONException e4) {
                this.A00.A04.A04(C04347s.A15, A00(30, 34, 23) + e4.getMessage());
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
