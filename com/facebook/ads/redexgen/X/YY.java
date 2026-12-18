package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YY implements InterfaceC03423t {
    public final /* synthetic */ E9 A00;

    public YY(E9 e10) {
        this.A00 = e10;
    }

    private final void A00(C03433u c03433u) {
        int i10 = c03433u.A00;
        if (i10 == 1) {
            this.A00.A06.A1Q(this.A00, c03433u.A02, c03433u.A01);
            return;
        }
        if (i10 == 2) {
            this.A00.A06.A1R(this.A00, c03433u.A02, c03433u.A01);
        } else if (i10 == 4) {
            this.A00.A06.A1T(this.A00, c03433u.A02, c03433u.A01, c03433u.A03);
        } else {
            if (i10 != 8) {
                return;
            }
            this.A00.A06.A1S(this.A00, c03433u.A02, c03433u.A01, 1);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final AbstractC03654r A5S(int i10) {
        AbstractC03654r abstractC03654rA1G = this.A00.A1G(i10, true);
        if (abstractC03654rA1G == null || this.A00.A01.A0K(abstractC03654rA1G.A0H)) {
            return null;
        }
        return abstractC03654rA1G;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final void A9g(int i10, int i11, Object obj) {
        this.A00.A1g(i10, i11, obj);
        this.A00.A0H = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final void AA0(int i10, int i11) {
        this.A00.A1d(i10, i11);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final void AA1(int i10, int i11) {
        this.A00.A1e(i10, i11);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final void AA2(int i10, int i11) {
        this.A00.A1h(i10, i11, true);
        E9 e10 = this.A00;
        e10.A0G = true;
        e10.A0s.A00 += i11;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final void AA3(int i10, int i11) {
        this.A00.A1h(i10, i11, false);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final void AAi(C03433u c03433u) {
        A00(c03433u);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03423t
    public final void AAk(C03433u c03433u) {
        A00(c03433u);
    }
}
