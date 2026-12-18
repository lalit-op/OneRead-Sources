package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1146aE extends K1 {
    public final /* synthetic */ C1145aD A00;
    public final /* synthetic */ C04628v A01;

    public C1146aE(C1145aD c1145aD, C04628v c04628v) {
        this.A00 = c1145aD;
        this.A01 = c04628v;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A00.A00.A09();
        if (this.A00.A00.A0A != null) {
            this.A01.setAdViewabilityChecker(this.A00.A00.A0A);
            this.A00.A00.A0A.A0U();
        }
    }
}
