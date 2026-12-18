package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.gms.common.api.a;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1C implements Serializable {
    public static byte[] A0A = null;
    public static String[] A0B = {"R5DeYR6FKIddoQ1tNFb4QO1F3D7YHRG7", "hniB1BSXMiqlCD6U", "jhH7rQZzgqsha0FGspkq8z1DrJIjsBJk", "lw6F7y1SoSoTAEcdzLyYaN1xEC1Q2oWX", "ic1GHkKPsX6vyCRQCqNODZsBJ", "Aw8qdmnq9PbtDTR9ez9n3jUjtBry3vCr", "3as5zHbOptZ96SzIdP7nSqOic", "mvWErpvjRXL0vWcjCyiUNQO7TD5zouZh"};
    public static final long serialVersionUID = 85021702336014823L;
    public C1E A00;
    public C1F A01;
    public C1J A02;
    public C1M A03;
    public C1N A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 58);
            String[] strArr = A0B;
            if (strArr[3].charAt(22) != strArr[0].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[2] = "LXXQrjhAH5CnLq5fKQjRUnrA3R85ks8i";
            strArr2[7] = "Vzc9rcIkwZ9oA3QEo9fi0aCOPKhgVZjz";
            bArrCopyOfRange[i13] = b10;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0A = new byte[]{61, 0, Field.ADVANCE, 3, 29, 24, 24, Field.ADVANCE, 21, 1, 0, Field.NUMWORDS, 25, 21, 0, 29, 23, 21, 24, 24, 13, Field.ADVANCE, Field.NUMWORDS, 4, 17, 26, Field.ADVANCE, 29, 26, Field.ADVANCE, Field.GLOSSARY, 7, 17, 23, 7, 41, 7, 116, 113, 74, 118, 103, 112, 116, 97, 124, 99, 112, 74, 97, 108, 101, 112, 117, 120, 115, 110, 15, 24, 25, 25, 2, 3, Field.GOTOBUTTON, 4, 14, 2, 3, 23, 21, 24, 24, 43, 0, Field.NUMWORDS, 43, 21, 23, 0, 29, Field.NUMWORDS, 26, 1, 3, 22, 7, 5, 13, 16, Field.NUMWORDS, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, Field.ADVANCE, Field.AUTOTEXTLIST, Field.SECTION, 103, Field.HTMLCONTROL, Field.ADVANCE, Field.ADDIN, Field.HTMLCONTROL, Field.FORMDROPDOWN, 103, 76, Field.ADDRESSBLOCK, 64, 76, Field.CONTROL, 86, 64, Field.FORMCHECKBOX, Field.LISTNUM, Field.ADDRESSBLOCK, 82, Field.FORMCHECKBOX, Field.LISTNUM, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 108, Field.FORMCHECKBOX, Field.LISTNUM, Field.FORMCHECKBOX, Field.SHAPE, 86, 56, Field.MACROBUTTON, Field.SYMBOL, 2, Field.USERADDRESS, 60, Field.GLOSSARY, Field.SYMBOL, 2, 59, Field.GOTOBUTTON, Field.GLOSSARY, Field.USERADDRESS, 56, 2, 43, Field.AUTONUMOUT, 56, 42, 2, 41, Field.AUTONUMOUT, 48, 56, 74, Field.SECTION, Field.MERGESEQ, 112, 76, 78, Field.ADDRESSBLOCK, Field.MERGESEQ, 112, Field.FORMTEXT, Field.SECTIONPAGES, 78, Field.NOTEREF, 74, Field.BIDIOUTLINE, 82, 86, Field.DOCPROPERTY, 80, 107, Field.CONTROL, Field.HTMLCONTROL, Field.AUTOTEXTLIST, Field.AUTOTEXTLIST, Field.DOCPROPERTY, Field.LISTNUM, 80, 44, Field.DDEAUTO, Field.PAGEREF, Field.DDEAUTO, Field.SYMBOL, 34, Field.DATA, 20, Field.BARCODE, Field.DDEAUTO, Field.MACROBUTTON, Field.BARCODE, 6, 11, 7, 9, 6, 26, 64, Field.INCLUDETEXT, Field.NOTEREF, 78, 76, 60, Field.ASK, 10, Field.FILLIN, 48, 34, Field.AUTONUMOUT, Field.FILLIN, Field.EQ, 48, Field.EQ, 10, Field.AUTONUMOUT, Field.EQ, 31, 5, 41, 0, 31, 18, 19, 25, 41, 23, 3, 18, 31, 25, 41, Field.NUMWORDS, 3, 2, 19, 18, Field.TOA, Field.FORMDROPDOWN, 127, Field.CONTROL, Field.SECTION, Field.ADVANCE, Field.INCLUDEPICTURE, Field.NOTEREF, 127, Field.SECTION, 78, Field.INCLUDETEXT, 127, Field.SECTIONPAGES, 82, Field.AUTOTEXT, Field.CONTROL, Field.FORMDROPDOWN, Field.FILESIZE, 43, 56, Field.DDE, 48, Field.IMPORT, Field.USERADDRESS, 6, 58, Field.AUTONUM, 44, Field.IMPORT, Field.DDE, Field.GLOSSARY, 60, 41, Field.AUTONUMOUT, Field.MACROBUTTON, 58, 2, 43, 60, Field.EQ, Field.DATA, 56, Field.INCLUDEPICTURE, Field.DOCPROPERTY, Field.FORMDROPDOWN, Field.SHAPE, Field.GREETINGLINE, Field.ADVANCE, Field.INCLUDEPICTURE, 111, 86, Field.SHAPE, Field.SECTIONPAGES, 111, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.FORMCHECKBOX, Field.ADDIN, Field.SECTIONPAGES, Field.ADVANCE, 9, 18, 21, 13, Field.PAGEREF, 31, 20, 30, Field.PAGEREF, 25, Field.NUMWORDS, 8, 30, 43, 48, Field.IMPORT, Field.GLOSSARY, 7, 61, 32, Field.EQ, 44, 7, 44, 42, Field.SYMBOL, Field.AUTONUM, 43, Field.EQ, 44, Field.EQ, Field.IMPORT, Field.AUTONUM, 48, 43, 44, Field.AUTONUMOUT, Field.NUMCHARS, 42, Field.DDE, Field.IMPORT, Field.EQ, 44, Field.NUMCHARS, Field.IMPORT, Field.EQ, 34, Field.DDE, 48, 42, Field.IMPORT, 42, 44, Field.DDE, Field.FORMCHECKBOX, Field.SHAPE, Field.ADDRESSBLOCK, Field.INCLUDETEXT, 107, Field.DOCPROPERTY, Field.LISTNUM, 80, 107, Field.HYPERLINK, Field.HTMLCONTROL, Field.FORMCHECKBOX, Field.ADDIN, 107, Field.FORMTEXT, Field.ADDIN, Field.INCLUDEPICTURE, Field.DOCPROPERTY, Field.FORMTEXT, 80, 105, 113, 115, 106, 106, 123, 120, 118, 127, Field.FILESIZE, 105, 127, 121, 117, 116, 126, 105, Field.FORMTEXT, Field.LISTNUM, 86, Field.BIDIOUTLINE, Field.ADVANCE, Field.AUTOTEXTLIST, 106, 86, Field.LISTNUM, Field.HTMLCONTROL, Field.SECTION, 80, 77, Field.SECTION, Field.AUTONUMOUT, Field.GOTOBUTTON, Field.PAGEREF, Field.MACROBUTTON, Field.DDEAUTO, Field.MACROBUTTON, 43, 34, 76, Field.ADDIN, 76, Field.ADVANCE, Field.ADDRESSBLOCK, 117, 110, 115, 107, 105, 112, 112, 97, 98, 108, 101, Field.SHAPE, 115, 101, 99, 111, 110, 100, 115, Field.FILLIN, 32, Field.USERADDRESS, 118, 105, 100, 101, 111, Field.SHAPE, 97, 117, 116, 111, 112, 108, 97, 121, Field.SHAPE, 101, 110, 97, 98, 108, 101, 100, 36, 59, Field.AUTONUM, Field.IMPORT, 61, 13, Field.AUTONUM, Field.FILLIN, 32, Field.MACROBUTTON, Field.ASK, 59, 61, 60, 13, 33, Field.IMPORT, Field.EQ, 113, 110, 99, 98, 104, Field.HYPERLINK, 119, 117, 98, 107, 104, 102, 99, Field.HYPERLINK, 116, 110, 125, 98, Field.HYPERLINK, 101, 126, 115, 98, 116, Field.AUTOTEXTLIST, Field.FORMTEXT, Field.MERGESEQ, 74, 64, 112, Field.LISTNUM, Field.ADDRESSBLOCK, Field.INCLUDEPICTURE, 80, 78, Field.INCLUDEPICTURE, Field.FORMDROPDOWN, Field.AUTOTEXT};
    }

    static {
        A03();
    }

    public static C1C A00(JSONObject jSONObject) {
        int iOptInt;
        C1C c1c = new C1C();
        c1c.A06(new C1I().A0H(jSONObject.optString(A01(405, 5, 2))).A0G(jSONObject.optString(A01(397, 8, ShapeTypes.ELLIPSE_RIBBON_2))).A0B(jSONObject.optString(A01(53, 4, 45))).A0F(jSONObject.optString(A01(383, 14, 15))).A0E(jSONObject.optString(A01(262, 12, 103))).A0D(jSONObject.optString(A01(250, 12, 99))).A09(jSONObject.optString(A01(37, 16, 47))).A0A(jSONObject.optString(A01(82, 8, 88))).A0C(jSONObject.optString(A01(106, 17, 9))).A0I());
        c1c.A07(new C1M(jSONObject.optString(A01(ShapeTypes.ACTION_BUTTON_HOME, 12, 14)), jSONObject.optString(A01(68, 14, 78)), jSONObject.optJSONObject(A01(57, 11, 87)), jSONObject.optString(A02(jSONObject))));
        String strA01 = A01(410, 19, 58);
        if (jSONObject.optInt(strA01, -1) == -1) {
            if (A0B[1].length() == 16) {
                A0B[5] = "m0SNHJxvul7tSRvrfYkKg9k0pQQtrIDe";
                iOptInt = jSONObject.optInt(A01(366, 17, 32), -1);
            }
            throw new RuntimeException();
        }
        iOptInt = jSONObject.optInt(strA01, -1);
        C1E c1eA0I = new C1E().A0K(jSONObject.optString(A01(496, 9, 21))).A0H(jSONObject.optLong(A01(472, 24, 61), -1L)).A0F(iOptInt).A0E(jSONObject.optInt(A01(274, 18, 10), a.d.API_PRIORITY_OTHER)).A0I(C1X.A01(jSONObject));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(192, 5, 19));
        if (jSONObjectOptJSONObject != null) {
            C1E c1eA0D = c1eA0I.A0J(jSONObjectOptJSONObject.optString(A01(429, 3, 104))).A0D(jSONObjectOptJSONObject.optInt(A01(505, 5, 29)));
            int unskippableSeconds = A0B[1].length();
            if (unskippableSeconds == 16) {
                A0B[5] = "WsiHjZ6Ab9OhwgLQk07kFOW3FmkdrPnz";
                c1eA0D.A0C(jSONObjectOptJSONObject.optInt(A01(ShapeTypes.CHART_STAR, 6, 84)));
            }
            throw new RuntimeException();
        }
        c1c.A04(c1eA0I);
        c1c.A0C(jSONObject.optBoolean(A01(325, 21, ShapeTypes.CLOUD)));
        c1c.A08(new C1N(C0740Kq.A04(jSONObject.optJSONArray(A01(ShapeTypes.FLOW_CHART_OR, 15, 21))), jSONObject.optLong(A01(ShapeTypes.RIBBON_2, 24, 103), 0L)));
        c1c.A09(jSONObject.optBoolean(A01(231, 19, 26)));
        return c1c;
    }

    public static String A02(JSONObject jSONObject) {
        String strA01 = A01(90, 16, 2);
        String strA02 = A01(0, 37, 78);
        String strOptString = jSONObject.optString(strA01, strA02);
        if (strOptString.equals(strA02)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(ShapeTypes.GEAR_9, 12, ShapeTypes.BORDER_CALLOUT_3));
            if (jSONObjectOptJSONObject != null) {
                strA02 = jSONObjectOptJSONObject.optString(strA01, strA02);
            }
            return strA02;
        }
        return strOptString;
    }

    private void A04(C1E c1e) {
        this.A00 = c1e;
    }

    private final void A05(C1F c1f) {
        this.A01 = c1f;
    }

    private final void A06(C1J c1j) {
        this.A02 = c1j;
    }

    private final void A07(C1M c1m) {
        this.A03 = c1m;
    }

    private final void A08(C1N c1n) {
        this.A04 = c1n;
    }

    private final void A09(boolean z10) {
        this.A06 = z10;
    }

    private final void A0A(boolean z10) {
        this.A07 = z10;
    }

    private final void A0B(boolean z10) {
        this.A08 = z10;
    }

    private final void A0C(boolean z10) {
        this.A09 = z10;
    }

    public final C1F A0D() {
        return this.A01;
    }

    public final C1J A0E() {
        return this.A02;
    }

    public final C1M A0F() {
        return this.A03;
    }

    public final C1N A0G() {
        return this.A04;
    }

    public final void A0H(JSONObject jSONObject) {
        A05(this.A00.A0O());
    }

    public final void A0I(JSONObject jSONObject) {
        this.A00.A0M(jSONObject.optBoolean(A01(432, 22, 58)));
        this.A00.A0L(jSONObject.optBoolean(A01(211, 20, 76), true));
        A05(this.A00.A0O());
        A0L(jSONObject.optBoolean(A01(197, 14, 111)));
        A0A(jSONObject.optBoolean(A01(292, 13, 64)));
        A0B(jSONObject.optBoolean(A01(305, 20, 98)));
    }

    public final void A0J(JSONObject jSONObject) {
        this.A00.A0L(jSONObject.optBoolean(A01(211, 20, 76), true));
        A05(this.A00.A0O());
    }

    public final void A0K(JSONObject jSONObject) {
        this.A00.A0G(jSONObject.optInt(A01(454, 18, 104)));
        this.A00.A0L(jSONObject.optBoolean(A01(211, 20, 76), true));
        this.A00.A0N(jSONObject.optBoolean(A01(346, 20, 14), false));
        A05(this.A00.A0O());
        A0A(jSONObject.optBoolean(A01(292, 13, 64)));
    }

    public final void A0L(boolean z10) {
        this.A05 = z10;
    }

    public final boolean A0M() {
        return this.A05;
    }

    public final boolean A0N() {
        return this.A06;
    }

    public final boolean A0O() {
        return this.A07;
    }

    public final boolean A0P() {
        return this.A09;
    }
}
