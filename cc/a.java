package cc;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vc.g f5078a;

    public a(vc.g gVar) {
        this.f5078a = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f5078a.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
