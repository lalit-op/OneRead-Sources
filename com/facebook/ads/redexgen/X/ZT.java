package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZT extends K1 {
    public final /* synthetic */ F6 A00;
    public final /* synthetic */ C02891q A01;
    public final /* synthetic */ C0580Eb A02;

    public ZT(C0580Eb c0580Eb, C02891q c02891q, F6 f10) {
        this.A02 = c0580Eb;
        this.A01 = c02891q;
        this.A00 = f10;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.A00 = null;
        AdErrorType adErrorType = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0E().A4c(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
        this.A02.A06.A0G(new JA(adErrorType, ""));
    }
}
