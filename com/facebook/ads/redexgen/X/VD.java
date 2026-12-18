package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VD implements InterfaceC0593Eo {
    public final int A00;
    public final /* synthetic */ BR A01;

    public VD(BR br, int i10) {
        this.A01 = br;
        this.A00 = i10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0593Eo
    public final boolean A8r() {
        return this.A01.A0S(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0593Eo
    public final void A9j() throws IOException {
        this.A01.A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0593Eo
    public final int ADs(C9S c9s, C1037Wg c1037Wg, boolean z10) {
        return this.A01.A0P(this.A00, c9s, c1037Wg, z10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0593Eo
    public final int AFI(long j10) {
        return this.A01.A0O(this.A00, j10);
    }
}
