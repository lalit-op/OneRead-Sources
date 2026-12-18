package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1133a1 implements InterfaceC02841l {
    public final /* synthetic */ F6 A00;

    public C1133a1(F6 f10) {
        this.A00 = f10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02841l
    public final void ABz(AdError adError) {
        this.A00.A01.ACT(this.A00, adError);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02841l
    public final void AC0() {
        this.A00.A0C.set(true);
        this.A00.A01.ACQ(this.A00);
    }
}
