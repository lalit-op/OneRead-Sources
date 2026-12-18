package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1L implements Serializable {
    public static byte[] A09 = null;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final long serialVersionUID = 8946536326456653736L;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 92);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A09 = new byte[]{Field.PAGEREF, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.AUTONUMOUT, Field.EQ, Field.AUTONUMOUT, 64, Field.ADVANCE, Field.INCLUDEPICTURE, 21, Field.INCLUDEPICTURE, 17, Field.SECTIONPAGES, Field.SECTION, 4, 30, 23, 30, 19, 30, Field.INCLUDETEXT, 82, 23, Field.FORMCHECKBOX, 23, Field.FORMTEXT, 23, Field.NOTEREF, 58, 127, 127, Field.DDE, 41, 33, 41, 127, 127, 59, Field.SYMBOL, Field.SYMBOL, Field.BARCODE, Field.AUTONUMOUT, Field.DDEAUTO, 5, Field.SYMBOL, Field.AUTONUMLGL, Field.AUTONUM, Field.AUTONUMLGL, Field.DATA, 110, 107, Field.FORMDROPDOWN, 111, 99, 96, 99, 126, Field.SYMBOL, Field.AUTONUMOUT, Field.BARCODE, 34, 4, 56, Field.AUTONUMOUT, Field.IMPORT, Field.AUTONUMOUT, 41, 13, 26, 15, Field.EQ, 13, 1, 2, 1, Field.NUMCHARS, 105, 126, 107, Field.DOCPROPERTY, 105, 101, 102, 101, 120, Field.DOCPROPERTY, 101, 124, 111, 120, Field.DOCPROPERTY, 103, 111, 110, 99, 107, 1, 22, 3, 61, 22, 7, 26, 22, 61, 1, 13, 14, 13, 16, 31, 8, 29, Field.QUOTE, 8, 25, 4, 8, Field.QUOTE, 31, 19, 16, 19, 14, Field.QUOTE, 19, 10, 25, 14, Field.QUOTE, 17, 25, 24, 21, 29, 43, Field.DDE, 58, 44, Field.EQ, 44, Field.AUTONUMOUT, 61, 7, 59, Field.IMPORT, Field.AUTONUMOUT, Field.IMPORT, 42, Field.FORMDROPDOWN, 78, Field.FORMDROPDOWN, Field.MERGESEQ, Field.SECTIONPAGES, 120, Field.INCLUDETEXT, Field.NOTEREF, Field.MERGESEQ, Field.NOTEREF, Field.DOCPROPERTY};
    }

    static {
        A03();
        A0A = Color.parseColor(A02(14, 7, ShapeTypes.RIBBON_2));
        A0B = Color.parseColor(A02(7, 7, 43));
        A0C = Color.parseColor(A02(21, 7, 45));
        String strA02 = A02(28, 9, 69);
        A0D = Color.parseColor(strA02);
        A0E = Color.parseColor(A02(0, 7, 90));
        A0F = Color.parseColor(strA02);
    }

    public C1L(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.A00 = i10;
        this.A01 = i11;
        this.A02 = i12;
        this.A03 = i13;
        this.A04 = i14;
        this.A05 = i15;
        this.A06 = i16;
        this.A07 = i17;
        this.A08 = i18;
    }

    public static int A00(@Nullable JSONObject jSONObject, String str, int i10) {
        if (jSONObject != null && jSONObject.has(str)) {
            return Color.parseColor(jSONObject.optString(str));
        }
        return i10;
    }

    public static C1L A01(@Nullable JSONObject jSONObject) {
        return new C1L(A00(jSONObject, A02(37, 12, 6), A0A), A00(jSONObject, A02(57, 10, 7), A0B), A00(jSONObject, A02(ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS, 14, 4), -16777216), A00(jSONObject, A02(49, 8, 80), A0C), A00(jSONObject, A02(67, 9, 50), A0D), A00(jSONObject, A02(76, 20, 86), -1), A00(jSONObject, A02(96, 14, 62), -1), A00(jSONObject, A02(110, 25, 32), A0F), A00(jSONObject, A02(ShapeTypes.FLOW_CHART_SORT, 11, ShapeTypes.RIBBON_2), -16777216));
    }

    public final int A04(boolean z10) {
        if (z10) {
            return -1;
        }
        return this.A00;
    }

    public final int A05(boolean z10) {
        if (z10) {
            return -1;
        }
        return this.A01;
    }

    public final int A06(boolean z10) {
        if (z10) {
            return -1;
        }
        return this.A02;
    }

    public final int A07(boolean z10) {
        return z10 ? A0E : this.A03;
    }

    public final int A08(boolean z10) {
        return z10 ? this.A05 : this.A04;
    }

    public final int A09(boolean z10) {
        return z10 ? this.A07 : this.A06;
    }

    public final int A0A(boolean z10) {
        if (z10) {
            return -1;
        }
        return this.A08;
    }
}
