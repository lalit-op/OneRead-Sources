package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1152aK extends AbstractC02530f {
    public static byte[] A01;
    public static final String A02;
    public final Uri A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.HYPERLINK, 115, 123, 126, 119, 118, Field.GOTOBUTTON, -122, -127, Field.GOTOBUTTON, -127, -126, 119, -128, Field.GOTOBUTTON, 126, 123, -128, 125, Field.GOTOBUTTON, -121, -124, 126, 76, Field.GOTOBUTTON};
    }

    static {
        A01();
        A02 = C1152aK.class.getSimpleName();
    }

    public C1152aK(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, Uri uri) {
        super(c1059Xc, interfaceC0677Ia, str);
        this.A00 = uri;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02530f
    public final void A0C() {
        try {
            KS.A0A(new KS(), super.A00, this.A00, this.A02);
        } catch (Exception unused) {
            String str = A00(0, 25, 17) + this.A00.toString();
        }
    }
}
