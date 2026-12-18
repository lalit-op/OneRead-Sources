package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TJ implements InterfaceC0796Mu {
    public final /* synthetic */ InterfaceC0759Lj A00;
    public final /* synthetic */ TH A01;

    public TJ(TH th2, InterfaceC0759Lj interfaceC0759Lj) {
        this.A01 = th2;
        this.A00 = interfaceC0759Lj;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0796Mu
    public final void ABt(String str) {
        this.A01.A0A.setProgress(100);
        this.A01.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0796Mu
    public final void ABv(String str) {
        this.A01.A05 = true;
        this.A01.A09.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0796Mu
    public final void ACD(int i10) {
        if (this.A01.A05) {
            this.A01.A0A.setProgress(i10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0796Mu
    public final void ACI(String str) {
        this.A01.A09.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0796Mu
    public final void ACK() {
        this.A00.AAR(14);
    }
}
