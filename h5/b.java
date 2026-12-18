package h5;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f11764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f11765b;

    public b(d dVar, d.a aVar) {
        this.f11765b = dVar;
        this.f11764a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        d dVar = this.f11765b;
        dVar.getClass();
        d.a aVar = this.f11764a;
        d.c(fFloatValue, aVar);
        dVar.a(fFloatValue, aVar, false);
        dVar.invalidateSelf();
    }
}
