package com.facebook.ads.redexgen.X;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0916Rl extends K1 {
    public final /* synthetic */ InterfaceC0831Od A00;
    public final /* synthetic */ C0832Oe A01;

    public C0916Rl(C0832Oe c0832Oe, InterfaceC0831Od interfaceC0831Od) {
        this.A01 = c0832Oe;
        this.A00 = interfaceC0831Od;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C0917Rm(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
