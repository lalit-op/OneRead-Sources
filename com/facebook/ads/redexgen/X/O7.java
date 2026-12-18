package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class O7 implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ AbstractC04648x A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.INCLUDEPICTURE, Field.BIDIOUTLINE, Field.ADDIN, 80, Field.LISTNUM};
    }

    public O7(AbstractC04648x abstractC04648x) {
        this.A00 = abstractC04648x;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.getCtaButton().A09(A00(0, 5, 7));
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
