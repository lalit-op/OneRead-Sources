package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0524Bj {
    public final InterfaceC0523Bh A00;

    public abstract void A0B(C0655Hc c0655Hc, long j10) throws C9Y;

    public abstract boolean A0C(C0655Hc c0655Hc) throws C9Y;

    public AbstractC0524Bj(InterfaceC0523Bh interfaceC0523Bh) {
        this.A00 = interfaceC0523Bh;
    }

    public final void A00(C0655Hc c0655Hc, long j10) throws C9Y {
        if (A0C(c0655Hc)) {
            A0B(c0655Hc, j10);
        }
    }
}
