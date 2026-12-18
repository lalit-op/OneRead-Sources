package r;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f15668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f15670c;

    public /* synthetic */ h(ViewGroup.LayoutParams layoutParams, int i10, ViewGroup viewGroup) {
        this.f15668a = layoutParams;
        this.f15669b = i10;
        this.f15670c = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        String strT = fd.b.t("VnYHZXc=", "Ha4n7p9u");
        ViewGroup viewGroup = this.f15670c;
        kotlin.jvm.internal.f.f(viewGroup, strT);
        kotlin.jvm.internal.f.f(valueAnimator, fd.b.t("BW4kbQV0JG9u", "v2fQrGFt"));
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuKG4fbiVsVCAQeT1lRGsidFxpIy4SbCVhdA==", "bzliG2P8"));
        }
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i10 = (int) (this.f15669b * fFloatValue);
        ViewGroup.LayoutParams layoutParams = this.f15668a;
        layoutParams.height = i10;
        viewGroup.setLayoutParams(layoutParams);
        viewGroup.setAlpha(fFloatValue);
    }
}
