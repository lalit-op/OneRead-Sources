package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SE implements N9 {
    public final WeakReference<AbstractC04648x> A00;

    public SE(AbstractC04648x abstractC04648x) {
        this.A00 = new WeakReference<>(abstractC04648x);
    }

    @Override // com.facebook.ads.redexgen.X.N9
    public final void ABA(boolean z10) {
        AbstractC04648x cardLayout = this.A00.get();
        if (cardLayout != null) {
            cardLayout.A06 = z10;
            cardLayout.A03();
        }
    }
}
