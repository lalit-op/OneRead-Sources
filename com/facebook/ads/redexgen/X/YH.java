package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YH extends AbstractRunnableC0715Jo {
    public final /* synthetic */ YF A00;

    public YH(YF yf2) {
        this.A00 = yf2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0715Jo
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onAdClicked(this.A00.A01.A07());
        }
    }
}
