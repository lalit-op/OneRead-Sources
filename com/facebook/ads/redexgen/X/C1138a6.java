package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1138a6 implements C6E {
    public final /* synthetic */ F6 A00;

    public C1138a6(F6 f10) {
        this.A00 = f10;
    }

    private void A00(boolean z10) {
        if (!z10) {
            this.A00.A01.ACT(this.A00, AdError.CACHE_ERROR);
        } else {
            this.A00.A0C.set(true);
            this.A00.A01.ACQ(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAT() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAb() {
        A00(true);
    }
}
