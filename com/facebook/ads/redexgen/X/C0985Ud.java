package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0985Ud extends C0634Gh {
    public static byte[] A01;
    public final String A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{120, -99, -91, -112, -101, -104, -109, Field.AUTOTEXT, -110, -98, -99, -93, -108, -99, -93, Field.AUTOTEXT, -93, -88, -97, -108, 105, Field.AUTOTEXT};
    }

    public C0985Ud(String str, C0630Gb c0630Gb) {
        super(A00(0, 22, 24) + str, c0630Gb, 1);
        this.A00 = str;
    }
}
