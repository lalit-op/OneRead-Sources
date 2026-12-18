package pc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f15357b;

    public c(a aVar) {
        this.f15357b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f15356a = true;
        this.f15357b.b();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g gVar = this.f15357b;
        gVar.a();
        if (this.f15356a) {
            return;
        }
        gVar.e();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f15357b.onAnimationStart(animator);
        this.f15356a = false;
    }
}
