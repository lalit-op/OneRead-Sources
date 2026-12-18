package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0948Sr implements InterfaceC0797Mv {
    public final /* synthetic */ C0788Mm A00;

    public C0948Sr(C0788Mm c0788Mm) {
        this.A00 = c0788Mm;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0797Mv
    public final void AAM(boolean z10) {
        if (this.A00.A07 && this.A00.A00 != null) {
            this.A00.A00.setEnabled(z10);
            this.A00.A00.setAlpha(z10 ? 1.0f : 0.3f);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0797Mv
    public final void AB2(boolean z10) {
        if (this.A00.A07 && this.A00.A02 != null) {
            this.A00.A02.setEnabled(z10);
            this.A00.A02.setAlpha(z10 ? 1.0f : 0.3f);
        }
    }
}
