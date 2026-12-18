package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0598Et extends AbstractC1106Za {

    @Nullable
    public View A00;
    public C0574Dv A01;

    public C0598Et(C0574Dv c0574Dv, C02881p c02881p) {
        super(c0574Dv, c02881p);
        this.A01 = c0574Dv;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0L() {
        if (this.A00 != null) {
            this.A01.A0E().A3o();
            this.A06.A0E(this.A00);
        } else {
            this.A01.A0E().A3p();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0N(InterfaceC02600n interfaceC02600n, C8A c8a, AnonymousClass88 anonymousClass88, C02891q c02891q) {
        this.A01.A0E().A3i();
        C1142aA c1142aA = (C1142aA) interfaceC02600n;
        C1109Zd c1109Zd = new C1109Zd(this, c02891q, c1142aA);
        A0E().postDelayed(c1109Zd, c8a.A05().A05());
        c1142aA.A0I(this.A01, this.A08, this.A07.A07, new C1108Zc(this, c1109Zd), c02891q);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0Q(String str) {
        this.A01.A0E().A3n(str != null);
        super.A0Q(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1106Za
    public final void A0T(boolean z10) {
        super.A0T(z10);
        this.A00 = null;
    }
}
