package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Es, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0597Es extends AbstractC1106Za {
    public C0597Es(C1059Xc c1059Xc, C02881p c02881p) {
        super(c1059Xc, c02881p);
    }

    private InterfaceC02700x A00(Runnable runnable) {
        return new ZY(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0L() {
        C1141a9 interstitialAdapter = (C1141a9) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0N(InterfaceC02600n interfaceC02600n, C8A c8a, AnonymousClass88 anonymousClass88, C02891q c02891q) {
        C1141a9 c1141a9 = (C1141a9) interfaceC02600n;
        ZZ zz = new ZZ(this, c02891q, c1141a9);
        A0E().postDelayed(zz, c8a.A05().A05());
        c1141a9.A0A(this.A0B, A00(zz), c02891q, this.A07.A0A, this.A07.A04, this.A07.A05, this.A07.A02);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    /* JADX INFO: renamed from: A0V, reason: merged with bridge method [inline-methods] */
    public final AbstractC1124Zs A0F() {
        return ((C1141a9) this.A01).A09();
    }
}
