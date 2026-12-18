package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1134a2 implements InterfaceC03855l {
    public final /* synthetic */ F6 A00;

    public C1134a2(F6 f10) {
        this.A00 = f10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAD() {
        this.A00.A0C.set(true);
        this.A00.A01.ACQ(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAE() {
        this.A00.A01.ACT(this.A00, AdError.CACHE_ERROR);
    }
}
