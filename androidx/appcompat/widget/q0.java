package androidx.appcompat.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StarCheckView f2472a;

    public q0(StarCheckView starCheckView) {
        this.f2472a = starCheckView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f2472a.invalidate();
    }
}
