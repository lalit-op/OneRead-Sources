package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1046Wp implements InterfaceC0492Aa {
    public final C1040Wj A00 = new C1040Wj();
    public final C1039Wi A01 = new C1039Wi();
    public final AE[] A02;

    public C1046Wp(AE... aeArr) {
        this.A02 = (AE[]) Arrays.copyOf(aeArr, aeArr.length + 2);
        AE[] aeArr2 = this.A02;
        aeArr2[aeArr.length] = this.A00;
        aeArr2[aeArr.length + 1] = this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0492Aa
    public final C04679a A3R(C04679a c04679a) {
        this.A00.A0B(c04679a.A02);
        return new C04679a(this.A01.A01(c04679a.A01), this.A01.A00(c04679a.A00), c04679a.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0492Aa
    public final AE[] A5n() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0492Aa
    public final long A76(long j10) {
        return this.A01.A02(j10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0492Aa
    public final long A7h() {
        return this.A00.A0A();
    }
}
