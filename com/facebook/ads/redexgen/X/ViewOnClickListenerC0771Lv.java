package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0771Lv implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ T0 A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{43, 41, Field.NUMWORDS, Field.DATA, 25, 34, 31, 25, 33};
    }

    public ViewOnClickListenerC0771Lv(T0 t10) {
        this.A00 = t10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0X(false, A00(0, 9, ShapeTypes.CLOUD));
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
