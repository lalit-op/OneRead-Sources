package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0752Lc {
    public static byte[] A00;
    public static final String A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{100, -105, -126, -124, -113, -109, -120, -114, -115, Field.BARCODE, -120, -115, Field.BARCODE, -110, -126, -111, -124, -124, -115, Field.BARCODE, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, Field.BARCODE, -126, -121, -124, -126, -118, Field.MERGESEQ, Field.BARCODE, -128, -110, -110, -108, -116, -120, -115, -122, Field.BARCODE, -120, -115, -109, -124, -111, -128, -126, -109, -120, -107, -124, 77, -103, -104, -96, -114, -101, -46, -55, -45, -53, -39};
    }

    static {
        A01();
        A01 = C0752Lc.class.getSimpleName();
    }

    public static boolean A02(C1059Xc c1059Xc) {
        return A03(c1059Xc) && C0753Ld.A03(c1059Xc);
    }

    public static boolean A03(C1059Xc c1059Xc) {
        if (c1059Xc == null) {
            return true;
        }
        try {
            PowerManager powerManager = (PowerManager) c1059Xc.getSystemService(A00(60, 5, 18));
            if (Build.VERSION.SDK_INT >= 20) {
                return powerManager.isInteractive();
            }
            return powerManager.isScreenOn();
        } catch (Exception e4) {
            Log.e(A01, A00(0, 60, 8), e4);
            c1059Xc.A07().A9C(A00(65, 5, 73), C04347s.A2R, new C04357t(e4));
            return true;
        }
    }
}
