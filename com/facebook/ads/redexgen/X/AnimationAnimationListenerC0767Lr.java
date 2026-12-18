package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnimationAnimationListenerC0767Lr implements Animation.AnimationListener {
    public final /* synthetic */ C5F A00;
    public final /* synthetic */ T9 A01;
    public final /* synthetic */ T9 A02;

    public AnimationAnimationListenerC0767Lr(T9 t10, T9 t11, C5F c5f) {
        this.A01 = t10;
        this.A02 = t11;
        this.A00 = c5f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A01.A04 = false;
        LL.A0H(this.A02);
        new Handler().postDelayed(new TC(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
