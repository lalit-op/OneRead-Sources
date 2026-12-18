package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6P {
    public static int A00;
    public static int A01;
    public static int A02;
    public static int A03;
    public static int A04;
    public static int A05;
    public static int A06;
    public static int A07;
    public static byte[] A08;
    public static final String A09;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{-120, -90, -88, -83, -86, 101, -87, -82, -72, -80, 101, -85, -90, -82, -79, -70, -73, -86, 115, -63, -33, -31, -26, -29, -98, -30, -25, -15, -23, -98, -15, -13, -31, -31, -29, -15, -15, -84, -63, -33, -31, -26, -29, -98, -30, -19, -11, -20, -22, -19, -33, -30, -98, -28, -33, -25, -22, -13, -16, -29, -84, -127, -97, -95, -90, -93, Field.GREETINGLINE, -90, -89, -78, 108, -72, -42, -40, -35, -38, -107, -30, -34, -24, -24, -93, -83, -80, -85, -81, -66, -79, -83, -64, -75, -62, -79, -85, -65, -75, -58, -79, -85, -82, -59, -64, -79, -65, -55, -52, -57, -53, -38, -51, -55, -36, -47, -34, -51, -57, -36, -31, -40, -51, -95, -92, -97, -90, -81, -78, -83, -95, -76, -97, -76, -71, -80, -91, 21, 24, 19, Field.ASK, 25, Field.PAGEREF, 41, 25, Field.FILLIN, Field.DATA, 19, 29, 24, -79, -60, -60, -75, -67, -64, -60, -78, -80, -78, -73, -76, 24, 22, 24, 29, 26, 20, 24, 36, Field.QUOTE, 41, 26, Field.DDE, 41, -50, -55, -47, -44, -35, -38, -51, -57, -38, -51, -55, -37, -41, -42, 22, 26, 14, 20, 18, 11, 14, 0, 3, -2, 19, 8, 12, 4, 5, 2, -4};
    }

    static {
        A01();
        A09 = C6P.class.getSimpleName();
        A05 = C04347s.A0o;
        A06 = C04347s.A0s;
        A02 = C04347s.A0l;
        A01 = C04347s.A0k;
        A03 = C04347s.A0m;
        A00 = C04347s.A0i;
        A04 = C04347s.A0n;
        A07 = C04347s.A0t;
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A02(C7N c7n, C6F c6f, int i10, String str, long j10) {
        if (!A06(c7n)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(ShapeTypes.CLOUD_CALLOUT, 14, 2), c6f.A00);
            jSONObject.put(A00(ShapeTypes.FLOW_CHART_INPUT_OUTPUT, 13, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), c6f.A01);
            if (j10 > 0) {
                jSONObject.put(A00(191, 9, 97), LC.A06(System.currentTimeMillis() - j10));
            }
            C04357t c04357t = new C04357t(str);
            c04357t.A05(jSONObject);
            c04357t.A03(1);
            c7n.A07().A9D(A00(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 5, 17), i10, c04357t);
        } catch (Throwable deLogException) {
            c7n.A07().A3S(deLogException);
        }
    }

    public static void A03(C7N c7n, C6K c6k, String str, int i10, @Nullable String str2, @Nullable Long l10, @Nullable Long l11) {
        if (A06(c7n)) {
            A05(c7n, c6k.A05, c6k.A06, c6k.A07, A00(ShapeTypes.CHART_STAR, 5, 111), str, i10, str2, l10, l11, null);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A04(C7N c7n, C6O c6o, boolean z10) {
        if (!A06(c7n)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(ShapeTypes.CLOUD_CALLOUT, 14, 2), c6o.A01);
            jSONObject.put(A00(ShapeTypes.FLOW_CHART_INPUT_OUTPUT, 13, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), c6o.A03);
            jSONObject.put(A00(104, 16, 42), c6o.A02);
            jSONObject.put(A00(ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS, 13, ShapeTypes.WEDGE_ELLIPSE_CALLOUT), c6o.A00);
            if (IK.A1o(c7n)) {
                jSONObject.put(A00(200, 3, 82), c6o.A04);
            }
            String strA00 = z10 ? A00(61, 10, 0) : A00(71, 11, 55);
            int i10 = z10 ? A05 : A06;
            C04357t c04357t = new C04357t(strA00);
            c04357t.A05(jSONObject);
            c04357t.A03(1);
            c7n.A07().A9D(A00(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 5, 17), i10, c04357t);
        } catch (Throwable th2) {
            c7n.A07().A3S(th2);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A05(C7N c7n, String str, String str2, String str3, String str4, String str5, int i10, @Nullable String str6, @Nullable Long l10, @Nullable Long l11, @Nullable Integer num) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(ShapeTypes.CLOUD_CALLOUT, 14, 2), str);
            jSONObject.put(A00(ShapeTypes.FLOW_CHART_INPUT_OUTPUT, 13, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), str2);
            jSONObject.put(A00(104, 16, 42), str4);
            if (str6 != null) {
                jSONObject.put(A00(ShapeTypes.ACTION_BUTTON_MOVIE, 14, 42), str6);
            }
            if (l10 != null) {
                jSONObject.put(A00(82, 22, 14), String.valueOf(l10));
            }
            if (l11 != null) {
                jSONObject.put(A00(191, 9, 97), String.valueOf(l11));
            }
            if (num != null) {
                jSONObject.put(A00(ShapeTypes.FLOW_CHART_OR, 7, 18), String.valueOf(num));
            }
            jSONObject.put(A00(ShapeTypes.FLOW_CHART_ALTERNATE_PROCESS, 13, ShapeTypes.WEDGE_ELLIPSE_CALLOUT), str5);
            if (IK.A1o(c7n)) {
                jSONObject.put(A00(200, 3, 82), str3);
            }
            String message = A00(19, 19, 64);
            if (i10 == A03) {
                message = A00(38, 23, 64);
            } else if (i10 == A01) {
                message = A00(0, 19, 7);
            }
            C04357t c04357t = new C04357t(message);
            c04357t.A05(jSONObject);
            c04357t.A03(1);
            c7n.A07().A9D(A00(ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 5, 17), i10, c04357t);
        } catch (Throwable th2) {
            c7n.A07().A3S(th2);
        }
    }

    public static boolean A06(C7N c7n) {
        int iA06;
        if (c7n.A04().A8f()) {
            iA06 = 1;
        } else {
            iA06 = IM.A06(c7n);
        }
        if (iA06 == 0) {
            return false;
        }
        return iA06 <= 0 || c7n.A08().A00() <= 1.0d / ((double) iA06);
    }
}
