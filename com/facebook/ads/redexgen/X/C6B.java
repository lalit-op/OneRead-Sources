package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6B {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06;
    public final C6C A00;
    public final C6D A01;
    public final C1058Xb A02;
    public final InterfaceC0884Qf A03;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Field.DDEAUTO, 56, 19, 41, Field.AUTONUMOUT, 56, Field.USERADDRESS, Field.DDE, Field.BARCODE};
    }

    static {
        A01();
        A06 = C6B.class.getSimpleName();
    }

    public C6B(C1058Xb c1058Xb, InterfaceC0629Ga interfaceC0629Ga, C6C c6c, C6D c6d) {
        this.A02 = c1058Xb;
        this.A03 = interfaceC0629Ga.A4R(EnumC0885Qg.A06);
        this.A00 = c6c;
        this.A01 = c6d;
        this.A03.A3G(new C1067Xk(this));
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A02() {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A03.A8r()) {
                this.A02.A04().A8f();
                return;
            }
            String btExtras = this.A03.A6P().optString(A00(0, 9, 62));
            if (!TextUtils.isEmpty(btExtras)) {
                this.A00.A04(this.A02, btExtras);
                if (!A04 || IK.A0h(this.A02)) {
                    A04 = true;
                    this.A01.A07();
                }
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
