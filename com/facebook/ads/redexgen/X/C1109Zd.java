package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1109Zd extends K1 {
    public static byte[] A03;
    public final /* synthetic */ C1142aA A00;
    public final /* synthetic */ C02891q A01;
    public final /* synthetic */ C0598Et A02;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{32, 5, 0, 17, 21, 4, 19, Field.SECTION, 21, 8, 12, 4, 14, 20, 21, Field.AUTOTEXT};
    }

    public C1109Zd(C0598Et c0598Et, C02891q c02891q, C1142aA c1142aA) {
        this.A02 = c0598Et;
        this.A01 = c02891q;
        this.A00 = c1142aA;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.AAv(new JA(AdErrorType.NETWORK_ERROR, A00(0, 16, 43)));
    }
}
