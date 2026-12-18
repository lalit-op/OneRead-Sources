package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class P0 {
    public static byte[] A00;
    public static String[] A01 = {"FlapraKYinr7Nj6zb2x", "Je7Oc75DeV26JYLGdoAYQBFZl5wXaWlc", "6eSxJX", "aEepWtzNMaW6JZj4waJ23HNf2aIS7LoC", "JwlyhY0m7wRpvvwBZvP15fqQyn91MpTE", "PlE1oLNOrYKtW3AWK6zlObYGaKJphnE8", "QTcNGp4T1DOVQL9", "izKSydL2onnSjNYNNJlTpUx2BXz"};

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = (byte) ((bArrCopyOfRange[i13] - i12) - 93);
            String[] strArr = A01;
            if (strArr[3].charAt(25) == strArr[4].charAt(25)) {
                throw new RuntimeException();
            }
            A01[7] = "ZkkNqMbSq2X5uLLX3N";
            bArrCopyOfRange[i13] = b10;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{18, 10, 13, 16, 10, 12, -6, 9, 9, -8, 7, -6, 6, -2, Field.PAGEREF, Field.ASK, Field.IMPORT, 42, 36, Field.ASK, 32, Field.DDEAUTO, 48, Field.PAGEREF, Field.ASK, Field.DDE, Field.GOTOBUTTON, Field.AUTONUMLGL, 41, Field.FILLIN, Field.GOTOBUTTON, 43, Field.NOTEREF, 76, Field.GOTOBUTTON, Field.AUTONUM, 34, Field.SYMBOL, Field.DATA, Field.AUTONUMLGL, 34, 19, 36, Field.ASK, 32, 23, 36, 17, 23, 32, 22, 34, 33, Field.NUMWORDS, 32, Field.ASK, -14, -18, -29, -5, -29, -28, -18, -25, -31, -16, -29, -17, -25, 13, -3, 12, -1, -1, 8, -7, 2, -1, 3, 1, 2, 14, -22, -38, -23, -36, -36, -27, -42, -18, -32, -37, -21, -33, -48, -63, -56, -68, -45, -62, -49, -48, -58, -52, -53, 13, -1, 13, 13, 3, 9, 8, -7, 3, -2};
    }

    static {
        A02();
    }

    public static Map<String, String> A01(C7N c7n, String str, String str2) {
        HashMap map = new HashMap();
        AnonymousClass82 anonymousClass82 = new AnonymousClass82(c7n);
        int i10 = c7n.getResources().getDisplayMetrics().widthPixels;
        int i11 = c7n.getResources().getDisplayMetrics().heightPixels;
        map.put(A00(105, 10, 61), c7n.A08().A02());
        map.put(A00(56, 13, 37), str2);
        map.put(A00(40, 16, 85), str);
        map.put(A00(14, 12, 100), String.valueOf(anonymousClass82.A09()));
        map.put(A00(82, 12, 26), String.valueOf((int) (i10 / Kk.A02)));
        map.put(A00(69, 13, 61), String.valueOf((int) (i11 / Kk.A02)));
        map.put(A00(32, 2, ShapeTypes.ELLIPSE_RIBBON), c7n.A04().A7z());
        map.put(A00(34, 6, 102), AnonymousClass82.A03);
        map.put(A00(26, 6, 105), Locale.getDefault().toString());
        map.put(A00(94, 11, 0), A00(0, 6, ShapeTypes.VERTICAL_SCROLL));
        map.put(A00(6, 8, 60), anonymousClass82.A05());
        return map;
    }
}
