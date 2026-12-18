package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class FA extends AbstractC0941Sk {
    public static byte[] A02;
    public final /* synthetic */ C1142aA A00;
    public final /* synthetic */ C1132a0 A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-113, -68, -68, -71, -68, 106, -81, -62, -81, -83, -65, -66, -77, -72, -79, 106, -85, -83, -66, -77, -71, -72, 2, -2, -3, 0};
    }

    public FA(C1142aA c1142aA, C1132a0 c1132a0) {
        this.A00 = c1142aA;
        this.A01 = c1132a0;
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void AAF() {
        this.A00.A0E = true;
        if (!this.A00.A0F) {
            return;
        }
        this.A00.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0941Sk, com.facebook.ads.redexgen.X.N3
    public final void AAV(String str, Map<String, String> extraData) {
        this.A00.A03.A0E().A3Z();
        Uri uriA00 = KT.A00(str);
        if (A00(22, 4, 82).equals(uriA00.getScheme()) && C02540g.A04(uriA00.getAuthority()) && this.A00.A00 != null) {
            this.A00.A00.AAO(this.A00);
        }
        AbstractC02530f adAction = C02540g.A00(this.A00.A03, this.A00.A04, this.A01.A6B(), uriA00, extraData);
        if (adAction == null) {
            return;
        }
        try {
            this.A00.A03.A0E().A3W();
            adAction.A0C();
        } catch (Exception e4) {
            Log.e(C1142aA.A0I, A00(0, 22, 0), e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0941Sk, com.facebook.ads.redexgen.X.N3
    public final void ABC() {
        this.A00.A03.A0E().A3a(this.A00.A01 != null);
        if (this.A00.A01 == null) {
            return;
        }
        this.A00.A01.A02();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0941Sk, com.facebook.ads.redexgen.X.N3
    public final void ABu() {
        this.A00.A03.A0E().A3c();
        this.A00.A01.A07();
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void ADD() {
    }
}
