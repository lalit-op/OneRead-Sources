package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1122Zq extends C1B implements Serializable {
    public static byte[] A06 = null;
    public static String[] A07 = {"Y1a5U13ty71QFnyeZB3YxisAAvg7l3fM", "vP", "roZ2Db2w31DgWTY1oGehTdyGNewX8eXS", "I2NTYMYLYsNyCs0logd6ULXXnbjyHCad", "3brQnbpmNBxYuH5lF741sBi9dGi0pOZr", "3fAMLw4w5Yud0wL2utfDbR4mKZlWQuB2", "wSrWvvXZ9ekOd4qM7VWdouqMZx6NVgDc", "r9"};
    public static final long serialVersionUID = 3751287062553772011L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final String A04 = UUID.randomUUID().toString();
    public final List<C0599Eu> A05;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A07;
            if (strArr[1].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[0] = "ksKrUe0otL7CQDvNz8iG7T5OcxZuVq1Y";
            strArr2[4] = "xaZ8PqWmutKQFInRkVw3BesrM2XhV7TN";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 107);
            i13++;
        }
    }

    public static void A04() {
        A06 = new byte[]{-17, -14, 1, -7, -2, -9, -1, 4, -11, 6, -9, 8, -9, 3, 9, Field.FORMTEXT, Field.MERGESEQ, Field.INCLUDETEXT, 76, Field.ADDIN, Field.NOTEREF, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.INCLUDETEXT, Field.FORMCHECKBOX, 86, Field.SECTIONPAGES, Field.FORMTEXT, 82, Field.HYPERLINK, Field.ADDIN, Field.CONTROL, 76, Field.ADDIN, 74, 82, Field.CONTROL, 78, 77, Field.NOTEREF, 74, 77, Field.BIDIOUTLINE, Field.NOTEREF, 86, 74, 97, Field.NOTEREF, 77, Field.GREETINGLINE, Field.HTMLCONTROL, 74, Field.ADDRESSBLOCK, 82, Field.HYPERLINK, Field.CONTROL, 74, Field.AUTOTEXT, Field.NOTEREF, 80, Field.DOCPROPERTY, 76, Field.MERGESEQ, Field.FORMTEXT, Field.NOTEREF, Field.MERGESEQ, Field.LISTNUM, Field.FORMTEXT, Field.ADDRESSBLOCK, Field.NOTEREF, Field.AUTOTEXTLIST, 80, 76, Field.DOCPROPERTY, Field.HTMLCONTROL, -38, -29, -39, -44, -40, -42, -25, -39, -44, -42, -22, -23, -28, -44, -40, -31, -28, -24, -38, -44, -23, -34, -30, -38};
    }

    static {
        A04();
    }

    public C1122Zq(List<C0599Eu> list) {
        this.A05 = list;
    }

    public static C1122Zq A02(JSONObject jSONObject, C1059Xc c1059Xc) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray(A03(0, 3, 35));
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            arrayList.add(C0599Eu.A02(jSONArray.getJSONObject(i10), c1059Xc));
        }
        C1122Zq c1122Zq = new C1122Zq(arrayList);
        JSONObject jSONObject2 = jSONObject.getJSONObject(A03(3, 12, 43));
        c1122Zq.A01 = jSONObject2.optInt(A03(15, 17, ShapeTypes.CLOUD_CALLOUT), arrayList.size());
        c1122Zq.A03 = jSONObject2.optInt(A03(32, 24, ShapeTypes.LEFT_RIGHT_RIBBON), 0);
        c1122Zq.A02 = jSONObject2.optInt(A03(75, 24, 10), 0);
        c1122Zq.A00 = jSONObject2.optInt(A03(56, 19, ShapeTypes.ELLIPSE_RIBBON), 2);
        c1122Zq.A0U(jSONObject2);
        return c1122Zq;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0C() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.C1B
    public final int A0D() {
        return this.A03 + this.A02;
    }

    public final int A0b() {
        return this.A00;
    }

    public final int A0c() {
        return this.A01;
    }

    public final int A0d() {
        return this.A02;
    }

    public final C0599Eu A0e(int i10) {
        return this.A05.get(i10);
    }

    public final String A0f() {
        return this.A04;
    }

    public final void A0g(int i10) {
        this.A05.remove(i10);
        this.A01--;
    }

    public final boolean A0h() {
        return this.A00 == 0;
    }
}
