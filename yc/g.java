package yc;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f19266a;

    public g(com.google.android.material.textfield.b bVar) {
        this.f19266a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f19266a.f19273c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
