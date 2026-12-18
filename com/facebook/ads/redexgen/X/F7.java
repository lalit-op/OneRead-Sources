package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class F7 extends AbstractC1110Ze {
    public final /* synthetic */ int A00;
    public final /* synthetic */ F6 A01;
    public final /* synthetic */ C1122Zq A02;
    public final /* synthetic */ C0599Eu A03;
    public final /* synthetic */ C1059Xc A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7(F6 f10, boolean z10, C1059Xc c1059Xc, C0599Eu c0599Eu, C1122Zq c1122Zq, int i10) {
        super(z10);
        this.A01 = f10;
        this.A04 = c1059Xc;
        this.A03 = c0599Eu;
        this.A02 = c1122Zq;
        this.A00 = i10;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1110Ze
    public final void A00() {
        this.A01.A01.ACT(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1110Ze
    public final void A01(boolean z10) {
        F6.A0D = null;
        if (z10) {
            this.A04.A00().AEm(this.A03.A0m(), this.A02.A0f());
        }
        if (this.A00 == 0) {
            this.A01.A0C.set(true);
            this.A01.A01.ACQ(this.A01);
        }
        this.A01.A0B(this.A04, this.A02, this.A00 + 1);
    }
}
