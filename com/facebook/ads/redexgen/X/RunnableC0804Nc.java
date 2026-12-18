package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0804Nc implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ AnonymousClass95 A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.BARCODE, 0, 13, 12, 6, Field.SYMBOL, 5, 8, 16, 11, 8, 10, 2, 44, Field.NUMWORDS, Field.NUMWORDS, 6, Field.NUMWORDS};
    }

    public RunnableC0804Nc(AnonymousClass95 anonymousClass95) {
        this.A00 = anonymousClass95;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A0M.ACz(A00(0, 18, 110));
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
