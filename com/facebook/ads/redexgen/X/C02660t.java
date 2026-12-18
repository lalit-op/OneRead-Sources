package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02660t {
    public static byte[] A03;
    public final LinkedHashSet<String> A01 = new LinkedHashSet<>();
    public JSONObject A00 = new JSONObject();
    public final AtomicReference<String> A02 = new AtomicReference<>(A01(0, 2, 25));

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{13, 11, 56, 58, 43, 74, Field.SECTION, 76, Field.ADDRESSBLOCK, 86, Field.SHAPE, Field.HTMLCONTROL, 74, Field.MERGESEQ, 112, 78, Field.MERGESEQ, 112, Field.FORMTEXT, Field.MERGESEQ, 112, 64, Field.ADDRESSBLOCK, Field.FORMTEXT, Field.NOTEREF, Field.FORMTEXT, Field.SECTION, 78, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.DOCPROPERTY, Field.HYPERLINK, Field.TOA, Field.SECTIONPAGES, Field.MERGESEQ, Field.AUTOTEXT, Field.GREETINGLINE, Field.SHAPE, 100, 82, Field.SHAPE, 114, 126, 103, 64, 124, 126, 111, 111, 122, 123, 64, 126, 109, 109, 126, 102, 64, 115, 122, 113, 120, 107, 119, 12, 0, 0, 22, 17, 17, 6, 13, 0, 6, 16, 30, 11, Field.NUMCHARS, 7, 1, 10, 97, 118, 108, 109, Field.FORMTEXT, 118, 122, 122, 108, 107, 107, 124, 119, 122, 124, Field.FORMTEXT, 106, 124, 122, 106, 108, 123, 97, 96, Field.MERGESEQ, 100, 113, 102, 125, 123, 112};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0A(String str) throws JSONException, C04357t {
        if (str != null) {
            if (!str.trim().isEmpty()) {
                this.A00 = new JSONObject(str);
                HashMap map = new HashMap();
                Iterator<String> itKeys = this.A00.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (this.A00.get(next) instanceof String) {
                        map.put(next, A00(next, new JSONObject((String) this.A00.get(next))));
                    }
                }
                for (Map.Entry entry : map.entrySet()) {
                    this.A00.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
    }

    private final synchronized C1P A00(String str, JSONObject jSONObject) throws JSONException, C04357t {
        C1P frequencyCappingData;
        if (str.equals(jSONObject.optString(A01(29, 12, ShapeTypes.ACCENT_BORDER_CALLOUT_3), null))) {
            frequencyCappingData = new C1P(str);
            A03(frequencyCappingData, jSONObject);
        } else {
            C04357t c04357t = new C04357t(new IllegalArgumentException());
            jSONObject.put(A01(5, 24, 96), str);
            c04357t.A05(jSONObject);
            c04357t.A03(1);
            throw c04357t;
        }
        return frequencyCappingData;
    }

    private void A03(C1P c1p, JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt(A01(75, 6, 33));
        int iOptInt2 = jSONObject.optInt(A01(101, 11, 91));
        int maxCappedArrayLength = jSONObject.optInt(A01(41, 23, 80), 50);
        long jOptLong = jSONObject.optLong(A01(2, 3, 20));
        String strA01 = A01(64, 11, 44);
        if (jSONObject.has(strA01)) {
            c1p.A06((JSONArray) jSONObject.get(strA01));
        }
        String strA02 = A01(81, 20, 86);
        if (jSONObject.has(strA02)) {
            int cappingTimeSecs = jSONObject.optInt(strA02);
            c1p.A04(cappingTimeSecs);
        }
        c1p.A05(iOptInt, iOptInt2, jOptLong, maxCappedArrayLength);
    }

    public final String A04() {
        String list = this.A02.get();
        return list == null ? A01(0, 2, 25) : list;
    }

    public final synchronized JSONObject A05() {
        return this.A00;
    }

    public final synchronized void A06() {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.A01.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        this.A02.set(jSONArray.toString());
    }

    public final synchronized void A07(String str) {
        if (this.A01.size() >= C1P.A00()) {
            Iterator<String> it = this.A01.iterator();
            if (it.hasNext()) {
                this.A01.remove(it.next());
            }
        }
        this.A01.add(str);
        C6D.A03();
    }

    public final synchronized void A08(String str) throws JSONException {
        if (str != null) {
            if (!str.trim().isEmpty()) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i10 = 0; i10 < jSONArray.length() && i10 < C1P.A00(); i10++) {
                    this.A01.add(jSONArray.getString(i10));
                }
            }
        }
    }

    public final synchronized void A09(String str) {
        this.A01.remove(str);
        C6D.A03();
    }

    public final synchronized void A0B(JSONObject jSONObject) throws JSONException {
        C1P frequencyCappingData;
        String strOptString = jSONObject.optString(A01(29, 12, ShapeTypes.ACCENT_BORDER_CALLOUT_3), null);
        if (strOptString == null) {
            return;
        }
        if (this.A00.has(strOptString) && (this.A00.get(strOptString) instanceof C1P)) {
            frequencyCappingData = (C1P) this.A00.get(strOptString);
        } else {
            frequencyCappingData = new C1P(strOptString);
        }
        A03(frequencyCappingData, jSONObject);
        this.A00.put(strOptString, frequencyCappingData);
    }
}
