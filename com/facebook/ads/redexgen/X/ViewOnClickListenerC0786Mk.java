package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0786Mk implements View.OnClickListener {
    public static byte[] A02;
    public final /* synthetic */ C1059Xc A00;
    public final /* synthetic */ C0788Mm A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, 20, 33, 18, 20, 22, Field.FILLIN, Field.NUMCHARS, 41, Field.NUMCHARS, Field.FILLIN, 44, -60, -47, -57, -43, -46, -52, -57, -111, -52, -47, -41, -56, -47, -41, -111, -60, -58, -41, -52, -46, -47, -111, -71, -84, -88, -70};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(this.A01.A06) && !A00(0, 11, 35).equals(this.A01.A06)) {
                Intent intent = new Intent(A00(22, 26, 33), KT.A00(this.A01.A06));
                intent.addFlags(268435456);
                this.A00.A0E().A8N();
                try {
                    KG.A0B(this.A00, intent);
                } catch (KE e4) {
                    Throwable cause = e4.getCause();
                    KE cause2 = e4;
                    if (cause != null) {
                        cause2 = e4.getCause();
                    }
                    this.A00.A07().A9C(A00(11, 11, ShapeTypes.BORDER_CALLOUT_3), C04347s.A00, new C04357t(cause2));
                }
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }

    public ViewOnClickListenerC0786Mk(C0788Mm c0788Mm, C1059Xc c1059Xc) {
        this.A01 = c0788Mm;
        this.A00 = c1059Xc;
    }
}
