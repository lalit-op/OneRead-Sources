package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1107Zb extends K1 {
    public final /* synthetic */ AbstractC1106Za A00;
    public final /* synthetic */ JA A01;

    public C1107Zb(AbstractC1106Za abstractC1106Za, JA ja2) {
        this.A00 = abstractC1106Za;
        this.A01 = ja2;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A00.A0B.A0E().A4c(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A06 != null) {
            this.A00.A06.A0G(this.A01);
        }
    }
}
