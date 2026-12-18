package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0688Il {
    public static byte[] A00;
    public static String[] A01 = {"8rCQ87LDNJC1DhxZ6fCr2sl9z", "5Hodpo98FOR", "IALBcgKUANLjYRQ96HtZ7fzkbeR9jBcx", "zTQAh3vDqOojvZYlgAqVeqBvFcLoF4J3", "z7HIEgV6NC3", "WxYOl0mgWg7jzfrY8MiYRxzCEbOVsE5E", "Fx", "GTrmlcJrnfi84XLQulxC5fcTBIr6OicG"};
    public static final String A02;
    public static final Map<String, Integer> A03;
    public static final AtomicInteger A04;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Field.SYMBOL, 43, Field.AUTOTEXTLIST, 112, -126, 43, -127, 108, 119, -128, 112, Field.FILESIZE, 43, 96, 111, Field.CONTROL, 124, -122, -125, 116, -121, 118, 123, 124, -127, 122, Field.MACROBUTTON, 127, -126, 118, 116, 127, Field.MACROBUTTON, 118, -126, -120, -127, -121, 120, -123, -122, 77, Field.MACROBUTTON, 122, -97, -108, -93, -106, -98, -106, -97, -91, -102, -97, -104, Field.ADDIN, -108, -96, -90, -97, -91, -106, -93, 107, Field.ADDIN, -56, -21, -33, -35, -24, -65, -21, -15, -22, -16, -31, -18, -17, 116, 119, 119, 124, -121, 124, -126, -127, 116, 127, 114, 124, -127, 121, -126, -43, -24, -24, -39, -31, -28, -24, -111, -113, -93, -107, -106, -94, -115, -109, -90, -111, -109, -98, -94, -105, -99, -100, -46, -34, -36, -99, -43, -48, -46, -44, -47, -34, -34, -38, -99, -48, -45, -30, -99, -69, -66, -78, -80, -69, -50, -78, -66, -60, -67, -61, -76, -63, -62, -103, -106, -87, -106, -42, -25, -42, -33, -27, -28, -49, -46, -58, -60, -49, -62, -58, -46, -40, -47, -41, -56, -43, -42, -121, 120, -112, -125, -122, 120, 123, -95, -94, -113, -111, -103, -94, -96, -113, -111, -109, -124, -122, 115, -123, -118, -127, 118, -37, -35, -54, -36, -31, -40, -51, -57, -53, -41, -52, -51};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A06(C7N c7n, QG qg2, Map<String, ?> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put(A01(93, 7, 109), A01(13, 1, 41));
        A09(c7n, map2);
        HashMap map3 = new HashMap();
        map3.put(A01(188, 7, 10), A01(ShapeTypes.FLOW_CHART_DISPLAY, 14, 92));
        map3.put(A01(195, 12, 97), String.valueOf(3501));
        map3.put(A01(100, 16, 39), A01(14, 1, 55));
        map3.put(A01(ShapeTypes.MATH_MULTIPLY, 10, 39), A01(65, 13, ShapeTypes.WEDGE_RECT_CALLOUT));
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        if (c7n.A04().A8f()) {
            String str = A01(15, 28, 12) + jSONObject.toString(2);
        }
        map3.put(A01(78, 15, 12), jSONObject.toString());
        A09(c7n, map3);
        C8I c8iA08 = c7n.A08();
        JSONObject jSONObjectA05 = C04367u.A05(new C04387w(c8iA08.A01(), c8iA08.A02(), map3));
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObjectA05);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(A01(ShapeTypes.FLOW_CHART_OR, 4, 46), new JSONObject(map2));
        jSONObject2.put(A01(ShapeTypes.FLOW_CHART_MERGE, 6, 106), jSONArray);
        QU qu = new QU();
        qu.put(A01(ShapeTypes.ACTION_BUTTON_SOUND, 7, 16), jSONObject2.toString());
        qg2.ADU(c7n.A04().A6l(), qu.A08(), new U8(c7n));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A09(C7N c7n, Map<String, String> map) {
        map.putAll(c7n.A03().A4W());
    }

    static {
        A04();
        A02 = C0688Il.class.getSimpleName();
        A04 = new AtomicInteger(0);
        A03 = new HashMap();
    }

    public static /* synthetic */ String A00() {
        String str = A02;
        if (A01[0].length() != 25) {
            throw new RuntimeException();
        }
        A01[5] = "AE0Gj58Mw00GT5T1b1OvPEW6lBfcUrG3";
        return str;
    }

    public static /* synthetic */ Map A02() {
        Map<String, Integer> map = A03;
        if (A01[2].charAt(23) == '7') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[1] = "kE3yWNDHHw7";
        strArr[4] = "pIXzG0En7nL";
        return map;
    }

    public static void A05(C7N c7n) {
        if (A0B(c7n)) {
            return;
        }
        synchronized (C0688Il.class) {
            if (A04.get() != 0) {
                return;
            }
            A04.set(1);
            LQ.A06.execute(new U9(c7n));
        }
    }

    public static void A08(C7N c7n, String str) {
        int value;
        if (A0B(c7n)) {
            return;
        }
        synchronized (C0688Il.class) {
            if (A04.get() != 2) {
                value = (A03.containsKey(str) ? A03.get(str).intValue() : 0) + 1;
                A03.put(str, Integer.valueOf(value));
            } else {
                SharedPreferences sharedPreferences = c7n.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 31, 104), c7n), 0);
                value = sharedPreferences.getInt(str, 0) + 1;
                sharedPreferences.edit().putInt(str, value).apply();
            }
            if (c7n.A04().A8f()) {
                String str2 = A01(43, 22, 42) + str + A01(0, 13, 4) + value;
            }
        }
    }

    @VisibleForTesting
    public static boolean A0A(double d, int i10) {
        return i10 <= 0 || d >= 1.0d / ((double) i10);
    }

    public static boolean A0B(C7N c7n) {
        if (c7n.A04().A8f()) {
            return false;
        }
        if (!IM.A0U(c7n)) {
            return true;
        }
        return A0A(c7n.A08().A00(), IM.A0C(c7n));
    }
}
