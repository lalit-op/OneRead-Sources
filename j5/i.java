package j5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t3.b f12807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f12808b;

    public i(h hVar, t3.b bVar) {
        this.f12808b = hVar;
        this.f12807a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f12807a.remove(animator);
        this.f12808b.f12796m.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f12808b.f12796m.add(animator);
    }
}
