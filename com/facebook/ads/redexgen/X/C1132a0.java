package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1132a0 implements InterfaceC02560i {
    public static byte[] A08;
    public static String[] A09 = {"a8CS69kVNecuN9Nm4E1lChlBM", "ag8ss2YsLKCBvL1N8ZsAQ7i2G", "9IBuBVemd2S2dbE3BWmY83r4APvNrK7d", "ZoqrROBX", "uf7sNUy4ZjnbrmNcJuZuOOSXLwo6bRiZ", "LuNKGusWtlIWkNNSsxJCgMD8UDEcDleP", "s1ncMgVhGbgxvH35X0QQBiYqSsxlrK3j", "2ghFrXKxVbUZFk6auJt6qCgV8pKBUCZ9"};
    public final EnumC02550h A00;
    public final String A01;
    public final String A02;

    @Nullable
    public final String A03;
    public final String A04;
    public final String A05;

    @Nullable
    public final Collection<String> A06;
    public final Map<String, String> A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1132a0 A00(C0574Dv c0574Dv, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(A01(33, 6, 95));
        String strOptString2 = jSONObject.optString(A01(0, 18, 13));
        String strOptString3 = jSONObject.optString(A01(47, 10, 34));
        String strA02 = C0740Kq.A02(jSONObject, A01(18, 2, 2));
        EnumC02550h enumC02550hA00 = C02570j.A00(jSONObject);
        Collection<String> collectionA03 = C02570j.A03(c0574Dv, jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(39, 8, 57));
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (true) {
                boolean zHasNext = itKeys.hasNext();
                if (A09[7].charAt(3) == 'o') {
                    throw new RuntimeException();
                }
                String[] strArr = A09;
                strArr[3] = "3pk8Rtt7";
                strArr[1] = "M9VcdiL4tfZ71WotJMHbX4yrU";
                if (zHasNext) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject.optString(next));
                }
            }
        }
        return new C1132a0(strOptString, strOptString2, enumC02550hA00, collectionA03, map, strOptString3, strA02, C0740Kq.A02(jSONObject, A01(20, 13, 58)));
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A08 = new byte[]{9, 11, Field.NUMCHARS, 1, 30, 9, Field.NUMCHARS, 1, 7, 6, Field.IMPORT, 11, 7, 5, 5, 9, 6, 12, 4, 19, 58, Field.EQ, 60, Field.DDE, Field.ASK, Field.GLOSSARY, 43, 58, 59, 0, 60, Field.GLOSSARY, Field.GOTOBUTTON, Field.CONTROL, Field.HTMLCONTROL, Field.NOTEREF, Field.ADDIN, Field.AUTOTEXT, 74, Field.EQ, Field.SYMBOL, Field.DATA, 61, 56, 61, Field.DATA, 61, Field.AUTONUMLGL, 34, Field.AUTONUM, Field.GOTOBUTTON, 34, Field.AUTONUMOUT, Field.MACROBUTTON, 24, Field.DDEAUTO, Field.QUOTE};
    }

    static {
        A02();
    }

    public C1132a0(String str, String str2, EnumC02550h enumC02550h, @Nullable Collection<String> detectionStrings, Map<String, String> metadata, String str3, String str4, @Nullable String str5) {
        this.A04 = str;
        this.A01 = str2;
        this.A00 = enumC02550h;
        this.A06 = detectionStrings;
        this.A07 = metadata;
        this.A05 = str3;
        this.A02 = str4;
        this.A03 = str5;
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A04;
    }

    @Nullable
    public final String A05() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    public final String A6B() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    @Nullable
    public final Collection<String> A6U() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    @Nullable
    public final EnumC02550h A6w() {
        return this.A00;
    }
}
