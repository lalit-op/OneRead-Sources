package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.RewardData;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C1B implements Serializable {
    public static byte[] A0H = null;
    public static final long serialVersionUID = -8352540727250859603L;
    public int A01;
    public long A02;
    public RewardData A03;
    public String A04;

    @Nullable
    public String A05;

    @Nullable
    public String A06;
    public String A07;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final int A0G;
    public String A08 = A01(0, 0, 100);
    public int A00 = 200;

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0H = new byte[]{111, 109, 126, 99, 121, 127, 105, 96, 42, 33, Field.DATA, 32, Field.FILLIN, 22, Field.SYMBOL, Field.DATA, 59, Field.DATA, 36, 58, 43, Field.FILLIN, Field.PAGEREF, 102, Field.DDEAUTO, 41, 43, Field.DDE, 42, Field.FILLIN, Field.FILLIN, Field.QUOTE, 102, 41, 44, 59, 102, 33, Field.ASK, 60, Field.DDE, 58, 59, 60, 33, 60, 33, 41, 36, 102, 43, 36, 33, 43, Field.QUOTE, Field.DDE, 44, 98, 117, 106, Field.AUTOTEXTLIST, 110, 111, 98, 99, Field.AUTOTEXTLIST, 104, 103, 112, 111, 97, 103, 114, 111, 105, 104, Field.AUTOTEXTLIST, 99, 104, 103, 100, 106, 99, 98, 2, 21, 10, Field.SYMBOL, 14, 21, Field.SYMBOL, 3, 8, 7, 4, 10, 3, 2, Field.CONTROL, 64, Field.SHAPE, 108, Field.HTMLCONTROL, 74, Field.ADDIN, Field.SECTION, Field.LISTNUM, Field.CONTROL, 108, 86, Field.ADDRESSBLOCK, 82, Field.ADDIN, Field.SHAPE, 86, Field.CONTROL, 113, 108, 123, 116, 120, 124, 118, 74, 102, 113, 126, 74, 121, 116, 108, 112, 103, 74, 125, 97, 120, 121, 74, 96, 103, 121, Field.CONTROL, Field.BIDIOUTLINE, Field.ADDIN, 64, Field.MERGESEQ, Field.SECTIONPAGES, Field.FORMTEXT, Field.CONTROL, 86, 109, Field.ADDIN, Field.SECTIONPAGES, Field.SHAPE, Field.GREETINGLINE, Field.AUTOTEXTLIST, Field.INCLUDEPICTURE, 82, Field.FILESIZE, Field.INCLUDETEXT, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.GREETINGLINE, 86, Field.HTMLCONTROL, 15, 0, 21, 8, 23, 4, 97, 118, 98, 102, 118, 96, 103, 76, 122, 119, 48, Field.FILLIN, Field.AUTONUMLGL, Field.QUOTE, 48, Field.ASK, Field.FILLIN, Field.ASK, 29, Field.AUTONUMOUT, 43, Field.ASK, Field.FILLIN, Field.DDE, Field.ADDIN, 78, Field.SECTIONPAGES, 80, Field.FORMTEXT, Field.FILESIZE, 78, Field.MERGESEQ, 78, Field.FORMDROPDOWN, Field.GREETINGLINE, 120, Field.INCLUDETEXT, Field.AUTOTEXT, Field.SECTIONPAGES, Field.INCLUDETEXT, 76, 120, 78, Field.TOA, 78, Field.FORMDROPDOWN, 78, Field.FORMTEXT, Field.MERGESEQ, 120, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.MERGESEQ, Field.FORMTEXT, Field.GREETINGLINE, 32, Field.BARCODE, Field.MACROBUTTON, 33, Field.IMPORT, Field.AUTONUMOUT, Field.BARCODE, 58, Field.BARCODE, 34, Field.GLOSSARY, 9, Field.AUTONUMLGL, Field.USERADDRESS, Field.MACROBUTTON, Field.AUTONUMLGL, 61, 9, Field.BARCODE, 56, 34, Field.MACROBUTTON, 36, 32, Field.IMPORT, 58};
    }

    public abstract int A0C();

    public abstract int A0D();

    public static C1B A00(JSONObject jSONObject, C1059Xc c1059Xc) {
        boolean zHas = jSONObject.has(A01(8, 12, ShapeTypes.BORDER_CALLOUT_3));
        boolean z10 = false;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A01(0, 8, 52));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            z10 = true;
        }
        C1B c1bA02 = null;
        if (zHas) {
            try {
                c1bA02 = C1122Zq.A02(jSONObject, c1059Xc);
            } catch (JSONException e4) {
                e4.printStackTrace();
            }
        }
        if (c1bA02 == null) {
            zHas = false;
            c1bA02 = C0599Eu.A02(jSONObject, c1059Xc);
        }
        c1bA02.A09(zHas);
        c1bA02.A08(z10);
        return c1bA02;
    }

    private void A03(int i10) {
        this.A01 = i10;
    }

    private void A04(String str) {
        this.A04 = str;
    }

    private void A05(@Nullable String str) {
        this.A05 = str;
    }

    private void A06(String str) {
        this.A09 = str;
    }

    private void A07(JSONObject jSONObject) {
        this.A08 = jSONObject.toString();
    }

    private final void A08(boolean z10) {
        this.A0E = z10;
    }

    private final void A09(boolean z10) {
        this.A0F = z10;
    }

    public final int A0A() {
        return this.A01;
    }

    public final int A0B() {
        return this.A0G;
    }

    public final long A0E() {
        return this.A02;
    }

    @Nullable
    public final RewardData A0F() {
        return this.A03;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final String A0G() {
        byte b10;
        String str = this.A07;
        int iHashCode = str.hashCode();
        if (iHashCode != -1364000502) {
            if (iHashCode != -1052618729) {
                if (iHashCode == 604727084 && str.equals(A01(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 12, 15))) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals(A01(ShapeTypes.ACTION_BUTTON_END, 6, 89))) {
                b10 = 2;
            } else {
                b10 = -1;
            }
        } else if (str.equals(A01(ShapeTypes.SQUARE_TABS, 14, ShapeTypes.RIBBON))) {
            b10 = 1;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            return A01(20, 37, ShapeTypes.BORDER_CALLOUT_2);
        }
        if (b10 == 1) {
            return PN.A04.A02();
        }
        if (b10 != 2) {
            return A01(0, 0, 100);
        }
        return PM.A03.A02();
    }

    public final String A0H() {
        return this.A04;
    }

    @Nullable
    public final String A0I() {
        return this.A05;
    }

    @Nullable
    public final String A0J() {
        return this.A06;
    }

    public final String A0K() {
        return this.A07;
    }

    public final String A0L() {
        return this.A09;
    }

    public final String A0M() {
        return this.A0A;
    }

    public final JSONObject A0N() {
        try {
            return new JSONObject(this.A08);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public final void A0O(int i10) {
        this.A00 = i10;
    }

    public final void A0P(long j10) {
        this.A02 = j10;
    }

    public final void A0Q(RewardData rewardData) {
        this.A03 = rewardData;
    }

    public final void A0R(@Nullable String str) {
        this.A06 = str;
    }

    public final void A0S(String str) {
        this.A07 = str;
    }

    public final void A0T(String str) {
        this.A0A = str;
    }

    public final void A0U(JSONObject jSONObject) {
        String strA01 = A01(0, 0, 100);
        A06(jSONObject.optString(A01(ShapeTypes.GEAR_6, 10, 43), strA01));
        A05(jSONObject.optString(A01(ShapeTypes.FLOW_CHART_MANUAL_OPERATION, 13, 10)));
        A07(jSONObject);
        A03(jSONObject.optInt(A01(197, 31, 31), 0));
        A0O(jSONObject.optInt(A01(228, 26, 110), 1000));
        A04(jSONObject.optString(A01(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 26, 45), strA01));
        this.A0C = jSONObject.optBoolean(A01(84, 14, 94));
        this.A0D = jSONObject.optBoolean(A01(98, 18, 11));
        this.A0B = jSONObject.optBoolean(A01(57, 27, 62), true);
    }

    public final boolean A0V() {
        return this.A0C;
    }

    public final boolean A0W() {
        return this.A0D;
    }

    public final boolean A0X() {
        return this.A0B;
    }

    public final boolean A0Y() {
        return this.A0E;
    }

    public final boolean A0Z() {
        return this.A0F;
    }

    public final boolean A0a() {
        return Build.VERSION.SDK_INT >= 21 && !TextUtils.isEmpty(A0H());
    }
}
