package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HC implements InterfaceC0895Qq {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0895Qq
    public final long A4i() {
        return System.nanoTime();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0895Qq
    public final void AFK(Object obj, long j10) throws InterruptedException {
        obj.wait(j10);
    }
}
