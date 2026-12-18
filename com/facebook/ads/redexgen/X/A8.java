package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class A8 extends NY {
    public static byte[] A01;
    public final /* synthetic */ C0955Sy A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.NOTEREF, Field.CONTROL, Field.LISTNUM, Field.HTMLCONTROL, Field.ADDIN, 119, 80, 74, Field.HTMLCONTROL, 76, 77, 74, Field.CONTROL, 74, Field.SHAPE, 82, 123, Field.NOTEREF, Field.HTMLCONTROL, 80, 74};
    }

    public A8(C0955Sy c0955Sy) {
        this.A00 = c0955Sy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(C04186z c04186z) {
        this.A00.A06.A3u(A00(0, 21, 1), c04186z);
    }
}
