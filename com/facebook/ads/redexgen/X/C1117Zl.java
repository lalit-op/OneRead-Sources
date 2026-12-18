package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1117Zl implements InterfaceC03855l {
    public final /* synthetic */ C02761d A00;
    public final /* synthetic */ C1059Xc A01;
    public final /* synthetic */ boolean A02;

    public C1117Zl(C02761d c02761d, C1059Xc c1059Xc, boolean z10) {
        this.A00 = c02761d;
        this.A01 = c1059Xc;
        this.A02 = z10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAD() {
        if (!IK.A1I(this.A01) || !this.A02) {
            this.A00.A04.AA7();
        } else {
            C02761d c02761d = this.A00;
            c02761d.A02 = ON.A01(this.A01, c02761d.A03, 1, new C1118Zm(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAE() {
        this.A00.A04.AA6(AdError.CACHE_ERROR);
    }
}
