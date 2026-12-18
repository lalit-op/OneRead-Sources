package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class E4 extends AbstractC0795Mt {
    public final /* synthetic */ C5R A00;

    public E4(C5R c5r) {
        this.A00 = c5r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(NC nc2) {
        if (this.A00.A08 != null) {
            C0971Tp.A0L(this.A00.A08.getInternalNativeAd()).A1c(true, true);
        }
        this.A00.A00.onPlayed();
    }
}
