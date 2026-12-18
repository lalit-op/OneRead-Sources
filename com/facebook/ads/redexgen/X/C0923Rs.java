package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0923Rs implements InterfaceC0829Ob {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0921Rq A01;

    public C0923Rs(C0921Rq c0921Rq, int i10) {
        this.A01 = c0921Rq;
        this.A00 = i10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Ob
    public final void ACv(int i10) {
        C0921Rq.A00(this.A01, i10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Ob
    public final void ACz(String str) {
        this.A01.A0B.A0E().A2o(str);
        this.A01.A0F.A3t(this.A01.A0H.A6g());
        this.A01.A09();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Ob
    public final void AD1() {
        this.A01.A0O(false, this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Ob
    public final void AD8(C04176y c04176y) {
        this.A01.A0N(c04176y);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Ob
    public final void AFk(float f10) {
        this.A01.A0G.setProgress(100.0f * f10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Ob
    public final void AFl() {
        this.A01.A0D();
    }
}
