package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1124Zs extends C1B implements Serializable {
    public static JSONObject A0D = null;
    public static byte[] A0E = null;
    public static String[] A0F = {"1gqRR9im7tmNjhPy8NnQpjCX4rd8Ielc", "ZkOx7RNEMabKvQ7fgN15WIbWDw11JZFu", "ifeh8sROmLFDdOYqa0sy0eFfj5RHH1gU", "fnDzwAhU6GMUs0cCq2fTQuWEzv5lBJki", "OVtNfYqIZ80xqW4zrHdkYxbTKYgYXHc", "chIpxbYwiAOd1RIHlv8aEwW7ihQHRwI", "GnSiEcQE", "uApEYGhuY9oy1RN675k2bDQ9FUD4oA7y"};
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public AnonymousClass18 A05;
    public C1S A06;
    public C1V A07;
    public C02741b A08;
    public String A09;
    public final List<C1C> A0B;
    public boolean A0A = false;
    public final Map<String, String> A0C = new HashMap();

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        String[] strArr = A0F;
        if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
            throw new RuntimeException();
        }
        A0F[5] = "bfB1pGz3pHLReaUGKuLSmGsyYLYBAtW";
        A0E = new byte[]{Field.DATA, Field.DDE, 22, 42, 33, Field.ASK, 32, 42, 44, 58, 22, Field.PAGEREF, 32, Field.FILLIN, 34, 22, 60, 59, Field.PAGEREF, 118, 121, Field.NOTEREF, 123, 120, 112, 120, Field.NOTEREF, 99, 110, 103, 114, Field.ADDIN, Field.FILESIZE, Field.INCLUDETEXT, Field.SHAPE, Field.FORMDROPDOWN, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, Field.FORMDROPDOWN, Field.HTMLCONTROL, 111, Field.FORMDROPDOWN, Field.SHAPE, Field.FILESIZE, Field.GREETINGLINE, Field.INCLUDETEXT, Field.ADVANCE, Field.SHAPE, Field.FORMCHECKBOX, Field.GREETINGLINE, 111, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.ADDRESSBLOCK, Field.DOCPROPERTY, Field.AUTOTEXTLIST, 77, 76, Field.CONTROL, Field.HTMLCONTROL, Field.ADVANCE, Field.ADDIN, Field.HTMLCONTROL, Field.FORMDROPDOWN, 103, Field.HTMLCONTROL, 76, Field.AUTOTEXTLIST, 103, 76, Field.ADDIN, Field.DOCPROPERTY, Field.ADDRESSBLOCK, Field.PAGEREF, Field.EQ, 48, 43, Field.FILLIN, Field.DATA, Field.DDE, Field.FILLIN, Field.GLOSSARY, Field.NUMWORDS, 34, Field.DATA, Field.PAGEREF, Field.GOTOBUTTON, 43, Field.AUTONUM, 0, 2, 0, 11, 6, 60, 2, 16, 16, 6, 23, 16, 34, 32, Field.MACROBUTTON, Field.DDEAUTO, Field.AUTONUMOUT, Field.GOTOBUTTON, 36, Field.DDE, 9, 2, 11, 3, 4, Field.AUTONUMLGL, 11, 14, 25, Field.AUTONUMLGL, 12, 24, 15, Field.NUMWORDS, 31, 15, 4, 9, 19, 102, 106, 104, 43, 99, 100, 102, 96, 103, 106, 106, 110, 43, 100, 97, 118, 43, 108, 107, 113, 96, 119, 118, 113, 108, 113, 108, 100, 105, 43, 99, 108, 107, 108, 118, 109, Field.LISTNUM, 100, 102, 113, 108, 115, 108, 113, 124, Field.ADDIN, Field.FORMTEXT, Field.QUOTE, Field.AUTONUMOUT, 43, 24, Field.ASK, Field.IMPORT, Field.IMPORT, 24, Field.PAGEREF, Field.DATA, Field.GOTOBUTTON, 41, Field.QUOTE, 24, Field.GOTOBUTTON, Field.AUTONUMLGL, 43, Field.AUTONUMOUT, Field.ADDRESSBLOCK, Field.CONTROL, Field.HTMLCONTROL, Field.LISTNUM, 10, 13, 23, 6, 17, 16, 23, 10, 23, 10, 2, 15, Field.DATA, Field.PAGEREF, 42, 32, Field.IMPORT, Field.FILLIN, Field.PAGEREF, Field.AUTONUMOUT, 33, Field.GREETINGLINE, Field.FORMDROPDOWN, Field.MERGESEQ, Field.ADDRESSBLOCK, Field.FORMCHECKBOX, Field.FORMTEXT, 82, 77, 80, 86, 80, Field.INCLUDEPICTURE, Field.MERGESEQ, 86, Field.CONTROL, 64, 82, Field.INCLUDETEXT, Field.CONTROL, Field.SECTION, 64, Field.SECTION, 122, Field.FORMDROPDOWN, 76, Field.SECTION, 64, 74, 104, 117, 104, 112, 121, Field.AUTONUMLGL, Field.GOTOBUTTON, 44};
    }

    static {
        A08();
    }

    public AbstractC1124Zs(List<C1C> list) {
        this.A0B = list;
    }

    private HashMap<String, String> A06(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A05(ShapeTypes.FUNNEL, 18, ShapeTypes.RIBBON_2));
        HashMap<String, String> map = new HashMap<>();
        if (jSONObjectOptJSONObject == null) {
            return map;
        }
        Iterator<String> nameItr = jSONObjectOptJSONObject.keys();
        while (nameItr.hasNext()) {
            try {
                String next = nameItr.next();
                map.put(next, jSONObjectOptJSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        return map;
    }

    public static List<C1C> A07(JSONObject jSONObject, C1059Xc c1059Xc, C1O c1o) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A05(101, 8, ShapeTypes.ELLIPSE_RIBBON_2));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            return C1K.A01(jSONArrayOptJSONArray, jSONObject, c1059Xc, c1o);
        }
        List<AdInfo> adInfoList = new ArrayList<>();
        C1C c1cA00 = C1C.A00(jSONObject);
        c1o.A3C(c1cA00, jSONObject);
        adInfoList.add(c1cA00);
        return adInfoList;
    }

    private void A09(int i10) {
        this.A00 = i10;
    }

    private final void A0A(int i10) {
        this.A04 = i10;
    }

    private void A0B(AnonymousClass18 anonymousClass18) {
        this.A05 = anonymousClass18;
    }

    private void A0C(C1S c1s) {
        this.A06 = c1s;
    }

    private final void A0D(C1V c1v) {
        this.A07 = c1v;
    }

    private void A0E(C02741b c02741b) {
        this.A08 = c02741b;
    }

    private void A0F(String str) {
        this.A09 = str;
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

    public final int A0e() {
        return this.A03;
    }

    public final int A0f() {
        return this.A04;
    }

    public final AnonymousClass18 A0g() {
        return this.A05;
    }

    public final C1C A0h() {
        return this.A0B.get(0);
    }

    @Nullable
    public final C1C A0i(int i10) {
        if (i10 < 0 || i10 >= this.A0B.size()) {
            return null;
        }
        return this.A0B.get(i10);
    }

    public final C1S A0j() {
        return this.A06;
    }

    public final C1V A0k() {
        return this.A07;
    }

    public final C02741b A0l() {
        return this.A08;
    }

    public final String A0m() {
        return this.A09;
    }

    @Nullable
    public final String A0n(String str) {
        return this.A0C.get(str);
    }

    public final List<C1C> A0o() {
        return Collections.unmodifiableList(this.A0B);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    public final void A0p(InterfaceC0759Lj interfaceC0759Lj) {
        byte b10;
        String strA0K = A0K();
        int iHashCode = strA0K.hashCode();
        if (iHashCode != -1364000502) {
            if (iHashCode != 604727084) {
                b10 = -1;
            } else {
                String[] strArr = A0F;
                if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0F;
                strArr2[3] = "ynfghRupyY8lJ5WDqUPqAC0JO3E4ojqs";
                strArr2[0] = "OEwRxUcpVPGJQFz3LRrAkRkf0LWdVsmf";
                if (strA0K.equals(A05(197, 12, 95))) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            }
        } else if (strA0K.equals(A05(232, 14, 25))) {
            b10 = 1;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            interfaceC0759Lj.A3t(A05(128, 45, 57));
        } else if (b10 != 1) {
            return;
        }
        interfaceC0759Lj.A3t(PN.A08.A02());
    }

    public final void A0q(JSONObject jSONObject) {
        String strA05;
        JSONObject layoutObject;
        A0D = jSONObject.optJSONObject(A05(89, 12, 95));
        C1U c1uA06 = new C1U().A06(jSONObject.optString(A05(246, 5, 32)));
        String strA06 = A05(193, 4, 8);
        if (jSONObject.optJSONObject(strA06) != null) {
            strA05 = jSONObject.optJSONObject(strA06).optString(A05(251, 3, ShapeTypes.ELLIPSE_RIBBON));
        } else {
            strA05 = A05(0, 0, 70);
        }
        A0D(c1uA06.A05(strA05).A04(jSONObject.optString(A05(0, 19, ShapeTypes.WEDGE_RECT_CALLOUT))).A07(C1W.A03(jSONObject)).A08());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A05(218, 6, 14));
        if (jSONObjectOptJSONObject != null) {
            String strA07 = A05(224, 8, 30);
            if (A0F[5].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[2] = "L9OC0yGJthGch16tOTqUcqcE9MnsMaz6";
            strArr[1] = "n6CgIEssquLp46jPM2UWfBhL1rINMjIc";
            layoutObject = jSONObjectOptJSONObject.optJSONObject(strA07);
        } else {
            layoutObject = null;
        }
        A0B(new AnonymousClass18(C1L.A01(layoutObject), C1L.A01(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(A05(209, 9, ShapeTypes.CLOUD_CALLOUT)) : null)));
        A0E(C1W.A01(jSONObject));
        A0C(C1W.A00(jSONObject));
        A09(jSONObject.optInt(A05(19, 12, 43), 0));
        A0A(jSONObject.optInt(A05(109, 19, 86), -1));
        this.A0C.putAll(A06(jSONObject));
        this.A03 = jSONObject.optInt(A05(55, 18, 4), 0);
        this.A01 = jSONObject.optInt(A05(73, 16, ShapeTypes.CLOUD_CALLOUT), 1);
        this.A02 = jSONObject.optInt(A05(31, 24, 12), this.A03);
        A0F(jSONObject.optString(A05(ShapeTypes.GEAR_6, 2, 14)));
        A0U(jSONObject);
    }

    public final void A0r(boolean z10) {
        this.A0A = z10;
    }

    public final boolean A0s() {
        return this.A0A;
    }
}
