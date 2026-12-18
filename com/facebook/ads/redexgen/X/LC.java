package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LC {
    public static byte[] A00;
    public static String[] A01 = {"XEo7ApDkixomJl", "UTo8fMhBtcAYVBkj97ZdrNE79DqyVdeE", "qjsfLXTzdQjFcrr1MQWDVCv1RezJVkpD", "uyyak5D0vLW0qS4el0H9V3NvWvs7WmEw", "dfkt", "aZ9WVO7oGzsQrfntNmAENBSB60kWMi8d", "vBzt6OuEytEA3fr2a70IMY3R4BM3PC0Z", "3Sjf17E3qVEfPkL5Ydo7ZoDPJxNqRPuV"};

    @VisibleForTesting
    public static final LB A02 = null;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{-76, -67, -62, -11, Field.ADVANCE, Field.ADDIN, Field.DOCPROPERTY, 86, Field.CONTROL, -83, -53, -40, -111, -34, -118, -48, -39, -36, -41, -53, -34, -118, -34, -45, -41, -49, -104};
    }

    static {
        A07();
    }

    public static long A00() {
        LB lb2 = A02;
        if (lb2 != null) {
            return lb2.A4j();
        }
        return System.currentTimeMillis();
    }

    public static long A01(long j10) {
        if (j10 == -1) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String[] strArr = A01;
        if (strArr[1].charAt(28) != strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        A01[3] = "urCZ1k15svGSg9r6LMSBF5zX9epx6b4x";
        return jCurrentTimeMillis - j10;
    }

    public static String A02(double d) {
        try {
            return String.format(Locale.US, A03(0, 4, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT), Double.valueOf(d));
        } catch (Exception e4) {
            Log.e(LC.class.getSimpleName(), A03(9, 18, 81), e4);
            return A03(4, 5, 10);
        }
    }

    public static String A04(long j10) {
        return String.valueOf(A01(j10));
    }

    @Deprecated
    public static String A05(long j10) {
        return A02(j10 / 1000.0d);
    }

    public static String A06(long j10) {
        return Long.toString(j10);
    }
}
