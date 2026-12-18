package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class KH implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C1059Xc A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.WEDGE_ROUND_RECT_CALLOUT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{97, 122, 125, 98, 97, 99, 104, 99, 116, 111, 101};
    }

    public KH(C1059Xc c1059Xc) {
        this.A00 = c1059Xc;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            C04357t c04357t = new C04357t(A00(0, 4, 88));
            c04357t.A03(1);
            c04357t.A04(1);
            c04357t.A08(false);
            this.A00.A07().A9D(A00(4, 7, ShapeTypes.BORDER_CALLOUT_2), C04347s.A1Y, c04357t);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
