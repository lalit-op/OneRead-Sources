package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Y2 extends AbstractRunnableC0715Jo {
    public final /* synthetic */ C1082Xz A00;
    public final /* synthetic */ JA A01;

    public Y2(C1082Xz c1082Xz, JA ja2) {
        this.A00 = c1082Xz;
        this.A01 = ja2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0715Jo
    public final void A01() {
        if (this.A00.A00.A00() != null) {
            this.A00.A00.A00().onAdError(KW.A00(this.A01));
        }
    }
}
