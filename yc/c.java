package yc;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f19262a;

    public c(com.google.android.material.textfield.a aVar) {
        this.f19262a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f19262a.f19273c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
