package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0820Ns extends AnimatorListenerAdapter {
    public final /* synthetic */ SG A00;
    public final /* synthetic */ boolean A01;

    public C0820Ns(SG sg2, boolean z10) {
        this.A00 = sg2;
        this.A01 = z10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.A00.A0F.setTranslationY(0.0f);
        this.A00.A0H();
        if (this.A01 || this.A00.A0D == null) {
            return;
        }
        this.A00.A0D.destroy();
    }
}
