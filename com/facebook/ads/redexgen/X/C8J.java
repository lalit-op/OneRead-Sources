package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8J, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8J {
    public static HashMap<String, String> A00;
    public static byte[] A01;

    static {
        A03();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A01 = new byte[]{Field.BARCODE, Field.DDEAUTO, Field.DDEAUTO, 60, 43, Field.IMPORT, Field.GOTOBUTTON, 58, 118, 103, 103, 121, 118, 122, 114, Field.NUMWORDS, 10, 10, 12, 31, 8, 9, 14, 25, 2, 8, 0, 9, Field.GLOSSARY, Field.DDE, Field.ASK, Field.FILLIN, Field.DDEAUTO, 15, 19, Field.AUTONUMLGL, 41, 44, Field.BARCODE, Field.DATA, 41, 101, 114, 125, 114, 101, 106, 126, 119, 100, 115, 114, 104, 110, 111, 126, 104, 126, 126, 100, 98, 99, 114, 100, 105, Field.MACROBUTTON, 60, Field.AUTONUM, 32, 61, 59, Field.AUTONUM};
    }

    public static synchronized Map<String, String> A01(C7N c7n) {
        if (A00 != null) {
            return new HashMap(A00);
        }
        A00 = new HashMap<>();
        A00.put(A00(22, 6, 41), c7n.getPackageName());
        A02(c7n, A00);
        return new HashMap(A00);
    }

    public static synchronized Map<String, String> A02(C7N c7n, Map<String, String> map) {
        map.put(A00(41, 3, 83), A00(65, 7, 55));
        map.put(A00(44, 11, 68), c7n.A04().A80());
        map.put(A00(33, 2, 37), c7n.A04().A7z());
        map.put(A00(35, 6, 31), AnonymousClass82.A03);
        AnonymousClass82 anonymousClass82 = new AnonymousClass82(c7n);
        map.put(A00(15, 7, 63), anonymousClass82.A06());
        map.put(A00(8, 7, 82), anonymousClass82.A05());
        map.put(A00(0, 8, 27), String.valueOf(anonymousClass82.A04()));
        map.put(A00(28, 5, 7), anonymousClass82.A0A());
        map.put(A00(55, 10, 72), c7n.A08().A02());
        return map;
    }
}
