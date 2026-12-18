package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1147aF implements InterfaceC03855l {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1142aA A01;
    public final /* synthetic */ C1142aA A02;
    public final /* synthetic */ C8B A03;

    public C1147aF(C1142aA c1142aA, int i10, C8B c8b, C1142aA c1142aA2) {
        this.A01 = c1142aA;
        this.A00 = i10;
        this.A03 = c8b;
        this.A02 = c1142aA2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAD() {
        this.A01.A0B(this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03855l
    public final void AAE() {
        this.A01.A00.ABP(this.A02, JA.A00(AdErrorType.NO_FILL));
    }
}
