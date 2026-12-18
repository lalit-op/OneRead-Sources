package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Y1 extends AbstractRunnableC0715Jo {
    public final /* synthetic */ Y0 A00;

    public Y1(Y0 y7) {
        this.A00 = y7;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0715Jo
    public final void A01() {
        if (this.A00.A01.A00.A00() != null) {
            this.A00.A01.A00.A00().onAdsLoaded();
        }
    }
}
