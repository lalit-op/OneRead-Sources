package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YJ extends AbstractRunnableC0715Jo {
    public final /* synthetic */ YF A00;
    public final /* synthetic */ JA A01;

    public YJ(YF yf2, JA ja2) {
        this.A00 = yf2;
        this.A01 = ja2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0715Jo
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onError(this.A00.A01.A07(), KW.A00(this.A01));
        }
    }
}
