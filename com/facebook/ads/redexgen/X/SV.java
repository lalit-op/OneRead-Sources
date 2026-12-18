package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SV implements InterfaceC0729Kd {
    public final /* synthetic */ C0805Nd A00;

    public SV(C0805Nd c0805Nd) {
        this.A00 = c0805Nd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0729Kd
    public final void AAa() {
        this.A00.A0M.ACv(this.A00.A0C);
        this.A00.A0M.AD1();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0729Kd
    public final void ACC(float f10) {
        this.A00.A0M.AFk(((this.A00.A0C - f10) + this.A00.A0P.getDuration()) / this.A00.A0B);
    }
}
