package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1114Zi implements InterfaceC02841l {
    public final /* synthetic */ C02761d A00;

    public C1114Zi(C02761d c02761d) {
        this.A00 = c02761d;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02841l
    public final void ABz(AdError adError) {
        this.A00.A04.AA6(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02841l
    public final void AC0() {
        this.A00.A04.AA7();
    }
}
