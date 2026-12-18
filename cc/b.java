package cc;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollapsingToolbarLayout f5079a;

    public b(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f5079a = collapsingToolbarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f5079a.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
