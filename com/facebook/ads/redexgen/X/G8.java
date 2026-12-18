package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class G8 implements InterfaceC0902Qx {
    public final C0641Go A00;
    public final R2 A01;

    public G8(C0641Go c0641Go, R2 r3) {
        this.A00 = c0641Go;
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0902Qx
    public void A3P(Map<InterfaceC0884Qf, R2> map, Map<InterfaceC0631Gd, EnumC0894Qp> map2) {
        map.put(this.A00, this.A01);
    }
}
