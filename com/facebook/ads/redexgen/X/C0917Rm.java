package com.facebook.ads.redexgen.X;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0917Rm extends LK {
    public final /* synthetic */ C0916Rl A00;

    public C0917Rm(C0916Rl c0916Rl) {
        this.A00 = c0916Rl;
    }

    @Override // com.facebook.ads.redexgen.X.LK, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        LL.A0H(this.A00.A01);
        this.A00.A00.ABN();
    }
}
