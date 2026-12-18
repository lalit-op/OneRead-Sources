package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0928Rx implements InterfaceC0729Kd {
    public final /* synthetic */ int A00;
    public final /* synthetic */ K1 A01;
    public final /* synthetic */ AbstractC0925Ru A02;

    public C0928Rx(AbstractC0925Ru abstractC0925Ru, int i10, K1 k10) {
        this.A02 = abstractC0925Ru;
        this.A00 = i10;
        this.A01 = k10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0729Kd
    public final void AAa() throws Throwable {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0729Kd
    public final void ACC(float f10) {
        this.A02.A07.setProgress(100.0f * (1.0f - (f10 / this.A00)));
    }
}
