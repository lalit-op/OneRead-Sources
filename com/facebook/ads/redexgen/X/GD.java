package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class GD implements InterfaceC0902Qx {
    public final EnumC0894Qp A00;
    public final C4R A01;

    public GD(C4R c4r, EnumC0894Qp enumC0894Qp) {
        this.A01 = c4r;
        this.A00 = enumC0894Qp;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0902Qx
    public void A3P(Map<InterfaceC0884Qf, R2> map, Map<InterfaceC0631Gd, EnumC0894Qp> map2) {
        map2.put(this.A01, this.A00);
    }
}
