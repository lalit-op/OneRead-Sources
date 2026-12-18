package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.Serializable;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1X implements Serializable {
    public static byte[] A0D = null;
    public static String[] A0E = {"U8UpqfD5GcCjHjfawFZje9GDKAZv", "HUavThSyJs21QkbQiVkA2MVijDNZ2nZM", "IARTRQxD0JaHLqaDLyMBN", "Hsg2CAAgFk1Vd6W6cseJD0UtB0g0pB8N", "UbckorOyb4FxR7xZ8GphAvSWlQBuZ4z3", "t3UgO82iTBj4Je3asj0XN1i1cbfA", "fleIFkN77EtPYIR4IZjCzdODP1NyIKiN", "OPDxW3mvsrdjNTdOIjiPk89aFloqol7I"};
    public static final C1Y A0F;
    public static final NB A0G;
    public static final long serialVersionUID = -5352540123250859603L;
    public String A00;
    public final int A01;
    public final int A02;
    public final C1Y A03;
    public final NB A04;
    public final String A05;
    public final String A06;
    public final String A07;

    @Nullable
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] ^ i12;
            if (A0E[6].charAt(18) == 'U') {
                throw new RuntimeException();
            }
            A0E[2] = "FjEz07QReKngvCKAACpwo";
            bArrCopyOfRange[i13] = (byte) (i14 ^ ShapeTypes.WEDGE_ROUND_RECT_CALLOUT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0D = new byte[]{124, 64, 77, Field.DOCPROPERTY, 12, 127, Field.HYPERLINK, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.TOA, 12, Field.HTMLCONTROL, Field.FILESIZE, 64, 64, 12, 77, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.INCLUDEPICTURE, Field.SECTION, 77, Field.HYPERLINK, Field.FILESIZE, Field.AUTOTEXT, 77, 64, 64, Field.DOCPROPERTY, 12, Field.INCLUDEPICTURE, Field.BIDIOUTLINE, Field.TOA, Field.SECTIONPAGES, 12, Field.FILESIZE, Field.SECTIONPAGES, 12, 119, Field.SHAPE, Field.TOA, Field.AUTOTEXT, Field.SHAPE, 113, Field.SHAPE, Field.SECTION, 118, 100, 114, 97, 119, 118, 119, Field.MACROBUTTON, Field.INCLUDEPICTURE, 127, 114, 106, 80, Field.SHAPE, Field.LISTNUM, 86, Field.ADDRESSBLOCK, Field.FORMCHECKBOX, 108, Field.FORMCHECKBOX, Field.BIDIOUTLINE, Field.HYPERLINK, 86, Field.ADDRESSBLOCK, 82, Field.FILESIZE, 111, 110, 103, 106, 114, Field.ADVANCE, 104, 103, 98, 104, 96, Field.ADVANCE, 127, 110, 115, 127, Field.AUTONUM, 61, Field.GOTOBUTTON, Field.EQ, Field.BARCODE, Field.AUTONUM, 12, Field.AUTONUM, 61, Field.IMPORT, 12, 48, Field.GOTOBUTTON, 33, Field.IMPORT, Field.INCLUDETEXT, Field.AUTOTEXT, 64, Field.INCLUDEPICTURE, 77, Field.INCLUDETEXT, 126, Field.NOTEREF, Field.AUTOTEXT, Field.DOCPROPERTY, Field.FORMDROPDOWN, 78, 126, Field.SECTIONPAGES, 64, Field.FORMDROPDOWN, Field.FILESIZE, 20, 22, 29, 22, 1, 26, 16, 44, 7, 22, 11, 7, 112, 119, 106, 109, 120, 119, 122, 124, Field.FORMTEXT, 112, 125, 34, Field.PAGEREF, Field.BARCODE, Field.SYMBOL, 36, 20, Field.DATA, 42, Field.SYMBOL, Field.GLOSSARY, 20, 34, Field.DATA, 36, Field.PAGEREF, 20, Field.USERADDRESS, Field.SYMBOL, Field.FILLIN, 112, 106, Field.FORMTEXT, 105, 117, 120, 96, 120, 123, 117, 124, Field.FORMTEXT, 107, 124, 116, 118, 109, 124, Field.FORMTEXT, 127, 118, 107, 116, 120, 109, Field.FORMDROPDOWN, 78, Field.DOCPROPERTY, Field.AUTOTEXTLIST, 82, Field.NOTEREF, Field.ADDRESSBLOCK, Field.NOTEREF, Field.DOCPROPERTY, Field.FORMDROPDOWN, 82, 56, 36, 41, Field.EQ, 41, 42, 36, Field.DDE, 23, 44, 41, 60, 41, Field.AUTONUMOUT, Field.AUTONUM, 33, Field.FILLIN, Field.PAGEREF, Field.FILLIN, 44, Field.DDE, 42, Field.QUOTE, Field.NUMWORDS, 41, 33, 48, 44, 43, 32, 2, 21, 7, 17, 2, 20, 21, 20, Field.GLOSSARY, 0, Field.NUMCHARS, 17, 9, Field.GLOSSARY, 4, 21, 8, 4, Field.CONTROL, Field.AUTOTEXT, 77, Field.ADVANCE, Field.ADVANCE, Field.FILESIZE, Field.FORMTEXT, Field.NOTEREF, Field.SECTION, 123, Field.CONTROL, Field.SECTION, Field.FORMCHECKBOX, Field.MERGESEQ, 74, 64, Field.CONTROL, 101, 126, 99, 123, 121, 96, 96, 113, 114, 124, 117, Field.AUTOTEXT, 99, 117, 115, 127, 126, 116, 99, Field.MERGESEQ, 76, Field.CONTROL, 1, 19, 20, 41, 0, 31, 19, 1, 41, 2, 31, Field.NUMWORDS, 19, 25, 3, 2, 41, 31, 24, 41, Field.NUMWORDS, 31, 26, 26, 31, 5, 19, 21, 25, 24, 18, 5};
    }

    static {
        A06();
        A0G = NB.A05;
        A0F = C1Y.A03;
    }

    public C1X(String str, String str2, int i10, String str3, String str4, NB nb2, int i11, boolean z10, boolean z11, C1Y c1y, boolean z12, String str5) {
        if (z12) {
            this.A08 = UUID.randomUUID().toString();
            Uri uri = KT.A00(str).buildUpon().appendQueryParameter(A03(ShapeTypes.FLOW_CHART_PROCESS, 11, 111), this.A08).appendQueryParameter(A03(58, 12, 69), str5).build();
            this.A07 = uri.toString();
        } else {
            this.A07 = str;
            this.A08 = null;
        }
        this.A06 = str2;
        this.A01 = i10;
        this.A09 = str3;
        this.A05 = str4;
        this.A04 = nb2;
        this.A02 = i11;
        this.A0B = z10;
        this.A0A = z11;
        this.A03 = c1y;
        this.A0C = z12;
    }

    public static int A00(JSONObject jSONObject) {
        String strA03 = A03(246, 17, 82);
        if (jSONObject.has(strA03)) {
            return jSONObject.optInt(strA03);
        }
        return jSONObject.optInt(A03(263, 19, 102), 0);
    }

    @Nullable
    public static C1X A01(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(198, 13, 62));
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        C1Y precachingMethod = C1Y.A00(jSONObjectOptJSONObject.optString(A03(211, 17, 50), A0F.name()));
        return new C1X(jSONObjectOptJSONObject.optString(A03(282, 3, 72)), jSONObjectOptJSONObject.optString(A03(ShapeTypes.FLOW_CHART_CONNECTOR, 19, 61)), A00(jSONObject), A05(jSONObjectOptJSONObject), A04(jSONObjectOptJSONObject), A02(jSONObjectOptJSONObject), jSONObjectOptJSONObject.optInt(A03(285, 32, 0), 5000), jSONObjectOptJSONObject.optBoolean(A03(103, 17, 87), true), jSONObjectOptJSONObject.optBoolean(A03(88, 15, 37)), precachingMethod, jSONObjectOptJSONObject.optBoolean(A03(ShapeTypes.ACTION_BUTTON_HOME, 25, 111)), jSONObject.optString(A03(70, 2, 71)));
    }

    public static NB A02(JSONObject jSONObject) {
        int orientation = jSONObject.optInt(A03(ShapeTypes.CHART_PLUS, 11, 74), A0G.A03());
        return NB.A00(orientation);
    }

    public static String A04(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(ShapeTypes.CLOUD_CALLOUT, 12, 5));
        String strA03 = A03(0, 45, 90);
        return jSONObjectOptJSONObject == null ? strA03 : jSONObjectOptJSONObject.optString(A03(72, 16, ShapeTypes.ELLIPSE_RIBBON_2), strA03);
    }

    public static String A05(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(ShapeTypes.CLOUD_CALLOUT, 12, 5));
        String strA03 = A03(45, 13, 101);
        return jSONObjectOptJSONObject == null ? strA03 : jSONObjectOptJSONObject.optString(A03(228, 18, 6), strA03);
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        return this.A02;
    }

    public final C1Y A09() {
        return this.A03;
    }

    public final NB A0A() {
        return this.A04;
    }

    public final String A0B() {
        return this.A00;
    }

    public final String A0C() {
        return this.A05;
    }

    public final String A0D() {
        return this.A06;
    }

    public final String A0E() {
        return this.A07;
    }

    @Nullable
    public final String A0F() {
        return this.A08;
    }

    public final String A0G() {
        return this.A09;
    }

    public final void A0H(String str) {
        this.A00 = str;
    }

    public final boolean A0I() {
        return this.A0B;
    }

    public final boolean A0J() {
        return this.A0C;
    }
}
