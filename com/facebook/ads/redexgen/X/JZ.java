package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JZ {
    public static Map<String, Long> A00;
    public static Map<String, Long> A01;
    public static Map<String, String> A02;

    @SuppressLint({"NotWrittenPrivateField"})
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05 = {"WcKxqk7L6BbuUQ1o7qmtmX6WSmYBceUW", "BgR1wHMut0LLHWxcn1vNnqjOmnDpA7yk", "nofrFHfyJT7pmG0QketyEOeNZ4PDBNqx", "tJ6rTzDc1vJYhzSuFM6hiX1fKi0tAXSV", "zeDIr51bIn8XcOdXOM6dVjfvh9EOKJZZ", "x4ZdmXYSSnH60B6WOaypztUTceO04NF4", "XXJyOaEVU", "eLFDRkAKNxNhqN4Dib4JBju5Hz9f2MYZ"};

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A04 = new byte[]{-35, 43, -14, -35, 43, -14, -35, Field.NUMCHARS, -14, -35, Field.NUMCHARS, -14, -35, Field.NUMCHARS, -22, 24, 25, 26, 22, -23, -19, -24, -20, 10, 0, 5, -2, -73, 3, -8, 10, 11, -73, -8, -5, -73, 9, -4, 10, 7, 6, 5, 10, -4, 5, 3, 18, -22, -1, 17, 18, -16, 3, 17, 14, 13, 12, 17, 3};
    }

    static {
        A04();
        A01 = new ConcurrentHashMap();
        A00 = new ConcurrentHashMap();
        A02 = new ConcurrentHashMap();
        A03 = false;
    }

    public static long A00(String str, JF jf2) {
        if (A01.containsKey(str)) {
            return A01.get(str).longValue();
        }
        int i10 = JY.A00[jf2.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return 15000L;
        }
        if (A05[3].charAt(17) != 'M') {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[0] = "cMCvtLXy3JUCQlBDXi74HNVnq0if4CLO";
        strArr[1] = "Rwzrrq0i3HxLUmTnjjMGp9p8g57hQdnu";
        if (i10 != 4) {
            return -1000L;
        }
        return 15000L;
    }

    public static String A02(C0703Ja c0703Ja) {
        JO.A05(A01(44, 15, 94), A01(22, 22, 87), A01(14, 8, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
        return A02.get(A03(c0703Ja));
    }

    public static String A03(C0703Ja c0703Ja) {
        Locale locale = Locale.US;
        Object[] objArr = new Object[5];
        objArr[0] = c0703Ja.A07();
        objArr[1] = c0703Ja.A05();
        objArr[2] = Integer.valueOf(c0703Ja.A06() == null ? 0 : c0703Ja.A06().A00());
        objArr[3] = Integer.valueOf(c0703Ja.A06() != null ? c0703Ja.A06().A01() : 0);
        objArr[4] = Integer.valueOf(c0703Ja.A04());
        return String.format(locale, A01(0, 14, ShapeTypes.CLOUD_CALLOUT), objArr);
    }

    public static void A05(long j10, C0703Ja c0703Ja) {
        A01.put(A03(c0703Ja), Long.valueOf(j10));
    }

    public static void A06(C0703Ja c0703Ja) {
        A00.put(A03(c0703Ja), Long.valueOf(System.currentTimeMillis()));
    }

    public static void A07(String str, C0703Ja c0703Ja) {
        A02.put(A03(c0703Ja), str);
    }

    public static boolean A08(C0703Ja c0703Ja) {
        if (A03) {
            return false;
        }
        String strA03 = A03(c0703Ja);
        if (!A00.containsKey(strA03)) {
            return false;
        }
        Long l10 = A00.get(strA03);
        if (A05[3].charAt(17) != 'M') {
            throw new RuntimeException();
        }
        A05[6] = "HNdF4hlEpt9Mz";
        return System.currentTimeMillis() - l10.longValue() < A00(strA03, c0703Ja.A05());
    }
}
