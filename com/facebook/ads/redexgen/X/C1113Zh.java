package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1113Zh implements InterfaceC03855l {
    public final /* synthetic */ C02761d A00;

    public C1113Zh(C02761d c02761d) {
        this.A00 = c02761d;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAD() {
        this.A00.A04.AA7();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAE() {
        this.A00.A04.AA6(AdError.CACHE_ERROR);
    }
}
