package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZZ extends K1 {
    public final /* synthetic */ C1141a9 A00;
    public final /* synthetic */ C02891q A01;
    public final /* synthetic */ C0597Es A02;

    public ZZ(C0597Es c0597Es, C02891q c02891q, C1141a9 c1141a9) {
        this.A02 = c0597Es;
        this.A01 = c02891q;
        this.A00 = c1141a9;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.A00 = null;
        JA jaA00 = JA.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0E().A4c(jaA00.A03().getErrorCode(), jaA00.A04());
        this.A02.A06.A0G(jaA00);
    }
}
