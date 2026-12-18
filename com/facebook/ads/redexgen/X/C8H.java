package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.File;
import java.util.Arrays;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8H {
    public static byte[] A00;
    public static String[] A01 = {"Zl9Gy", "71kQi3IibsstuH4HIc9NqplK3KKhyeB5", "mg3crekamZV3aPoxR2E4kv0bqU3kjrTA", "tDWcsuqYwEAdFujtzhVkOh2ka7NI4A0", "PNHzgcYnRnalJ1JX3eWvzB80MfZWvl", "qlQSSPcQAlkQmsVxSKI5q3x7hOoP3mTT", "zrCnzE5ZwKYUMsAQc774FEfNlTnoEqKy", "Bh9hDulTgnsRRUxUYqeR6BXC7"};
    public static final String A02;
    public static final AtomicBoolean A03;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{19, Field.FILLIN, Field.LISTNUM, 78, Field.ADDIN, Field.TOA, Field.DATA, Field.ADVANCE, Field.FORMDROPDOWN, Field.MERGESEQ, 78, 76, Field.DATA, Field.DOCPROPERTY, Field.MERGESEQ, Field.AUTOTEXTLIST, 86, 80, Field.MERGESEQ, 7, 58, 43, Field.GOTOBUTTON, 7, Field.TOA, Field.BIDIOUTLINE, 80, Field.FORMDROPDOWN, Field.HTMLCONTROL, 7, 77, 86, Field.AUTOTEXTLIST, 7, Field.SHAPE, 31, 29, 14, 33, 21, 24, 16, 43, 32, Field.PAGEREF, Field.NUMCHARS, 17, -34, 10, 16, 7, -1, -69, 9, 10, 15, -69, -4, -1, -1, -69, 11, -4, 13, -4, 8, 0, 15, 0, 13, -43, -82, -81, -84, -65, -79, 41, Field.ADDIN, Field.AUTOTEXTLIST, 80, Field.FILESIZE, Field.HYPERLINK, Field.FORMDROPDOWN, 86, -3, Field.NUMWORDS, 36, Field.GLOSSARY, Field.QUOTE, Field.PAGEREF, 42, 31, Field.PAGEREF, 36, 7, -24, -6, -2, 13, 8, -4, 16, 6, 23, 2, 59, 74, 74, Field.SYMBOL, 77, 78, 59, 76, 78, Field.BARCODE, Field.USERADDRESS, Field.SYMBOL, 76, Field.BARCODE, 59, 77, Field.TOA, Field.NOTEREF, 43, Field.USERADDRESS, Field.GOTOBUTTON, Field.AUTONUMLGL, Field.DDE, Field.DATA, 61, Field.SECTIONPAGES, Field.SYMBOL, Field.DDEAUTO, 10, 11, 8, Field.NUMWORDS, 13, 5, Field.NUMCHARS, 7, 18, Field.NUMWORDS, 11, Field.FILESIZE, Field.INCLUDEPICTURE, 76, Field.INCLUDEPICTURE, 80, Field.FORMCHECKBOX, Field.SECTION, Field.AUTONUMOUT, 60, 60, Field.AUTONUMOUT, Field.SYMBOL, Field.GOTOBUTTON, 44, 64, Field.EQ, 56, Field.SECTION, Field.MERGESEQ, Field.IMPORT, 60, 61, 58, 77, Field.BARCODE, Field.BARCODE, Field.SYMBOL, 58, Field.INCLUDETEXT, 61, Field.ADDIN, Field.HTMLCONTROL, Field.FORMCHECKBOX, 77, Field.DOCPROPERTY, Field.ADDRESSBLOCK, Field.ASK, Field.NUMWORDS, 31, 23, 44, 33, 32, 23, 17, 33, 24, 24, Field.PAGEREF, 23, Field.ASK, 59, Field.AUTONUMOUT, Field.EQ, Field.AUTONUMOUT, Field.AUTONUMLGL, 61, Field.AUTONUMOUT};
    }

    static {
        A06();
        A02 = C8H.class.getSimpleName();
        A03 = new AtomicBoolean();
    }

    public static int A00() {
        return TimeZone.getDefault().getRawOffset();
    }

    public static long A01(C7N c7n) {
        try {
            PackageManager packageManager = c7n.getPackageManager();
            if (packageManager == null) {
                return -1L;
            }
            return new File(packageManager.getApplicationInfo(c7n.getPackageName(), 0).publicSourceDir).length();
        } catch (Exception e4) {
            if (A03.compareAndSet(false, true)) {
                c7n.A07().A9C(A02(144, 7, ShapeTypes.WEDGE_RECT_CALLOUT), C04347s.A1E, new C04357t(e4));
            }
            return -1L;
        }
    }

    @Nullable
    public static String A03(Context context) {
        try {
            java.lang.reflect.Field buildType = Class.forName(context.getPackageName() + A02(0, 12, ShapeTypes.ELLIPSE_RIBBON)).getDeclaredField(A02(37, 10, 99));
            return (String) buildType.get(null);
        } catch (Exception unused) {
            return A02(94, 3, 80);
        }
    }

    public static String A04(Context context) {
        try {
            java.lang.reflect.Field buildType = Class.forName(context.getPackageName() + A02(0, 12, ShapeTypes.ELLIPSE_RIBBON)).getDeclaredField(A02(71, 5, 1));
            return String.valueOf(buildType.getBoolean(null));
        } catch (Exception unused) {
            return A02(94, 3, 80);
        }
    }

    public static String A05(C7N c7n) {
        JSONObject jSONObject = new JSONObject();
        A07(c7n, jSONObject, A02(ShapeTypes.GEAR_9, 6, ShapeTypes.VERTICAL_SCROLL), String.valueOf(A08()));
        A07(c7n, jSONObject, A02(97, 8, 52), String.valueOf(A01(c7n)));
        A07(c7n, jSONObject, A02(ShapeTypes.MATH_EQUAL, 15, 73), String.valueOf(A00()));
        A07(c7n, jSONObject, A02(105, 18, ShapeTypes.BORDER_CALLOUT_3), String.valueOf(KB.A01(c7n)));
        A07(c7n, jSONObject, A02(ShapeTypes.ACTION_BUTTON_BLANK, 13, 111), String.valueOf(A09(c7n)));
        A07(c7n, jSONObject, A02(ShapeTypes.FLOW_CHART_DECISION, 11, 61), A04(c7n));
        A07(c7n, jSONObject, A02(ShapeTypes.RIBBON_2, 10, 96), A03(c7n));
        return jSONObject.toString();
    }

    public static void A07(C7N c7n, JSONObject jSONObject, String str, @Nullable String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e4) {
            if (c7n.A04().A8f()) {
                Log.e(A02, A02(47, 24, 50), e4);
            }
        }
    }

    public static boolean A08() {
        String str = Build.FINGERPRINT;
        String strA02 = A02(144, 7, ShapeTypes.WEDGE_RECT_CALLOUT);
        if (!str.contains(strA02) && !Build.FINGERPRINT.startsWith(A02(195, 7, 93))) {
            String str2 = Build.MODEL;
            String strA03 = A02(ShapeTypes.FLOW_CHART_MERGE, 10, 100);
            boolean zContains = str2.contains(strA03);
            String[] strArr = A01;
            if (strArr[2].charAt(18) != strArr[1].charAt(18)) {
                String[] strArr2 = A01;
                strArr2[2] = "pyp5tHHiNqtWEHhOUDcaxWXpzbT8klnO";
                strArr2[1] = "oLUMgMxReJrH8Y2AxnJ9tXY49GWGMSpB";
                if (!zContains) {
                    String str3 = Build.MODEL;
                    if (A01[3].length() == 31) {
                        A01[3] = "kPRAmUopJCVKL3kgnj9rN6E7NTwJXhY";
                        if (!str3.contains(A02(76, 8, ShapeTypes.RIBBON_2)) && !Build.MODEL.contains(A02(12, 25, ShapeTypes.LEFT_RIGHT_RIBBON)) && !Build.MANUFACTURER.contains(A02(84, 10, 77)) && ((!Build.BRAND.startsWith(strA02) || !Build.DEVICE.startsWith(strA02)) && !strA03.equals(Build.PRODUCT))) {
                            return false;
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    public static boolean A09(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }
}
