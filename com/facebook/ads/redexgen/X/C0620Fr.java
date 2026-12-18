package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0620Fr implements InterfaceC1192b8 {
    public final C1184b0 A00;

    public C0620Fr(C1184b0 c1184b0) {
        this.A00 = c1184b0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1192b8
    public final void onStart() {
        this.A00.A08();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1192b8
    public final void onStop() {
        this.A00.A07();
    }
}
