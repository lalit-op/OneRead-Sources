package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UA implements IY {
    public static byte[] A02;
    public static String[] A03 = {"4VJF", "NMiFc9mQHDdEdTYDts8ebbMyjIljV2c0", "gJxI4lQggzgG7l1t48TOLBAVsZm4smpW", "RC", "7emK", "VnvWTQ3PSRLSSOUq71E5D", "jZ42e8scbVg896gjqaujwC7", "gj"};
    public static final String A04;
    public C1058Xb A00;
    public X6 A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A03;
            if (strArr[0].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "6iaNxoAqzoeupDn53l2Cm";
            strArr2[6] = "N7vye13Dqewush4C3JTfsv4";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 104);
            i13++;
        }
    }

    public static void A05() {
        A02 = new byte[]{21, Field.FORMDROPDOWN, Field.LISTNUM, Field.FORMCHECKBOX, 21, 80, Field.INCLUDEPICTURE, 80, Field.HTMLCONTROL, Field.SECTION, 124, Field.ADDIN, 21, 60, 111, 105, 127, 127, 121, 111, 111, 122, 105, 112, 112, 101, Field.GOTOBUTTON, 110, 101, Field.INCLUDETEXT, 77, Field.INCLUDETEXT, Field.DOCPROPERTY, Field.INCLUDETEXT, Field.FILESIZE, 1, Field.INCLUDETEXT, Field.CONTROL, Field.INCLUDETEXT, Field.AUTOTEXT, Field.DOCPROPERTY, 82, 1, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.SECTIONPAGES, Field.INCLUDETEXT, Field.INCLUDETEXT, Field.FILESIZE, Field.INCLUDETEXT, Field.FILESIZE, 1, Field.FORMDROPDOWN, Field.INCLUDETEXT, Field.DOCPROPERTY, Field.FORMDROPDOWN, Field.HYPERLINK, 1, 77, Field.NOTEREF, 76, Field.NOTEREF, Field.DOCPROPERTY, 15, 1, 98, 78, Field.ADVANCE, Field.AUTOTEXT, Field.DOCPROPERTY, Field.NUMWORDS, 1, Field.NOTEREF, 123, 104, 99, 121, Field.DDE, 121, 116, 125, 104, Field.DDE, 125, 127, 98, 110, 104, 126, 126, 104, 105, Field.DDE, 111, 116, Field.DDE, 121, 101, 104, Field.DDE, 126, 104, 127, 123, 104, 127, Field.IMPORT, Field.DDE, Field.ADVANCE, 115, 123, 126, 119, 118, Field.GOTOBUTTON, 102, 125, Field.GOTOBUTTON, 98, 115, 96, 97, 119, Field.GOTOBUTTON, 115, 124, Field.GOTOBUTTON, 119, 100, 119, 124, 102, Field.GOTOBUTTON, 123, 124, Field.GOTOBUTTON, 119, 100, 119, 124, 102, 97, Field.GOTOBUTTON, 115, 96, 96, 115, 107, Field.GOTOBUTTON, 116, 125, 96, Field.GOTOBUTTON, 118, 123, 97, 98, 115, 102, 113, 122, Field.GOTOBUTTON, 116, 115, 123, 126, 103, 96, 119, 60, Field.SECTION, 119, 96, 100, 119, 96, Field.GOTOBUTTON, 98, 96, 125, 113, 119, 97, 97, 119, 118, Field.GOTOBUTTON, 119, 100, 119, 124, 102, Field.HTMLCONTROL, 118, Field.GOTOBUTTON, Field.GOTOBUTTON, 4, 19, 23, 4, 19, Field.SECTION, 19, 4, 21, 20, 19, 15, 4, 5, Field.SECTION, 15, 14, 15, 76, 19, 4, 21, 19, 24, 0, 3, 13, 4, Field.SECTION, 4, 19, 19, 14, 19, Field.SECTION, 2, 14, 5, 4, Field.SECTION, 42, Field.NUMCHARS, 11, 15, Field.NUMCHARS, 11, Field.AUTOTEXTLIST, 11, Field.NUMCHARS, 13, 12, 11, 23, Field.NUMCHARS, 29, Field.AUTOTEXTLIST, 11, Field.NUMCHARS, 13, 11, 0, 24, Field.NUMWORDS, 21, Field.NUMCHARS, Field.AUTOTEXTLIST, Field.NUMCHARS, 11, 11, 22, 11, Field.AUTOTEXTLIST, 26, 22, 29, Field.NUMCHARS, Field.AUTOTEXTLIST, 86, 109, 98, 97, 111, 102, Field.QUOTE, 119, 108, Field.QUOTE, 115, 98, 113, 112, 102, Field.QUOTE, 103, 102, 97, 118, 100, Field.AUTOTEXT, 108, 100, Field.FORMTEXT, 117, 102, 109, 119, Field.QUOTE, 98, 119, Field.QUOTE, 6, 61, Field.GOTOBUTTON, Field.EQ, Field.BARCODE, Field.AUTONUM, 115, Field.FILLIN, 60, 115, Field.QUOTE, Field.GOTOBUTTON, 33, 32, Field.AUTONUM, 115, Field.AUTONUM, Field.PAGEREF, Field.AUTONUM, 61, Field.FILLIN, 115, Field.GOTOBUTTON, Field.FILLIN, 115, 111, Field.ADVANCE, Field.HTMLCONTROL, Field.HYPERLINK, 86, Field.SHAPE, 26, 78, Field.DOCPROPERTY, 26, 74, Field.HTMLCONTROL, Field.NOTEREF, Field.TOA, Field.SHAPE, 26, Field.TOA, Field.SHAPE, Field.NOTEREF, 76, Field.SHAPE, Field.NOTEREF, 26, Field.NOTEREF, Field.SHAPE, Field.TOA, 74, Field.DOCPROPERTY, Field.ADVANCE, Field.TOA, Field.SHAPE, 26, Field.HTMLCONTROL, 78, 26, 74, Field.DOCPROPERTY, Field.TOA, Field.FORMDROPDOWN, 78, Field.FORMDROPDOWN, Field.DOCPROPERTY, Field.ADVANCE, 26, 80, Field.BIDIOUTLINE, Field.CONTROL, 86, 104, 109, 120, 109, 110, 109, 127, 105, 17, 2, 17, 26, 0, 7, 6, 5, 1, 20, 21, 18, 5, 77, 3, 15, 14, 6, 9, 7, 77, 5, 22, 5, 14, 20, 77, 13, 1, 7, 9, 3, 33, 34, Field.ASK, Field.MACROBUTTON, Field.GOTOBUTTON, Field.AUTONUMLGL, 34, 24, 36, Field.DATA, 41, 33, Field.DDEAUTO, 32, 44, 33, Field.FORMCHECKBOX, Field.LISTNUM, Field.GREETINGLINE, 86, 60, Field.FILLIN, Field.QUOTE, Field.DDE, Field.ASK, 59};
    }

    static {
        A05();
        A04 = UA.class.getSimpleName();
    }

    public UA(C1058Xb c1058Xb, X6 x6) {
        this.A00 = c1058Xb;
        this.A01 = x6;
    }

    public static JSONArray A01(C1058Xb c1058Xb, JSONArray jSONArray, JSONArray jSONArray2) {
        int i10 = 0;
        if (jSONArray != null) {
            int limit = jSONArray.length();
            i10 = 0 + limit;
        }
        if (jSONArray2 != null) {
            int limit2 = jSONArray2.length();
            i10 += limit2;
        }
        return A02(c1058Xb, jSONArray, jSONArray2, i10);
    }

    public static JSONArray A02(C1058Xb c1058Xb, JSONArray jSONArray, JSONArray jSONArray2, int i10) {
        if (jSONArray == null) {
            return jSONArray2;
        }
        if (jSONArray2 == null) {
            return jSONArray;
        }
        int length = jSONArray.length();
        int limit = jSONArray2.length();
        JSONArray jSONArray3 = new JSONArray();
        int debugIdx = 0;
        int i11 = 0;
        JSONObject jSONObject = null;
        JSONObject jSONObject2 = null;
        double d = Double.MAX_VALUE;
        double d10 = Double.MAX_VALUE;
        while (true) {
            if ((debugIdx >= length && i11 >= limit) || i10 <= 0) {
                break;
            }
            String[] strArr = A03;
            if (strArr[0].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[7] = "aN";
            strArr2[3] = "P5";
            String strA00 = A00(435, 4, 91);
            if (debugIdx < length && jSONObject == null) {
                try {
                    jSONObject = jSONArray.getJSONObject(debugIdx);
                    d = jSONObject.getDouble(strA00);
                } catch (JSONException e4) {
                    if (c1058Xb.A04().A8f()) {
                        Log.e(A04, A00(273, 33, 107) + debugIdx, e4);
                    }
                    jSONObject = null;
                    d = Double.MAX_VALUE;
                }
                debugIdx++;
            }
            if (i11 < limit && jSONObject2 == null) {
                try {
                    jSONObject2 = jSONArray2.getJSONObject(i11);
                    d10 = jSONObject2.getDouble(strA00);
                } catch (JSONException e10) {
                    if (c1058Xb.A04().A8f()) {
                        Log.e(A04, A00(306, 25, 59) + i11, e10);
                    }
                    jSONObject2 = null;
                    d10 = Double.MAX_VALUE;
                }
                i11++;
            }
            if (jSONObject != null || jSONObject2 != null) {
                if (jSONObject == null || d10 < d) {
                    jSONArray3.put(jSONObject2);
                    jSONObject2 = null;
                    d10 = Double.MAX_VALUE;
                } else {
                    jSONArray3.put(jSONObject);
                    jSONObject = null;
                    d = Double.MAX_VALUE;
                }
                i10--;
            }
        }
        if (i10 > 0) {
            if (jSONObject != null) {
                jSONArray3.put(jSONObject);
            } else if (jSONObject2 != null) {
                jSONArray3.put(jSONObject2);
            }
        }
        return jSONArray3;
    }

    private JSONObject A03() {
        JSONArray jSONArrayA03;
        JSONObject jSONObjectA5i = this.A01.A5i();
        JSONArray jSONArrayA5h = this.A01.A5h();
        if (IM.A0P(this.A00) && (jSONArrayA03 = C04367u.A03(this.A00)) != null && jSONArrayA03.length() > 0) {
            C1058Xb c1058Xb = this.A00;
            String[] strArr = A03;
            if (strArr[7].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[1] = "DqeH9SIpXFi3b8zfs8mhzwqF8zVFhPmm";
            strArr2[2] = "TV1z9woSYeZeWz7dxNs9KlrMFeTbS55S";
            jSONArrayA5h = A01(c1058Xb, jSONArrayA03, jSONArrayA5h);
        }
        JSONObject jSONObject = null;
        if (jSONArrayA5h != null) {
            try {
                jSONObject = new JSONObject();
                if (jSONObjectA5i != null) {
                    jSONObject.put(A00(439, 6, 32), jSONObjectA5i);
                }
                jSONObject.put(A00(387, 6, 28), jSONArrayA5h);
            } catch (JSONException unused) {
                return null;
            }
        }
        return jSONObject;
    }

    private JSONObject A04(int i10) {
        int iA08;
        JSONArray jSONArrayA04;
        Pair<JSONObject, JSONArray> tokensAndEvents = this.A01.A7r(i10);
        JSONObject jSONObject = (JSONObject) tokensAndEvents.first;
        JSONArray debugLogEvents = (JSONArray) tokensAndEvents.second;
        if (IM.A0P(this.A00) && (jSONArrayA04 = C04367u.A04(this.A00, (iA08 = IM.A08(this.A00)))) != null && jSONArrayA04.length() > 0) {
            debugLogEvents = A02(this.A00, jSONArrayA04, debugLogEvents, i10 + iA08);
        }
        JSONObject payload = null;
        if (debugLogEvents != null) {
            try {
                payload = new JSONObject();
                if (jSONObject != null) {
                    payload.put(A00(439, 6, 32), jSONObject);
                }
                payload.put(A00(387, 6, 28), debugLogEvents);
            } catch (JSONException unused) {
                return null;
            }
        }
        return payload;
    }

    private void A06(String str) {
        if (C04367u.A0I(str)) {
            C04367u.A0B(this.A00, str);
        } else {
            this.A01.A8T(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final JSONObject A4K() {
        int eventLimit = IM.A0F(this.A00);
        return eventLimit > 0 ? A04(eventLimit) : A03();
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean A8p() {
        int eventCount = IM.A0F(this.A00);
        if (eventCount < 1) {
            return false;
        }
        int iA6h = this.A01.A6h();
        int eventLimit = C04367u.A00(this.A00);
        return iA6h + eventLimit > eventCount;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAA() {
        int iA42 = this.A01.A42(IM.A0G(this.A00));
        if (iA42 > 0) {
            this.A00.A07().A9C(A00(379, 8, 100), C04347s.A10, new C04357t(A00(28, 44, 73) + iA42));
        }
        C1058Xb c1058Xb = this.A00;
        String[] strArr = A03;
        String str = strArr[5];
        String str2 = strArr[6];
        int attemptsExceededEventsCount = str.length();
        int retryLimit = str2.length();
        if (attemptsExceededEventsCount == retryLimit) {
            throw new RuntimeException();
        }
        String[] strArr2 = A03;
        strArr2[5] = "bzDkK7DGlCk2AgYUikBmx";
        strArr2[6] = "oAHu9PBino36rPxONmBwiLk";
        C04367u.A0F(c1058Xb);
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAh(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                A06(jSONArray.getJSONObject(i10).getString(A00(433, 2, 45)));
            } catch (JSONException e4) {
                if (this.A00.A04().A8f()) {
                    String str = A04;
                    String[] strArr = A03;
                    String str2 = strArr[5];
                    String str3 = strArr[6];
                    int i11 = str2.length();
                    int length2 = str3.length();
                    if (i11 == length2) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A03;
                    strArr2[1] = "UiT9WvgcUGvh4UJIWCcVV8uUv9KhPAuj";
                    strArr2[2] = "iCLGRVxWINjUDSHIa5c9b6YKh720uR79";
                    Log.e(str, A00(108, 62, ShapeTypes.RIBBON), e4);
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean AAj(JSONArray jSONArray) {
        String strA00 = A00(27, 1, 40);
        boolean z10 = true;
        boolean zA0P = IM.A0P(this.A00);
        for (int errorCode = 0; errorCode < jSONArray.length(); errorCode++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(errorCode);
                String eventId = jSONObject.getString(A00(433, 2, 45));
                if (A00(393, 26, 8).equals(eventId)) {
                    IK.A0P(this.A00).A2L(jSONObject.getString(A00(419, 14, 47)));
                    this.A00.A03().A9i();
                } else {
                    int i10 = jSONObject.getInt(A00(375, 4, 91));
                    if (i10 == 1) {
                        if (this.A00.A04().A8f()) {
                            String str = A00(ShapeTypes.ACTION_BUTTON_DOCUMENT, 25, ShapeTypes.RIBBON) + eventId + A00(13, 14, ShapeTypes.ACCENT_BORDER_CALLOUT_3);
                            String strA6k = this.A01.A6k(eventId);
                            if (strA6k != null) {
                                String str2 = A00(72, 36, 101) + strA6k;
                            }
                        }
                        if (!this.A01.A4m(eventId) && zA0P) {
                            C04367u.A0D(eventId);
                        }
                    } else {
                        String strA01 = A00(0, 13, 93);
                        if (i10 >= 1000 && i10 < 2000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(236, 37, 17) + i10 + strA01 + eventId + strA00);
                            }
                            A06(eventId);
                            z10 = false;
                        } else if (i10 >= 2000 && i10 < 3000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(195, 41, 9) + i10 + strA01 + eventId + strA00);
                            }
                            if (!this.A01.A4m(eventId) && zA0P) {
                                C04367u.A0D(eventId);
                            }
                        }
                    }
                }
            } catch (JSONException e4) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(331, 44, 82) + errorCode + strA00, e4);
                }
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void ACG() {
        this.A01.A43();
        C04367u.A07(this.A00);
    }
}
