package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2E {
    public static C2D A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{58, Field.AUTONUM, Field.AUTONUMOUT, 119, Field.BARCODE, 56, 58, 60, 59, Field.AUTONUM, Field.AUTONUM, Field.GOTOBUTTON, 119, 56, 61, 42, 119, 24, 29, 6, 11, Field.NUMCHARS, 9, 22, 11, 13, 16, 23, 30, 6, 26, 22, 23, 31, 16, 30};
    }

    public static C2D A00(C1058Xb c1058Xb) {
        if (A00 == null) {
            synchronized (C2D.class) {
                if (A00 == null) {
                    A00 = new C2D(new Z4(c1058Xb.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(0, 36, ShapeTypes.ACCENT_BORDER_CALLOUT_3), c1058Xb), 0)));
                }
            }
        }
        return A00;
    }
}
