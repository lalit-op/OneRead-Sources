package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0940Sj extends K1 {
    public final WeakReference<QA> A00;

    public C0940Sj(QA qa2) {
        this.A00 = new WeakReference<>(qa2);
    }

    public C0940Sj(WeakReference<QA> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        QA viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
