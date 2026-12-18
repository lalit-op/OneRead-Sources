package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WU implements InterfaceC0520Be {
    public final long A00;
    public final C0519Bd A01;

    public WU(long j10) {
        this(j10, 0L);
    }

    public WU(long j10, long j11) {
        this.A00 = j10;
        this.A01 = new C0519Bd(j11 == 0 ? C0521Bf.A03 : new C0521Bf(0L, j11));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final long A6Y() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final C0519Bd A7a(long j10) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final boolean A8v() {
        return false;
    }
}
