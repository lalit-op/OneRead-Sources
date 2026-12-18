package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0823Nv implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ SG A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{31, 34, 34, Field.QUOTE, Field.GOTOBUTTON, 31, Field.FILLIN, 42, Field.EQ};
    }

    public ViewOnClickListenerC0823Nv(SG sg2) {
        this.A00 = sg2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0H) {
                return;
            }
            this.A00.A0F.A02(A00(0, 9, 76));
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
