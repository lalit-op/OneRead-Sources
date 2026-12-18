package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class W5 implements InterfaceC0520Be {
    public final /* synthetic */ W4 A00;

    public W5(W4 w10) {
        this.A00 = w10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final long A6Y() {
        return this.A00.A0B.A03(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final C0519Bd A7a(long granule) {
        if (granule != 0) {
            long jA04 = this.A00.A0B.A04(granule);
            W4 w10 = this.A00;
            return new C0519Bd(new C0521Bf(granule, w10.A00(w10.A09, jA04, 30000L)));
        }
        return new C0519Bd(new C0521Bf(0L, this.A00.A09));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final boolean A8v() {
        return true;
    }
}
