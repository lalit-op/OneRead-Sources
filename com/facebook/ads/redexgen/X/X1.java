package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X1 implements IY {
    public static byte[] A02;
    public static String[] A03 = {"T62Ry0cHQcXSDxKL7NhTV4RGJa1EK", "DJGQMadZkB17LVbr", "iOkG4K13Hjl0NUqXuJlVUejicjlk1nzW", "33srKXABt3KwFUuhEJwkq3ZAZBzDwUgt", "PLu8UfSRSTd2rcgSm6FUEhoaf9WcktnC", "1tfjOobuNxYUsDgE6aIuCnswgchDbiIE", "3cN0JgpVgSdwOhRQcWnO1AlK5DQJr2L6", "ilEunU5aQdATmqkKFrVV7R1hAU4VbdID"};
    public static final String A04;
    public C1058Xb A00;
    public X2 A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{86, 16, 25, 4, 86, 19, 0, 19, 24, 2, Field.BARCODE, 18, 86, 115, 32, Field.ASK, 48, 48, Field.AUTONUM, 32, 32, Field.AUTONUMLGL, Field.ASK, Field.BARCODE, Field.BARCODE, 42, 125, 32, 34, 3, 10, 3, 18, 3, 2, Field.FORMTEXT, 3, 16, 3, 8, 18, 21, Field.FORMTEXT, 3, 30, 5, 3, 3, 2, 3, 2, Field.FORMTEXT, 20, 3, 18, 20, 31, Field.FORMTEXT, 10, 15, 11, 15, 18, Field.NOTEREF, Field.FORMTEXT, Field.PAGEREF, 9, 19, 8, 18, Field.BIDIOUTLINE, Field.FORMTEXT, Field.SECTION, 102, 110, 107, 98, 99, Field.FILLIN, 115, 104, Field.FILLIN, 119, 102, 117, 116, 98, Field.FILLIN, 102, 105, Field.FILLIN, 98, 113, 98, 105, 115, Field.FILLIN, 110, 105, Field.FILLIN, 98, 113, 98, 105, 115, 116, Field.FILLIN, 102, 117, 117, 102, 126, Field.FILLIN, 97, 104, 117, Field.FILLIN, 99, 110, 116, 119, 102, 115, 100, 111, Field.FILLIN, 97, 102, 110, 107, 114, 117, 98, 41, 112, Field.CONTROL, Field.SHAPE, Field.LISTNUM, Field.FORMDROPDOWN, 82, 22, Field.SECTIONPAGES, Field.AUTOTEXTLIST, 22, Field.FORMTEXT, Field.CONTROL, Field.INCLUDETEXT, Field.FILESIZE, Field.FORMDROPDOWN, 22, Field.CONTROL, Field.HYPERLINK, 22, Field.FORMDROPDOWN, 64, Field.FORMDROPDOWN, Field.HYPERLINK, Field.SECTIONPAGES, 22, Field.SHAPE, Field.HYPERLINK, 22, Field.FORMDROPDOWN, 64, Field.FORMDROPDOWN, Field.HYPERLINK, Field.SECTIONPAGES, Field.FILESIZE, 22, Field.LISTNUM, Field.SHAPE, Field.FILESIZE, Field.SECTIONPAGES, 22, Field.SECTION, Field.GREETINGLINE, Field.FORMDROPDOWN, Field.HYPERLINK, 22, Field.FORMTEXT, Field.INCLUDETEXT, Field.FORMDROPDOWN, Field.FORMTEXT, Field.CONTROL, Field.INCLUDETEXT, Field.SHAPE, Field.HYPERLINK, Field.ADDIN, 22, 82, Field.SHAPE, Field.FILESIZE, Field.FORMTEXT, Field.CONTROL, Field.SECTIONPAGES, Field.DOCPROPERTY, Field.GREETINGLINE, 22, Field.FORMTEXT, Field.CONTROL, Field.AUTOTEXT, Field.LISTNUM, Field.AUTOTEXTLIST, Field.CONTROL, 82, 24, 7, Field.EQ, Field.ASK, 34, Field.EQ, Field.ASK, 116, 36, Field.ASK, 59, Field.IMPORT, Field.EQ, Field.FILLIN, Field.FILLIN, Field.EQ, 48, 116, Field.EQ, 34, Field.EQ, 58, 32, 29, 48, 116, 17, Field.FILLIN, 48, Field.AUTONUMOUT, Field.FILLIN, 48, 98, 48, Field.FILLIN, Field.AUTONUM, Field.IMPORT, 48, 44, Field.FILLIN, Field.ASK, 98, 44, Field.DDE, 44, 111, 48, Field.FILLIN, Field.AUTONUM, 48, 59, Field.QUOTE, 32, Field.DDEAUTO, Field.FILLIN, 98, Field.FILLIN, 48, 48, Field.DDE, 48, 98, 33, Field.DDE, Field.ASK, Field.FILLIN, 98, Field.HYPERLINK, 110, 121, 125, 110, 121, 43, 121, 110, 127, 126, 121, 101, 110, 111, 43, 121, 110, 127, 121, 114, 106, 105, 103, 110, 43, 110, 121, 121, 100, 121, 43, 104, 100, 111, 110, 43, Field.INCLUDETEXT, 127, 112, 115, 125, 116, Field.EQ, 101, 126, Field.EQ, 97, 112, 99, 98, 116, Field.EQ, 98, 116, 99, 103, 116, 99, Field.EQ, 99, 116, 98, 97, 126, 127, 98, 116, Field.EQ, 112, 101, Field.EQ, 97, 126, 98, 120, 101, 120, 126, 127, Field.EQ, 117, 121, 114, 115, 13, 30, 13, 6, Field.NUMCHARS, Field.NUMWORDS, 56, 59, Field.BARCODE, 42, 43, 44, 59, 115, 61, Field.EQ, 48, 56, Field.IMPORT, Field.SYMBOL, 115, 59, Field.DATA, 59, 48, 42, 115, Field.MACROBUTTON, Field.BARCODE, Field.SYMBOL, Field.IMPORT, 61, Field.SHAPE, Field.BIDIOUTLINE, Field.HYPERLINK, 77, 76, Field.MERGESEQ, Field.BIDIOUTLINE, 102, Field.LISTNUM, 86, Field.CONTROL, Field.SHAPE, 80, Field.GREETINGLINE, 116, 121, 117, 98, 100, 104, 117, 99, Field.HYPERLINK, 99, 102, 115, 102, 101, 102, 116, 98, 60, Field.FILLIN, Field.QUOTE, Field.DDE, Field.ASK, 58, 33, Field.PAGEREF, 43, 32, 17, Field.FILLIN, 42, 32, 59, Field.BARCODE, Field.EQ, 58, Field.FILLIN};
    }

    static {
        A01();
        A04 = X1.class.getSimpleName();
    }

    public X1(C1058Xb c1058Xb, X2 x6) {
        this.A00 = c1058Xb;
        this.A01 = x6;
    }

    private void A02(Set<String> eventsToRetry, Set<String> eventsToDelete) {
        int iA0B = this.A01.A0B(IM.A0G(this.A00), eventsToRetry, eventsToDelete);
        if (iA0B > 0) {
            this.A00.A07().A9C(A00(405, 15, 79), C04347s.A10, new C04357t(A00(28, 44, 46) + iA0B));
        }
    }

    @Override // com.facebook.ads.redexgen.X.IY
    @Nullable
    public final JSONObject A4K() {
        int iA0F = IM.A0F(this.A00);
        List<JSONObject> listA0C = this.A01.A0C(iA0F);
        JSONObject jSONObject = new JSONObject();
        for (JSONObject event : listA0C) {
            try {
                String strOptString = event.optString(A00(420, 5, 0));
                String string = UUID.randomUUID().toString();
                jSONObject.put(string, strOptString);
                event.put(A00(425, 8, 6), string);
            } catch (JSONException e4) {
                C7S c7sA04 = this.A00.A04();
                if (A03[2].charAt(22) != 'j') {
                    throw new RuntimeException();
                }
                A03[7] = "eMFgGe3BwzjIEwfr0eq56CqWHHfmSWyD";
                if (c7sA04.A8f()) {
                    Log.e(A04, A00(ShapeTypes.FLOW_CHART_INPUT_OUTPUT, 72, ShapeTypes.LEFT_RIGHT_RIBBON), e4);
                }
            }
        }
        JSONArray jSONArray = new JSONArray((Collection) listA0C);
        if (IM.A0P(this.A00)) {
            int iA08 = IM.A08(this.A00);
            JSONArray eventsJson = C04367u.A04(this.A00, iA08);
            if (A03[7].charAt(31) == 'D') {
                String[] strArr = A03;
                strArr[3] = "31pn7rS79XEbH8v4aDva0zyRbLn9ex8z";
                strArr[6] = "3BqVDGT4msLu1Rtl2iVh8DraLvTqVCKW";
                if (eventsJson != null) {
                    int eventLimit = eventsJson.length();
                    if (eventLimit > 0) {
                        jSONArray = UA.A02(this.A00, eventsJson, jSONArray, iA0F + iA08);
                    }
                }
            }
            throw new RuntimeException();
        }
        JSONObject jSONObject2 = null;
        try {
            int eventLimit2 = jSONArray.length();
            if (eventLimit2 > 0) {
                jSONObject2 = new JSONObject();
                int eventLimit3 = jSONObject.length();
                if (eventLimit3 > 0) {
                    jSONObject2.put(A00(433, 6, 28), jSONObject);
                }
                jSONObject2.put(A00(357, 6, 32), jSONArray);
            }
            return jSONObject2;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean A8p() {
        return this.A01.A0A() > 0;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAA() {
        C04367u.A0F(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAh(JSONArray jSONArray) {
        int length = jSONArray.length();
        HashSet hashSet = new HashSet(length);
        for (int i10 = 0; i10 < length; i10++) {
            try {
                JSONObject eventJson = jSONArray.getJSONObject(i10);
                String string = eventJson.getString(A00(403, 2, 85));
                if (C04367u.A0I(string)) {
                    C04367u.A0B(this.A00, string);
                } else {
                    hashSet.add(string);
                }
            } catch (JSONException e4) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(72, 62, 79), e4);
                }
            }
        }
        A02(hashSet, new HashSet());
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean AAj(JSONArray jSONArray) {
        String strA00 = A00(27, 1, 70);
        boolean z10 = true;
        boolean zA0P = IM.A0P(this.A00);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String string = jSONObject.getString(A00(403, 2, 85));
                if (A00(363, 26, 22).equals(string)) {
                    IK.A0P(this.A00).A2L(jSONObject.getString(A00(389, 14, ShapeTypes.BORDER_CALLOUT_3)));
                    this.A00.A03().A9i();
                } else {
                    int i11 = jSONObject.getInt(A00(353, 4, 94));
                    if (i11 == 1) {
                        if (this.A00.A04().A8f()) {
                            String str = A00(206, 25, 28) + string + A00(13, 14, 27);
                        }
                        if (zA0P) {
                            C04367u.A0D(string);
                        }
                        hashSet.add(string);
                    } else {
                        String strA01 = A00(0, 13, 62);
                        if (i11 >= 1000 && i11 < 2000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(272, 37, 67) + i11 + strA01 + string + strA00);
                            }
                            if (C04367u.A0I(string)) {
                                C04367u.A0B(this.A00, string);
                            } else {
                                hashSet2.add(string);
                            }
                            z10 = false;
                        } else if (i11 >= 2000 && i11 < 3000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(231, 41, 10) + i11 + strA01 + string + strA00);
                            }
                            hashSet.add(string);
                            if (zA0P) {
                                C04367u.A0D(string);
                            }
                        }
                    }
                }
            } catch (JSONException e4) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(309, 44, 89) + i10 + strA00, e4);
                }
                z10 = false;
            }
        }
        A02(hashSet2, hashSet);
        return z10;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void ACG() {
        this.A01.A43();
        C04367u.A07(this.A00);
    }
}
