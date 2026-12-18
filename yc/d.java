package yc;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f19263a;

    public d(com.google.android.material.textfield.a aVar) {
        this.f19263a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        com.google.android.material.textfield.a aVar = this.f19263a;
        aVar.f19273c.setScaleX(fFloatValue);
        aVar.f19273c.setScaleY(fFloatValue);
    }
}
