package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class H8 {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{64, Field.ADDRESSBLOCK, 74, 122, Field.TOA, 64, Field.MERGESEQ, 10, 23, 0, 48, 29, 10, 11, 6, 29};
    }

    public static long A00(H7 h10) {
        return h10.A5Z(A02(0, 7, 70), -1L);
    }

    @Nullable
    public static Uri A01(H7 h10) {
        String strA5b = h10.A5b(A02(7, 9, 12), (String) null);
        if (strA5b == null) {
            return null;
        }
        return Uri.parse(strA5b);
    }

    public static void A04(H9 h10) {
        h10.A01(A02(7, 9, 12));
    }

    public static void A05(H9 h10, long j10) {
        h10.A02(A02(0, 7, 70), j10);
    }

    public static void A06(H9 h10, Uri uri) {
        h10.A03(A02(7, 9, 12), uri.toString());
    }
}
