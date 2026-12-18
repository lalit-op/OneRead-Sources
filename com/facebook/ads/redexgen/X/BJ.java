package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class BJ extends AbstractC1036Wf implements FR {
    public long A00;
    public FR A01;

    public abstract void A08();

    @Override // com.facebook.ads.redexgen.X.AbstractC0502Ak
    public final void A07() {
        super.A07();
        this.A01 = null;
    }

    public final void A09(long j10, FR fr, long j11) {
        super.A01 = j10;
        this.A01 = fr;
        if (j11 == Long.MAX_VALUE) {
            j11 = super.A01;
        }
        this.A00 = j11;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final List<FQ> A6H(long j10) {
        return this.A01.A6H(j10 - this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final long A6i(int i10) {
        return this.A01.A6i(i10) + this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A6j() {
        return this.A01.A6j();
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A7A(long j10) {
        return this.A01.A7A(j10 - this.A00);
    }
}
