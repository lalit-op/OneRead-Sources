package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XK implements QE {
    public static byte[] A01;
    public final C1058Xb A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 127);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-2, -45, -20, -24, -45, -10, 21, 21, 18, -45, -8, 21, Field.NUMWORDS, 26, 15, 20, 13, -45, -6, 21, 17, 11, 20, 102, 100, 86, 99, 30, 82, Field.HYPERLINK, 86, Field.SHAPE, 101};
    }

    public XK(C1058Xb c1058Xb) {
        this.A00 = c1058Xb;
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public final Map<String, String> A5Y(boolean z10) {
        HashMap map = new HashMap();
        if (!C03985y.A00().A04()) {
            map.put(A00(0, 23, 39), C8N.A00().A01(this.A00, true).A7k());
        }
        map.put(A00(23, 10, ShapeTypes.ACCENT_BORDER_CALLOUT_1), C8R.A06(new AnonymousClass82(this.A00), this.A00, z10));
        return map;
    }
}
