package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0709Jh {
    public static byte[] A00;
    public static String[] A01 = {"DRlsPwjpEwtNoZv5ySnxf", "lqEqsXUgP0JMZJfgrKxewN2wIWHzYKcc", "dBjDOWAGvP7mSKAaP52zl", "ype", "mP5mKraLiX8XnVkHST8LkS5AYOMnukgh", "WxiRHArz5NNbCsZRJT7jzOWIY3Iz", "jBZrwNF22PwjCa8Ii6ulb8rFZ5hC5AS6", "qRbUwr6kgq5VO8gbp3xyKAMHfEJZ"};
    public static final AtomicReference<String> A02;
    public static final AtomicReference<String> A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A00 = new byte[]{118, 98, 123, 116, 126, 116, 120, 126, 116, 121, 125, 116, 116, 122, 116, 125, 124, 98, Field.GLOSSARY, 56, 42, Field.USERADDRESS, Field.NOTEREF, 6, 3, 9, 16, 56, 11, 8, 0, 0, 14, 9, 0, Field.NOTEREF, 12, Field.SECTIONPAGES, Field.FORMCHECKBOX, 77, Field.ADVANCE, 124, 80, Field.LISTNUM, 77, 64, 17, 111, Field.DDEAUTO, Field.PAGEREF, Field.AUTONUMOUT, Field.IMPORT, Field.GLOSSARY, Field.GOTOBUTTON, 43, 31, 33, 36, Field.MACROBUTTON, 31, Field.QUOTE, Field.GLOSSARY, Field.DDE, Field.DDE, Field.GLOSSARY, Field.DDEAUTO, Field.HYPERLINK, Field.INCLUDETEXT, Field.INCLUDETEXT, 64, Field.INCLUDEPICTURE, 10, 31, 31, Field.CONTROL, Field.SECTIONPAGES, Field.ADDIN, 64, Field.HYPERLINK, 21, Field.INCLUDEPICTURE, 30, 86, Field.ADDIN, Field.FORMDROPDOWN, Field.DOCPROPERTY, 82, Field.SHAPE, Field.SHAPE, Field.HTMLCONTROL, 30, Field.FORMDROPDOWN, Field.SHAPE, Field.ADDRESSBLOCK, 4, 24, 24, Field.NUMCHARS, 31, 86, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, Field.NUMWORDS, Field.NUMWORDS, Field.NUMWORDS, Field.TOA, 31, Field.SECTIONPAGES, 10, 13, 15, 9, 14, 3, 3, 7, Field.SECTIONPAGES, 15, 3, 1, Field.FORMDROPDOWN, Field.FORMDROPDOWN, Field.FORMDROPDOWN};
    }

    static {
        A09();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>();
    }

    public static String A01(C7N c7n) {
        return A05(c7n) + A00(47, 19, 24);
    }

    public static String A02(C7N c7n) {
        String loggingEndpointPrefix = IK.A0R(c7n);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A07(c7n, loggingEndpointPrefix));
        String loggingEndpointPrefix2 = A00(22, 14, 63);
        sb2.append(loggingEndpointPrefix2);
        String loggingEndpointPrefix3 = sb2.toString();
        return loggingEndpointPrefix3;
    }

    public static String A03(C7N c7n) {
        return A05(c7n) + A00(1, 21, 21);
    }

    public static String A04(C7N c7n) {
        String syncEndpointPrefix = IK.A0S(c7n);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A07(c7n, syncEndpointPrefix));
        String syncEndpointPrefix2 = A00(36, 11, ShapeTypes.RIBBON_2);
        sb2.append(syncEndpointPrefix2);
        String syncEndpointPrefix3 = sb2.toString();
        return syncEndpointPrefix3;
    }

    public static String A05(C7N c7n) {
        String str = A02.get();
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String urlOverride = A00(66, 28, 104);
        return A06(c7n, urlOverride);
    }

    public static String A06(C7N c7n, String str) {
        String string;
        String strA7x = c7n.A04().A7x();
        Locale locale = Locale.US;
        Object[] objArr = new Object[1];
        if (TextUtils.isEmpty(strA7x)) {
            string = A00(0, 0, 29);
        } else {
            StringBuilder sb2 = new StringBuilder();
            String prefix = A00(0, 1, 0);
            sb2.append(prefix);
            sb2.append(strA7x);
            string = sb2.toString();
        }
        objArr[0] = string;
        if (A01[4].charAt(27) == 'a') {
            throw new RuntimeException();
        }
        A01[1] = "Rtsd39h1DjNUt9rd7OM3RjcgvmtBKqBR";
        String prefix2 = String.format(locale, str, objArr);
        return prefix2;
    }

    public static String A07(C7N c7n, String str) {
        String str2 = A03.get();
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String urlOverride = A00(94, 26, 52);
        return A08(A06(c7n, urlOverride), str);
    }

    public static String A08(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str.replace(A00(ShapeTypes.CLOUD_CALLOUT, 3, ShapeTypes.ELLIPSE_RIBBON), str2);
    }
}
